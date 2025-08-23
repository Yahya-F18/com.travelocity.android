package p567r8;

import android.database.SQLException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p613t7.AbstractC71851b;
import p767y7.InterfaceC84911g;

/* compiled from: WorkDatabaseMigrations.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lr8/o;", "Lt7/b;", "<init>", "()V", "Ly7/g;", "db", "", "migrate", "(Ly7/g;)V", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: r8.o */
/* loaded from: classes12.dex */
public final class C63845o extends AbstractC71851b {

    /* renamed from: a */
    @NotNull
    public static final C63845o f254576a = new C63845o();

    public C63845o() {
        super(7, 8);
    }

    @Override // p613t7.AbstractC71851b
    public void migrate(@NotNull InterfaceC84911g db4) throws SQLException {
        Intrinsics.checkNotNullParameter(db4, "db");
        db4.mo22679R("\n    CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec`(`period_start_time`)\n    ");
    }
}
