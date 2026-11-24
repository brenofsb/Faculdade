public class SalaSilenciosa extends SalaEstudo{
    public SalaSilenciosa(String id, int capac) throws OperacaoSalaException{
        super(id, capac);
    }

    @Override 
    protected void validEntrar(int quant) throws OperacaoSalaException{
        if (quant != 1){
            throw new OperacaoSalaException("So pode entrar um por vez");
        }
    }
}
