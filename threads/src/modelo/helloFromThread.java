package modelo;

public class helloFromThread implements Runnable{
    private int tid;

    public helloFromThread(int id){
        this.tid = id;
    }

    @Override
    public void run() {
        // TODO Auto-generated method stub
        System.out.println("hellow do thread no;" + tid);
    }
    
}
