package LAB_ASSIGNMENTS.LabAssignment8;
import java.util.ArrayList;
import java.util.Scanner;

class Patient{
    int patientId;
    String name;
    int age;

    Patient(int patientId,String name,int age)throws InvalidPatientException{
        if(patientId<=0||name==null||name.trim().isEmpty()||age<=0||age>120){
            throw new InvalidPatientException("Invalid patient details!");
        }
        this.patientId=patientId;
        this.name=name;
        this.age=age;
    }
}

class Doctor{
    int doctorId;
    String name;
    String specialization;

    Doctor(int doctorId,String name,String specialization){
        this.doctorId=doctorId;
        this.name=name;
        this.specialization=specialization;
    }
}

class Appointment {
    int appointmentId;
    Patient patient;
    Doctor doctor;
    String appointmentTime;

    Appointment(int appointmentId,Patient patient,Doctor doctor,String appointmentTime){
        this.appointmentId=appointmentId;
        this.patient=patient;
        this.doctor=doctor;
        this.appointmentTime=appointmentTime;
    }

    void display(){
        System.out.println("\nAppointment ID: "+appointmentId);
        System.out.println("Patient ID: "+patient.patientId);
        System.out.println("Patient Name: "+patient.name);
        System.out.println("Patient Age: "+patient.age);
        System.out.println("Doctor ID: "+doctor.doctorId);
        System.out.println("Doctor Name: "+doctor.name);
        System.out.println("Specialization: "+doctor.specialization);
        System.out.println("Appointment Time: "+appointmentTime);
    }
}

class InvalidPatientException extends Exception{
    InvalidPatientException(String message){
        super(message);
    }
}

class DoctorNotFoundException extends Exception{
    DoctorNotFoundException(String message){
        super(message);
    }
}

class DuplicateAppointmentException extends Exception{
    DuplicateAppointmentException(String message){
        super(message);
    }
}

class AppointmentNotFoundException extends Exception{
    AppointmentNotFoundException(String message){
        super(message);
    }
}

class AppointmentManager{
    ArrayList<Appointment> appointments=new ArrayList<>();
    ArrayList<Doctor> doctors=new ArrayList<>();

    void addDoctor(Doctor doctor){
        doctors.add(doctor);
    }

    Doctor findDoctor(int doctorId)throws DoctorNotFoundException{
        for(Doctor doctor: doctors){
            if(doctor.doctorId==doctorId){
                return doctor;
            }
        }
        throw new DoctorNotFoundException("Doctor with ID "+doctorId+" not found!");
    }

    void scheduleAppointment(int appointmentId,Patient patient,int doctorId,String appointmentTime)throws DoctorNotFoundException,DuplicateAppointmentException{
        for(Appointment a:appointments){
            if(a.appointmentId==appointmentId){
                throw new DuplicateAppointmentException("Appointment ID already exists!");
            }
            if(a.doctor.doctorId==doctorId&&a.appointmentTime.equals(appointmentTime)){
                throw new DuplicateAppointmentException("Doctor is already booked at this time!");
            }
        }

        Doctor doctor=findDoctor(doctorId);
        Appointment appointment=new Appointment(appointmentId,patient,doctor,appointmentTime);
        appointments.add(appointment);
        System.out.println("Appointment scheduled successfully!");
    }

    void cancelAppointment(int appointmentId)throws AppointmentNotFoundException{
        for(int i=0;i<appointments.size();i++){
            if(appointments.get(i).appointmentId==appointmentId){
                appointments.remove(i);
                System.out.println("Appointment cancelled successfully!");
                return;
            }
        }
        throw new AppointmentNotFoundException("Appointment with ID "+appointmentId+" not found!");
    }

    void displayAppointments(){
        if(appointments.isEmpty()){
            System.out.println("No appointments available.");
            return;
        }
        for(Appointment a:appointments){
            a.display();
        }
    }
}

public class Program1{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        AppointmentManager manager=new AppointmentManager();

        manager.addDoctor(new Doctor(101,"Dr. Archit","Cardiologist"));
        manager.addDoctor(new Doctor(102,"Dr. Sumit","Neurologist"));
        manager.addDoctor(new Doctor(103,"Dr. Arnab","Dermatologist"));

        while(true){
            System.out.println("\n===== HOSPITAL APPOINTMENT SYSTEM =====");
            System.out.println("1. Schedule Appointment");
            System.out.println("2. Cancel Appointment");
            System.out.println("3. Display Appointments");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice=sc.nextInt();

            switch(choice){
                case 1:
                    try{
                        System.out.print("Enter Patient ID: ");
                        int pid=sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Patient Name: ");
                        String name=sc.nextLine();

                        System.out.print("Enter Patient Age: ");
                        int age=sc.nextInt();

                        System.out.print("Enter Appointment ID: ");
                        int aid=sc.nextInt();

                        System.out.print("Enter Doctor ID: ");
                        int did=sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Appointment Time: ");
                        String time=sc.nextLine();

                        Patient patient=new Patient(pid,name,age);
                        manager.scheduleAppointment(aid,patient,did,time);
                    }
                    catch(InvalidPatientException e){
                        System.out.println("Error: "+e.getMessage());
                    }
                    catch(DoctorNotFoundException e){
                        System.out.println("Error: "+e.getMessage());
                    }
                    catch(DuplicateAppointmentException e){
                        System.out.println("Error: "+e.getMessage());
                    }
                    break;

                case 2:
                    try{
                        System.out.print("Enter Appointment ID to cancel: ");
                        int aid=sc.nextInt();
                        manager.cancelAppointment(aid);
                    }
                    catch(AppointmentNotFoundException e){
                        System.out.println("Error: "+e.getMessage());
                    }
                    break;

                case 3:
                    manager.displayAppointments();
                    break;

                case 4:
                    System.out.println("Exiting system...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}