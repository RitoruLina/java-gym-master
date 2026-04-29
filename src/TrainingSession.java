public class TrainingSession {

    //группа
    private Group group;
    //тренер
    private Coach coach;
    //день недели
    private GymApp.DayOfWeek dayOfWeek;
    //время начала занятия
    private GymApp.TimeOfDay timeOfDay;

    public TrainingSession(Group group, Coach coach, GymApp.DayOfWeek dayOfWeek, GymApp.TimeOfDay timeOfDay) {
        this.group = group;
        this.coach = coach;
        this.dayOfWeek = dayOfWeek;
        this.timeOfDay = timeOfDay;
    }

    public Group getGroup() {
        return group;
    }

    public Coach getCoach() {
        return coach;
    }

    public GymApp.DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    public GymApp.TimeOfDay getTimeOfDay() {
        return timeOfDay;
    }
}

