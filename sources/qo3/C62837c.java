package qo3;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import ap3.C5067k;
import bp3.C6838a;
import bp3.C6844g;
import bp3.C6847j;
import com.google.firebase.perf.metrics.Trace;
import java.util.WeakHashMap;
import uo3.C76121a;
import vo3.C78150f;

/* compiled from: FragmentStateMonitor.java */
/* renamed from: qo3.c */
/* loaded from: classes10.dex */
public class C62837c extends FragmentManager.AbstractC3984l {

    /* renamed from: n */
    public static final C76121a f250674n = C76121a.m238306e();

    /* renamed from: i */
    public final WeakHashMap<Fragment, Trace> f250675i = new WeakHashMap<>();

    /* renamed from: j */
    public final C6838a f250676j;

    /* renamed from: k */
    public final C5067k f250677k;

    /* renamed from: l */
    public final C62835a f250678l;

    /* renamed from: m */
    public final C62838d f250679m;

    public C62837c(C6838a c6838a, C5067k c5067k, C62835a c62835a, C62838d c62838d) {
        this.f250676j = c6838a;
        this.f250677k = c5067k;
        this.f250678l = c62835a;
        this.f250679m = c62838d;
    }

    /* renamed from: c */
    public String m195706c(Fragment fragment) {
        return "_st_" + fragment.getClass().getSimpleName();
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentPaused(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        super.onFragmentPaused(fragmentManager, fragment);
        C76121a c76121a = f250674n;
        c76121a.m238308b("FragmentMonitor %s.onFragmentPaused ", fragment.getClass().getSimpleName());
        if (!this.f250675i.containsKey(fragment)) {
            c76121a.m238316k("FragmentMonitor: missed a fragment trace from %s", fragment.getClass().getSimpleName());
            return;
        }
        Trace trace = this.f250675i.get(fragment);
        this.f250675i.remove(fragment);
        C6844g<C78150f.a> c6844gM195712f = this.f250679m.m195712f(fragment);
        if (!c6844gM195712f.m29486d()) {
            c76121a.m238316k("onFragmentPaused: recorder failed to trace %s", fragment.getClass().getSimpleName());
        } else {
            C6847j.m29489a(trace, c6844gM195712f.m29485c());
            trace.stop();
        }
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentResumed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        super.onFragmentResumed(fragmentManager, fragment);
        f250674n.m238308b("FragmentMonitor %s.onFragmentResumed", fragment.getClass().getSimpleName());
        Trace trace = new Trace(m195706c(fragment), this.f250677k, this.f250676j, this.f250678l);
        trace.start();
        trace.putAttribute("Parent_fragment", fragment.getParentFragment() == null ? "No parent" : fragment.getParentFragment().getClass().getSimpleName());
        if (fragment.getActivity() != null) {
            trace.putAttribute("Hosting_activity", fragment.getActivity().getClass().getSimpleName());
        }
        this.f250675i.put(fragment, trace);
        this.f250679m.m195710d(fragment);
    }
}
