class ExamGrade {
    private String studentId;
    private String grade;

    public ExamGrade(String studentId, String grade) {
        this.setStudentId(studentId);
        this.setGrade(grade);
    }

    public String getStudentId() {
        return this.studentId;
    }

    public void setStudentId(String studentId) {
        if (isValidStudentId(studentId)) {
            this.studentId = studentId;
        } else {
            throw new IllegalArgumentException("Invalid student id: " + "'" + studentId + "'");
        }
    }

    public String getGrade() {
        return this.grade;
    }

    public void setGrade(String grade) {
        if (isValidGrade(grade)) {
            this.grade = grade;
        } else {
            throw new IllegalArgumentException("Invalid grade: " + "'" + grade + "'");
        }
    }

    private static boolean isValidStudentId(String id) {
        if (id == null || id.length() != 7 || id.charAt(0) != 's') {
            return false;
        } 

        for (var i = 1; i < id.length(); i++) {
            if (!Character.isDigit(id.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean isValidGrade(String fgrade) {
        String[] arr = {"-3", "00", "02", "4", "7", "10", "12"} ;

        if (fgrade == null) {
            return false;
        }

        for (var i = 0; i < arr.length; i++) {
            if (fgrade.equals(arr[i])) {
                return true;
            }
        }
        return false;
    }
}
