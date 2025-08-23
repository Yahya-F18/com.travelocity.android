package p567r8;

import android.database.SQLException;
import androidx.annotation.NonNull;
import p613t7.AbstractC71851b;
import p767y7.InterfaceC84911g;

/* compiled from: WorkDatabase_AutoMigration_18_19_Impl.java */
/* renamed from: r8.l0 */
/* loaded from: classes12.dex */
public class C63840l0 extends AbstractC71851b {
    public C63840l0() {
        super(18, 19);
    }

    @Override // p613t7.AbstractC71851b
    public void migrate(@NonNull InterfaceC84911g interfaceC84911g) throws SQLException {
        interfaceC84911g.mo22679R("ALTER TABLE `WorkSpec` ADD COLUMN `stop_reason` INTEGER NOT NULL DEFAULT -256");
    }
}
