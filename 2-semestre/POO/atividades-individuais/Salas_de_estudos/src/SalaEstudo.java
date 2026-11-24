public abstract class SalaEstudo {
    private final String id;
    protected final int capac;
    private int ocupa;
    private static int tempoMax = 60;
    private static int totalSalas;

    // Construtor
    public SalaEstudo(String id, int capac) throws OperacaoSalaException{
        if (capac <= 0){
            throw new OperacaoSalaException("A capacidade deve ser positiva");
        }
        this.id = id;
        this.capac = capac;
        ocupa = 0;
        totalSalas++;
    }

    // Consulta
    public String cId(){
        return id;
    }
    
    public int cCapac(){
        return capac;
    }

    public int cOcupa(){
        return ocupa;
    }

    public static int cTempoMax(){
        return tempoMax;
    }

    public static int cTotalSalas(){
        return totalSalas;
    }

    public int cVagaLivre(){
        return capac - ocupa;
    }

    // A classe filha deve implementar ou nao
    protected abstract void validEntrar(int quant) throws OperacaoSalaException;

    // Alteracoes
    public void entrar(int quant) throws OperacaoSalaException{
        if (quant <= 0){
            throw new OperacaoSalaException("A quantidade deve ser positiva");
        }
        if (quant > cVagaLivre()){
            throw new OperacaoSalaException("Nao ha vagas suficientes");
        }
        validEntrar(quant);
        ocupa += quant;
    }

    public void sair(int quant) throws OperacaoSalaException{
        if (quant <= 0){
            throw new OperacaoSalaException("A quantidade deve ser positiva");
        }
        if (quant > ocupa){
            throw new OperacaoSalaException("Nao ha essa quantidade de pessoas na sala");
        }
        ocupa -= quant;
    }

    public static void altTempo(int tempo) throws OperacaoSalaException{
        if (tempo < 30 || tempo > 180){
            throw new OperacaoSalaException("O tempo deve ser entre 30 e 180 minutos");
        }
        tempoMax = tempo;
    }
}