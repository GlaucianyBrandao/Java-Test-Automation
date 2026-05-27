# Guia de Uso do Allure Reports

## O que foi configurado

✅ **Allure Framework** integrado ao projeto Maven + Selenium + Cucumber  
✅ **Versão:** Allure 2.25.0 (compatível com Cucumber 7.18.1)  
✅ **Geração automática** de relatórios a cada execução de testes  
✅ **Screenshots** capturados automaticamente em falhas

---

## Como funciona

### 1. Executar os testes
Os testes geram automaticamente os dados do Allure em `target/allure-results/`:

```powershell
# Todos os testes
mvn test

# Apenas testes de login
mvn test "-Dcucumber.features=classpath:features/login.feature"

# Teste específico por tag
mvn test "-Dcucumber.filter.tags=@CT001"
```

### 2. Gerar o relatório HTML
Após executar os testes, gere o relatório visual:

```powershell
mvn allure:report
```

O relatório será criado em: `target/site/allure-maven-plugin/`

### 3. Abrir o relatório no navegador

**Opção 1 - Abrir arquivo diretamente:**
```powershell
Start-Process "target\site\allure-maven-plugin\index.html"
```

**Opção 2 - Usar servidor embutido do Maven (se tiver Allure CLI):**
```powershell
mvn allure:serve
```
_Nota: Este comando executa os testes, gera e abre o relatório automaticamente_

---

## Estrutura de arquivos

```
ProjetoFinalSeleniumTest/
├─ target/
│  ├─ allure-results/          # Dados brutos gerados pelos testes
│  │  ├─ *-result.json         # Resultado de cada teste
│  │  └─ *-container.json      # Estrutura de suites/features
│  ├─ site/
│  │  └─ allure-maven-plugin/  # Relatório HTML gerado
│  │     ├─ index.html
│  │     └─ ...
│  └─ screenshots/             # Screenshots de falhas
└─ src/test/resources/
   └─ allure.properties        # Configuração do Allure
```

---

## Recursos do relatório Allure

O relatório gerado inclui:

- 📊 **Dashboard** com estatísticas gerais (total, passou, falhou, etc.)
- 📈 **Gráficos** de cobertura e tendências
- 🔍 **Detalhes** de cada teste com steps executados
- 📸 **Screenshots** anexados automaticamente em falhas
- ⏱️ **Tempo de execução** de cada teste e step
- 🏷️ **Categorização** por features/suites
- 📝 **Logs** detalhados de cada execução

---

## Comandos úteis

### Limpar resultados antigos e gerar novo relatório
```powershell
mvn clean test allure:report
```

### Executar testes e abrir relatório (tudo de uma vez)
```powershell
mvn clean test ; mvn allure:report ; Start-Process "target\site\allure-maven-plugin\index.html"
```

### Ver apenas o relatório já gerado
```powershell
Start-Process "target\site\allure-maven-plugin\index.html"
```

---

## Configuração técnica aplicada

### 1. Dependências adicionadas no `pom.xml`
- `allure-cucumber7-jvm` (2.25.0) - Integração com Cucumber
- `allure-junit5` (2.25.0) - Integração com JUnit 5
- `aspectjweaver` (1.9.22) - Necessário para interceptação de métodos

### 2. Plugin Maven
- `allure-maven` (2.12.0) - Geração de relatórios

### 3. Runner Cucumber
Plugin do Allure adicionado em `RunCucumberTest.java`:
```java
io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm
```

### 4. Hooks integrado
Screenshots automáticos em falhas via `Hooks.java`

---

## Troubleshooting

### Relatório vazio ou sem testes
- Verifique se os testes foram executados com sucesso antes de gerar o relatório
- Confirme que existe a pasta `target/allure-results/` com arquivos `.json`

### Erro de dependência/versão
- O projeto usa Allure 2.25.0 compatível com Cucumber 7.18.1
- Se atualizar o Cucumber, verifique compatibilidade no site oficial do Allure

### Relatório não abre no navegador
- Tente abrir manualmente: `target\site\allure-maven-plugin\index.html`
- Alguns navegadores bloqueiam JavaScript de arquivos locais; use Chrome ou Firefox

---

## Links úteis

- [Documentação oficial Allure](https://docs.qameta.io/allure/)
- [Allure Cucumber 7 JVM](https://github.com/allure-framework/allure-java)
- [Exemplos de anotações Allure](https://docs.qameta.io/allure/#_cucumber_jvm)

---

**Projeto configurado em:** 22/05/2026  
**Última atualização:** 22/05/2026

