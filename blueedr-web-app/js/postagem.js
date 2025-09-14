
      function salvarElementos( postagem_id ) {
        var categoria_id = parseInt(selectCategoria.value);
        var informacao = imgFile.src;

        var elemento = ({"postagem_id": postagem_id, "informacao": informacao, "categoria_id": categoria_id});
        //var elemento = ({"postagem": {id:postagem_id}, "informacao": informacao, "categoria": {id:categoria_id}});
        console.log( JSON.stringify(elemento));

        $.ajax({
          contentType: "application/json; charset=utf-8",
          url: 'http://localhost:8080/blueedr-web-api/elementos-da-postagem',
          type: 'POST',		
          data: JSON.stringify(elemento),
          error: function(result) {
            console.log(result);
            alert(result.responseText);
          },
          
            success: function(result) {
              console.log(result);
              alert("Elemento publicado com sucesso! " + result);

            }
          
          });
      }


      //Tela de Postagem
      $("#publicarPost").submit(function(event) {
        
          //Evita que o formulário faça seu envio normal
          event.preventDefault();
          
          //Obtém alguns valores dos elementos da página:
          var $form = $( this ),
          descricao = $form.find("input[name='descricao']").val();
          arquivo = imgFile.src;
        
          //var posting = ({"descricao": descricao, "arquivo": arquivo, "id_usuario": usuarioLogado.id});
          //var posting = ({"descricao": descricao, "usuario_id": usuarioLogado.id});
          var posting = ({"descricao": descricao, "usuario": {id: usuarioLogado.id} });
          console.log( posting ); 
          
          // Envia os dados usando post  
          $.ajax({
          contentType: "application/json; charset=utf-8",
          url: 'http://localhost:8080/blueedr-web-api/postagens',
          type: 'POST',		
          data: JSON.stringify(posting),
          error: function(result) {
            console.log(result);
            alert(result.responseText);
          },
          
            success: function(result) {
              console.log(result);
              alert("Post publicado com sucesso! " + result);
              salvarElementos( result );

              location.href = 'pagina-inicial.html';
            }
          
      });
            
   })


  inputFile.onchange = (event) => {
    const file = event.srcElement.files[0];
    const reader = new FileReader();

    reader.onload = (e) => {
      //console.log(btoa(reader.result));
      //imgFile.src = "base64('" + reader.result + "')";
      imgFile.src = e.target.result;
    };
    reader.onerror = () => {
      console.log("error");
    };

    //reader.readAsBinaryString(file);
    reader.readAsDataURL(file);
  };

  $(() => {
    $.get(
      'http://localhost:8080/blueedr-web-api/categorias',
      function (result) {
        console.log(result);

        for (var i=0; i < result.length; i++) {
          $("#selectCategoria").append( "<option value='" + result[i].id + "'>" + result[i].nome + "</option>" );
        }
      }
    );
  });