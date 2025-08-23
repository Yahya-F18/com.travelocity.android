package io.branch.referral;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import io.branch.referral.C35122c;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;

/* compiled from: BranchActivityLifecycleObserver.java */
/* renamed from: io.branch.referral.d */
/* loaded from: classes11.dex */
public class C35124d implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d */
    public int f133735d = 0;

    /* renamed from: e */
    public Set<String> f133736e = new HashSet();

    /* renamed from: a */
    public boolean m104978a() {
        C35122c c35122cM104877S = C35122c.m104877S();
        if (c35122cM104877S == null || c35122cM104877S.m104915N() == null) {
            return false;
        }
        return this.f133736e.contains(c35122cM104877S.m104915N().toString());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, Bundle bundle) {
        C35134i.m105076l("onActivityCreated, activity = " + activity);
        C35122c c35122cM104877S = C35122c.m104877S();
        if (c35122cM104877S == null) {
            return;
        }
        c35122cM104877S.m104956z0(C35122c.h.PENDING);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
        C35134i.m105076l("onActivityDestroyed, activity = " + activity);
        C35122c c35122cM104877S = C35122c.m104877S();
        if (c35122cM104877S == null) {
            return;
        }
        if (c35122cM104877S.m104915N() == activity) {
            c35122cM104877S.f133707m.clear();
        }
        this.f133736e.remove(activity.toString());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
        C35134i.m105076l("onActivityPaused, activity = " + activity);
        C35122c c35122cM104877S = C35122c.m104877S();
        if (c35122cM104877S == null) {
            return;
        }
        c35122cM104877S.m104923Z();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) throws JSONException {
        C35134i.m105076l("onActivityResumed, activity = " + activity);
        C35122c c35122cM104877S = C35122c.m104877S();
        if (c35122cM104877S == null) {
            return;
        }
        if (!C35122c.m104890j()) {
            c35122cM104877S.m104938n0(activity);
        }
        if (c35122cM104877S.m104918Q() == C35122c.j.UNINITIALISED && !C35122c.f133678A) {
            if (C35122c.m104878V() == null) {
                C35134i.m105076l("initializing session on user's behalf (onActivityResumed called but SESSION_STATE = UNINITIALISED)");
                C35122c.m104894s0(activity).m104963c(true).m104962b();
            } else {
                C35134i.m105076l("onActivityResumed called and SESSION_STATE = UNINITIALISED, however this is a " + C35122c.m104878V() + " plugin, so we are NOT initializing session on user's behalf");
            }
        }
        this.f133736e.add(activity.toString());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
        C35134i.m105076l("onActivityStarted, activity = " + activity);
        C35122c c35122cM104877S = C35122c.m104877S();
        if (c35122cM104877S == null) {
            return;
        }
        c35122cM104877S.f133707m = new WeakReference<>(activity);
        c35122cM104877S.m104956z0(C35122c.h.PENDING);
        this.f133735d++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
        C35134i.m105076l("onActivityStopped, activity = " + activity);
        C35122c c35122cM104877S = C35122c.m104877S();
        if (c35122cM104877S == null) {
            return;
        }
        int i14 = this.f133735d - 1;
        this.f133735d = i14;
        if (i14 < 1) {
            c35122cM104877S.m104955y0(false);
            c35122cM104877S.m104947s();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }
}
