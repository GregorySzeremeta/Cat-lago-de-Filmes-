
const filmesIniciais = [
    {
        nome: "Outer Banks",
        tipo: "series",
        ano: 2020,
        genero: "Aventura · Drama",
        nota: "8.5",
        imagem: "https://image.tmdb.org/t/p/w500/ovDgO2LPfwdVRfvScAqo9aB6b2m.jpg",
        descricao: "Um grupo de amigos procura um tesouro misterioso em uma ilha."
    },
    {
        nome: "La Casa de Papel",
        tipo: "series",
        ano: 2017,
        genero: "Crime · Suspense",
        nota: "8.2",
        imagem: "https://image.tmdb.org/t/p/w500/reEMJA1uzscCbkpeRJeTT2bjqUp.jpg",
        descricao: "Um grupo de assaltantes executa um plano elaborado."
    },
    {
        nome: "Homem-Aranha",
        tipo: "filmes",
        ano: 2002,
        genero: "Ação · Aventura",
        nota: "7.4",
        imagem: "https://image.tmdb.org/t/p/w500/gh4cZbhZxyTbgxQPxD0dOudNPTn.jpg",
        descricao: "Peter Parker descobre seus poderes e aprende a ser um herói."
    },
    {
        nome: "Vingadores",
        tipo: "filmes",
        ano: 2012,
        genero: "Ação · Ficção científica",
        nota: "8.0",
        imagem: "https://image.tmdb.org/t/p/w500/RYMX2wcKCBAr24UyPD7xwmjaTn.jpg",
        descricao: "Heróis se unem para defender a Terra de uma grande ameaça."
    },
    {
        nome: "Ainda Estou Aqui",
        tipo: "filmes",
        ano: 2024,
        genero: "Drama · História",
        nota: "8.4",
        imagem: "https://image.tmdb.org/t/p/w500/gZnsMbhCvhzAQlKaVpeFRHYjG9e.jpg",
        descricao: "Uma família enfrenta os impactos da ditadura militar no Brasil."
    },
    {
        nome: "The Walking Dead",
        tipo: "series",
        ano: 2010,
        genero: "Terror · Drama",
        nota: "8.1",
        imagem: "https://image.tmdb.org/t/p/w500/xf9wuDcqlUPWABZNeDKPbEvt8v.jpg",
        descricao: "Sobreviventes tentam reconstruir suas vidas em um mundo dominado por mortos-vivos."
    }
];

// CARREGAR CATÁLOGO

let filmes = [];

try {
    filmes = JSON.parse(localStorage.getItem("cineverseFilmes")) || filmesIniciais;
} catch {
    filmes = filmesIniciais;
}

let usuarioAdmin = false;

// SALVAR FILMES

function salvarFilmes() {
    localStorage.setItem(
        "cineverseFilmes",
        JSON.stringify(filmes)
    );
}

// LOGIN

document.getElementById("loginForm").addEventListener("submit", function(event) {

    event.preventDefault();

    const email = document.getElementById("email").value;
    const senha = document.getElementById("password").value;

    const erro = document.getElementById("loginError");

    if (email === "admin@cineverse.com" && senha === "admin123") {

        usuarioAdmin = true;

        entrarNoSite();

    } else if (email && senha.length >= 4) {

        usuarioAdmin = false;

        entrarNoSite();

    } else {

        erro.textContent = "E-mail ou senha inválidos!";

    }

});

// ENTRAR NO SITE

function entrarNoSite() {

    document.getElementById("loginScreen").hidden = true;
    document.getElementById("header").hidden = false;
    document.getElementById("homePage").hidden = false;
    document.getElementById("footer").hidden = false;

    document.getElementById("adminLink").hidden = !usuarioAdmin;

    mostrarFilmes();
    mostrarAdmin();

}

// SAIR DA CONTA

function logout() {

    usuarioAdmin = false;

    document.getElementById("loginScreen").hidden = false;
    document.getElementById("header").hidden = true;
    document.getElementById("homePage").hidden = true;
    document.getElementById("playerPage").hidden = true;
    document.getElementById("adminPage").hidden = true;
    document.getElementById("footer").hidden = true;

    document.getElementById("loginForm").reset();

    document.getElementById("loginError").textContent = "";

}

// NAVEGAR ENTRE PÁGINAS

function showPage(pagina) {

    if (pagina === "admin" && !usuarioAdmin) {
        alert("Acesso permitido somente ao administrador!");
        return;
    }

    document.getElementById("homePage").hidden = pagina !== "home";
    document.getElementById("playerPage").hidden = pagina !== "player";
    document.getElementById("adminPage").hidden = pagina !== "admin";

    document.getElementById("footer").hidden = pagina !== "home";

    window.scrollTo(0, 0);

    if (pagina === "admin") {
        mostrarAdmin();
    }

}

// MOSTRAR FILMES E SÉRIES

function mostrarFilmes(lista = filmes) {

    const container = document.getElementById("movieList");

    container.innerHTML = "";

    lista.forEach((filme) => {

        const card = document.createElement("div");

        card.className = "movie-card";

        const imagem = document.createElement("img");
        imagem.src = filme.imagem || "";
        imagem.alt = "Pôster de " + filme.nome;

        const info = document.createElement("div");
        info.className = "movie-info";

        const titulo = document.createElement("h3");
        titulo.textContent = filme.nome;

        const descricao = document.createElement("p");
        descricao.textContent =
            filme.genero + " · " + filme.ano;

        const nota = document.createElement("p");
        nota.textContent = filme.nota ? "★ " + filme.nota : "";

        const botao = document.createElement("button");
        botao.textContent = "Ver detalhes";

        botao.addEventListener("click", function() {
            assistirFilme(filme.nome);
        });

        info.append(titulo, descricao, nota, botao);

        card.append(imagem, info);

        container.appendChild(card);

    });

}

// FILTRAR FILMES E SÉRIES

function filterMovies(tipo) {

    showPage("home");

    if (tipo === "todos") {
        mostrarFilmes();
    } else {

        const filtrados = filmes.filter(filme =>
            filme.tipo === tipo
        );

        mostrarFilmes(filtrados);

    }

}

// PESQUISAR TÍTULOS

function searchMovies() {

    const pesquisa = document
        .getElementById("search")
        .value.toLowerCase();

    const encontrados = filmes.filter(filme =>
        filme.nome.toLowerCase().includes(pesquisa)
    );

    mostrarFilmes(encontrados);

}

// PÁGINA DE REPRODUÇÃO

function assistirFilme(nome) {

    const filme = filmes.find(item => item.nome === nome);

    if (!filme) return;

    document.getElementById("playerTitle").textContent =
        filme.nome;

    document.getElementById("playerDescription").textContent =
        filme.descricao;

    const link = document.getElementById("trailerLink");

    link.href =
        "https://www.youtube.com/results?search_query=" +
        encodeURIComponent(filme.nome + " trailer oficial");

    showPage("player");

}

// ADICIONAR FILMES E SÉRIES

document.getElementById("addMovieForm").addEventListener("submit", function(event) {

    event.preventDefault();

    if (!usuarioAdmin) {
        alert("Você não tem permissão para cadastrar títulos!");
        return;
    }

    const dados = new FormData(this);

    const novoFilme = {

        nome: dados.get("title").trim(),

        tipo: dados.get("type"),

        ano: dados.get("year"),

        genero: dados.get("genre").trim(),

        nota: "",

        imagem: dados.get("image").trim(),

        descricao: dados.get("description").trim()

    };

    filmes.push(novoFilme);

    salvarFilmes();

    mostrarFilmes();

    mostrarAdmin();

    this.reset();

    alert("Título adicionado com sucesso!");

});

// MOSTRAR PAINEL ADMINISTRATIVO

function mostrarAdmin() {

    const lista = document.getElementById("adminList");

    lista.innerHTML = "";

    filmes.forEach((filme, indice) => {

        const item = document.createElement("div");

        item.className = "admin-item";

        const nome = document.createElement("span");

        nome.textContent = filme.nome;

        const excluir = document.createElement("button");

        excluir.textContent = "Excluir";

        excluir.className = "delete-btn";

        excluir.addEventListener("click", function() {
            excluirFilme(indice);
        });

        item.append(nome, excluir);

        lista.appendChild(item);

    });

}

// EXCLUIR FILMES

function excluirFilme(indice) {

    if (!usuarioAdmin) {
        alert("Acesso negado!");
        return;
    }

    const confirmar = confirm(
        "Deseja realmente excluir este título?"
    );

    if (confirmar) {

        filmes.splice(indice, 1);

        salvarFilmes();

        mostrarFilmes();

        mostrarAdmin();

        alert("Título excluído!");

    }

}
