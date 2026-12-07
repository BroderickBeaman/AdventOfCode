package aoc2026.dec07;

import com.microsoft.z3.*;
import framework.AOCParent;
import framework.utils.Coordinate;

import java.util.*;

public class Dec07 extends AOCParent {

    private Map<String, Hint> hintMap;
    private List<Hint> hints;

    @Override
    public void loadInput() {
        hintMap = InputLoader.loadHintMap();
        hints = InputLoader.loadHintList();
    }

    @Override
    public void part1() {
        printSolution(hintMap.get("SHOVEL").solve(hintMap));
    }

    /**
     * Z3 Solve :(
     */
    @Override
    public void part2() {
        HashMap<String, String> config = new HashMap<>();
        config.put("model", "true");

        try (Context ctx = new Context(config)) {
            RealExpr solutionRow = ctx.mkRealConst("XRow");
            RealExpr solutionCol = ctx.mkRealConst("XCol");
            Solver solver = ctx.mkSolver();
            for (Hint hint : hints) {
                String key = hint.getKey();
                RealExpr rowExpr = ctx.mkRealConst(key + "Row");
                RealExpr colExpr = ctx.mkRealConst(key + "Col");

                if (hint instanceof LocationHint locationHint) {
                    solver.add(ctx.mkEq(
                            rowExpr,
                            ctx.mkReal(locationHint.getLocation().row())
                    ));
                    solver.add(ctx.mkEq(
                            colExpr,
                            ctx.mkReal(locationHint.getLocation().col())
                    ));
                } else if (hint instanceof OffsetHint offsetHint) {
                    RealExpr otherRowExpr = ctx.mkRealConst(offsetHint.getOther() + "Row");
                    RealExpr otherColExpr = ctx.mkRealConst(offsetHint.getOther() + "Col");
                    Coordinate offset = offsetHint.getOffset();
                    solver.add(
                            ctx.mkEq(
                                    rowExpr,
                                    ctx.mkAdd(
                                            otherRowExpr,
                                            ctx.mkReal(offset.row())
                                    )
                            )
                    );
                    solver.add(
                            ctx.mkEq(
                                    colExpr,
                                    ctx.mkAdd(
                                            otherColExpr,
                                            ctx.mkReal(offset.col())
                                    )
                            )
                    );
                } else if (hint instanceof BetweenHint betweenHint) {
                    RealExpr leftRowExpr = ctx.mkRealConst(betweenHint.getLeft() + "Row");
                    RealExpr leftColExpr = ctx.mkRealConst(betweenHint.getLeft() + "Col");
                    RealExpr rightRowExpr = ctx.mkRealConst(betweenHint.getRight() + "Row");
                    RealExpr rightColExpr = ctx.mkRealConst(betweenHint.getRight() + "Col");
                    solver.add(ctx.mkEq(
                            leftRowExpr,
                            ctx.mkSub(
                                    ctx.mkMul(
                                            ctx.mkReal(2),
                                            rowExpr
                                    ),
                                    rightRowExpr
                            )
                    ));
                    solver.add(ctx.mkEq(
                            leftColExpr,
                            ctx.mkSub(
                                    ctx.mkMul(
                                            ctx.mkReal(2),
                                            colExpr
                                    ),
                                    rightColExpr
                            )
                    ));
                }
            }

            if (solver.check() == Status.SATISFIABLE) {
                Model model = solver.getModel();
                Expr<?> valRow = model.evaluate(solutionRow, false);
                Expr<?> valCol = model.evaluate(solutionCol, false);
                printSolution(valRow + "," + valCol);
                BoolExpr blockCurrentSolution = ctx.mkNot(
                        ctx.mkAnd(
                                ctx.mkEq(solutionRow, valRow),
                                ctx.mkEq(solutionCol, valCol)
                        )
                );
                solver.add(blockCurrentSolution);
            } else {
                throw new RuntimeException("No Solution");
            }
        }
    }
}
