package p567r8;

import android.database.SQLException;
import androidx.annotation.NonNull;
import p613t7.AbstractC71851b;
import p767y7.InterfaceC84911g;

/* compiled from: WorkDatabase_AutoMigration_17_18_Impl.java */
/* renamed from: r8.k0 */
/* loaded from: classes12.dex */
public class C63838k0 extends AbstractC71851b {
    public C63838k0() {
        super(17, 18);
    }

    @Override // p613t7.AbstractC71851b
    public void migrate(@NonNull InterfaceC84911g interfaceC84911g) throws SQLException {
        interfaceC84911g.mo22679R("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807");
        interfaceC84911g.mo22679R("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0");
    }
}
