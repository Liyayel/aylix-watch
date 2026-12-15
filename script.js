function searchAnime() {

    let input = document.getElementById("searchInput").value.toLowerCase();

    let cards = document.getElementsByClassName("anime-card");

    for (let i = 0; i < cards.length; i++) {

        let title = cards[i]
            .getElementsByTagName("h2")[0]
            .innerText
            .toLowerCase();

        if (title.includes(input)) {
            cards[i].style.display = "block";
        } else {
            cards[i].style.display = "none";
        }
    }
}