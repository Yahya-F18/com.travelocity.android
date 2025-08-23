package p567r8;

import android.content.ContentValues;
import android.database.SQLException;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p613t7.InterfaceC71850a;
import p767y7.InterfaceC84911g;

/* compiled from: WorkDatabaseMigrations.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lr8/b;", "Lt7/a;", "<init>", "()V", "Ly7/g;", "db", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly7/g;)V", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r8.b */
/* loaded from: classes12.dex */
public final class C63819b implements InterfaceC71850a {
    @Override // p613t7.InterfaceC71850a
    /* renamed from: a */
    public void mo198567a(@NotNull InterfaceC84911g db4) throws SQLException {
        Intrinsics.checkNotNullParameter(db4, "db");
        db4.mo22679R("UPDATE workspec SET period_count = 1 WHERE last_enqueue_time <> 0 AND interval_duration <> 0");
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("last_enqueue_time", Long.valueOf(System.currentTimeMillis()));
        db4.mo22676I0("WorkSpec", 3, contentValues, "last_enqueue_time = 0 AND interval_duration <> 0 ", new Object[0]);
    }
}
