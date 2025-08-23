package p430mb;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.hardware.SensorManager;
import android.os.Bundle;
import lb.C43352g;
import org.json.JSONObject;
import p637ub.C75366c;
import p637ub.C75372i;
import p668vb.AbstractC77524b;
import p668vb.C77523a;
import sb.AbstractC68138b;

/* renamed from: mb.a */
/* loaded from: classes12.dex */
public final class C46543a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: j */
    public static C46543a f187010j;

    /* renamed from: d */
    public Application f187011d;

    /* renamed from: e */
    public int f187012e = 0;

    /* renamed from: f */
    public boolean f187013f = false;

    /* renamed from: g */
    public C75366c f187014g;

    /* renamed from: h */
    public C75372i f187015h;

    /* renamed from: i */
    public C46544b f187016i;

    /* renamed from: b */
    public static synchronized C46543a m146647b() {
        try {
            if (f187010j == null) {
                f187010j = new C46543a();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f187010j;
    }

    /* renamed from: a */
    public final String m146648a(Context context) {
        Application application = this.f187011d;
        if (application != null) {
            context = application;
        }
        JSONObject jSONObjectM136761a = new C43352g(context).m136761a();
        try {
            C46544b c46544b = this.f187016i;
            if (c46544b != null) {
                C77523a.f316094b.m243260b(4, "ProximitySensorManager", "Unregister..", new Throwable[0]);
                SensorManager sensorManager = c46544b.f187017d;
                if (sensorManager != null && c46544b.f187018e != null) {
                    sensorManager.unregisterListener(c46544b);
                }
                C46544b c46544b2 = this.f187016i;
                jSONObjectM136761a.put("mobile_sdk__biometrics_proximity", c46544b2.f187021h + "," + c46544b2.f187020g);
            }
            C75366c c75366c = this.f187014g;
            if (c75366c != null) {
                C77523a.f316094b.m243260b(4, "MotionManager", "Stop..", new Throwable[0]);
                if (c75366c.f305159a != 1) {
                    c75366c.f305160b.m236388c();
                    c75366c.f305159a = 1;
                }
                jSONObjectM136761a.put("mobile_sdk__biometrics_motion", this.f187014g.m236384a());
            }
            C75372i c75372i = this.f187015h;
            if (c75372i != null) {
                C77523a.f316094b.m243260b(4, "OrientationManager", "Stop..", new Throwable[0]);
                if (c75372i.f305187a != 1) {
                    c75372i.f305188b.m236394c();
                    c75372i.f305187a = 1;
                }
                jSONObjectM136761a.put("mobile_sdk__biometrics_orientation", this.f187015h.m236390a());
            }
            C75366c c75366c2 = this.f187014g;
            if (c75366c2 != null) {
                C77523a.f316094b.m243260b(4, "MotionManager", "Start..", new Throwable[0]);
                if (c75366c2.f305159a == 1) {
                    c75366c2.f305161c.clear();
                    c75366c2.f305160b.m236386a();
                    c75366c2.f305159a = 2;
                }
            }
            C75372i c75372i2 = this.f187015h;
            if (c75372i2 != null) {
                C77523a.f316094b.m243260b(4, "OrientationManager", "Start..", new Throwable[0]);
                if (c75372i2.f305187a == 1) {
                    c75372i2.f305189c.clear();
                    c75372i2.f305188b.m236392a();
                    c75372i2.f305187a = 2;
                }
            }
            String strM213838a = AbstractC68138b.m213838a(AbstractC77524b.f316096a.getString("PLAY_INTEGRITY_CHECK_ID", null));
            if (strM213838a != null) {
                jSONObjectM136761a.put("mobile_sdk__mics_device_check__id", strM213838a);
                jSONObjectM136761a.put("mobile_sdk__mics_app_check__id", strM213838a);
            }
        } catch (Exception e14) {
            e14.printStackTrace();
        }
        return jSONObjectM136761a.toString();
    }

    /* renamed from: c */
    public final void m146649c(Application application) {
        this.f187011d = application;
        this.f187014g = new C75366c(application.getApplicationContext());
        this.f187015h = new C75372i(application.getApplicationContext());
        this.f187016i = new C46544b(application.getApplicationContext());
        this.f187014g.f305162d = true;
        this.f187015h.f305190d = true;
        application.registerActivityLifecycleCallbacks(this);
        C75366c c75366c = this.f187014g;
        c75366c.getClass();
        C77523a c77523a = C77523a.f316094b;
        c77523a.m243260b(4, "MotionManager", "Start..", new Throwable[0]);
        if (c75366c.f305159a == 1) {
            c75366c.f305161c.clear();
            c75366c.f305160b.m236386a();
            c75366c.f305159a = 2;
        }
        C75372i c75372i = this.f187015h;
        c75372i.getClass();
        c77523a.m243260b(4, "OrientationManager", "Start..", new Throwable[0]);
        if (c75372i.f305187a != 1) {
            return;
        }
        c75372i.f305189c.clear();
        c75372i.f305188b.m236392a();
        c75372i.f305187a = 2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        boolean zIsChangingConfigurations = activity.isChangingConfigurations();
        this.f187013f = zIsChangingConfigurations;
        int i14 = this.f187012e - 1;
        this.f187012e = i14;
        if (i14 != 0 || zIsChangingConfigurations) {
            return;
        }
        C75366c c75366c = this.f187014g;
        c75366c.getClass();
        C77523a c77523a = C77523a.f316094b;
        c77523a.m243260b(4, "MotionManager", "Pause..", new Throwable[0]);
        if (c75366c.f305159a == 2) {
            c75366c.f305160b.m236388c();
            c75366c.f305159a = 3;
        }
        C75372i c75372i = this.f187015h;
        c75372i.getClass();
        c77523a.m243260b(4, "OrientationManager", "Pause..", new Throwable[0]);
        if (c75372i.f305187a != 2) {
            return;
        }
        c75372i.f305188b.m236394c();
        c75372i.f305187a = 3;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        int i14 = this.f187012e + 1;
        this.f187012e = i14;
        if (i14 != 1 || this.f187013f) {
            return;
        }
        C75366c c75366c = this.f187014g;
        c75366c.getClass();
        C77523a c77523a = C77523a.f316094b;
        c77523a.m243260b(4, "MotionManager", "Resume..", new Throwable[0]);
        if (c75366c.f305159a == 3) {
            c75366c.f305160b.m236386a();
            c75366c.f305159a = 2;
        }
        C75372i c75372i = this.f187015h;
        c75372i.getClass();
        c77523a.m243260b(4, "OrientationManager", "Resume..", new Throwable[0]);
        if (c75372i.f305187a != 3) {
            return;
        }
        c75372i.f305188b.m236392a();
        c75372i.f305187a = 2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
