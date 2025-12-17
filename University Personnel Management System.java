import java.util.Scanner;
import java.util.ArrayList;
import java.util.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.Math;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
/*
- Final Project
- Alex Beaufort, Kaleb Manning
*/
public class FinalProject {
//this checks if an Id is valid
public static boolean isValidId(String id){
if(id.length()!= 6){
return false;
}
for(int i = 0; i<6; i++){
if(i < 2 && Character.isLetter(id.charAt(i)) == false){
return false;
}
if(i>=2 && Character.isDigit(id.charAt(i)) == false){
return false;
}
}
return true;
}
//Finds the index of the peron with the id in the person array
public static int findIndex(ArrayList<Person> l, String id){
int length = l.size();
for(int i = 0; i<length; i++){
String tempID = (l.get(i)).getID();
if(id.equalsIgnoreCase(tempID)){
return i;
}
}
return -1;
}
//Finds the index of the peron with the name in the person array
public static int findNameIndex(ArrayList<Person> l, String name){
int length = l.size();
for(int i = 0; i<length; i++){
String tempName = (l.get(i)).getName();
if(name.equalsIgnoreCase(tempName)){
return i;
}
}
return -1;
}
//Finds the index of the peron with the gpa in the person array
public static int findGPAIndex(ArrayList<Person> l, double gpa){
int length = l.size();
for(int i = 0; i<length; i++){
double tempGPA = (l.get(i)).getGPA();
if(Math.abs(tempGPA - gpa) < .0001){
return i;
}
}
return -1;
}
public static void main(String[] args){
ArrayList<Person> persons = new ArrayList<Person>();
ArrayList<Person> students = new ArrayList<Person>();
ArrayList<Person> facultys = new ArrayList<Person>();
ArrayList<Person> staffs = new ArrayList<Person>();
ArrayList<String> ids = new ArrayList<String>();
ArrayList<Double> gpas = new ArrayList<Double>();
ArrayList<String> names = new ArrayList<String>();
String name,id;
System.out.println("\t\t\tWelcome to my Personal Management Program\n\n");
System.out.println("Choose one of the options: \n");
while(true){
System.out.println("1- Enter the information a faculty");
System.out.println("2- Enter the information of a student");
System.out.println("3- Print tuition invoice for a student");
System.out.println("4- Print faculty information");
System.out.println("5- Enter the information of a staff member");
System.out.println("6- Print the information of a staff member");
System.out.println("7- Delete a person");
System.out.println("8- Exit Program\n");
System.out.print("\n\tEnter your Selection: ");
Scanner select = new Scanner(System.in);
String selection = select.nextLine();
System.out.println("\n\n");
if(selection.equals("1")){
String rank, department;
name = "";
id = "";
System.out.print("\nEnter the faculty info:\n");
System.out.print("\n\tName of the faculty: ");
name = (new Scanner(System.in)).nextLine();
//Takes Id input
System.out.print("\n\n\tID: ");
id = (new Scanner(System.in)).nextLine();
boolean validId = isValidId(id);
if(validId == false){
while(validId == false){
System.out.println("\n\tInvalid ID format. Must be
LetterLetterDigitDigitDigitDigit");
System.out.print("\n\n\tID: ");
id = (new Scanner(System.in)).nextLine();
validId = isValidId(id);
}
}
//checks to see if ID is already used
if(ids.contains(id) == true){
while(ids.contains(id) == true){
System.out.println("\n\tID has already been taken");
System.out.print("\n\n\tID: ");
id = (new Scanner(System.in)).nextLine();
}
}
//takes Rank input
System.out.print("\n\n\tRank: ");
rank = (new Scanner(System.in)).nextLine();
if(rank.equalsIgnoreCase("Professor") == false &&
rank.equalsIgnoreCase("Adjunct") == false){
while(rank.equalsIgnoreCase("Professor") == false &&
rank.equalsIgnoreCase("Adjunct") == false){
System.out.println("\n\t\t\""+rank+"\" is invalid");
System.out.print("\n\tRank: ");
rank = (new Scanner(System.in)).nextLine();
}
}
//Takes Department input
System.out.print("\n\n\tDepartment: ");
department = (new Scanner(System.in)).nextLine();
if(department.equalsIgnoreCase("Mathematics") == false &&
department.equalsIgnoreCase("Engineering") == false &&
department.equalsIgnoreCase("English") == false){
while(department.equalsIgnoreCase("Mathematics") == false &&
department.equalsIgnoreCase("Engineering") == false &&
department.equalsIgnoreCase("English") == false){
System.out.println("\n\t\t\""+department+"\" is invalid");
System.out.print("\n\n\tDepartment: ");
department = (new Scanner(System.in)).nextLine();
}
}
//Adds everything to Array List
System.out.println("\nFaculty added!\n\n");
Person p = new Faculty(name, id, department, rank);
persons.add(p);
facultys.add(p);
ids.add(id);
}else if(selection.equals("2")){
double gpa;
int number;
name = "";
id = "";
System.out.print("\nEnter the Student info:\n");
System.out.print("\n\tName of the Student: ");
name = (new Scanner(System.in)).nextLine();
//Takes Id input
System.out.print("\n\n\tID: ");
id = (new Scanner(System.in)).nextLine();
boolean validId = isValidId(id);
if(validId == false){
while(validId == false){
System.out.println("\n\tInvalid ID format. Must be
LetterLetterDigitDigitDigitDigit");
System.out.print("\n\n\tID: ");
id = (new Scanner(System.in)).nextLine();
validId = isValidId(id);
}
}
//checks to see if ID is already used
if(ids.contains(id) == true){
while(ids.contains(id) == true){
System.out.println("\n\tID has already been taken");
System.out.print("\n\n\tID: ");
id = (new Scanner(System.in)).nextLine();
}
}
//takes GPA input
System.out.print("\n\n\tGPA: ");
gpa = (new Scanner(System.in)).nextDouble();
//Takes Credit Hours input
System.out.print("\n\tCredit Hours: ");
number = (new Scanner(System.in)).nextInt();
//Adds everything to Array List
System.out.println("\nStudent added!\n\n");
Person p = new Student(name, id, gpa, number);
persons.add(p);
students.add(p);
ids.add(id);
gpas.add(gpa);
names.add(name);
}else if(selection.equals("3")){
System.out.print("\n\n\tEnter the student’s ID: ");
id = (new Scanner(System.in)).nextLine();
boolean validId = isValidId(id);
if(validId == false){
while(validId == false){
System.out.println("\n\tInvalid ID format. Must be
LetterLetterDigitDigitDigitDigit");
System.out.print("\n\n\tID: ");
id = (new Scanner(System.in)).nextLine();
validId = isValidId(id);
}
}
//finds index of id in person array and then prints out that person
int index = findIndex(persons, id);
if(index >= 0){
System.out.println("\tHere is the tuition invoice for "+
(persons.get(index)).getName()+":\n");
persons.get(index).print();
}else{
System.out.println("\tNo student matched!\n\n");
}
}else if(selection.equals("4")){
System.out.print("\n\n\tEnter the Faculty's ID: ");
id = (new Scanner(System.in)).nextLine();
boolean validId = isValidId(id);
if(validId == false){
while(validId == false){
System.out.println("\n\tInvalid ID format. Must be
LetterLetterDigitDigitDigitDigit");
System.out.print("\n\n\tID: ");
id = (new Scanner(System.in)).nextLine();
validId = isValidId(id);
}
}
//finds index of id in person array and then prints out that person
int index = findIndex(persons, id);
if(index >= 0){
persons.get(index).print();
}else{
System.out.println("\tNo Faculty matched!\n\n");
}
}else if(selection.equals("5")){
String status, department;
name = "";
id = "";
System.out.print("\nEnter the Staff info:\n");
System.out.print("\n\tName of the Staff: ");
name = (new Scanner(System.in)).nextLine();
//Takes Id input
System.out.print("\n\n\tID: ");
id = (new Scanner(System.in)).nextLine();
boolean validId = isValidId(id);
if(validId == false){
while(validId == false){
System.out.println("\n\tInvalid ID format. Must be
LetterLetterDigitDigitDigitDigit");
System.out.print("\n\n\tID: ");
id = (new Scanner(System.in)).nextLine();
validId = isValidId(id);
}
}
//checks to see if ID is already used
if(ids.contains(id) == true){
while(ids.contains(id) == true){
System.out.println("\n\tID has already been taken");
System.out.print("\n\n\tID: ");
id = (new Scanner(System.in)).nextLine();
}
}
//Takes Department input
System.out.print("\n\n\tDepartment: ");
department = (new Scanner(System.in)).nextLine();
if(department.equalsIgnoreCase("Mathematics") == false &&
department.equalsIgnoreCase("Engineering") == false &&
department.equalsIgnoreCase("English") == false){
while(department.equalsIgnoreCase("Mathematics") == false &&
department.equalsIgnoreCase("Engineering") == false &&
department.equalsIgnoreCase("English") == false){
System.out.println("\n\t\t\""+department+"\" is invalid");
System.out.print("\n\n\tDepartment: ");
department = (new Scanner(System.in)).nextLine();
}
}
//Takes Status input
System.out.print("\n\n\tStatus, Enter P for Part Time, or Enter F
for Full Time: ");
status = (new Scanner(System.in)).nextLine();
if(status.equalsIgnoreCase("p") == false &&
status.equalsIgnoreCase("f") == false){
while(status.equalsIgnoreCase("p") == false &&
status.equalsIgnoreCase("f") == false){
System.out.println("\n\t\t\""+status+"\" is invalid");
System.out.print("\n\tStatus, Enter P for Part Time, or
Enter F for Full Time: ");
status = (new Scanner(System.in)).nextLine();
}
}
//Adds everything to Array List
System.out.println("\nStaff added!\n\n");
Person p = new Staff(name, id, department, status);
persons.add(p);
staffs.add(p);
ids.add(id);
}else if(selection.equals("6")){
System.out.print("\n\n\tEnter the Staffs's ID: ");
id = (new Scanner(System.in)).nextLine();
boolean validId = isValidId(id);
if(validId == false){
while(validId == false){
System.out.println("\n\tInvalid ID format. Must be
LetterLetterDigitDigitDigitDigit");
System.out.print("\n\n\tID: ");
id = (new Scanner(System.in)).nextLine();
validId = isValidId(id);
}
}
//finds index of id in person array and then prints out that person
int index = findIndex(persons, id);
if(index >= 0){
persons.get(index).print();
}else{
System.out.println("\tNo Staff members matched!\n\n");
}
}else if(selection.equals("7")){
System.out.print("\n\tEnter the id of the person to delete: ");
id = (new Scanner(System.in)).nextLine();
boolean validId = isValidId(id);
if(validId == false){
while(validId == false){
System.out.println("\n\tInvalid ID format. Must be
LetterLetterDigitDigitDigitDigit");
System.out.print("\n\n\tID: ");
id = (new Scanner(System.in)).nextLine();
validId = isValidId(id);
}
}
//finds index of id in person array
int index = findIndex(persons, id);
int index2;
if(index >= 0){
String type = (persons.get(index)).getType();
//deletes them from both the person array and their own type
array
if(type.equalsIgnoreCase("Student")){
index2 = findIndex(students, id);
} else if(type.equalsIgnoreCase("Staff")){
index2 = findIndex(staffs, id);
} else{
index2 = findIndex(facultys, id);
}
persons.remove(index);
students.remove(index2);
ids.remove(id);
}else{
System.out.println("\tSorry no such person exists.\n\n");
}
}else if(selection.equals("8")){
break;
}else{
System.out.println("Invalid entry- please try again\n\n");
}
}
System.out.print("Would you like to create the report? (Y/N):");
String report = (new Scanner(System.in)).nextLine();
if(report.equalsIgnoreCase("y")){
Collections.sort(names);
Collections.sort(gpas, Collections.reverseOrder());
System.out.print("Would like to sort your students by descending gpa or
name (1 for gpa, 2 for name): ");
int sort = (new Scanner(System.in)).nextInt();
try{
FileWriter f = new FileWriter("report.txt");
f.write("\t\tReport created on "+java.time.LocalDate.now()+"\n");
f.write("\t\t***********************\n\n");
f.write("Faculty Members\n-------------------------\n");
for(int i = 0; i<facultys.size(); i++){
f.write("\t"+(i+1)+"."+facultys.get(i).getName()+"\n");
f.write("\tID: "+facultys.get(i).getID()+"\n");
f.write(facultys.get(i).getInfo()+"\n");
}
f.write("\n\nStaff Members\n-------------------------\n");
for(int i = 0; i<staffs.size(); i++){
f.write("\t"+(i+1)+"."+staffs.get(i).getName()+"\n");
f.write("\tID: "+staffs.get(i).getID()+"\n");
f.write(staffs.get(i).getInfo()+"\n");
}
f.write("\n\nFaculty Member\n-------------------------\n");
if(sort == 1){
for(int j = 0; j<students.size(); j++){
int i = findGPAIndex(students, gpas.get(j));
f.write("\t"+(j+1)+"."+students.get(i).getName()+"\n");
f.write("\tID: "+students.get(i).getID()+"\n");
f.write(students.get(i).getInfo()+"\n");
}
}else{
for(int j = 0; j<students.size(); j++){
int i = findNameIndex(students, names.get(j));
f.write("\t"+(j+1)+"."+students.get(i).getName()+"\n");
f.write("\tID: "+students.get(i).getID()+"\n");
f.write(students.get(i).getInfo()+"\n");
}
}
f.close();
}catch(IOException e){
System.out.println("An error occurred.");
}
System.out.println("\nReport created and saved on your hard drive!");
}
System.out.println("\nGoodbye");
}
}
//Person Class
abstract class Person{
private String name;
private String id;
public Person(String name, String id){
this.name = name;
this.id = id;
}
//Getter methods
public String getName(){
return this.name;
}
public String getID(){
return this.id;
}
//Setter methods
public void setName(String name){
this.name = name;
}
public void setID(String id){
this.id = id;
}
//print
public abstract void print();
public abstract String getType();
public abstract String getInfo();
public double getGPA(){
return 1;
}
}
//Student Class
class Student extends Person{
private int number;
private double gpa;
private String type = "Student";
public Student(String name, String id, double gpa, int number){
super(name, id);
this.number = number;
this.gpa = gpa;
}
public int getNumber(){
return this.number;
}
public void setNumber(int number){
this.number = number;
}
@Override
public double getGPA(){
return this.gpa;
}
public void setGPA(double gpa){
this.gpa = gpa;
}
public String getType(){
return type;
}
@Override
public void print(){
System.out.println("---------------------------------------------------------------
------------\n");
System.out.println(this.getName() +"\t\t"+ this.getID());
System.out.println("Cridet Hours: "+number+" ($236.45/credit hour)\nFees:
$52");
double discount = (gpa >= 3.85) ? .75 : 1.0;
double total = (number*236.45+52)*discount;
double da = total * (1-discount);
System.out.printf("Total payment (after discount): $%.2f\t\t($%.0f discount
applied)", total, da);
System.out.println("\
n---------------------------------------------------------------------------\n\n");
};
public String getInfo(){
return "\tGpa: "+gpa+"\n\tCredit Hours"+number+"\n";
}
}
//employee Class
abstract class Employee extends Person{
String department;
public Employee(String name, String id, String department){
super(name, id);
this.department = department;
}
public String getDepartment(){
return this.department;
}
public void setDepartment(String department){
this.department = department;
}
}
//faculty
class Faculty extends Employee{
private String rank;
private String type = "Faculty";
public Faculty(String name, String id, String department, String rank){
super(name, id, department);
this.rank = rank;
}
public String getRank(){
return this.rank;
}
public void setRank(String rank){
this.rank = rank;
}
@Override
public void print(){
System.out.println("---------------------------------------------------------------
------------\n");
System.out.println(this.getName() +"\t\t"+ this.getID());
System.out.println(this.getDepartment()+" Department, "+ rank);
System.out.println("\
n---------------------------------------------------------------------------\n\n");
};
public String getType(){
return type;
}
public String getInfo(){
return "\t"+rank +", "+this.getDepartment()+"\n";
}
}
//staff class
class Staff extends Employee{
private String status;
private String type = "Staff";
public Staff(String name, String id, String department, String status){
super(name, id, department);
this.status = status;
}
public String getStatus(){
return this.status;
}
public void setStatus(String status){
this.status = status;
}
public String getType(){
return type;
}
@Override
public void print(){
String stat;
if(status.equalsIgnoreCase("f") == true){
stat = "Full Time";
}else{
stat = "Part Time";
}
System.out.println("---------------------------------------------------------------
------------\n");
System.out.println(this.getName() +"\t\t"+ this.getID());
System.out.println(this.getDepartment()+" Department, "+ stat);
System.out.println("\
n---------------------------------------------------------------------------\n\n");
};
public String getInfo(){
String stat;
if(status.equalsIgnoreCase("f") == true){
stat = "Full Time";
}else{
stat = "Part Time";
}
return "\t"+this.getDepartment()+","+ stat+"\n";
}
}
