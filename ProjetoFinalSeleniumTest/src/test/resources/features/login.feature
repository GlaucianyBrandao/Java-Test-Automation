# language: pt
Funcionalidade: Login

  Como usuário do sistema
  Quero autenticar minha conta
  Para acessar a área logada com segurança

  Cenário: CT001 - Login com sucesso
    Dado que o usuário está na tela de login
    Quando ele insere as credenciais válidas de acesso
    E clica no botão "Sign in"
    Então o sistema deve redirecioná-lo para a home page

  Cenário: CT002 - Tentativa com senha incorreta
    Dado que o usuário insere um e-mail válido
    Quando ele digita uma senha incorreta
    E clica no botão "Sign in"
    Então o sistema exibe a mensagem "E-mail ou senha inválidos"

  Cenário: CT003 - Tentativa com usuário não cadastrado
    Dado que o usuário insere um e-mail não registrado
    Quando ele preenche o campo de senha
    E clica no botão "Sign in"
    Então o sistema bloqueia o login por dados inválidos

  Cenário: CT004 - Submissão de campos vazios
    Dado que os campos de e-mail e senha estão em branco
    Quando o usuário clica no botão "Sign in"
    Então o sistema destaca os campos e exibe alerta de obrigatoriedade
