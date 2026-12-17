// 類別：SampleReport（樣本報表）
// 使用方法多載，依不同參數型態輸出報表。

public class SampleReport {

    // 共用報表
    public static void print(String label, SampleSource source) {
        print(label, source.getSamples());
    }

    // TODO 1：Rover 版詳報
    public static void print(String label, Rover rover) {
        System.out.println(label
                + " 樣本數=" + rover.getSamples()
                + " 能源=" + rover.getEnergy());
    }

    // TODO 3：int 版報表
    public static void print(String label, int samples) {
        System.out.println(label + " 樣本數=" + samples);
    }
}