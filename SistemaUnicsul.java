import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SistemaUnicsul {

  
    static class Aluno {
        String nome;

        public Aluno(String nome) {
            this.nome = nome;
        }

        public String getNome() {
            return nome;
        }
    }

    static class No {
        Aluno aluno;
        No esquerda, direita;

        No(Aluno aluno) {
            this.aluno = aluno;
            esquerda = direita = null;
        }
    }

    private No raiz;

    public void inserir(Aluno aluno) {
        raiz = inserirRecursivo(raiz, aluno);
    }

    private No inserirRecursivo(No atual, Aluno aluno) {
        if (atual == null) {
            return new No(aluno);
        }
        if (aluno.getNome().compareToIgnoreCase(atual.aluno.getNome()) < 0) {
            atual.esquerda = inserirRecursivo(atual.esquerda, aluno);
        } else if (aluno.getNome().compareToIgnoreCase(atual.aluno.getNome()) > 0) {
            atual.direita = inserirRecursivo(atual.direita, aluno);
        }
        return atual;
    }

    public Aluno buscar(String nome) {
        return buscarRecursivo(raiz, nome);
    }

    private Aluno buscarRecursivo(No atual, String nome) {
        if (atual == null) {
            return null; 
        }
        if (nome.equalsIgnoreCase(atual.aluno.getNome())) {
            return atual.aluno; 
        }
        if (nome.compareToIgnoreCase(atual.aluno.getNome()) < 0) {
            return buscarRecursivo(atual.esquerda, nome);
        } else {
            return buscarRecursivo(atual.direita, nome);
        }
    }
    
    public List<String> getAlunosEmOrdem() {
        List<String> lista = new ArrayList<>();
        emOrdemRecursivo(raiz, lista);
        return lista;
    }
    
    private void emOrdemRecursivo(No atual, List<String> lista) {
        if (atual != null) {
            emOrdemRecursivo(atual.esquerda, lista);
            lista.add(atual.aluno.getNome());
            emOrdemRecursivo(atual.direita, lista);
        }
    }

    public static void main(String[] args) {
        Map<String, SistemaUnicsul> campi = new HashMap<>();
        String[] nomesDosCampus = {
            "Anália Franco", "Guarulhos", "Liberdade",
            "Paulista", "São Miguel", "Santo Amaro", "Villa Lobos"
        };
        
        for(String nomeCampus : nomesDosCampus) {
            campi.put(nomeCampus, new SistemaUnicsul());
        }
        
        while (true) {
            String[] opcoesMenu = {"1) Cadastrar Aluno", "2) Localizar Aluno", "3) Listar Alunos do Campus", "Sair"};
            
            int escolha = JOptionPane.showOptionDialog(
                null, 
                "Selecione uma opção:", 
                "Menu Principal - UNICSUL",
                JOptionPane.DEFAULT_OPTION, 
                JOptionPane.INFORMATION_MESSAGE, 
                null, 
                opcoesMenu, 
                opcoesMenu[0]
            );

            switch (escolha) {
                case 0: 
                    String nomeAluno = JOptionPane.showInputDialog("Digite o nome do aluno:");
                    if (nomeAluno == null || nomeAluno.trim().isEmpty()) break;

                    boolean existe = false;
                    for (SistemaUnicsul arvore : campi.values()) {
                        if (arvore.buscar(nomeAluno) != null) {
                            existe = true;
                            break;
                        }
                    }

                    if (existe) {
                        JOptionPane.showMessageDialog(null, "Erro: Aluno já cadastrado no sistema!", "Erro", JOptionPane.ERROR_MESSAGE);
                    } else {
                        String campusEscolhido = (String) JOptionPane.showInputDialog(null, "Escolha o campus:",
                                "Seleção de Campus", JOptionPane.QUESTION_MESSAGE, null, nomesDosCampus, nomesDosCampus[0]);
                        
                        if (campusEscolhido != null) {
                            campi.get(campusEscolhido).inserir(new Aluno(nomeAluno));
                            JOptionPane.showMessageDialog(null, "Aluno cadastrado com sucesso!");
                        }
                    }
                    break;
                    
                case 1: 
                    String nomeBusca = JOptionPane.showInputDialog("Digite o nome do aluno a localizar:");
                    if (nomeBusca == null || nomeBusca.trim().isEmpty()) break;
                    
                    String campusEncontrado = null;
                    for (String nomeCampus : nomesDosCampus) {
                        if (campi.get(nomeCampus).buscar(nomeBusca) != null) {
                            campusEncontrado = nomeCampus;
                            break;
                        }
                    }
                    
                    if (campusEncontrado != null) {
                        JOptionPane.showMessageDialog(null, "Aluno '" + nomeBusca + "' encontrado no campus: " + campusEncontrado);
                    } else {
                        JOptionPane.showMessageDialog(null, "Aluno não localizado.", "Aviso", JOptionPane.WARNING_MESSAGE);
                    }
                    break;

                case 2: 
                    String campusListar = (String) JOptionPane.showInputDialog(null, "Escolha o campus para listar os alunos:",
                            "Listar Alunos", JOptionPane.QUESTION_MESSAGE, null, nomesDosCampus, nomesDosCampus[0]);
                    
                    if (campusListar != null) {
                        List<String> alunos = campi.get(campusListar).getAlunosEmOrdem();
                        
                        if (alunos.isEmpty()) {
                            JOptionPane.showMessageDialog(null, "Nenhum aluno cadastrado neste campus.");
                        } else {
                            StringBuilder lista = new StringBuilder("Alunos do Campus " + campusListar + ":\n\n");
                            for (String nome : alunos) {
                                lista.append("- ").append(nome).append("\n");
                            }
                            JOptionPane.showMessageDialog(null, lista.toString());
                        }
                    }
                    break;

                case 3: 
                case -1: 
                    System.exit(0);
                    break;
            }
        }
    }
}