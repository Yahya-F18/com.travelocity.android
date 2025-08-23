package p567r8;

import android.database.SQLException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p613t7.AbstractC71851b;
import p767y7.InterfaceC84911g;

/* compiled from: WorkDatabaseMigrations.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lr8/i;", "Lt7/b;", "<init>", "()V", "Ly7/g;", "db", "", "migrate", "(Ly7/g;)V", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: r8.i */
/* loaded from: classes12.dex */
public final class C63833i extends AbstractC71851b {

    /* renamed from: a */
    @NotNull
    public static final C63833i f254568a = new C63833i();

    public C63833i() {
        super(15, 16);
    }

    @Override // p613t7.AbstractC71851b
    public void migrate(@NotNull InterfaceC84911g db4) throws SQLException {
        Intrinsics.checkNotNullParameter(db4, "db");
        db4.mo22679R("DELETE FROM SystemIdInfo WHERE work_spec_id IN (SELECT work_spec_id FROM SystemIdInfo LEFT JOIN WorkSpec ON work_spec_id = id WHERE WorkSpec.id IS NULL)");
        db4.mo22679R("ALTER TABLE `WorkSpec` ADD COLUMN `generation` INTEGER NOT NULL DEFAULT 0");
        db4.mo22679R("CREATE TABLE IF NOT EXISTS `_new_SystemIdInfo` (\n            `work_spec_id` TEXT NOT NULL, \n            `generation` INTEGER NOT NULL DEFAULT 0, \n            `system_id` INTEGER NOT NULL, \n            PRIMARY KEY(`work_spec_id`, `generation`), \n            FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) \n                ON UPDATE CASCADE ON DELETE CASCADE )");
        db4.mo22679R("INSERT INTO `_new_SystemIdInfo` (`work_spec_id`,`system_id`) SELECT `work_spec_id`,`system_id` FROM `SystemIdInfo`");
        db4.mo22679R("DROP TABLE `SystemIdInfo`");
        db4.mo22679R("ALTER TABLE `_new_SystemIdInfo` RENAME TO `SystemIdInfo`");
    }
}
