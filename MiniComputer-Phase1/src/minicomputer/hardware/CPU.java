package minicomputer.hardware;

public class CPU {
    private String model;
    private int cores;
    private int clockSpeed;
    private int accumulator;
    private int programCounter;

    public CPU(String model, int cores, int clockSpeed) {
        if (model == null || model.trim().isEmpty()) {
            model = "Unknown CPU";
        }
        if (cores <= 0) {
            cores = 1;
        }
        if (clockSpeed <= 0) {
            clockSpeed = 1000;
        }
        this.model = model;
        this.cores = cores;
        this.clockSpeed = clockSpeed;
        resetRegisters();
    }

    public String getModel() {
        return model;
    }

    public int getCores() {
        return cores;
    }

    public int getClockSpeed() {
        return clockSpeed;
    }

    public int getAccumulator() {
        return accumulator;
    }

    public void setAccumulator(int accumulator) {
        this.accumulator = accumulator;
    }

    public int getProgramCounter() {
        return programCounter;
    }

    public boolean setProgramCounter(int programCounter) {
        if (programCounter < 0) {
            return false;
        }
        this.programCounter = programCounter;
        return true;
    }

    public void resetRegisters() {
        accumulator = 0;
        programCounter = 0;
    }

    public void displaySpecs() {
        System.out.println("CPU: " + model);
        System.out.println("Cores: " + cores);
        System.out.println("Clock speed: " + clockSpeed + " MHz");
        System.out.println("ACC: " + accumulator + ", PC: " + programCounter);
    }
}
