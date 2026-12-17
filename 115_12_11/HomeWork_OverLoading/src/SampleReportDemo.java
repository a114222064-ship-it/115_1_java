public class SampleReportDemo {

    public static void main(String[] args) {

        Rover heavy = new HeavyRover(20, 0);

        Mission mission = new Mission(heavy);
        mission.run(new int[] {1, 1, 2});

        SampleTray tray = new SampleTray(4);
        SampleTray empty = new SampleTray(0);

        // TODO 2：使用共用報表格式
        SampleSource source = heavy;

        SampleReport.print("重型探測車", source);
        SampleReport.print("樣本盒", tray);
        SampleReport.print("空盒", empty);
    }
}
