package com.expedia.mobile.egtnl.bucket.android.p128db;

import android.database.SQLException;
import android.util.Log;
import p613t7.AbstractC71851b;
import p767y7.InterfaceC84911g;

/* loaded from: classes6.dex */
public abstract class EgTnlDatabaseMigration extends AbstractC71851b {
    private static final String TAG = "EgTnlDatabaseMigration";
    private final int from;

    /* renamed from: to */
    private final int f53380to;

    public EgTnlDatabaseMigration(int i14, int i15) {
        super(i14, i15);
        this.from = i14;
        this.f53380to = i15;
    }

    public void executeSqlLines(InterfaceC84911g interfaceC84911g, String[] strArr) {
        for (String str : strArr) {
            String strTrim = str.trim();
            if (!strTrim.isEmpty() && !strTrim.startsWith("--")) {
                try {
                    interfaceC84911g.mo22679R(strTrim);
                } catch (SQLException e14) {
                    Log.w(TAG, "Exception executing this SQL: " + strTrim, e14);
                    throw e14;
                }
            }
        }
    }

    public void logMigrationEnd() {
        Log.i(TAG, "Migration from " + this.from + " to " + this.f53380to + " completed");
    }

    public void logMigrationStart() {
        Log.i(TAG, "Starting migration from " + this.from + " to " + this.f53380to);
    }
}
