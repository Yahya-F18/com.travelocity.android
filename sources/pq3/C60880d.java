package pq3;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.expedia.bookings.utils.BranchConstants;

/* renamed from: pq3.d */
/* loaded from: classes11.dex */
public class C60880d implements InterfaceC60885i {
    @Override // pq3.InterfaceC60885i
    /* renamed from: a */
    public String mo55076a() {
        return "cebea9";
    }

    @Override // pq3.InterfaceC60885i
    /* renamed from: b */
    public void mo55079b(Context context, C60886j c60886j) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        try {
            c60886j.f242406a.put("BATL", Float.toString(intentRegisterReceiver.getIntExtra(BranchConstants.BRANCH_EVENT_LEVEL, -1) / intentRegisterReceiver.getIntExtra("scale", -1)));
        } catch (NullPointerException unused) {
        }
        int intExtra = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("plugged", -1);
        c60886j.f242406a.put("PLUG", (intExtra == 1 || intExtra == 2) ? "1" : "0");
    }
}
