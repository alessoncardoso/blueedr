var nId;
carregarDados();//Vai usar

//Tela de cadastro
$("#cadastroUser").submit(function(event) {
      
    //Evita que o formulário faça seu envio normal
    event.preventDefault();
  
    //Obtém alguns valores dos elementos da página:
    var $form = $(this),
    nome = $form.find("input[name='nome']").val(),
    email = $form.find("input[name='email']").val(),
    senha = $form.find("input[name='senha']").val(),
    confSenha = $form.find("input[name='confSenha']").val()

    var posting;
    if (nId == null) {
        posting = ( {"nome": nome, "email": email, "senha": senha} );
        tipo = 'POST';
        controller = "http://localhost:8080/blueedr-web-api/usuarios/";

    } else {
        var id = nId;
        posting = ( {"id": id, "nome": nome,"email": email, "senha": senha} );
        tipo = 'PUT';
        controller = "http://localhost:8080/blueedr-web-api/usuarios/" + codigo;		
    }
  
    /*if (senha == confSenha) {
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
      }
    });*/
    

    function carregarDados() {
        var url_string = window.location.href;
            var url = new URL(url_string);
            nId = url.searchParams.get("id");
            //alert(nId);

        if (ncodigo == null) {
            
        } else {
            $("div[id='div-id']").removeClass("d-none");

            $.ajax({
                contentType: "application/json; charset=utf-8",
                url: 'http://localhost:8080/blueedr-web-api/usuarios',
                type: 'GET',		
                data: JSON.stringify(dados),
            
            error: function (jqXHR, textStatus, errorThrwon) {
                            alert('Erro ao pesquisar o Usuário: ' + jqXHR.responseText);
            },
            success: function(data){			
                id.value = data.id;
                nome.value = data.nome;				
                email.value = data.email;
                senha.value = data.senha;			
            }
        });
     }
    }
    
  })