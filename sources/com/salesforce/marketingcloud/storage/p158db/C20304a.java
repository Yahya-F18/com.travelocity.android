package com.salesforce.marketingcloud.storage.p158db;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.analytics.C20075b;
import com.salesforce.marketingcloud.messages.Region;
import com.salesforce.marketingcloud.storage.InterfaceC20300a;
import com.salesforce.marketingcloud.util.C20354j;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

@SuppressLint({"UnknownNullness", "Range"})
/* renamed from: com.salesforce.marketingcloud.storage.db.a */
/* loaded from: classes11.dex */
public final class C20304a extends AbstractC20305b implements InterfaceC20300a {

    /* renamed from: e */
    public static final String f69454e = "analytic_item";

    /* renamed from: f */
    static final int f69455f = 1000;

    /* renamed from: h */
    private static final String f69457h = "CREATE TABLE analytic_item (id INTEGER PRIMARY KEY AUTOINCREMENT, event_date VARCHAR, analytic_product_type INTEGER, analytic_type INTEGER, value INTEGER, ready_to_send SMALLINT, object_ids VARCHAR, enc_json_pi_payload VARCHAR, enc_json_et_payload VARCHAR, predictive_intelligence_identifier VARCHAR DEFAULT NULL);";

    /* renamed from: g */
    private static final String[] f69456g = {"id", a.f69461c, a.f69467i, a.f69462d, "value", a.f69464f, a.f69463e, a.f69466h, a.f69465g, "predictive_intelligence_identifier"};

    /* renamed from: i */
    private static final String f69458i = C20144g.m57918a("AnalyticItemDbStorage");

    /* renamed from: com.salesforce.marketingcloud.storage.db.a$a */
    public static class a {

        /* renamed from: a */
        public static final String f69459a = "id";

        /* renamed from: b */
        public static final String f69460b = "value";

        /* renamed from: c */
        public static final String f69461c = "event_date";

        /* renamed from: d */
        public static final String f69462d = "analytic_type";

        /* renamed from: e */
        public static final String f69463e = "object_ids";

        /* renamed from: f */
        public static final String f69464f = "ready_to_send";

        /* renamed from: g */
        public static final String f69465g = "enc_json_et_payload";

        /* renamed from: h */
        public static final String f69466h = "enc_json_pi_payload";

        /* renamed from: i */
        public static final String f69467i = "analytic_product_type";

        /* renamed from: j */
        public static final String f69468j = "predictive_intelligence_identifier";
    }

    public C20304a(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20300a
    /* renamed from: a */
    public void mo58720a(C20075b c20075b, @NonNull Crypto crypto) throws Exception {
        int i14 = c20075b.m57623j() == 0 ? 0 : 1;
        int iM58764h = m58764h(i14);
        if (iM58764h + 1 > 1000) {
            m58757a(iM58764h, 1000, i14);
        }
        c20075b.m57609a((int) m58771a(m58761c(c20075b, crypto)));
    }

    /* renamed from: b */
    public List<C20075b> m58765b(Cursor cursor, Crypto crypto) {
        List<C20075b> list = Collections.EMPTY_LIST;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                ArrayList arrayList = new ArrayList();
                do {
                    C20075b c20075bM58755a = m58755a(cursor, crypto);
                    if (c20075bM58755a != null) {
                        arrayList.add(c20075bM58755a);
                    } else {
                        int i14 = cursor.getInt(cursor.getColumnIndex("id"));
                        if (i14 >= 0) {
                            m58770a(m58756a("%s = ?", "id"), new String[]{String.valueOf(i14)});
                        }
                    }
                } while (cursor.moveToNext());
                list = arrayList;
            }
            cursor.close();
        }
        return list;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20300a
    @NonNull
    /* renamed from: c */
    public List<C20075b> mo58724c(@NonNull Crypto crypto) {
        return m58765b(m58775a(f69456g, m58756a("%s=? AND %s=?", a.f69467i, a.f69464f), new String[]{String.valueOf(0), "1"}, null, null, m58756a("%s ASC", "id")), crypto);
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20300a
    /* renamed from: d */
    public int mo58726d() {
        return m58764h(0);
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20300a
    /* renamed from: e */
    public int mo58727e() {
        return m58764h(1);
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20300a
    /* renamed from: g */
    public int mo58728g(int i14) {
        return m58770a(m58756a("%s = ?", a.f69467i), new String[]{String.valueOf(i14)});
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20300a
    @NonNull
    /* renamed from: h */
    public List<C20075b> mo58730h(@NonNull Crypto crypto) {
        return m58765b(m58774a(f69456g, m58756a("(%1$s=? OR %1$s=?) AND %2$s=?", a.f69462d, a.f69464f), new String[]{String.valueOf(13), String.valueOf(11), String.valueOf(0)}), crypto);
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20300a
    @NonNull
    /* renamed from: i */
    public List<C20075b> mo58731i(@NonNull Crypto crypto) {
        return m58759b(1, crypto);
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20300a
    @NonNull
    /* renamed from: o */
    public List<C20075b> mo58732o(@NonNull Crypto crypto) {
        return m58765b(m58775a(f69456g, m58756a("%s=? AND %s=?", a.f69467i, a.f69464f), new String[]{String.valueOf(1), String.valueOf(1)}, null, null, m58756a("%s ASC", a.f69461c)), crypto);
    }

    /* renamed from: a */
    private static C20075b m58755a(Cursor cursor, Crypto crypto) {
        String strDecString;
        String strOptString;
        C20075b c20075bM57603a;
        try {
            int i14 = cursor.getInt(cursor.getColumnIndex(a.f69462d));
            int i15 = cursor.getInt(cursor.getColumnIndex(a.f69467i)) == 0 ? 0 : 1;
            Date dateM59087e = C20354j.m59087e(cursor.getString(cursor.getColumnIndex(a.f69461c)));
            boolean z14 = cursor.getInt(cursor.getColumnIndex(a.f69464f)) == 1;
            List arrayList = Collections.EMPTY_LIST;
            JSONArray jSONArray = new JSONArray(cursor.getString(cursor.getColumnIndex(a.f69463e)));
            if (jSONArray.length() > 0) {
                arrayList = new ArrayList();
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    arrayList.add(jSONArray.getString(i16));
                }
            }
            List list = arrayList;
            if (crypto != null) {
                strDecString = crypto.decString(cursor.getString(cursor.getColumnIndex(a.f69465g)));
                strOptString = !TextUtils.isEmpty(strDecString) ? new JSONObject(strDecString).optString("requestId") : null;
            } else {
                strDecString = null;
                strOptString = null;
            }
            if (!TextUtils.isEmpty(strOptString)) {
                c20075bM57603a = C20075b.m57605a(dateM59087e, i15, i14, list, strOptString, z14);
            } else if (list.size() > 0) {
                c20075bM57603a = C20075b.m57606a(dateM59087e, i15, i14, (List<String>) list, z14);
            } else {
                c20075bM57603a = C20075b.m57603a(dateM59087e, i15, i14);
                c20075bM57603a.m57610a(z14);
            }
            c20075bM57603a.m57609a(cursor.getInt(cursor.getColumnIndex("id")));
            c20075bM57603a.m57612b(cursor.getInt(cursor.getColumnIndex("value")));
            c20075bM57603a.m57613b(strDecString);
            if (i15 == 1 && crypto != null) {
                c20075bM57603a.m57617d(crypto.decString(cursor.getString(cursor.getColumnIndex("predictive_intelligence_identifier"))));
                String string = cursor.getString(cursor.getColumnIndex(a.f69466h));
                if (!TextUtils.isEmpty(string)) {
                    c20075bM57603a.m57615c(crypto.decString(string));
                }
            }
            return c20075bM57603a;
        } catch (Exception e14) {
            C20144g.m57928b(f69458i, e14, "Failed to create our analytic item from storage.", new Object[0]);
            return null;
        }
    }

    /* renamed from: d */
    public static boolean m58763d(SQLiteDatabase sQLiteDatabase) throws SQLException {
        boolean zM58762c = m58762c(sQLiteDatabase);
        if (!zM58762c) {
            try {
                m58758a(sQLiteDatabase);
                m58760b(sQLiteDatabase);
                return m58762c(sQLiteDatabase);
            } catch (Exception e14) {
                C20144g.m57928b(f69458i, e14, "Unable to recover %s", f69454e);
            }
        }
        return zM58762c;
    }

    /* renamed from: h */
    private int m58764h(int i14) {
        return (int) DatabaseUtils.queryNumEntries(this.f69470c, f69454e, m58756a("%s=%s", a.f69467i, Integer.valueOf(i14)));
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20300a
    /* renamed from: b */
    public int mo58721b(int i14) {
        return m58770a(m58756a("%s = ? AND %s IN (%s)", a.f69467i, a.f69462d, TextUtils.join(",", C20075b.f68252t)), new String[]{String.valueOf(i14)});
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20300a
    /* renamed from: c */
    public boolean mo58725c(int i14) {
        return DatabaseUtils.queryNumEntries(this.f69470c, mo58766o(), m58756a("(%1$s=? OR %1$s=?) AND %2$s=? AND %3$s=? AND %4$s=?", a.f69462d, a.f69467i, "value", a.f69464f), new String[]{String.valueOf(4), String.valueOf(5), String.valueOf(i14), String.valueOf(0), String.valueOf(0)}) > 0;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20300a
    @NonNull
    /* renamed from: g */
    public List<C20075b> mo58729g(@NonNull Crypto crypto) {
        return m58759b(0, crypto);
    }

    @Override // com.salesforce.marketingcloud.storage.p158db.AbstractC20305b
    /* renamed from: o */
    public String mo58766o() {
        return f69454e;
    }

    /* renamed from: b */
    private List<C20075b> m58759b(int i14, Crypto crypto) {
        return m58765b(m58775a(f69456g, m58756a("(%1$s=? OR %1$s=?) AND %2$s=? AND %3$s=? AND %4$s=?", a.f69462d, a.f69467i, "value", a.f69464f), new String[]{String.valueOf(4), String.valueOf(5), String.valueOf(i14), String.valueOf(0), String.valueOf(0)}, null, null, m58756a("%s ASC", "id")), crypto);
    }

    /* renamed from: c */
    private static boolean m58762c(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.compileStatement(C20306c.m58782a("SELECT %s FROM %s", TextUtils.join(",", f69456g), f69454e));
            return true;
        } catch (Exception e14) {
            C20144g.m57938e(f69458i, e14, "%s is invalid", f69454e);
            return false;
        }
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20300a
    /* renamed from: a */
    public int mo58719a(String[] strArr) {
        return m58781i(m58756a("%s IN (%s)", "id", TextUtils.join(",", strArr)));
    }

    /* renamed from: c */
    private static ContentValues m58761c(@NonNull C20075b c20075b, @NonNull Crypto crypto) throws Exception {
        String strEncString;
        ContentValues contentValues = new ContentValues();
        contentValues.put(a.f69461c, C20354j.m59071a(c20075b.m57611b()));
        contentValues.put(a.f69467i, Integer.valueOf(c20075b.m57623j()));
        contentValues.put(a.f69462d, Integer.valueOf(c20075b.m57608a()));
        contentValues.put("value", Integer.valueOf(c20075b.m57620g()));
        contentValues.put(a.f69464f, Integer.valueOf(c20075b.m57621h() ? 1 : 0));
        contentValues.put(a.f69463e, new JSONArray((Collection) c20075b.m57622i()).toString());
        if (c20075b.m57614c() != null) {
            contentValues.put(a.f69465g, crypto.encString(c20075b.m57614c()));
        }
        if (c20075b.m57623j() == 1) {
            contentValues.put("predictive_intelligence_identifier", crypto.encString(c20075b.m57619f()));
            strEncString = crypto.encString(c20075b.m57618e());
        } else {
            strEncString = null;
            contentValues.put("predictive_intelligence_identifier", (String) null);
        }
        contentValues.put(a.f69466h, strEncString);
        return contentValues;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20300a
    /* renamed from: a */
    public int mo58718a(int i14) {
        return m58770a(m58756a("%s = ? AND %s NOT IN (%s)", a.f69467i, a.f69462d, TextUtils.join(",", C20075b.f68252t)), new String[]{String.valueOf(i14)});
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20300a
    @NonNull
    /* renamed from: b */
    public List<C20075b> mo58723b(@NonNull Region region, @NonNull Crypto crypto) {
        return m58765b(m58774a(f69456g, m58756a("(%1$s=? OR %1$s=?) AND %2$s LIKE ? AND %3$s=?", a.f69462d, a.f69463e, a.f69464f), new String[]{String.valueOf(13), String.valueOf(11), m58756a("%%%s%%", region.m58355id()), String.valueOf(0)}), crypto);
    }

    /* renamed from: a */
    public static void m58758a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS analytic_item");
    }

    /* renamed from: b */
    public static void m58760b(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL(f69457h);
    }

    /* renamed from: a */
    public static String m58756a(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, str, objArr);
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20300a
    /* renamed from: b */
    public int mo58722b(C20075b c20075b, @NonNull Crypto crypto) throws Exception {
        return m58768a(m58761c(c20075b, crypto), m58756a("%s = ?", "id"), new String[]{String.valueOf(c20075b.m57616d())});
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20300a
    /* renamed from: a */
    public int mo58717a() {
        try {
            return m58770a("analytic_product_type =? AND event_date <= ?", new String[]{String.valueOf(1), C20354j.m59071a(new Date(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(14L)))});
        } catch (Exception e14) {
            C20144g.m57928b(f69458i, e14, "Unable to purge old analytic data.", new Object[0]);
            return 0;
        }
    }

    /* renamed from: a */
    private void m58757a(int i14, int i15, int i16) throws Exception {
        m58781i(m58756a("%s IN ( SELECT %s FROM %s WHERE %s=%d ORDER BY %s ASC LIMIT %d )", "id", "id", f69454e, a.f69467i, Integer.valueOf(i16), "id", Integer.valueOf((i14 + 1) - i15)));
    }
}
