
// CATÁLOGO INICIAL

const defaultMovies = [
    { title: "Outer Banks", type: "Série", year: "2020" },
    { title: "La Casa de Papel", type: "Série", year: "2017" },
    { title: "Homem-Aranha", type: "Filme", year: "2021" },
    { title: "Vingadores", type: "Filme", year: "2019" },
    { title: "Ainda Estou Aqui", type: "Filme", year: "2024" },
    { title: "The Walking Dead", type: "Série", year: "2010" }
];

let movies = [];

try {
    movies = JSON.parse(
        localStorage.getItem("cineverse_movies")
    ) || defaultMovies;
} catch (error) {
    movies = defaultMovies;
}

let currentFilter = "Todos";

// ELEMENTOS

const loginScreen = document.getElementById("loginScreen");
const site = document.getElementById("site");
const loginForm = document.getElementById("loginForm");

// LOGIN

loginForm.addEventListener("submit", function(event) {
    event.preventDefault();

    const email = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value.trim();

    if (!email || !password) {
        document.getElementById("loginMessage").textContent =
            "Preencha o e-mail e a senha.";
        return;
    }

    loginScreen.classList.add("hidden");
    site.classList.remove("hidden");

    showPage("home");
});

// SAIR

document.getElementById("logoutButton").addEventListener("click", function() {
    site.classList.add("hidden");
    loginScreen.classList.remove("hidden");

    loginForm.reset();
    showPage("home");
});

// NAVEGAÇÃO

document.getElementById("homeButton").addEventListener("click", function() {
    showPage("home");
});

document.getElementById("moviesButton").addEventListener("click", function() {
    filterMovies("Filme");
});

document.getElementById("seriesButton").addEventListener("click", function() {
    filterMovies("Série");
});

document.getElementById("adminButton").addEventListener("click", function() {
    showPage("admin");
});

document.getElementById("backButton").addEventListener("click", function() {
    showPage("home");
});

document.getElementById("exploreButton").addEventListener("click", function() {
    document.getElementById("catalog").scrollIntoView({
        behavior: "smooth"
    });
});

document.getElementById("addButton").addEventListener("click", addMovie);

// MOSTRAR PÁGINAS

function showPage(page) {
    document.getElementById("homePage").classList.add("hidden");
    document.getElementById("playerPage").classList.add("hidden");
    document.getElementById("adminPage").classList.add("hidden");

    if (page === "home") {
        document.getElementById("homePage").classList.remove("hidden");
        currentFilter = "Todos";
        document.getElementById("searchInput").value = "";
        renderMovies();
    }

    if (page === "admin") {
        document.getElementById("adminPage").classList.remove("hidden");
        renderAdmin();
    }

    if (page === "player") {
        document.getElementById("playerPage").classList.remove("hidden");
    }
}

// PROTEÇÃO DE TEXTO

function escapeHTML(value) {
    return String(value).replace(/[&<>"']/g, function(char) {
        return {
            "&": "&amp;",
            "<": "&lt;",
            ">": "&gt;",
            '"': "&quot;",
            "'": "&#039;"
        }[char];
    });
}

// MOSTRAR FILMES

function renderMovies(list = movies) {
    const catalog = document.getElementById("catalog");

    catalog.innerHTML = "";

    if (list.length === 0) {
        catalog.innerHTML = "<p>Nenhum título encontrado.</p>";
        return;
    }

    list.forEach(function(movie) {
        const index = movies.indexOf(movie);

        const card = document.createElement("div");
        card.className = "movie";

        card.innerHTML = `
            <div class="poster">
                ${escapeHTML(movie.title)}
            </div>

            <div class="movie-info">
                <h3>${escapeHTML(movie.title)}</h3>

                <p>
                    ${escapeHTML(movie.type)}
                    •
                    ${escapeHTML(movie.year)}
                </p>

                <button data-index="${index}" class="details-button">
                    VER DETALHES
                </button>
            </div>
        `;

        catalog.appendChild(card);
    });

    document.querySelectorAll(".details-button").forEach(function(button) {
        button.addEventListener("click", function() {
            playMovie(Number(button.dataset.index));
        });
    });
}

// FILTROS

function filterMovies(type) {
    currentFilter = type;
    showPage("home");

    const filtered = movies.filter(function(movie) {
        return movie.type === type;
    });

    renderMovies(filtered);
}

// PESQUISA

document.getElementById("searchInput").addEventListener("input", function() {
    const search = this.value.toLowerCase();

    let filtered = movies.filter(function(movie) {
        return movie.title.toLowerCase().includes(search);
    });

    if (currentFilter !== "Todos") {
        filtered = filtered.filter(function(movie) {
            return movie.type === currentFilter;
        });
    }

    renderMovies(filtered);
});

// DETALHES

function playMovie(index) {
    const movie = movies[index];

    if (!movie) return;

    document.getElementById("playerTitle").textContent = movie.title;

    showPage("player");
}

// ADICIONAR TÍTULO

function addMovie() {
    const title = document.getElementById("newTitle").value.trim();
    const type = document.getElementById("newType").value;
    const year = document.getElementById("newYear").value.trim();

    if (!title || !year) {
        alert("Preencha o nome e o ano.");
        return;
    }

    movies.push({
        title: title,
        type: type,
        year: year
    });

    saveMovies();

    document.getElementById("newTitle").value = "";
    document.getElementById("newYear").value = "";

    renderAdmin();

    alert("Título adicionado com sucesso!");
}

// LISTA ADMINISTRATIVA

function renderAdmin() {
    const adminList = document.getElementById("adminList");

    adminList.innerHTML = "";

    movies.forEach(function(movie, index) {
        const item = document.createElement("div");
        item.className = "admin-item";

        const name = document.createElement("span");
        name.textContent = movie.title;

        const button = document.createElement("button");
        button.textContent = "EXCLUIR";
        button.className = "delete-button";

        button.addEventListener("click", function() {
            deleteMovie(index);
        });

        item.appendChild(name);
        item.appendChild(button);

        adminList.appendChild(item);
    });
}

// EXCLUIR

function deleteMovie(index) {
    const confirmation = confirm("Deseja excluir este título?");

    if (!confirmation) return;

    movies.splice(index, 1);

    saveMovies();
    renderAdmin();
}

// SALVAR

function saveMovies() {
    localStorage.setItem(
        "cineverse_movies",
        JSON.stringify(movies)
    );
}

// INICIALIZAR

renderMovies();
