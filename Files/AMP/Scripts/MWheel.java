/* @Author itsmagic */ 

public boolean isMotor;
public boolean steer;
public boolean isHandBrake;
private Motocycle mc;
@AutoWired
private VehicleWheel vw;

/// Run only once
void start() {
    mc = myObject.mainParent.findComponent(Motocycle.class);
    mc.addWheel(this);
}

/// Repeat every frame
void repeat() {
    
}

public void applyTorque(float t){
    vw.setTorque(t);
}

public void applyHandBrake(float b){
    vw.setBrake(b);
}

public void applySteer(float s){
    vw.setSteer(-s);
}
