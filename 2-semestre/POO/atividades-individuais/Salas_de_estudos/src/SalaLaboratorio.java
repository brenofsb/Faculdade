public class SalaLaboratorio extends SalaEstudo{
    public SalaLaboratorio(String id, int capac) throws OperacaoSalaException{
        super(id, capac);
    }

    @Override 
    protected void validEntrar(int quant) throws OperacaoSalaException{
        if (quant > 3){
            throw new OperacaoSalaException("So pode entrar ate 3 por vez");
        }
    }
}
