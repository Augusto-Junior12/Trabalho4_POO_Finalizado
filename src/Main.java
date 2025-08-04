import exceptions.AcessoNegadoException;
import exceptions.EmailInvalidoException;
import exceptions.SenhaInvalidaException;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Criamos o controlador de acessos, que gerencia pessoas, áreas e logs
        ControladorAcessos controlador = new ControladorAcessos();

        // Caminhos para arquivos CSV (ajuste conforme sua máquina)
        String arquivoPessoas = "pessoas.csv";
        String arquivoAreas = "areas.csv";
        String arquivoRelatorio = "relatorio_acessos.txt";

        // Carregamento de dados de pessoas e áreas a partir de arquivos
        controlador.carregarPessoas(arquivoPessoas);
        controlador.carregarAreas(arquivoAreas);

        Scanner scanner = new Scanner(System.in);

        // Simulação de tentativas de acesso via console
        System.out.println("=== SISTEMA DE CONTROLE DE ACESSOS ===");
        boolean continuar = true;

        while (continuar) {
            try {
                // Solicita dados do usuário
                System.out.print("\nInforme seu ID: ");
                String id = scanner.nextLine();

                System.out.print("Informe seu email: ");
                String email = scanner.nextLine();

                System.out.print("Informe sua senha: ");
                String senha = scanner.nextLine();

                System.out.print("Informe a área que deseja acessar: ");
                String area = scanner.nextLine();

                // Valida e registra tentativa de acesso
                controlador.validarERegistrarAcesso(id, email, senha, area);

            } catch (EmailInvalidoException e) {
                System.out.println("❌ Erro: " + e.getMessage());
            } catch (SenhaInvalidaException e) {
                System.out.println("❌ Erro: " + e.getMessage());
            } catch (AcessoNegadoException e) {
                System.out.println("🚫 Acesso negado: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("⚠️ Erro inesperado: " + e.getMessage());
            }

            // Pergunta ao usuário se deseja continuar
            System.out.print("\nDeseja realizar outra tentativa de acesso? (s/n): ");
            String resposta = scanner.nextLine();
            if (!resposta.equalsIgnoreCase("s")) {
                continuar = false;
            }
        }

        // Mostra estatísticas usando Stream API
        System.out.println("\n=== ESTATÍSTICAS ===");

        // Filtra acessos permitidos
        List<LogAcesso> acessosPermitidos = controlador.filtrarPorResultado("Permitido");
        System.out.println("Acessos permitidos: " + acessosPermitidos.size());

        // Filtra acessos negados
        List<LogAcesso> acessosNegados = controlador.filtrarPorResultado("Negado");
        System.out.println("Acessos negados: " + acessosNegados.size());

        // Conta tentativas por pessoa
        Map<String, Long> tentativasPorPessoa = controlador.contarTentativasPorPessoa();
        System.out.println("\nTentativas de acesso por pessoa:");
        tentativasPorPessoa.forEach((pessoa, tentativas) ->
                System.out.println(pessoa + " -> " + tentativas + " tentativas"));

        // Exporta relatório de acessos em arquivo de texto
        controlador.salvarRelatorio(arquivoRelatorio);
        System.out.println("\n📄 Relatório de acessos salvo em: " + arquivoRelatorio);

        scanner.close();
        System.out.println("\n✅ Sistema encerrado.");
    }
}
