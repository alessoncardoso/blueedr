
 let usuarioLogado = JSON.parse(localStorage.getItem("usuarioLogado"));
 if (usuarioLogado != null) {
   location.href = 'pagina-inicial.html';
 }


 //Exemplo de JavaScript inicial para desabilitar envios de formulários se houver campos inválidos 
 (function() {
  'use strict'

  //Busque todos os formulários aos quais queremos aplicar estilos de validação Bootstrap personalizados 
  var forms = document.querySelectorAll('.needs-validation')

  //Faça um loop sobre eles e impeça o envio 
  Array.prototype.slice.call(forms)
    .forEach(function(form) {
      form.addEventListener('submit', function(event) {
        if (!form.checkValidity()) {
          event.preventDefault()
          event.stopPropagation()
        }

        form.classList.add('was-validated')
      }, false)
    })
})()


//Tela de login
$("#loginUser").submit(function(event) {
      
  //Evita que o formulário faça seu envio normal
  event.preventDefault();

  //Obtém alguns valores dos elementos da página:
  var $form = $(this),
  email = $form.find("input[name='email']").val(),
  senha = $form.find("input[name='senha']").val()

  var dados = ({"email": email, "senha": CryptoJS.MD5(senha).toString()});
  console.log(dados);

  //Envia os dados usando post  
  $.ajax({
    contentType: "application/json; charset=utf-8",
    url: 'http://localhost:8080/blueedr-web-api/usuarios/login',
    type: 'POST',		
    data: JSON.stringify(dados),
    error: function(result) {
      console.log(result);
      alert(result.responseText);
    },

      success: function(data) {
        //alert("Usuário cadastrado com sucesso!");
        //location.href = 'carregando.html';
        localStorage.setItem('usuarioLogado', JSON.stringify(data));
        usuarioLogado = data;
        location.href = 'pagina-inicial.html';
      }

  });
  
})


//Tela de cadastro de usuário
$("#cadastroUser").submit(function(event) {
      
  //Evita que o formulário faça seu envio normal
  event.preventDefault();

  //Obtém alguns valores dos elementos da página:
  var $form = $(this),
  nome = $form.find("input[name='nome']").val(),
  email = $form.find("input[name='email']").val(),
  senha = $form.find("input[name='senha']").val(),
  confSenha = $form.find("input[name='confSenha']").val()

  if (senha == confSenha) {
  var dados = ({"nome": nome, "email": email, "senha": CryptoJS.MD5(senha).toString()});
  
  //Envia os dados usando post  
  $.ajax({
    contentType: "application/json; charset=utf-8",
    url: 'http://localhost:8080/blueedr-web-api/usuarios',
    type: 'POST',		
    data: JSON.stringify(dados),
    error: function(result) {
      console.log(result);
      alert(result.responseText);
    },

      success: function() {
        location.href = 'pagina-inicial.html';
      }

  });
  }
  
})


//Tela de Categories
$("#cadastroCateg").submit(function(event) {
     
  //alert("Entrou");
  
  //Evita que o formulário faça seu envio normal
  event.preventDefault();
  
  //Obtém alguns valores dos elementos da página:
  var $form = $( this ),
  nome = $form.find("input[name='nome']").val();
  

  var posting = ({"nome": nome});
  
  
  // Envia os dados usando post  
  $.ajax({
  contentType: "application/json; charset=utf-8",
  url: 'http://localhost:8080/blueedr-web-api/categorias',
  type: 'POST',		
  data: JSON.stringify(posting),
  error: function(result) {
    console.log(result);
    alert(result.responseText);
  },
  
    success: function() {
      alert("Categoria cadastrada com sucesso!");
    }
  
  });
  
})