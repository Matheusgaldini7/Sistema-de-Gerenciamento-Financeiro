package Repository;

import model.*;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LancamentoRepository {

    private static final String ARQUIVO = "lancamentos.csv";
    private List<Lancamento> lancamentos = new ArrayList<>();
    private int proximoId = 1;
    private int id;

    public LancamentoRepository() {
        carregar();
    }

    public void salvar(Lancamento lancamento) {
        lancamento.setId(proximoId++);
        lancamentos.add(lancamento);
        salvarArquivo();
    }

    public List<Lancamento> listar() {
        return lancamentos;
    }

    private void salvarArquivo() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO))) {
            for (Lancamento l : lancamentos) {
                bw.write(
                        l.getId() + ";" +
                                l.getClass().getSimpleName().toUpperCase() + ";" +
                                l.getDescricao() + ";" +
                                l.getValor() + ";" +
                                l.getData() + ";" +
                                l.getCategoria()
                );
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo.");
        }
    }

    private void carregar() {
        File file = new File(ARQUIVO);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] p = linha.split(";");

                int id = Integer.parseInt(p[0]);
                String tipo = p[1];
                String desc = p[2];
                double valor = Double.parseDouble(p[3]);
                LocalDate data = LocalDate.parse(p[4]);
                Categoria cat = Categoria.valueOf(p[5]);

                Lancamento l = tipo.equals("RECEITA")
                        ? new Receitas(desc, valor, data, cat)
                        : new Despesas(desc, valor, data, cat);

                l.setId(id);
                lancamentos.add(l);
                proximoId = id + 1;
            }
        } catch (IOException e) {
            System.out.println("Erro ao carregar arquivo.");
        }
    }
}
