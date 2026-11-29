public class Tasarimci extends Calisan{
    protected String Tasarimciaraci;
    public Tasarimci(String ad,String soyad,String Tasarimciaraci){
        super(ad,soyad,40000);
        this.Tasarimciaraci=Tasarimciaraci;
    }
    public double ProjeBonusu(){
        return 3000;
    }

    @Override
    public double maasHesapla() {
        return maaş+ProjeBonusu();
    }
}
