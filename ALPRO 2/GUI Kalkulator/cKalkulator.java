package TugasKalkulator;
public class cKalkulator {
    private double R1;
    private double R2;
    private double I1;
    private double I2;
    public cKalkulator (){
        this.R1 = 0.0;
        this.R2 = 0.0;
        this.I1 = 0.0;
        this.I2 = 0.0;
    }
    public double setR1(double r1){
       return (this.R1=r1);
    }
    public double setR2(double r2){
        return (this.R2 = r2);
    }
    public double setI1(double i1){
        return (this.I1 = i1);
    }
    public double setI2(double i2){
        return (this.I2 = i2);
    }
    public String hitungMod(double R, double I){
        return (String.format("%.2f", (Math.sqrt(Math.pow(R, 2)+Math.pow(I, 2)))));
    }
    public String hitungArg(double R, double I){
        return (String.format("%.2f", (Math.toDegrees(Math.atan(I/R)))));
    }
    public String hitungKon(double R, double I){
        String op = (I >= 0)?  "-" : "+" ;
        return (R + op + Math.abs(I) + "i") ;
    }
    public String hitungPlus(){
        String op = (this.I1+this.I2 >= 0) ? "+" : "";
        return ((this.R1+this.R2) + op + (this.I1+this.I2) +"i");
    }
    public String hitungMin(){
        String op = (this.I1-this.I2 >= 0) ? "+" : "";
        return ((this.R1-this.R2) + op + (this.I1-this.I2) +"i");
    }
    public String hitungKali (){
        double im = this.R1*this.I2+this.R2*this.I1;
        String op = (im >= 0) ? "+" : "";
        return ((this.R1*this.R2-this.I1*this.I2) + op + (this.R1*this.I2+this.R2*this.I1) +"i");
    }
    public String hitungKuadrat(double R, double I){
        
        String op = (2*R*I >= 0)? "+" : "";
        return (((Math.pow(R, 2) - Math.pow(I, 2)) + op + (2*R*I)+"i"));
    }
    public String hitungKubik(double R, double I){
        String op = (3*Math.pow(R,2)*I - (Math.pow(I, 3)) >= 0)? "+" : "";
        return (Math.pow(R,3) - (3*R*Math.pow(I,2)) + op + (3*Math.pow(R,2)*I- Math.pow(I, 3)) + "i");
    }
    public String hitungPolar(double R, double I){
        return (hitungMod(R,I)+ " (cos(" + hitungArg(R,I)+ "°) + i sin(" + hitungArg(R,I) + "°))");
    }
}
