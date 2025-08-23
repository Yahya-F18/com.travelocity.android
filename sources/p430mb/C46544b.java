package p430mb;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import p668vb.C77523a;

/* renamed from: mb.b */
/* loaded from: classes12.dex */
public final class C46544b implements SensorEventListener {

    /* renamed from: d */
    public final SensorManager f187017d;

    /* renamed from: e */
    public Sensor f187018e;

    /* renamed from: f */
    public float f187019f;

    /* renamed from: g */
    public int f187020g = 0;

    /* renamed from: h */
    public String f187021h = "";

    public C46544b(Context context) {
        this.f187017d = (SensorManager) context.getSystemService("sensor");
    }

    /* renamed from: a */
    public final void m146650a() {
        C77523a c77523a = C77523a.f316094b;
        c77523a.m243260b(4, "ProximitySensorManager", "Register..", new Throwable[0]);
        SensorManager sensorManager = this.f187017d;
        if (sensorManager == null) {
            c77523a.m243260b(6, "ProximitySensorManager", "SensorManager is not available (null)", new Throwable[0]);
            return;
        }
        Sensor defaultSensor = sensorManager.getDefaultSensor(8);
        this.f187018e = defaultSensor;
        if (defaultSensor != null) {
            this.f187019f = defaultSensor.getMaximumRange();
            this.f187017d.registerListener(this, this.f187018e, 3);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 8) {
            if (this.f187019f == sensorEvent.values[0]) {
                this.f187021h = "false";
            } else {
                this.f187020g++;
                this.f187021h = InterfaceC20301b.a.f69438p;
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i14) {
    }
}
