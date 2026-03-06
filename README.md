# 🔧 Refatoração DIP

---

## 📖 Contextualização

A **TechStore** possui um serviço que permite aos usuários recuperarem suas senhas.  
Atualmente, o sistema envia o link de recuperação exclusivamente via **E-mail**, utilizando uma integração direta com um servidor **SMTP**.

---

## ❌ O Problema: Violação do DIP

A classe de alto nível **`RecuperadorDeSenha`** depende diretamente da classe de baixo nível **`ServicoEmail`**.

### ⚠️ Problemas causados por esse design

**Acoplamento rígido**

Se a empresa decidir enviar a recuperação de senha por **SMS** ou **WhatsApp**, o desenvolvedor terá que modificar diretamente o código da classe `RecuperadorDeSenha`.

**Dificuldade de testes**

Não é possível testar a classe `RecuperadorDeSenha` sem realmente tentar enviar um e-mail, pois a dependência é **instanciada dentro da própria classe**.

---

## 🧩 Mau Design

A classe `RecuperadorDeSenha` apresenta um mau design porque está **fortemente acoplada** à classe concreta `ServicoEmail`.

Isso acontece porque ela:

- **Declara diretamente** a classe `ServicoEmail`
- **Instancia a dependência internamente** utilizando `new ServicoEmail()`

### 🚨 Consequências

- **Baixa flexibilidade**  
  Qualquer mudança no serviço de envio (por exemplo, SMS ou outro meio) exige alteração na classe `RecuperadorDeSenha`.

- **Dificuldade de testes**  
  Não é possível substituir facilmente o serviço de e-mail por um **mock** ou outra implementação.

- **Alto acoplamento**  
  A regra de negócio passa a depender de um **detalhe de implementação**.

Esse problema viola o **Dependency Inversion Principle (DIP)**, que diz que:

> Módulos de alto nível não devem depender de módulos de baixo nível.  
> Ambos devem depender de **abstrações (interfaces)**.

---

## ✅ Solução

Para resolver esse problema, foi criada uma **interface `Comunicador`**, que define o método:

```java
void enviar(String mensagem);
```

Assim, ao invés da classe `RecuperadorDeSenha` depender diretamente da classe concreta `ServicoEmail`, ela passa a depender da **interface `Comunicador`**.

Dessa forma, qualquer classe que implemente essa interface pode ser utilizada, como por exemplo:

- `ServicoEmail`
- `ServicoSMS`
- `ServicoWhatsApp`

---

## 🚀 Benefícios da Refatoração

- **Baixo acoplamento**
- **Maior flexibilidade**
- **Facilidade para testes**
- **Maior escalabilidade do sistema**

Agora a classe `RecuperadorDeSenha` pode receber qualquer implementação de `Comunicador` sem precisar alterar sua lógica interna.
