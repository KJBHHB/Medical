package system.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;
import system.domain.MedicalPolicy;

@Getter
public class MedicalPolicyDeleteEvent extends ApplicationEvent {
    private final MedicalPolicy medicalPolicy;

    public MedicalPolicyDeleteEvent(MedicalPolicy medicalPolicy) {
        super(medicalPolicy);
        this.medicalPolicy = medicalPolicy;
    }
}