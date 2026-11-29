public class Yazilimci extends Calisan{
    protected String programlamadili;
    public Yazilimci(String ad,String soyad,String programlamadili){
        super(ad,soyad,55.000);
        this.programlamadili=programlamadili;

    }
    public double kodlamabonusu(){
        return 5000;
    }

    @Override
    public double maasHesapla() {
        return maaş+kodlamabonusu();
    }
}
