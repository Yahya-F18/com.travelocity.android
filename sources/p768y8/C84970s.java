package p768y8;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.work.impl.WorkDatabase;
import p731x8.Preference;
import p767y7.InterfaceC84911g;

/* compiled from: PreferenceUtils.java */
/* renamed from: y8.s */
/* loaded from: classes12.dex */
public class C84970s {

    /* renamed from: a */
    public final WorkDatabase f349918a;

    public C84970s(@NonNull WorkDatabase workDatabase) {
        this.f349918a = workDatabase;
    }

    /* renamed from: c */
    public static void m267237c(@NonNull Context context, @NonNull InterfaceC84911g interfaceC84911g) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j14 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j15 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            interfaceC84911g.mo22686o();
            try {
                interfaceC84911g.mo22684e0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j14)});
                interfaceC84911g.mo22684e0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j15)});
                sharedPreferences.edit().clear().apply();
                interfaceC84911g.mo22683d0();
            } finally {
                interfaceC84911g.mo22685h0();
            }
        }
    }

    /* renamed from: a */
    public long m267238a() {
        Long lMo259104b = this.f349918a.mo23437b().mo259104b("last_force_stop_ms");
        if (lMo259104b != null) {
            return lMo259104b.longValue();
        }
        return 0L;
    }

    /* renamed from: b */
    public boolean m267239b() {
        Long lMo259104b = this.f349918a.mo23437b().mo259104b("reschedule_needed");
        return lMo259104b != null && lMo259104b.longValue() == 1;
    }

    /* renamed from: d */
    public void m267240d(long j14) {
        this.f349918a.mo23437b().mo259103a(new Preference("last_force_stop_ms", Long.valueOf(j14)));
    }

    /* renamed from: e */
    public void m267241e(boolean z14) {
        this.f349918a.mo23437b().mo259103a(new Preference("reschedule_needed", z14));
    }
}
