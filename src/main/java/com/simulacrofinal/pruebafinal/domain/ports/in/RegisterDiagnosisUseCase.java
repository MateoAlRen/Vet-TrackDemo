package com.simulacrofinal.pruebafinal.domain.ports.in;

import com.simulacrofinal.pruebafinal.domain.model.Diagnosis;
import jdk.jshell.Diag;

public interface RegisterDiagnosisUseCase {
    void registerDiagnosis(int appointmentId, Diagnosis d);
}
