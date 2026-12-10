import java.util.Arrays;

public class CompareMissions {
    public static void main(String[] args) {
        int[] script = {1, 1, 2};

        Rover rover1 = new StandardRover(20, 0);
        Mission mission1 = new Mission(rover1);
        mission1.run(script);
        show("一般探測車", rover1, mission1, script.length);

        Rover rover2 = new HeavyRover(20, 0);
        Mission mission2 = new Mission(rover2);
        mission2.run(script);
        show("重型探測車", rover2, mission2, script.length);
    }

    static void show(String label, Rover rover, Mission mission, int scriptLength) {
        System.out.println("=== " + label + " ===");
        MissionLog.printReplay(mission);
        System.out.println("指令次數[0..3]=" + Arrays.toString(mission.countCommands()));
        MissionLog.printSummary(scriptLength, mission);
        System.out.println("最終能源=" + rover.getEnergy()
                + ", 樣本數=" + rover.getSamples()
                + ", 行動次數=" + rover.getActionCount()
                + " -> " + mission.getOutcome());
        System.out.println("電量百分比=" + rover.getEnergy() / 20.0 * 100);
    }
}