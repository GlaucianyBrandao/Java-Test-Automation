# language: pt
Funcionalidade: Home

  Como usuário do e-commerce
  Quero validar comportamentos da página inicial
  Para garantir a navegação e visualização correta de informações

  Cenário: CT005 - Validar exibição e preços dos produtos no catálogo
    Dado que o usuário acessa a página inicial do site "Sauce Demo"
    Quando a página é carregada por completo
    Então o sistema deve exibir os produtos "Sauce Labs Backpack" por "$29.99", "Sauce Labs Bike Light" por "$9.99" e "Sauce Labs Bolt T-Shirt" por "$15.99"
    E as imagens correspondentes de cada item devem ser renderizadas corretamente

