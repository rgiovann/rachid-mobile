# Rachid Rateio Inteligente

Aplicativo Android desenvolvido em Java com **Android SDK**.  
O objetivo do app é gerenciar participantes de um rateio, permitindo cadastrar, editar, excluir e listar informações como nome, e-mail, sexo, faixa etária e se está isento de pagamento.  
NOTA: WIP

---

## Funcionalidades

- Cadastro de participantes com:
  - Nome
  - E-mail (com validação)
  - Sexo (masculino/feminino)
  - Faixa etária
  - Status de isenção

- Listagem de participantes com opções de ordenação:
  - Crescente/decrescente por nome
  - Preferências salvas em `SharedPreferences`

- Edição e exclusão de participantes  
- Persistência simples via `SharedPreferences`  
- Internacionalização pronta: todas as strings estão externalizadas em `strings.xml`  

---

## Tecnologias utilizadas

- Java (Android SDK)
- AndroidX (AppCompat, ConstraintLayout, etc.)
- ListView + Adapter
- SharedPreferences para preferências do usuário
- Toast API para mensagens ao usuário
- Layouts responsivos com ConstraintLayout

---

## Estrutura do projeto

```

app/
├── java/br/edu/utfpr/rgiovann/rachid\_rateio\_inteligente/
│    ├── Participante.java
│    ├── ParticipanteAdapter.java
│    ├── TelaListaParticipantesActivity.java
│    ├── TelaParticipanteActivity.java
│    ├── SobreActivity.java
│    └── Sexo.java
│
└── res/
├── layout/         # Layouts XML
├── menu/           # Menus do app
├── values/strings  # Strings para i18n
└── drawable/       # Logos e ícones

````

---

## Como executar

1. Clone este repositório:
   ```bash
   git clone https://github.com/seu-usuario/rachid-rateio-inteligente.git
   ```

2. Abra o projeto no **Android Studio**
3. Construa e rode em um emulador ou dispositivo físico Android (API 24+)

## Créditos

Desenvolvido por **Giovanni L. Rozza** durante a pós-graduação em **Especialização Java – UTFPR**.
 
## Licença

Este projeto é distribuído sob a licença **MIT**.
Sinta-se livre para usar, modificar e compartilhar.
