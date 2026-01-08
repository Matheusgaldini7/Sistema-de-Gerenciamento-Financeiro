package Service;

import model.Lancamento;
import Repository.LancamentoRepository;

import java.time.Month;
import java.util.ArrayList;
import java.util.List;

public class FinanceiroService {

    private LancamentoRepository repository;

    public FinanceiroService(LancamentoRepository repository) {
        this.repository = repository;
    }

    public void adicionarLancamento(Lancamento lancamento) {
        repository.salvar(lancamento);
    }

    public double calcularSaldo() {
        double saldo = 0;
        for (Lancamento l : repository.listar()) {
            saldo += l.calcularImpacto();
        }
        return saldo;
    }

    public List<Lancamento> filtrarPorMesAno(int mes, int ano) {
        List<Lancamento> resultado = new ArrayList<>();

        for (Lancamento l : repository.listar()) {
            if (l.getData().getMonthValue() == mes &&
                    l.getData().getYear() == ano) {
                resultado.add(l);
            }
        }
        return resultado;
    }

    public List<Lancamento> listar() {
        return repository.listar();
    }
}
