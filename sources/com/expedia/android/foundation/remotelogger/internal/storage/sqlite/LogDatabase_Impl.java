package com.expedia.android.foundation.remotelogger.internal.storage.sqlite;

import android.database.SQLException;
import androidx.annotation.NonNull;
import androidx.room.AbstractC4758x;
import androidx.room.C4736h;
import androidx.room.C4750q;
import androidx.room.C4760z;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p613t7.AbstractC71851b;
import p613t7.InterfaceC71850a;
import p665v7.C77326b;
import p665v7.C77329e;
import p767y7.InterfaceC84911g;
import p767y7.InterfaceC84912h;

/* loaded from: classes3.dex */
public final class LogDatabase_Impl extends LogDatabase {
    private volatile LogDao _logDao;

    @Override // androidx.room.AbstractC4758x
    public void clearAllTables() throws SQLException {
        super.assertNotMainThread();
        InterfaceC84911g writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.mo22679R("DELETE FROM `Log`");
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
    public C4750q createInvalidationTracker() {
        return new C4750q(this, new HashMap(0), new HashMap(0), "Log");
    }

    @Override // androidx.room.AbstractC4758x
    public InterfaceC84912h createOpenHelper(C4736h c4736h) {
        return c4736h.sqliteOpenHelperFactory.mo22714a(InterfaceC84912h.b.m267138a(c4736h.context).m267142d(c4736h.name).m267141c(new C4760z(c4736h, new C4760z.b(1) { // from class: com.expedia.android.foundation.remotelogger.internal.storage.sqlite.LogDatabase_Impl.1
            @Override // androidx.room.C4760z.b
            public void createAllTables(InterfaceC84911g interfaceC84911g) throws SQLException {
                interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `Log` (`schemaVersion` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `data` TEXT NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)");
                interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                interfaceC84911g.mo22679R("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f831b876faf2d574e6447bd49fbb4a7a')");
            }

            @Override // androidx.room.C4760z.b
            public void dropAllTables(InterfaceC84911g interfaceC84911g) throws SQLException {
                interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `Log`");
                if (((AbstractC4758x) LogDatabase_Impl.this).mCallbacks != null) {
                    int size = ((AbstractC4758x) LogDatabase_Impl.this).mCallbacks.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        ((AbstractC4758x.b) ((AbstractC4758x) LogDatabase_Impl.this).mCallbacks.get(i14)).m22809b(interfaceC84911g);
                    }
                }
            }

            @Override // androidx.room.C4760z.b
            public void onCreate(InterfaceC84911g interfaceC84911g) {
                if (((AbstractC4758x) LogDatabase_Impl.this).mCallbacks != null) {
                    int size = ((AbstractC4758x) LogDatabase_Impl.this).mCallbacks.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        ((AbstractC4758x.b) ((AbstractC4758x) LogDatabase_Impl.this).mCallbacks.get(i14)).m22808a(interfaceC84911g);
                    }
                }
            }

            @Override // androidx.room.C4760z.b
            public void onOpen(InterfaceC84911g interfaceC84911g) {
                ((AbstractC4758x) LogDatabase_Impl.this).mDatabase = interfaceC84911g;
                LogDatabase_Impl.this.internalInitInvalidationTracker(interfaceC84911g);
                if (((AbstractC4758x) LogDatabase_Impl.this).mCallbacks != null) {
                    int size = ((AbstractC4758x) LogDatabase_Impl.this).mCallbacks.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        ((AbstractC4758x.b) ((AbstractC4758x) LogDatabase_Impl.this).mCallbacks.get(i14)).mo22810c(interfaceC84911g);
                    }
                }
            }

            @Override // androidx.room.C4760z.b
            public void onPreMigrate(InterfaceC84911g interfaceC84911g) throws SQLException {
                C77326b.m242634b(interfaceC84911g);
            }

            @Override // androidx.room.C4760z.b
            public C4760z.c onValidateSchema(InterfaceC84911g interfaceC84911g) {
                HashMap map = new HashMap(4);
                map.put("schemaVersion", new C77329e.a("schemaVersion", "INTEGER", true, 0, null, 1));
                map.put("timestamp", new C77329e.a("timestamp", "INTEGER", true, 0, null, 1));
                map.put("data", new C77329e.a("data", "TEXT", true, 0, null, 1));
                map.put("id", new C77329e.a("id", "INTEGER", true, 1, null, 1));
                C77329e c77329e = new C77329e("Log", map, new HashSet(0), new HashSet(0));
                C77329e c77329eM242640a = C77329e.m242640a(interfaceC84911g, "Log");
                if (c77329e.equals(c77329eM242640a)) {
                    return new C4760z.c(true, null);
                }
                return new C4760z.c(false, "Log(com.expedia.android.foundation.remotelogger.internal.storage.sqlite.entity.Log).\n Expected:\n" + c77329e + "\n Found:\n" + c77329eM242640a);
            }

            @Override // androidx.room.C4760z.b
            public void onPostMigrate(InterfaceC84911g interfaceC84911g) {
            }
        }, "f831b876faf2d574e6447bd49fbb4a7a", "e87382fe5fa6eca5ce525309e4340b1b")).m267140b());
    }

    @Override // androidx.room.AbstractC4758x
    public List<AbstractC71851b> getAutoMigrations(@NonNull Map<Class<? extends InterfaceC71850a>, InterfaceC71850a> map) {
        return Arrays.asList(new AbstractC71851b[0]);
    }

    @Override // androidx.room.AbstractC4758x
    public Set<Class<? extends InterfaceC71850a>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.AbstractC4758x
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(LogDao.class, LogDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // com.expedia.android.foundation.remotelogger.internal.storage.sqlite.LogDatabase
    public LogDao logDao() {
        LogDao logDao;
        if (this._logDao != null) {
            return this._logDao;
        }
        synchronized (this) {
            try {
                if (this._logDao == null) {
                    this._logDao = new LogDao_Impl(this);
                }
                logDao = this._logDao;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return logDao;
    }
}
