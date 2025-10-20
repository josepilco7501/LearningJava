public enum Uso_Tallas_Enumerados {

    MINI("S"), MEDIANO("M"), GRANDE("L"), MUY_GRANDE("XL");

    private String abreviatura;

    private Uso_Tallas_Enumerados(String abreviatura){
        this.abreviatura = abreviatura;
    }

    public String dameAbreviatura(){
        return abreviatura;
    }
}
