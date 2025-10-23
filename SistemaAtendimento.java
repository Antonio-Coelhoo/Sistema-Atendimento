import java.util.Scanner;

// =============================
// Classe Elemento para Solicitação
// =============================
class Solicitacao {
    String id;
    String descricao;
    String dataHora;

    Solicitacao(String id, String descricao, String dataHora) {
        this.id = id;
        this.descricao = descricao;
        this.dataHora = dataHora;
    }

    void exibir() {
        System.out.println("ID: " + id + " | Descrição: " + descricao + " | Data/Hora: " + dataHora);
    }
}

// =============================
// Classe Elemento para Cliente
// =============================
class Cliente {
    String nome;
    String identificacao;
    String motivo;

    Cliente(String nome, String identificacao, String motivo) {
        this.nome = nome;
        this.identificacao = identificacao;
        this.motivo = motivo;
    }

    void exibir() {
        System.out.println("Nome: " + nome + " | ID: " + identificacao + " | Motivo: " + motivo);
    }
}

// =============================
// Nó genérico da lista encadeada
// =============================
class NodeSolicitacao {
    Solicitacao dado;
    NodeSolicitacao proximo;

    NodeSolicitacao(Solicitacao dado) {
        this.dado = dado;
        this.proximo = null;
    }
}

class NodeCliente {
    Cliente dado;
    NodeCliente proximo;

    NodeCliente(Cliente dado) {
        this.dado = dado;
        this.proximo = null;
    }
}

// =============================
// Implementação da Pilha (Histórico de Solicitações)
// =============================
class Pilha {
    private NodeSolicitacao topo = null;

    void push(Solicitacao nova) {
        NodeSolicitacao novoNo = new NodeSolicitacao(nova);
        novoNo.proximo = topo;
        topo = novoNo;
        System.out.println("Solicitação adicionada ao histórico!");
    }

    void pop() {
        if (estaVazia()) {
            System.out.println("Histórico vazio. Nada a remover.");
        } else {
            System.out.println("Removendo solicitação do histórico:");
            topo.dado.exibir();
            topo = topo.proximo;
        }
    }

    boolean estaVazia() {
        return topo == null;
    }

    void exibir() {
        if (estaVazia()) {
            System.out.println("Histórico vazio!");
            return;
        }
        System.out.println("=== Histórico de Solicitações ===");
        NodeSolicitacao atual = topo;
        while (atual != null) {
            atual.dado.exibir();
            atual = atual.proximo;
        }
    }
}

// =============================
// Implementação da Fila (Ordem de Atendimento)
// =============================
class Fila {
    private NodeCliente frente = null;
    private NodeCliente tras = null;

    void enfileirar(Cliente novo) {
        NodeCliente novoNo = new NodeCliente(novo);
        if (tras == null) {
            frente = tras = novoNo;
        } else {
            tras.proximo = novoNo;
            tras = novoNo;
        }
        System.out.println("Cliente adicionado à fila!");
    }

    void desenfileirar() {
        if (estaVazia()) {
            System.out.println("Fila vazia. Nenhum cliente a atender.");
            return;
        }
        System.out.println("Atendendo cliente:");
        frente.dado.exibir();
        frente = frente.proximo;
        if (frente == null) {
            tras = null;
        }
    }

    boolean estaVazia() {
        return frente == null;
    }

    void exibir() {
        if (estaVazia()) {
            System.out.println("Fila vazia!");
            return;
        }
        System.out.println("=== Fila de Atendimento ===");
        NodeCliente atual = frente;
        while (atual != null) {
            atual.dado.exibir();
            atual = atual.proximo;
        }
    }
}

// =============================
// Classe Principal (Menu)
// =============================
public class SistemaAtendimento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pilha historico = new Pilha();
        Fila fila = new Fila();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1 - Adicionar Solicitação ao Histórico (Pilha)");
            System.out.println("2 - Remover Solicitação do Histórico");
            System.out.println("3 - Exibir Histórico de Solicitações");
            System.out.println("4 - Adicionar Cliente à Fila");
            System.out.println("5 - Atender Próximo Cliente");
            System.out.println("6 - Exibir Fila de Atendimento");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                opcao = -1;
            }

            switch (opcao) {
                case 1:
                    System.out.print("ID da solicitação: ");
                    String id = sc.nextLine();
                    System.out.print("Descrição: ");
                    String desc = sc.nextLine();
                    System.out.print("Data e Hora: ");
                    String dataHora = sc.nextLine();
                    historico.push(new Solicitacao(id, desc, dataHora));
                    break;
                case 2:
                    historico.pop();
                    break;
                case 3:
                    historico.exibir();
                    break;
                case 4:
                    System.out.print("Nome do cliente: ");
                    String nome = sc.nextLine();
                    System.out.print("Identificação: ");
                    String identificacao = sc.nextLine();
                    System.out.print("Motivo do atendimento: ");
                    String motivo = sc.nextLine();
                    fila.enfileirar(new Cliente(nome, identificacao, motivo));
                    break;
                case 5:
                    fila.desenfileirar();
                    break;
                case 6:
                    fila.exibir();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}
