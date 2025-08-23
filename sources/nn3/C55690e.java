package nn3;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.expedia.bookings.utils.BranchConstants;
import kn3.C40948g;

/* compiled from: BatteryState.java */
/* renamed from: nn3.e */
/* loaded from: classes10.dex */
public class C55690e {

    /* renamed from: a */
    public final Float f220742a;

    /* renamed from: b */
    public final boolean f220743b;

    public C55690e(Float f14, boolean z14) {
        this.f220743b = z14;
        this.f220742a = f14;
    }

    /* renamed from: a */
    public static C55690e m173693a(Context context) {
        boolean zM173695e = false;
        Float fM173694d = null;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                zM173695e = m173695e(intentRegisterReceiver);
                fM173694d = m173694d(intentRegisterReceiver);
            }
        } catch (IllegalStateException e14) {
            C40948g.m122788f().m122793e("An error occurred getting battery state.", e14);
        }
        return new C55690e(fM173694d, zM173695e);
    }

    /* renamed from: d */
    public static Float m173694d(Intent intent) {
        int intExtra = intent.getIntExtra(BranchConstants.BRANCH_EVENT_LEVEL, -1);
        int intExtra2 = intent.getIntExtra("scale", -1);
        if (intExtra == -1 || intExtra2 == -1) {
            return null;
        }
        return Float.valueOf(intExtra / intExtra2);
    }

    /* renamed from: e */
    public static boolean m173695e(Intent intent) {
        int intExtra = intent.getIntExtra("status", -1);
        if (intExtra == -1) {
            return false;
        }
        return intExtra == 2 || intExtra == 5;
    }

    /* renamed from: b */
    public Float m173696b() {
        return this.f220742a;
    }

    /* renamed from: c */
    public int m173697c() {
        Float f14;
        if (!this.f220743b || (f14 = this.f220742a) == null) {
            return 1;
        }
        return ((double) f14.floatValue()) < 0.99d ? 2 : 3;
    }
}
