package com.simulacrofinal.pruebafinal.domain.model;

public class Diagnosis {
    private Long diagnosisId;
    private String diagnosisDescription;
    private String diagnosisTreatment;

    public Diagnosis(){}

    public Diagnosis(Long diagnosisId, String diagnosisDescription, String diagnosisTreatment) {
        this.diagnosisId = diagnosisId;
        this.diagnosisDescription = diagnosisDescription;
        this.diagnosisTreatment = diagnosisTreatment;
    }

    public Long getDiagnosisId() {
        return diagnosisId;
    }

    public void setDiagnosisId(Long diagnosisId) {
        this.diagnosisId = diagnosisId;
    }

    public String getDiagnosisDescription() {
        return diagnosisDescription;
    }

    public void setDiagnosisDescription(String diagnosisDescription) {
        this.diagnosisDescription = diagnosisDescription;
    }

    public String getDiagnosisTreatment() {
        return diagnosisTreatment;
    }

    public void setDiagnosisTreatment(String diagnosisTreatment) {
        this.diagnosisTreatment = diagnosisTreatment;
    }
}
