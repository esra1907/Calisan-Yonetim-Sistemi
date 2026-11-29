public class ProjeYöneticisi extends Calisan{
    protected int ekipsayısı;
    public ProjeYöneticisi(String ad,String soyad,int ekipsayısı){
        super(ad,soyad,60000);
        this.ekipsayısı=ekipsayısı;

    }
    public double ekipbonusu(){
        return 10000;
    }

    @Override
    public double maasHesapla() {
        return maaş+ekipbonusu();
    }
}
