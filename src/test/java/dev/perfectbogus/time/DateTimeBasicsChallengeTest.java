package dev.perfectbogus.time;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DateTimeBasicsChallengeTest {

    private static LocalDate date(int year, int month, int day) {
        return LocalDate.of(year, month, day);
    }

    private static LocalDateTime at(int year, int month, int day, int hour, int minute) {
        return LocalDateTime.of(year, month, day, hour, minute);
    }

    private static List<LocalDate> dates(LocalDate... values) {
        return new ArrayList<>(List.of(values));
    }

    // ==========================================================
    // CHALLENGE 1: parseDate
    // ==========================================================
    @Nested
    class ParseDateTests {
        private void assertInvalid(String text) {
            try {
                LocalDate result = DateTimeBasicsChallenge.parseDate(text);
                assertTrue(result == null);
            } catch (DateTimeParseException expected) {
                // ok
            }
        }

        @Test
        void testExample() {
            assertEquals(date(2024, 3, 15), DateTimeBasicsChallenge.parseDate("15/03/2024"));
        }

        @Test
        void testFirstDayOfTheYear() {
            assertEquals(date(2024, 1, 1), DateTimeBasicsChallenge.parseDate("01/01/2024"));
        }

        @Test
        void testLastDayOfTheYear() {
            assertEquals(date(1999, 12, 31), DateTimeBasicsChallenge.parseDate("31/12/1999"));
        }

        @Test
        void testDayComesFirstThenMonth() {
            assertEquals(date(2024, 5, 4), DateTimeBasicsChallenge.parseDate("04/05/2024"));
            assertEquals(date(2024, 4, 5), DateTimeBasicsChallenge.parseDate("05/04/2024"));
        }

        @Test
        void testDayBiggerThan12() {
            assertEquals(date(2024, 2, 29), DateTimeBasicsChallenge.parseDate("29/02/2024"));
            assertEquals(date(2023, 7, 13), DateTimeBasicsChallenge.parseDate("13/07/2023"));
        }

        @Test
        void testLeapDays() {
            assertEquals(date(2000, 2, 29), DateTimeBasicsChallenge.parseDate("29/02/2000"));
            assertEquals(date(2020, 2, 29), DateTimeBasicsChallenge.parseDate("29/02/2020"));
        }

        @Test
        void testOldAndFutureYears() {
            assertEquals(date(1970, 1, 1), DateTimeBasicsChallenge.parseDate("01/01/1970"));
            assertEquals(date(2099, 6, 30), DateTimeBasicsChallenge.parseDate("30/06/2099"));
        }

        @Test
        void testDayThatDoesNotExistInFebruary() {
            assertInvalid("31/02/2024");
            assertInvalid("30/02/2024");
        }

        @Test
        void testLeapDayInANormalYear() {
            assertInvalid("29/02/2023");
            assertInvalid("29/02/1900");
        }

        @Test
        void testDay31InAMonthWith30Days() {
            assertInvalid("31/04/2024");
            assertInvalid("31/06/2024");
            assertInvalid("31/09/2024");
            assertInvalid("31/11/2024");
        }

        @Test
        void testDayZeroOrTooBig() {
            assertInvalid("00/01/2024");
            assertInvalid("32/01/2024");
        }

        @Test
        void testMonthZeroOrTooBig() {
            assertInvalid("15/00/2024");
            assertInvalid("15/13/2024");
        }

        @Test
        void testWrongFormat() {
            assertInvalid("2024-03-15");
            assertInvalid("15-03-2024");
            assertInvalid("hello");
            assertInvalid("");
        }
    }

    // ==========================================================
    // CHALLENGE 2: formatDate
    // ==========================================================
    @Nested
    class FormatDateTests {
        @Test
        void testExamples() {
            assertEquals("Friday, 15 March 2024", DateTimeBasicsChallenge.formatDate(date(2024, 3, 15)));
            assertEquals("Monday, 1 January 2024", DateTimeBasicsChallenge.formatDate(date(2024, 1, 1)));
        }

        @Test
        void testNoLeadingZeroInTheDay() {
            assertEquals("Thursday, 4 January 2024", DateTimeBasicsChallenge.formatDate(date(2024, 1, 4)));
            assertEquals("Wednesday, 9 October 2024", DateTimeBasicsChallenge.formatDate(date(2024, 10, 9)));
        }

        @Test
        void testTwoDigitDay() {
            assertEquals("Tuesday, 31 December 2024", DateTimeBasicsChallenge.formatDate(date(2024, 12, 31)));
            assertEquals("Sunday, 10 March 2024", DateTimeBasicsChallenge.formatDate(date(2024, 3, 10)));
        }

        @Test
        void testEveryDayOfTheWeek() {
            assertEquals("Monday, 4 March 2024", DateTimeBasicsChallenge.formatDate(date(2024, 3, 4)));
            assertEquals("Tuesday, 5 March 2024", DateTimeBasicsChallenge.formatDate(date(2024, 3, 5)));
            assertEquals("Wednesday, 6 March 2024", DateTimeBasicsChallenge.formatDate(date(2024, 3, 6)));
            assertEquals("Thursday, 7 March 2024", DateTimeBasicsChallenge.formatDate(date(2024, 3, 7)));
            assertEquals("Friday, 8 March 2024", DateTimeBasicsChallenge.formatDate(date(2024, 3, 8)));
            assertEquals("Saturday, 9 March 2024", DateTimeBasicsChallenge.formatDate(date(2024, 3, 9)));
            assertEquals("Sunday, 10 March 2024", DateTimeBasicsChallenge.formatDate(date(2024, 3, 10)));
        }

        @Test
        void testEveryMonthName() {
            String[] names = {"January", "February", "March", "April", "May", "June", "July", "August",
                    "September", "October", "November", "December"};
            for (int month = 1; month <= 12; month++) {
                String text = DateTimeBasicsChallenge.formatDate(date(2024, month, 1));
                assertTrue(text.contains(" 1 " + names[month - 1] + " 2024"));
            }
        }

        @Test
        void testLeapDay() {
            assertEquals("Thursday, 29 February 2024", DateTimeBasicsChallenge.formatDate(date(2024, 2, 29)));
        }

        @Test
        void testYearIsFourDigits() {
            assertEquals("Saturday, 1 January 2000", DateTimeBasicsChallenge.formatDate(date(2000, 1, 1)));
            assertEquals("Thursday, 1 January 1970", DateTimeBasicsChallenge.formatDate(date(1970, 1, 1)));
        }

        @Test
        void testAlwaysEnglishNames() {
            java.util.Locale old = java.util.Locale.getDefault();
            try {
                java.util.Locale.setDefault(java.util.Locale.forLanguageTag("es-MX"));
                assertEquals("Friday, 15 March 2024", DateTimeBasicsChallenge.formatDate(date(2024, 3, 15)));
            } finally {
                java.util.Locale.setDefault(old);
            }
        }

        @Test
        void testDayAndMonthAreNotMixedUp() {
            assertEquals("Wednesday, 3 January 2024", DateTimeBasicsChallenge.formatDate(date(2024, 1, 3)));
            assertEquals("Thursday, 1 February 2024", DateTimeBasicsChallenge.formatDate(date(2024, 2, 1)));
        }
    }

    // ==========================================================
    // CHALLENGE 3: daysBetween
    // ==========================================================
    @Nested
    class DaysBetweenTests {
        @Test
        void testExamples() {
            assertEquals(2, DateTimeBasicsChallenge.daysBetween(date(2024, 2, 28), date(2024, 3, 1)));
            assertEquals(-2, DateTimeBasicsChallenge.daysBetween(date(2024, 3, 1), date(2024, 2, 28)));
        }

        @Test
        void testSameDay() {
            assertEquals(0, DateTimeBasicsChallenge.daysBetween(date(2024, 5, 5), date(2024, 5, 5)));
        }

        @Test
        void testNextDay() {
            assertEquals(1, DateTimeBasicsChallenge.daysBetween(date(2024, 5, 5), date(2024, 5, 6)));
            assertEquals(-1, DateTimeBasicsChallenge.daysBetween(date(2024, 5, 6), date(2024, 5, 5)));
        }

        @Test
        void testAcrossMonths() {
            assertEquals(31, DateTimeBasicsChallenge.daysBetween(date(2024, 1, 1), date(2024, 2, 1)));
            assertEquals(30, DateTimeBasicsChallenge.daysBetween(date(2024, 4, 1), date(2024, 5, 1)));
        }

        @Test
        void testFebruaryInLeapAndNormalYears() {
            assertEquals(29, DateTimeBasicsChallenge.daysBetween(date(2024, 2, 1), date(2024, 3, 1)));
            assertEquals(28, DateTimeBasicsChallenge.daysBetween(date(2023, 2, 1), date(2023, 3, 1)));
        }

        @Test
        void testWholeYears() {
            assertEquals(366, DateTimeBasicsChallenge.daysBetween(date(2024, 1, 1), date(2025, 1, 1)));
            assertEquals(365, DateTimeBasicsChallenge.daysBetween(date(2023, 1, 1), date(2024, 1, 1)));
        }

        @Test
        void testLongPeriods() {
            assertEquals(3653, DateTimeBasicsChallenge.daysBetween(date(2020, 1, 1), date(2030, 1, 1)));
            assertEquals(36524, DateTimeBasicsChallenge.daysBetween(date(1900, 1, 1), date(2000, 1, 1)));
        }

        @Test
        void testMoreThanIntCanHold() {
            LocalDate min = date(-999999999, 1, 1);
            LocalDate max = date(999999999, 12, 31);
            long days = DateTimeBasicsChallenge.daysBetween(min, max);
            assertTrue(days > 700_000_000_000L);
            assertEquals(days, -DateTimeBasicsChallenge.daysBetween(max, min));
        }

        @Test
        void testNegativeOverMonths() {
            assertEquals(-60, DateTimeBasicsChallenge.daysBetween(date(2024, 3, 1), date(2024, 1, 1)));
        }

        @Test
        void testUnixEpoch() {
            assertEquals(19723, DateTimeBasicsChallenge.daysBetween(date(1970, 1, 1), date(2024, 1, 1)));
        }

        @Test
        void testLeapDay() {
            assertEquals(1, DateTimeBasicsChallenge.daysBetween(date(2024, 2, 28), date(2024, 2, 29)));
            assertEquals(1, DateTimeBasicsChallenge.daysBetween(date(2024, 2, 29), date(2024, 3, 1)));
        }
    }

    // ==========================================================
    // CHALLENGE 4: plusWorkingDays
    // ==========================================================
    @Nested
    class PlusWorkingDaysTests {
        @Test
        void testExamples() {
            assertEquals(date(2024, 3, 18), DateTimeBasicsChallenge.plusWorkingDays(date(2024, 3, 15), 1));
            assertEquals(date(2024, 3, 18), DateTimeBasicsChallenge.plusWorkingDays(date(2024, 3, 16), 1));
            assertEquals(date(2024, 3, 25), DateTimeBasicsChallenge.plusWorkingDays(date(2024, 3, 18), 5));
        }

        @Test
        void testZeroDaysKeepsTheStart() {
            assertEquals(date(2024, 3, 16), DateTimeBasicsChallenge.plusWorkingDays(date(2024, 3, 16), 0));
            assertEquals(date(2024, 3, 17), DateTimeBasicsChallenge.plusWorkingDays(date(2024, 3, 17), 0));
            assertEquals(date(2024, 3, 13), DateTimeBasicsChallenge.plusWorkingDays(date(2024, 3, 13), 0));
        }

        @Test
        void testInsideTheWeek() {
            assertEquals(date(2024, 3, 13), DateTimeBasicsChallenge.plusWorkingDays(date(2024, 3, 11), 2));
            assertEquals(date(2024, 3, 15), DateTimeBasicsChallenge.plusWorkingDays(date(2024, 3, 11), 4));
        }

        @Test
        void testFridayPlusOneIsMonday() {
            assertEquals(date(2024, 3, 18), DateTimeBasicsChallenge.plusWorkingDays(date(2024, 3, 15), 1));
        }

        @Test
        void testFromSunday() {
            assertEquals(date(2024, 3, 18), DateTimeBasicsChallenge.plusWorkingDays(date(2024, 3, 17), 1));
            assertEquals(date(2024, 3, 19), DateTimeBasicsChallenge.plusWorkingDays(date(2024, 3, 17), 2));
        }

        @Test
        void testFromSaturday() {
            assertEquals(date(2024, 3, 22), DateTimeBasicsChallenge.plusWorkingDays(date(2024, 3, 16), 5));
        }

        @Test
        void testResultIsNeverAWeekend() {
            LocalDate start = date(2024, 1, 1);
            for (int days = 1; days <= 60; days++) {
                DayOfWeek day = DateTimeBasicsChallenge.plusWorkingDays(start, days).getDayOfWeek();
                assertTrue(day != DayOfWeek.SATURDAY && day != DayOfWeek.SUNDAY);
            }
        }

        @Test
        void testWholeWeeks() {
            assertEquals(date(2024, 3, 25), DateTimeBasicsChallenge.plusWorkingDays(date(2024, 3, 11), 10));
            assertEquals(date(2024, 4, 8), DateTimeBasicsChallenge.plusWorkingDays(date(2024, 3, 11), 20));
        }

        @Test
        void testAcrossMonthAndYear() {
            assertEquals(date(2025, 1, 1), DateTimeBasicsChallenge.plusWorkingDays(date(2024, 12, 31), 1));
            assertEquals(date(2024, 3, 1), DateTimeBasicsChallenge.plusWorkingDays(date(2024, 2, 28), 2));
        }

        @Test
        void testFromAFridayEveryWeek() {
            assertEquals(date(2024, 3, 22), DateTimeBasicsChallenge.plusWorkingDays(date(2024, 3, 15), 5));
            assertEquals(date(2024, 3, 29), DateTimeBasicsChallenge.plusWorkingDays(date(2024, 3, 15), 10));
        }

        @Test
        void testBigNumber() {
            // 100,000 working days = 20,000 weeks exactly, so the weekday stays the same
            assertEquals(date(2024, 3, 18).plusWeeks(20000),
                    DateTimeBasicsChallenge.plusWorkingDays(date(2024, 3, 18), 100000));
            assertEquals(date(2024, 3, 15).plusWeeks(20000),
                    DateTimeBasicsChallenge.plusWorkingDays(date(2024, 3, 15), 100000));
        }

        @Test
        void testCountMatchesDaysBetween() {
            LocalDate start = date(2024, 3, 13);
            LocalDate end = DateTimeBasicsChallenge.plusWorkingDays(start, 37);
            long working = 0;
            for (LocalDate d = start.plusDays(1); !d.isAfter(end); d = d.plusDays(1)) {
                if (d.getDayOfWeek() != DayOfWeek.SATURDAY && d.getDayOfWeek() != DayOfWeek.SUNDAY) working++;
            }
            assertEquals(37, working);
        }
    }

    // ==========================================================
    // CHALLENGE 5: daysUntilBirthday
    // ==========================================================
    @Nested
    class DaysUntilBirthdayTests {
        @Test
        void testExamples() {
            assertEquals(5, DateTimeBasicsChallenge.daysUntilBirthday(date(1990, 6, 15), date(2024, 6, 10)));
            assertEquals(364, DateTimeBasicsChallenge.daysUntilBirthday(date(1990, 6, 15), date(2024, 6, 16)));
            assertEquals(27, DateTimeBasicsChallenge.daysUntilBirthday(date(2000, 2, 29), date(2023, 2, 1)));
        }

        @Test
        void testBirthdayToday() {
            assertEquals(0, DateTimeBasicsChallenge.daysUntilBirthday(date(1990, 6, 15), date(2024, 6, 15)));
        }

        @Test
        void testBirthdayTomorrow() {
            assertEquals(1, DateTimeBasicsChallenge.daysUntilBirthday(date(1990, 6, 15), date(2024, 6, 14)));
        }

        @Test
        void testBirthdayYesterdayMeansNextYear() {
            // next birthday is 2025-06-15 (2024-02-29 is already behind)
            assertEquals(364, DateTimeBasicsChallenge.daysUntilBirthday(date(1990, 6, 15), date(2024, 6, 16)));
            assertEquals(365, DateTimeBasicsChallenge.daysUntilBirthday(date(1990, 6, 15), date(2023, 6, 16)));
        }

        @Test
        void testBirthdayLaterThisYear() {
            assertEquals(30, DateTimeBasicsChallenge.daysUntilBirthday(date(1985, 12, 25), date(2024, 11, 25)));
        }

        @Test
        void testBirthdayEarlierInTheYear() {
            assertEquals(31, DateTimeBasicsChallenge.daysUntilBirthday(date(1985, 1, 31), date(2024, 12, 31)));
        }

        @Test
        void testNewYearsDay() {
            assertEquals(1, DateTimeBasicsChallenge.daysUntilBirthday(date(2000, 1, 1), date(2024, 12, 31)));
            assertEquals(0, DateTimeBasicsChallenge.daysUntilBirthday(date(2000, 1, 1), date(2025, 1, 1)));
        }

        @Test
        void testNextYearIsALeapYear() {
            // from 2023-03-01 to 2024-02-28
            assertEquals(364, DateTimeBasicsChallenge.daysUntilBirthday(date(1990, 2, 28), date(2023, 3, 1)));
            // from 2023-03-03 to 2024-03-02 passes the 29th of February
            assertEquals(365, DateTimeBasicsChallenge.daysUntilBirthday(date(1990, 3, 2), date(2023, 3, 3)));
            assertEquals(0, DateTimeBasicsChallenge.daysUntilBirthday(date(1990, 3, 2), date(2023, 3, 2)));
        }

        @Test
        void testLeapDayBornOnALeapYearToday() {
            assertEquals(0, DateTimeBasicsChallenge.daysUntilBirthday(date(2000, 2, 29), date(2024, 2, 29)));
            assertEquals(1, DateTimeBasicsChallenge.daysUntilBirthday(date(2000, 2, 29), date(2024, 2, 28)));
        }

        @Test
        void testLeapDayBornCelebratesOn28InNormalYears() {
            assertEquals(0, DateTimeBasicsChallenge.daysUntilBirthday(date(2000, 2, 29), date(2023, 2, 28)));
            assertEquals(1, DateTimeBasicsChallenge.daysUntilBirthday(date(2000, 2, 29), date(2023, 2, 27)));
            assertEquals(1, DateTimeBasicsChallenge.daysUntilBirthday(date(2000, 2, 29), date(2025, 2, 27)));
        }

        @Test
        void testLeapDayBornAfterTheirBirthdayBeforeALeapYear() {
            // 2023-03-01 -> the next one is 2024-02-29
            assertEquals(365, DateTimeBasicsChallenge.daysUntilBirthday(date(2000, 2, 29), date(2023, 3, 1)));
            // 2024-03-01 -> the next one is 2025-02-28
            assertEquals(364, DateTimeBasicsChallenge.daysUntilBirthday(date(2000, 2, 29), date(2024, 3, 1)));
        }

        @Test
        void testBornToday() {
            assertEquals(0, DateTimeBasicsChallenge.daysUntilBirthday(date(2024, 5, 5), date(2024, 5, 5)));
        }
    }

    // ==========================================================
    // CHALLENGE 6: lastDayOfMonth
    // ==========================================================
    @Nested
    class LastDayOfMonthTests {
        @Test
        void testExamples() {
            assertEquals(date(2024, 2, 29), DateTimeBasicsChallenge.lastDayOfMonth(2024, 2));
            assertEquals(date(2023, 2, 28), DateTimeBasicsChallenge.lastDayOfMonth(2023, 2));
            assertEquals(date(2024, 12, 31), DateTimeBasicsChallenge.lastDayOfMonth(2024, 12));
        }

        @Test
        void testMonthsWith31Days() {
            int[] months = {1, 3, 5, 7, 8, 10, 12};
            for (int month : months) assertEquals(date(2023, month, 31),
                    DateTimeBasicsChallenge.lastDayOfMonth(2023, month));
        }

        @Test
        void testMonthsWith30Days() {
            int[] months = {4, 6, 9, 11};
            for (int month : months) assertEquals(date(2023, month, 30),
                    DateTimeBasicsChallenge.lastDayOfMonth(2023, month));
        }

        @Test
        void testFebruaryInLeapYears() {
            assertEquals(date(2000, 2, 29), DateTimeBasicsChallenge.lastDayOfMonth(2000, 2));
            assertEquals(date(2020, 2, 29), DateTimeBasicsChallenge.lastDayOfMonth(2020, 2));
        }

        @Test
        void testFebruaryInCenturyYears() {
            assertEquals(date(1900, 2, 28), DateTimeBasicsChallenge.lastDayOfMonth(1900, 2));
            assertEquals(date(2100, 2, 28), DateTimeBasicsChallenge.lastDayOfMonth(2100, 2));
        }

        @Test
        void testFebruaryInNormalYears() {
            assertEquals(date(2021, 2, 28), DateTimeBasicsChallenge.lastDayOfMonth(2021, 2));
            assertEquals(date(2025, 2, 28), DateTimeBasicsChallenge.lastDayOfMonth(2025, 2));
        }

        @Test
        void testJanuary() {
            assertEquals(date(2024, 1, 31), DateTimeBasicsChallenge.lastDayOfMonth(2024, 1));
        }

        @Test
        void testEveryMonthOf2024() {
            int[] expected = {31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
            for (int month = 1; month <= 12; month++) {
                assertEquals(date(2024, month, expected[month - 1]),
                        DateTimeBasicsChallenge.lastDayOfMonth(2024, month));
            }
        }

        @Test
        void testResultIsInTheSameMonthAndYear() {
            LocalDate result = DateTimeBasicsChallenge.lastDayOfMonth(2031, 9);
            assertEquals(2031, result.getYear());
            assertEquals(9, result.getMonthValue());
        }

        @Test
        void testNextDayIsTheFirstOfTheNextMonth() {
            for (int month = 1; month <= 12; month++) {
                assertEquals(1, DateTimeBasicsChallenge.lastDayOfMonth(2022, month).plusDays(1).getDayOfMonth());
            }
        }

        @Test
        void testFarYears() {
            assertEquals(date(1, 2, 28), DateTimeBasicsChallenge.lastDayOfMonth(1, 2));
            assertEquals(date(9999, 12, 31), DateTimeBasicsChallenge.lastDayOfMonth(9999, 12));
        }
    }

    // ==========================================================
    // CHALLENGE 7: ageInYears
    // ==========================================================
    @Nested
    class AgeInYearsTests {
        @Test
        void testExamples() {
            assertEquals(23, DateTimeBasicsChallenge.ageInYears(date(2000, 6, 15), date(2024, 6, 14)));
            assertEquals(24, DateTimeBasicsChallenge.ageInYears(date(2000, 6, 15), date(2024, 6, 15)));
        }

        @Test
        void testBornToday() {
            assertEquals(0, DateTimeBasicsChallenge.ageInYears(date(2024, 5, 5), date(2024, 5, 5)));
        }

        @Test
        void testFirstYear() {
            assertEquals(0, DateTimeBasicsChallenge.ageInYears(date(2023, 5, 6), date(2024, 5, 5)));
            assertEquals(1, DateTimeBasicsChallenge.ageInYears(date(2023, 5, 5), date(2024, 5, 5)));
        }

        @Test
        void testDayBeforeTheBirthday() {
            assertEquals(29, DateTimeBasicsChallenge.ageInYears(date(1990, 12, 25), date(2020, 12, 24)));
        }

        @Test
        void testDayAfterTheBirthday() {
            assertEquals(30, DateTimeBasicsChallenge.ageInYears(date(1990, 12, 25), date(2020, 12, 26)));
        }

        @Test
        void testBirthdayEarlierInTheYear() {
            assertEquals(34, DateTimeBasicsChallenge.ageInYears(date(1990, 1, 1), date(2024, 12, 31)));
        }

        @Test
        void testBirthdayLaterInTheYear() {
            assertEquals(33, DateTimeBasicsChallenge.ageInYears(date(1990, 12, 31), date(2024, 12, 30)));
            assertEquals(33, DateTimeBasicsChallenge.ageInYears(date(1990, 12, 31), date(2024, 6, 1)));
        }

        @Test
        void testSameDayDifferentMonthEarlier() {
            assertEquals(9, DateTimeBasicsChallenge.ageInYears(date(2000, 8, 20), date(2010, 7, 20)));
        }

        @Test
        void testSameMonthEarlierDay() {
            assertEquals(9, DateTimeBasicsChallenge.ageInYears(date(2000, 8, 20), date(2010, 8, 19)));
            assertEquals(10, DateTimeBasicsChallenge.ageInYears(date(2000, 8, 20), date(2010, 8, 21)));
        }

        @Test
        void testOldPerson() {
            assertEquals(100, DateTimeBasicsChallenge.ageInYears(date(1920, 3, 3), date(2020, 3, 3)));
            assertEquals(99, DateTimeBasicsChallenge.ageInYears(date(1920, 3, 3), date(2020, 3, 2)));
        }

        @Test
        void testNeverNegativeForBirthBeforeToday() {
            assertEquals(0, DateTimeBasicsChallenge.ageInYears(date(2024, 12, 31), date(2025, 1, 1)));
        }
    }

    // ==========================================================
    // CHALLENGE 8: nextWeekday
    // ==========================================================
    @Nested
    class NextWeekdayTests {
        @Test
        void testExamples() {
            assertEquals(date(2024, 3, 18), DateTimeBasicsChallenge.nextWeekday(date(2024, 3, 15), DayOfWeek.MONDAY));
            assertEquals(date(2024, 3, 22), DateTimeBasicsChallenge.nextWeekday(date(2024, 3, 15), DayOfWeek.FRIDAY));
        }

        @Test
        void testSameDayGivesSevenDaysLater() {
            for (DayOfWeek day : DayOfWeek.values()) {
                LocalDate start = date(2024, 3, 11).plusDays(day.getValue() - 1);
                assertEquals(start.plusDays(7), DateTimeBasicsChallenge.nextWeekday(start, day));
            }
        }

        @Test
        void testTomorrow() {
            assertEquals(date(2024, 3, 16), DateTimeBasicsChallenge.nextWeekday(date(2024, 3, 15), DayOfWeek.SATURDAY));
        }

        @Test
        void testYesterdayMeansSixDaysAhead() {
            assertEquals(date(2024, 3, 21), DateTimeBasicsChallenge.nextWeekday(date(2024, 3, 15), DayOfWeek.THURSDAY));
        }

        @Test
        void testEveryDayFromAFriday() {
            LocalDate friday = date(2024, 3, 15);
            assertEquals(date(2024, 3, 16), DateTimeBasicsChallenge.nextWeekday(friday, DayOfWeek.SATURDAY));
            assertEquals(date(2024, 3, 17), DateTimeBasicsChallenge.nextWeekday(friday, DayOfWeek.SUNDAY));
            assertEquals(date(2024, 3, 18), DateTimeBasicsChallenge.nextWeekday(friday, DayOfWeek.MONDAY));
            assertEquals(date(2024, 3, 19), DateTimeBasicsChallenge.nextWeekday(friday, DayOfWeek.TUESDAY));
            assertEquals(date(2024, 3, 20), DateTimeBasicsChallenge.nextWeekday(friday, DayOfWeek.WEDNESDAY));
            assertEquals(date(2024, 3, 21), DateTimeBasicsChallenge.nextWeekday(friday, DayOfWeek.THURSDAY));
            assertEquals(date(2024, 3, 22), DateTimeBasicsChallenge.nextWeekday(friday, DayOfWeek.FRIDAY));
        }

        @Test
        void testAcrossMonthEnd() {
            assertEquals(date(2024, 4, 1), DateTimeBasicsChallenge.nextWeekday(date(2024, 3, 29), DayOfWeek.MONDAY));
        }

        @Test
        void testAcrossYearEnd() {
            assertEquals(date(2025, 1, 6), DateTimeBasicsChallenge.nextWeekday(date(2024, 12, 31), DayOfWeek.MONDAY));
            assertEquals(date(2025, 1, 1),
                    DateTimeBasicsChallenge.nextWeekday(date(2024, 12, 31), DayOfWeek.WEDNESDAY));
        }

        @Test
        void testLeapDay() {
            assertEquals(date(2024, 3, 1), DateTimeBasicsChallenge.nextWeekday(date(2024, 2, 29), DayOfWeek.FRIDAY));
            assertEquals(date(2024, 3, 7), DateTimeBasicsChallenge.nextWeekday(date(2024, 2, 29), DayOfWeek.THURSDAY));
        }

        @Test
        void testResultIsAlwaysAfterAndWithinSevenDays() {
            LocalDate start = date(2024, 1, 1);
            for (int i = 0; i < 100; i++) {
                for (DayOfWeek day : DayOfWeek.values()) {
                    LocalDate result = DateTimeBasicsChallenge.nextWeekday(start.plusDays(i), day);
                    assertEquals(day, result.getDayOfWeek());
                    long gap = java.time.temporal.ChronoUnit.DAYS.between(start.plusDays(i), result);
                    assertTrue(gap >= 1 && gap <= 7);
                }
            }
        }
    }

    // ==========================================================
    // CHALLENGE 9: formatDuration
    // ==========================================================
    @Nested
    class FormatDurationTests {
        @Test
        void testExamples() {
            assertEquals("02:05:30",
                    DateTimeBasicsChallenge.formatDuration(Duration.ofSeconds(2 * 3600 + 5 * 60 + 30)));
            assertEquals("26:00:00", DateTimeBasicsChallenge.formatDuration(Duration.ofHours(26)));
            assertEquals("100:00:01", DateTimeBasicsChallenge.formatDuration(Duration.ofHours(100).plusSeconds(1)));
        }

        @Test
        void testZero() {
            assertEquals("00:00:00", DateTimeBasicsChallenge.formatDuration(Duration.ZERO));
        }

        @Test
        void testOnlySeconds() {
            assertEquals("00:00:07", DateTimeBasicsChallenge.formatDuration(Duration.ofSeconds(7)));
            assertEquals("00:00:59", DateTimeBasicsChallenge.formatDuration(Duration.ofSeconds(59)));
        }

        @Test
        void testSecondsRollIntoMinutes() {
            assertEquals("00:01:00", DateTimeBasicsChallenge.formatDuration(Duration.ofSeconds(60)));
            assertEquals("00:01:01", DateTimeBasicsChallenge.formatDuration(Duration.ofSeconds(61)));
        }

        @Test
        void testMinutesRollIntoHours() {
            assertEquals("01:00:00", DateTimeBasicsChallenge.formatDuration(Duration.ofMinutes(60)));
            assertEquals("00:59:59", DateTimeBasicsChallenge.formatDuration(Duration.ofSeconds(3599)));
            assertEquals("01:00:00", DateTimeBasicsChallenge.formatDuration(Duration.ofSeconds(3600)));
        }

        @Test
        void testOneDay() {
            assertEquals("24:00:00", DateTimeBasicsChallenge.formatDuration(Duration.ofDays(1)));
            assertEquals("23:59:59", DateTimeBasicsChallenge.formatDuration(Duration.ofSeconds(86399)));
        }

        @Test
        void testHoursAreNotCappedAt24() {
            assertEquals("48:30:15",
                    DateTimeBasicsChallenge.formatDuration(Duration.ofSeconds(48 * 3600 + 30 * 60 + 15)));
        }

        @Test
        void testThreeDigitHours() {
            assertEquals("100:00:00", DateTimeBasicsChallenge.formatDuration(Duration.ofHours(100)));
            assertEquals("999:59:59", DateTimeBasicsChallenge.formatDuration(Duration.ofSeconds(999 * 3600 + 3599)));
        }

        @Test
        void testManyDigitHours() {
            assertEquals("123456:07:08", DateTimeBasicsChallenge.formatDuration(
                    Duration.ofHours(123456).plusMinutes(7).plusSeconds(8)));
        }

        @Test
        void testSubSecondPartIsIgnored() {
            assertEquals("00:00:01", DateTimeBasicsChallenge.formatDuration(Duration.ofMillis(1999)));
            assertEquals("00:00:00", DateTimeBasicsChallenge.formatDuration(Duration.ofMillis(999)));
            assertEquals("00:00:05",
                    DateTimeBasicsChallenge.formatDuration(Duration.ofSeconds(5).plusNanos(999_999_999)));
        }

        @Test
        void testBuiltFromDifferentUnits() {
            Duration d = Duration.ofDays(2).plusHours(3).plusMinutes(4).plusSeconds(5);
            assertEquals("51:04:05", DateTimeBasicsChallenge.formatDuration(d));
        }

        @Test
        void testTwoDigitMinutesAndSeconds() {
            assertEquals("10:11:12",
                    DateTimeBasicsChallenge.formatDuration(Duration.ofSeconds(10 * 3600 + 11 * 60 + 12)));
            assertEquals("01:02:03", DateTimeBasicsChallenge.formatDuration(Duration.ofSeconds(3600 + 120 + 3)));
        }
    }

    // ==========================================================
    // CHALLENGE 10: minutesUntil
    // ==========================================================
    @Nested
    class MinutesUntilTests {
        @Test
        void testExamples() {
            assertEquals(45, DateTimeBasicsChallenge.minutesUntil(LocalTime.of(23, 30), LocalTime.of(0, 15)));
            assertEquals(1380, DateTimeBasicsChallenge.minutesUntil(LocalTime.of(10, 0), LocalTime.of(9, 0)));
            assertEquals(0, DateTimeBasicsChallenge.minutesUntil(LocalTime.of(8, 0), LocalTime.of(8, 0)));
        }

        @Test
        void testSameDay() {
            assertEquals(90, DateTimeBasicsChallenge.minutesUntil(LocalTime.of(8, 0), LocalTime.of(9, 30)));
            assertEquals(1, DateTimeBasicsChallenge.minutesUntil(LocalTime.of(12, 0), LocalTime.of(12, 1)));
        }

        @Test
        void testNextDay() {
            assertEquals(1439, DateTimeBasicsChallenge.minutesUntil(LocalTime.of(12, 1), LocalTime.of(12, 0)));
            assertEquals(120, DateTimeBasicsChallenge.minutesUntil(LocalTime.of(22, 0), LocalTime.of(0, 0)));
        }

        @Test
        void testFromMidnight() {
            assertEquals(0, DateTimeBasicsChallenge.minutesUntil(LocalTime.MIDNIGHT, LocalTime.MIDNIGHT));
            assertEquals(60, DateTimeBasicsChallenge.minutesUntil(LocalTime.MIDNIGHT, LocalTime.of(1, 0)));
            assertEquals(1439, DateTimeBasicsChallenge.minutesUntil(LocalTime.MIDNIGHT, LocalTime.of(23, 59)));
        }

        @Test
        void testToMidnight() {
            assertEquals(1, DateTimeBasicsChallenge.minutesUntil(LocalTime.of(23, 59), LocalTime.MIDNIGHT));
            assertEquals(1440 - 60, DateTimeBasicsChallenge.minutesUntil(LocalTime.of(1, 0), LocalTime.MIDNIGHT));
        }

        @Test
        void testJustBeforeMidnightToJustAfter() {
            assertEquals(2, DateTimeBasicsChallenge.minutesUntil(LocalTime.of(23, 59), LocalTime.of(0, 1)));
        }

        @Test
        void testEndOfDayToItself() {
            assertEquals(0, DateTimeBasicsChallenge.minutesUntil(LocalTime.of(23, 59), LocalTime.of(23, 59)));
        }

        @Test
        void testNeverNegativeAndBelowADay() {
            for (int a = 0; a < 24 * 60; a += 37) {
                for (int b = 0; b < 24 * 60; b += 41) {
                    long minutes = DateTimeBasicsChallenge.minutesUntil(
                            LocalTime.of(a / 60, a % 60), LocalTime.of(b / 60, b % 60));
                    assertTrue(minutes >= 0 && minutes < 1440);
                    assertEquals(((b - a) % 1440 + 1440) % 1440, minutes);
                }
            }
        }

        @Test
        void testThereAndBackAddUpToADay() {
            LocalTime a = LocalTime.of(7, 20);
            LocalTime b = LocalTime.of(19, 5);
            assertEquals(1440, DateTimeBasicsChallenge.minutesUntil(a, b) + DateTimeBasicsChallenge.minutesUntil(b, a));
        }

        @Test
        void testNoon() {
            assertEquals(720, DateTimeBasicsChallenge.minutesUntil(LocalTime.NOON, LocalTime.MIDNIGHT));
            assertEquals(720, DateTimeBasicsChallenge.minutesUntil(LocalTime.MIDNIGHT, LocalTime.NOON));
        }
    }

    // ==========================================================
    // CHALLENGE 11: endOfShift
    // ==========================================================
    @Nested
    class EndOfShiftTests {
        @Test
        void testExamples() {
            assertEquals(at(2024, 2, 29, 4, 15), DateTimeBasicsChallenge.endOfShift(at(2024, 2, 28, 22, 30), 5, 45));
            assertEquals(at(2025, 1, 1, 1, 0), DateTimeBasicsChallenge.endOfShift(at(2024, 12, 31, 23, 0), 2, 0));
        }

        @Test
        void testZeroLength() {
            assertEquals(at(2024, 5, 5, 10, 0), DateTimeBasicsChallenge.endOfShift(at(2024, 5, 5, 10, 0), 0, 0));
        }

        @Test
        void testSameDay() {
            assertEquals(at(2024, 5, 5, 17, 0), DateTimeBasicsChallenge.endOfShift(at(2024, 5, 5, 9, 0), 8, 0));
            assertEquals(at(2024, 5, 5, 9, 45), DateTimeBasicsChallenge.endOfShift(at(2024, 5, 5, 9, 0), 0, 45));
        }

        @Test
        void testMinutesRollIntoHours() {
            assertEquals(at(2024, 5, 5, 11, 15), DateTimeBasicsChallenge.endOfShift(at(2024, 5, 5, 9, 45), 1, 30));
        }

        @Test
        void testMinutesBiggerThan59() {
            assertEquals(at(2024, 5, 5, 12, 30), DateTimeBasicsChallenge.endOfShift(at(2024, 5, 5, 9, 0), 0, 210));
        }

        @Test
        void testExactlyMidnight() {
            assertEquals(at(2024, 5, 6, 0, 0), DateTimeBasicsChallenge.endOfShift(at(2024, 5, 5, 16, 0), 8, 0));
        }

        @Test
        void testOverNight() {
            assertEquals(at(2024, 5, 6, 6, 0), DateTimeBasicsChallenge.endOfShift(at(2024, 5, 5, 22, 0), 8, 0));
        }

        @Test
        void testMoreThanADay() {
            assertEquals(at(2024, 5, 7, 11, 0), DateTimeBasicsChallenge.endOfShift(at(2024, 5, 5, 10, 0), 49, 0));
        }

        @Test
        void testEndOfMonth() {
            assertEquals(at(2024, 5, 1, 3, 0), DateTimeBasicsChallenge.endOfShift(at(2024, 4, 30, 23, 0), 4, 0));
        }

        @Test
        void testLeapDay() {
            assertEquals(at(2024, 3, 1, 0, 30), DateTimeBasicsChallenge.endOfShift(at(2024, 2, 29, 23, 0), 1, 30));
            assertEquals(at(2023, 3, 1, 0, 30), DateTimeBasicsChallenge.endOfShift(at(2023, 2, 28, 23, 0), 1, 30));
        }

        @Test
        void testEndOfYear() {
            assertEquals(at(2025, 1, 1, 0, 59), DateTimeBasicsChallenge.endOfShift(at(2024, 12, 31, 23, 59), 0, 60));
        }

        @Test
        void testThousandsOfHours() {
            // 8760 hours = 365 days; 2023 is not a leap year
            assertEquals(at(2024, 1, 1, 0, 0), DateTimeBasicsChallenge.endOfShift(at(2023, 1, 1, 0, 0), 8760, 0));
            assertEquals(at(2025, 1, 1, 0, 0), DateTimeBasicsChallenge.endOfShift(at(2024, 1, 1, 0, 0), 8784, 0));
        }

        @Test
        void testSecondsOfTheStartAreKept() {
            LocalDateTime start = LocalDateTime.of(2024, 5, 5, 9, 0, 30);
            assertEquals(LocalDateTime.of(2024, 5, 5, 10, 15, 30), DateTimeBasicsChallenge.endOfShift(start, 1, 15));
        }
    }

    // ==========================================================
    // CHALLENGE 12: convertZone
    // ==========================================================
    @Nested
    class ConvertZoneTests {
        @Test
        void testExamples() {
            assertEquals(at(2024, 3, 15, 16, 0), DateTimeBasicsChallenge.convertZone(
                    at(2024, 3, 15, 12, 0), "America/New_York", "Europe/London"));
            assertEquals(at(2024, 7, 1, 17, 0), DateTimeBasicsChallenge.convertZone(
                    at(2024, 7, 1, 12, 0), "America/New_York", "Europe/London"));
        }

        @Test
        void testSameZone() {
            assertEquals(at(2024, 7, 1, 12, 0), DateTimeBasicsChallenge.convertZone(
                    at(2024, 7, 1, 12, 0), "Europe/Madrid", "Europe/Madrid"));
        }

        @Test
        void testToUtcInWinter() {
            assertEquals(at(2024, 1, 15, 11, 0), DateTimeBasicsChallenge.convertZone(
                    at(2024, 1, 15, 12, 0), "Europe/Madrid", "UTC"));
        }

        @Test
        void testToUtcInSummer() {
            assertEquals(at(2024, 7, 15, 10, 0), DateTimeBasicsChallenge.convertZone(
                    at(2024, 7, 15, 12, 0), "Europe/Madrid", "UTC"));
        }

        @Test
        void testFromUtc() {
            assertEquals(at(2024, 1, 15, 7, 0), DateTimeBasicsChallenge.convertZone(
                    at(2024, 1, 15, 12, 0), "UTC", "America/New_York"));
            assertEquals(at(2024, 7, 15, 8, 0), DateTimeBasicsChallenge.convertZone(
                    at(2024, 7, 15, 12, 0), "UTC", "America/New_York"));
        }

        @Test
        void testZoneWithoutSummerTime() {
            assertEquals(at(2024, 1, 15, 21, 0), DateTimeBasicsChallenge.convertZone(
                    at(2024, 1, 15, 12, 0), "UTC", "Asia/Tokyo"));
            assertEquals(at(2024, 7, 15, 21, 0), DateTimeBasicsChallenge.convertZone(
                    at(2024, 7, 15, 12, 0), "UTC", "Asia/Tokyo"));
        }

        @Test
        void testHalfHourOffset() {
            assertEquals(at(2024, 5, 5, 17, 30), DateTimeBasicsChallenge.convertZone(
                    at(2024, 5, 5, 12, 0), "UTC", "Asia/Kolkata"));
        }

        @Test
        void testPreviousDay() {
            assertEquals(at(2023, 12, 31, 17, 0), DateTimeBasicsChallenge.convertZone(
                    at(2024, 1, 1, 2, 0), "Asia/Tokyo", "UTC"));
        }

        @Test
        void testNextDayAcrossALeapDay() {
            assertEquals(at(2024, 3, 1, 8, 30), DateTimeBasicsChallenge.convertZone(
                    at(2024, 2, 29, 23, 30), "UTC", "Asia/Tokyo"));
        }

        @Test
        void testWhenOnlyOneZoneHasSummerTime() {
            // New York is on summer time from 10 March, London only from 31 March
            assertEquals(at(2024, 3, 20, 16, 0), DateTimeBasicsChallenge.convertZone(
                    at(2024, 3, 20, 12, 0), "America/New_York", "Europe/London"));
            assertEquals(at(2024, 3, 5, 17, 0), DateTimeBasicsChallenge.convertZone(
                    at(2024, 3, 5, 12, 0), "America/New_York", "Europe/London"));
            assertEquals(at(2024, 4, 1, 17, 0), DateTimeBasicsChallenge.convertZone(
                    at(2024, 4, 1, 12, 0), "America/New_York", "Europe/London"));
        }

        @Test
        void testAutumnDifferences() {
            assertEquals(at(2024, 11, 1, 16, 0), DateTimeBasicsChallenge.convertZone(
                    at(2024, 11, 1, 12, 0), "America/New_York", "Europe/London"));
            assertEquals(at(2024, 11, 10, 17, 0), DateTimeBasicsChallenge.convertZone(
                    at(2024, 11, 10, 12, 0), "America/New_York", "Europe/London"));
        }

        @Test
        void testSouthernHemisphere() {
            assertEquals(at(2024, 1, 15, 23, 0), DateTimeBasicsChallenge.convertZone(
                    at(2024, 1, 15, 12, 0), "UTC", "Australia/Sydney"));
            assertEquals(at(2024, 7, 15, 22, 0), DateTimeBasicsChallenge.convertZone(
                    at(2024, 7, 15, 12, 0), "UTC", "Australia/Sydney"));
        }

        @Test
        void testThereAndBack() {
            LocalDateTime time = at(2024, 6, 20, 9, 45);
            LocalDateTime there = DateTimeBasicsChallenge.convertZone(time, "Europe/Madrid", "Asia/Tokyo");
            assertEquals(at(2024, 6, 20, 16, 45), there);
            assertEquals(time, DateTimeBasicsChallenge.convertZone(there, "Asia/Tokyo", "Europe/Madrid"));
        }
    }

    // ==========================================================
    // CHALLENGE 13: isoWeekNumber
    // ==========================================================
    @Nested
    class IsoWeekNumberTests {
        @Test
        void testExamples() {
            assertEquals(1, DateTimeBasicsChallenge.isoWeekNumber(date(2024, 1, 1)));
            assertEquals(53, DateTimeBasicsChallenge.isoWeekNumber(date(2021, 1, 3)));
            assertEquals(1, DateTimeBasicsChallenge.isoWeekNumber(date(2024, 12, 30)));
        }

        @Test
        void testMiddleOfTheYear() {
            assertEquals(26, DateTimeBasicsChallenge.isoWeekNumber(date(2024, 6, 26)));
            assertEquals(33, DateTimeBasicsChallenge.isoWeekNumber(date(2024, 8, 15)));
        }

        @Test
        void testWeekStartsOnMonday() {
            assertEquals(10, DateTimeBasicsChallenge.isoWeekNumber(date(2024, 3, 10)));
            assertEquals(11, DateTimeBasicsChallenge.isoWeekNumber(date(2024, 3, 11)));
            assertEquals(11, DateTimeBasicsChallenge.isoWeekNumber(date(2024, 3, 17)));
            assertEquals(12, DateTimeBasicsChallenge.isoWeekNumber(date(2024, 3, 18)));
        }

        @Test
        void testFirstDaysOfJanuaryBelongToTheYearBefore() {
            assertEquals(53, DateTimeBasicsChallenge.isoWeekNumber(date(2021, 1, 1)));
            assertEquals(53, DateTimeBasicsChallenge.isoWeekNumber(date(2021, 1, 2)));
            assertEquals(1, DateTimeBasicsChallenge.isoWeekNumber(date(2021, 1, 4)));
        }

        @Test
        void testYearWithWeek52AtTheStart() {
            // 2022-01-01 is a Saturday, in week 52 of 2021
            assertEquals(52, DateTimeBasicsChallenge.isoWeekNumber(date(2022, 1, 1)));
            assertEquals(52, DateTimeBasicsChallenge.isoWeekNumber(date(2022, 1, 2)));
            assertEquals(1, DateTimeBasicsChallenge.isoWeekNumber(date(2022, 1, 3)));
        }

        @Test
        void testLastDaysOfDecemberCanBeWeekOne() {
            assertEquals(1, DateTimeBasicsChallenge.isoWeekNumber(date(2024, 12, 31)));
            assertEquals(1, DateTimeBasicsChallenge.isoWeekNumber(date(2019, 12, 30)));
            assertEquals(1, DateTimeBasicsChallenge.isoWeekNumber(date(2019, 12, 31)));
        }

        @Test
        void testLastDaysOfDecemberInAYearWith53Weeks() {
            assertEquals(53, DateTimeBasicsChallenge.isoWeekNumber(date(2020, 12, 31)));
            assertEquals(53, DateTimeBasicsChallenge.isoWeekNumber(date(2020, 12, 28)));
        }

        @Test
        void testEndOfDecemberInANormalYear() {
            assertEquals(52, DateTimeBasicsChallenge.isoWeekNumber(date(2023, 12, 31)));
            assertEquals(52, DateTimeBasicsChallenge.isoWeekNumber(date(2023, 12, 25)));
        }

        @Test
        void testFirstThursdayRule() {
            // 2024-01-04 is the first Thursday of 2024, so week 1 includes 2024-01-01
            assertEquals(1, DateTimeBasicsChallenge.isoWeekNumber(date(2024, 1, 4)));
            assertEquals(1, DateTimeBasicsChallenge.isoWeekNumber(date(2024, 1, 7)));
            assertEquals(2, DateTimeBasicsChallenge.isoWeekNumber(date(2024, 1, 8)));
        }

        @Test
        void testLeapDay() {
            assertEquals(9, DateTimeBasicsChallenge.isoWeekNumber(date(2024, 2, 29)));
        }

        @Test
        void testAlwaysBetween1And53() {
            LocalDate d = date(2019, 1, 1);
            for (int i = 0; i < 3000; i++) {
                int week = DateTimeBasicsChallenge.isoWeekNumber(d.plusDays(i));
                assertTrue(week >= 1 && week <= 53);
            }
        }

        @Test
        void testSameWeekForAllSevenDays() {
            LocalDate monday = date(2024, 5, 6);
            int week = DateTimeBasicsChallenge.isoWeekNumber(monday);
            for (int i = 1; i < 7; i++) assertEquals(week, DateTimeBasicsChallenge.isoWeekNumber(monday.plusDays(i)));
            assertEquals(week + 1, DateTimeBasicsChallenge.isoWeekNumber(monday.plusDays(7)));
        }
    }

    // ==========================================================
    // CHALLENGE 14: datesOnWeekday
    // ==========================================================
    @Nested
    class DatesOnWeekdayTests {
        @Test
        void testExamples() {
            assertEquals(dates(date(2024, 2, 3), date(2024, 2, 10), date(2024, 2, 17), date(2024, 2, 24)),
                    DateTimeBasicsChallenge.datesOnWeekday(2024, 2, DayOfWeek.SATURDAY));
            assertEquals(dates(date(2024, 3, 1), date(2024, 3, 8), date(2024, 3, 15), date(2024, 3, 22),
                    date(2024, 3, 29)), DateTimeBasicsChallenge.datesOnWeekday(2024, 3, DayOfWeek.FRIDAY));
        }

        @Test
        void testFirstDayOfTheMonthIsIncluded() {
            List<LocalDate> result = DateTimeBasicsChallenge.datesOnWeekday(2024, 1, DayOfWeek.MONDAY);
            assertEquals(date(2024, 1, 1), result.get(0));
        }

        @Test
        void testLastDayOfTheMonthIsIncluded() {
            List<LocalDate> result = DateTimeBasicsChallenge.datesOnWeekday(2024, 1, DayOfWeek.WEDNESDAY);
            assertEquals(date(2024, 1, 31), result.get(result.size() - 1));
        }

        @Test
        void testFebruaryWithFourOccurrencesInANormalYear() {
            // February 2023 has exactly 28 days
            for (DayOfWeek day : DayOfWeek.values()) {
                assertEquals(4, DateTimeBasicsChallenge.datesOnWeekday(2023, 2, day).size());
            }
        }

        @Test
        void testLeapFebruaryHasFiveOfOneDay() {
            // 2024-02-29 is a Thursday
            assertEquals(5, DateTimeBasicsChallenge.datesOnWeekday(2024, 2, DayOfWeek.THURSDAY).size());
            assertEquals(4, DateTimeBasicsChallenge.datesOnWeekday(2024, 2, DayOfWeek.FRIDAY).size());
        }

        @Test
        void testFiveOccurrences() {
            assertEquals(5, DateTimeBasicsChallenge.datesOnWeekday(2024, 3, DayOfWeek.FRIDAY).size());
            assertEquals(5, DateTimeBasicsChallenge.datesOnWeekday(2024, 3, DayOfWeek.SATURDAY).size());
            assertEquals(5, DateTimeBasicsChallenge.datesOnWeekday(2024, 3, DayOfWeek.SUNDAY).size());
            assertEquals(4, DateTimeBasicsChallenge.datesOnWeekday(2024, 3, DayOfWeek.MONDAY).size());
        }

        @Test
        void testAllDatesAreInTheMonthAndOnThatDay() {
            for (int month = 1; month <= 12; month++) {
                for (DayOfWeek day : DayOfWeek.values()) {
                    for (LocalDate d : DateTimeBasicsChallenge.datesOnWeekday(2025, month, day)) {
                        assertEquals(month, d.getMonthValue());
                        assertEquals(2025, d.getYear());
                        assertEquals(day, d.getDayOfWeek());
                    }
                }
            }
        }

        @Test
        void testSevenDaysApartAndInOrder() {
            List<LocalDate> result = DateTimeBasicsChallenge.datesOnWeekday(2024, 7, DayOfWeek.TUESDAY);
            for (int i = 1; i < result.size(); i++) assertEquals(result.get(i - 1).plusDays(7), result.get(i));
        }

        @Test
        void testNothingIsMissing() {
            for (int month = 1; month <= 12; month++) {
                int total = 0;
                for (DayOfWeek day : DayOfWeek.values()) {
                    total += DateTimeBasicsChallenge.datesOnWeekday(2024, month, day).size();
                }
                assertEquals(LocalDate.of(2024, month, 1).lengthOfMonth(), total);
            }
        }

        @Test
        void testSundayStartingMonth() {
            // 2024-09-01 is a Sunday
            assertEquals(dates(date(2024, 9, 1), date(2024, 9, 8), date(2024, 9, 15), date(2024, 9, 22),
                    date(2024, 9, 29)), DateTimeBasicsChallenge.datesOnWeekday(2024, 9, DayOfWeek.SUNDAY));
        }

        @Test
        void testDecember() {
            assertEquals(dates(date(2024, 12, 6), date(2024, 12, 13), date(2024, 12, 20), date(2024, 12, 27)),
                    DateTimeBasicsChallenge.datesOnWeekday(2024, 12, DayOfWeek.FRIDAY));
        }

        @Test
        void testResultCanBeUsedLikeAList() {
            List<LocalDate> result = DateTimeBasicsChallenge.datesOnWeekday(2024, 3, DayOfWeek.MONDAY);
            assertEquals(4, result.size());
            assertEquals(date(2024, 3, 4), result.get(0));
            assertEquals(date(2024, 3, 25), result.get(3));
        }
    }

    // ==========================================================
    // CHALLENGE 15: fromEpochSeconds
    // ==========================================================
    @Nested
    class FromEpochSecondsTests {
        @Test
        void testExamples() {
            assertEquals(at(1970, 1, 1, 0, 0), DateTimeBasicsChallenge.fromEpochSeconds(0, "UTC"));
            assertEquals(LocalDateTime.of(2023, 11, 14, 22, 13, 20),
                    DateTimeBasicsChallenge.fromEpochSeconds(1_700_000_000L, "UTC"));
            assertEquals(LocalDateTime.of(1969, 12, 31, 23, 59, 59),
                    DateTimeBasicsChallenge.fromEpochSeconds(-1, "UTC"));
            assertEquals(at(1970, 1, 1, 9, 0), DateTimeBasicsChallenge.fromEpochSeconds(0, "Asia/Tokyo"));
        }

        @Test
        void testOneSecond() {
            assertEquals(LocalDateTime.of(1970, 1, 1, 0, 0, 1), DateTimeBasicsChallenge.fromEpochSeconds(1, "UTC"));
        }

        @Test
        void testOneDay() {
            assertEquals(at(1970, 1, 2, 0, 0), DateTimeBasicsChallenge.fromEpochSeconds(86_400, "UTC"));
        }

        @Test
        void testNegativeOneDay() {
            assertEquals(at(1969, 12, 31, 0, 0), DateTimeBasicsChallenge.fromEpochSeconds(-86_400, "UTC"));
        }

        @Test
        void testLeapDayOf2000() {
            assertEquals(at(2000, 2, 29, 0, 0), DateTimeBasicsChallenge.fromEpochSeconds(951_782_400L, "UTC"));
        }

        @Test
        void testLeapDayOf2024() {
            assertEquals(at(2024, 2, 29, 0, 0), DateTimeBasicsChallenge.fromEpochSeconds(1_709_164_800L, "UTC"));
            assertEquals(at(2024, 3, 1, 0, 0), DateTimeBasicsChallenge.fromEpochSeconds(1_709_251_200L, "UTC"));
        }

        @Test
        void testZoneWithHalfHourOffset() {
            assertEquals(at(1970, 1, 1, 5, 30), DateTimeBasicsChallenge.fromEpochSeconds(0, "Asia/Kolkata"));
        }

        @Test
        void testZoneBehindUtcGivesThePreviousDay() {
            assertEquals(at(2023, 11, 14, 17, 13).plusSeconds(20),
                    DateTimeBasicsChallenge.fromEpochSeconds(1_700_000_000L, "America/New_York"));
        }

        @Test
        void testSummerTimeIsUsed() {
            // 2024-07-01T12:00:00Z is 1719835200
            assertEquals(at(2024, 7, 1, 8, 0),
                    DateTimeBasicsChallenge.fromEpochSeconds(1_719_835_200L, "America/New_York"));
            assertEquals(at(2024, 7, 1, 13, 0),
                    DateTimeBasicsChallenge.fromEpochSeconds(1_719_835_200L, "Europe/London"));
            // 2024-01-01T12:00:00Z is 1704110400
            assertEquals(at(2024, 1, 1, 7, 0),
                    DateTimeBasicsChallenge.fromEpochSeconds(1_704_110_400L, "America/New_York"));
            assertEquals(at(2024, 1, 1, 12, 0),
                    DateTimeBasicsChallenge.fromEpochSeconds(1_704_110_400L, "Europe/London"));
        }

        @Test
        void testBiggerThanIntSeconds() {
            // 2^31 seconds after 1970 is 2038-01-19T03:14:08
            assertEquals(LocalDateTime.of(2038, 1, 19, 3, 14, 8),
                    DateTimeBasicsChallenge.fromEpochSeconds(2_147_483_648L, "UTC"));
            assertEquals(LocalDateTime.of(1901, 12, 13, 20, 45, 52),
                    DateTimeBasicsChallenge.fromEpochSeconds(-2_147_483_648L, "UTC"));
        }

        @Test
        void testFarFuture() {
            assertEquals(LocalDateTime.of(2286, 11, 20, 17, 46, 40),
                    DateTimeBasicsChallenge.fromEpochSeconds(10_000_000_000L, "UTC"));
        }

        @Test
        void testSecondsBeforeAndAfterMidnight() {
            assertEquals(LocalDateTime.of(1970, 1, 1, 23, 59, 59),
                    DateTimeBasicsChallenge.fromEpochSeconds(86_399, "UTC"));
        }

        @Test
        void testSameMomentInTwoZonesDiffersByTheOffset() {
            LocalDateTime utc = DateTimeBasicsChallenge.fromEpochSeconds(1_700_000_000L, "UTC");
            LocalDateTime tokyo = DateTimeBasicsChallenge.fromEpochSeconds(1_700_000_000L, "Asia/Tokyo");
            assertEquals(utc.plusHours(9), tokyo);
        }
    }
}