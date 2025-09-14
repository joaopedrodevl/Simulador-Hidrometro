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

```mermaid
classDiagram
    direction TB

    class Main {
        +main(String[] args)
        -getSimulador(Configuracao): Simulador
    }

    class Simulador {
        <<Observer>>
        -configuracao: Configuracao
        -hidrometro: Hidrometro
        -eventoFaltaAgua: FaltaAgua
        -painelControle: PainelControle
        -frame: JFrame
        +execute()
        +onVazaoEntradaAlterada(double)
    }

    class PainelControle {
        <<Subject>>
        -observers: List~PainelControleObserver~
        -inputVazao: JTextField
        -botaoAtualizar: JButton
        -labelInfo: JLabel
        -labelStatusAgua: JLabel
        -labelPressaoEntrada: JLabel
        +addObserver(PainelControleObserver)
        +removeObserver(PainelControleObserver)
        -notificarVazao()
        +atualizarInfo(String)
        +atualizarStatusSimulacao(boolean, double)
        -addListeners()
    }

    class PainelControleObserver {
        <<interface>>
        +onVazaoEntradaAlterada(double)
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
        +medir(List~FaltaAgua~)
        +emFaltaDeAgua(): boolean
        +getCanoEntrada(): CanoEntrada
        +getDisplay(): Display
        +getValorPassagemAguaTotalAtual(): double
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
        +atualizarValores(double)
        +getDisplayFormatado(): String
        +salvarImagemDoDisplay(String)
        +posicaoPonteiros(Graphics2D, int, int, int)
        #paintComponent(Graphics)
    }

    class Cano {
        <<abstract>>
        -tipoFluido: TipoFluido
        -diametroMM: double
        -vazao: double
        -pressao: double
        +getVazao(): double
        +getRaioEmMetros(): double
        +getDiametroCanoEmMetros(): double
        +getTipoFluido(): TipoFluido
        +getPressao(): double
        +setVazao(double)
        +setPressao(double)
        +setTipoFluido(TipoFluido)
        -validaInput(double, String): double
        -validaVazao(double): double
    }

    class CanoEntrada {
        +CanoEntrada(TipoFluido, double, double, double)
    }

    class CanoSaida {
        +CanoSaida(TipoFluido, double, double, double)
    }

    class Medidor {
        -FATOR_AR_PORCENTAGEM: int
        -pressaoEntradaAnterior: double
        +calcularPassagemAgua(CanoEntrada, CanoSaida): double
    }

    class FaltaAgua {
        -inicioEmSegundos: int
        -fimSegundos: int
        -faltasDeAgua: List~FaltaAgua~
        -random: Random
        +gerarFaltaDeAgua(int, int, int)
        +getFaltasDeAgua(): List~FaltaAgua~
        +getInicioEmSegundos(): int
        +getFimSegundos(): int
    }

    class Configuracao {
        -objectMapper: ObjectMapper
        -configuracaoDTO: ConfiguracaoDTO
        +getConfiguracaoDTO(): ConfiguracaoDTO
        -carregaArquivo()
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

    class TipoFluido {
        <<enumeration>>
        AR
        AGUA
    }

    %% Relacionamentos
    Main ..> Simulador : "cria e executa"
    Main ..> Configuracao : "cria"

    Simulador ..|> PainelControleObserver : "implementa"
    Simulador *-- "1" Hidrometro : "controla"
    Simulador *-- "1" Configuracao : "usa"
    Simulador *-- "1" PainelControle : "interage com"
    Simulador *-- "1" FaltaAgua : "cria evento"

    PainelControle --|> JFrame : "herda"
    PainelControle o-- "0..*" PainelControleObserver : "notifica"

    Hidrometro *-- "1" CanoEntrada : "possui"
    Hidrometro *-- "1" CanoSaida : "possui"
    Hidrometro *-- "1" Medidor : "possui"
    Hidrometro *-- "1" Display : "possui"
    Hidrometro ..> FaltaAgua : "usa em medir()"

    Display --|> JPanel : "herda"
    CanoEntrada --|> Cano : "herda"
    CanoSaida --|> Cano : "herda"
    Cano ..> TipoFluido : "usa"
    Configuracao ..> ConfiguracaoDTO : "contém"
    Configuracao ..> ObjectMapper : "usa"
```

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