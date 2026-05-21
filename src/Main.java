
public class Main {
    public static void main(String[] args) {

        Caneta c1 = new Caneta();

        c1.cor = "Azul";
        c1.ponta = 0.5f;
        c1.tampada = false;
        c1.carga = 10;

        c1.tampar();
        c1.status();
        c1.destampar();
        c1.rabiscar();

        Caneta c2 = new Caneta();
        c2.cor = "Preta";
        c2.modelo = "Bic";
        c2.status();
        c2.destampar();
        c2.rabiscar();

    }

    static class Caneta {
        public String modelo;
        public String cor;
        private float ponta;
        protected int carga;
        protected boolean tampada;

        private void rabiscar(){
            if (this.tampada==true){
                System.out.println("ERRO! Não posso rabiscar!" + "\n");
                System.out.print("==============================" + "\n\n");
            } else {
                System.out.println ("Estou rabiscando" + "\n");
                System.out.print("==============================" + "\n\n");
            }
        }

        public void tampar(){
            this.tampada = true;
        }

        public void destampar(){
            this.tampada = false;
        }

        public void status(){
            System.out.print("==============================" + "\n\n");
            System.out.print("Uma caneta " + this.cor + "\n");
            System.out.print("Modelo " + this.modelo + "\n");
            System.out.print("ponta " + this.ponta + "\n");
            System.out.print("Tampada: " + this.tampada + "\n");
            System.out.print("Carga: " + this.carga + "\n\n");

        }
    }
}