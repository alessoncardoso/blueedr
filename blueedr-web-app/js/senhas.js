      //função para mostrar e ocultar senha
      function mostrarOcultarSenha() {
        var senha = document.getElementById("senha");
        
        if(senha.type == "password") {
          senha.type = "text";
        } else {
          senha.type = "password";
        }
        
        var confSenha = document.getElementById("confSenha");
        
        if(confSenha.type == "password") {
          confSenha.type = "text";
        } else {
          confSenha.type = "password";
        }
      }
      
      //função para validar a mesma senha
      function validatePassword() {
        var senha = document.getElementById("senha"), confSenha = document.getElementById("confSenha");
        
        if(senha.value != confSenha.value) {
          confSenha.setCustomValidity("As senhas são diferentes!");
        } else {
          confSenha.setCustomValidity('');
        }
      }
        
      /*senha.onchange = validatePassword;
      confSenha.onkeyup = validatePassword;*/