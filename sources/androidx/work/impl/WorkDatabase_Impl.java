package androidx.work.impl;

import android.database.SQLException;
import androidx.annotation.NonNull;
import androidx.room.AbstractC4758x;
import androidx.room.C4736h;
import androidx.room.C4750q;
import androidx.room.C4760z;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p567r8.C63832h0;
import p567r8.C63834i0;
import p567r8.C63836j0;
import p567r8.C63838k0;
import p567r8.C63840l0;
import p567r8.C63842m0;
import p613t7.AbstractC71851b;
import p613t7.InterfaceC71850a;
import p665v7.C77326b;
import p665v7.C77329e;
import p731x8.C81794a0;
import p731x8.C81797c;
import p731x8.C81800f;
import p731x8.C81802h;
import p731x8.C81805k;
import p731x8.C81810p;
import p731x8.C81813s;
import p731x8.C81817w;
import p731x8.InterfaceC81795b;
import p731x8.InterfaceC81799e;
import p731x8.InterfaceC81801g;
import p731x8.InterfaceC81804j;
import p731x8.InterfaceC81809o;
import p731x8.InterfaceC81812r;
import p731x8.InterfaceC81816v;
import p731x8.InterfaceC81820z;
import p767y7.InterfaceC84911g;
import p767y7.InterfaceC84912h;

/* loaded from: classes12.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* renamed from: b */
    public volatile InterfaceC81816v f26902b;

    /* renamed from: c */
    public volatile InterfaceC81795b f26903c;

    /* renamed from: d */
    public volatile InterfaceC81820z f26904d;

    /* renamed from: e */
    public volatile InterfaceC81804j f26905e;

    /* renamed from: f */
    public volatile InterfaceC81809o f26906f;

    /* renamed from: g */
    public volatile InterfaceC81812r f26907g;

    /* renamed from: h */
    public volatile InterfaceC81799e f26908h;

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: a */
    public InterfaceC81795b mo23436a() {
        InterfaceC81795b interfaceC81795b;
        if (this.f26903c != null) {
            return this.f26903c;
        }
        synchronized (this) {
            try {
                if (this.f26903c == null) {
                    this.f26903c = new C81797c(this);
                }
                interfaceC81795b = this.f26903c;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return interfaceC81795b;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: b */
    public InterfaceC81799e mo23437b() {
        InterfaceC81799e interfaceC81799e;
        if (this.f26908h != null) {
            return this.f26908h;
        }
        synchronized (this) {
            try {
                if (this.f26908h == null) {
                    this.f26908h = new C81800f(this);
                }
                interfaceC81799e = this.f26908h;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return interfaceC81799e;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: c */
    public InterfaceC81804j mo23438c() {
        InterfaceC81804j interfaceC81804j;
        if (this.f26905e != null) {
            return this.f26905e;
        }
        synchronized (this) {
            try {
                if (this.f26905e == null) {
                    this.f26905e = new C81805k(this);
                }
                interfaceC81804j = this.f26905e;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return interfaceC81804j;
    }

    @Override // androidx.room.AbstractC4758x
    public void clearAllTables() throws SQLException {
        super.assertNotMainThread();
        InterfaceC84911g writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.mo22679R("PRAGMA defer_foreign_keys = TRUE");
            writableDatabase.mo22679R("DELETE FROM `Dependency`");
            writableDatabase.mo22679R("DELETE FROM `WorkSpec`");
            writableDatabase.mo22679R("DELETE FROM `WorkTag`");
            writableDatabase.mo22679R("DELETE FROM `SystemIdInfo`");
            writableDatabase.mo22679R("DELETE FROM `WorkName`");
            writableDatabase.mo22679R("DELETE FROM `WorkProgress`");
            writableDatabase.mo22679R("DELETE FROM `Preference`");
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
        return new C4750q(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.AbstractC4758x
    public InterfaceC84912h createOpenHelper(C4736h c4736h) {
        return c4736h.sqliteOpenHelperFactory.mo22714a(InterfaceC84912h.b.m267138a(c4736h.context).m267142d(c4736h.name).m267141c(new C4760z(c4736h, new C4909a(20), "7d73d21f1bd82c9e5268b6dcf9fde2cb", "3071c8717539de5d5353f4c8cd59a032")).m267140b());
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: d */
    public InterfaceC81809o mo23439d() {
        InterfaceC81809o interfaceC81809o;
        if (this.f26906f != null) {
            return this.f26906f;
        }
        synchronized (this) {
            try {
                if (this.f26906f == null) {
                    this.f26906f = new C81810p(this);
                }
                interfaceC81809o = this.f26906f;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return interfaceC81809o;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: e */
    public InterfaceC81812r mo23440e() {
        InterfaceC81812r interfaceC81812r;
        if (this.f26907g != null) {
            return this.f26907g;
        }
        synchronized (this) {
            try {
                if (this.f26907g == null) {
                    this.f26907g = new C81813s(this);
                }
                interfaceC81812r = this.f26907g;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return interfaceC81812r;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: f */
    public InterfaceC81816v mo23441f() {
        InterfaceC81816v interfaceC81816v;
        if (this.f26902b != null) {
            return this.f26902b;
        }
        synchronized (this) {
            try {
                if (this.f26902b == null) {
                    this.f26902b = new C81817w(this);
                }
                interfaceC81816v = this.f26902b;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return interfaceC81816v;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: g */
    public InterfaceC81820z mo23442g() {
        InterfaceC81820z interfaceC81820z;
        if (this.f26904d != null) {
            return this.f26904d;
        }
        synchronized (this) {
            try {
                if (this.f26904d == null) {
                    this.f26904d = new C81794a0(this);
                }
                interfaceC81820z = this.f26904d;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return interfaceC81820z;
    }

    @Override // androidx.room.AbstractC4758x
    public List<AbstractC71851b> getAutoMigrations(@NonNull Map<Class<? extends InterfaceC71850a>, InterfaceC71850a> map) {
        return Arrays.asList(new C63832h0(), new C63834i0(), new C63836j0(), new C63838k0(), new C63840l0(), new C63842m0());
    }

    @Override // androidx.room.AbstractC4758x
    public Set<Class<? extends InterfaceC71850a>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.AbstractC4758x
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC81816v.class, C81817w.m259193I());
        map.put(InterfaceC81795b.class, C81797c.m259099e());
        map.put(InterfaceC81820z.class, C81794a0.m259079f());
        map.put(InterfaceC81804j.class, C81805k.m259120j());
        map.put(InterfaceC81809o.class, C81810p.m259129c());
        map.put(InterfaceC81812r.class, C81813s.m259135c());
        map.put(InterfaceC81799e.class, C81800f.m259105c());
        map.put(InterfaceC81801g.class, C81802h.m259107a());
        return map;
    }

    /* renamed from: androidx.work.impl.WorkDatabase_Impl$a */
    public class C4909a extends C4760z.b {
        public C4909a(int i14) {
            super(i14);
        }

        @Override // androidx.room.C4760z.b
        public void createAllTables(InterfaceC84911g interfaceC84911g) throws SQLException {
            interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC84911g.mo22679R("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            interfaceC84911g.mo22679R("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
            interfaceC84911g.mo22679R("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            interfaceC84911g.mo22679R("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
            interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC84911g.mo22679R("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC84911g.mo22679R("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            interfaceC84911g.mo22679R("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
        }

        @Override // androidx.room.C4760z.b
        public void dropAllTables(InterfaceC84911g interfaceC84911g) throws SQLException {
            interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `Dependency`");
            interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `WorkSpec`");
            interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `WorkTag`");
            interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `SystemIdInfo`");
            interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `WorkName`");
            interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `WorkProgress`");
            interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `Preference`");
            if (((AbstractC4758x) WorkDatabase_Impl.this).mCallbacks != null) {
                int size = ((AbstractC4758x) WorkDatabase_Impl.this).mCallbacks.size();
                for (int i14 = 0; i14 < size; i14++) {
                    ((AbstractC4758x.b) ((AbstractC4758x) WorkDatabase_Impl.this).mCallbacks.get(i14)).m22809b(interfaceC84911g);
                }
            }
        }

        @Override // androidx.room.C4760z.b
        public void onCreate(InterfaceC84911g interfaceC84911g) {
            if (((AbstractC4758x) WorkDatabase_Impl.this).mCallbacks != null) {
                int size = ((AbstractC4758x) WorkDatabase_Impl.this).mCallbacks.size();
                for (int i14 = 0; i14 < size; i14++) {
                    ((AbstractC4758x.b) ((AbstractC4758x) WorkDatabase_Impl.this).mCallbacks.get(i14)).m22808a(interfaceC84911g);
                }
            }
        }

        @Override // androidx.room.C4760z.b
        public void onOpen(InterfaceC84911g interfaceC84911g) throws SQLException {
            ((AbstractC4758x) WorkDatabase_Impl.this).mDatabase = interfaceC84911g;
            interfaceC84911g.mo22679R("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.internalInitInvalidationTracker(interfaceC84911g);
            if (((AbstractC4758x) WorkDatabase_Impl.this).mCallbacks != null) {
                int size = ((AbstractC4758x) WorkDatabase_Impl.this).mCallbacks.size();
                for (int i14 = 0; i14 < size; i14++) {
                    ((AbstractC4758x.b) ((AbstractC4758x) WorkDatabase_Impl.this).mCallbacks.get(i14)).mo22810c(interfaceC84911g);
                }
            }
        }

        @Override // androidx.room.C4760z.b
        public void onPreMigrate(InterfaceC84911g interfaceC84911g) throws SQLException {
            C77326b.m242634b(interfaceC84911g);
        }

        @Override // androidx.room.C4760z.b
        public C4760z.c onValidateSchema(InterfaceC84911g interfaceC84911g) {
            HashMap map = new HashMap(2);
            map.put("work_spec_id", new C77329e.a("work_spec_id", "TEXT", true, 1, null, 1));
            map.put("prerequisite_id", new C77329e.a("prerequisite_id", "TEXT", true, 2, null, 1));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new C77329e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            hashSet.add(new C77329e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new C77329e.e("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            hashSet2.add(new C77329e.e("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
            C77329e c77329e = new C77329e("Dependency", map, hashSet, hashSet2);
            C77329e c77329eM242640a = C77329e.m242640a(interfaceC84911g, "Dependency");
            if (!c77329e.equals(c77329eM242640a)) {
                return new C4760z.c(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + c77329e + "\n Found:\n" + c77329eM242640a);
            }
            HashMap map2 = new HashMap(30);
            map2.put("id", new C77329e.a("id", "TEXT", true, 1, null, 1));
            map2.put("state", new C77329e.a("state", "INTEGER", true, 0, null, 1));
            map2.put("worker_class_name", new C77329e.a("worker_class_name", "TEXT", true, 0, null, 1));
            map2.put("input_merger_class_name", new C77329e.a("input_merger_class_name", "TEXT", true, 0, null, 1));
            map2.put("input", new C77329e.a("input", "BLOB", true, 0, null, 1));
            map2.put("output", new C77329e.a("output", "BLOB", true, 0, null, 1));
            map2.put("initial_delay", new C77329e.a("initial_delay", "INTEGER", true, 0, null, 1));
            map2.put("interval_duration", new C77329e.a("interval_duration", "INTEGER", true, 0, null, 1));
            map2.put("flex_duration", new C77329e.a("flex_duration", "INTEGER", true, 0, null, 1));
            map2.put("run_attempt_count", new C77329e.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            map2.put("backoff_policy", new C77329e.a("backoff_policy", "INTEGER", true, 0, null, 1));
            map2.put("backoff_delay_duration", new C77329e.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            map2.put("last_enqueue_time", new C77329e.a("last_enqueue_time", "INTEGER", true, 0, "-1", 1));
            map2.put("minimum_retention_duration", new C77329e.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            map2.put("schedule_requested_at", new C77329e.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            map2.put("run_in_foreground", new C77329e.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            map2.put("out_of_quota_policy", new C77329e.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            map2.put("period_count", new C77329e.a("period_count", "INTEGER", true, 0, "0", 1));
            map2.put("generation", new C77329e.a("generation", "INTEGER", true, 0, "0", 1));
            map2.put("next_schedule_time_override", new C77329e.a("next_schedule_time_override", "INTEGER", true, 0, "9223372036854775807", 1));
            map2.put("next_schedule_time_override_generation", new C77329e.a("next_schedule_time_override_generation", "INTEGER", true, 0, "0", 1));
            map2.put("stop_reason", new C77329e.a("stop_reason", "INTEGER", true, 0, "-256", 1));
            map2.put("required_network_type", new C77329e.a("required_network_type", "INTEGER", true, 0, null, 1));
            map2.put("requires_charging", new C77329e.a("requires_charging", "INTEGER", true, 0, null, 1));
            map2.put("requires_device_idle", new C77329e.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            map2.put("requires_battery_not_low", new C77329e.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            map2.put("requires_storage_not_low", new C77329e.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            map2.put("trigger_content_update_delay", new C77329e.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            map2.put("trigger_max_content_delay", new C77329e.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            map2.put("content_uri_triggers", new C77329e.a("content_uri_triggers", "BLOB", true, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new C77329e.e("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
            hashSet4.add(new C77329e.e("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
            C77329e c77329e2 = new C77329e("WorkSpec", map2, hashSet3, hashSet4);
            C77329e c77329eM242640a2 = C77329e.m242640a(interfaceC84911g, "WorkSpec");
            if (!c77329e2.equals(c77329eM242640a2)) {
                return new C4760z.c(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + c77329e2 + "\n Found:\n" + c77329eM242640a2);
            }
            HashMap map3 = new HashMap(2);
            map3.put("tag", new C77329e.a("tag", "TEXT", true, 1, null, 1));
            map3.put("work_spec_id", new C77329e.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new C77329e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new C77329e.e("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            C77329e c77329e3 = new C77329e("WorkTag", map3, hashSet5, hashSet6);
            C77329e c77329eM242640a3 = C77329e.m242640a(interfaceC84911g, "WorkTag");
            if (!c77329e3.equals(c77329eM242640a3)) {
                return new C4760z.c(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + c77329e3 + "\n Found:\n" + c77329eM242640a3);
            }
            HashMap map4 = new HashMap(3);
            map4.put("work_spec_id", new C77329e.a("work_spec_id", "TEXT", true, 1, null, 1));
            map4.put("generation", new C77329e.a("generation", "INTEGER", true, 2, "0", 1));
            map4.put("system_id", new C77329e.a("system_id", "INTEGER", true, 0, null, 1));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new C77329e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            C77329e c77329e4 = new C77329e("SystemIdInfo", map4, hashSet7, new HashSet(0));
            C77329e c77329eM242640a4 = C77329e.m242640a(interfaceC84911g, "SystemIdInfo");
            if (!c77329e4.equals(c77329eM242640a4)) {
                return new C4760z.c(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + c77329e4 + "\n Found:\n" + c77329eM242640a4);
            }
            HashMap map5 = new HashMap(2);
            map5.put("name", new C77329e.a("name", "TEXT", true, 1, null, 1));
            map5.put("work_spec_id", new C77329e.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new C77329e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new C77329e.e("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            C77329e c77329e5 = new C77329e("WorkName", map5, hashSet8, hashSet9);
            C77329e c77329eM242640a5 = C77329e.m242640a(interfaceC84911g, "WorkName");
            if (!c77329e5.equals(c77329eM242640a5)) {
                return new C4760z.c(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + c77329e5 + "\n Found:\n" + c77329eM242640a5);
            }
            HashMap map6 = new HashMap(2);
            map6.put("work_spec_id", new C77329e.a("work_spec_id", "TEXT", true, 1, null, 1));
            map6.put("progress", new C77329e.a("progress", "BLOB", true, 0, null, 1));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new C77329e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            C77329e c77329e6 = new C77329e("WorkProgress", map6, hashSet10, new HashSet(0));
            C77329e c77329eM242640a6 = C77329e.m242640a(interfaceC84911g, "WorkProgress");
            if (!c77329e6.equals(c77329eM242640a6)) {
                return new C4760z.c(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + c77329e6 + "\n Found:\n" + c77329eM242640a6);
            }
            HashMap map7 = new HashMap(2);
            map7.put(Element.JSON_PROPERTY_KEY, new C77329e.a(Element.JSON_PROPERTY_KEY, "TEXT", true, 1, null, 1));
            map7.put("long_value", new C77329e.a("long_value", "INTEGER", false, 0, null, 1));
            C77329e c77329e7 = new C77329e("Preference", map7, new HashSet(0), new HashSet(0));
            C77329e c77329eM242640a7 = C77329e.m242640a(interfaceC84911g, "Preference");
            if (c77329e7.equals(c77329eM242640a7)) {
                return new C4760z.c(true, null);
            }
            return new C4760z.c(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + c77329e7 + "\n Found:\n" + c77329eM242640a7);
        }

        @Override // androidx.room.C4760z.b
        public void onPostMigrate(InterfaceC84911g interfaceC84911g) {
        }
    }
}
