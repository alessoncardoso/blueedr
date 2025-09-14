function like(e) {
    if (e.classList.contains("bi-emoji-smile")) {
        e.classList.remove("bi-emoji-smile");
        e.classList.add("bi-emoji-smile-fill");
    } else {
        e.classList.remove("bi-emoji-smile-fill");
        e.classList.add("bi-emoji-smile");
    }
}

function dislike(e) {
    if (e.classList.contains("bi-emoji-frown")) {
        e.classList.remove("bi-emoji-frown");
        e.classList.add("bi-emoji-frown-fill");
    } else {
        e.classList.remove("bi-emoji-frown-fill");
        e.classList.add("bi-emoji-frown");
    }
}

function happy(e) {
    if (e.classList.contains("bi-emoji-laughing")) {
        e.classList.remove("bi-emoji-laughing");
        e.classList.add("bi-emoji-laughing-fill");
    } else {
        e.classList.remove("bi-emoji-laughing-fill");
        e.classList.add("bi-emoji-laughing");
    }
}

function heart(e) {
    if (e.classList.contains("bi-emoji-heart-eyes")) {
        e.classList.remove("bi-emoji-heart-eyes");
        e.classList.add("bi-emoji-heart-eyes-fill");
    } else {
        e.classList.remove("bi-emoji-heart-eyes-fill");
        e.classList.add("bi-emoji-heart-eyes");
    }
}

function angry(e) {
    if (e.classList.contains("bi-emoji-angry")) {
        e.classList.remove("bi-emoji-angry");
        e.classList.add("bi-emoji-angry-fill");
    } else {
        e.classList.remove("bi-emoji-angry-fill");
        e.classList.add("bi-emoji-angry");
    }
}