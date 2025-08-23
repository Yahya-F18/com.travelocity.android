package com.expedia.mobile.egtnl.bucket.android.p128db;

import androidx.annotation.NonNull;
import p767y7.InterfaceC84911g;

/* loaded from: classes6.dex */
public class MigrationFrom2To3 extends EgTnlDatabaseMigration {
    public MigrationFrom2To3() {
        super(2, 3);
    }

    @Override // p613t7.AbstractC71851b
    public void migrate(@NonNull InterfaceC84911g interfaceC84911g) {
        logMigrationStart();
        executeSqlLines(interfaceC84911g, new String[]{"ALTER TABLE evaluated_experiment  ADD COLUMN multi_experiment_id INTEGER"});
        logMigrationEnd();
    }
}
