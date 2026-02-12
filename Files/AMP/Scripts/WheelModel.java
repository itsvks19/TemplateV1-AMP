/* @Author itsmagic */

public boolean hasSuspension = true;
public float length = 100;
public float radius = 0.5f;
public SpatialObject mirrorWheel;

private SpatialObject m;
private Laser l = new Laser();

/// Run only once
void start() {
  m = myObject.getChildAt(0);
}

/// Repeat every frame
void repeat() {
  if (hasSuspension) {
    LaserHit lh = l.trace(myObject.globalPosition, myObject.down(), length / 100f);
    if (lh != null) {
      float dis = myObject.globalPosition.distance(lh.point);
      float deslocate = dis - radius;
      m.position.y = -deslocate;
    } else {
      float deslocate = (length / 100f) - radius;
      m.position.y = -deslocate;
    }
  } 
  
  m.setRotation(mirrorWheel.rotation);
}