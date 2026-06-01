package com.monitoramento_agua.App;

import com.monitoramento_agua.model.PontoColeta;
import com.monitoramento_agua.model.TipoPonto;
import com.monitoramento_agua.service.PontoColetaService;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Component
public class menuConsole {

    private final PontoColetaService pontoColetaService;
    private Scanner scanner = new Scanner(System.in);

    public menuConsole(PontoColetaService pontoColetaService) {
        this.pontoColetaService = pontoColetaService;
    }

    static void cabecalho() {
        System.out.println("=====================================");
        System.out.println("   Monitoramento de Qualidade da Água  ");
        System.out.println("=====================================");
    }

    int menu() {
        cabecalho();
        System.out.println("1. Cadastrar Ponto de Coleta");
        System.out.println("2. Listar Pontos de Coleta");
        System.out.println("3. Atualizar Ponto de Coleta");
        System.out.println("4. Deletar Ponto de Coleta");
        System.out.println("5. Sair");
        return lerInteiro("Escolha uma opção: ");
    }

    TipoPonto tipoPonto() {
        while (true) {
            try {
                System.out.println("Tipo do Ponto de Coleta: ");
                System.out.println("1. NASCENTE");
                System.out.println("2. VEREDA");
                System.out.println("3. CORREGO");
                System.out.println("4. LAGORASO");
                System.out.println("5. OLHODAGUA");
                System.out.println("6. OUTRO");

                int opcao = lerInteiro("Digite a opção: ");
                switch (opcao) {
                    case 1:
                        return TipoPonto.NASCENTE;
                    case 2:
                        return TipoPonto.VEREDA;
                    case 3:
                        return TipoPonto.CORREGO;
                    case 4:
                        return TipoPonto.LAGORASO;
                    case 5:
                        return TipoPonto.OLHODAGUA;
                    case 6:
                        return TipoPonto.OUTRO;
                    default:
                        System.out.println(" Opção inválida, tente novamente.");
                }
            } catch (Exception e) {
                System.out.println(" Erro ao ler tipo do ponto. Tente novamente.");
            }
        }
    }

    int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

   double lerDouble(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(" Entrada inválida. Digite um número decimal (ex: 25.5).");
            }
        }
    }
    
   double lerDoubleComLimites(String mensagem, double min, double max, String erro) {
        while (true) {
            double valor = lerDouble(mensagem); // Usa o seu método com try-catch
            if (valor >= min && valor <= max) {
                return valor;
            }
            System.out.println(erro);
        }
    }

    Double lerDoubleOpcional(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                String valor = scanner.nextLine().trim();
                if (valor.isEmpty()) {
                    return null;
                }
                return Double.parseDouble(valor);
            } catch (NumberFormatException e) {
                System.out.println(" Entrada inválida. Digite um número decimal ou deixe em branco.");
            }
        }
    }

    int lerInteiroComLimites(String mensagem, int min, int max, String erro) {
        while (true) {
            int valor = lerInteiro(mensagem);
            if (valor >= min && valor <= max) {
                return valor;
            }
            System.out.println(erro);
        }
    }

    String lerString(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String valor = scanner.nextLine().trim();
            if (!valor.isEmpty()) {
                return valor;
            }
            System.out.println(" Campo não pode estar vazio.");
        }
    }

    LocalDate lerData(String mensagem) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        while (true) {
            try {
                System.out.print(mensagem);
                LocalDate data = LocalDate.parse(scanner.nextLine(), formatter);
                if (!data.isAfter(LocalDate.now())) {
                    return data;
                } else {
                    System.out.println(" Erro: A data da coleta não pode estar no futuro.");
                }
            } catch (DateTimeParseException e) {
                System.out.println(" Formato inválido. Use DD/MM/YYYY");
            }
        }
    }

void cadastrarPontoColeta() {
        System.out.println("\n=== CADASTRAR NOVO PONTO ===\n");
        
        TipoPonto tipoPonto = tipoPonto();
        
        double latitude = lerDoubleComLimites("Latitude: ", -90.0, 90.0, " Latitude deve estar entre -90 e 90.");
        double longitude = lerDoubleComLimites("Longitude: ", -180.0, 180.0, " Longitude deve estar entre -180 e 180.");
        int srid = lerInteiroComLimites("SRID (ex: 4326): ", 1, Integer.MAX_VALUE, " SRID deve ser um número inteiro positivo.");
        Double altitude = lerDoubleOpcional("Altitude em metros (opcional, Enter para ignorar): ");
        LocalDate dataColeta = lerData("Data da Coleta (DD/MM/YYYY): ");
        String responsavelColeta = lerString("Responsável pela Coleta: ");
        double ph = lerDoubleComLimites("pH: ", 0.0, 14.0, " pH deve estar entre 0 e 14.");
        double temperatura = lerDoubleComLimites("Temperatura (C): ", 0.0, 50.0, " Temperatura deve estar entre 0C e 50C.");
        double turbidez = lerDoubleComLimites("Turbidez: ", 0.0, Double.MAX_VALUE, " Turbidez deve ser um valor positivo.");
        String presencaResiduos = lerString("Presença de Resíduos: ");
        String condicoesEntorno = lerString("Condições do Entorno: ");
        String observacoes = lerString("Observações: ");

        PontoColeta ponto = new PontoColeta(tipoPonto, latitude, longitude, srid, altitude, dataColeta, responsavelColeta, ph, turbidez, temperatura, presencaResiduos, condicoesEntorno, observacoes);
        pontoColetaService.salvarPontoColeta(ponto);
        System.out.println("Ponto cadastrado com sucesso!\n");
    }

    void listarPontosColeta() {
        System.out.println("\n=== LISTAR PONTOS DE COLETA ===\n");
        List<PontoColeta> pontos = pontoColetaService.listarTodosPontos();
        
        if (pontos.isEmpty()) {
            System.out.println(" Nenhum ponto cadastrado.");
        } else {
            for (int i = 0; i < pontos.size(); i++) {
                System.out.println("Ponto " + (i + 1) + " (ID: " + pontos.get(i).getId() + "):");
                System.out.println(pontos.get(i).toString());
                System.out.println("---");
            }
        }
        System.out.println();
    }

 void atualizarPontoColeta() {
        System.out.println("\n=== ATUALIZAR PONTO DE COLETA ===\n");
        
        List<PontoColeta> pontos = pontoColetaService.listarTodosPontos();
        
        if (pontos.isEmpty()) {
            System.out.println(" Nenhum ponto cadastrado.\n");
            return;
        }

        System.out.println("Pontos disponíveis:\n");
        for (int i = 0; i < pontos.size(); i++) {
            System.out.println((i + 1) + ". ID: " + pontos.get(i).getId() + " - " + pontos.get(i).getTipoPonto());
        }

        int indice = lerInteiro("\nDigite o número do ponto a atualizar: ") - 1;

        if (indice < 0 || indice >= pontos.size()) {
            System.out.println(" Ponto não encontrado.\n");
            return;
        }

        Long id = pontos.get(indice).getId();
        Optional<PontoColeta> ponto = pontoColetaService.buscarPontoPorId(id);

        if (ponto.isEmpty()) {
            System.out.println(" Erro ao buscar ponto.\n");
            return;
        }

        System.out.println("\nQual campo deseja atualizar?");
        System.out.println("1. Tipo do Ponto\n2. Latitude\n3. Longitude\n4. SRID\n5. Altitude\n6. Data da Coleta\n7. Responsável pela Coleta\n8. pH\n9. Temperatura\n10. Turbidez\n11. Presença de Resíduos\n12. Condições do Entorno\n13. Observações");
        
        int campo = lerInteiro("Escolha o campo: ");
        PontoColeta pontoAtualizado = ponto.get();

        switch (campo) {
            case 1 -> pontoAtualizado.setTipoPonto(tipoPonto());
            case 2 -> pontoAtualizado.setLatitude(lerDoubleComLimites("Nova latitude: ", -90, 90, "Erro: -90 a 90."));
            case 3 -> pontoAtualizado.setLongitude(lerDoubleComLimites("Nova longitude: ", -180, 180, "Erro: -180 a 180."));
            case 4 -> pontoAtualizado.setSrid(lerInteiroComLimites("Novo SRID: ", 1, Integer.MAX_VALUE, "Erro: informe um número inteiro positivo."));
            case 5 -> pontoAtualizado.setAltitude(lerDoubleOpcional("Nova altitude (Enter para manter sem informação): "));
            case 6 -> pontoAtualizado.setDataColeta(lerData("Nova data (DD/MM/YYYY): "));
            case 7 -> pontoAtualizado.setResponsavelColeta(lerString("Novo responsável: "));
            case 8 -> pontoAtualizado.setPh(lerDoubleComLimites("Novo pH: ", 0, 14, "Erro: 0 a 14."));
            case 9 -> pontoAtualizado.setTemperatura(lerDoubleComLimites("Nova temperatura: ", 0, 50, "Erro: 0 a 50C."));
            case 10 -> pontoAtualizado.setTurbidez(lerDoubleComLimites("Nova turbidez: ", 0, Double.MAX_VALUE, "Erro: Deve ser positivo."));
            case 11 -> pontoAtualizado.setPresencaResiduos(lerString("Nova presença de resíduos: "));
            case 12 -> pontoAtualizado.setCondicoesEntorno(lerString("Novas condições: "));
            case 13 -> pontoAtualizado.setObservacoes(lerString("Novas observações: "));
            default -> {
                System.out.println(" Opção inválida.");
                return;
            }
        }

        pontoColetaService.atualizarPontoColeta(id, pontoAtualizado);
        System.out.println(" Campo atualizado com sucesso!\n");
    }

    void deletarPontoColeta() {
        System.out.println("\n=== DELETAR PONTO DE COLETA ===\n");

        List<PontoColeta> pontos = pontoColetaService.listarTodosPontos();
        
        if (pontos.isEmpty()) {
            System.out.println(" Nenhum ponto cadastrado.\n");
            return;
        }

        System.out.println("Pontos disponíveis:\n");
        for (int i = 0; i < pontos.size(); i++) {
            System.out.println((i + 1) + ". ID: " + pontos.get(i).getId() + " - " + pontos.get(i).getTipoPonto());
        }

        int indice = lerInteiro("\nDigite o número do ponto a deletar: ") - 1;

        if (indice < 0 || indice >= pontos.size()) {
            System.out.println(" Ponto não encontrado.\n");
            return;
        }

        Long id = pontos.get(indice).getId();
        Optional<PontoColeta> ponto = pontoColetaService.buscarPontoPorId(id);

        if (ponto.isEmpty()) {
            System.out.println(" Erro ao buscar ponto.\n");
            return;
        }

        System.out.println("\n=== CONFIRMAÇÃO ===");
        System.out.println(ponto.get().toString());
        System.out.print("\nTem certeza que quer deletar este ponto? (S/N): ");
        String confirmacao = scanner.nextLine().trim().toUpperCase();

        if (confirmacao.equals("S")) {
            pontoColetaService.deletarPontoPorId(id);
            System.out.println(" Ponto deletado com sucesso!\n");
        } else {
            System.out.println(" Operação cancelada.\n");
        }
    }

    public void executar() {
        int opcao = -1;
        do {
            opcao = menu();
            switch (opcao) {
                case 1->cadastrarPontoColeta();
                case 2-> listarPontosColeta();
                case 3-> atualizarPontoColeta();
                case 4->deletarPontoColeta();
                case 5->System.out.println(" Programa encerrado.");
                default -> System.out.println(" Opção inválida.");
            }
        } while (opcao != 5);

        scanner.close();
    }
}
