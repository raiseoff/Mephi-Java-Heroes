package programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.PrintBattleLog;
import com.battle.heroes.army.programs.SimulateBattle;

import java.util.ArrayList;
import java.util.List;

public class SimulateBattleImpl implements SimulateBattle {

    private PrintBattleLog printBattleLog;

    public SimulateBattleImpl() {
    }

    @Override
    public void simulate(Army playerArmy, Army computerArmy) throws InterruptedException {
        while (hasAlive(playerArmy) && hasAlive(computerArmy)) {
            List<Unit> playerOrder = aliveSorted(playerArmy);
            List<Unit> computerOrder = aliveSorted(computerArmy);

            int i = 0, j = 0;
            while (i < playerOrder.size() || j < computerOrder.size()) {
                if (i < playerOrder.size()) {
                    Unit u = playerOrder.get(i++);
                    if (u.isAlive()) {
                        Unit t = u.getProgram().attack();
                        if (t != null && printBattleLog != null) {
                            printBattleLog.printBattleLog(u, t);
                        }
                    }
                }
                if (j < computerOrder.size()) {
                    Unit u = computerOrder.get(j++);
                    if (u.isAlive()) {
                        Unit t = u.getProgram().attack();
                        if (t != null && printBattleLog != null) {
                            printBattleLog.printBattleLog(u, t);
                        }
                    }
                }
            }
        }
    }

    private boolean hasAlive(Army army) {
        if (army == null || army.getUnits() == null) return false;
        for (Unit u : army.getUnits()) {
            if (u != null && u.isAlive()) return true;
        }
        return false;
    }

    private List<Unit> aliveSorted(Army army) {
        List<Unit> list = new ArrayList<>();
        if (army != null && army.getUnits() != null) {
            for (Unit u : army.getUnits()) {
                if (u != null && u.isAlive()) list.add(u);
            }
        }
        list.sort((a, b) -> Integer.compare(b.getBaseAttack(), a.getBaseAttack()));
        return list;
    }
}