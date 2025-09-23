# 🚰 Sistema Hidrômetro v2

Esse é o primeiro projeto da disciplina de Padrões de Projeto do curso de Engenharia de Computação do IFPB campus Campina Grande.

Sistema de simulação de hidrômetro desenvolvido em Java que simula a medição de consumo de água, considerando diferentes fluidos, vazões, eventos de falta d'água e interação do usuário em tempo real.

Para essa segunda versão, o simulador recebeu um painel de configuração interativo, permitindo ao usuário alterar a vazão de entrada durante a simulação. O painel também exibe o status da água (Normal/Falta) e a pressão atual, proporcionando uma experiência mais dinâmica e informativa.

Também foi implementada a geração de imagens do display do hidrômetro a cada atualização dos décimos e centésimos de litro, salvando essas imagens em um diretório especificado na configuração.

![painel](painel.png)
![display](image.png)

## 📋 Índice

- [Sobre o Projeto](#-sobre-o-projeto)
- [Funcionalidades](#-funcionalidades)
- [Estrutura do Projeto](#-estrutura-do-projeto)
- [Tecnologias](#️-tecnologias)
- [Como Executar](#-como-executar)
- [Configuração](#️-configuração)
- [Diagrama UML](#-diagrama-uml)
- [Arquitetura do Sistema](#-arquitetura-do-sistema)

## 🎯 Sobre o Projeto

O Sistema Hidrômetro é uma aplicação que simula o funcionamento de um hidrômetro real, incluindo:
- Medição de consumo através de canos de entrada e saída.
- Diferenciação de fluidos (água e ar) e seu impacto na medição.
- Simulação de eventos programados de falta d'água.
- Geração de imagens (`.jpeg`) do estado do hidrômetro a cada atualização no valor do centésimos + décimos de litros.
- Um display visual do medidor e um painel de controle interativo para alterar parâmetros da simulação em tempo real.

## ⚡ Funcionalidades

- ✅ **Simulação de Medição:** Cálculo de consumo baseado em vazão e pressão.
- ✅ **Diferenciação de Fluidos:** Suporte para `ÁGUA` e `AR`, com fator de contagem para o ar.
- ✅ **Eventos de Falta D'água:** Simula interrupções no fornecimento de água.
- ✅ **Display Visual:** Interface gráfica (`Swing`) que exibe o estado do hidrômetro em tempo real.
- ✅ **Painel de Controle Interativo:** Permite ao usuário alterar a vazão de entrada durante a simulação.
- ✅ **Status em Tempo Real:** O painel de controle exibe o status da água (Normal/Falta) e a pressão atual.
- ✅ **Geração de Imagens:** Salva uma imagem do display a cada segundo da simulação.
- ✅ **Configuração Flexível:** Parâmetros da simulação são carregados de um arquivo `config.json`.
- ✅ **Contador com Rolagem:** Suporte a contador que rola após atingir 999999.99 m³.
- ✅ **Simulação Temporizada:** Controle de duração da simulação com encerramento automático.

## 📁 Estrutura do Projeto

```
hidrometro_v1/
├── src/
│   ├── main/
│   │   ├── java/br/com/hidrometro/
│   │   │   ├── Main.java                    # Ponto de entrada da aplicação
│   │   │   ├── config/
│   │   │   │   └── Configuracao.java        # Gerenciamento de configurações
│   │   │   ├── core/
│   │   │   │   ├── Simulador.java           # Orquestrador da simulação (Observer)
│   │   │   │   ├── abstracts/
│   │   │   │   │   └── Cano.java            # Classe base para canos
│   │   │   │   ├── components/
│   │   │   │   │   ├── Hidrometro.java      # Componente principal
│   │   │   │   │   ├── CanoEntrada.java     # Cano de entrada do sistema
│   │   │   │   │   ├── CanoSaida.java       # Cano de saída do sistema
│   │   │   │   │   └── Medidor.java         # Lógica de medição
│   │   │   │   ├── events/
│   │   │   │   │   └── FaltaAgua.java       # Lógica de eventos de falta d'água
│   │   │   │   └── ui/
│   │   │   │       ├── Display.java         # UI do hidrômetro
│   │   │   │       ├── PainelControle.java  # UI de controle (Subject)
│   │   │   │       └── PainelControleObserver.java # Interface do Observer
│   │   │   ├── dto/
│   │   │   │   └── ConfiguracaoDTO.java     # Objeto de transferência de dados
│   │   │   └── utils/
│   │   │       └── TipoFluido.java          # Enum para tipos de fluidos
│   │   └── resources/
│   │       └── images/hidrometro.png
│   └── test/
├── config.json                              # Arquivo de configuração
└── README.md                                # Documentação do projeto
```

## 🛠️ Tecnologias

- **Java 21+**
- **Swing** para a interface gráfica
- **Jackson** para processamento de JSON
- **Gradle** para gerenciamento de dependências e build

## 🚀 Como Executar

### **Pré-requisitos:**
- **Java 21+** instalado e configurado no `PATH`.
- **Git** (para clonar o repositório).

### **Passos para execução:**

1.  **Clone o repositório**
    ```bash
    git clone https://github.com/joaopedrodevl/Simulador-Hidrometro
    cd Simulador-Hidrometro
    ```

2.  **Execute com Gradle Wrapper**

    **No Windows:**
    ```cmd
    # Compila o projeto e baixa as dependências
    gradlew.bat build
    
    # Executa a aplicação
    gradlew.bat run
    ```

    **No Linux/macOS:**
    ```bash
    # Garante permissão de execução para o wrapper
    chmod +x gradlew

    # Compila o projeto e baixa as dependências
    ./gradlew build
    
    # Executa a aplicação
    ./gradlew run
    ```
    Ao executar, duas janelas serão abertas: o **Display do Hidrômetro** e o **Painel de Controle**.

## ⚙️ Configuração

O sistema utiliza o arquivo `config.json` para definir os parâmetros iniciais da simulação:

```json
{
  "diametroCanoEntradaEmMilimetros": 20.0,
  "diametroCanoSaidaEmMilimetros": 20.0,
  "fatorPorcentagemArAConsiderar": 10,
  "vazaoEmLitrosPorSegundoEntrada": 2.0,
  "vazaoEmLitrosPorSegundoSaida": 2.0,
  "pressaoMinima": 1.0,
  "pressaoMaxima": 5.0,
  "quantasVezesDeveFaltarAguaPorDia": 1,
  "duracaoMinimaEmSegundosDaFaltaDeAgua": 2,
  "duracaoMaximaEmSegundosDaFaltaDeAgua": 5,
  "tempoSimulacaoEmSegundos": 30,
  "atualizarDisplayHidrometroEmSegundos": 1,
  "diretorioSalvarImagens": "./Medicoes_numeroMatricula"
}
```


## 📊 Diagrama UML

Desenvolvido com [Mermaid Live Editor](https://mermaid.live/)

```mermaid
classDiagram
    %% Definição das classes principais
    
    class Main {
        +main(args: String[]): void
        -getSimulador(configuracao: Configuracao): Simulador
    }
    
    class TipoFluido {
        <<enumeration>>
        AR
        AGUA
    }
    
    class ConfiguracaoDTO {
        <<record>>
        +diametroCanoEntradaEmMilimetros: double
        +diametroCanoSaidaEmMilimetros: double
        +fatorPorcentagemArAConsiderar: int
        +vazaoEmLitrosPorSegundoEntrada: double
        +vazaoEmLitrosPorSegundoSaida: double
        +pressaoMinima: double
        +pressaoMaxima: double
        +quantasVezesDeveFaltarAguaPorDia: int
        +duracaoMinimaEmSegundosDaFaltaDeAgua: int
        +duracaoMaximaEmSegundosDaFaltaDeAgua: int
        +tempoSimulacaoEmSegundos: int
        +atualizarDisplayHidrometroEmSegundos: int
        +diretorioSalvarImagens: String
    }
    
    class Configuracao {
        -objectMapper: ObjectMapper
        -configuracaoDTO: ConfiguracaoDTO
        +Configuracao(objectMapper: ObjectMapper)
        -carregaArquivo(): void
        +getConfiguracaoDTO(): ConfiguracaoDTO
    }
    
    class Cano {
        <<abstract>>
        #tipoFluido: TipoFluido
        #diametroMM: double
        #vazao: double
        #pressao: double
        +Cano(tipoFluido: TipoFluido, diametroMM: double, vazao: double, pressao: double)
        -validaInput(input: double, fieldName: String): double
        -validaVazao(vazao: double): double
        +getVazao(): double
        +getRaioEmMetros(): double
        +getDiametroCanoEmMetros(): double
        +getTipoFluido(): TipoFluido
        +setTipoFluido(tipoFluido: TipoFluido): void
        +getPressao(): double
        +setVazao(vazao: double): void
        +setPressao(pressao: double): void
    }
    
    class CanoEntrada {
        +CanoEntrada(tipoFluido: TipoFluido, diametroMM: double, vazao: double, pressao: double)
    }
    
    class CanoSaida {
        +CanoSaida(tipoFluido: TipoFluido, diametroMM: double, vazao: double, pressao: double)
    }
    
    class Medidor {
        -FATOR_AR_PORCENTAGEM: int
        -pressaoEntradaAnterior: double
        +Medidor(FATOR_AR_PORCENTAGEM: int)
        +calcularPassagemAgua(canoEntrada: CanoEntrada, canoSaida: CanoSaida): double
    }
    
    class Display {
        -imagemHidrometro: BufferedImage
        -digitos: String
        -nomeArquivoAnterior: String
        -digitoMilharM3: int
        -digitoCentenaM3: int
        -digitoDezenaM3: int
        -digitoUnidadeM3: int
        -digitoCentenaLitros: int
        -digitoDezenaLitros: int
        -ponteiroLitros: int
        -ponteiroDecimosLitro: int
        +Display()
        +atualizarValores(volumeTotalM3: double): void
        +getDisplayFormatado(): String
        #paintComponent(g: Graphics): void
        +posicaoPonteiros(g2d: Graphics2D, centerX: int, centerY: int, digito: int): void
        +salvarImagemDoDisplay(diretorio: String): void
    }
    
    class PainelControleObserver {
        <<interface>>
        +onVazaoEntradaAlterada(novaVazao: double): void
    }
    
    class PainelControle {
        -observers: List~PainelControleObserver~
        -inputVazao: JTextField
        -labelInfo: JLabel
        -botaoAtualizar: JButton
        -labelStatusAgua: JLabel
        -labelPressaoEntrada: JLabel
        +PainelControle(vazaoEntrada: double)
        -addListeners(): void
        +addObserver(observer: PainelControleObserver): void
        +removeObserver(observer: PainelControleObserver): void
        -notificarVazao(): void
        +atualizarInfo(texto: String): void
        +atualizarStatusSimulacao(emFaltaAgua: boolean, pressaoAtual: double): void
    }
    
    class FaltaAgua {
        -inicioEmSegundos: int
        -fimSegundos: int
        -faltasDeAgua: List~FaltaAgua~
        -random: Random
        +FaltaAgua(inicioEmSegundos: int, duracaoEmSegundos: int)
        +gerarFaltaDeAgua(vezes: int, duracaoMinimaEmSegundos: int, duracaoMaximaEmSegundos: int): void
        +getFaltasDeAgua(): List~FaltaAgua~
        +getInicioEmSegundos(): int
        +getFimSegundos(): int
    }
    
    class Hidrometro {
        -canoEntrada: CanoEntrada
        -canoSaida: CanoSaida
        -medidor: Medidor
        -display: Display
        -valorPassagemAguaTotalAtual: double
        -tempoAtualSegundos: int
        -emFaltaAgua: boolean
        -contadorRolado: int
        -LIMITE_M3: double
        +Hidrometro(canoEntrada: CanoEntrada, canoSaida: CanoSaida, medidor: Medidor, display: Display)
        +medir(faltaAguaListAgua: List~FaltaAgua~): void
        +getDisplay(): Display
        +getValorPassagemAguaTotalAtual(): double
        +getCanoEntrada(): CanoEntrada
        +emFaltaDeAgua(): boolean
    }
    
    class Simulador {
        -configuracao: Configuracao
        -hidrometro: Hidrometro
        -eventoFaltaAgua: FaltaAgua
        -painelControle: PainelControle
        -frame: JFrame
        +Simulador(configuracao: Configuracao, hidrometro: Hidrometro, painelControle: PainelControle)
        +execute(): void
        +onVazaoEntradaAlterada(novaVazao: double): void
    }
    
    %% Relacionamentos de Herança
    Cano <|-- CanoEntrada
    Cano <|-- CanoSaida
    
    %% Relacionamentos de Implementação
    PainelControleObserver <|.. Simulador
    
    %% Relacionamentos de Composição (com cardinalidades)
    Hidrometro "1" *-- "1" CanoEntrada : contém
    Hidrometro "1" *-- "1" CanoSaida : contém
    Hidrometro "1" *-- "1" Medidor : contém
    Hidrometro "1" *-- "1" Display : contém
    
    Simulador "1" *-- "1" Configuracao : contém
    Simulador "1" *-- "1" Hidrometro : contém
    Simulador "1" *-- "1" FaltaAgua : contém
    Simulador "1" *-- "1" PainelControle : contém
    
    Configuracao "1" *-- "1" ConfiguracaoDTO : contém
    
    %% Relacionamentos de Agregação (com cardinalidades)
    PainelControle "1" o-- "0..*" PainelControleObserver : observa
    
    %% Relacionamentos de Dependência (com cardinalidades)
    Cano "1" ..> "1" TipoFluido : usa
    Medidor "1" ..> "1" CanoEntrada : usa para cálculo
    Medidor "1" ..> "1" CanoSaida : usa para cálculo
    Medidor "1" ..> "1" TipoFluido : usa
    Hidrometro "1" ..> "0..*" FaltaAgua : usa em medir()
    Main "1" ..> "1" Configuracao : cria
    Main "1" ..> "1" Simulador : cria e executa
```

**Legenda das Cardinalidades:**
- `1` = exatamente um
- `0..*` = zero ou muitos  
- `1..*` = um ou muitos

## 🏛️ Arquitetura do Sistema

A aplicação é dividida em camadas para separar as responsabilidades:

1.  **Camada de Apresentação (`ui/`)**: Responsável pela interface com o usuário.
    -   `Display`: Mostra o hidrômetro com dígitos e ponteiros visuais.
    -   `PainelControle`: Permite a interação do usuário e exibe status em tempo real.

2.  **Camada de Negócio/Core (`core/`)**: Contém a lógica principal da simulação.
    -   `Simulador`: Orquestra o tempo, eventos e coordena a simulação.
    -   `Hidrometro`: Modela o objeto principal, gerencia estado e medições.
    -   `Medidor`: Encapsula os algoritmos de cálculo de volume e pressão.

3.  **Camada de Domínio (`components/`, `abstracts/`, `utils/`, `events/`)**: Modela os objetos e conceitos do problema.
    -   `Cano`, `CanoEntrada`, `CanoSaida`: Representam os componentes físicos do sistema.
    -   `TipoFluido`: Define os tipos de fluido possíveis (ÁGUA/AR).
    -   `FaltaAgua`: Gerencia eventos de interrupção no fornecimento.

4.  **Camada de Infraestrutura/Dados (`config/`, `dto/`)**: Lida com a persistência e o transporte de dados.
    -   `Configuracao`: Carrega e gerencia o arquivo `config.json`.
    -   `ConfiguracaoDTO`: Record imutável para transportar dados de configuração.

### **Fluxo de Execução:**

1. **Inicialização**: `Main` carrega configurações e cria todas as dependências.
2. **Setup**: `Simulador` configura timers e eventos de falta d'água.
3. **Execução**: Loop principal atualiza medições, display e UI a cada segundo.
4. **Interação**: `PainelControle` permite alteração de parâmetros em tempo real.
5. **Finalização**: Simulação encerra automaticamente após tempo configurado.

---

*Desenvolvido como projeto para a disciplina de Padrões de Projeto em Java 21+*