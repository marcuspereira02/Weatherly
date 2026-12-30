# Weatherly

Weatherly é um aplicativo Android desenvolvido em Kotlin que permite pesquisar cidades ao redor do mundo e visualizar informações meteorológicas detalhadas, incluindo temperatura atual, sensação térmica, umidade, velocidade do vento e previsões horárias e diárias, utilizando a API Open-Meteo.

---

## ✨ Funcionalidades

- Pesquisa de qualquer cidade no mundo
- Exibição das condições meteorológicas atuais
- Previsão do tempo diária e horária
- Exibição da temperatura máxima e mínima
- Exibição da sensação térmica, umidade e velocidade do vento
- Exibição dos horários de nascer e pôr do sol
- Interface dinâmica de acordo com o período do dia
- Persistência da última localização selecionada
- Carregamento automático da localização salva ao iniciar o aplicativo
- Tratamento de estados de carregamento e erro
- Tratamento de falhas de conexão com a internet
- Opção de tentar novamente em caso de falha

---

## 🧱 Arquitetura e Padrões

O projeto foi desenvolvido utilizando a arquitetura MVVM para separar responsabilidades, facilitar a manutenção e garantir a testabilidade do código.

- **Arquitetura:** MVVM (Model–View–ViewModel)
- **Padrão de Projeto:** Repository Pattern
- **Gerenciamento de Estado:** StateFlow e UI State
- **Persistência de Dados:** Preferences DataStore
- **Programação Assíncrona:** Kotlin Coroutines e Flow

---

## 🧪 Testes

O projeto inclui testes unitários utilizando JUnit, Coroutines Test, Turbine e Fake Implementations para simular diferentes comportamentos das fontes de dados e dos repositórios, garantindo previsibilidade e isolamento durante os testes.

Os testes abrangem as camadas de Repository e ViewModel.

Exemplos de cenários testados:

- Quando a resposta da API é um sucesso, o ViewModel atualiza corretamente o estado da UI
- Quando a pesquisa não retorna resultados, o estado da UI é atualizado corretamente
- Quando ocorre uma falha de conexão, o estado de erro é emitido
- Quando ocorre uma exceção inesperada, o erro é tratado corretamente
- Quando uma localização é selecionada, seus dados são persistidos
- Quando o aplicativo é inicializado, a última localização salva é recuperada
- Quando uma coroutine é cancelada, o cancelamento não é tratado como um erro comum
- Quando uma requisição falha, uma nova tentativa pode ser realizada com sucesso

---

## :camera_flash: Screenshots

<img src="https://github.com/user-attachments/assets/4d50a5ee-899e-4f8f-8e95-ae0f88c6aaf9" width=260/> 
<img src="https://github.com/user-attachments/assets/ad892bbd-c6d8-4101-aa36-163a95ddd943" width=260/>
<img src="https://github.com/user-attachments/assets/414ad456-5eb4-4c58-a04c-c6704acbfe98" width=260/>
<img src="https://github.com/user-attachments/assets/ea49151f-b4e8-4f9f-a992-58ffb0cf71e7" width=260/>

---

## 🛠️ Tecnologias

- **Linguagem:** 100% Kotlin
- **UI:** Jetpack Compose
- **Design System:** Material Design 3
- **Networking:** Retrofit
- **API:** Open-Meteo
- **Geocoding:** Open-Meteo Geocoding API
- **Persistência de Dados:** Preferences DataStore
- **Gerenciamento de Estado:** ViewModel e StateFlow
- **Programação Assíncrona:** Kotlin Coroutines e Flow
- **Navegação:** Navigation Compose
- **Testes Unitários:** JUnit, Coroutines Test e Turbine

---

## License

```
The MIT License (MIT)

Copyright (c) 2026 Marcus Vinícius de Sá Pereira

Permission is hereby granted, free of charge, to any person obtaining a copy of
this software and associated documentation files (the "Software"), to deal in
the Software without restriction, including without limitation the rights to
use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies of
the Software, and to permit persons to whom the Software is furnished to do so,
subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS
FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR
COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER
IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN
CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
```
