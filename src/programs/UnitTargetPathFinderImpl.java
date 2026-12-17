package programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.Edge;
import com.battle.heroes.army.programs.UnitTargetPathFinder;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class UnitTargetPathFinderImpl implements UnitTargetPathFinder {

    private static final int WIDTH = 27;
    private static final int HEIGHT = 21;

    private static final int[][] DIRS = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},           {0, 1},
            {1, -1},  {1, 0},  {1, 1}
    };

    @Override
    public List<Edge> getTargetPath(Unit attackUnit, Unit targetUnit, List<Unit> existingUnitList) {
        int sx = attackUnit.getxCoordinate();
        int sy = attackUnit.getyCoordinate();
        int tx = targetUnit.getxCoordinate();
        int ty = targetUnit.getyCoordinate();

        if (sx == tx && sy == ty) {
            return Collections.singletonList(new Edge(sx, sy));
        }

        boolean[][] blocked = new boolean[WIDTH][HEIGHT];
        if (existingUnitList != null) {
            for (Unit u : existingUnitList) {
                if (u == null || !u.isAlive()) continue;
                if (u == attackUnit || u == targetUnit) continue;
                int ux = u.getxCoordinate(), uy = u.getyCoordinate();
                if (ux >= 0 && ux < WIDTH && uy >= 0 && uy < HEIGHT) {
                    blocked[ux][uy] = true;
                }
            }
        }

        boolean[][] visited = new boolean[WIDTH][HEIGHT];
        int[][] parentX = new int[WIDTH][HEIGHT];
        int[][] parentY = new int[WIDTH][HEIGHT];
        for (int[] row : parentX) Arrays.fill(row, -1);
        for (int[] row : parentY) Arrays.fill(row, -1);

        ArrayDeque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{sx, sy});
        visited[sx][sy] = true;

        boolean found = false;
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int cx = cur[0], cy = cur[1];
            if (cx == tx && cy == ty) { found = true; break; }

            for (int[] d : DIRS) {
                int nx = cx + d[0], ny = cy + d[1];
                if (nx < 0 || nx >= WIDTH || ny < 0 || ny >= HEIGHT) continue;
                if (visited[nx][ny]) continue;
                if (blocked[nx][ny]) continue;
                visited[nx][ny] = true;
                parentX[nx][ny] = cx;
                parentY[nx][ny] = cy;
                queue.add(new int[]{nx, ny});
            }
        }

        if (!found) return Collections.emptyList();

        LinkedList<Edge> path = new LinkedList<>();
        int cx = tx, cy = ty;
        while (true) {
            path.addFirst(new Edge(cx, cy));
            if (cx == sx && cy == sy) break;
            int px = parentX[cx][cy];
            int py = parentY[cx][cy];
            if (px == -1 && py == -1) return Collections.emptyList();
            cx = px; cy = py;
        }
        return path;
    }
}