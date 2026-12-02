import java.time.LocalDate;

public class Carro {
    private String marca;
    private String modelo;
    private String placa;
    private int ano;
    private double preco;
    private LocalDate data_aquisicao;

    public Carro(String marca, String modelo, String placa, int ano, double preco, LocalDate data_aquisicao) {
        setMarca(marca);
        setModelo(modelo);
        setPlaca(placa);
        setAno(ano);
        setPreco(preco);
        setData_aquisicao(data_aquisicao);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if(marca == null || marca.isBlank()){
            throw new IllegalArgumentException("Marca não informada.");
        }
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if(modelo == null || modelo.isBlank()){
            throw new IllegalArgumentException("Modelo não informado.");
        }
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        if(placa == null || placa.isBlank()){
            throw new IllegalArgumentException("Placa não informada");
        }
        this.placa = placa;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        if(ano <=0){
            throw new IllegalArgumentException("Ano incorreto.");
        }
        this.ano = ano;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if(preco <=0){
            throw new IllegalArgumentException("Preço incorreto");
        }
        this.preco = preco;
    }

    public LocalDate getData_aquisicao() {
        return data_aquisicao;
    }

    public void setData_aquisicao(LocalDate data_aquisicao) {
        if(data_aquisicao == null ||data_aquisicao.isAfter(LocalDate.now())){
            throw new IllegalArgumentException("Data de Aquisição em branco ou incorreta.");
        }
        this.data_aquisicao = data_aquisicao;
    }
    
    @Override
    public String toString() {
        return "Carro{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", placa='" + placa + '\'' +
                ", ano=" + ano +
                ", preco=" + preco +
                ", data_aquisicao=" + data_aquisicao +
                '}';
    }
}
