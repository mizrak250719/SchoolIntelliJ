public class Student {
    private String name;
    private int alter;
    private boolean matura;

    public Student(String name, int alter, boolean matura) {
        setName(name);
        setMatura(matura);
        setAlter(alter);

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAlter() {
        return alter;
    }

    // Matura; 18 .. 60
    // Keine Matura: 12.. 60
    public void setAlter(int alter) {
        if (matura) {
            if ((alter >= 18) && (alter <= 60)) {
                this.alter = alter;
            }
            else {
                System.out.println("Fehler: ungültiges Alter!");
                this.alter = 19;
            }
        }
        else {
            if ((alter >= 12) && (alter <= 60)) {
                this.alter = alter;
            }
            else {
                System.out.println("Fehler: ungültiges Alter!");
                this.alter = 14;
            }
        }
    }

    public boolean isMatura() {
        return matura;
    }

    public void setMatura(boolean matura) {
        this.matura = matura;
    }

    @Override
    public String toString() {
        if (matura)
            return "Student " + name + " " + alter + " Jahre hat Matura";
        else
            return "Student " + name + " " + alter + " Jahre hat keine Matura";

    }
}
