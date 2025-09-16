
public class Print {
    
    public static void printAmerican(String giorno, String mese, int dato, int anno) {
        System.out.println(giorno + ", " + mese + " " + dato + ", " + anno);
        
    }
    
    public static void printEuropean(String giorno, int dato, String mese, int anno){
        System.out.println(giorno + " " + dato + " " + mese + " " + " " + anno);
        
    }
    
    public static void main (String[]args) {
        String giorno = "martedi";
        int dato = 9;
        String mese = "settembre";
        int anno = 2025;
        
        printAmerican(giorno, mese, dato, anno);
        printEuropean(giorno, dato, mese, anno);
    }
    
    
}
