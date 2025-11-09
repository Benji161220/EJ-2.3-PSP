public class ProgramaTicTac {
    public static void main(String[] args) {
        HiloTicTac[] hilos = new HiloTicTac[2];
        hilos[0] = new HiloTicTac("TIC",Thread.MIN_PRIORITY);
        hilos[1] = new HiloTicTac("TAC",Thread.MAX_PRIORITY);
        for (int i = 0; i < 2; i++) {
            hilos[i].start();
        }
        try {
            while (true) {
                for (HiloTicTac hilo : hilos) {
                    System.out.println(hilo.getNombre());
                }
                Thread.sleep(5000);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
class HiloTicTac extends Thread{
    String nombre;
    private Thread thread;
    public  HiloTicTac(String nombre, int prioridad){
        this.nombre = nombre;
        this.thread = new Thread(this);
        this.thread.setPriority(prioridad);
    }
    @Override
    public void run() {
        for (int i = 0; i < 100; ) {
            i++;
        }
    }
    public String getNombre(){
        return nombre;
    }
}