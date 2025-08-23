package xk3;

import al3.C1344a;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.p063eg.clickstream.serde.Key;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import mk3.C52410c;
import mk3.EnumC52413f;
import pk3.AbstractC60505i;
import pk3.AbstractC60512p;
import pk3.C60504h;
import sk3.C69025a;
import sk3.C69026b;
import sk3.C69027c;
import sk3.C69028d;
import sk3.C69029e;
import sk3.C69030f;
import tk3.C72904a;
import xt3.InterfaceC83974a;
import yk3.InterfaceC85694a;
import zk3.InterfaceC87970a;

/* compiled from: SQLiteEventStore.java */
/* renamed from: xk3.m0 */
/* loaded from: classes10.dex */
public class C83178m0 implements InterfaceC83159d, InterfaceC85694a, InterfaceC83157c {

    /* renamed from: i */
    public static final C52410c f343310i = C52410c.m164858b("proto");

    /* renamed from: d */
    public final C83196v0 f343311d;

    /* renamed from: e */
    public final InterfaceC87970a f343312e;

    /* renamed from: f */
    public final InterfaceC87970a f343313f;

    /* renamed from: g */
    public final AbstractC83161e f343314g;

    /* renamed from: h */
    public final InterfaceC83974a<String> f343315h;

    /* compiled from: SQLiteEventStore.java */
    /* renamed from: xk3.m0$b */
    public interface b<T, U> {
        U apply(T t14);
    }

    /* compiled from: SQLiteEventStore.java */
    /* renamed from: xk3.m0$c */
    public static class c {

        /* renamed from: a */
        public final String f343316a;

        /* renamed from: b */
        public final String f343317b;

        public c(String str, String str2) {
            this.f343316a = str;
            this.f343317b = str2;
        }
    }

    /* compiled from: SQLiteEventStore.java */
    /* renamed from: xk3.m0$d */
    public interface d<T> {
        /* renamed from: a */
        T mo262451a();
    }

    public C83178m0(InterfaceC87970a interfaceC87970a, InterfaceC87970a interfaceC87970a2, AbstractC83161e abstractC83161e, C83196v0 c83196v0, InterfaceC83974a<String> interfaceC83974a) {
        this.f343311d = c83196v0;
        this.f343312e = interfaceC87970a;
        this.f343313f = interfaceC87970a2;
        this.f343314g = abstractC83161e;
        this.f343315h = interfaceC83974a;
    }

    /* renamed from: I */
    public static /* synthetic */ Long m262473I(C83178m0 c83178m0, AbstractC60505i abstractC60505i, AbstractC60512p abstractC60512p, SQLiteDatabase sQLiteDatabase) {
        if (c83178m0.m262506N0()) {
            c83178m0.mo262441c(1L, C69027c.b.CACHE_FULL, abstractC60505i.mo188995n());
            return -1L;
        }
        long jM262516t0 = c83178m0.m262516t0(sQLiteDatabase, abstractC60512p);
        int iMo262428e = c83178m0.f343314g.mo262428e();
        byte[] bArrM189033a = abstractC60505i.mo188989e().m189033a();
        boolean z14 = bArrM189033a.length <= iMo262428e;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jM262516t0));
        contentValues.put("transport_name", abstractC60505i.mo188995n());
        contentValues.put("timestamp_ms", Long.valueOf(abstractC60505i.mo188990f()));
        contentValues.put("uptime_ms", Long.valueOf(abstractC60505i.mo188996o()));
        contentValues.put("payload_encoding", abstractC60505i.mo188989e().m189034b().m164859a());
        contentValues.put(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, abstractC60505i.mo188988d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z14));
        contentValues.put("payload", z14 ? bArrM189033a : new byte[0]);
        contentValues.put("product_id", abstractC60505i.mo188993l());
        contentValues.put("pseudonymous_id", abstractC60505i.mo188994m());
        contentValues.put("experiment_ids_clear_blob", abstractC60505i.mo188991g());
        contentValues.put("experiment_ids_encrypted_blob", abstractC60505i.mo188992h());
        long jInsert = sQLiteDatabase.insert(Key.EVENTS, null, contentValues);
        if (!z14) {
            int iCeil = (int) Math.ceil(bArrM189033a.length / iMo262428e);
            for (int i14 = 1; i14 <= iCeil; i14++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrM189033a, (i14 - 1) * iMo262428e, Math.min(i14 * iMo262428e, bArrM189033a.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i14));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry<String, String> entry : abstractC60505i.m189039k().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", entry.getKey());
            contentValues3.put("value", entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    /* renamed from: J */
    public static /* synthetic */ Object m262474J(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    /* renamed from: O */
    public static /* synthetic */ Long m262475O(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    /* renamed from: Q */
    public static /* synthetic */ Object m262476Q(Throwable th4) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th4);
    }

    /* renamed from: Y */
    public static /* synthetic */ Object m262477Y(String str, C69027c.b bVar, long j14, SQLiteDatabase sQLiteDatabase) throws SQLException {
        if (((Boolean) m262487h1(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.getNumber())}), new b() { // from class: xk3.y
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j14 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.getNumber())});
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("log_source", str);
        contentValues.put("reason", Integer.valueOf(bVar.getNumber()));
        contentValues.put("events_dropped_count", Long.valueOf(j14));
        sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        return null;
    }

    /* renamed from: Z */
    public static /* synthetic */ Object m262478Z(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j14 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j14));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j14), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    /* renamed from: b1 */
    public static byte[] m262479b1(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    /* renamed from: c0 */
    public static /* synthetic */ Integer m262480c0(final C83178m0 c83178m0, long j14, SQLiteDatabase sQLiteDatabase) {
        c83178m0.getClass();
        String[] strArr = {String.valueOf(j14)};
        m262487h1(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: xk3.s
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262492m(this.f343331a, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete(Key.EVENTS, "timestamp_ms < ?", strArr));
    }

    /* renamed from: e */
    public static /* synthetic */ C69030f m262481e(long j14, Cursor cursor) {
        cursor.moveToNext();
        return C69030f.m215949c().m215954c(cursor.getLong(0)).m215953b(j14).m215952a();
    }

    /* renamed from: f */
    public static /* synthetic */ List m262482f(C83178m0 c83178m0, AbstractC60512p abstractC60512p, SQLiteDatabase sQLiteDatabase) {
        List<AbstractC83173k> listM262508W0 = c83178m0.m262508W0(sQLiteDatabase, abstractC60512p, c83178m0.f343314g.mo262427d());
        for (EnumC52413f enumC52413f : EnumC52413f.values()) {
            if (enumC52413f != abstractC60512p.mo189022d()) {
                int iMo262427d = c83178m0.f343314g.mo262427d() - listM262508W0.size();
                if (iMo262427d <= 0) {
                    break;
                }
                listM262508W0.addAll(c83178m0.m262508W0(sQLiteDatabase, abstractC60512p.m189056f(enumC52413f), iMo262427d));
            }
        }
        return c83178m0.m262507V0(listM262508W0, c83178m0.m262509Z0(sQLiteDatabase, listM262508W0));
    }

    /* renamed from: f1 */
    public static C52410c m262483f1(String str) {
        return str == null ? f343310i : C52410c.m164858b(str);
    }

    /* renamed from: g */
    public static /* synthetic */ List m262484g(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(AbstractC60512p.m189054a().mo189024b(cursor.getString(1)).mo189026d(C1344a.m4317b(cursor.getInt(2))).mo189025c(m262479b1(cursor.getString(3))).mo189023a());
        }
        return arrayList;
    }

    /* renamed from: g1 */
    public static String m262485g1(Iterable<AbstractC83173k> iterable) {
        StringBuilder sb4 = new StringBuilder("(");
        Iterator<AbstractC83173k> it = iterable.iterator();
        while (it.hasNext()) {
            sb4.append(it.next().mo262437c());
            if (it.hasNext()) {
                sb4.append(',');
            }
        }
        sb4.append(')');
        return sb4.toString();
    }

    /* renamed from: h */
    public static /* synthetic */ Object m262486h(C83178m0 c83178m0, Cursor cursor) {
        c83178m0.getClass();
        while (cursor.moveToNext()) {
            c83178m0.mo262441c(cursor.getInt(0), C69027c.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    /* renamed from: h1 */
    public static <T> T m262487h1(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    /* renamed from: i0 */
    public static /* synthetic */ Object m262488i0(C83178m0 c83178m0, List list, AbstractC60512p abstractC60512p, Cursor cursor) {
        c83178m0.getClass();
        while (cursor.moveToNext()) {
            long j14 = cursor.getLong(0);
            boolean z14 = cursor.getInt(7) != 0;
            AbstractC60505i.a aVarMo189008o = AbstractC60505i.m189035a().mo189007n(cursor.getString(1)).mo189002i(cursor.getLong(2)).mo189008o(cursor.getLong(3));
            if (z14) {
                aVarMo189008o.mo189001h(new C60504h(m262483f1(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarMo189008o.mo189001h(new C60504h(m262483f1(cursor.getString(4)), c83178m0.m262512d1(j14)));
            }
            if (!cursor.isNull(6)) {
                aVarMo189008o.mo189000g(Integer.valueOf(cursor.getInt(6)));
            }
            if (!cursor.isNull(8)) {
                aVarMo189008o.mo189005l(Integer.valueOf(cursor.getInt(8)));
            }
            if (!cursor.isNull(9)) {
                aVarMo189008o.mo189006m(cursor.getString(9));
            }
            if (!cursor.isNull(10)) {
                aVarMo189008o.mo189003j(cursor.getBlob(10));
            }
            if (!cursor.isNull(11)) {
                aVarMo189008o.mo189004k(cursor.getBlob(11));
            }
            list.add(AbstractC83173k.m262471a(j14, abstractC60512p, aVarMo189008o.mo188997d()));
        }
        return null;
    }

    /* renamed from: k0 */
    public static /* synthetic */ Object m262489k0(C83178m0 c83178m0, SQLiteDatabase sQLiteDatabase) {
        c83178m0.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + c83178m0.f343312e.mo276702i()).execute();
        return null;
    }

    /* renamed from: l */
    public static /* synthetic */ SQLiteDatabase m262490l(Throwable th4) {
        throw new SynchronizationException("Timed out while trying to open db.", th4);
    }

    /* renamed from: l0 */
    public static /* synthetic */ C69025a m262491l0(final C83178m0 c83178m0, String str, final Map map, final C69025a.a aVar, SQLiteDatabase sQLiteDatabase) {
        c83178m0.getClass();
        return (C69025a) m262487h1(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: xk3.a0
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262500z(this.f343285a, map, aVar, (Cursor) obj);
            }
        });
    }

    /* renamed from: m */
    public static /* synthetic */ Object m262492m(C83178m0 c83178m0, Cursor cursor) {
        c83178m0.getClass();
        while (cursor.moveToNext()) {
            c83178m0.mo262441c(cursor.getInt(0), C69027c.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    /* renamed from: m0 */
    public static /* synthetic */ Long m262493m0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    /* renamed from: n0 */
    public static /* synthetic */ C69030f m262494n0(final long j14, SQLiteDatabase sQLiteDatabase) {
        return (C69030f) m262487h1(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: xk3.d0
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262481e(j14, (Cursor) obj);
            }
        });
    }

    /* renamed from: r */
    public static /* synthetic */ Object m262495r(final C83178m0 c83178m0, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        c83178m0.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        m262487h1(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: xk3.v
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262486h(this.f343336a, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    /* renamed from: s */
    public static /* synthetic */ Boolean m262496s(C83178m0 c83178m0, AbstractC60512p abstractC60512p, SQLiteDatabase sQLiteDatabase) {
        Long lM262504K0 = c83178m0.m262504K0(sQLiteDatabase, abstractC60512p);
        return lM262504K0 == null ? Boolean.FALSE : (Boolean) m262487h1(c83178m0.m262518y0().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lM262504K0.toString()}), new b() { // from class: xk3.u
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    /* renamed from: v */
    public static /* synthetic */ Object m262497v(long j14, AbstractC60512p abstractC60512p, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j14));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{abstractC60512p.mo189020b(), String.valueOf(C1344a.m4316a(abstractC60512p.mo189022d()))}) < 1) {
            contentValues.put("backend_name", abstractC60512p.mo189020b());
            contentValues.put("priority", Integer.valueOf(C1344a.m4316a(abstractC60512p.mo189022d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    /* renamed from: x */
    public static /* synthetic */ byte[] m262498x(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            byte[] bArr2 = (byte[]) arrayList.get(i14);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    /* renamed from: y */
    public static /* synthetic */ List m262499y(SQLiteDatabase sQLiteDatabase) {
        return (List) m262487h1(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: xk3.k0
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262484g((Cursor) obj);
            }
        });
    }

    /* renamed from: z */
    public static /* synthetic */ C69025a m262500z(C83178m0 c83178m0, Map map, C69025a.a aVar, Cursor cursor) {
        c83178m0.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            C69027c.b bVarM262514o0 = c83178m0.m262514o0(cursor.getInt(1));
            long j14 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(C69027c.m215931c().m215936c(bVarM262514o0).m215935b(j14).m215934a());
        }
        c83178m0.m262510c1(aVar, map);
        return aVar.m215926e(c83178m0.m262503J0()).m215925d(c83178m0.m262519z0()).m215924c(c83178m0.f343315h.get()).m215923b();
    }

    @Override // xk3.InterfaceC83159d
    /* renamed from: A0 */
    public long mo262442A0(AbstractC60512p abstractC60512p) {
        return ((Long) m262487h1(m262518y0().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{abstractC60512p.mo189020b(), String.valueOf(C1344a.m4316a(abstractC60512p.mo189022d()))}), new b() { // from class: xk3.h0
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262493m0((Cursor) obj);
            }
        })).longValue();
    }

    /* renamed from: C0 */
    public final long m262501C0() {
        return m262518y0().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    /* renamed from: E0 */
    public final long m262502E0() {
        return m262518y0().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    @Override // xk3.InterfaceC83159d
    /* renamed from: H0 */
    public void mo262443H0(final AbstractC60512p abstractC60512p, final long j14) {
        m262505L0(new b() { // from class: xk3.p
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262497v(j14, abstractC60512p, (SQLiteDatabase) obj);
            }
        });
    }

    /* renamed from: J0 */
    public final C69030f m262503J0() {
        final long jMo276702i = this.f343312e.mo276702i();
        return (C69030f) m262505L0(new b() { // from class: xk3.c0
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262494n0(jMo276702i, (SQLiteDatabase) obj);
            }
        });
    }

    /* renamed from: K0 */
    public final Long m262504K0(SQLiteDatabase sQLiteDatabase, AbstractC60512p abstractC60512p) {
        StringBuilder sb4 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(abstractC60512p.mo189020b(), String.valueOf(C1344a.m4316a(abstractC60512p.mo189022d()))));
        if (abstractC60512p.mo189021c() != null) {
            sb4.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(abstractC60512p.mo189021c(), 0));
        } else {
            sb4.append(" and extras is null");
        }
        return (Long) m262487h1(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb4.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: xk3.n
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262475O((Cursor) obj);
            }
        });
    }

    /* renamed from: L0 */
    public <T> T m262505L0(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase sQLiteDatabaseM262518y0 = m262518y0();
        sQLiteDatabaseM262518y0.beginTransaction();
        try {
            T tApply = bVar.apply(sQLiteDatabaseM262518y0);
            sQLiteDatabaseM262518y0.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseM262518y0.endTransaction();
        }
    }

    @Override // xk3.InterfaceC83159d
    /* renamed from: M */
    public boolean mo262444M(final AbstractC60512p abstractC60512p) {
        return ((Boolean) m262505L0(new b() { // from class: xk3.o
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262496s(this.f343323a, abstractC60512p, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    /* renamed from: N0 */
    public final boolean m262506N0() {
        return m262501C0() * m262502E0() >= this.f343314g.mo262429f();
    }

    @Override // xk3.InterfaceC83159d
    /* renamed from: P */
    public void mo262445P(Iterable<AbstractC83173k> iterable) {
        if (iterable.iterator().hasNext()) {
            m262518y0().compileStatement("DELETE FROM events WHERE _id in " + m262485g1(iterable)).execute();
        }
    }

    @Override // xk3.InterfaceC83159d
    /* renamed from: V */
    public AbstractC83173k mo262446V(final AbstractC60512p abstractC60512p, final AbstractC60505i abstractC60505i) {
        C72904a.m229579b("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", abstractC60512p.mo189022d(), abstractC60505i.mo188995n(), abstractC60512p.mo189020b());
        long jLongValue = ((Long) m262505L0(new b() { // from class: xk3.i0
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262473I(this.f343298a, abstractC60505i, abstractC60512p, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return AbstractC83173k.m262471a(jLongValue, abstractC60512p, abstractC60505i);
    }

    /* renamed from: V0 */
    public final List<AbstractC83173k> m262507V0(List<AbstractC83173k> list, Map<Long, Set<c>> map) {
        ListIterator<AbstractC83173k> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            AbstractC83173k next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.mo262437c()))) {
                AbstractC60505i.a aVarM189040p = next.mo262436b().m189040p();
                for (c cVar : map.get(Long.valueOf(next.mo262437c()))) {
                    aVarM189040p.m189043c(cVar.f343316a, cVar.f343317b);
                }
                listIterator.set(AbstractC83173k.m262471a(next.mo262437c(), next.mo262438d(), aVarM189040p.mo188997d()));
            }
        }
        return list;
    }

    /* renamed from: W0 */
    public final List<AbstractC83173k> m262508W0(SQLiteDatabase sQLiteDatabase, final AbstractC60512p abstractC60512p, int i14) {
        final ArrayList arrayList = new ArrayList();
        Long lM262504K0 = m262504K0(sQLiteDatabase, abstractC60512p);
        if (lM262504K0 == null) {
            return arrayList;
        }
        m262487h1(sQLiteDatabase.query(Key.EVENTS, new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lM262504K0.toString()}, null, null, null, String.valueOf(i14)), new b() { // from class: xk3.x
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262488i0(this.f343352a, arrayList, abstractC60512p, (Cursor) obj);
            }
        });
        return arrayList;
    }

    /* renamed from: Z0 */
    public final Map<Long, Set<c>> m262509Z0(SQLiteDatabase sQLiteDatabase, List<AbstractC83173k> list) {
        final HashMap map = new HashMap();
        StringBuilder sb4 = new StringBuilder("event_id IN (");
        for (int i14 = 0; i14 < list.size(); i14++) {
            sb4.append(list.get(i14).mo262437c());
            if (i14 < list.size() - 1) {
                sb4.append(',');
            }
        }
        sb4.append(')');
        m262487h1(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb4.toString(), null, null, null, null), new b() { // from class: xk3.z
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262478Z(map, (Cursor) obj);
            }
        });
        return map;
    }

    @Override // xk3.InterfaceC83157c
    /* renamed from: a */
    public void mo262439a() {
        m262505L0(new b() { // from class: xk3.q
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262489k0(this.f343327a, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // xk3.InterfaceC83159d
    /* renamed from: a0 */
    public Iterable<AbstractC60512p> mo262447a0() {
        return (Iterable) m262505L0(new b() { // from class: xk3.g0
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262499y((SQLiteDatabase) obj);
            }
        });
    }

    @Override // xk3.InterfaceC83157c
    /* renamed from: b */
    public C69025a mo262440b() {
        final C69025a.a aVarM215916e = C69025a.m215916e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (C69025a) m262505L0(new b() { // from class: xk3.t
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262491l0(this.f343332a, str, map, aVarM215916e, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // xk3.InterfaceC83159d
    /* renamed from: b0 */
    public Iterable<AbstractC83173k> mo262448b0(final AbstractC60512p abstractC60512p) {
        return (Iterable) m262505L0(new b() { // from class: xk3.m
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262482f(this.f343308a, abstractC60512p, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // xk3.InterfaceC83157c
    /* renamed from: c */
    public void mo262441c(final long j14, final C69027c.b bVar, final String str) {
        m262505L0(new b() { // from class: xk3.r
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262477Y(str, bVar, j14, (SQLiteDatabase) obj);
            }
        });
    }

    /* renamed from: c1 */
    public final void m262510c1(C69025a.a aVar, Map<String, List<C69027c>> map) {
        for (Map.Entry<String, List<C69027c>> entry : map.entrySet()) {
            aVar.m215922a(C69028d.m215937c().m215942c(entry.getKey()).m215941b(entry.getValue()).m215940a());
        }
    }

    @Override // xk3.InterfaceC83159d
    public int cleanUp() {
        final long jMo276702i = this.f343312e.mo276702i() - this.f343314g.mo262426c();
        return ((Integer) m262505L0(new b() { // from class: xk3.j0
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262480c0(this.f343302a, jMo276702i, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f343311d.close();
    }

    @Override // yk3.InterfaceC85694a
    /* renamed from: d */
    public <T> T mo262511d(InterfaceC85694a.a<T> aVar) {
        SQLiteDatabase sQLiteDatabaseM262518y0 = m262518y0();
        m262515q0(sQLiteDatabaseM262518y0);
        try {
            T tExecute = aVar.execute();
            sQLiteDatabaseM262518y0.setTransactionSuccessful();
            return tExecute;
        } finally {
            sQLiteDatabaseM262518y0.endTransaction();
        }
    }

    /* renamed from: d1 */
    public final byte[] m262512d1(long j14) {
        return (byte[]) m262487h1(m262518y0().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j14)}, null, null, "sequence_num"), new b() { // from class: xk3.b0
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262498x((Cursor) obj);
            }
        });
    }

    /* renamed from: e1 */
    public final <T> T m262513e1(d<T> dVar, b<Throwable, T> bVar) {
        long jMo276702i = this.f343313f.mo276702i();
        while (true) {
            try {
                return dVar.mo262451a();
            } catch (SQLiteDatabaseLockedException e14) {
                if (this.f343313f.mo276702i() >= this.f343314g.mo262425b() + jMo276702i) {
                    return bVar.apply(e14);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    /* renamed from: o0 */
    public final C69027c.b m262514o0(int i14) {
        C69027c.b bVar = C69027c.b.REASON_UNKNOWN;
        if (i14 == bVar.getNumber()) {
            return bVar;
        }
        C69027c.b bVar2 = C69027c.b.MESSAGE_TOO_OLD;
        if (i14 == bVar2.getNumber()) {
            return bVar2;
        }
        C69027c.b bVar3 = C69027c.b.CACHE_FULL;
        if (i14 == bVar3.getNumber()) {
            return bVar3;
        }
        C69027c.b bVar4 = C69027c.b.PAYLOAD_TOO_BIG;
        if (i14 == bVar4.getNumber()) {
            return bVar4;
        }
        C69027c.b bVar5 = C69027c.b.MAX_RETRIES_REACHED;
        if (i14 == bVar5.getNumber()) {
            return bVar5;
        }
        C69027c.b bVar6 = C69027c.b.INVALID_PAYLOD;
        if (i14 == bVar6.getNumber()) {
            return bVar6;
        }
        C69027c.b bVar7 = C69027c.b.SERVER_ERROR;
        if (i14 == bVar7.getNumber()) {
            return bVar7;
        }
        C72904a.m229578a("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i14));
        return bVar;
    }

    /* renamed from: q0 */
    public final void m262515q0(final SQLiteDatabase sQLiteDatabase) {
        m262513e1(new d() { // from class: xk3.l
            @Override // xk3.C83178m0.d
            /* renamed from: a */
            public final Object mo262451a() {
                return C83178m0.m262474J(sQLiteDatabase);
            }
        }, new b() { // from class: xk3.w
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262476Q((Throwable) obj);
            }
        });
    }

    @Override // xk3.InterfaceC83159d
    /* renamed from: s0 */
    public void mo262449s0(Iterable<AbstractC83173k> iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + m262485g1(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            m262505L0(new b() { // from class: xk3.l0
                @Override // xk3.C83178m0.b
                public final Object apply(Object obj) {
                    return C83178m0.m262495r(this.f343305a, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    /* renamed from: t0 */
    public final long m262516t0(SQLiteDatabase sQLiteDatabase, AbstractC60512p abstractC60512p) {
        Long lM262504K0 = m262504K0(sQLiteDatabase, abstractC60512p);
        if (lM262504K0 != null) {
            return lM262504K0.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", abstractC60512p.mo189020b());
        contentValues.put("priority", Integer.valueOf(C1344a.m4316a(abstractC60512p.mo189022d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (abstractC60512p.mo189021c() != null) {
            contentValues.put("extras", Base64.encodeToString(abstractC60512p.mo189021c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    /* renamed from: w0 */
    public long m262517w0() {
        return m262501C0() * m262502E0();
    }

    /* renamed from: y0 */
    public SQLiteDatabase m262518y0() {
        final C83196v0 c83196v0 = this.f343311d;
        Objects.requireNonNull(c83196v0);
        return (SQLiteDatabase) m262513e1(new d() { // from class: xk3.e0
            @Override // xk3.C83178m0.d
            /* renamed from: a */
            public final Object mo262451a() {
                return c83196v0.getWritableDatabase();
            }
        }, new b() { // from class: xk3.f0
            @Override // xk3.C83178m0.b
            public final Object apply(Object obj) {
                return C83178m0.m262490l((Throwable) obj);
            }
        });
    }

    /* renamed from: z0 */
    public final C69026b m262519z0() {
        return C69026b.m215927b().m215930b(C69029e.m215943c().m215947b(m262517w0()).m215948c(AbstractC83161e.f343293a.mo262429f()).m215946a()).m215929a();
    }
}
