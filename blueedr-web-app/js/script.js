/*let usuarioLogado = JSON.parse(localStorage.getItem("usuarioLogado"));
if (usuarioLogado == null) {
    location.href = 'index.html';
}*/

//script --> menu
function openPage(pageName) {
    var i;
    var x = document.getElementsByClassName("page");
    for (i = 0; i < x.length; i++) {
      x[i].style.display = "none";  
    }
    document.getElementById(pageName).style.display = "block";  
  }

//script --> page perfil
/*function item(itemName) {
    var i;
    var x = document.getElementsByClassName("item");
    for (i = 0; i < x.length; i++) {
      x[i].style.display = "none";  
    }
    document.getElementById(itemName).style.display = "block";
  }*/