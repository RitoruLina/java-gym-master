import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Comparator;

public class Timetable { //расписание тренировок

    private Map<DayOfWeek, List<TrainingSession>> timetable;

    public Timetable() {
        timetable = new HashMap<>();
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {
        //сохраняем занятие в расписании
        DayOfWeek day = trainingSession.getDayOfWeek();
        List<TrainingSession> listOfTraining = timetable.get(day);
        if (listOfTraining == null) {
            listOfTraining = new ArrayList<>();
            timetable.put(day, listOfTraining);
        }
        listOfTraining.add(trainingSession);
    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        // сложность должна быть О(1)
        List<TrainingSession> listOfTraining = timetable.get(dayOfWeek);
        if (listOfTraining == null) {
            return new ArrayList<>();
        }
        listOfTraining.sort(new TimeComparator());
        return listOfTraining;
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        // сложность должна быть О(1)
        List<TrainingSession> result = new ArrayList<>();

        List<TrainingSession> allForDay = getTrainingSessionsForDay(dayOfWeek);

        for (int i = 0; i < allForDay.size(); i++) {
            TrainingSession session = allForDay.get(i);
            TimeOfDay sessionTime = session.getTimeOfDay();
            if (sessionTime.getHours() == timeOfDay.getHours() &&
                    sessionTime.getMinutes() == timeOfDay.getMinutes()) {
                result.add(session);
            }
        }
        return result;
    }

    public List<Map.Entry<Coach, Integer>> getCountByCoaches() {
        Map<Coach, Integer> countMap = new HashMap<>();

        for (DayOfWeek day : timetable.keySet()) {
            List<TrainingSession> sessions = timetable.get(day);
            for (int i = 0; i < sessions.size(); i++) {
                TrainingSession session = sessions.get(i);
                Coach coach = session.getCoach();
                if (countMap.containsKey(coach)) {
                    int count = countMap.get(coach);
                    countMap.put(coach, count + 1);
                } else {
                    countMap.put(coach, 1);
                }
            }
        }
        List<Map.Entry<Coach, Integer>> list = new ArrayList<>(countMap.entrySet());

        list.sort(new CountComparator());

        return list;
    }

    static class TimeComparator implements Comparator<TrainingSession> {
        public int compare(TrainingSession s1, TrainingSession s2) {
            TimeOfDay t1 = s1.getTimeOfDay();
            TimeOfDay t2 = s2.getTimeOfDay();

            int hours1 = t1.getHours();
            int hours2 = t2.getHours();

            if (hours1 != hours2) {
                return hours1 - hours2;
            }

            int minutes1 = t1.getMinutes();
            int minutes2 = t2.getMinutes();

            return minutes1 - minutes2;
        }
    }

    static class CountComparator implements Comparator<Map.Entry<Coach, Integer>> {
        public int compare(Map.Entry<Coach, Integer> e1, Map.Entry<Coach, Integer> e2) {
            int count1 = e1.getValue();
            int count2 = e2.getValue();
            return count2 - count1;
        }
    }
}
