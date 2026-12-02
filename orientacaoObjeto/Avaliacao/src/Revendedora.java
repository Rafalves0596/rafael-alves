import java.util.ArrayList;
import java.util.List;

public class Revendedora {
    private List<Carro> carros;

    public Revendedora() {
        this.carros = new ArrayList<Carro>();
    }

    public void adicionarCarro(Carro c) {
        carros.add(c);
    }

    public Carro obterPlacaDeCarro(String placa) {
        for (Carro c : carros) {
            if (c.getPlaca().equals(placa)) {
                return c;
            }
        }
        throw new IllegalArgumentException("Placa do veículo não encontrada.");
    }
    public Carro obterCarroMaisdeDeterminadoAno(int ano){
        Carro carroMaisCarodoAno = null;
        double maiorPreco = Double.MIN_VALUE;
        for(Carro c: carros){
            if(c.getAno() == ano){
                if (c.getPreco()> maiorPreco )
                carroMaisCarodoAno = c;
                maiorPreco = c.getPreco();
            }
        }
        return carroMaisCarodoAno;

    }
    public  List <Carro> obterCarroDeUmaMarcaEntrePrecos(String marca, double precoX,double precoY){
        List <Carro> procurarCarro = new ArrayList<>();
        for(Carro c: carros){
            if(marca.equals(c.getMarca()) && c.getPreco()>=precoX && c.getPreco()<=precoY){
              procurarCarro.add(c);
            }
        }
        return  procurarCarro;
    }
}
