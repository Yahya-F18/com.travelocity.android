package p637ub;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import p668vb.C77523a;

/* renamed from: ub.f */
/* loaded from: classes12.dex */
public final class C75369f implements SensorEventListener {

    /* renamed from: d */
    public final SensorManager f305173d;

    /* renamed from: e */
    public Sensor f305174e;

    /* renamed from: f */
    public Sensor f305175f;

    /* renamed from: g */
    public Sensor f305176g;

    /* renamed from: h */
    public InterfaceC75368e f305177h = null;

    /* renamed from: i */
    public C75367d f305178i = null;

    /* renamed from: j */
    public boolean f305179j;

    /* renamed from: k */
    public boolean f305180k;

    /* renamed from: l */
    public boolean f305181l;

    /* renamed from: m */
    public HandlerThread f305182m;

    /* renamed from: n */
    public Handler f305183n;

    public C75369f(Context context) {
        this.f305173d = (SensorManager) context.getSystemService("sensor");
    }

    /* renamed from: a */
    public final synchronized void m236386a() {
        C77523a c77523a = C77523a.f316094b;
        c77523a.m243260b(4, "MotionSensor", "Register..", new Throwable[0]);
        SensorManager sensorManager = this.f305173d;
        if (sensorManager == null) {
            c77523a.m243260b(6, "MotionSensor", "SensorManager is not available (null)", new Throwable[0]);
            return;
        }
        boolean z14 = true;
        this.f305174e = sensorManager.getDefaultSensor(1);
        this.f305176g = this.f305173d.getDefaultSensor(10);
        Sensor defaultSensor = this.f305173d.getDefaultSensor(4);
        this.f305175f = defaultSensor;
        this.f305178i = new C75367d();
        this.f305179j = this.f305174e == null;
        this.f305180k = defaultSensor == null;
        if (this.f305176g != null) {
            z14 = false;
        }
        this.f305181l = z14;
        HandlerThread handlerThread = new HandlerThread("MotionSensor Thread");
        this.f305182m = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.f305182m.getLooper());
        this.f305183n = handler;
        Sensor sensor = this.f305174e;
        if (sensor == null) {
            c77523a.m243260b(5, "MotionSensor", "Accelerometer is not available", new Throwable[0]);
        } else if (!this.f305173d.registerListener(this, sensor, 3, handler)) {
            this.f305174e = null;
            c77523a.m243260b(6, "MotionSensor", "Failed to register listener for accelerometer", new Throwable[0]);
        }
        Sensor sensor2 = this.f305176g;
        if (sensor2 == null) {
            c77523a.m243260b(5, "MotionSensor", "Linear accelerometer is not available", new Throwable[0]);
        } else if (!this.f305173d.registerListener(this, sensor2, 3, this.f305183n)) {
            this.f305176g = null;
            c77523a.m243260b(6, "MotionSensor", "Failed to register listener for linear accelerometer", new Throwable[0]);
        }
        Sensor sensor3 = this.f305175f;
        if (sensor3 == null) {
            c77523a.m243260b(5, "MotionSensor", "Gyroscope is not available", new Throwable[0]);
        } else if (!this.f305173d.registerListener(this, sensor3, 3, this.f305183n)) {
            this.f305175f = null;
            c77523a.m243260b(6, "MotionSensor", "Failed to register listener for gyroscope", new Throwable[0]);
        }
    }

    /* renamed from: b */
    public final void m236387b(InterfaceC75368e interfaceC75368e) {
        this.f305177h = interfaceC75368e;
    }

    /* renamed from: c */
    public final synchronized void m236388c() {
        try {
            C77523a.f316094b.m243260b(4, "MotionSensor", "Unregister..", new Throwable[0]);
            SensorManager sensorManager = this.f305173d;
            if (sensorManager == null) {
                return;
            }
            Sensor sensor = this.f305174e;
            if (sensor != null) {
                sensorManager.unregisterListener(this, sensor);
                this.f305174e = null;
            }
            Sensor sensor2 = this.f305176g;
            if (sensor2 != null) {
                this.f305173d.unregisterListener(this, sensor2);
                this.f305176g = null;
            }
            Sensor sensor3 = this.f305175f;
            if (sensor3 != null) {
                this.f305173d.unregisterListener(this, sensor3);
                this.f305175f = null;
            }
            HandlerThread handlerThread = this.f305182m;
            if (handlerThread != null && handlerThread.isAlive()) {
                this.f305182m.quitSafely();
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int type = sensorEvent.sensor.getType();
        if (type == 1) {
            this.f305179j = true;
            C75367d c75367d = this.f305178i;
            float[] fArr = sensorEvent.values;
            c75367d.f305163a = fArr[0];
            c75367d.f305164b = fArr[1];
            c75367d.f305165c = fArr[2];
        } else if (type == 10) {
            this.f305181l = true;
            C75367d c75367d2 = this.f305178i;
            float[] fArr2 = sensorEvent.values;
            c75367d2.f305166d = fArr2[0];
            c75367d2.f305167e = fArr2[1];
            c75367d2.f305168f = fArr2[2];
        } else if (type == 4) {
            this.f305180k = true;
            this.f305178i.f305169g = (float) Math.toDegrees(sensorEvent.values[0]);
            this.f305178i.f305170h = (float) Math.toDegrees(sensorEvent.values[1]);
            this.f305178i.f305171i = (float) Math.toDegrees(sensorEvent.values[2]);
        }
        if (this.f305179j && this.f305180k && this.f305181l && this.f305177h != null) {
            this.f305178i.f305172j = System.currentTimeMillis();
            this.f305177h.mo236383a(this.f305178i);
            this.f305178i = new C75367d();
            this.f305179j = this.f305174e == null;
            this.f305180k = this.f305175f == null;
            this.f305181l = this.f305176g == null;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i14) {
    }
}
