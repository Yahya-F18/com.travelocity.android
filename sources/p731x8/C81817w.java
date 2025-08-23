package p731x8;

import android.database.Cursor;
import androidx.room.AbstractC4737h0;
import androidx.room.AbstractC4740j;
import androidx.room.AbstractC4742k;
import androidx.room.AbstractC4758x;
import androidx.room.C4723a0;
import androidx.view.AbstractC4088e0;
import androidx.work.C4898e;
import androidx.work.C4902g;
import androidx.work.C4903g0;
import androidx.work.EnumC4890a;
import androidx.work.EnumC4891a0;
import androidx.work.EnumC4958w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import p665v7.C77325a;
import p665v7.C77326b;
import p665v7.C77328d;
import p731x8.C81815u;
import p767y7.InterfaceC84915k;

/* compiled from: WorkSpecDao_Impl.java */
/* renamed from: x8.w */
/* loaded from: classes12.dex */
public final class C81817w implements InterfaceC81816v {

    /* renamed from: a */
    public final AbstractC4758x f338339a;

    /* renamed from: b */
    public final AbstractC4742k<C81815u> f338340b;

    /* renamed from: c */
    public final AbstractC4740j<C81815u> f338341c;

    /* renamed from: d */
    public final AbstractC4737h0 f338342d;

    /* renamed from: e */
    public final AbstractC4737h0 f338343e;

    /* renamed from: f */
    public final AbstractC4737h0 f338344f;

    /* renamed from: g */
    public final AbstractC4737h0 f338345g;

    /* renamed from: h */
    public final AbstractC4737h0 f338346h;

    /* renamed from: i */
    public final AbstractC4737h0 f338347i;

    /* renamed from: j */
    public final AbstractC4737h0 f338348j;

    /* renamed from: k */
    public final AbstractC4737h0 f338349k;

    /* renamed from: l */
    public final AbstractC4737h0 f338350l;

    /* renamed from: m */
    public final AbstractC4737h0 f338351m;

    /* renamed from: n */
    public final AbstractC4737h0 f338352n;

    /* renamed from: o */
    public final AbstractC4737h0 f338353o;

    /* renamed from: p */
    public final AbstractC4737h0 f338354p;

    /* renamed from: q */
    public final AbstractC4737h0 f338355q;

    /* renamed from: r */
    public final AbstractC4737h0 f338356r;

    /* compiled from: WorkSpecDao_Impl.java */
    /* renamed from: x8.w$a */
    public class a extends AbstractC4737h0 {
        public a(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* renamed from: x8.w$b */
    public class b extends AbstractC4737h0 {
        public b(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "UPDATE workspec SET next_schedule_time_override=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* renamed from: x8.w$c */
    public class c extends AbstractC4737h0 {
        public c(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* renamed from: x8.w$d */
    public class d extends AbstractC4737h0 {
        public d(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* renamed from: x8.w$e */
    public class e extends AbstractC4737h0 {
        public e(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* renamed from: x8.w$f */
    public class f extends AbstractC4737h0 {
        public f(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* renamed from: x8.w$g */
    public class g extends AbstractC4737h0 {
        public g(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "UPDATE workspec SET generation=generation+1 WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* renamed from: x8.w$h */
    public class h extends AbstractC4737h0 {
        public h(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "UPDATE workspec SET stop_reason=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* renamed from: x8.w$i */
    public class i implements Callable<List<C81815u.WorkInfoPojo>> {

        /* renamed from: d */
        public final /* synthetic */ C4723a0 f338365d;

        public i(C4723a0 c4723a0) {
            this.f338365d = c4723a0;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C81815u.WorkInfoPojo> call() throws Exception {
            C81817w.this.f338339a.beginTransaction();
            try {
                Cursor cursorM242635c = C77326b.m242635c(C81817w.this.f338339a, this.f338365d, true, null);
                try {
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    while (cursorM242635c.moveToNext()) {
                        String string = cursorM242635c.getString(0);
                        if (((ArrayList) map.get(string)) == null) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorM242635c.getString(0);
                        if (((ArrayList) map2.get(string2)) == null) {
                            map2.put(string2, new ArrayList());
                        }
                    }
                    cursorM242635c.moveToPosition(-1);
                    C81817w.this.m259195E(map);
                    C81817w.this.m259194D(map2);
                    ArrayList arrayList = new ArrayList(cursorM242635c.getCount());
                    while (cursorM242635c.moveToNext()) {
                        String string3 = cursorM242635c.isNull(0) ? null : cursorM242635c.getString(0);
                        C4903g0.c cVarM259094f = C81796b0.m259094f(cursorM242635c.getInt(1));
                        C4902g c4902gM23390g = C4902g.m23390g(cursorM242635c.isNull(2) ? null : cursorM242635c.getBlob(2));
                        int i14 = cursorM242635c.getInt(3);
                        int i15 = cursorM242635c.getInt(4);
                        long j14 = cursorM242635c.getLong(13);
                        long j15 = cursorM242635c.getLong(14);
                        long j16 = cursorM242635c.getLong(15);
                        EnumC4890a enumC4890aM259091c = C81796b0.m259091c(cursorM242635c.getInt(16));
                        long j17 = cursorM242635c.getLong(17);
                        long j18 = cursorM242635c.getLong(18);
                        int i16 = cursorM242635c.getInt(19);
                        long j19 = cursorM242635c.getLong(20);
                        int i17 = cursorM242635c.getInt(21);
                        C4898e c4898e = new C4898e(C81796b0.m259092d(cursorM242635c.getInt(5)), cursorM242635c.getInt(6) != 0, cursorM242635c.getInt(7) != 0, cursorM242635c.getInt(8) != 0, cursorM242635c.getInt(9) != 0, cursorM242635c.getLong(10), cursorM242635c.getLong(11), C81796b0.m259090b(cursorM242635c.isNull(12) ? null : cursorM242635c.getBlob(12)));
                        ArrayList arrayList2 = (ArrayList) map.get(cursorM242635c.getString(0));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = (ArrayList) map2.get(cursorM242635c.getString(0));
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        arrayList.add(new C81815u.WorkInfoPojo(string3, cVarM259094f, c4902gM23390g, j14, j15, j16, c4898e, i14, enumC4890aM259091c, j17, j18, i16, i15, j19, i17, arrayList2, arrayList3));
                    }
                    C81817w.this.f338339a.setTransactionSuccessful();
                    cursorM242635c.close();
                    return arrayList;
                } catch (Throwable th4) {
                    cursorM242635c.close();
                    throw th4;
                }
            } finally {
                C81817w.this.f338339a.endTransaction();
            }
        }

        public void finalize() {
            this.f338365d.release();
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* renamed from: x8.w$j */
    public class j extends AbstractC4742k<C81815u> {
        public j(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4742k
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(InterfaceC84915k interfaceC84915k, C81815u c81815u) throws Throwable {
            String str = c81815u.id;
            if (str == null) {
                interfaceC84915k.mo22650L(1);
            } else {
                interfaceC84915k.mo22656i(1, str);
            }
            C81796b0 c81796b0 = C81796b0.f338255a;
            interfaceC84915k.mo22648G(2, C81796b0.m259098j(c81815u.state));
            String str2 = c81815u.workerClassName;
            if (str2 == null) {
                interfaceC84915k.mo22650L(3);
            } else {
                interfaceC84915k.mo22656i(3, str2);
            }
            String str3 = c81815u.inputMergerClassName;
            if (str3 == null) {
                interfaceC84915k.mo22650L(4);
            } else {
                interfaceC84915k.mo22656i(4, str3);
            }
            byte[] bArrM23391l = C4902g.m23391l(c81815u.input);
            if (bArrM23391l == null) {
                interfaceC84915k.mo22650L(5);
            } else {
                interfaceC84915k.mo22649H(5, bArrM23391l);
            }
            byte[] bArrM23391l2 = C4902g.m23391l(c81815u.output);
            if (bArrM23391l2 == null) {
                interfaceC84915k.mo22650L(6);
            } else {
                interfaceC84915k.mo22649H(6, bArrM23391l2);
            }
            interfaceC84915k.mo22648G(7, c81815u.initialDelay);
            interfaceC84915k.mo22648G(8, c81815u.intervalDuration);
            interfaceC84915k.mo22648G(9, c81815u.flexDuration);
            interfaceC84915k.mo22648G(10, c81815u.runAttemptCount);
            interfaceC84915k.mo22648G(11, C81796b0.m259089a(c81815u.backoffPolicy));
            interfaceC84915k.mo22648G(12, c81815u.backoffDelayDuration);
            interfaceC84915k.mo22648G(13, c81815u.lastEnqueueTime);
            interfaceC84915k.mo22648G(14, c81815u.minimumRetentionDuration);
            interfaceC84915k.mo22648G(15, c81815u.scheduleRequestedAt);
            interfaceC84915k.mo22648G(16, c81815u.expedited ? 1L : 0L);
            interfaceC84915k.mo22648G(17, C81796b0.m259096h(c81815u.outOfQuotaPolicy));
            interfaceC84915k.mo22648G(18, c81815u.getPeriodCount());
            interfaceC84915k.mo22648G(19, c81815u.getGeneration());
            interfaceC84915k.mo22648G(20, c81815u.getNextScheduleTimeOverride());
            interfaceC84915k.mo22648G(21, c81815u.getNextScheduleTimeOverrideGeneration());
            interfaceC84915k.mo22648G(22, c81815u.getStopReason());
            C4898e c4898e = c81815u.constraints;
            if (c4898e == null) {
                interfaceC84915k.mo22650L(23);
                interfaceC84915k.mo22650L(24);
                interfaceC84915k.mo22650L(25);
                interfaceC84915k.mo22650L(26);
                interfaceC84915k.mo22650L(27);
                interfaceC84915k.mo22650L(28);
                interfaceC84915k.mo22650L(29);
                interfaceC84915k.mo22650L(30);
                return;
            }
            interfaceC84915k.mo22648G(23, C81796b0.m259095g(c4898e.getRequiredNetworkType()));
            interfaceC84915k.mo22648G(24, c4898e.getRequiresCharging() ? 1L : 0L);
            interfaceC84915k.mo22648G(25, c4898e.getRequiresDeviceIdle() ? 1L : 0L);
            interfaceC84915k.mo22648G(26, c4898e.getRequiresBatteryNotLow() ? 1L : 0L);
            interfaceC84915k.mo22648G(27, c4898e.getRequiresStorageNotLow() ? 1L : 0L);
            interfaceC84915k.mo22648G(28, c4898e.getContentTriggerUpdateDelayMillis());
            interfaceC84915k.mo22648G(29, c4898e.getContentTriggerMaxDelayMillis());
            byte[] bArrM259097i = C81796b0.m259097i(c4898e.m23370c());
            if (bArrM259097i == null) {
                interfaceC84915k.mo22650L(30);
            } else {
                interfaceC84915k.mo22649H(30, bArrM259097i);
            }
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* renamed from: x8.w$k */
    public class k extends AbstractC4740j<C81815u> {
        public k(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4740j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(InterfaceC84915k interfaceC84915k, C81815u c81815u) throws Throwable {
            String str = c81815u.id;
            if (str == null) {
                interfaceC84915k.mo22650L(1);
            } else {
                interfaceC84915k.mo22656i(1, str);
            }
            C81796b0 c81796b0 = C81796b0.f338255a;
            interfaceC84915k.mo22648G(2, C81796b0.m259098j(c81815u.state));
            String str2 = c81815u.workerClassName;
            if (str2 == null) {
                interfaceC84915k.mo22650L(3);
            } else {
                interfaceC84915k.mo22656i(3, str2);
            }
            String str3 = c81815u.inputMergerClassName;
            if (str3 == null) {
                interfaceC84915k.mo22650L(4);
            } else {
                interfaceC84915k.mo22656i(4, str3);
            }
            byte[] bArrM23391l = C4902g.m23391l(c81815u.input);
            if (bArrM23391l == null) {
                interfaceC84915k.mo22650L(5);
            } else {
                interfaceC84915k.mo22649H(5, bArrM23391l);
            }
            byte[] bArrM23391l2 = C4902g.m23391l(c81815u.output);
            if (bArrM23391l2 == null) {
                interfaceC84915k.mo22650L(6);
            } else {
                interfaceC84915k.mo22649H(6, bArrM23391l2);
            }
            interfaceC84915k.mo22648G(7, c81815u.initialDelay);
            interfaceC84915k.mo22648G(8, c81815u.intervalDuration);
            interfaceC84915k.mo22648G(9, c81815u.flexDuration);
            interfaceC84915k.mo22648G(10, c81815u.runAttemptCount);
            interfaceC84915k.mo22648G(11, C81796b0.m259089a(c81815u.backoffPolicy));
            interfaceC84915k.mo22648G(12, c81815u.backoffDelayDuration);
            interfaceC84915k.mo22648G(13, c81815u.lastEnqueueTime);
            interfaceC84915k.mo22648G(14, c81815u.minimumRetentionDuration);
            interfaceC84915k.mo22648G(15, c81815u.scheduleRequestedAt);
            interfaceC84915k.mo22648G(16, c81815u.expedited ? 1L : 0L);
            interfaceC84915k.mo22648G(17, C81796b0.m259096h(c81815u.outOfQuotaPolicy));
            interfaceC84915k.mo22648G(18, c81815u.getPeriodCount());
            interfaceC84915k.mo22648G(19, c81815u.getGeneration());
            interfaceC84915k.mo22648G(20, c81815u.getNextScheduleTimeOverride());
            interfaceC84915k.mo22648G(21, c81815u.getNextScheduleTimeOverrideGeneration());
            interfaceC84915k.mo22648G(22, c81815u.getStopReason());
            C4898e c4898e = c81815u.constraints;
            if (c4898e != null) {
                interfaceC84915k.mo22648G(23, C81796b0.m259095g(c4898e.getRequiredNetworkType()));
                interfaceC84915k.mo22648G(24, c4898e.getRequiresCharging() ? 1L : 0L);
                interfaceC84915k.mo22648G(25, c4898e.getRequiresDeviceIdle() ? 1L : 0L);
                interfaceC84915k.mo22648G(26, c4898e.getRequiresBatteryNotLow() ? 1L : 0L);
                interfaceC84915k.mo22648G(27, c4898e.getRequiresStorageNotLow() ? 1L : 0L);
                interfaceC84915k.mo22648G(28, c4898e.getContentTriggerUpdateDelayMillis());
                interfaceC84915k.mo22648G(29, c4898e.getContentTriggerMaxDelayMillis());
                byte[] bArrM259097i = C81796b0.m259097i(c4898e.m23370c());
                if (bArrM259097i == null) {
                    interfaceC84915k.mo22650L(30);
                } else {
                    interfaceC84915k.mo22649H(30, bArrM259097i);
                }
            } else {
                interfaceC84915k.mo22650L(23);
                interfaceC84915k.mo22650L(24);
                interfaceC84915k.mo22650L(25);
                interfaceC84915k.mo22650L(26);
                interfaceC84915k.mo22650L(27);
                interfaceC84915k.mo22650L(28);
                interfaceC84915k.mo22650L(29);
                interfaceC84915k.mo22650L(30);
            }
            String str4 = c81815u.id;
            if (str4 == null) {
                interfaceC84915k.mo22650L(31);
            } else {
                interfaceC84915k.mo22656i(31, str4);
            }
        }

        @Override // androidx.room.AbstractC4740j, androidx.room.AbstractC4737h0
        public String createQuery() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`required_network_type` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* renamed from: x8.w$l */
    public class l extends AbstractC4737h0 {
        public l(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* renamed from: x8.w$m */
    public class m extends AbstractC4737h0 {
        public m(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "UPDATE workspec SET state=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* renamed from: x8.w$n */
    public class n extends AbstractC4737h0 {
        public n(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* renamed from: x8.w$o */
    public class o extends AbstractC4737h0 {
        public o(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* renamed from: x8.w$p */
    public class p extends AbstractC4737h0 {
        public p(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* renamed from: x8.w$q */
    public class q extends AbstractC4737h0 {
        public q(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* renamed from: x8.w$r */
    public class r extends AbstractC4737h0 {
        public r(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    public C81817w(AbstractC4758x abstractC4758x) {
        this.f338339a = abstractC4758x;
        this.f338340b = new j(abstractC4758x);
        this.f338341c = new k(abstractC4758x);
        this.f338342d = new l(abstractC4758x);
        this.f338343e = new m(abstractC4758x);
        this.f338344f = new n(abstractC4758x);
        this.f338345g = new o(abstractC4758x);
        this.f338346h = new p(abstractC4758x);
        this.f338347i = new q(abstractC4758x);
        this.f338348j = new r(abstractC4758x);
        this.f338349k = new a(abstractC4758x);
        this.f338350l = new b(abstractC4758x);
        this.f338351m = new c(abstractC4758x);
        this.f338352n = new d(abstractC4758x);
        this.f338353o = new e(abstractC4758x);
        this.f338354p = new f(abstractC4758x);
        this.f338355q = new g(abstractC4758x);
        this.f338356r = new h(abstractC4758x);
    }

    /* renamed from: I */
    public static List<Class<?>> m259193I() {
        return Collections.EMPTY_LIST;
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: A */
    public List<C81815u> mo259161A() throws Throwable {
        C4723a0 c4723a0;
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM workspec WHERE state=1", 0);
        this.f338339a.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.f338339a, c4723a0M22647b, false, null);
        try {
            int iM242632d = C77325a.m242632d(cursorM242635c, "id");
            int iM242632d2 = C77325a.m242632d(cursorM242635c, "state");
            int iM242632d3 = C77325a.m242632d(cursorM242635c, "worker_class_name");
            int iM242632d4 = C77325a.m242632d(cursorM242635c, "input_merger_class_name");
            int iM242632d5 = C77325a.m242632d(cursorM242635c, "input");
            int iM242632d6 = C77325a.m242632d(cursorM242635c, "output");
            int iM242632d7 = C77325a.m242632d(cursorM242635c, "initial_delay");
            int iM242632d8 = C77325a.m242632d(cursorM242635c, "interval_duration");
            int iM242632d9 = C77325a.m242632d(cursorM242635c, "flex_duration");
            int iM242632d10 = C77325a.m242632d(cursorM242635c, "run_attempt_count");
            int iM242632d11 = C77325a.m242632d(cursorM242635c, "backoff_policy");
            int iM242632d12 = C77325a.m242632d(cursorM242635c, "backoff_delay_duration");
            int iM242632d13 = C77325a.m242632d(cursorM242635c, "last_enqueue_time");
            int iM242632d14 = C77325a.m242632d(cursorM242635c, "minimum_retention_duration");
            c4723a0 = c4723a0M22647b;
            try {
                int iM242632d15 = C77325a.m242632d(cursorM242635c, "schedule_requested_at");
                int iM242632d16 = C77325a.m242632d(cursorM242635c, "run_in_foreground");
                int iM242632d17 = C77325a.m242632d(cursorM242635c, "out_of_quota_policy");
                int iM242632d18 = C77325a.m242632d(cursorM242635c, "period_count");
                int iM242632d19 = C77325a.m242632d(cursorM242635c, "generation");
                int iM242632d20 = C77325a.m242632d(cursorM242635c, "next_schedule_time_override");
                int iM242632d21 = C77325a.m242632d(cursorM242635c, "next_schedule_time_override_generation");
                int iM242632d22 = C77325a.m242632d(cursorM242635c, "stop_reason");
                int iM242632d23 = C77325a.m242632d(cursorM242635c, "required_network_type");
                int iM242632d24 = C77325a.m242632d(cursorM242635c, "requires_charging");
                int iM242632d25 = C77325a.m242632d(cursorM242635c, "requires_device_idle");
                int iM242632d26 = C77325a.m242632d(cursorM242635c, "requires_battery_not_low");
                int iM242632d27 = C77325a.m242632d(cursorM242635c, "requires_storage_not_low");
                int iM242632d28 = C77325a.m242632d(cursorM242635c, "trigger_content_update_delay");
                int iM242632d29 = C77325a.m242632d(cursorM242635c, "trigger_max_content_delay");
                int iM242632d30 = C77325a.m242632d(cursorM242635c, "content_uri_triggers");
                int i14 = iM242632d14;
                ArrayList arrayList = new ArrayList(cursorM242635c.getCount());
                while (cursorM242635c.moveToNext()) {
                    String string = cursorM242635c.isNull(iM242632d) ? null : cursorM242635c.getString(iM242632d);
                    C4903g0.c cVarM259094f = C81796b0.m259094f(cursorM242635c.getInt(iM242632d2));
                    String string2 = cursorM242635c.isNull(iM242632d3) ? null : cursorM242635c.getString(iM242632d3);
                    String string3 = cursorM242635c.isNull(iM242632d4) ? null : cursorM242635c.getString(iM242632d4);
                    C4902g c4902gM23390g = C4902g.m23390g(cursorM242635c.isNull(iM242632d5) ? null : cursorM242635c.getBlob(iM242632d5));
                    C4902g c4902gM23390g2 = C4902g.m23390g(cursorM242635c.isNull(iM242632d6) ? null : cursorM242635c.getBlob(iM242632d6));
                    long j14 = cursorM242635c.getLong(iM242632d7);
                    long j15 = cursorM242635c.getLong(iM242632d8);
                    long j16 = cursorM242635c.getLong(iM242632d9);
                    int i15 = cursorM242635c.getInt(iM242632d10);
                    EnumC4890a enumC4890aM259091c = C81796b0.m259091c(cursorM242635c.getInt(iM242632d11));
                    long j17 = cursorM242635c.getLong(iM242632d12);
                    long j18 = cursorM242635c.getLong(iM242632d13);
                    int i16 = i14;
                    long j19 = cursorM242635c.getLong(i16);
                    int i17 = iM242632d;
                    int i18 = iM242632d15;
                    long j24 = cursorM242635c.getLong(i18);
                    iM242632d15 = i18;
                    int i19 = iM242632d16;
                    boolean z14 = cursorM242635c.getInt(i19) != 0;
                    iM242632d16 = i19;
                    int i24 = iM242632d17;
                    EnumC4891a0 enumC4891a0M259093e = C81796b0.m259093e(cursorM242635c.getInt(i24));
                    iM242632d17 = i24;
                    int i25 = iM242632d18;
                    int i26 = cursorM242635c.getInt(i25);
                    iM242632d18 = i25;
                    int i27 = iM242632d19;
                    int i28 = cursorM242635c.getInt(i27);
                    iM242632d19 = i27;
                    int i29 = iM242632d20;
                    long j25 = cursorM242635c.getLong(i29);
                    iM242632d20 = i29;
                    int i34 = iM242632d21;
                    int i35 = cursorM242635c.getInt(i34);
                    iM242632d21 = i34;
                    int i36 = iM242632d22;
                    int i37 = cursorM242635c.getInt(i36);
                    iM242632d22 = i36;
                    int i38 = iM242632d23;
                    EnumC4958w enumC4958wM259092d = C81796b0.m259092d(cursorM242635c.getInt(i38));
                    iM242632d23 = i38;
                    int i39 = iM242632d24;
                    boolean z15 = cursorM242635c.getInt(i39) != 0;
                    iM242632d24 = i39;
                    int i44 = iM242632d25;
                    boolean z16 = cursorM242635c.getInt(i44) != 0;
                    iM242632d25 = i44;
                    int i45 = iM242632d26;
                    boolean z17 = cursorM242635c.getInt(i45) != 0;
                    iM242632d26 = i45;
                    int i46 = iM242632d27;
                    boolean z18 = cursorM242635c.getInt(i46) != 0;
                    iM242632d27 = i46;
                    int i47 = iM242632d28;
                    long j26 = cursorM242635c.getLong(i47);
                    iM242632d28 = i47;
                    int i48 = iM242632d29;
                    long j27 = cursorM242635c.getLong(i48);
                    iM242632d29 = i48;
                    int i49 = iM242632d30;
                    iM242632d30 = i49;
                    arrayList.add(new C81815u(string, cVarM259094f, string2, string3, c4902gM23390g, c4902gM23390g2, j14, j15, j16, new C4898e(enumC4958wM259092d, z15, z16, z17, z18, j26, j27, C81796b0.m259090b(cursorM242635c.isNull(i49) ? null : cursorM242635c.getBlob(i49))), i15, enumC4890aM259091c, j17, j18, j19, j24, z14, enumC4891a0M259093e, i26, i28, j25, i35, i37));
                    iM242632d = i17;
                    i14 = i16;
                }
                cursorM242635c.close();
                c4723a0.release();
                return arrayList;
            } catch (Throwable th4) {
                th = th4;
                cursorM242635c.close();
                c4723a0.release();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            c4723a0 = c4723a0M22647b;
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: B */
    public void mo259162B(C81815u c81815u) {
        this.f338339a.assertNotSuspendingTransaction();
        this.f338339a.beginTransaction();
        try {
            this.f338341c.handle(c81815u);
            this.f338339a.setTransactionSuccessful();
        } finally {
            this.f338339a.endTransaction();
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: C */
    public int mo259163C(String str) {
        this.f338339a.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.f338348j.acquire();
        if (str == null) {
            interfaceC84915kAcquire.mo22650L(1);
        } else {
            interfaceC84915kAcquire.mo22656i(1, str);
        }
        this.f338339a.beginTransaction();
        try {
            int iMo22702q = interfaceC84915kAcquire.mo22702q();
            this.f338339a.setTransactionSuccessful();
            return iMo22702q;
        } finally {
            this.f338339a.endTransaction();
            this.f338348j.release(interfaceC84915kAcquire);
        }
    }

    /* renamed from: D */
    public final void m259194D(HashMap<String, ArrayList<C4902g>> map) {
        int i14;
        Set<String> setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            HashMap<String, ArrayList<C4902g>> map2 = new HashMap<>(AbstractC4758x.MAX_BIND_PARAMETER_CNT);
            loop0: while (true) {
                i14 = 0;
                for (String str : setKeySet) {
                    map2.put(str, map.get(str));
                    i14++;
                    if (i14 == 999) {
                        break;
                    }
                }
                m259194D(map2);
                map2 = new HashMap<>(AbstractC4758x.MAX_BIND_PARAMETER_CNT);
            }
            if (i14 > 0) {
                m259194D(map2);
                return;
            }
            return;
        }
        StringBuilder sbM242639b = C77328d.m242639b();
        sbM242639b.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        C77328d.m242638a(sbM242639b, size);
        sbM242639b.append(")");
        C4723a0 c4723a0M22647b = C4723a0.m22647b(sbM242639b.toString(), size);
        int i15 = 1;
        for (String str2 : setKeySet) {
            if (str2 == null) {
                c4723a0M22647b.mo22650L(i15);
            } else {
                c4723a0M22647b.mo22656i(i15, str2);
            }
            i15++;
        }
        Cursor cursorM242635c = C77326b.m242635c(this.f338339a, c4723a0M22647b, false, null);
        try {
            int iM242631c = C77325a.m242631c(cursorM242635c, "work_spec_id");
            if (iM242631c == -1) {
                return;
            }
            while (cursorM242635c.moveToNext()) {
                ArrayList<C4902g> arrayList = map.get(cursorM242635c.getString(iM242631c));
                if (arrayList != null) {
                    arrayList.add(C4902g.m23390g(cursorM242635c.isNull(0) ? null : cursorM242635c.getBlob(0)));
                }
            }
        } finally {
            cursorM242635c.close();
        }
    }

    /* renamed from: E */
    public final void m259195E(HashMap<String, ArrayList<String>> map) {
        int i14;
        Set<String> setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            HashMap<String, ArrayList<String>> map2 = new HashMap<>(AbstractC4758x.MAX_BIND_PARAMETER_CNT);
            loop0: while (true) {
                i14 = 0;
                for (String str : setKeySet) {
                    map2.put(str, map.get(str));
                    i14++;
                    if (i14 == 999) {
                        break;
                    }
                }
                m259195E(map2);
                map2 = new HashMap<>(AbstractC4758x.MAX_BIND_PARAMETER_CNT);
            }
            if (i14 > 0) {
                m259195E(map2);
                return;
            }
            return;
        }
        StringBuilder sbM242639b = C77328d.m242639b();
        sbM242639b.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        C77328d.m242638a(sbM242639b, size);
        sbM242639b.append(")");
        C4723a0 c4723a0M22647b = C4723a0.m22647b(sbM242639b.toString(), size);
        int i15 = 1;
        for (String str2 : setKeySet) {
            if (str2 == null) {
                c4723a0M22647b.mo22650L(i15);
            } else {
                c4723a0M22647b.mo22656i(i15, str2);
            }
            i15++;
        }
        Cursor cursorM242635c = C77326b.m242635c(this.f338339a, c4723a0M22647b, false, null);
        try {
            int iM242631c = C77325a.m242631c(cursorM242635c, "work_spec_id");
            if (iM242631c == -1) {
                return;
            }
            while (cursorM242635c.moveToNext()) {
                ArrayList<String> arrayList = map.get(cursorM242635c.getString(iM242631c));
                if (arrayList != null) {
                    arrayList.add(cursorM242635c.isNull(0) ? null : cursorM242635c.getString(0));
                }
            }
        } finally {
            cursorM242635c.close();
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: a */
    public void mo259164a(String str, int i14) {
        this.f338339a.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.f338356r.acquire();
        interfaceC84915kAcquire.mo22648G(1, i14);
        if (str == null) {
            interfaceC84915kAcquire.mo22650L(2);
        } else {
            interfaceC84915kAcquire.mo22656i(2, str);
        }
        this.f338339a.beginTransaction();
        try {
            interfaceC84915kAcquire.mo22702q();
            this.f338339a.setTransactionSuccessful();
        } finally {
            this.f338339a.endTransaction();
            this.f338356r.release(interfaceC84915kAcquire);
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: b */
    public List<String> mo259165b(String str) {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            c4723a0M22647b.mo22650L(1);
        } else {
            c4723a0M22647b.mo22656i(1, str);
        }
        this.f338339a.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.f338339a, c4723a0M22647b, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM242635c.getCount());
            while (cursorM242635c.moveToNext()) {
                arrayList.add(cursorM242635c.isNull(0) ? null : cursorM242635c.getString(0));
            }
            return arrayList;
        } finally {
            cursorM242635c.close();
            c4723a0M22647b.release();
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: c */
    public C4903g0.c mo259166c(String str) {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            c4723a0M22647b.mo22650L(1);
        } else {
            c4723a0M22647b.mo22656i(1, str);
        }
        this.f338339a.assertNotSuspendingTransaction();
        C4903g0.c cVarM259094f = null;
        Cursor cursorM242635c = C77326b.m242635c(this.f338339a, c4723a0M22647b, false, null);
        try {
            if (cursorM242635c.moveToFirst()) {
                Integer numValueOf = cursorM242635c.isNull(0) ? null : Integer.valueOf(cursorM242635c.getInt(0));
                if (numValueOf != null) {
                    C81796b0 c81796b0 = C81796b0.f338255a;
                    cVarM259094f = C81796b0.m259094f(numValueOf.intValue());
                }
            }
            return cVarM259094f;
        } finally {
            cursorM242635c.close();
            c4723a0M22647b.release();
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: d */
    public int mo259167d(String str) {
        this.f338339a.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.f338344f.acquire();
        if (str == null) {
            interfaceC84915kAcquire.mo22650L(1);
        } else {
            interfaceC84915kAcquire.mo22656i(1, str);
        }
        this.f338339a.beginTransaction();
        try {
            int iMo22702q = interfaceC84915kAcquire.mo22702q();
            this.f338339a.setTransactionSuccessful();
            return iMo22702q;
        } finally {
            this.f338339a.endTransaction();
            this.f338344f.release(interfaceC84915kAcquire);
        }
    }

    @Override // p731x8.InterfaceC81816v
    public void delete(String str) {
        this.f338339a.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.f338342d.acquire();
        if (str == null) {
            interfaceC84915kAcquire.mo22650L(1);
        } else {
            interfaceC84915kAcquire.mo22656i(1, str);
        }
        this.f338339a.beginTransaction();
        try {
            interfaceC84915kAcquire.mo22702q();
            this.f338339a.setTransactionSuccessful();
        } finally {
            this.f338339a.endTransaction();
            this.f338342d.release(interfaceC84915kAcquire);
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: e */
    public List<String> mo259168e(String str) {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            c4723a0M22647b.mo22650L(1);
        } else {
            c4723a0M22647b.mo22656i(1, str);
        }
        this.f338339a.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.f338339a, c4723a0M22647b, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM242635c.getCount());
            while (cursorM242635c.moveToNext()) {
                arrayList.add(cursorM242635c.isNull(0) ? null : cursorM242635c.getString(0));
            }
            return arrayList;
        } finally {
            cursorM242635c.close();
            c4723a0M22647b.release();
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: f */
    public List<C4902g> mo259169f(String str) {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            c4723a0M22647b.mo22650L(1);
        } else {
            c4723a0M22647b.mo22656i(1, str);
        }
        this.f338339a.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.f338339a, c4723a0M22647b, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM242635c.getCount());
            while (cursorM242635c.moveToNext()) {
                arrayList.add(C4902g.m23390g(cursorM242635c.isNull(0) ? null : cursorM242635c.getBlob(0)));
            }
            return arrayList;
        } finally {
            cursorM242635c.close();
            c4723a0M22647b.release();
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: g */
    public List<C81815u.WorkInfoPojo> mo259170g(String str) {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            c4723a0M22647b.mo22650L(1);
        } else {
            c4723a0M22647b.mo22656i(1, str);
        }
        this.f338339a.assertNotSuspendingTransaction();
        this.f338339a.beginTransaction();
        try {
            Cursor cursorM242635c = C77326b.m242635c(this.f338339a, c4723a0M22647b, true, null);
            try {
                HashMap<String, ArrayList<String>> map = new HashMap<>();
                HashMap<String, ArrayList<C4902g>> map2 = new HashMap<>();
                while (cursorM242635c.moveToNext()) {
                    String string = cursorM242635c.getString(0);
                    if (map.get(string) == null) {
                        map.put(string, new ArrayList<>());
                    }
                    String string2 = cursorM242635c.getString(0);
                    if (map2.get(string2) == null) {
                        map2.put(string2, new ArrayList<>());
                    }
                }
                cursorM242635c.moveToPosition(-1);
                m259195E(map);
                m259194D(map2);
                ArrayList arrayList = new ArrayList(cursorM242635c.getCount());
                while (cursorM242635c.moveToNext()) {
                    String string3 = cursorM242635c.isNull(0) ? null : cursorM242635c.getString(0);
                    C4903g0.c cVarM259094f = C81796b0.m259094f(cursorM242635c.getInt(1));
                    C4902g c4902gM23390g = C4902g.m23390g(cursorM242635c.isNull(2) ? null : cursorM242635c.getBlob(2));
                    int i14 = cursorM242635c.getInt(3);
                    int i15 = cursorM242635c.getInt(4);
                    long j14 = cursorM242635c.getLong(13);
                    long j15 = cursorM242635c.getLong(14);
                    long j16 = cursorM242635c.getLong(15);
                    EnumC4890a enumC4890aM259091c = C81796b0.m259091c(cursorM242635c.getInt(16));
                    long j17 = cursorM242635c.getLong(17);
                    long j18 = cursorM242635c.getLong(18);
                    int i16 = cursorM242635c.getInt(19);
                    long j19 = cursorM242635c.getLong(20);
                    int i17 = cursorM242635c.getInt(21);
                    C4898e c4898e = new C4898e(C81796b0.m259092d(cursorM242635c.getInt(5)), cursorM242635c.getInt(6) != 0, cursorM242635c.getInt(7) != 0, cursorM242635c.getInt(8) != 0, cursorM242635c.getInt(9) != 0, cursorM242635c.getLong(10), cursorM242635c.getLong(11), C81796b0.m259090b(cursorM242635c.isNull(12) ? null : cursorM242635c.getBlob(12)));
                    ArrayList<String> arrayList2 = map.get(cursorM242635c.getString(0));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    ArrayList<C4902g> arrayList3 = map2.get(cursorM242635c.getString(0));
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList<>();
                    }
                    arrayList.add(new C81815u.WorkInfoPojo(string3, cVarM259094f, c4902gM23390g, j14, j15, j16, c4898e, i14, enumC4890aM259091c, j17, j18, i16, i15, j19, i17, arrayList2, arrayList3));
                }
                this.f338339a.setTransactionSuccessful();
                cursorM242635c.close();
                c4723a0M22647b.release();
                return arrayList;
            } catch (Throwable th4) {
                cursorM242635c.close();
                c4723a0M22647b.release();
                throw th4;
            }
        } finally {
            this.f338339a.endTransaction();
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: h */
    public List<C81815u> mo259171h(int i14) throws Throwable {
        C4723a0 c4723a0;
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?", 1);
        c4723a0M22647b.mo22648G(1, i14);
        this.f338339a.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.f338339a, c4723a0M22647b, false, null);
        try {
            int iM242632d = C77325a.m242632d(cursorM242635c, "id");
            int iM242632d2 = C77325a.m242632d(cursorM242635c, "state");
            int iM242632d3 = C77325a.m242632d(cursorM242635c, "worker_class_name");
            int iM242632d4 = C77325a.m242632d(cursorM242635c, "input_merger_class_name");
            int iM242632d5 = C77325a.m242632d(cursorM242635c, "input");
            int iM242632d6 = C77325a.m242632d(cursorM242635c, "output");
            int iM242632d7 = C77325a.m242632d(cursorM242635c, "initial_delay");
            int iM242632d8 = C77325a.m242632d(cursorM242635c, "interval_duration");
            int iM242632d9 = C77325a.m242632d(cursorM242635c, "flex_duration");
            int iM242632d10 = C77325a.m242632d(cursorM242635c, "run_attempt_count");
            int iM242632d11 = C77325a.m242632d(cursorM242635c, "backoff_policy");
            int iM242632d12 = C77325a.m242632d(cursorM242635c, "backoff_delay_duration");
            int iM242632d13 = C77325a.m242632d(cursorM242635c, "last_enqueue_time");
            int iM242632d14 = C77325a.m242632d(cursorM242635c, "minimum_retention_duration");
            c4723a0 = c4723a0M22647b;
            try {
                int iM242632d15 = C77325a.m242632d(cursorM242635c, "schedule_requested_at");
                int iM242632d16 = C77325a.m242632d(cursorM242635c, "run_in_foreground");
                int iM242632d17 = C77325a.m242632d(cursorM242635c, "out_of_quota_policy");
                int iM242632d18 = C77325a.m242632d(cursorM242635c, "period_count");
                int iM242632d19 = C77325a.m242632d(cursorM242635c, "generation");
                int iM242632d20 = C77325a.m242632d(cursorM242635c, "next_schedule_time_override");
                int iM242632d21 = C77325a.m242632d(cursorM242635c, "next_schedule_time_override_generation");
                int iM242632d22 = C77325a.m242632d(cursorM242635c, "stop_reason");
                int iM242632d23 = C77325a.m242632d(cursorM242635c, "required_network_type");
                int iM242632d24 = C77325a.m242632d(cursorM242635c, "requires_charging");
                int iM242632d25 = C77325a.m242632d(cursorM242635c, "requires_device_idle");
                int iM242632d26 = C77325a.m242632d(cursorM242635c, "requires_battery_not_low");
                int iM242632d27 = C77325a.m242632d(cursorM242635c, "requires_storage_not_low");
                int iM242632d28 = C77325a.m242632d(cursorM242635c, "trigger_content_update_delay");
                int iM242632d29 = C77325a.m242632d(cursorM242635c, "trigger_max_content_delay");
                int iM242632d30 = C77325a.m242632d(cursorM242635c, "content_uri_triggers");
                int i15 = iM242632d14;
                ArrayList arrayList = new ArrayList(cursorM242635c.getCount());
                while (cursorM242635c.moveToNext()) {
                    String string = cursorM242635c.isNull(iM242632d) ? null : cursorM242635c.getString(iM242632d);
                    C4903g0.c cVarM259094f = C81796b0.m259094f(cursorM242635c.getInt(iM242632d2));
                    String string2 = cursorM242635c.isNull(iM242632d3) ? null : cursorM242635c.getString(iM242632d3);
                    String string3 = cursorM242635c.isNull(iM242632d4) ? null : cursorM242635c.getString(iM242632d4);
                    C4902g c4902gM23390g = C4902g.m23390g(cursorM242635c.isNull(iM242632d5) ? null : cursorM242635c.getBlob(iM242632d5));
                    C4902g c4902gM23390g2 = C4902g.m23390g(cursorM242635c.isNull(iM242632d6) ? null : cursorM242635c.getBlob(iM242632d6));
                    long j14 = cursorM242635c.getLong(iM242632d7);
                    long j15 = cursorM242635c.getLong(iM242632d8);
                    long j16 = cursorM242635c.getLong(iM242632d9);
                    int i16 = cursorM242635c.getInt(iM242632d10);
                    EnumC4890a enumC4890aM259091c = C81796b0.m259091c(cursorM242635c.getInt(iM242632d11));
                    long j17 = cursorM242635c.getLong(iM242632d12);
                    long j18 = cursorM242635c.getLong(iM242632d13);
                    int i17 = i15;
                    long j19 = cursorM242635c.getLong(i17);
                    int i18 = iM242632d;
                    int i19 = iM242632d15;
                    long j24 = cursorM242635c.getLong(i19);
                    iM242632d15 = i19;
                    int i24 = iM242632d16;
                    boolean z14 = cursorM242635c.getInt(i24) != 0;
                    iM242632d16 = i24;
                    int i25 = iM242632d17;
                    EnumC4891a0 enumC4891a0M259093e = C81796b0.m259093e(cursorM242635c.getInt(i25));
                    iM242632d17 = i25;
                    int i26 = iM242632d18;
                    int i27 = cursorM242635c.getInt(i26);
                    iM242632d18 = i26;
                    int i28 = iM242632d19;
                    int i29 = cursorM242635c.getInt(i28);
                    iM242632d19 = i28;
                    int i34 = iM242632d20;
                    long j25 = cursorM242635c.getLong(i34);
                    iM242632d20 = i34;
                    int i35 = iM242632d21;
                    int i36 = cursorM242635c.getInt(i35);
                    iM242632d21 = i35;
                    int i37 = iM242632d22;
                    int i38 = cursorM242635c.getInt(i37);
                    iM242632d22 = i37;
                    int i39 = iM242632d23;
                    EnumC4958w enumC4958wM259092d = C81796b0.m259092d(cursorM242635c.getInt(i39));
                    iM242632d23 = i39;
                    int i44 = iM242632d24;
                    boolean z15 = cursorM242635c.getInt(i44) != 0;
                    iM242632d24 = i44;
                    int i45 = iM242632d25;
                    boolean z16 = cursorM242635c.getInt(i45) != 0;
                    iM242632d25 = i45;
                    int i46 = iM242632d26;
                    boolean z17 = cursorM242635c.getInt(i46) != 0;
                    iM242632d26 = i46;
                    int i47 = iM242632d27;
                    boolean z18 = cursorM242635c.getInt(i47) != 0;
                    iM242632d27 = i47;
                    int i48 = iM242632d28;
                    long j26 = cursorM242635c.getLong(i48);
                    iM242632d28 = i48;
                    int i49 = iM242632d29;
                    long j27 = cursorM242635c.getLong(i49);
                    iM242632d29 = i49;
                    int i54 = iM242632d30;
                    iM242632d30 = i54;
                    arrayList.add(new C81815u(string, cVarM259094f, string2, string3, c4902gM23390g, c4902gM23390g2, j14, j15, j16, new C4898e(enumC4958wM259092d, z15, z16, z17, z18, j26, j27, C81796b0.m259090b(cursorM242635c.isNull(i54) ? null : cursorM242635c.getBlob(i54))), i16, enumC4890aM259091c, j17, j18, j19, j24, z14, enumC4891a0M259093e, i27, i29, j25, i36, i38));
                    iM242632d = i18;
                    i15 = i17;
                }
                cursorM242635c.close();
                c4723a0.release();
                return arrayList;
            } catch (Throwable th4) {
                th = th4;
                cursorM242635c.close();
                c4723a0.release();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            c4723a0 = c4723a0M22647b;
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: i */
    public int mo259172i(C4903g0.c cVar, String str) {
        this.f338339a.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.f338343e.acquire();
        interfaceC84915kAcquire.mo22648G(1, C81796b0.m259098j(cVar));
        if (str == null) {
            interfaceC84915kAcquire.mo22650L(2);
        } else {
            interfaceC84915kAcquire.mo22656i(2, str);
        }
        this.f338339a.beginTransaction();
        try {
            int iMo22702q = interfaceC84915kAcquire.mo22702q();
            this.f338339a.setTransactionSuccessful();
            return iMo22702q;
        } finally {
            this.f338339a.endTransaction();
            this.f338343e.release(interfaceC84915kAcquire);
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: j */
    public void mo259173j(String str, long j14) {
        this.f338339a.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.f338347i.acquire();
        interfaceC84915kAcquire.mo22648G(1, j14);
        if (str == null) {
            interfaceC84915kAcquire.mo22650L(2);
        } else {
            interfaceC84915kAcquire.mo22656i(2, str);
        }
        this.f338339a.beginTransaction();
        try {
            interfaceC84915kAcquire.mo22702q();
            this.f338339a.setTransactionSuccessful();
        } finally {
            this.f338339a.endTransaction();
            this.f338347i.release(interfaceC84915kAcquire);
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: k */
    public boolean mo259174k() {
        boolean z14 = false;
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.f338339a.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.f338339a, c4723a0M22647b, false, null);
        try {
            if (cursorM242635c.moveToFirst()) {
                if (cursorM242635c.getInt(0) != 0) {
                    z14 = true;
                }
            }
            return z14;
        } finally {
            cursorM242635c.close();
            c4723a0M22647b.release();
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: l */
    public List<C81815u> mo259175l() throws Throwable {
        C4723a0 c4723a0;
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time", 0);
        this.f338339a.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.f338339a, c4723a0M22647b, false, null);
        try {
            int iM242632d = C77325a.m242632d(cursorM242635c, "id");
            int iM242632d2 = C77325a.m242632d(cursorM242635c, "state");
            int iM242632d3 = C77325a.m242632d(cursorM242635c, "worker_class_name");
            int iM242632d4 = C77325a.m242632d(cursorM242635c, "input_merger_class_name");
            int iM242632d5 = C77325a.m242632d(cursorM242635c, "input");
            int iM242632d6 = C77325a.m242632d(cursorM242635c, "output");
            int iM242632d7 = C77325a.m242632d(cursorM242635c, "initial_delay");
            int iM242632d8 = C77325a.m242632d(cursorM242635c, "interval_duration");
            int iM242632d9 = C77325a.m242632d(cursorM242635c, "flex_duration");
            int iM242632d10 = C77325a.m242632d(cursorM242635c, "run_attempt_count");
            int iM242632d11 = C77325a.m242632d(cursorM242635c, "backoff_policy");
            int iM242632d12 = C77325a.m242632d(cursorM242635c, "backoff_delay_duration");
            int iM242632d13 = C77325a.m242632d(cursorM242635c, "last_enqueue_time");
            int iM242632d14 = C77325a.m242632d(cursorM242635c, "minimum_retention_duration");
            c4723a0 = c4723a0M22647b;
            try {
                int iM242632d15 = C77325a.m242632d(cursorM242635c, "schedule_requested_at");
                int iM242632d16 = C77325a.m242632d(cursorM242635c, "run_in_foreground");
                int iM242632d17 = C77325a.m242632d(cursorM242635c, "out_of_quota_policy");
                int iM242632d18 = C77325a.m242632d(cursorM242635c, "period_count");
                int iM242632d19 = C77325a.m242632d(cursorM242635c, "generation");
                int iM242632d20 = C77325a.m242632d(cursorM242635c, "next_schedule_time_override");
                int iM242632d21 = C77325a.m242632d(cursorM242635c, "next_schedule_time_override_generation");
                int iM242632d22 = C77325a.m242632d(cursorM242635c, "stop_reason");
                int iM242632d23 = C77325a.m242632d(cursorM242635c, "required_network_type");
                int iM242632d24 = C77325a.m242632d(cursorM242635c, "requires_charging");
                int iM242632d25 = C77325a.m242632d(cursorM242635c, "requires_device_idle");
                int iM242632d26 = C77325a.m242632d(cursorM242635c, "requires_battery_not_low");
                int iM242632d27 = C77325a.m242632d(cursorM242635c, "requires_storage_not_low");
                int iM242632d28 = C77325a.m242632d(cursorM242635c, "trigger_content_update_delay");
                int iM242632d29 = C77325a.m242632d(cursorM242635c, "trigger_max_content_delay");
                int iM242632d30 = C77325a.m242632d(cursorM242635c, "content_uri_triggers");
                int i14 = iM242632d14;
                ArrayList arrayList = new ArrayList(cursorM242635c.getCount());
                while (cursorM242635c.moveToNext()) {
                    String string = cursorM242635c.isNull(iM242632d) ? null : cursorM242635c.getString(iM242632d);
                    C4903g0.c cVarM259094f = C81796b0.m259094f(cursorM242635c.getInt(iM242632d2));
                    String string2 = cursorM242635c.isNull(iM242632d3) ? null : cursorM242635c.getString(iM242632d3);
                    String string3 = cursorM242635c.isNull(iM242632d4) ? null : cursorM242635c.getString(iM242632d4);
                    C4902g c4902gM23390g = C4902g.m23390g(cursorM242635c.isNull(iM242632d5) ? null : cursorM242635c.getBlob(iM242632d5));
                    C4902g c4902gM23390g2 = C4902g.m23390g(cursorM242635c.isNull(iM242632d6) ? null : cursorM242635c.getBlob(iM242632d6));
                    long j14 = cursorM242635c.getLong(iM242632d7);
                    long j15 = cursorM242635c.getLong(iM242632d8);
                    long j16 = cursorM242635c.getLong(iM242632d9);
                    int i15 = cursorM242635c.getInt(iM242632d10);
                    EnumC4890a enumC4890aM259091c = C81796b0.m259091c(cursorM242635c.getInt(iM242632d11));
                    long j17 = cursorM242635c.getLong(iM242632d12);
                    long j18 = cursorM242635c.getLong(iM242632d13);
                    int i16 = i14;
                    long j19 = cursorM242635c.getLong(i16);
                    int i17 = iM242632d;
                    int i18 = iM242632d15;
                    long j24 = cursorM242635c.getLong(i18);
                    iM242632d15 = i18;
                    int i19 = iM242632d16;
                    boolean z14 = cursorM242635c.getInt(i19) != 0;
                    iM242632d16 = i19;
                    int i24 = iM242632d17;
                    EnumC4891a0 enumC4891a0M259093e = C81796b0.m259093e(cursorM242635c.getInt(i24));
                    iM242632d17 = i24;
                    int i25 = iM242632d18;
                    int i26 = cursorM242635c.getInt(i25);
                    iM242632d18 = i25;
                    int i27 = iM242632d19;
                    int i28 = cursorM242635c.getInt(i27);
                    iM242632d19 = i27;
                    int i29 = iM242632d20;
                    long j25 = cursorM242635c.getLong(i29);
                    iM242632d20 = i29;
                    int i34 = iM242632d21;
                    int i35 = cursorM242635c.getInt(i34);
                    iM242632d21 = i34;
                    int i36 = iM242632d22;
                    int i37 = cursorM242635c.getInt(i36);
                    iM242632d22 = i36;
                    int i38 = iM242632d23;
                    EnumC4958w enumC4958wM259092d = C81796b0.m259092d(cursorM242635c.getInt(i38));
                    iM242632d23 = i38;
                    int i39 = iM242632d24;
                    boolean z15 = cursorM242635c.getInt(i39) != 0;
                    iM242632d24 = i39;
                    int i44 = iM242632d25;
                    boolean z16 = cursorM242635c.getInt(i44) != 0;
                    iM242632d25 = i44;
                    int i45 = iM242632d26;
                    boolean z17 = cursorM242635c.getInt(i45) != 0;
                    iM242632d26 = i45;
                    int i46 = iM242632d27;
                    boolean z18 = cursorM242635c.getInt(i46) != 0;
                    iM242632d27 = i46;
                    int i47 = iM242632d28;
                    long j26 = cursorM242635c.getLong(i47);
                    iM242632d28 = i47;
                    int i48 = iM242632d29;
                    long j27 = cursorM242635c.getLong(i48);
                    iM242632d29 = i48;
                    int i49 = iM242632d30;
                    iM242632d30 = i49;
                    arrayList.add(new C81815u(string, cVarM259094f, string2, string3, c4902gM23390g, c4902gM23390g2, j14, j15, j16, new C4898e(enumC4958wM259092d, z15, z16, z17, z18, j26, j27, C81796b0.m259090b(cursorM242635c.isNull(i49) ? null : cursorM242635c.getBlob(i49))), i15, enumC4890aM259091c, j17, j18, j19, j24, z14, enumC4891a0M259093e, i26, i28, j25, i35, i37));
                    iM242632d = i17;
                    i14 = i16;
                }
                cursorM242635c.close();
                c4723a0.release();
                return arrayList;
            } catch (Throwable th4) {
                th = th4;
                cursorM242635c.close();
                c4723a0.release();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            c4723a0 = c4723a0M22647b;
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: m */
    public int mo259176m(String str) {
        this.f338339a.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.f338349k.acquire();
        if (str == null) {
            interfaceC84915kAcquire.mo22650L(1);
        } else {
            interfaceC84915kAcquire.mo22656i(1, str);
        }
        this.f338339a.beginTransaction();
        try {
            int iMo22702q = interfaceC84915kAcquire.mo22702q();
            this.f338339a.setTransactionSuccessful();
            return iMo22702q;
        } finally {
            this.f338339a.endTransaction();
            this.f338349k.release(interfaceC84915kAcquire);
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: n */
    public void mo259177n(C81815u c81815u) {
        this.f338339a.assertNotSuspendingTransaction();
        this.f338339a.beginTransaction();
        try {
            this.f338340b.insert((AbstractC4742k<C81815u>) c81815u);
            this.f338339a.setTransactionSuccessful();
        } finally {
            this.f338339a.endTransaction();
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: o */
    public AbstractC4088e0<List<C81815u.WorkInfoPojo>> mo259178o(List<String> list) {
        StringBuilder sbM242639b = C77328d.m242639b();
        sbM242639b.append("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = list.size();
        C77328d.m242638a(sbM242639b, size);
        sbM242639b.append(")");
        C4723a0 c4723a0M22647b = C4723a0.m22647b(sbM242639b.toString(), size);
        int i14 = 1;
        for (String str : list) {
            if (str == null) {
                c4723a0M22647b.mo22650L(i14);
            } else {
                c4723a0M22647b.mo22656i(i14, str);
            }
            i14++;
        }
        return this.f338339a.getInvalidationTracker().m22747e(new String[]{"WorkTag", "WorkProgress", "workspec"}, true, new i(c4723a0M22647b));
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: p */
    public int mo259179p() {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)", 0);
        this.f338339a.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.f338339a, c4723a0M22647b, false, null);
        try {
            return cursorM242635c.moveToFirst() ? cursorM242635c.getInt(0) : 0;
        } finally {
            cursorM242635c.close();
            c4723a0M22647b.release();
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: q */
    public void mo259180q(String str, int i14) {
        this.f338339a.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.f338351m.acquire();
        if (str == null) {
            interfaceC84915kAcquire.mo22650L(1);
        } else {
            interfaceC84915kAcquire.mo22656i(1, str);
        }
        interfaceC84915kAcquire.mo22648G(2, i14);
        this.f338339a.beginTransaction();
        try {
            interfaceC84915kAcquire.mo22702q();
            this.f338339a.setTransactionSuccessful();
        } finally {
            this.f338339a.endTransaction();
            this.f338351m.release(interfaceC84915kAcquire);
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: r */
    public void mo259181r(String str) {
        this.f338339a.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.f338345g.acquire();
        if (str == null) {
            interfaceC84915kAcquire.mo22650L(1);
        } else {
            interfaceC84915kAcquire.mo22656i(1, str);
        }
        this.f338339a.beginTransaction();
        try {
            interfaceC84915kAcquire.mo22702q();
            this.f338339a.setTransactionSuccessful();
        } finally {
            this.f338339a.endTransaction();
            this.f338345g.release(interfaceC84915kAcquire);
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: s */
    public List<C81815u> mo259182s(long j14) throws Throwable {
        C4723a0 c4723a0;
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC", 1);
        c4723a0M22647b.mo22648G(1, j14);
        this.f338339a.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.f338339a, c4723a0M22647b, false, null);
        try {
            int iM242632d = C77325a.m242632d(cursorM242635c, "id");
            int iM242632d2 = C77325a.m242632d(cursorM242635c, "state");
            int iM242632d3 = C77325a.m242632d(cursorM242635c, "worker_class_name");
            int iM242632d4 = C77325a.m242632d(cursorM242635c, "input_merger_class_name");
            int iM242632d5 = C77325a.m242632d(cursorM242635c, "input");
            int iM242632d6 = C77325a.m242632d(cursorM242635c, "output");
            int iM242632d7 = C77325a.m242632d(cursorM242635c, "initial_delay");
            int iM242632d8 = C77325a.m242632d(cursorM242635c, "interval_duration");
            int iM242632d9 = C77325a.m242632d(cursorM242635c, "flex_duration");
            int iM242632d10 = C77325a.m242632d(cursorM242635c, "run_attempt_count");
            int iM242632d11 = C77325a.m242632d(cursorM242635c, "backoff_policy");
            int iM242632d12 = C77325a.m242632d(cursorM242635c, "backoff_delay_duration");
            int iM242632d13 = C77325a.m242632d(cursorM242635c, "last_enqueue_time");
            int iM242632d14 = C77325a.m242632d(cursorM242635c, "minimum_retention_duration");
            c4723a0 = c4723a0M22647b;
            try {
                int iM242632d15 = C77325a.m242632d(cursorM242635c, "schedule_requested_at");
                int iM242632d16 = C77325a.m242632d(cursorM242635c, "run_in_foreground");
                int iM242632d17 = C77325a.m242632d(cursorM242635c, "out_of_quota_policy");
                int iM242632d18 = C77325a.m242632d(cursorM242635c, "period_count");
                int iM242632d19 = C77325a.m242632d(cursorM242635c, "generation");
                int iM242632d20 = C77325a.m242632d(cursorM242635c, "next_schedule_time_override");
                int iM242632d21 = C77325a.m242632d(cursorM242635c, "next_schedule_time_override_generation");
                int iM242632d22 = C77325a.m242632d(cursorM242635c, "stop_reason");
                int iM242632d23 = C77325a.m242632d(cursorM242635c, "required_network_type");
                int iM242632d24 = C77325a.m242632d(cursorM242635c, "requires_charging");
                int iM242632d25 = C77325a.m242632d(cursorM242635c, "requires_device_idle");
                int iM242632d26 = C77325a.m242632d(cursorM242635c, "requires_battery_not_low");
                int iM242632d27 = C77325a.m242632d(cursorM242635c, "requires_storage_not_low");
                int iM242632d28 = C77325a.m242632d(cursorM242635c, "trigger_content_update_delay");
                int iM242632d29 = C77325a.m242632d(cursorM242635c, "trigger_max_content_delay");
                int iM242632d30 = C77325a.m242632d(cursorM242635c, "content_uri_triggers");
                int i14 = iM242632d14;
                ArrayList arrayList = new ArrayList(cursorM242635c.getCount());
                while (cursorM242635c.moveToNext()) {
                    String string = cursorM242635c.isNull(iM242632d) ? null : cursorM242635c.getString(iM242632d);
                    C4903g0.c cVarM259094f = C81796b0.m259094f(cursorM242635c.getInt(iM242632d2));
                    String string2 = cursorM242635c.isNull(iM242632d3) ? null : cursorM242635c.getString(iM242632d3);
                    String string3 = cursorM242635c.isNull(iM242632d4) ? null : cursorM242635c.getString(iM242632d4);
                    C4902g c4902gM23390g = C4902g.m23390g(cursorM242635c.isNull(iM242632d5) ? null : cursorM242635c.getBlob(iM242632d5));
                    C4902g c4902gM23390g2 = C4902g.m23390g(cursorM242635c.isNull(iM242632d6) ? null : cursorM242635c.getBlob(iM242632d6));
                    long j15 = cursorM242635c.getLong(iM242632d7);
                    long j16 = cursorM242635c.getLong(iM242632d8);
                    long j17 = cursorM242635c.getLong(iM242632d9);
                    int i15 = cursorM242635c.getInt(iM242632d10);
                    EnumC4890a enumC4890aM259091c = C81796b0.m259091c(cursorM242635c.getInt(iM242632d11));
                    long j18 = cursorM242635c.getLong(iM242632d12);
                    long j19 = cursorM242635c.getLong(iM242632d13);
                    int i16 = i14;
                    long j24 = cursorM242635c.getLong(i16);
                    int i17 = iM242632d;
                    int i18 = iM242632d15;
                    long j25 = cursorM242635c.getLong(i18);
                    iM242632d15 = i18;
                    int i19 = iM242632d16;
                    boolean z14 = cursorM242635c.getInt(i19) != 0;
                    iM242632d16 = i19;
                    int i24 = iM242632d17;
                    EnumC4891a0 enumC4891a0M259093e = C81796b0.m259093e(cursorM242635c.getInt(i24));
                    iM242632d17 = i24;
                    int i25 = iM242632d18;
                    int i26 = cursorM242635c.getInt(i25);
                    iM242632d18 = i25;
                    int i27 = iM242632d19;
                    int i28 = cursorM242635c.getInt(i27);
                    iM242632d19 = i27;
                    int i29 = iM242632d20;
                    long j26 = cursorM242635c.getLong(i29);
                    iM242632d20 = i29;
                    int i34 = iM242632d21;
                    int i35 = cursorM242635c.getInt(i34);
                    iM242632d21 = i34;
                    int i36 = iM242632d22;
                    int i37 = cursorM242635c.getInt(i36);
                    iM242632d22 = i36;
                    int i38 = iM242632d23;
                    EnumC4958w enumC4958wM259092d = C81796b0.m259092d(cursorM242635c.getInt(i38));
                    iM242632d23 = i38;
                    int i39 = iM242632d24;
                    boolean z15 = cursorM242635c.getInt(i39) != 0;
                    iM242632d24 = i39;
                    int i44 = iM242632d25;
                    boolean z16 = cursorM242635c.getInt(i44) != 0;
                    iM242632d25 = i44;
                    int i45 = iM242632d26;
                    boolean z17 = cursorM242635c.getInt(i45) != 0;
                    iM242632d26 = i45;
                    int i46 = iM242632d27;
                    boolean z18 = cursorM242635c.getInt(i46) != 0;
                    iM242632d27 = i46;
                    int i47 = iM242632d28;
                    long j27 = cursorM242635c.getLong(i47);
                    iM242632d28 = i47;
                    int i48 = iM242632d29;
                    long j28 = cursorM242635c.getLong(i48);
                    iM242632d29 = i48;
                    int i49 = iM242632d30;
                    iM242632d30 = i49;
                    arrayList.add(new C81815u(string, cVarM259094f, string2, string3, c4902gM23390g, c4902gM23390g2, j15, j16, j17, new C4898e(enumC4958wM259092d, z15, z16, z17, z18, j27, j28, C81796b0.m259090b(cursorM242635c.isNull(i49) ? null : cursorM242635c.getBlob(i49))), i15, enumC4890aM259091c, j18, j19, j24, j25, z14, enumC4891a0M259093e, i26, i28, j26, i35, i37));
                    iM242632d = i17;
                    i14 = i16;
                }
                cursorM242635c.close();
                c4723a0.release();
                return arrayList;
            } catch (Throwable th4) {
                th = th4;
                cursorM242635c.close();
                c4723a0.release();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            c4723a0 = c4723a0M22647b;
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: t */
    public List<C81815u> mo259183t() throws Throwable {
        C4723a0 c4723a0;
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f338339a.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.f338339a, c4723a0M22647b, false, null);
        try {
            int iM242632d = C77325a.m242632d(cursorM242635c, "id");
            int iM242632d2 = C77325a.m242632d(cursorM242635c, "state");
            int iM242632d3 = C77325a.m242632d(cursorM242635c, "worker_class_name");
            int iM242632d4 = C77325a.m242632d(cursorM242635c, "input_merger_class_name");
            int iM242632d5 = C77325a.m242632d(cursorM242635c, "input");
            int iM242632d6 = C77325a.m242632d(cursorM242635c, "output");
            int iM242632d7 = C77325a.m242632d(cursorM242635c, "initial_delay");
            int iM242632d8 = C77325a.m242632d(cursorM242635c, "interval_duration");
            int iM242632d9 = C77325a.m242632d(cursorM242635c, "flex_duration");
            int iM242632d10 = C77325a.m242632d(cursorM242635c, "run_attempt_count");
            int iM242632d11 = C77325a.m242632d(cursorM242635c, "backoff_policy");
            int iM242632d12 = C77325a.m242632d(cursorM242635c, "backoff_delay_duration");
            int iM242632d13 = C77325a.m242632d(cursorM242635c, "last_enqueue_time");
            int iM242632d14 = C77325a.m242632d(cursorM242635c, "minimum_retention_duration");
            c4723a0 = c4723a0M22647b;
            try {
                int iM242632d15 = C77325a.m242632d(cursorM242635c, "schedule_requested_at");
                int iM242632d16 = C77325a.m242632d(cursorM242635c, "run_in_foreground");
                int iM242632d17 = C77325a.m242632d(cursorM242635c, "out_of_quota_policy");
                int iM242632d18 = C77325a.m242632d(cursorM242635c, "period_count");
                int iM242632d19 = C77325a.m242632d(cursorM242635c, "generation");
                int iM242632d20 = C77325a.m242632d(cursorM242635c, "next_schedule_time_override");
                int iM242632d21 = C77325a.m242632d(cursorM242635c, "next_schedule_time_override_generation");
                int iM242632d22 = C77325a.m242632d(cursorM242635c, "stop_reason");
                int iM242632d23 = C77325a.m242632d(cursorM242635c, "required_network_type");
                int iM242632d24 = C77325a.m242632d(cursorM242635c, "requires_charging");
                int iM242632d25 = C77325a.m242632d(cursorM242635c, "requires_device_idle");
                int iM242632d26 = C77325a.m242632d(cursorM242635c, "requires_battery_not_low");
                int iM242632d27 = C77325a.m242632d(cursorM242635c, "requires_storage_not_low");
                int iM242632d28 = C77325a.m242632d(cursorM242635c, "trigger_content_update_delay");
                int iM242632d29 = C77325a.m242632d(cursorM242635c, "trigger_max_content_delay");
                int iM242632d30 = C77325a.m242632d(cursorM242635c, "content_uri_triggers");
                int i14 = iM242632d14;
                ArrayList arrayList = new ArrayList(cursorM242635c.getCount());
                while (cursorM242635c.moveToNext()) {
                    String string = cursorM242635c.isNull(iM242632d) ? null : cursorM242635c.getString(iM242632d);
                    C4903g0.c cVarM259094f = C81796b0.m259094f(cursorM242635c.getInt(iM242632d2));
                    String string2 = cursorM242635c.isNull(iM242632d3) ? null : cursorM242635c.getString(iM242632d3);
                    String string3 = cursorM242635c.isNull(iM242632d4) ? null : cursorM242635c.getString(iM242632d4);
                    C4902g c4902gM23390g = C4902g.m23390g(cursorM242635c.isNull(iM242632d5) ? null : cursorM242635c.getBlob(iM242632d5));
                    C4902g c4902gM23390g2 = C4902g.m23390g(cursorM242635c.isNull(iM242632d6) ? null : cursorM242635c.getBlob(iM242632d6));
                    long j14 = cursorM242635c.getLong(iM242632d7);
                    long j15 = cursorM242635c.getLong(iM242632d8);
                    long j16 = cursorM242635c.getLong(iM242632d9);
                    int i15 = cursorM242635c.getInt(iM242632d10);
                    EnumC4890a enumC4890aM259091c = C81796b0.m259091c(cursorM242635c.getInt(iM242632d11));
                    long j17 = cursorM242635c.getLong(iM242632d12);
                    long j18 = cursorM242635c.getLong(iM242632d13);
                    int i16 = i14;
                    long j19 = cursorM242635c.getLong(i16);
                    int i17 = iM242632d;
                    int i18 = iM242632d15;
                    long j24 = cursorM242635c.getLong(i18);
                    iM242632d15 = i18;
                    int i19 = iM242632d16;
                    boolean z14 = cursorM242635c.getInt(i19) != 0;
                    iM242632d16 = i19;
                    int i24 = iM242632d17;
                    EnumC4891a0 enumC4891a0M259093e = C81796b0.m259093e(cursorM242635c.getInt(i24));
                    iM242632d17 = i24;
                    int i25 = iM242632d18;
                    int i26 = cursorM242635c.getInt(i25);
                    iM242632d18 = i25;
                    int i27 = iM242632d19;
                    int i28 = cursorM242635c.getInt(i27);
                    iM242632d19 = i27;
                    int i29 = iM242632d20;
                    long j25 = cursorM242635c.getLong(i29);
                    iM242632d20 = i29;
                    int i34 = iM242632d21;
                    int i35 = cursorM242635c.getInt(i34);
                    iM242632d21 = i34;
                    int i36 = iM242632d22;
                    int i37 = cursorM242635c.getInt(i36);
                    iM242632d22 = i36;
                    int i38 = iM242632d23;
                    EnumC4958w enumC4958wM259092d = C81796b0.m259092d(cursorM242635c.getInt(i38));
                    iM242632d23 = i38;
                    int i39 = iM242632d24;
                    boolean z15 = cursorM242635c.getInt(i39) != 0;
                    iM242632d24 = i39;
                    int i44 = iM242632d25;
                    boolean z16 = cursorM242635c.getInt(i44) != 0;
                    iM242632d25 = i44;
                    int i45 = iM242632d26;
                    boolean z17 = cursorM242635c.getInt(i45) != 0;
                    iM242632d26 = i45;
                    int i46 = iM242632d27;
                    boolean z18 = cursorM242635c.getInt(i46) != 0;
                    iM242632d27 = i46;
                    int i47 = iM242632d28;
                    long j26 = cursorM242635c.getLong(i47);
                    iM242632d28 = i47;
                    int i48 = iM242632d29;
                    long j27 = cursorM242635c.getLong(i48);
                    iM242632d29 = i48;
                    int i49 = iM242632d30;
                    iM242632d30 = i49;
                    arrayList.add(new C81815u(string, cVarM259094f, string2, string3, c4902gM23390g, c4902gM23390g2, j14, j15, j16, new C4898e(enumC4958wM259092d, z15, z16, z17, z18, j26, j27, C81796b0.m259090b(cursorM242635c.isNull(i49) ? null : cursorM242635c.getBlob(i49))), i15, enumC4890aM259091c, j17, j18, j19, j24, z14, enumC4891a0M259093e, i26, i28, j25, i35, i37));
                    iM242632d = i17;
                    i14 = i16;
                }
                cursorM242635c.close();
                c4723a0.release();
                return arrayList;
            } catch (Throwable th4) {
                th = th4;
                cursorM242635c.close();
                c4723a0.release();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            c4723a0 = c4723a0M22647b;
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: u */
    public C81815u mo259184u(String str) throws Throwable {
        C4723a0 c4723a0;
        int iM242632d;
        int iM242632d2;
        int iM242632d3;
        int iM242632d4;
        int iM242632d5;
        int iM242632d6;
        int iM242632d7;
        int iM242632d8;
        int iM242632d9;
        int iM242632d10;
        int iM242632d11;
        int iM242632d12;
        int iM242632d13;
        int iM242632d14;
        C81815u c81815u;
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM workspec WHERE id=?", 1);
        if (str == null) {
            c4723a0M22647b.mo22650L(1);
        } else {
            c4723a0M22647b.mo22656i(1, str);
        }
        this.f338339a.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.f338339a, c4723a0M22647b, false, null);
        try {
            iM242632d = C77325a.m242632d(cursorM242635c, "id");
            iM242632d2 = C77325a.m242632d(cursorM242635c, "state");
            iM242632d3 = C77325a.m242632d(cursorM242635c, "worker_class_name");
            iM242632d4 = C77325a.m242632d(cursorM242635c, "input_merger_class_name");
            iM242632d5 = C77325a.m242632d(cursorM242635c, "input");
            iM242632d6 = C77325a.m242632d(cursorM242635c, "output");
            iM242632d7 = C77325a.m242632d(cursorM242635c, "initial_delay");
            iM242632d8 = C77325a.m242632d(cursorM242635c, "interval_duration");
            iM242632d9 = C77325a.m242632d(cursorM242635c, "flex_duration");
            iM242632d10 = C77325a.m242632d(cursorM242635c, "run_attempt_count");
            iM242632d11 = C77325a.m242632d(cursorM242635c, "backoff_policy");
            iM242632d12 = C77325a.m242632d(cursorM242635c, "backoff_delay_duration");
            iM242632d13 = C77325a.m242632d(cursorM242635c, "last_enqueue_time");
            iM242632d14 = C77325a.m242632d(cursorM242635c, "minimum_retention_duration");
            c4723a0 = c4723a0M22647b;
        } catch (Throwable th4) {
            th = th4;
            c4723a0 = c4723a0M22647b;
        }
        try {
            int iM242632d15 = C77325a.m242632d(cursorM242635c, "schedule_requested_at");
            int iM242632d16 = C77325a.m242632d(cursorM242635c, "run_in_foreground");
            int iM242632d17 = C77325a.m242632d(cursorM242635c, "out_of_quota_policy");
            int iM242632d18 = C77325a.m242632d(cursorM242635c, "period_count");
            int iM242632d19 = C77325a.m242632d(cursorM242635c, "generation");
            int iM242632d20 = C77325a.m242632d(cursorM242635c, "next_schedule_time_override");
            int iM242632d21 = C77325a.m242632d(cursorM242635c, "next_schedule_time_override_generation");
            int iM242632d22 = C77325a.m242632d(cursorM242635c, "stop_reason");
            int iM242632d23 = C77325a.m242632d(cursorM242635c, "required_network_type");
            int iM242632d24 = C77325a.m242632d(cursorM242635c, "requires_charging");
            int iM242632d25 = C77325a.m242632d(cursorM242635c, "requires_device_idle");
            int iM242632d26 = C77325a.m242632d(cursorM242635c, "requires_battery_not_low");
            int iM242632d27 = C77325a.m242632d(cursorM242635c, "requires_storage_not_low");
            int iM242632d28 = C77325a.m242632d(cursorM242635c, "trigger_content_update_delay");
            int iM242632d29 = C77325a.m242632d(cursorM242635c, "trigger_max_content_delay");
            int iM242632d30 = C77325a.m242632d(cursorM242635c, "content_uri_triggers");
            if (cursorM242635c.moveToFirst()) {
                c81815u = new C81815u(cursorM242635c.isNull(iM242632d) ? null : cursorM242635c.getString(iM242632d), C81796b0.m259094f(cursorM242635c.getInt(iM242632d2)), cursorM242635c.isNull(iM242632d3) ? null : cursorM242635c.getString(iM242632d3), cursorM242635c.isNull(iM242632d4) ? null : cursorM242635c.getString(iM242632d4), C4902g.m23390g(cursorM242635c.isNull(iM242632d5) ? null : cursorM242635c.getBlob(iM242632d5)), C4902g.m23390g(cursorM242635c.isNull(iM242632d6) ? null : cursorM242635c.getBlob(iM242632d6)), cursorM242635c.getLong(iM242632d7), cursorM242635c.getLong(iM242632d8), cursorM242635c.getLong(iM242632d9), new C4898e(C81796b0.m259092d(cursorM242635c.getInt(iM242632d23)), cursorM242635c.getInt(iM242632d24) != 0, cursorM242635c.getInt(iM242632d25) != 0, cursorM242635c.getInt(iM242632d26) != 0, cursorM242635c.getInt(iM242632d27) != 0, cursorM242635c.getLong(iM242632d28), cursorM242635c.getLong(iM242632d29), C81796b0.m259090b(cursorM242635c.isNull(iM242632d30) ? null : cursorM242635c.getBlob(iM242632d30))), cursorM242635c.getInt(iM242632d10), C81796b0.m259091c(cursorM242635c.getInt(iM242632d11)), cursorM242635c.getLong(iM242632d12), cursorM242635c.getLong(iM242632d13), cursorM242635c.getLong(iM242632d14), cursorM242635c.getLong(iM242632d15), cursorM242635c.getInt(iM242632d16) != 0, C81796b0.m259093e(cursorM242635c.getInt(iM242632d17)), cursorM242635c.getInt(iM242632d18), cursorM242635c.getInt(iM242632d19), cursorM242635c.getLong(iM242632d20), cursorM242635c.getInt(iM242632d21), cursorM242635c.getInt(iM242632d22));
            } else {
                c81815u = null;
            }
            cursorM242635c.close();
            c4723a0.release();
            return c81815u;
        } catch (Throwable th5) {
            th = th5;
            cursorM242635c.close();
            c4723a0.release();
            throw th;
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: v */
    public int mo259185v() {
        this.f338339a.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.f338353o.acquire();
        this.f338339a.beginTransaction();
        try {
            int iMo22702q = interfaceC84915kAcquire.mo22702q();
            this.f338339a.setTransactionSuccessful();
            return iMo22702q;
        } finally {
            this.f338339a.endTransaction();
            this.f338353o.release(interfaceC84915kAcquire);
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: w */
    public int mo259186w(String str, long j14) {
        this.f338339a.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.f338352n.acquire();
        interfaceC84915kAcquire.mo22648G(1, j14);
        if (str == null) {
            interfaceC84915kAcquire.mo22650L(2);
        } else {
            interfaceC84915kAcquire.mo22656i(2, str);
        }
        this.f338339a.beginTransaction();
        try {
            int iMo22702q = interfaceC84915kAcquire.mo22702q();
            this.f338339a.setTransactionSuccessful();
            return iMo22702q;
        } finally {
            this.f338339a.endTransaction();
            this.f338352n.release(interfaceC84915kAcquire);
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: x */
    public List<C81815u.IdAndState> mo259187x(String str) {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            c4723a0M22647b.mo22650L(1);
        } else {
            c4723a0M22647b.mo22656i(1, str);
        }
        this.f338339a.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.f338339a, c4723a0M22647b, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM242635c.getCount());
            while (cursorM242635c.moveToNext()) {
                arrayList.add(new C81815u.IdAndState(cursorM242635c.isNull(0) ? null : cursorM242635c.getString(0), C81796b0.m259094f(cursorM242635c.getInt(1))));
            }
            return arrayList;
        } finally {
            cursorM242635c.close();
            c4723a0M22647b.release();
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: y */
    public List<C81815u> mo259188y(int i14) throws Throwable {
        C4723a0 c4723a0;
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))", 1);
        c4723a0M22647b.mo22648G(1, i14);
        this.f338339a.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.f338339a, c4723a0M22647b, false, null);
        try {
            int iM242632d = C77325a.m242632d(cursorM242635c, "id");
            int iM242632d2 = C77325a.m242632d(cursorM242635c, "state");
            int iM242632d3 = C77325a.m242632d(cursorM242635c, "worker_class_name");
            int iM242632d4 = C77325a.m242632d(cursorM242635c, "input_merger_class_name");
            int iM242632d5 = C77325a.m242632d(cursorM242635c, "input");
            int iM242632d6 = C77325a.m242632d(cursorM242635c, "output");
            int iM242632d7 = C77325a.m242632d(cursorM242635c, "initial_delay");
            int iM242632d8 = C77325a.m242632d(cursorM242635c, "interval_duration");
            int iM242632d9 = C77325a.m242632d(cursorM242635c, "flex_duration");
            int iM242632d10 = C77325a.m242632d(cursorM242635c, "run_attempt_count");
            int iM242632d11 = C77325a.m242632d(cursorM242635c, "backoff_policy");
            int iM242632d12 = C77325a.m242632d(cursorM242635c, "backoff_delay_duration");
            int iM242632d13 = C77325a.m242632d(cursorM242635c, "last_enqueue_time");
            int iM242632d14 = C77325a.m242632d(cursorM242635c, "minimum_retention_duration");
            c4723a0 = c4723a0M22647b;
            try {
                int iM242632d15 = C77325a.m242632d(cursorM242635c, "schedule_requested_at");
                int iM242632d16 = C77325a.m242632d(cursorM242635c, "run_in_foreground");
                int iM242632d17 = C77325a.m242632d(cursorM242635c, "out_of_quota_policy");
                int iM242632d18 = C77325a.m242632d(cursorM242635c, "period_count");
                int iM242632d19 = C77325a.m242632d(cursorM242635c, "generation");
                int iM242632d20 = C77325a.m242632d(cursorM242635c, "next_schedule_time_override");
                int iM242632d21 = C77325a.m242632d(cursorM242635c, "next_schedule_time_override_generation");
                int iM242632d22 = C77325a.m242632d(cursorM242635c, "stop_reason");
                int iM242632d23 = C77325a.m242632d(cursorM242635c, "required_network_type");
                int iM242632d24 = C77325a.m242632d(cursorM242635c, "requires_charging");
                int iM242632d25 = C77325a.m242632d(cursorM242635c, "requires_device_idle");
                int iM242632d26 = C77325a.m242632d(cursorM242635c, "requires_battery_not_low");
                int iM242632d27 = C77325a.m242632d(cursorM242635c, "requires_storage_not_low");
                int iM242632d28 = C77325a.m242632d(cursorM242635c, "trigger_content_update_delay");
                int iM242632d29 = C77325a.m242632d(cursorM242635c, "trigger_max_content_delay");
                int iM242632d30 = C77325a.m242632d(cursorM242635c, "content_uri_triggers");
                int i15 = iM242632d14;
                ArrayList arrayList = new ArrayList(cursorM242635c.getCount());
                while (cursorM242635c.moveToNext()) {
                    String string = cursorM242635c.isNull(iM242632d) ? null : cursorM242635c.getString(iM242632d);
                    C4903g0.c cVarM259094f = C81796b0.m259094f(cursorM242635c.getInt(iM242632d2));
                    String string2 = cursorM242635c.isNull(iM242632d3) ? null : cursorM242635c.getString(iM242632d3);
                    String string3 = cursorM242635c.isNull(iM242632d4) ? null : cursorM242635c.getString(iM242632d4);
                    C4902g c4902gM23390g = C4902g.m23390g(cursorM242635c.isNull(iM242632d5) ? null : cursorM242635c.getBlob(iM242632d5));
                    C4902g c4902gM23390g2 = C4902g.m23390g(cursorM242635c.isNull(iM242632d6) ? null : cursorM242635c.getBlob(iM242632d6));
                    long j14 = cursorM242635c.getLong(iM242632d7);
                    long j15 = cursorM242635c.getLong(iM242632d8);
                    long j16 = cursorM242635c.getLong(iM242632d9);
                    int i16 = cursorM242635c.getInt(iM242632d10);
                    EnumC4890a enumC4890aM259091c = C81796b0.m259091c(cursorM242635c.getInt(iM242632d11));
                    long j17 = cursorM242635c.getLong(iM242632d12);
                    long j18 = cursorM242635c.getLong(iM242632d13);
                    int i17 = i15;
                    long j19 = cursorM242635c.getLong(i17);
                    int i18 = iM242632d;
                    int i19 = iM242632d15;
                    long j24 = cursorM242635c.getLong(i19);
                    iM242632d15 = i19;
                    int i24 = iM242632d16;
                    boolean z14 = cursorM242635c.getInt(i24) != 0;
                    iM242632d16 = i24;
                    int i25 = iM242632d17;
                    EnumC4891a0 enumC4891a0M259093e = C81796b0.m259093e(cursorM242635c.getInt(i25));
                    iM242632d17 = i25;
                    int i26 = iM242632d18;
                    int i27 = cursorM242635c.getInt(i26);
                    iM242632d18 = i26;
                    int i28 = iM242632d19;
                    int i29 = cursorM242635c.getInt(i28);
                    iM242632d19 = i28;
                    int i34 = iM242632d20;
                    long j25 = cursorM242635c.getLong(i34);
                    iM242632d20 = i34;
                    int i35 = iM242632d21;
                    int i36 = cursorM242635c.getInt(i35);
                    iM242632d21 = i35;
                    int i37 = iM242632d22;
                    int i38 = cursorM242635c.getInt(i37);
                    iM242632d22 = i37;
                    int i39 = iM242632d23;
                    EnumC4958w enumC4958wM259092d = C81796b0.m259092d(cursorM242635c.getInt(i39));
                    iM242632d23 = i39;
                    int i44 = iM242632d24;
                    boolean z15 = cursorM242635c.getInt(i44) != 0;
                    iM242632d24 = i44;
                    int i45 = iM242632d25;
                    boolean z16 = cursorM242635c.getInt(i45) != 0;
                    iM242632d25 = i45;
                    int i46 = iM242632d26;
                    boolean z17 = cursorM242635c.getInt(i46) != 0;
                    iM242632d26 = i46;
                    int i47 = iM242632d27;
                    boolean z18 = cursorM242635c.getInt(i47) != 0;
                    iM242632d27 = i47;
                    int i48 = iM242632d28;
                    long j26 = cursorM242635c.getLong(i48);
                    iM242632d28 = i48;
                    int i49 = iM242632d29;
                    long j27 = cursorM242635c.getLong(i49);
                    iM242632d29 = i49;
                    int i54 = iM242632d30;
                    iM242632d30 = i54;
                    arrayList.add(new C81815u(string, cVarM259094f, string2, string3, c4902gM23390g, c4902gM23390g2, j14, j15, j16, new C4898e(enumC4958wM259092d, z15, z16, z17, z18, j26, j27, C81796b0.m259090b(cursorM242635c.isNull(i54) ? null : cursorM242635c.getBlob(i54))), i16, enumC4890aM259091c, j17, j18, j19, j24, z14, enumC4891a0M259093e, i27, i29, j25, i36, i38));
                    iM242632d = i18;
                    i15 = i17;
                }
                cursorM242635c.close();
                c4723a0.release();
                return arrayList;
            } catch (Throwable th4) {
                th = th4;
                cursorM242635c.close();
                c4723a0.release();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            c4723a0 = c4723a0M22647b;
        }
    }

    @Override // p731x8.InterfaceC81816v
    /* renamed from: z */
    public void mo259189z(String str, C4902g c4902g) throws Throwable {
        this.f338339a.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.f338346h.acquire();
        byte[] bArrM23391l = C4902g.m23391l(c4902g);
        if (bArrM23391l == null) {
            interfaceC84915kAcquire.mo22650L(1);
        } else {
            interfaceC84915kAcquire.mo22649H(1, bArrM23391l);
        }
        if (str == null) {
            interfaceC84915kAcquire.mo22650L(2);
        } else {
            interfaceC84915kAcquire.mo22656i(2, str);
        }
        this.f338339a.beginTransaction();
        try {
            interfaceC84915kAcquire.mo22702q();
            this.f338339a.setTransactionSuccessful();
        } finally {
            this.f338339a.endTransaction();
            this.f338346h.release(interfaceC84915kAcquire);
        }
    }
}
