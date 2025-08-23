package io.branch.referral;

import android.content.Context;
import androidx.annotation.NonNull;
import io.branch.referral.C35122c;
import org.json.JSONObject;

/* compiled from: TrackingController.java */
/* renamed from: io.branch.referral.o0 */
/* loaded from: classes11.dex */
public class C35149o0 {

    /* renamed from: a */
    public boolean f133854a = true;

    public C35149o0(Context context) {
        m105197g(context);
    }

    /* renamed from: a */
    public static /* synthetic */ void m105191a(C35122c.k kVar, JSONObject jSONObject, C35128f c35128f) {
        if (kVar != null) {
            kVar.m104968a(false, jSONObject, c35128f);
        }
    }

    /* renamed from: d */
    public static boolean m105192d(@NonNull Context context) {
        return C35121b0.m104788z(context).m104848m("bnc_tracking_state");
    }

    /* renamed from: b */
    public void m105193b(Context context, boolean z14, final C35122c.k kVar) {
        boolean z15 = this.f133854a;
        if (z15 == z14) {
            if (kVar != null) {
                kVar.m104968a(z15, C35122c.m104877S().m104917P(), null);
                return;
            }
            return;
        }
        this.f133854a = z14;
        C35121b0.m104788z(context).m104852o0("bnc_tracking_state", Boolean.valueOf(z14));
        if (!z14) {
            m105196f(new C35122c.f(kVar) { // from class: io.branch.referral.n0
                @Override // io.branch.referral.C35122c.f
                /* renamed from: a */
                public final void mo37350a(JSONObject jSONObject, C35128f c35128f) {
                    C35149o0.m105191a(null, jSONObject, c35128f);
                }
            });
            return;
        }
        m105195e(context);
        if (kVar != null) {
            kVar.m104968a(true, null, null);
        }
    }

    /* renamed from: c */
    public boolean m105194c() {
        return this.f133854a;
    }

    /* renamed from: e */
    public final void m105195e(Context context) {
        C35122c.m104877S().m104945r();
        C35121b0 c35121b0M104788z = C35121b0.m104788z(context);
        c35121b0M104788z.m104806I0("bnc_no_value");
        c35121b0M104788z.m104873z0("bnc_no_value");
        c35121b0M104788z.m104790A0("bnc_no_value");
        c35121b0M104788z.m104845k0("bnc_no_value");
        c35121b0M104788z.m104868w0("bnc_no_value");
        c35121b0M104788z.m104847l0("bnc_no_value");
        c35121b0M104788z.m104849m0("bnc_no_value");
        c35121b0M104788z.m104862t0("bnc_no_value");
        c35121b0M104788z.m104864u0("bnc_no_value");
        c35121b0M104788z.m104860s0("bnc_no_value");
        c35121b0M104788z.m104858r0("bnc_no_value");
        c35121b0M104788z.m104808J0("bnc_no_value");
        c35121b0M104788z.m104843j0("bnc_no_value");
        c35121b0M104788z.m104802G0(new JSONObject());
        C35122c.m104877S().m104943q();
    }

    /* renamed from: f */
    public final void m105196f(C35122c.f fVar) {
        C35122c c35122cM104877S = C35122c.m104877S();
        if (c35122cM104877S != null) {
            c35122cM104877S.m104944q0(c35122cM104877S.m104919R(fVar, true), true, false);
        }
    }

    /* renamed from: g */
    public void m105197g(Context context) {
        this.f133854a = C35121b0.m104788z(context).m104848m("bnc_tracking_state");
    }
}
