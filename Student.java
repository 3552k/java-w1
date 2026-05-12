
public class Student {
  private int id;

  public Student(int a) {
    this.id = a;

  }

  public int getId() {
    return id;
  }

  static int add(int a, int b) {
    return a + b;
  }


  public static void main(String[] args) {

    Student st = new Student(333);
    System.out.println(st.getId());

    int result = Student.add(2, 3);
    assert result == 5;
  }
}