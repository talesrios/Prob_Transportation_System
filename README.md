# Trabalho Prático 1 - Resolução de Problemas com Grafos (Unidade 3)

**Problema:** UVA 11228 - Transportation system  
**Link:** [https://onlinejudge.org/index.php?option=onlinejudge&page=show_problem&problem=2169](https://onlinejudge.org/index.php?option=onlinejudge&page=show_problem&problem=2169)  
**Grupo G:** Tales Rodrigues da Costa Sales Rios, Pedro Nobre Costa e Gustavo Gurgel Do Patrocinio  
**Linguagem Utilizada:** Java

---

## Como executar a solução

O repositório é autocontido e não utiliza pacotes (`packages`), para manter compatibilidade com o UVA Online Judge.

**Nota sobre a leitura dos dados:** O código-fonte não possui o nome do ficheiro `.txt` escrito no seu interior. Ele realiza a leitura dos dados através da **Entrada Padrão** (`System.in`). Fizemos isto de propósito porque plataformas como o UVA injetam os casos de teste diretamente na entrada padrão e resultariam num *Runtime Error* se tentássemos ler um ficheiro local. Para testar no computador, utilizamos a técnica de **pipe** no terminal, que lê o ficheiro e o "injeta" no programa como se fosse digitado pelo utilizador.

---

### Passo a Passo

**1. Pré-requisito:** Certifique-se de ter o **Java (JDK)** instalado na sua máquina.

**2. Navegue até a pasta do código-fonte:**
```bash
cd src/
```

**3. Compile o código-fonte:**
```bash
javac Main.java
```
Este comando chama o compilador Java (`javac`) e transforma o ficheiro `Main.java` em bytecode (`Main.class`), que é o formato executável pela JVM.

---

### Executar o programa

Estando dentro da pasta `src/`, utilize o comando correspondente ao seu ambiente:

---

#### Terminal do VS Code (Windows) — PowerShell

O terminal integrado do VS Code no Windows usa **PowerShell** por padrão. Neste ambiente, o operador `<` **não é suportado**. Utilize o pipe com `cat`:

```powershell
cat ../Dados/entrada_do_problema.txt | java Main
```

---

#### PowerShell (fora do VS Code)

O comportamento é idêntico ao terminal do VS Code no Windows. Use o mesmo comando:

```powershell
cat ../Dados/entrada_do_problema.txt | java Main
```

---

#### Terminal do VS Code (macOS) — zsh/bash

No macOS, o terminal do VS Code usa **zsh** (ou bash em versões mais antigas). Ambos os métodos funcionam:

```bash
# Opção A — pipe
cat ../Dados/entrada_do_problema.txt | java Main

# Opção B — redirecionamento (também funciona no macOS)
java Main < ../Dados/entrada_do_problema.txt
```

---

### Resumo

| Ambiente | Comando recomendado |
|---|---|
| VS Code no Windows (PowerShell) | `cat ../Dados/entrada_do_problema.txt \| java Main` |
| PowerShell standalone | `cat ../Dados/entrada_do_problema.txt \| java Main` |
| VS Code no macOS (zsh/bash) | `cat ../Dados/entrada_do_problema.txt \| java Main` |
| Terminal nativo do macOS | `java Main < ../Dados/entrada_do_problema.txt` |
