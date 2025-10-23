public class App {
    public static void main(String[] args) throws Exception {
        Carro carro = new Carro();
        Funcionario funcionario = new Funcionario();
        Servico servico = new Servico();

        boolean continuaMenu=true;
        boolean continuaMecanica=true;
        boolean continuaBorracharia=true;
        int opcaoPrincipal=0;
        int opcaoMecanica=0;
        int opcaoBorracharia=0;

        funcionario.setNome("Henrique Camargo");
        funcionario.setCpf("123.456.789-00");
        funcionario.setIDGerente("G-001");

        do { 
            continuarMenu=true;
            continuarMecanica=true;
            continuarBorracharia=true;

            print(1-Mecânica geral);
            print(2-Borracharia);
            print(0-Sair);
            print(resposta:);
            scanner(opcaoPrincipal);
            switch(opcaoPrincipal){
                case 1:
                    print(1-Novo servico);
                    print(2-Listar Histórico);
                    print(3-Atualizar servico);
                    print(4-Excluir servico);
                    print(0-Sair);
                    print(resposta:);
                    scanner(opcaoMecanica);
                    if(opcaoMecanica==1){
                        Servico.Contrato_novo_servico();
                    }else if(opcaoMecanica==2){
                        Servico.Busca_servico_nome();
                    }else if(opcaoMecanica==3){
                        Servico.Atualiza_servico();
                    }else if(opcaoMecanica==4){
                        Servico.Excluir_servico();
                    }else if(opcaoMecanica==0){
                        print(voltando ao menu);
                        continuarMecanica=false;
                    }else{
                        print(opção inválida);
                    }
                break;

                case 2:
                while(opcaoBorracharia){
                    print(1-Novo servico);
                    print(2-Listar Histórico);
                    print(3-Atualizar servico);
                    print(4-Excluir servico);
                    print(0-Sair);
                    print(resposta:);
                    scanner(opcaoBorracharia);
                    if(opcaoBorracharia==1){
                        Servico.Contrato_novo_servico();
                    }else if(opcaoBorracharia==2){
                        Servico.Busca_servico_nome();
                    }else if(opcaoBorracharia==3){
                        Servico.Atualiza_servico();
                    }else if(opcaoBorracharia==4){
                        Servico.Excluir_servico();
                    }else if(opcaoBorracharia==0){
                        print(voltando ao menu);
                        continuarBorracharia=false;
                    }else{
                        print(opção inválida);
                    }
                }
                break;

                case 0:
                    print(saindo da execucao);
                    continuaMenu=false;
                break;

                default:
                    print(opção inválida);
            }
        }while (continuaMenu);
    }
}