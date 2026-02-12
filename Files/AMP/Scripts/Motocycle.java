/* @Author itsmagic */

public Curve torqueBasedSpeed = new Curve();
public SpatialObject handleBar;
public Vector3 initialHandleBarRot = new Vector3();

public float maxSpeed = 100;
public float maxReverseSpeed = 5;

public float steerLerp = 10;
public float maxSteer = 10;
public float minSteer = 2;

public float torque = 5;
public float handBrake = 10;

private float chbrake;
private float ctorque;
private float speedPercent;
private float steer = 0;
private List<MWheel> wheels = new AList();
@AutoWired
private VehiclePhysics vp;
@AutoWired
private Rigidbody rb;

/// Run only once
void start() {}

/// Repeat every frame
void repeat() {
  if (vp.getSpeedKMH() >= 0) {
    speedPercent = vp.getSpeedKMH() / maxSpeed;
  } else {
    speedPercent = -vp.getSpeedKMH() / maxReverseSpeed;
  }
  speedPercent = Math.clamp01(speedPercent);

  getSlideInputs();
  getThrottleInputs();

  applySteer(steer);
  applyTorque(ctorque);
  applyHandBrake(chbrake);
}

void getThrottleInputs() {
  float mt = torque * torqueBasedSpeed.evaluate(speedPercent);
  float wt = 0;
  
  if (Input.isKeyPressed("throttle")) {
    wt = torque;
    chbrake = 0;
  } else if (Input.isKeyPressed("reverse")) {
    if (vp.getSpeedKMH() >= 0) {
        chbrake = handBrake;
        wt = 0;
    } else {
        chbrake = 0;
        wt = -torque;
    }
  }
  ctorque = wt;
}

void getSlideInputs() {
  float lerp = steerLerp;
  float ws = 0;

  if (Input.isKeyPressed("left")) {
    ws = -1;
  } else if (Input.isKeyPressed("right")) {
    ws = 1;
  } else {
    ws = 0;
  }

  float ms = maxSteer - (speedPercent * (maxSteer - minSteer));
  steer = Math.lerp(steer, ms * ws, Math.bySecond(lerp));
}

void applySteer(float s) {
  Vector3 rot = initialHandleBarRot.copy();
  rot.setY(rot.getY() - s);
  handleBar.rotation.setFromEuler(rot);

  for (int x = 0; x < wheels.size(); x++) {
    MWheel w = wheels.get(x);
    if (w.steer) {
      w.applySteer(s);
    }
  }
}

void applyHandBrake(float t) {
  for (int x = 0; x < wheels.size(); x++) {
    MWheel w = wheels.get(x);
    if (w.isHandBrake) {
      w.applyHandBrake(t);
    }
  }
}

void applyTorque(float t) {
  for (int x = 0; x < wheels.size(); x++) {
    MWheel w = wheels.get(x);
    if (w.isMotor) {
      w.applyTorque(t);
    }
  }
}

void addWheel(MWheel w) {
  wheels.add(w);
}