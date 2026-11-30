public class VideoGameSales{
    private int Rank;
    private String VGname;
    private String Platform;
    private int Year;
    private String Genre;
    private String Publisher;
    private double NA_Sales;
    private double EU_Sales;
    private double JP_Sales;
    private double Other_Sales;
    private double Global_Sales;


    public VideoGameSales(int Rank, String VGname, String Platform, int Year, String Genre, String Publisher, double NA_Sales, double EU_Sales, double JP_Sales, double Other_Sales,double Global_Sales){
        this.Rank = Rank;
        this.VGname = VGname;
        this.Platform = Platform;
        this.Year = Year;
        this.Genre = Genre;
        this.Publisher = Publisher;
        this.NA_Sales = NA_Sales;
        this.EU_Sales = EU_Sales;
        this.JP_Sales = JP_Sales;
        this.Other_Sales = Other_Sales;
        this.Global_Sales = Global_Sales;
    }
    

    public int getRank() {
        return Rank;
    }


    public String getVGname() {
        return VGname;
    }


    public String getPlatform() {
        return Platform;
    }


    public int getYear() {
        return Year;
    }


    public String getGenre() {
        return Genre;
    }


    public String getPublisher() {
        return Publisher;
    }


    public double getNA_Sales() {
        return NA_Sales;
    }


    public double getEU_Sales() {
        return EU_Sales;
    }


    public double getJP_Sales() {
        return JP_Sales;
    }


    public double getOther_Sales() {
        return Other_Sales;
    }


    public double getGlobal_Sales() {
        return Global_Sales;
    }

    



}