package dev.perfectbogus.sorting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class SortWorkshopChallengeTest {

    private static ShopItem item(String name, String category, int price, int stock) {
        return new ShopItem(name, category, price, stock);
    }

    private static ShopItem priced(String name, int price) {
        return new ShopItem(name, "x", price, 1);
    }

    private static WorkTask task(String name, WorkStatus status, WorkLevel level) {
        return new WorkTask(name, status, level);
    }

    private static WorkTask lvl(String name, WorkLevel level) {
        return new WorkTask(name, WorkStatus.TODO, level);
    }

    private static LeagueTeam team(String name, int points, int gf, int ga) {
        return new LeagueTeam(name, points, gf, ga);
    }

    private static GridPoint pt(int x, int y) {
        return new GridPoint(x, y);
    }

    private static LibraryBook book(String title, String author, int year) {
        return new LibraryBook(title, author, year);
    }

    @SafeVarargs
    private static <T> List<T> list(T... values) {
        return new ArrayList<>(Arrays.asList(values));
    }

    private static List<Integer> ints(Integer... values) {
        return new ArrayList<>(Arrays.asList(values));
    }

    private static List<Integer> idx(int n) {
        List<Integer> r = new ArrayList<>();
        for (int i = 0; i < n; i++) r.add(i);
        return r;
    }

    private static List<int[]> arrays(int[]... values) {
        return new ArrayList<>(Arrays.asList(values));
    }

    private static void assertArrays(List<int[]> expected, List<int[]> actual) {
        assertEquals(expected.size(), actual.size());
        assertArrayEquals(expected.toArray(), actual.toArray());
    }

    // ==========================================================
    // CHALLENGE 1: sortByPriceThenName
    // ==========================================================
    @Nested
    class SortByPriceThenNameTests {
        @Test
        void testExample() {
            ShopItem pen = priced("pen", 150);
            ShopItem notebook = priced("notebook", 300);
            ShopItem eraser = priced("eraser", 150);
            ShopItem ruler = priced("ruler", 200);
            assertEquals(list(eraser, pen, ruler, notebook),
                    SortWorkshopChallenge.sortByPriceThenName(list(pen, notebook, eraser, ruler)));
        }

        @Test
        void testEmpty() {
            assertEquals(list(), SortWorkshopChallenge.sortByPriceThenName(list()));
        }

        @Test
        void testSingle() {
            ShopItem a = priced("a", 5);
            assertEquals(list(a), SortWorkshopChallenge.sortByPriceThenName(list(a)));
        }

        @Test
        void testAlreadySorted() {
            List<ShopItem> sorted = list(priced("a", 1), priced("b", 2), priced("c", 3));
            assertEquals(sorted, SortWorkshopChallenge.sortByPriceThenName(new ArrayList<>(sorted)));
        }

        @Test
        void testReverseOrder() {
            assertEquals(list(priced("a", 1), priced("b", 2), priced("c", 3)),
                    SortWorkshopChallenge.sortByPriceThenName(list(priced("c", 3), priced("b", 2), priced("a", 1))));
        }

        @Test
        void testNameDecidesOnSamePrice() {
            assertEquals(list(priced("a", 7), priced("b", 7), priced("c", 7)),
                    SortWorkshopChallenge.sortByPriceThenName(list(priced("c", 7), priced("a", 7), priced("b", 7))));
        }

        @Test
        void testPriceBeatsName() {
            assertEquals(list(priced("zzz", 1), priced("aaa", 2)),
                    SortWorkshopChallenge.sortByPriceThenName(list(priced("aaa", 2), priced("zzz", 1))));
        }

        @Test
        void testNameIsNormalTextOrder() {
            assertEquals(list(priced("Zed", 1), priced("apple", 1), priced("b", 1)),
                    SortWorkshopChallenge.sortByPriceThenName(
                            list(priced("b", 1), priced("apple", 1), priced("Zed", 1))));
        }

        @Test
        void testFullyEqualKeepsOriginalOrder() {
            ShopItem first = item("pen", "first", 10, 1);
            ShopItem second = item("pen", "second", 10, 2);
            ShopItem third = item("pen", "third", 10, 3);
            assertEquals(list(first, second, third),
                    SortWorkshopChallenge.sortByPriceThenName(list(first, second, third)));
            assertEquals(list(third, first, second),
                    SortWorkshopChallenge.sortByPriceThenName(list(third, first, second)));
        }

        @Test
        void testNegativePrices() {
            assertEquals(list(priced("a", -50), priced("b", -5), priced("c", 0), priced("d", 5)),
                    SortWorkshopChallenge.sortByPriceThenName(
                            list(priced("d", 5), priced("b", -5), priced("c", 0), priced("a", -50))));
        }

        @Test
        void testExtremePricesDoNotOverflow() {
            ShopItem min = priced("min", Integer.MIN_VALUE);
            ShopItem max = priced("max", Integer.MAX_VALUE);
            ShopItem zero = priced("zero", 0);
            assertEquals(list(min, zero, max), SortWorkshopChallenge.sortByPriceThenName(list(max, min, zero)));
            assertEquals(list(min, zero, max), SortWorkshopChallenge.sortByPriceThenName(list(zero, max, min)));
        }

        @Test
        void testOriginalIsNotModified() {
            List<ShopItem> original = list(priced("b", 2), priced("a", 1));
            List<ShopItem> copy = new ArrayList<>(original);
            SortWorkshopChallenge.sortByPriceThenName(original);
            assertEquals(copy, original);
        }

        @Test
        void testBigList() {
            int n = 100000;
            List<ShopItem> expected = new ArrayList<>();
            for (int i = 0; i < n; i++) expected.add(priced(String.format("n%06d", i), i / 3));
            List<ShopItem> shuffled = new ArrayList<>(expected);
            Collections.shuffle(shuffled, new Random(1));
            assertEquals(expected, SortWorkshopChallenge.sortByPriceThenName(shuffled));
        }
    }

    // ==========================================================
    // CHALLENGE 2: sortByLevelDescending
    // ==========================================================
    @Nested
    class SortByLevelDescendingTests {
        @Test
        void testExample() {
            WorkTask a = lvl("a", WorkLevel.LOW);
            WorkTask b = lvl("b", WorkLevel.HIGH);
            WorkTask c = lvl("c", WorkLevel.MEDIUM);
            WorkTask d = lvl("d", WorkLevel.HIGH);
            assertEquals(list(b, d, c, a), SortWorkshopChallenge.sortByLevelDescending(list(a, b, c, d)));
        }

        @Test
        void testEmpty() {
            assertEquals(list(), SortWorkshopChallenge.sortByLevelDescending(list()));
        }

        @Test
        void testSingle() {
            WorkTask a = lvl("a", WorkLevel.LOW);
            assertEquals(list(a), SortWorkshopChallenge.sortByLevelDescending(list(a)));
        }

        @Test
        void testAlreadyInOrder() {
            WorkTask a = lvl("a", WorkLevel.HIGH);
            WorkTask b = lvl("b", WorkLevel.MEDIUM);
            WorkTask c = lvl("c", WorkLevel.LOW);
            assertEquals(list(a, b, c), SortWorkshopChallenge.sortByLevelDescending(list(a, b, c)));
        }

        @Test
        void testOppositeOrder() {
            WorkTask a = lvl("a", WorkLevel.LOW);
            WorkTask b = lvl("b", WorkLevel.MEDIUM);
            WorkTask c = lvl("c", WorkLevel.HIGH);
            assertEquals(list(c, b, a), SortWorkshopChallenge.sortByLevelDescending(list(a, b, c)));
        }

        @Test
        void testAllSameKeepsOrder() {
            WorkTask z = lvl("z", WorkLevel.MEDIUM);
            WorkTask a = lvl("a", WorkLevel.MEDIUM);
            WorkTask m = lvl("m", WorkLevel.MEDIUM);
            assertEquals(list(z, a, m), SortWorkshopChallenge.sortByLevelDescending(list(z, a, m)));
        }

        @Test
        void testTiesKeepOriginalOrderNotNameOrder() {
            WorkTask z = lvl("z", WorkLevel.HIGH);
            WorkTask a = lvl("a", WorkLevel.HIGH);
            WorkTask y = lvl("y", WorkLevel.LOW);
            WorkTask b = lvl("b", WorkLevel.LOW);
            assertEquals(list(z, a, y, b), SortWorkshopChallenge.sortByLevelDescending(list(y, z, b, a)));
        }

        @Test
        void testStatusIsIgnored() {
            WorkTask a = task("a", WorkStatus.DONE, WorkLevel.LOW);
            WorkTask b = task("b", WorkStatus.DOING, WorkLevel.HIGH);
            WorkTask c = task("c", WorkStatus.TODO, WorkLevel.HIGH);
            assertEquals(list(b, c, a), SortWorkshopChallenge.sortByLevelDescending(list(a, b, c)));
            assertEquals(list(c, b, a), SortWorkshopChallenge.sortByLevelDescending(list(a, c, b)));
        }

        @Test
        void testOnlyTwoLevels() {
            WorkTask a = lvl("a", WorkLevel.LOW);
            WorkTask b = lvl("b", WorkLevel.HIGH);
            assertEquals(list(b, a), SortWorkshopChallenge.sortByLevelDescending(list(a, b)));
        }

        @Test
        void testMixed() {
            WorkTask t1 = lvl("1", WorkLevel.MEDIUM);
            WorkTask t2 = lvl("2", WorkLevel.LOW);
            WorkTask t3 = lvl("3", WorkLevel.MEDIUM);
            WorkTask t4 = lvl("4", WorkLevel.HIGH);
            WorkTask t5 = lvl("5", WorkLevel.LOW);
            WorkTask t6 = lvl("6", WorkLevel.HIGH);
            assertEquals(list(t4, t6, t1, t3, t2, t5),
                    SortWorkshopChallenge.sortByLevelDescending(list(t1, t2, t3, t4, t5, t6)));
        }

        @Test
        void testOriginalIsNotModified() {
            List<WorkTask> original = list(lvl("a", WorkLevel.LOW), lvl("b", WorkLevel.HIGH));
            List<WorkTask> copy = new ArrayList<>(original);
            SortWorkshopChallenge.sortByLevelDescending(original);
            assertEquals(copy, original);
        }

        @Test
        void testBigList() {
            int n = 100000;
            WorkLevel[] levels = WorkLevel.values();
            List<WorkTask> input = new ArrayList<>();
            for (int i = 0; i < n; i++) input.add(lvl("t" + i, levels[i % 3]));
            List<WorkTask> expected = new ArrayList<>();
            for (int l = 2; l >= 0; l--) {
                for (int i = l; i < n; i += 3) expected.add(input.get(i));
            }
            assertEquals(expected, SortWorkshopChallenge.sortByLevelDescending(input));
        }
    }

    // ==========================================================
    // CHALLENGE 3: sortByStatusThenLevel
    // ==========================================================
    @Nested
    class SortByStatusThenLevelTests {
        private final WorkLevel L = WorkLevel.LOW;
        private final WorkLevel M = WorkLevel.MEDIUM;
        private final WorkLevel H = WorkLevel.HIGH;

        @Test
        void testExample() {
            WorkTask a = task("a", WorkStatus.TODO, L);
            WorkTask b = task("b", WorkStatus.DOING, M);
            WorkTask c = task("c", WorkStatus.DONE, H);
            WorkTask d = task("d", WorkStatus.TODO, H);
            WorkTask e = task("e", WorkStatus.DOING, H);
            WorkTask f = task("f", WorkStatus.TODO, H);
            assertEquals(list(e, b, d, f, a, c), SortWorkshopChallenge.sortByStatusThenLevel(list(a, b, c, d, e, f)));
        }

        @Test
        void testEmpty() {
            assertEquals(list(), SortWorkshopChallenge.sortByStatusThenLevel(list()));
        }

        @Test
        void testSingle() {
            WorkTask a = task("a", WorkStatus.DONE, L);
            assertEquals(list(a), SortWorkshopChallenge.sortByStatusThenLevel(list(a)));
        }

        @Test
        void testStatusOrderIsDoingTodoDone() {
            WorkTask todo = task("a", WorkStatus.TODO, M);
            WorkTask doing = task("b", WorkStatus.DOING, M);
            WorkTask done = task("c", WorkStatus.DONE, M);
            assertEquals(list(doing, todo, done), SortWorkshopChallenge.sortByStatusThenLevel(list(todo, doing, done)));
            assertEquals(list(doing, todo, done), SortWorkshopChallenge.sortByStatusThenLevel(list(done, todo, doing)));
            assertEquals(list(doing, todo, done), SortWorkshopChallenge.sortByStatusThenLevel(list(done, doing, todo)));
        }

        @Test
        void testStatusBeatsLevel() {
            WorkTask low = task("a", WorkStatus.DOING, L);
            WorkTask high = task("b", WorkStatus.TODO, H);
            assertEquals(list(low, high), SortWorkshopChallenge.sortByStatusThenLevel(list(high, low)));
        }

        @Test
        void testLevelDecidesInsideStatus() {
            WorkTask a = task("a", WorkStatus.DONE, L);
            WorkTask b = task("b", WorkStatus.DONE, M);
            WorkTask c = task("c", WorkStatus.DONE, H);
            assertEquals(list(c, b, a), SortWorkshopChallenge.sortByStatusThenLevel(list(a, b, c)));
            assertEquals(list(c, b, a), SortWorkshopChallenge.sortByStatusThenLevel(list(b, a, c)));
        }

        @Test
        void testLevelBeatsName() {
            WorkTask z = task("z", WorkStatus.TODO, H);
            WorkTask a = task("a", WorkStatus.TODO, L);
            assertEquals(list(z, a), SortWorkshopChallenge.sortByStatusThenLevel(list(a, z)));
        }

        @Test
        void testNameDecidesLast() {
            WorkTask a = task("a", WorkStatus.TODO, M);
            WorkTask b = task("b", WorkStatus.TODO, M);
            WorkTask c = task("c", WorkStatus.TODO, M);
            assertEquals(list(a, b, c), SortWorkshopChallenge.sortByStatusThenLevel(list(c, a, b)));
        }

        @Test
        void testNameIsNormalTextOrder() {
            WorkTask upper = task("Zed", WorkStatus.TODO, M);
            WorkTask lower = task("apple", WorkStatus.TODO, M);
            assertEquals(list(upper, lower), SortWorkshopChallenge.sortByStatusThenLevel(list(lower, upper)));
        }

        @Test
        void testFullyEqualKeepsOriginalOrder() {
            WorkTask a1 = task("same", WorkStatus.DOING, H);
            WorkTask a2 = task("same", WorkStatus.DOING, H);
            WorkTask other = task("aaa", WorkStatus.DOING, H);
            List<WorkTask> result = SortWorkshopChallenge.sortByStatusThenLevel(list(a1, a2, other));
            assertEquals(3, result.size());
            assertTrue(result.get(0) == other || result.get(0).equals(other));
            assertEquals(list(other, a1, a2), result);
        }

        @Test
        void testEveryCombination() {
            List<WorkTask> input = new ArrayList<>();
            for (WorkStatus s : WorkStatus.values()) {
                for (WorkLevel l : WorkLevel.values()) input.add(task("n", s, l));
            }
            Collections.reverse(input);
            List<WorkTask> expected = new ArrayList<>();
            for (WorkStatus s : List.of(WorkStatus.DOING, WorkStatus.TODO, WorkStatus.DONE)) {
                for (WorkLevel l : List.of(H, M, L)) expected.add(task("n", s, l));
            }
            assertEquals(expected, SortWorkshopChallenge.sortByStatusThenLevel(input));
        }

        @Test
        void testOriginalIsNotModified() {
            List<WorkTask> original = list(task("a", WorkStatus.DONE, L), task("b", WorkStatus.DOING, H));
            List<WorkTask> copy = new ArrayList<>(original);
            SortWorkshopChallenge.sortByStatusThenLevel(original);
            assertEquals(copy, original);
        }

        @Test
        void testBigList() {
            int n = 90000;
            List<WorkStatus> order = List.of(WorkStatus.DOING, WorkStatus.TODO, WorkStatus.DONE);
            List<WorkTask> expected = new ArrayList<>();
            for (WorkStatus s : order) {
                for (WorkLevel l : List.of(H, M, L)) {
                    for (int i = 0; i < n / 9; i++) expected.add(task(String.format("t%05d", i), s, l));
                }
            }
            List<WorkTask> shuffled = new ArrayList<>(expected);
            Collections.shuffle(shuffled, new Random(2));
            assertEquals(expected, SortWorkshopChallenge.sortByStatusThenLevel(shuffled));
        }
    }

    // ==========================================================
    // CHALLENGE 4: leagueTable
    // ==========================================================
    @Nested
    class LeagueTableTests {
        @Test
        void testExample() {
            LeagueTeam a = team("A", 10, 5, 3);
            LeagueTeam b = team("B", 10, 4, 1);
            LeagueTeam c = team("C", 12, 1, 9);
            LeagueTeam d = team("D", 10, 9, 7);
            assertEquals(list(c, b, d, a), SortWorkshopChallenge.leagueTable(list(a, b, c, d)));
        }

        @Test
        void testEmpty() {
            assertEquals(list(), SortWorkshopChallenge.leagueTable(list()));
        }

        @Test
        void testSingle() {
            LeagueTeam a = team("A", 1, 1, 1);
            assertEquals(list(a), SortWorkshopChallenge.leagueTable(list(a)));
        }

        @Test
        void testPointsDescending() {
            LeagueTeam a = team("A", 3, 0, 0);
            LeagueTeam b = team("B", 9, 0, 0);
            LeagueTeam c = team("C", 6, 0, 0);
            assertEquals(list(b, c, a), SortWorkshopChallenge.leagueTable(list(a, b, c)));
        }

        @Test
        void testPointsBeatGoalDifference() {
            LeagueTeam lucky = team("lucky", 10, 1, 20);
            LeagueTeam great = team("great", 9, 30, 0);
            assertEquals(list(lucky, great), SortWorkshopChallenge.leagueTable(list(great, lucky)));
        }

        @Test
        void testGoalDifferenceDecides() {
            LeagueTeam a = team("A", 5, 10, 8);
            LeagueTeam b = team("B", 5, 4, 1);
            LeagueTeam c = team("C", 5, 3, 6);
            assertEquals(list(b, a, c), SortWorkshopChallenge.leagueTable(list(a, b, c)));
            assertEquals(list(b, a, c), SortWorkshopChallenge.leagueTable(list(c, a, b)));
        }

        @Test
        void testGoalDifferenceBeatsGoalsFor() {
            LeagueTeam scorer = team("scorer", 5, 20, 19);
            LeagueTeam tight = team("tight", 5, 3, 0);
            assertEquals(list(tight, scorer), SortWorkshopChallenge.leagueTable(list(scorer, tight)));
        }

        @Test
        void testGoalsForDecidesOnSameDifference() {
            LeagueTeam a = team("A", 5, 5, 3);
            LeagueTeam b = team("B", 5, 9, 7);
            LeagueTeam c = team("C", 5, 2, 0);
            assertEquals(list(b, a, c), SortWorkshopChallenge.leagueTable(list(a, b, c)));
            assertEquals(list(b, a, c), SortWorkshopChallenge.leagueTable(list(c, b, a)));
        }

        @Test
        void testNameDecidesLast() {
            LeagueTeam a = team("alpha", 5, 4, 2);
            LeagueTeam b = team("bravo", 5, 4, 2);
            LeagueTeam c = team("charlie", 5, 4, 2);
            assertEquals(list(a, b, c), SortWorkshopChallenge.leagueTable(list(c, a, b)));
            assertEquals(list(a, b, c), SortWorkshopChallenge.leagueTable(list(b, c, a)));
        }

        @Test
        void testNegativeGoalDifference() {
            LeagueTeam a = team("A", 0, 1, 5);
            LeagueTeam b = team("B", 0, 2, 3);
            LeagueTeam c = team("C", 0, 0, 9);
            assertEquals(list(b, a, c), SortWorkshopChallenge.leagueTable(list(c, a, b)));
        }

        @Test
        void testFullyEqualKeepsOriginalOrder() {
            LeagueTeam first = team("same", 3, 2, 1);
            LeagueTeam second = team("same", 3, 2, 1);
            LeagueTeam better = team("same", 4, 0, 0);
            List<LeagueTeam> result = SortWorkshopChallenge.leagueTable(list(first, second, better));
            assertEquals(list(better, first, second), result);
        }

        @Test
        void testOriginalIsNotModified() {
            List<LeagueTeam> original = list(team("A", 1, 0, 0), team("B", 2, 0, 0));
            List<LeagueTeam> copy = new ArrayList<>(original);
            SortWorkshopChallenge.leagueTable(original);
            assertEquals(copy, original);
        }

        @Test
        void testBigList() {
            int n = 100000;
            List<LeagueTeam> expected = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                int rank = n - i;
                expected.add(team(String.format("t%06d", i), rank / 4, rank % 4, 0));
            }
            List<LeagueTeam> shuffled = new ArrayList<>(expected);
            Collections.shuffle(shuffled, new Random(3));
            List<LeagueTeam> result = SortWorkshopChallenge.leagueTable(shuffled);
            assertEquals(expected.size(), result.size());
            for (int i = 1; i < n; i++) {
                LeagueTeam p = result.get(i - 1);
                LeagueTeam q = result.get(i);
                boolean ok = p.points() > q.points()
                        || (p.points() == q.points() && p.goalsFor() > q.goalsFor())
                        || (p.points() == q.points() && p.goalsFor() == q.goalsFor()
                        && p.name().compareTo(q.name()) < 0);
                assertTrue(ok);
            }
        }
    }

    // ==========================================================
    // CHALLENGE 5: sortPointsByDistance
    // ==========================================================
    @Nested
    class SortPointsByDistanceTests {
        @Test
        void testExample() {
            assertEquals(list(pt(1, 1), pt(-3, -4), pt(0, 5), pt(3, 4)),
                    SortWorkshopChallenge.sortPointsByDistance(list(pt(3, 4), pt(0, 5), pt(1, 1), pt(-3, -4))));
        }

        @Test
        void testEmpty() {
            assertEquals(list(), SortWorkshopChallenge.sortPointsByDistance(list()));
        }

        @Test
        void testSingle() {
            assertEquals(list(pt(9, 9)), SortWorkshopChallenge.sortPointsByDistance(list(pt(9, 9))));
        }

        @Test
        void testOrigin() {
            assertEquals(list(pt(0, 0), pt(0, 1), pt(5, 5)),
                    SortWorkshopChallenge.sortPointsByDistance(list(pt(5, 5), pt(0, 1), pt(0, 0))));
        }

        @Test
        void testNegativeCoordinatesCountAsDistance() {
            assertEquals(list(pt(1, 0), pt(-2, 0), pt(0, 3), pt(0, -4)),
                    SortWorkshopChallenge.sortPointsByDistance(list(pt(0, -4), pt(0, 3), pt(-2, 0), pt(1, 0))));
        }

        @Test
        void testXDecidesOnSameDistance() {
            assertEquals(list(pt(-5, 0), pt(0, -5), pt(0, 5), pt(5, 0)),
                    SortWorkshopChallenge.sortPointsByDistance(list(pt(5, 0), pt(0, 5), pt(0, -5), pt(-5, 0))));
        }

        @Test
        void testYDecidesOnSameDistanceAndX() {
            assertEquals(list(pt(3, -4), pt(3, 4)),
                    SortWorkshopChallenge.sortPointsByDistance(list(pt(3, 4), pt(3, -4))));
        }

        @Test
        void testSameDistanceDifferentShapes() {
            assertEquals(list(pt(-1, 7), pt(1, 7), pt(5, 5)),
                    SortWorkshopChallenge.sortPointsByDistance(list(pt(5, 5), pt(1, 7), pt(-1, 7))));
        }

        @Test
        void testEqualPointsKeepOrder() {
            GridPoint a = pt(2, 2);
            GridPoint b = pt(2, 2);
            GridPoint c = pt(1, 1);
            List<GridPoint> result = SortWorkshopChallenge.sortPointsByDistance(list(a, b, c));
            assertEquals(list(c, a, b), result);
            assertTrue(result.get(1) == a);
            assertTrue(result.get(2) == b);
        }

        @Test
        void testHugeCoordinatesNeedLong() {
            int big = 1_000_000_000;
            assertEquals(list(pt(1, 1), pt(0, big), pt(-big, -big), pt(big, big)),
                    SortWorkshopChallenge.sortPointsByDistance(
                            list(pt(big, big), pt(0, big), pt(-big, -big), pt(1, 1))));
        }

        @Test
        void testSquaresThatWrapAroundAsInt() {
            // 65536*65536 wraps to 0 as an int, so it would look like the origin
            assertEquals(list(pt(1, 0), pt(65536, 0)),
                    SortWorkshopChallenge.sortPointsByDistance(list(pt(65536, 0), pt(1, 0))));
            assertEquals(list(pt(2, 0), pt(0, 70000)),
                    SortWorkshopChallenge.sortPointsByDistance(list(pt(0, 70000), pt(2, 0))));
        }

        @Test
        void testOriginalIsNotModified() {
            List<GridPoint> original = list(pt(5, 5), pt(1, 1));
            List<GridPoint> copy = new ArrayList<>(original);
            SortWorkshopChallenge.sortPointsByDistance(original);
            assertEquals(copy, original);
        }

        @Test
        void testBigList() {
            int n = 100000;
            List<GridPoint> expected = new ArrayList<>();
            for (int i = 0; i < n; i++) expected.add(pt(i, 0));
            List<GridPoint> shuffled = new ArrayList<>(expected);
            Collections.shuffle(shuffled, new Random(4));
            assertEquals(expected, SortWorkshopChallenge.sortPointsByDistance(shuffled));
        }
    }

    // ==========================================================
    // CHALLENGE 6: sortIntervals
    // ==========================================================
    @Nested
    class SortIntervalsTests {
        @Test
        void testExample() {
            int[][] input = {{5, 6}, {1, 9}, {1, 3}, {2, 2}};
            assertArrayEquals(new int[][]{{1, 3}, {1, 9}, {2, 2}, {5, 6}}, SortWorkshopChallenge.sortIntervals(input));
        }

        @Test
        void testEmpty() {
            assertEquals(0, SortWorkshopChallenge.sortIntervals(new int[0][]).length);
        }

        @Test
        void testSingle() {
            assertArrayEquals(new int[][]{{3, 4}}, SortWorkshopChallenge.sortIntervals(new int[][]{{3, 4}}));
        }

        @Test
        void testAlreadySorted() {
            int[][] sorted = {{1, 2}, {3, 4}, {5, 6}};
            assertArrayEquals(new int[][]{{1, 2}, {3, 4}, {5, 6}}, SortWorkshopChallenge.sortIntervals(sorted));
        }

        @Test
        void testReverse() {
            assertArrayEquals(new int[][]{{1, 2}, {3, 4}, {5, 6}},
                    SortWorkshopChallenge.sortIntervals(new int[][]{{5, 6}, {3, 4}, {1, 2}}));
        }

        @Test
        void testStartDecidesBeforeEnd() {
            assertArrayEquals(new int[][]{{1, 100}, {2, 3}},
                    SortWorkshopChallenge.sortIntervals(new int[][]{{2, 3}, {1, 100}}));
        }

        @Test
        void testEndDecidesOnSameStart() {
            assertArrayEquals(new int[][]{{4, 1}, {4, 5}, {4, 9}},
                    SortWorkshopChallenge.sortIntervals(new int[][]{{4, 9}, {4, 1}, {4, 5}}));
        }

        @Test
        void testNegativeValues() {
            assertArrayEquals(new int[][]{{-9, 0}, {-3, -1}, {-3, 2}, {0, 0}},
                    SortWorkshopChallenge.sortIntervals(new int[][]{{0, 0}, {-3, 2}, {-9, 0}, {-3, -1}}));
        }

        @Test
        void testExtremeValuesDoNotOverflow() {
            int[][] input = {{Integer.MAX_VALUE, 0}, {Integer.MIN_VALUE, 0}, {0, Integer.MIN_VALUE},
                    {0, Integer.MAX_VALUE}};
            assertArrayEquals(new int[][]{{Integer.MIN_VALUE, 0}, {0, Integer.MIN_VALUE}, {0, Integer.MAX_VALUE},
                    {Integer.MAX_VALUE, 0}}, SortWorkshopChallenge.sortIntervals(input));
        }

        @Test
        void testEqualRowsKeepOrderAndAreTheSameObjects() {
            int[] first = {1, 1};
            int[] second = {1, 1};
            int[] zero = {0, 5};
            int[][] result = SortWorkshopChallenge.sortIntervals(new int[][]{first, second, zero});
            assertTrue(result[0] == zero);
            assertTrue(result[1] == first);
            assertTrue(result[2] == second);
        }

        @Test
        void testInputIsNotReordered() {
            int[] a = {5, 6};
            int[] b = {1, 2};
            int[][] input = {a, b};
            int[][] result = SortWorkshopChallenge.sortIntervals(input);
            assertTrue(input[0] == a);
            assertTrue(input[1] == b);
            assertTrue(result != input);
            assertEquals(2, result.length);
        }

        @Test
        void testRowsAreNotChanged() {
            int[][] input = {{9, 1}, {2, 8}};
            SortWorkshopChallenge.sortIntervals(input);
            assertArrayEquals(new int[][]{{9, 1}, {2, 8}}, input);
        }

        @Test
        void testBigArray() {
            int n = 100000;
            int[][] expected = new int[n][];
            for (int i = 0; i < n; i++) expected[i] = new int[]{i / 2, i};
            List<int[]> rows = new ArrayList<>(Arrays.asList(expected));
            Collections.shuffle(rows, new Random(5));
            int[][] input = rows.toArray(new int[0][]);
            assertArrayEquals(expected, SortWorkshopChallenge.sortIntervals(input));
        }
    }

    // ==========================================================
    // CHALLENGE 7: sortArrays
    // ==========================================================
    @Nested
    class SortArraysTests {
        @Test
        void testExample() {
            List<int[]> input = arrays(new int[]{5}, new int[]{1, 2, 3}, new int[]{1, 2},
                    new int[]{1, 1, 9}, new int[]{0});
            assertArrays(arrays(new int[]{0}, new int[]{5}, new int[]{1, 2}, new int[]{1, 1, 9}, new int[]{1, 2, 3}),
                    SortWorkshopChallenge.sortArrays(input));
        }

        @Test
        void testEmptyList() {
            assertEquals(0, SortWorkshopChallenge.sortArrays(arrays()).size());
        }

        @Test
        void testEmptyArraysComeFirst() {
            List<int[]> result = SortWorkshopChallenge.sortArrays(arrays(new int[]{1}, new int[0], new int[]{0, 0}));
            assertArrays(arrays(new int[0], new int[]{1}, new int[]{0, 0}), result);
        }

        @Test
        void testLengthBeatsValues() {
            assertArrays(arrays(new int[]{99}, new int[]{0, 0}),
                    SortWorkshopChallenge.sortArrays(arrays(new int[]{0, 0}, new int[]{99})));
        }

        @Test
        void testFirstDifferenceDecides() {
            assertArrays(arrays(new int[]{1, 9, 9}, new int[]{2, 0, 0}, new int[]{2, 0, 1}),
                    SortWorkshopChallenge.sortArrays(
                            arrays(new int[]{2, 0, 1}, new int[]{2, 0, 0}, new int[]{1, 9, 9})));
        }

        @Test
        void testSecondElementDecides() {
            assertArrays(arrays(new int[]{3, 1}, new int[]{3, 2}, new int[]{3, 3}),
                    SortWorkshopChallenge.sortArrays(arrays(new int[]{3, 3}, new int[]{3, 1}, new int[]{3, 2})));
        }

        @Test
        void testLastElementDecides() {
            assertArrays(arrays(new int[]{1, 1, 1, 1}, new int[]{1, 1, 1, 2}),
                    SortWorkshopChallenge.sortArrays(arrays(new int[]{1, 1, 1, 2}, new int[]{1, 1, 1, 1})));
        }

        @Test
        void testNegativeValues() {
            assertArrays(arrays(new int[]{-5, 1}, new int[]{-1, -1}, new int[]{-1, 0}),
                    SortWorkshopChallenge.sortArrays(arrays(new int[]{-1, 0}, new int[]{-5, 1}, new int[]{-1, -1})));
        }

        @Test
        void testExtremeValuesDoNotOverflow() {
            assertArrays(arrays(new int[]{Integer.MIN_VALUE}, new int[]{0}, new int[]{Integer.MAX_VALUE}),
                    SortWorkshopChallenge.sortArrays(
                            arrays(new int[]{Integer.MAX_VALUE}, new int[]{Integer.MIN_VALUE}, new int[]{0})));
            assertArrays(arrays(new int[]{0, Integer.MIN_VALUE}, new int[]{0, Integer.MAX_VALUE}),
                    SortWorkshopChallenge.sortArrays(
                            arrays(new int[]{0, Integer.MAX_VALUE}, new int[]{0, Integer.MIN_VALUE})));
        }

        @Test
        void testEqualArraysKeepOriginalOrder() {
            int[] first = {2, 2};
            int[] second = {2, 2};
            int[] small = {1};
            List<int[]> result = SortWorkshopChallenge.sortArrays(arrays(first, second, small));
            assertTrue(result.get(0) == small);
            assertTrue(result.get(1) == first);
            assertTrue(result.get(2) == second);
        }

        @Test
        void testOriginalListIsNotModified() {
            int[] a = {5, 5};
            int[] b = {1};
            List<int[]> original = arrays(a, b);
            SortWorkshopChallenge.sortArrays(original);
            assertTrue(original.get(0) == a);
            assertTrue(original.get(1) == b);
        }

        @Test
        void testArraysAreNotChanged() {
            int[] a = {3, 1, 2};
            SortWorkshopChallenge.sortArrays(arrays(a));
            assertArrayEquals(new int[]{3, 1, 2}, a);
        }

        @Test
        void testBigList() {
            int n = 100000;
            List<int[]> expected = new ArrayList<>();
            for (int i = 0; i < n; i++) expected.add(new int[]{i % 3, i / 3, i});
            List<int[]> shuffled = new ArrayList<>(expected);
            Collections.shuffle(shuffled, new Random(6));
            List<int[]> result = SortWorkshopChallenge.sortArrays(shuffled);
            assertEquals(n, result.size());
            for (int i = 1; i < n; i++) {
                int[] p = result.get(i - 1);
                int[] q = result.get(i);
                assertTrue(p[0] < q[0] || (p[0] == q[0] && p[1] < q[1]));
            }
        }
    }

    // ==========================================================
    // CHALLENGE 8: sortListsBySum
    // ==========================================================
    @Nested
    class SortListsBySumTests {
        @Test
        void testExample() {
            List<Integer> a = ints(3, 4);
            List<Integer> b = ints(7);
            List<Integer> c = ints(1, 1, 1);
            List<Integer> d = ints();
            List<Integer> e = ints(-2);
            assertEquals(list(e, d, c, b, a), SortWorkshopChallenge.sortListsBySum(list(a, b, c, d, e)));
        }

        @Test
        void testEmptyOuterList() {
            assertEquals(list(), SortWorkshopChallenge.sortListsBySum(list()));
        }

        @Test
        void testSingle() {
            assertEquals(list(ints(1, 2)), SortWorkshopChallenge.sortListsBySum(list(ints(1, 2))));
        }

        @Test
        void testSimpleSums() {
            assertEquals(list(ints(1), ints(2, 3), ints(9)),
                    SortWorkshopChallenge.sortListsBySum(list(ints(9), ints(2, 3), ints(1))));
        }

        @Test
        void testEmptyListHasSumZero() {
            assertEquals(list(ints(-1), ints(), ints(1)),
                    SortWorkshopChallenge.sortListsBySum(list(ints(1), ints(), ints(-1))));
        }

        @Test
        void testNegativeSums() {
            assertEquals(list(ints(-10), ints(-3, -3), ints(-1, -1), ints(-1)),
                    SortWorkshopChallenge.sortListsBySum(list(ints(-1), ints(-1, -1), ints(-10), ints(-3, -3))));
        }

        @Test
        void testFewerElementsFirstOnSameSum() {
            List<Integer> three = ints(1, 1, 4);
            List<Integer> two = ints(3, 3);
            List<Integer> one = ints(6);
            List<Integer> zero = ints(-1, 7);
            assertEquals(list(one, two, zero, three),
                    SortWorkshopChallenge.sortListsBySum(list(three, two, zero, one)));
        }

        @Test
        void testSizeDoesNotMatterWhenSumsDiffer() {
            assertEquals(list(ints(1, 1, 1, 1), ints(5)),
                    SortWorkshopChallenge.sortListsBySum(list(ints(5), ints(1, 1, 1, 1))));
        }

        @Test
        void testSumsOverflowInt() {
            List<Integer> big = ints(Integer.MAX_VALUE, Integer.MAX_VALUE);
            List<Integer> small = ints(5);
            List<Integer> neg = ints(Integer.MIN_VALUE, Integer.MIN_VALUE);
            assertEquals(list(neg, small, big), SortWorkshopChallenge.sortListsBySum(list(big, small, neg)));
        }

        @Test
        void testEqualListsKeepOriginalOrder() {
            List<Integer> first = ints(2, 2);
            List<Integer> second = ints(2, 2);
            List<Integer> low = ints(1);
            List<List<Integer>> result = SortWorkshopChallenge.sortListsBySum(list(first, second, low));
            assertTrue(result.get(0) == low);
            assertTrue(result.get(1) == first);
            assertTrue(result.get(2) == second);
        }

        @Test
        void testOriginalIsNotModified() {
            List<List<Integer>> original = list(ints(9), ints(1));
            List<List<Integer>> copy = new ArrayList<>(original);
            SortWorkshopChallenge.sortListsBySum(original);
            assertEquals(copy, original);
        }

        @Test
        void testInnerListsAreNotChanged() {
            List<Integer> inner = ints(3, 1, 2);
            SortWorkshopChallenge.sortListsBySum(list(inner, ints(0)));
            assertEquals(ints(3, 1, 2), inner);
        }

        @Test
        void testBigList() {
            int n = 100000;
            List<List<Integer>> expected = new ArrayList<>();
            for (int i = 0; i < n; i++) expected.add(ints(i));
            List<List<Integer>> shuffled = new ArrayList<>(expected);
            Collections.shuffle(shuffled, new Random(7));
            assertEquals(expected, SortWorkshopChallenge.sortListsBySum(shuffled));
        }
    }

    // ==========================================================
    // CHALLENGE 9: sortByRemainder
    // ==========================================================
    @Nested
    class SortByRemainderTests {
        @Test
        void testExample() {
            assertEquals(ints(3, 9, 1, 4, 5), SortWorkshopChallenge.sortByRemainder(ints(5, 3, 9, 4, 1), 3));
        }

        @Test
        void testNegativeExample() {
            assertEquals(ints(-3, -2, 1, -1, 2), SortWorkshopChallenge.sortByRemainder(ints(-1, -2, -3, 1, 2), 3));
        }

        @Test
        void testEmpty() {
            assertEquals(ints(), SortWorkshopChallenge.sortByRemainder(ints(), 5));
        }

        @Test
        void testSingle() {
            assertEquals(ints(7), SortWorkshopChallenge.sortByRemainder(ints(7), 4));
        }

        @Test
        void testKIsOneSortsByValue() {
            assertEquals(ints(-4, 0, 3, 8), SortWorkshopChallenge.sortByRemainder(ints(8, -4, 3, 0), 1));
        }

        @Test
        void testKTwoEvensBeforeOdds() {
            assertEquals(ints(2, 4, 6, 1, 3, 5), SortWorkshopChallenge.sortByRemainder(ints(1, 2, 3, 4, 5, 6), 2));
        }

        @Test
        void testKTwoWithNegatives() {
            assertEquals(ints(-4, 0, 2, -3, 1, 5), SortWorkshopChallenge.sortByRemainder(ints(5, -3, 2, 1, 0, -4), 2));
        }

        @Test
        void testRemaindersFirstThenValue() {
            assertEquals(ints(10, 20, 1, 11, 2), SortWorkshopChallenge.sortByRemainder(ints(11, 2, 20, 1, 10), 10));
        }

        @Test
        void testBiggerKThanNumbers() {
            assertEquals(ints(1, 2, 3), SortWorkshopChallenge.sortByRemainder(ints(3, 1, 2), 100));
        }

        @Test
        void testNegativeRemainderIsNotJavaPercent() {
            // -1 mod 5 = 4 (not -1), so -1 goes AFTER 3 (remainder 3)
            assertEquals(ints(5, 3, -1), SortWorkshopChallenge.sortByRemainder(ints(-1, 3, 5), 5));
            assertEquals(ints(-5, -4, -3, -2, -1), SortWorkshopChallenge.sortByRemainder(ints(-1, -2, -3, -4, -5), 5));
        }

        @Test
        void testExtremeValues() {
            // MIN_VALUE mod 3 = 1, MAX_VALUE mod 3 = 1, 0 mod 3 = 0
            assertEquals(ints(0, Integer.MIN_VALUE, Integer.MAX_VALUE),
                    SortWorkshopChallenge.sortByRemainder(ints(Integer.MAX_VALUE, 0, Integer.MIN_VALUE), 3));
        }

        @Test
        void testDuplicates() {
            assertEquals(ints(3, 3, 6, 1, 1), SortWorkshopChallenge.sortByRemainder(ints(1, 3, 6, 1, 3), 3));
        }

        @Test
        void testOriginalIsNotModified() {
            List<Integer> original = ints(5, 3, 9);
            SortWorkshopChallenge.sortByRemainder(original, 3);
            assertEquals(ints(5, 3, 9), original);
        }

        @Test
        void testBigList() {
            int n = 100000;
            int k = 7;
            List<Integer> input = new ArrayList<>();
            for (int i = 0; i < n; i++) input.add(i - n / 2);
            Collections.shuffle(input, new Random(8));
            List<Integer> result = SortWorkshopChallenge.sortByRemainder(input, k);
            assertEquals(n, result.size());
            for (int i = 1; i < n; i++) {
                int a = result.get(i - 1);
                int b = result.get(i);
                int ra = Math.floorMod(a, k);
                int rb = Math.floorMod(b, k);
                assertTrue(ra < rb || (ra == rb && a < b));
            }
        }
    }

    // ==========================================================
    // CHALLENGE 10: naturalSort
    // ==========================================================
    @Nested
    class NaturalSortTests {
        @Test
        void testExample() {
            assertEquals(list("abc5", "item", "item1", "item2", "item10"),
                    SortWorkshopChallenge.naturalSort(list("item10", "item2", "item1", "item", "abc5")));
        }

        @Test
        void testEmpty() {
            assertEquals(list(), SortWorkshopChallenge.naturalSort(list()));
        }

        @Test
        void testSingle() {
            assertEquals(list("a1"), SortWorkshopChallenge.naturalSort(list("a1")));
        }

        @Test
        void testNumbersAreNumeric() {
            assertEquals(list("file2", "file9", "file10", "file100"),
                    SortWorkshopChallenge.naturalSort(list("file100", "file10", "file9", "file2")));
        }

        @Test
        void testLettersDecideFirst() {
            assertEquals(list("a99", "b1", "c5"), SortWorkshopChallenge.naturalSort(list("c5", "b1", "a99")));
        }

        @Test
        void testNoNumberComesFirst() {
            assertEquals(list("x", "x1", "x2"), SortWorkshopChallenge.naturalSort(list("x2", "x1", "x")));
        }

        @Test
        void testNoNumberBeforeNumbersEvenIfSmall() {
            assertEquals(list("img", "img0", "img3"), SortWorkshopChallenge.naturalSort(list("img3", "img0", "img")));
        }

        @Test
        void testPrefixLetters() {
            // "ab" < "abc" as text, whatever the numbers are
            assertEquals(list("ab9", "abc", "abc1"), SortWorkshopChallenge.naturalSort(list("abc1", "ab9", "abc")));
        }

        @Test
        void testPrefixLettersWithBigNumber() {
            assertEquals(list("ab50", "ab60", "abc1"), SortWorkshopChallenge.naturalSort(list("abc1", "ab60", "ab50")));
        }

        @Test
        void testShorterLettersAreNotAlwaysFirst() {
            // text order: "a" < "aa" < "b", even though "b" is shorter than "aa"
            assertEquals(list("a3", "aa2", "b1"), SortWorkshopChallenge.naturalSort(list("b1", "aa2", "a3")));
        }

        @Test
        void testNineDigitNumbers() {
            assertEquals(list("n99999999", "n123456789", "n999999999"),
                    SortWorkshopChallenge.naturalSort(list("n999999999", "n99999999", "n123456789")));
        }

        @Test
        void testSameNamesKeepAnyOrder() {
            assertEquals(list("a1", "a1", "a2"), SortWorkshopChallenge.naturalSort(list("a2", "a1", "a1")));
        }

        @Test
        void testOriginalIsNotModified() {
            List<String> original = list("b2", "b1");
            SortWorkshopChallenge.naturalSort(original);
            assertEquals(list("b2", "b1"), original);
        }

        @Test
        void testBigList() {
            int n = 100000;
            List<String> byNumber = new ArrayList<>();
            for (int i = 0; i < n; i += 2) byNumber.add("aa" + i);
            for (int i = 1; i < n; i += 2) byNumber.add("ab" + i);
            List<String> shuffled = new ArrayList<>(byNumber);
            Collections.shuffle(shuffled, new Random(9));
            assertEquals(byNumber, SortWorkshopChallenge.naturalSort(shuffled));
        }
    }

    // ==========================================================
    // CHALLENGE 11: categoriesByTotalValue
    // ==========================================================
    @Nested
    class CategoriesByTotalValueTests {
        @Test
        void testExample() {
            List<ShopItem> items = list(item("pen", "office", 150, 10), item("clip", "office", 100, 5),
                    item("desk", "furniture", 5000, 2), item("lamp", "furniture", 2000, 1),
                    item("ball", "toys", 200, 10));
            assertEquals(list("furniture", "office", "toys"), SortWorkshopChallenge.categoriesByTotalValue(items));
        }

        @Test
        void testEmpty() {
            assertEquals(list(), SortWorkshopChallenge.categoriesByTotalValue(list()));
        }

        @Test
        void testSingleItem() {
            assertEquals(list("a"), SortWorkshopChallenge.categoriesByTotalValue(list(item("x", "a", 1, 1))));
        }

        @Test
        void testCategoriesAreDistinct() {
            List<ShopItem> items = list(item("a", "c", 1, 1), item("b", "c", 1, 1), item("c", "c", 1, 1));
            assertEquals(list("c"), SortWorkshopChallenge.categoriesByTotalValue(items));
        }

        @Test
        void testHighestFirst() {
            List<ShopItem> items = list(item("a", "low", 1, 1), item("b", "high", 100, 1), item("c", "mid", 10, 1));
            assertEquals(list("high", "mid", "low"), SortWorkshopChallenge.categoriesByTotalValue(items));
        }

        @Test
        void testTotalIsSumNotBiggestItem() {
            List<ShopItem> items = list(item("a", "many", 10, 1), item("b", "many", 10, 1), item("c", "many", 10, 1),
                    item("d", "one", 25, 1));
            assertEquals(list("many", "one"), SortWorkshopChallenge.categoriesByTotalValue(items));
        }

        @Test
        void testStockMultipliesPrice() {
            List<ShopItem> items = list(item("a", "cheapMany", 1, 1000), item("b", "dearFew", 100, 5));
            assertEquals(list("cheapMany", "dearFew"), SortWorkshopChallenge.categoriesByTotalValue(items));
        }

        @Test
        void testZeroStock() {
            List<ShopItem> items = list(item("a", "empty", 99999, 0), item("b", "full", 1, 1));
            assertEquals(list("full", "empty"), SortWorkshopChallenge.categoriesByTotalValue(items));
        }

        @Test
        void testNameDecidesOnTie() {
            List<ShopItem> items = list(item("a", "zeta", 10, 1), item("b", "alpha", 5, 2), item("c", "mid", 10, 1));
            assertEquals(list("alpha", "mid", "zeta"), SortWorkshopChallenge.categoriesByTotalValue(items));
        }

        @Test
        void testNameTieIsNormalTextOrder() {
            List<ShopItem> items = list(item("a", "b", 1, 1), item("c", "B", 1, 1), item("d", "a", 1, 1));
            assertEquals(list("B", "a", "b"), SortWorkshopChallenge.categoriesByTotalValue(items));
        }

        @Test
        void testValueNeedsLong() {
            List<ShopItem> items = list(item("a", "wrap", 100000, 100000), item("b", "small", 1, 1),
                    item("c", "big", 2_000_000_000, 6));
            // 100000 * 100000 = 10^10 does not fit in an int
            assertEquals(list("big", "wrap", "small"), SortWorkshopChallenge.categoriesByTotalValue(items));
        }

        @Test
        void testSumNeedsLong() {
            List<ShopItem> items = list(item("a", "x", Integer.MAX_VALUE, 1), item("b", "x", Integer.MAX_VALUE, 1),
                    item("c", "y", 5, 5));
            assertEquals(list("x", "y"), SortWorkshopChallenge.categoriesByTotalValue(items));
            assertEquals(list("x", "y"), SortWorkshopChallenge.categoriesByTotalValue(
                    list(item("c", "y", Integer.MAX_VALUE, 1), item("a", "x", Integer.MAX_VALUE, 2))));
        }

        @Test
        void testNegativePrices() {
            List<ShopItem> items = list(item("a", "debt", -500, 1), item("b", "plain", 0, 3), item("c", "gain", 5, 1));
            assertEquals(list("gain", "plain", "debt"), SortWorkshopChallenge.categoriesByTotalValue(items));
        }

        @Test
        void testOriginalIsNotModified() {
            List<ShopItem> original = list(item("a", "x", 1, 1), item("b", "y", 2, 2));
            List<ShopItem> copy = new ArrayList<>(original);
            SortWorkshopChallenge.categoriesByTotalValue(original);
            assertEquals(copy, original);
        }

        @Test
        void testBigList() {
            int n = 100000;
            List<ShopItem> items = new ArrayList<>();
            for (int i = 0; i < n; i++) items.add(item("i" + i, "cat" + String.format("%03d", i % 1000), 3, 1 + i % 7));
            List<String> result = SortWorkshopChallenge.categoriesByTotalValue(items);
            assertEquals(1000, result.size());
            long[] total = new long[1000];
            for (int i = 0; i < n; i++) total[i % 1000] += 3L * (1 + i % 7);
            for (int i = 1; i < 1000; i++) {
                int p = Integer.parseInt(result.get(i - 1).substring(3));
                int q = Integer.parseInt(result.get(i).substring(3));
                assertTrue(total[p] > total[q] || (total[p] == total[q] && p < q));
            }
        }
    }

    // ==========================================================
    // CHALLENGE 12: byField
    // ==========================================================
    @Nested
    class ByFieldTests {
        private final ShopItem apple = item("apple", "f", 300, 5);
        private final ShopItem banana = item("banana", "f", 100, 50);
        private final ShopItem cherry = item("cherry", "f", 200, 5);

        @Test
        void testNameAscending() {
            List<ShopItem> items = list(cherry, apple, banana);
            items.sort(SortWorkshopChallenge.byField("name", true));
            assertEquals(list(apple, banana, cherry), items);
        }

        @Test
        void testNameDescending() {
            List<ShopItem> items = list(cherry, apple, banana);
            items.sort(SortWorkshopChallenge.byField("name", false));
            assertEquals(list(cherry, banana, apple), items);
        }

        @Test
        void testNameAscendingExtended() {
            List<ShopItem> items = list(cherry, apple, banana);
            items.sort(SortWorkshopChallenge.byFieldExtended("name", true));
            assertEquals(list(apple, banana, cherry), items);
        }

        @Test
        void testNameDescendingExtended() {
            List<ShopItem> items = list(cherry, apple, banana);
            items.sort(SortWorkshopChallenge.byFieldExtended("name", false));
            assertEquals(list(cherry, banana, apple), items);
        }

        @Test
        void testPriceAscending() {
            List<ShopItem> items = list(apple, banana, cherry);
            items.sort(SortWorkshopChallenge.byField("price", true));
            assertEquals(list(banana, cherry, apple), items);
        }

        @Test
        void testPriceDescending() {
            List<ShopItem> items = list(apple, banana, cherry);
            items.sort(SortWorkshopChallenge.byField("price", false));
            assertEquals(list(apple, cherry, banana), items);
        }

        @Test
        void testStockAscendingIsStableOnTies() {
            List<ShopItem> items = list(banana, cherry, apple);
            items.sort(SortWorkshopChallenge.byField("stock", true));
            assertEquals(list(cherry, apple, banana), items);
        }

        @Test
        void testStockDescendingIsStableOnTies() {
            List<ShopItem> items = list(apple, cherry, banana);
            items.sort(SortWorkshopChallenge.byField("stock", false));
            assertEquals(list(banana, apple, cherry), items);
        }

        @Test
        void testEqualFieldComparesAsZero() {
            assertEquals(0, SortWorkshopChallenge.byField("stock", true).compare(apple, cherry));
            assertEquals(0, SortWorkshopChallenge.byField("stock", false).compare(apple, cherry));
            Comparator<ShopItem> price = SortWorkshopChallenge.byField("price", true);
            assertEquals(0, price.compare(item("a", "x", 7, 1), item("b", "y", 7, 2)));
            Comparator<ShopItem> name = SortWorkshopChallenge.byField("name", false);
            assertEquals(0, name.compare(item("same", "x", 1, 1), item("same", "y", 2, 2)));
        }

        @Test
        void testSignOfCompare() {
            assertTrue(SortWorkshopChallenge.byField("price", true).compare(banana, apple) < 0);
            assertTrue(SortWorkshopChallenge.byField("price", true).compare(apple, banana) > 0);
            assertTrue(SortWorkshopChallenge.byField("price", false).compare(banana, apple) > 0);
            assertTrue(SortWorkshopChallenge.byField("price", false).compare(apple, banana) < 0);
            assertTrue(SortWorkshopChallenge.byField("name", true).compare(apple, banana) < 0);
            assertTrue(SortWorkshopChallenge.byField("name", false).compare(apple, banana) > 0);
            assertTrue(SortWorkshopChallenge.byField("stock", true).compare(apple, banana) < 0);
            assertTrue(SortWorkshopChallenge.byField("stock", false).compare(apple, banana) > 0);
        }

        @Test
        void testDescendingIsExactReverse() {
            List<ShopItem> items = list(apple, banana, cherry, item("date", "f", 100, 1));
            for (String field : List.of("name", "price", "stock")) {
                Comparator<ShopItem> up = SortWorkshopChallenge.byField(field, true);
                Comparator<ShopItem> down = SortWorkshopChallenge.byField(field, false);
                for (ShopItem a : items) {
                    for (ShopItem b : items) {
                        assertEquals(Integer.signum(up.compare(a, b)), -Integer.signum(down.compare(a, b)));
                    }
                }
            }
        }

        @Test
        void testExtremePricesDoNotOverflow() {
            ShopItem min = priced("min", Integer.MIN_VALUE);
            ShopItem max = priced("max", Integer.MAX_VALUE);
            assertTrue(SortWorkshopChallenge.byField("price", true).compare(min, max) < 0);
            assertTrue(SortWorkshopChallenge.byField("price", true).compare(max, min) > 0);
            assertTrue(SortWorkshopChallenge.byField("price", false).compare(min, max) > 0);
        }

        @Test
        void testExtremeStocksDoNotOverflow() {
            ShopItem low = item("a", "x", 1, Integer.MIN_VALUE);
            ShopItem high = item("b", "x", 1, Integer.MAX_VALUE);
            assertTrue(SortWorkshopChallenge.byField("stock", true).compare(low, high) < 0);
            assertTrue(SortWorkshopChallenge.byField("stock", false).compare(low, high) > 0);
        }

        @Test
        void testNameIsNormalTextOrder() {
            Comparator<ShopItem> c = SortWorkshopChallenge.byField("name", true);
            assertTrue(c.compare(item("Zed", "x", 1, 1), item("apple", "x", 1, 1)) < 0);
        }

        @Test
        void testEachCallGivesIndependentComparator() {
            Comparator<ShopItem> byName = SortWorkshopChallenge.byField("name", true);
            Comparator<ShopItem> byPriceDown = SortWorkshopChallenge.byField("price", false);
            assertTrue(byName.compare(apple, banana) < 0);
            assertTrue(byPriceDown.compare(apple, banana) < 0);
            assertTrue(byName.compare(apple, banana) < 0);
        }

        @Test
        void testWorksWithThenComparing() {
            List<ShopItem> items = list(apple, banana, cherry);
            items.sort(SortWorkshopChallenge.byField("stock", true)
                    .thenComparing(SortWorkshopChallenge.byField("price", true)));
            assertEquals(list(cherry, apple, banana), items);
        }
    }

    // ==========================================================
    // CHALLENGE 13: mostStocked
    // ==========================================================
    @Nested
    class MostStockedTests {
        @Test
        void testExample() {
            ShopItem a = item("a", "x", 9, 5);
            ShopItem b = item("b", "x", 20, 7);
            ShopItem c = item("c", "x", 10, 7);
            ShopItem d = item("d", "x", 10, 7);
            assertTrue(SortWorkshopChallenge.mostStocked(list(a, b, c, d)) == c);
        }

        @Test
        void testSingle() {
            ShopItem a = item("a", "x", 1, 1);
            assertTrue(SortWorkshopChallenge.mostStocked(list(a)) == a);
        }

        @Test
        void testHighestStockWins() {
            ShopItem a = item("a", "x", 1, 5);
            ShopItem b = item("b", "x", 1, 50);
            ShopItem c = item("c", "x", 1, 7);
            assertTrue(SortWorkshopChallenge.mostStocked(list(a, b, c)) == b);
        }

        @Test
        void testHighestStockAtTheStart() {
            ShopItem a = item("a", "x", 1, 50);
            ShopItem b = item("b", "x", 1, 5);
            assertTrue(SortWorkshopChallenge.mostStocked(list(a, b)) == a);
        }

        @Test
        void testHighestStockAtTheEnd() {
            ShopItem a = item("a", "x", 1, 5);
            ShopItem b = item("b", "x", 1, 50);
            assertTrue(SortWorkshopChallenge.mostStocked(list(a, b)) == b);
        }

        @Test
        void testStockBeatsCheapPrice() {
            ShopItem cheapFew = item("a", "x", 1, 2);
            ShopItem dearMany = item("b", "x", 9999, 3);
            assertTrue(SortWorkshopChallenge.mostStocked(list(cheapFew, dearMany)) == dearMany);
        }

        @Test
        void testLowestPriceOnStockTie() {
            ShopItem a = item("a", "x", 30, 4);
            ShopItem b = item("b", "x", 10, 4);
            ShopItem c = item("c", "x", 20, 4);
            assertTrue(SortWorkshopChallenge.mostStocked(list(a, b, c)) == b);
            assertTrue(SortWorkshopChallenge.mostStocked(list(b, a, c)) == b);
            assertTrue(SortWorkshopChallenge.mostStocked(list(a, c, b)) == b);
        }

        @Test
        void testFirstOnFullTie() {
            ShopItem a = item("same", "first", 10, 4);
            ShopItem b = item("same", "first", 10, 4);
            ShopItem c = item("same", "first", 10, 4);
            assertTrue(SortWorkshopChallenge.mostStocked(list(a, b, c)) == a);
            assertTrue(SortWorkshopChallenge.mostStocked(list(c, b, a)) == c);
        }

        @Test
        void testFirstOnFullTieAfterALowerItem() {
            ShopItem low = item("low", "x", 1, 1);
            ShopItem a = item("a", "x", 10, 4);
            ShopItem b = item("a", "x", 10, 4);
            assertTrue(SortWorkshopChallenge.mostStocked(list(low, a, b)) == a);
        }

        @Test
        void testNegativeStockAndPrice() {
            ShopItem a = item("a", "x", -5, -3);
            ShopItem b = item("b", "x", -9, -3);
            ShopItem c = item("c", "x", -100, -4);
            assertTrue(SortWorkshopChallenge.mostStocked(list(a, b, c)) == b);
        }

        @Test
        void testExtremeValues() {
            ShopItem a = item("a", "x", Integer.MAX_VALUE, Integer.MAX_VALUE);
            ShopItem b = item("b", "x", Integer.MIN_VALUE, Integer.MAX_VALUE);
            ShopItem c = item("c", "x", 0, Integer.MIN_VALUE);
            assertTrue(SortWorkshopChallenge.mostStocked(list(c, a, b)) == b);
        }

        @Test
        void testOriginalIsNotModified() {
            ShopItem a = item("a", "x", 1, 1);
            ShopItem b = item("b", "x", 1, 9);
            List<ShopItem> original = list(a, b);
            SortWorkshopChallenge.mostStocked(original);
            assertEquals(list(a, b), original);
        }

        @Test
        void testBigList() {
            int n = 100000;
            List<ShopItem> items = new ArrayList<>();
            for (int i = 0; i < n; i++) items.add(item("i" + i, "x", 1000 + (i / 500) % 50, i % 500));
            ShopItem expected = null;
            for (ShopItem it : items) {
                if (it.stock() == 499 && it.priceCents() == 1000) {
                    expected = it;
                    break;
                }
            }
            assertTrue(SortWorkshopChallenge.mostStocked(items) == expected);
        }
    }

    // ==========================================================
    // CHALLENGE 14: sortBooks
    // ==========================================================
    @Nested
    class SortBooksTests {
        @Test
        void testExample() {
            LibraryBook b = book("b", "tolkien", 1954);
            LibraryBook a = book("a", "Tolkien", 1937);
            LibraryBook c = book("c", "austen", 1813);
            LibraryBook d = book("d", "TOLKIEN", 1954);
            assertEquals(list(c, b, d, a), SortWorkshopChallenge.sortBooks(list(b, a, c, d)));
        }

        @Test
        void testEmpty() {
            assertEquals(list(), SortWorkshopChallenge.sortBooks(list()));
        }

        @Test
        void testSingle() {
            LibraryBook a = book("a", "x", 1);
            assertEquals(list(a), SortWorkshopChallenge.sortBooks(list(a)));
        }

        @Test
        void testAuthorOrder() {
            LibraryBook a = book("t1", "adams", 2000);
            LibraryBook b = book("t2", "brown", 1990);
            LibraryBook c = book("t3", "clarke", 1980);
            assertEquals(list(a, b, c), SortWorkshopChallenge.sortBooks(list(c, a, b)));
        }

        @Test
        void testAuthorIgnoresCase() {
            LibraryBook upper = book("t1", "Zola", 1900);
            LibraryBook lower = book("t2", "adams", 1900);
            LibraryBook mixed = book("t3", "Brown", 1900);
            assertEquals(list(lower, mixed, upper), SortWorkshopChallenge.sortBooks(list(upper, lower, mixed)));
        }

        @Test
        void testSameAuthorDifferentCaseCountsAsSame() {
            LibraryBook old = book("x", "Poe", 1840);
            LibraryBook recent = book("y", "poe", 1845);
            assertEquals(list(recent, old), SortWorkshopChallenge.sortBooks(list(old, recent)));
            assertEquals(list(recent, old), SortWorkshopChallenge.sortBooks(list(recent, old)));
        }

        @Test
        void testNewestYearFirst() {
            LibraryBook a = book("a", "same", 1990);
            LibraryBook b = book("b", "same", 2010);
            LibraryBook c = book("c", "same", 2000);
            assertEquals(list(b, c, a), SortWorkshopChallenge.sortBooks(list(a, b, c)));
        }

        @Test
        void testAuthorBeatsYear() {
            LibraryBook newA = book("a", "aaa", 2020);
            LibraryBook oldB = book("b", "bbb", 1500);
            assertEquals(list(newA, oldB), SortWorkshopChallenge.sortBooks(list(oldB, newA)));
        }

        @Test
        void testTitleOnSameAuthorAndYear() {
            LibraryBook a = book("alpha", "x", 2000);
            LibraryBook b = book("beta", "x", 2000);
            LibraryBook c = book("gamma", "x", 2000);
            assertEquals(list(a, b, c), SortWorkshopChallenge.sortBooks(list(c, a, b)));
        }

        @Test
        void testTitleIsNormalTextOrder() {
            LibraryBook upper = book("Zebra", "x", 2000);
            LibraryBook lower = book("apple", "x", 2000);
            assertEquals(list(upper, lower), SortWorkshopChallenge.sortBooks(list(lower, upper)));
        }

        @Test
        void testFullyEqualKeepsOriginalOrder() {
            LibraryBook first = book("same", "Poe", 1840);
            LibraryBook second = book("same", "Poe", 1840);
            LibraryBook early = book("zzz", "Austen", 1900);
            List<LibraryBook> result = SortWorkshopChallenge.sortBooks(list(first, second, early));
            assertEquals(list(early, first, second), result);
        }

        @Test
        void testExtremeYears() {
            LibraryBook min = book("a", "x", Integer.MIN_VALUE);
            LibraryBook max = book("b", "x", Integer.MAX_VALUE);
            assertEquals(list(max, min), SortWorkshopChallenge.sortBooks(list(min, max)));
        }

        @Test
        void testOriginalIsNotModified() {
            List<LibraryBook> original = list(book("b", "z", 1), book("a", "a", 1));
            List<LibraryBook> copy = new ArrayList<>(original);
            SortWorkshopChallenge.sortBooks(original);
            assertEquals(copy, original);
        }

        @Test
        void testBigList() {
            int n = 100000;
            List<LibraryBook> expected = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                String author = (i % 2 == 0 ? "Author" : "author") + String.format("%04d", i / 100);
                expected.add(book(String.format("t%06d", i), author, 3000 - i % 100));
            }
            List<LibraryBook> shuffled = new ArrayList<>(expected);
            Collections.shuffle(shuffled, new Random(10));
            List<LibraryBook> result = SortWorkshopChallenge.sortBooks(shuffled);
            assertEquals(n, result.size());
            for (int i = 1; i < n; i++) {
                LibraryBook p = result.get(i - 1);
                LibraryBook q = result.get(i);
                int byAuthor = p.author().compareToIgnoreCase(q.author());
                assertTrue(byAuthor < 0 || (byAuthor == 0 && (p.year() > q.year()
                        || (p.year() == q.year() && p.title().compareTo(q.title()) < 0))));
            }
        }
    }

    // ==========================================================
    // CHALLENGE 15: sortByComparators
    // ==========================================================
    @Nested
    class SortByComparatorsTests {
        private final Comparator<String> byLength = Comparator.comparingInt(String::length);
        private final Comparator<String> reverseText = Comparator.reverseOrder();
        private final Comparator<String> naturalText = Comparator.naturalOrder();
        private final Comparator<String> ignoreCase = String.CASE_INSENSITIVE_ORDER;

        @Test
        void testExampleOneComparator() {
            assertEquals(list("a", "d", "bb", "cc"),
                    SortWorkshopChallenge.sortByComparators(list("bb", "a", "cc", "d"), list(byLength)));
        }

        @Test
        void testExampleTwoComparators() {
            assertEquals(list("d", "a", "cc", "bb"),
                    SortWorkshopChallenge.sortByComparators(list("bb", "a", "cc", "d"), list(byLength, reverseText)));
        }

        @Test
        void testEmptyWords() {
            assertEquals(list(), SortWorkshopChallenge.sortByComparators(list(), list(byLength)));
        }

        @Test
        void testNoComparatorsKeepsOrder() {
            assertEquals(list("c", "a", "b"), SortWorkshopChallenge.sortByComparators(list("c", "a", "b"), list()));
        }

        @Test
        void testSingleWord() {
            assertEquals(list("x"), SortWorkshopChallenge.sortByComparators(list("x"), list(byLength, naturalText)));
        }

        @Test
        void testFirstComparatorHasPriority() {
            assertEquals(list("zz", "b", "a"),
                    SortWorkshopChallenge.sortByComparators(list("a", "b", "zz"), list(reverseText, byLength)));
            assertEquals(list("a", "b", "zz"),
                    SortWorkshopChallenge.sortByComparators(list("zz", "b", "a"), list(byLength, naturalText)));
        }

        @Test
        void testOrderOfComparatorsMatters() {
            List<String> words = list("bb", "a", "aa", "b");
            assertEquals(list("a", "b", "aa", "bb"),
                    SortWorkshopChallenge.sortByComparators(words, list(byLength, naturalText)));
            assertEquals(list("a", "aa", "b", "bb"),
                    SortWorkshopChallenge.sortByComparators(words, list(naturalText, byLength)));
        }

        @Test
        void testThirdComparatorIsUsed() {
            Comparator<String> lastChar = Comparator.comparing(s -> s.charAt(s.length() - 1));
            Comparator<String> firstChar = Comparator.comparing(s -> s.charAt(0));
            assertEquals(list("ac", "bc", "ab", "bb"),
                    SortWorkshopChallenge.sortByComparators(list("bb", "ab", "bc", "ac"),
                            list(byLength, lastChar.reversed(), firstChar)));
        }

        @Test
        void testAllEqualKeepsOriginalOrder() {
            assertEquals(list("bb", "aa", "cc"),
                    SortWorkshopChallenge.sortByComparators(list("bb", "aa", "cc"), list(byLength)));
            assertEquals(list("bb", "aa", "cc"),
                    SortWorkshopChallenge.sortByComparators(list("bb", "aa", "cc"), list(byLength, byLength)));
        }

        @Test
        void testStableWhenLastComparatorTies() {
            assertEquals(list("a", "A", "b", "B"),
                    SortWorkshopChallenge.sortByComparators(list("a", "A", "b", "B"), list(ignoreCase)));
            assertEquals(list("A", "a", "B", "b"),
                    SortWorkshopChallenge.sortByComparators(list("A", "a", "B", "b"), list(ignoreCase)));
        }

        @Test
        void testDuplicates() {
            assertEquals(list("a", "a", "b", "b"),
                    SortWorkshopChallenge.sortByComparators(list("b", "a", "b", "a"), list(naturalText)));
        }

        @Test
        void testOriginalListsAreNotModified() {
            List<String> words = list("b", "a");
            List<Comparator<String>> comparators = list(naturalText);
            SortWorkshopChallenge.sortByComparators(words, comparators);
            assertEquals(list("b", "a"), words);
            assertEquals(1, comparators.size());
        }

        @Test
        void testBigList() {
            int n = 100000;
            List<String> input = new ArrayList<>();
            for (int i = 0; i < n; i++) input.add("w" + i);
            Collections.shuffle(input, new Random(11));
            List<String> result = SortWorkshopChallenge.sortByComparators(input, list(byLength, naturalText));
            assertEquals(n, result.size());
            for (int i = 1; i < n; i++) {
                String p = result.get(i - 1);
                String q = result.get(i);
                assertTrue(p.length() < q.length() || (p.length() == q.length() && p.compareTo(q) < 0));
            }
        }
    }
}