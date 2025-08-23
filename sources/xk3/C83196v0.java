package xk3;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;

/* compiled from: SchemaManager.java */
/* renamed from: xk3.v0 */
/* loaded from: classes10.dex */
public final class C83196v0 extends SQLiteOpenHelper {

    /* renamed from: f */
    public static final String f343337f = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")";

    /* renamed from: g */
    public static int f343338g = 7;

    /* renamed from: h */
    public static final a f343339h;

    /* renamed from: i */
    public static final a f343340i;

    /* renamed from: j */
    public static final a f343341j;

    /* renamed from: k */
    public static final a f343342k;

    /* renamed from: l */
    public static final a f343343l;

    /* renamed from: m */
    public static final a f343344m;

    /* renamed from: n */
    public static final a f343345n;

    /* renamed from: o */
    public static final List<a> f343346o;

    /* renamed from: d */
    public final int f343347d;

    /* renamed from: e */
    public boolean f343348e;

    /* compiled from: SchemaManager.java */
    /* renamed from: xk3.v0$a */
    public interface a {
        /* renamed from: a */
        void mo262523a(SQLiteDatabase sQLiteDatabase);
    }

    static {
        a aVar = new a() { // from class: xk3.o0
            @Override // xk3.C83196v0.a
            /* renamed from: a */
            public final void mo262523a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                C83196v0.m262524a(sQLiteDatabase);
            }
        };
        f343339h = aVar;
        a aVar2 = new a() { // from class: xk3.p0
            @Override // xk3.C83196v0.a
            /* renamed from: a */
            public final void mo262523a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                C83196v0.m262529f(sQLiteDatabase);
            }
        };
        f343340i = aVar2;
        a aVar3 = new a() { // from class: xk3.q0
            @Override // xk3.C83196v0.a
            /* renamed from: a */
            public final void mo262523a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
            }
        };
        f343341j = aVar3;
        a aVar4 = new a() { // from class: xk3.r0
            @Override // xk3.C83196v0.a
            /* renamed from: a */
            public final void mo262523a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                C83196v0.m262530g(sQLiteDatabase);
            }
        };
        f343342k = aVar4;
        a aVar5 = new a() { // from class: xk3.s0
            @Override // xk3.C83196v0.a
            /* renamed from: a */
            public final void mo262523a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                C83196v0.m262527d(sQLiteDatabase);
            }
        };
        f343343l = aVar5;
        a aVar6 = new a() { // from class: xk3.t0
            @Override // xk3.C83196v0.a
            /* renamed from: a */
            public final void mo262523a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN product_id INTEGER");
            }
        };
        f343344m = aVar6;
        a aVar7 = new a() { // from class: xk3.u0
            @Override // xk3.C83196v0.a
            /* renamed from: a */
            public final void mo262523a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                C83196v0.m262525b(sQLiteDatabase);
            }
        };
        f343345n = aVar7;
        f343346o = Arrays.asList(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    public C83196v0(Context context, String str, int i14) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i14);
        this.f343348e = false;
        this.f343347d = i14;
    }

    /* renamed from: a */
    public static /* synthetic */ void m262524a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
        sQLiteDatabase.execSQL("CREATE INDEX events_backend_id on events(context_id)");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
    }

    /* renamed from: b */
    public static /* synthetic */ void m262525b(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN pseudonymous_id TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_clear_blob BLOB");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_encrypted_blob BLOB");
    }

    /* renamed from: d */
    public static /* synthetic */ void m262527d(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        sQLiteDatabase.execSQL("CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))");
        sQLiteDatabase.execSQL("CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)");
        sQLiteDatabase.execSQL(f343337f);
    }

    /* renamed from: f */
    public static /* synthetic */ void m262529f(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
    }

    /* renamed from: g */
    public static /* synthetic */ void m262530g(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
    }

    /* renamed from: h */
    public final void m262531h(SQLiteDatabase sQLiteDatabase) {
        if (this.f343348e) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    /* renamed from: l */
    public final void m262532l(SQLiteDatabase sQLiteDatabase, int i14) {
        m262531h(sQLiteDatabase);
        m262533m(sQLiteDatabase, 0, i14);
    }

    /* renamed from: m */
    public final void m262533m(SQLiteDatabase sQLiteDatabase, int i14, int i15) {
        List<a> list = f343346o;
        if (i15 <= list.size()) {
            while (i14 < i15) {
                f343346o.get(i14).mo262523a(sQLiteDatabase);
                i14++;
            }
            return;
        }
        throw new IllegalArgumentException("Migration from " + i14 + " to " + i15 + " was requested, but cannot be performed. Only " + list.size() + " migrations are provided");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f343348e = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        m262532l(sQLiteDatabase, this.f343347d);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i14, int i15) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE events");
        sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        m262532l(sQLiteDatabase, i15);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        m262531h(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i14, int i15) {
        m262531h(sQLiteDatabase);
        m262533m(sQLiteDatabase, i14, i15);
    }
}
