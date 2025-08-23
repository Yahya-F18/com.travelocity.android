package p423m3;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;

/* compiled from: DifferentialMotionFlingController.java */
/* renamed from: m3.o */
/* loaded from: classes.dex */
public class C46069o {

    /* renamed from: a */
    public final Context f185030a;

    /* renamed from: b */
    public final InterfaceC46073p f185031b;

    /* renamed from: c */
    public final b f185032c;

    /* renamed from: d */
    public final a f185033d;

    /* renamed from: e */
    public VelocityTracker f185034e;

    /* renamed from: f */
    public float f185035f;

    /* renamed from: g */
    public int f185036g;

    /* renamed from: h */
    public int f185037h;

    /* renamed from: i */
    public int f185038i;

    /* renamed from: j */
    public final int[] f185039j;

    /* compiled from: DifferentialMotionFlingController.java */
    /* renamed from: m3.o$a */
    public interface a {
        /* renamed from: a */
        float mo145343a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i14);
    }

    /* compiled from: DifferentialMotionFlingController.java */
    /* renamed from: m3.o$b */
    public interface b {
        /* renamed from: a */
        void mo145327a(Context context, int[] iArr, MotionEvent motionEvent, int i14);
    }

    public C46069o(@NonNull Context context, @NonNull InterfaceC46073p interfaceC46073p) {
        this(context, interfaceC46073p, new b() { // from class: m3.m
            @Override // p423m3.C46069o.b
            /* renamed from: a */
            public final void mo145327a(Context context2, int[] iArr, MotionEvent motionEvent, int i14) {
                C46069o.m145352c(context2, iArr, motionEvent, i14);
            }
        }, new a() { // from class: m3.n
            @Override // p423m3.C46069o.a
            /* renamed from: a */
            public final float mo145343a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i14) {
                return C46069o.m145353f(velocityTracker, motionEvent, i14);
            }
        });
    }

    /* renamed from: c */
    public static void m145352c(Context context, int[] iArr, MotionEvent motionEvent, int i14) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = C46039g1.m145274g(context, viewConfiguration, motionEvent.getDeviceId(), i14, motionEvent.getSource());
        iArr[1] = C46039g1.m145273f(context, viewConfiguration, motionEvent.getDeviceId(), i14, motionEvent.getSource());
    }

    /* renamed from: f */
    public static float m145353f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i14) {
        C46110z0.m145467a(velocityTracker, motionEvent);
        C46110z0.m145468b(velocityTracker, 1000);
        return C46110z0.m145470d(velocityTracker, i14);
    }

    /* renamed from: d */
    public final boolean m145354d(MotionEvent motionEvent, int i14) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f185037h == source && this.f185038i == deviceId && this.f185036g == i14) {
            return false;
        }
        this.f185032c.mo145327a(this.f185030a, this.f185039j, motionEvent, i14);
        this.f185037h = source;
        this.f185038i = deviceId;
        this.f185036g = i14;
        return true;
    }

    /* renamed from: e */
    public final float m145355e(MotionEvent motionEvent, int i14) {
        if (this.f185034e == null) {
            this.f185034e = VelocityTracker.obtain();
        }
        return this.f185033d.mo145343a(this.f185034e, motionEvent, i14);
    }

    /* renamed from: g */
    public void m145356g(@NonNull MotionEvent motionEvent, int i14) {
        boolean zM145354d = m145354d(motionEvent, i14);
        if (this.f185039j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f185034e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f185034e = null;
                return;
            }
            return;
        }
        float fM145355e = m145355e(motionEvent, i14) * this.f185031b.mo16548a();
        float fSignum = Math.signum(fM145355e);
        if (zM145354d || (fSignum != Math.signum(this.f185035f) && fSignum != 0.0f)) {
            this.f185031b.mo16550c();
        }
        float fAbs = Math.abs(fM145355e);
        int[] iArr = this.f185039j;
        if (fAbs < iArr[0]) {
            return;
        }
        float fMax = Math.max(-r6, Math.min(fM145355e, iArr[1]));
        this.f185035f = this.f185031b.mo16549b(fMax) ? fMax : 0.0f;
    }

    public C46069o(Context context, InterfaceC46073p interfaceC46073p, b bVar, a aVar) {
        this.f185036g = -1;
        this.f185037h = -1;
        this.f185038i = -1;
        this.f185039j = new int[]{Integer.MAX_VALUE, 0};
        this.f185030a = context;
        this.f185031b = interfaceC46073p;
        this.f185032c = bVar;
        this.f185033d = aVar;
    }
}
