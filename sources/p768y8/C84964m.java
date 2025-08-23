package p768y8;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p731x8.Preference;
import p767y7.InterfaceC84911g;

/* compiled from: IdGenerator.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/work/impl/WorkDatabase;", "", Element.JSON_PROPERTY_KEY, "", "d", "(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)I", "value", "", "e", "(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;I)V", "Landroid/content/Context;", "context", "Ly7/g;", "sqLiteDatabase", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;Ly7/g;)V", "work-runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y8.m */
/* loaded from: classes12.dex */
public final class C84964m {
    /* renamed from: c */
    public static final void m267225c(@NotNull Context context, @NotNull InterfaceC84911g sqLiteDatabase) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences.contains("next_job_scheduler_id") || sharedPreferences.contains("next_job_scheduler_id")) {
            int i14 = sharedPreferences.getInt("next_job_scheduler_id", 0);
            int i15 = sharedPreferences.getInt("next_alarm_manager_id", 0);
            sqLiteDatabase.mo22686o();
            try {
                sqLiteDatabase.mo22684e0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i14)});
                sqLiteDatabase.mo22684e0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i15)});
                sharedPreferences.edit().clear().apply();
                sqLiteDatabase.mo22683d0();
            } finally {
                sqLiteDatabase.mo22685h0();
            }
        }
    }

    /* renamed from: d */
    public static final int m267226d(WorkDatabase workDatabase, String str) {
        Long lMo259104b = workDatabase.mo23437b().mo259104b(str);
        int iLongValue = lMo259104b != null ? (int) lMo259104b.longValue() : 0;
        m267227e(workDatabase, str, iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0);
        return iLongValue;
    }

    /* renamed from: e */
    public static final void m267227e(WorkDatabase workDatabase, String str, int i14) {
        workDatabase.mo23437b().mo259103a(new Preference(str, Long.valueOf(i14)));
    }
}
