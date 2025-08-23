package qo3;

import android.app.Activity;
import android.util.SparseIntArray;
import androidx.core.app.C3737g;
import androidx.fragment.app.Fragment;
import bp3.C6844g;
import java.util.HashMap;
import java.util.Map;
import uo3.C76121a;
import vo3.C78150f;

/* compiled from: FrameMetricsRecorder.java */
/* renamed from: qo3.d */
/* loaded from: classes10.dex */
public class C62838d {

    /* renamed from: e */
    public static final C76121a f250680e = C76121a.m238306e();

    /* renamed from: a */
    public final Activity f250681a;

    /* renamed from: b */
    public final C3737g f250682b;

    /* renamed from: c */
    public final Map<Fragment, C78150f.a> f250683c;

    /* renamed from: d */
    public boolean f250684d;

    public C62838d(Activity activity) {
        this(activity, new C3737g(), new HashMap());
    }

    /* renamed from: a */
    public static boolean m195707a() {
        return true;
    }

    /* renamed from: b */
    public final C6844g<C78150f.a> m195708b() {
        if (!this.f250684d) {
            f250680e.m238307a("No recording has been started.");
            return C6844g.m29482a();
        }
        SparseIntArray[] sparseIntArrayArrM16248b = this.f250682b.m16248b();
        if (sparseIntArrayArrM16248b == null) {
            f250680e.m238307a("FrameMetricsAggregator.mMetrics is uninitialized.");
            return C6844g.m29482a();
        }
        if (sparseIntArrayArrM16248b[0] != null) {
            return C6844g.m29484e(C78150f.m245491a(sparseIntArrayArrM16248b));
        }
        f250680e.m238307a("FrameMetricsAggregator.mMetrics[TOTAL_INDEX] is uninitialized.");
        return C6844g.m29482a();
    }

    /* renamed from: c */
    public void m195709c() {
        if (this.f250684d) {
            f250680e.m238308b("FrameMetricsAggregator is already recording %s", this.f250681a.getClass().getSimpleName());
        } else {
            this.f250682b.m16247a(this.f250681a);
            this.f250684d = true;
        }
    }

    /* renamed from: d */
    public void m195710d(Fragment fragment) {
        if (!this.f250684d) {
            f250680e.m238307a("Cannot start sub-recording because FrameMetricsAggregator is not recording");
            return;
        }
        if (this.f250683c.containsKey(fragment)) {
            f250680e.m238308b("Cannot start sub-recording because one is already ongoing with the key %s", fragment.getClass().getSimpleName());
            return;
        }
        C6844g<C78150f.a> c6844gM195708b = m195708b();
        if (c6844gM195708b.m29486d()) {
            this.f250683c.put(fragment, c6844gM195708b.m29485c());
        } else {
            f250680e.m238308b("startFragment(%s): snapshot() failed", fragment.getClass().getSimpleName());
        }
    }

    /* renamed from: e */
    public C6844g<C78150f.a> m195711e() {
        if (!this.f250684d) {
            f250680e.m238307a("Cannot stop because no recording was started");
            return C6844g.m29482a();
        }
        if (!this.f250683c.isEmpty()) {
            f250680e.m238307a("Sub-recordings are still ongoing! Sub-recordings should be stopped first before stopping Activity screen trace.");
            this.f250683c.clear();
        }
        C6844g<C78150f.a> c6844gM195708b = m195708b();
        try {
            this.f250682b.m16249c(this.f250681a);
        } catch (IllegalArgumentException | NullPointerException e14) {
            if (e14 instanceof NullPointerException) {
                throw e14;
            }
            f250680e.m238316k("View not hardware accelerated. Unable to collect FrameMetrics. %s", e14.toString());
            c6844gM195708b = C6844g.m29482a();
        }
        this.f250682b.m16250d();
        this.f250684d = false;
        return c6844gM195708b;
    }

    /* renamed from: f */
    public C6844g<C78150f.a> m195712f(Fragment fragment) {
        if (!this.f250684d) {
            f250680e.m238307a("Cannot stop sub-recording because FrameMetricsAggregator is not recording");
            return C6844g.m29482a();
        }
        if (!this.f250683c.containsKey(fragment)) {
            f250680e.m238308b("Sub-recording associated with key %s was not started or does not exist", fragment.getClass().getSimpleName());
            return C6844g.m29482a();
        }
        C78150f.a aVarRemove = this.f250683c.remove(fragment);
        C6844g<C78150f.a> c6844gM195708b = m195708b();
        if (c6844gM195708b.m29486d()) {
            return C6844g.m29484e(c6844gM195708b.m29485c().m245492a(aVarRemove));
        }
        f250680e.m238308b("stopFragment(%s): snapshot() failed", fragment.getClass().getSimpleName());
        return C6844g.m29482a();
    }

    public C62838d(Activity activity, C3737g c3737g, Map<Fragment, C78150f.a> map) {
        this.f250684d = false;
        this.f250681a = activity;
        this.f250682b = c3737g;
        this.f250683c = map;
    }
}
