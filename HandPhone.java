public class HandPhone {
    String jenis_hp;
    int tahun_pembuatan;

    public HandPhone() {
    }

    public void setDataHP(String var1, int var2) {
        this.jenis_hp = var1;
        this.tahun_pembuatan = var2;
    }

    public String getJenisHP() {
        return this.jenis_hp;
    }

    public int getTahunPembuatan() {
        return this.tahun_pembuatan;
    }

    public static void main(String[] args) {
        HandPhone var1 = new HandPhone();
        var1.setDataHP("Samsung", 2022);
        System.out.println("Jenis HP: " + var1.getJenisHP());
        System.out.println("Tahun Pembuatan: " + var1.getTahunPembuatan());
    }
}
