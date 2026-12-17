package programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.SuitableForAttackUnitsFinder;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SuitableForAttackUnitsFinderImpl implements SuitableForAttackUnitsFinder {

    @Override
    public List<Unit> getSuitableUnits(List<List<Unit>> unitsByRow, boolean isLeftArmyTarget) {
        List<Unit> result = new ArrayList<>();
        if (unitsByRow == null) return result;

        for (List<Unit> row : unitsByRow) {
            if (row == null || row.isEmpty()) continue;

            Set<Integer> occupiedY = new HashSet<>();
            List<Unit> alive = new ArrayList<>();
            for (Unit u : row) {
                if (u != null && u.isAlive()) {
                    alive.add(u);
                    occupiedY.add(u.getyCoordinate());
                }
            }

            for (Unit u : alive) {
                int neighborY = isLeftArmyTarget
                        ? u.getyCoordinate() + 1
                        : u.getyCoordinate() - 1;
                if (!occupiedY.contains(neighborY)) {
                    result.add(u);
                }
            }
        }
        return result;
    }
}