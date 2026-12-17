package programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.GeneratePreset;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GeneratePresetImpl implements GeneratePreset {

    @Override
    public Army generate(List<Unit> unitList, int maxPoints) {
        Army army = new Army();
        List<Unit> result = new ArrayList<>();
        int remaining = maxPoints;

        List<Unit> types = new ArrayList<>(unitList);
        types.sort((a, b) -> {
            double ra = (double) a.getBaseAttack() / a.getCost();
            double rb = (double) b.getBaseAttack() / b.getCost();
            if (Double.compare(rb, ra) != 0) return Double.compare(rb, ra);
            double ha = (double) a.getHealth() / a.getCost();
            double hb = (double) b.getHealth() / b.getCost();
            return Double.compare(hb, ha);
        });

        List<Unit> created = new ArrayList<>();
        for (Unit type : types) {
            int canTake = Math.min(11, remaining / type.getCost());
            for (int i = 0; i < canTake; i++) {
                Unit u = new Unit(
                        type.getUnitType() + " " + (i + 1),
                        type.getUnitType(),
                        type.getHealth(),
                        type.getBaseAttack(),
                        type.getCost(),
                        type.getAttackType(),
                        type.getAttackBonuses(),
                        type.getDefenceBonuses(),
                        0, 0
                );
                created.add(u);
                remaining -= type.getCost();
            }
        }

        List<int[]> cells = new ArrayList<>();
        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 21; y++) {
                cells.add(new int[]{x, y});
            }
        }
        Collections.shuffle(cells);

        int n = Math.min(created.size(), cells.size());
        for (int i = 0; i < n; i++) {
            Unit u = created.get(i);
            int[] c = cells.get(i);
            u.setxCoordinate(c[0]);
            u.setyCoordinate(c[1]);
            result.add(u);
        }

        army.setUnits(result);
        army.setPoints(maxPoints - remaining);
        return army;
    }
}