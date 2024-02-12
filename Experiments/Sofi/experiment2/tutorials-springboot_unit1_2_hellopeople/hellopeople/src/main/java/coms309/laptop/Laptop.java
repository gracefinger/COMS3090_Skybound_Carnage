package coms309.laptop;


/**
 * Provides the Definition/Structure for the people row
 *
 * @author Vivek Bengre
 */

public class Laptop {

    private String cpuClock;
    private String cpuCores;
    private String ram;
    private String manufacture;
    private String cost;

    public Laptop() {
    }



     public Laptop(String cpuClock, String cpuCores, String ram, String manufacture, String cost) {
            this.cpuClock = cpuClock;
            this.cpuCores = cpuCores;
            this.ram = ram;
            this.manufacture = manufacture;
            this.cost = cost;
        }


    public void setCpuClock(String cpuClock) {
        this.cpuClock = cpuClock;
    }

    public String getCpuClock() {
        return this.cpuClock;
    }

    public String getCpuCores() {
        return this.cpuCores;
    }

    public void setCpuCores(String cpuCores) {
        this.cpuCores = cpuCores;
    }

    public String getRam() {
        return this.ram;
    }

    public void setRam(String ram) {
        this.ram = ram;
    }

    public String getManufacture() {
        return this.manufacture;
    }

    public void setManufacture(String manufacture) {
        this.manufacture = manufacture;
    }

    public String getCost() {
        return this.cost;
    }

    public void setCost(String cost) {
        this.cost = cost;
    }

    @Override
    public String toString() {
        return cpuClock + " " + cpuCores + " " + ram + " " + manufacture + " " + cost + " ";
    }
}
