public abstract class Calisan {
    protected String ad;
    protected String soyad;
    protected double maaş;
    public Calisan(String ad,String soyad,double maaş){
        this.ad=ad;
        this.soyad=soyad;
        this.maaş=maaş;
    }
    public abstract double maasHesapla();
    public void bilgileriGöster(){
        System.out.println("İsim:"+ad);
        System.out.println("Soyad:"+soyad);
        System.out.println("Maaş:"+maaş);
    }


    }


