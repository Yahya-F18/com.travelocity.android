package p567r8;

import android.database.SQLException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p613t7.AbstractC71851b;
import p767y7.InterfaceC84911g;

/* compiled from: WorkDatabaseMigrations.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lr8/k;", "Lt7/b;", "<init>", "()V", "Ly7/g;", "db", "", "migrate", "(Ly7/g;)V", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: r8.k */
/* loaded from: classes12.dex */
public final class C63837k extends AbstractC71851b {

    /* renamed from: a */
    @NotNull
    public static final C63837k f254571a = new C63837k();

    public C63837k() {
        super(1, 2);
    }

    @Override // p613t7.AbstractC71851b
    public void migrate(@NotNull InterfaceC84911g db4) throws SQLException {
        Intrinsics.checkNotNullParameter(db4, "db");
        db4.mo22679R("\n    CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id`\n    INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
        db4.mo22679R("\n    INSERT INTO SystemIdInfo(work_spec_id, system_id)\n    SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo\n    ");
        db4.mo22679R("DROP TABLE IF EXISTS alarmInfo");
        db4.mo22679R("\n                INSERT OR IGNORE INTO worktag(tag, work_spec_id)\n                SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec\n                ");
    }
}
