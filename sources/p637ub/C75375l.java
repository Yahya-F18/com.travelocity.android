package p637ub;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import p668vb.C77523a;

/* renamed from: ub.l */
/* loaded from: classes12.dex */
public final class C75375l implements SensorEventListener {

    /* renamed from: d */
    public final SensorManager f305195d;

    /* renamed from: e */
    public Sensor f305196e;

    /* renamed from: f */
    public Sensor f305197f;

    /* renamed from: g */
    public InterfaceC75374k f305198g;

    /* renamed from: h */
    public HandlerThread f305199h;

    /* renamed from: i */
    public Handler f305200i;

    /* renamed from: j */
    public float[] f305201j = null;

    /* renamed from: k */
    public float[] f305202k = null;

    public C75375l(Context context) {
        this.f305195d = (SensorManager) context.getSystemService("sensor");
    }

    /* renamed from: a */
    public final synchronized void m236392a() {
        C77523a c77523a = C77523a.f316094b;
        c77523a.m243260b(4, "OrientationSensor", "Register..", new Throwable[0]);
        SensorManager sensorManager = this.f305195d;
        if (sensorManager == null) {
            c77523a.m243260b(6, "OrientationSensor", "SensorManager is not available (null)", new Throwable[0]);
            return;
        }
        this.f305196e = sensorManager.getDefaultSensor(9);
        Sensor defaultSensor = this.f305195d.getDefaultSensor(2);
        this.f305197f = defaultSensor;
        if (this.f305196e != null && defaultSensor != null) {
            this.f305201j = null;
            this.f305202k = null;
            HandlerThread handlerThread = new HandlerThread("OrientationSensor Thread");
            this.f305199h = handlerThread;
            handlerThread.start();
            Handler handler = new Handler(this.f305199h.getLooper());
            this.f305200i = handler;
            Sensor sensor = this.f305196e;
            if (sensor != null && !this.f305195d.registerListener(this, sensor, 3, handler)) {
                this.f305196e = null;
                c77523a.m243260b(6, "OrientationSensor", "Failed to register listener for gravity", new Throwable[0]);
            }
            Sensor sensor2 = this.f305197f;
            if (sensor2 != null && !this.f305195d.registerListener(this, sensor2, 3, this.f305200i)) {
                this.f305197f = null;
                c77523a.m243260b(6, "OrientationSensor", "Failed to register listener for magnetometer", new Throwable[0]);
            }
            if (this.f305196e == null || this.f305197f == null) {
                c77523a.m243260b(6, "OrientationSensor", "Failed to register listeners", new Throwable[0]);
                m236394c();
            }
            return;
        }
        c77523a.m243260b(5, "OrientationSensor", "Gravity or Magnetometer is not available", new Throwable[0]);
    }

    /* renamed from: b */
    public final void m236393b(InterfaceC75374k interfaceC75374k) {
        this.f305198g = interfaceC75374k;
    }

    /* renamed from: c */
    public final synchronized void m236394c() {
        try {
            C77523a.f316094b.m243260b(4, "OrientationSensor", "Unregister..", new Throwable[0]);
            SensorManager sensorManager = this.f305195d;
            if (sensorManager == null) {
                return;
            }
            Sensor sensor = this.f305196e;
            if (sensor != null) {
                sensorManager.unregisterListener(this, sensor);
                this.f305196e = null;
            }
            Sensor sensor2 = this.f305197f;
            if (sensor2 != null) {
                this.f305195d.unregisterListener(this, sensor2);
                this.f305197f = null;
            }
            HandlerThread handlerThread = this.f305199h;
            if (handlerThread != null && handlerThread.isAlive()) {
                this.f305199h.quitSafely();
                this.f305199h = null;
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr;
        int type = sensorEvent.sensor.getType();
        if (type == 9) {
            this.f305201j = (float[]) sensorEvent.values.clone();
        } else if (type == 2) {
            this.f305202k = (float[]) sensorEvent.values.clone();
        }
        float[] fArr2 = this.f305201j;
        if (fArr2 == null || (fArr = this.f305202k) == null) {
            return;
        }
        float[] fArr3 = new float[9];
        if (SensorManager.getRotationMatrix(fArr3, null, fArr2, fArr)) {
            SensorManager.getOrientation(fArr3, new float[3]);
            if (this.f305198g != null) {
                C75373j c75373j = new C75373j();
                c75373j.f305194d = System.currentTimeMillis();
                c75373j.f305193c = (float) Math.toDegrees(r7[0]);
                c75373j.f305191a = (float) Math.toDegrees(r7[1]);
                c75373j.f305192b = (float) Math.toDegrees(r7[2]);
                this.f305198g.mo236389a(c75373j);
                this.f305201j = null;
                this.f305202k = null;
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i14) {
    }
}
