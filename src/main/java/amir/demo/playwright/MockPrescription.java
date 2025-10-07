package amir.demo.playwright;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

/**
 * MockPrescription with all fields used in header.html, body.html, footer.html
 * to allow Thymeleaf rendering for PDF generation.
 */
public class MockPrescription {

    // --- Header section fields ---
    private String doctorName = "Dr. A. Rahman";
    private String doctorDegree = "MBBS, FCPS (Medicine)";
    private String doctorTraining = "Post Graduate Training at Medicine and Cardiology";
    private String doctorDesignation = "Consultant, Internal Medicine";
    private String doctorBMDC = "A-44810";

    private Long id = 101L;
    private String patientName = "John Doe";
    private String patientAge = "35";
    private String patientGender = "Male";
    private String patientBloodGroup = "O+";

    private String consultDate = LocalDate.now().toString();
    private String visitDate = LocalDate.now().minusDays(7).toString();

    // --- Footer section fields ---
    private boolean enableForAmaderClinic = true;
    private String disclaimer = "This prescription is digitally generated and does not require signature.";

    // --- Body section fields ---
    private List<String> complaints = Arrays.asList("Headache", "Fever", "Fatigue");
    private String chiefComplaintAdditionalNote = "Complaints persist for 3 days.";

    private List<String> occupationHealthSafetyList = Arrays.asList("Workplace noise", "Dust exposure");

    private PatientFamilyHistory patientFamilyHistory = new PatientFamilyHistory();
    private PatientPersonalHistory patientPersonalHistory = new PatientPersonalHistory();
    private PatientAllergicHistory patientAllergicHistory = new PatientAllergicHistory();

    private List<Comorbidity> comorbidity = Arrays.asList(
            new Comorbidity("Diabetes", "2020-01-01"),
            new Comorbidity("Hypertension", "2019-03-12")
    );

    private String bloodPressure = "120/80";
    private String pulseRate = "72";
    private String temperature = "98.6";
    private String respiratoryRate = "18";
    private String weight = "70";
    private String height = "170 cm";
    private String bmi = "24.2";
    private String anaemia = "Absent";
    private String jaundice = "No";
    private String dehydration = "Mild";
    private String lymphNode = "Not Palpable";
    private String oedema = "Nil";
    private String cyanosis = "Absent";
    private String onExaminationOthers = "Normal";

    private String heart = "Normal heart sounds";
    private String lung = "Clear breath sounds";
    private String abdomen = "Soft, non-tender";
    private String systematicExaminationOther = "No abnormalities detected";

    private List<String> drugHistoryList = Arrays.asList("Metformin", "Amlodipine");
    private String drugHistoryAdditionalNote = "Patient adheres to medication schedule.";

    // Gynaecological / obstetric
    private Integer ageOfMenarche = 13;
    private String menstruationCycle = "Regular";
    private String menstruationCyclePeriod = "28 days";
    private String menstruationFlow = "Moderate";
    private String menstruationPeriod = "4 days";
    private LocalDate menstruationLmpDate = LocalDate.now().minusDays(28);

    private LocalDate obsLmp = LocalDate.now().minusDays(30);
    private LocalDate obsEdd = LocalDate.now().plusDays(250);
    private String obsPara = "2";
    private String obsGravida = "3";
    private String obsAlc = "1";
    private String obsDeliveryType = "Normal Vaginal Delivery";
    private String obsContraceptiveType = "Oral Contraceptive Pill";
    private String obsPvExam = "Normal";

    private List<String> medicalInvestigations = Arrays.asList("CBC", "Blood Sugar", "X-Ray Chest");
    private List<String> diagnoses = Arrays.asList("Viral Fever", "Dehydration");
    private String diagnosisAdditionalNote = "Continue current medication.";

    private List<String> medications = Arrays.asList("Paracetamol 500mg", "ORS Sachet");
    private List<String> customMedicines = Arrays.asList("Homemade soup twice daily");

    private List<String> advice = Arrays.asList("Drink plenty of water", "Take rest", "Avoid spicy food");
    private String adviceTitle = "General Advice";
    private String nextVisitDate = LocalDate.now().plusDays(7).toString();
    private String reason = "Specialist consultation for persistent fever";
    private String facilityName = "CMED Health Centre";
    private String referPlaceAddressDetails = "House 12, Road 10";
    private String referPlaceAddress = "Dhaka";
    private String discount = "10%";
    private String referToName = "Dr. M. Karim";
    private String speciality = "Infectious Diseases";
    private boolean isSpecialistConsultation = true;
    private String chamberAddress = "Gulshan, Dhaka";

    // --- Getters (Thymeleaf uses getter naming convention) ---
    public String getDoctorName() { return doctorName; }
    public String getDoctorDegree() { return doctorDegree; }
    public String getDoctorTraining() { return doctorTraining; }
    public String getDoctorDesignation() { return doctorDesignation; }
    public String getDoctorBMDC() { return doctorBMDC; }

    public Long getId() { return id; }
    public String getPatientName() { return patientName; }
    public String getPatientAge() { return patientAge; }
    public String getPatientGender() { return patientGender; }
    public String getPatientBloodGroup() { return patientBloodGroup; }

    public String getConsultDate() { return consultDate; }
    public String getVisitDate() { return visitDate; }

    public boolean isEnableForAmaderClinic() { return enableForAmaderClinic; }
    public String getDisclaimer() { return disclaimer; }

    public List<String> getComplaints() { return complaints; }
    public String getChiefComplaintAdditionalNote() { return chiefComplaintAdditionalNote; }
    public List<String> getOccupationHealthSafetyList() { return occupationHealthSafetyList; }

    public PatientFamilyHistory getPatientFamilyHistory() { return patientFamilyHistory; }
    public PatientPersonalHistory getPatientPersonalHistory() { return patientPersonalHistory; }
    public PatientAllergicHistory getPatientAllergicHistory() { return patientAllergicHistory; }
    public List<Comorbidity> getComorbidity() { return comorbidity; }

    public String getBloodPressure() { return bloodPressure; }
    public String getPulseRate() { return pulseRate; }
    public String getTemperature() { return temperature; }
    public String getRespiratoryRate() { return respiratoryRate; }
    public String getWeight() { return weight; }
    public String getHeight() { return height; }
    public String getBmi() { return bmi; }
    public String getAnaemia() { return anaemia; }
    public String getJaundice() { return jaundice; }
    public String getDehydration() { return dehydration; }
    public String getLymphNode() { return lymphNode; }
    public String getOedema() { return oedema; }
    public String getCyanosis() { return cyanosis; }
    public String getOnExaminationOthers() { return onExaminationOthers; }

    public String getHeart() { return heart; }
    public String getLung() { return lung; }
    public String getAbdomen() { return abdomen; }
    public String getSystematicExaminationOther() { return systematicExaminationOther; }

    public List<String> getDrugHistoryList() { return drugHistoryList; }
    public String getDrugHistoryAdditionalNote() { return drugHistoryAdditionalNote; }

    public Integer getAgeOfMenarche() { return ageOfMenarche; }
    public String getMenstruationCycle() { return menstruationCycle; }
    public String getMenstruationCyclePeriod() { return menstruationCyclePeriod; }
    public String getMenstruationFlow() { return menstruationFlow; }
    public String getMenstruationPeriod() { return menstruationPeriod; }
    public LocalDate getMenstruationLmpDate() { return menstruationLmpDate; }

    public LocalDate getObsLmp() { return obsLmp; }
    public LocalDate getObsEdd() { return obsEdd; }
    public String getObsPara() { return obsPara; }
    public String getObsGravida() { return obsGravida; }
    public String getObsAlc() { return obsAlc; }
    public String getObsDeliveryType() { return obsDeliveryType; }
    public String getObsContraceptiveType() { return obsContraceptiveType; }
    public String getObsPvExam() { return obsPvExam; }

    public List<String> getMedicalInvestigations() { return medicalInvestigations; }
    public List<String> getDiagnoses() { return diagnoses; }
    public String getDiagnosisAdditionalNote() { return diagnosisAdditionalNote; }

    public List<String> getMedications() { return medications; }
    public List<String> getCustomMedicines() { return customMedicines; }

    public List<String> getAdvice() { return advice; }
    public String getAdviceTitle() { return adviceTitle; }
    public String getNextVisitDate() { return nextVisitDate; }
    public String getReason() { return reason; }
    public String getFacilityName() { return facilityName; }
    public String getReferPlaceAddressDetails() { return referPlaceAddressDetails; }
    public String getReferPlaceAddress() { return referPlaceAddress; }
    public String getDiscount() { return discount; }
    public String getReferToName() { return referToName; }
    public String getSpeciality() { return speciality; }
    public boolean isSpecialistConsultation() { return isSpecialistConsultation; }
    public String getChamberAddress() { return chamberAddress; }

    // --- Nested helper classes (for structure) ---
    public static class PatientFamilyHistory {
        public String getFather() { return "Hypertension"; }
        public String getMother() { return "Diabetes"; }
        public String getSiblings() { return "Asthma"; }
        public String getOthers() { return "None"; }
    }

    public static class PatientPersonalHistory {
        public String getFormattedSmoking() { return "Non-smoker"; }
        public String getFormattedAlcohol() { return "Occasional drinker"; }
        public String getFormattedActivity() { return "Moderate"; }
        public String getFormattedFood() { return "Balanced diet"; }
        public String getFormattedOther() { return "No other habits"; }
    }

    public static class PatientAllergicHistory {
        public String getFormattedFood() { return "Peanuts"; }
        public String getFormattedMedicine() { return "Penicillin"; }
        public String getFormattedPollen() { return "Dust"; }
        public String getFormattedDust() { return "Mild"; }
        public String getFormattedMites() { return "Severe"; }
        public String getFormattedOther() { return "None"; }
    }

    public static class Comorbidity {
        private final String name;
        private final String existIn;

        public Comorbidity(String name, String existIn) {
            this.name = name;
            this.existIn = existIn;
        }

        public String getComorbidityDTO() { return name; }
        public String getName() { return name; }
        public String getExistIn() { return existIn; }
        public String getFormattedDate(String d) { return d; }
    }
}
