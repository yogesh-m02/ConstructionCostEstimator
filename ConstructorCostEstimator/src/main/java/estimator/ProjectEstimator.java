package estimator;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import materials.Material;
import management.Labor;
import management.Equipment;

public class ProjectEstimator {
    private ArrayList<Material> materials = new ArrayList<>();
    private ArrayList<Labor> labors = new ArrayList<>();
    private ArrayList<Equipment> equipments = new ArrayList<>();

    public void addMaterial(Material m) {
        materials.add(m);
    }

    public void addLabor(Labor l) {
        labors.add(l);
    }

    public void addEquipment(Equipment e) {
        equipments.add(e);
    }

    public void generateReport() {
        double totalMaterialCost = 0, totalLaborCost = 0, totalEquipmentCost = 0;

        for (Material m : materials)
            totalMaterialCost += m.calculateCost();

        for (Labor l : labors)
            totalLaborCost += l.calculateLaborCost();

        for (Equipment e : equipments)
            totalEquipmentCost += e.calculateEquipmentCost();

        double grandTotal = totalMaterialCost + totalLaborCost + totalEquipmentCost;

        try (FileWriter writer = new FileWriter("CostReport.txt")) {
            writer.write("----- Construction Cost Report -----\n");
            writer.write(String.format("Total Material Cost: ₹%.2f\n", totalMaterialCost));
            writer.write(String.format("Total Labor Cost: ₹%.2f\n", totalLaborCost));
            writer.write(String.format("Total Equipment Cost: ₹%.2f\n", totalEquipmentCost));
            writer.write("-------------------------------------\n");
            writer.write(String.format("Grand Total: ₹%.2f\n", grandTotal));
            System.out.println("\nReport generated successfully! Saved as CostReport.txt");
        } catch (IOException ex) {
            System.out.println("Error writing report: " + ex.getMessage());
        }
    }
}