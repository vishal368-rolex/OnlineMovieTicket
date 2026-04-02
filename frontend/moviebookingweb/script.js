let seats = []
let selected = []
let seatLimit = 0

let currentMovie = localStorage.getItem("movie")
let showIndex = localStorage.getItem("showIndex")

window.onload = function () {

    document.getElementById("details").innerText =
        currentMovie +
        " | " + localStorage.getItem("screen") +
        " | " + localStorage.getItem("time")

    loadSeats()
}


// LOAD SEATS FROM BACKEND
function loadSeats() {

    fetch("http://localhost:8080/api/movies")
    .then(res => res.json())
    .then(data => {

        let movie = data.find(m => m.name === currentMovie)

        if (!movie) {
            alert("Movie not found")
            return
        }

        let show = movie.shows[showIndex]

        seats = show.seats.map(s => s.booked)

        renderSeats()
    })
}


// SELECT NUMBER OF SEATS
function selectCount(el, num) {
    seatLimit = num

    document.querySelectorAll(".seat-count span")
        .forEach(s => s.classList.remove("active"))

    el.classList.add("active")
}


// START BOOKING
function startBooking() {
    if (seatLimit === 0) {
        alert("Select seats")
        return
    }

    document.getElementById("popup").style.display = "none"
}


// RENDER SEATS
function renderSeats() {

    let container = document.getElementById("seats")
    let labels = document.getElementById("rowLabels")

    container.innerHTML = ""
    labels.innerHTML = ""

    let rows = ["A","B","C","D","E","F","G","H"]
    let index = 0

    rows.forEach(row => {

        let label = document.createElement("div")
        label.innerText = row
        labels.appendChild(label)

        for (let i = 1; i <= 13; i++) {

            if (i === 7) {
                let gap = document.createElement("div")
                gap.classList.add("aisle")
                container.appendChild(gap)
                continue
            }

            let seat = document.createElement("div")
            seat.classList.add("seat")

            let num = i < 7 ? i : i - 1
            seat.innerText = row + num

            let currentIndex = index

            if (seats[currentIndex]) {
                seat.classList.add("booked")
            }

            if (selected.includes(currentIndex)) {
                seat.classList.add("selected")
            }

            seat.onclick = function () {

                if (seats[currentIndex]) return

                if (selected.includes(currentIndex)) {
                    selected = selected.filter(x => x !== currentIndex)
                    seat.classList.remove("selected")
                } else {

                    if (selected.length >= seatLimit) {
                        alert("Limit reached")
                        return
                    }

                    selected.push(currentIndex)
                    seat.classList.add("selected")
                }
            }

            container.appendChild(seat)
            index++
        }
    })
}


// BOOK SEATS
function book() {

    if (selected.length === 0) {
        alert("Select seats first")
        return
    }

    let promises = selected.map(i => {
        return fetch("http://localhost:8080/api/book?movie=" + currentMovie + "&index=" + showIndex + "&seat=" + (i + 1), {
            method: "POST"
        })
    })

    Promise.all(promises).then(() => {

        // store selected seats
        localStorage.setItem("selectedSeats", JSON.stringify(selected))

        // optional total
        let total = selected.length * 200
        localStorage.setItem("total", total)

        selected = []

        // go to ticket page (NOT payment)
        window.location.href = "ticket.html"
    })
}


// CANCEL SINGLE SEAT
function cancelSeat(index) {

    fetch("http://localhost:8080/api/cancel?movie=" + currentMovie + "&index=" + showIndex + "&seat=" + (index + 1), {
        method: "POST"
    })
    .then(res => res.text())
    .then(data => {

        alert(data)

        // refresh seats from backend
        loadSeats()
    })
}