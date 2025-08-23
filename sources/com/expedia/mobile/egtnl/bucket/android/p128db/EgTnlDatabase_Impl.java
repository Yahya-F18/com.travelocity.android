package com.expedia.mobile.egtnl.bucket.android.p128db;

import android.database.SQLException;
import androidx.annotation.NonNull;
import androidx.room.AbstractC4758x;
import androidx.room.C4736h;
import androidx.room.C4750q;
import androidx.room.C4760z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p613t7.AbstractC71851b;
import p613t7.InterfaceC71850a;
import p665v7.C77326b;
import p665v7.C77329e;
import p767y7.InterfaceC84911g;
import p767y7.InterfaceC84912h;

/* loaded from: classes6.dex */
public final class EgTnlDatabase_Impl extends EgTnlDatabase {
    private volatile EvaluatedExperimentDao _evaluatedExperimentDao;

    @Override // androidx.room.AbstractC4758x
    public void clearAllTables() throws SQLException {
        super.assertNotMainThread();
        InterfaceC84911g writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.mo22679R("DELETE FROM `evaluated_experiment`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.mo22677M0("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.mo22680U0()) {
                writableDatabase.mo22679R("VACUUM");
            }
        }
    }

    @Override // androidx.room.AbstractC4758x
    @NonNull
    public C4750q createInvalidationTracker() {
        return new C4750q(this, new HashMap(0), new HashMap(0), "evaluated_experiment");
    }

    @Override // androidx.room.AbstractC4758x
    @NonNull
    public InterfaceC84912h createOpenHelper(@NonNull C4736h c4736h) {
        return c4736h.sqliteOpenHelperFactory.mo22714a(InterfaceC84912h.b.m267138a(c4736h.context).m267142d(c4736h.name).m267141c(new C4760z(c4736h, new C4760z.b(3) { // from class: com.expedia.mobile.egtnl.bucket.android.db.EgTnlDatabase_Impl.1
            @Override // androidx.room.C4760z.b
            public void createAllTables(@NonNull InterfaceC84911g interfaceC84911g) throws SQLException {
                interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `evaluated_experiment` (`evaluator_name` TEXT NOT NULL, `experiment_id` INTEGER NOT NULL, `multi_experiment_id` INTEGER, `bucket_value` INTEGER NOT NULL, `instance_id` INTEGER NOT NULL, `calculation_type` TEXT, `run_type_id` INTEGER NOT NULL, `entity_type_name` TEXT, `entity_id` TEXT, `time_millis` INTEGER NOT NULL, PRIMARY KEY(`evaluator_name`, `experiment_id`))");
                interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                interfaceC84911g.mo22679R("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '78f93cd885b27ea462f5f241ccf5fb51')");
            }

            @Override // androidx.room.C4760z.b
            public void dropAllTables(@NonNull InterfaceC84911g interfaceC84911g) throws SQLException {
                interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `evaluated_experiment`");
                List list = ((AbstractC4758x) EgTnlDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((AbstractC4758x.b) it.next()).m22809b(interfaceC84911g);
                    }
                }
            }

            @Override // androidx.room.C4760z.b
            public void onCreate(@NonNull InterfaceC84911g interfaceC84911g) {
                List list = ((AbstractC4758x) EgTnlDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((AbstractC4758x.b) it.next()).m22808a(interfaceC84911g);
                    }
                }
            }

            @Override // androidx.room.C4760z.b
            public void onOpen(@NonNull InterfaceC84911g interfaceC84911g) {
                ((AbstractC4758x) EgTnlDatabase_Impl.this).mDatabase = interfaceC84911g;
                EgTnlDatabase_Impl.this.internalInitInvalidationTracker(interfaceC84911g);
                List list = ((AbstractC4758x) EgTnlDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((AbstractC4758x.b) it.next()).mo22810c(interfaceC84911g);
                    }
                }
            }

            @Override // androidx.room.C4760z.b
            public void onPreMigrate(@NonNull InterfaceC84911g interfaceC84911g) throws SQLException {
                C77326b.m242634b(interfaceC84911g);
            }

            @Override // androidx.room.C4760z.b
            @NonNull
            public C4760z.c onValidateSchema(@NonNull InterfaceC84911g interfaceC84911g) {
                HashMap map = new HashMap(10);
                map.put("evaluator_name", new C77329e.a("evaluator_name", "TEXT", true, 1, null, 1));
                map.put("experiment_id", new C77329e.a("experiment_id", "INTEGER", true, 2, null, 1));
                map.put("multi_experiment_id", new C77329e.a("multi_experiment_id", "INTEGER", false, 0, null, 1));
                map.put("bucket_value", new C77329e.a("bucket_value", "INTEGER", true, 0, null, 1));
                map.put("instance_id", new C77329e.a("instance_id", "INTEGER", true, 0, null, 1));
                map.put("calculation_type", new C77329e.a("calculation_type", "TEXT", false, 0, null, 1));
                map.put("run_type_id", new C77329e.a("run_type_id", "INTEGER", true, 0, null, 1));
                map.put("entity_type_name", new C77329e.a("entity_type_name", "TEXT", false, 0, null, 1));
                map.put("entity_id", new C77329e.a("entity_id", "TEXT", false, 0, null, 1));
                map.put("time_millis", new C77329e.a("time_millis", "INTEGER", true, 0, null, 1));
                C77329e c77329e = new C77329e("evaluated_experiment", map, new HashSet(0), new HashSet(0));
                C77329e c77329eM242640a = C77329e.m242640a(interfaceC84911g, "evaluated_experiment");
                if (c77329e.equals(c77329eM242640a)) {
                    return new C4760z.c(true, null);
                }
                return new C4760z.c(false, "evaluated_experiment(com.expedia.mobile.egtnl.bucket.android.db.EvaluatedExperimentDbEntity).\n Expected:\n" + c77329e + "\n Found:\n" + c77329eM242640a);
            }

            @Override // androidx.room.C4760z.b
            public void onPostMigrate(@NonNull InterfaceC84911g interfaceC84911g) {
            }
        }, "78f93cd885b27ea462f5f241ccf5fb51", "557dbd9f3572e90d55fba7203e537f0d")).m267140b());
    }

    @Override // com.expedia.mobile.egtnl.bucket.android.p128db.EgTnlDatabase
    public EvaluatedExperimentDao evaluatedExperimentDao() {
        EvaluatedExperimentDao evaluatedExperimentDao;
        if (this._evaluatedExperimentDao != null) {
            return this._evaluatedExperimentDao;
        }
        synchronized (this) {
            try {
                if (this._evaluatedExperimentDao == null) {
                    this._evaluatedExperimentDao = new EvaluatedExperimentDao_Impl(this);
                }
                evaluatedExperimentDao = this._evaluatedExperimentDao;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return evaluatedExperimentDao;
    }

    @Override // androidx.room.AbstractC4758x
    @NonNull
    public List<AbstractC71851b> getAutoMigrations(@NonNull Map<Class<? extends InterfaceC71850a>, InterfaceC71850a> map) {
        return new ArrayList();
    }

    @Override // androidx.room.AbstractC4758x
    @NonNull
    public Set<Class<? extends InterfaceC71850a>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.AbstractC4758x
    @NonNull
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(EvaluatedExperimentDao.class, EvaluatedExperimentDao_Impl.getRequiredConverters());
        return map;
    }
}
