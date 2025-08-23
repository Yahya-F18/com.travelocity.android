package com.salesforce.marketingcloud.storage.p158db;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.internal.C20152a;
import com.salesforce.marketingcloud.messages.iam.InAppMessage;
import com.salesforce.marketingcloud.storage.InterfaceC20330e;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

@SuppressLint({"UnknownNullness", "Range"})
/* renamed from: com.salesforce.marketingcloud.storage.db.f */
/* loaded from: classes11.dex */
public class C20309f extends AbstractC20305b implements InterfaceC20330e {

    /* renamed from: e */
    public static final String f69476e = "in_app_messages";

    /* renamed from: f */
    public static final String f69477f = "iam_state";

    /* renamed from: g */
    public static final String f69478g = "iam_view";

    /* renamed from: h */
    public static final String f69479h = "iam_state_init";

    /* renamed from: i */
    private static final String f69480i = C20144g.m57918a("InAppMessageDbStorage");

    /* renamed from: j */
    private static final String f69481j = "id IN (%s) AND (display_count < display_limit) AND (start_date IS NULL OR start_date < ?) AND (end_date IS NULL OR end_date > ?) ORDER BY   priority ASC,  modified_date DESC LIMIT 1";

    public C20309f(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    /* renamed from: b */
    private static void m58805b(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TRIGGER iam_state_init AFTER INSERT ON in_app_messages BEGIN INSERT INTO iam_state (id) VALUES (NEW.id); END;");
    }

    /* renamed from: c */
    private static void m58806c(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE VIEW iam_view AS SELECT in_app_messages.id,in_app_messages.priority,in_app_messages.start_date,in_app_messages.end_date,in_app_messages.modified_date,in_app_messages.display_limit,in_app_messages.message_json,iam_state.display_count FROM in_app_messages INNER JOIN iam_state ON iam_state.id = in_app_messages.id;");
    }

    /* renamed from: d */
    private static void m58807d(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TABLE in_app_messages(id TEXT PRIMARY KEY, priority INTEGER DEFAULT 999, start_date INTEGER DEFAULT NULL, end_date INTEGER DEFAULT NULL, modified_date INTEGER DEFAULT NULL, display_limit INTEGER DEFAULT 1, media_url TEXT DEFAULT NULL, message_json TEXT);");
    }

    /* renamed from: e */
    public static void m58808e(SQLiteDatabase sQLiteDatabase) throws SQLException {
        m58811h(sQLiteDatabase);
        m58809f(sQLiteDatabase);
        m58810g(sQLiteDatabase);
        sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS iam_state_init");
    }

    /* renamed from: f */
    private static void m58809f(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS iam_state");
    }

    /* renamed from: g */
    private static void m58810g(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("DROP VIEW IF EXISTS iam_view");
    }

    /* renamed from: h */
    private static void m58811h(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS in_app_messages");
    }

    /* renamed from: i */
    public static void m58812i(SQLiteDatabase sQLiteDatabase) throws SQLException {
        m58807d(sQLiteDatabase);
        m58802a(sQLiteDatabase);
        m58805b(sQLiteDatabase);
        m58806c(sQLiteDatabase);
    }

    /* renamed from: j */
    private static boolean m58813j(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.compileStatement("SELECT id,display_count FROM iam_state");
            return false;
        } catch (Exception e14) {
            C20144g.m57938e(f69480i, e14, "%s is invalid", f69477f);
            return true;
        }
    }

    /* renamed from: k */
    private static boolean m58814k(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.compileStatement("SELECT id,priority,start_date,end_date,modified_date,display_limit,media_url,message_json FROM in_app_messages");
            return false;
        } catch (Exception e14) {
            C20144g.m57938e(f69480i, e14, "%s is invalid", f69476e);
            return true;
        }
    }

    /* renamed from: l */
    private static boolean m58815l(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.compileStatement("SELECT id,priority,start_date,end_date,modified_date,display_limit,message_json,display_count FROM iam_view");
            return false;
        } catch (Exception e14) {
            C20144g.m57938e(f69480i, e14, "%s is invalid", f69478g);
            return true;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|2|(5:4|60|5|11|(1:13))|16|(5:18|58|19|25|(1:27)(1:28))(1:31)|32|(4:66|34|38|(1:40))|41|(4:64|43|47|(1:49))(2:(0)|55)|56|51|55|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ac, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ad, code lost:
    
        com.salesforce.marketingcloud.C20144g.m57928b(com.salesforce.marketingcloud.storage.p158db.C20309f.f69480i, r8, "Unable to correct relationship between iam data and iam state.", new java.lang.Object[0]);
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m58816m(android.database.sqlite.SQLiteDatabase r8) throws android.database.SQLException {
        /*
            boolean r0 = m58814k(r8)
            java.lang.String r1 = "Unable to recover %s"
            r2 = 0
            if (r0 == 0) goto L32
            r8.beginTransaction()
            m58811h(r8)     // Catch: java.lang.Throwable -> L16 java.lang.Exception -> L18
            m58807d(r8)     // Catch: java.lang.Throwable -> L16 java.lang.Exception -> L18
            r8.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L16 java.lang.Exception -> L18
            goto L24
        L16:
            r0 = move-exception
            goto L2e
        L18:
            r0 = move-exception
            java.lang.String r3 = com.salesforce.marketingcloud.storage.p158db.C20309f.f69480i     // Catch: java.lang.Throwable -> L16
            java.lang.String r4 = "in_app_messages"
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Throwable -> L16
            com.salesforce.marketingcloud.C20144g.m57928b(r3, r0, r1, r4)     // Catch: java.lang.Throwable -> L16
        L24:
            r8.endTransaction()
            boolean r0 = m58814k(r8)
            if (r0 == 0) goto L32
            return r2
        L2e:
            r8.endTransaction()
            throw r0
        L32:
            boolean r0 = m58813j(r8)
            r3 = 1
            if (r0 == 0) goto L64
            r8.beginTransaction()
            m58809f(r8)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            m58802a(r8)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r8.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            goto L54
        L46:
            r0 = move-exception
            goto L60
        L48:
            r0 = move-exception
            java.lang.String r4 = com.salesforce.marketingcloud.storage.p158db.C20309f.f69480i     // Catch: java.lang.Throwable -> L46
            java.lang.String r5 = "iam_state"
            java.lang.Object[] r5 = new java.lang.Object[]{r5}     // Catch: java.lang.Throwable -> L46
            com.salesforce.marketingcloud.C20144g.m57928b(r4, r0, r1, r5)     // Catch: java.lang.Throwable -> L46
        L54:
            r8.endTransaction()
            boolean r0 = m58813j(r8)
            if (r0 == 0) goto L5e
            return r2
        L5e:
            r0 = r3
            goto L65
        L60:
            r8.endTransaction()
            throw r0
        L64:
            r0 = r2
        L65:
            boolean r4 = m58815l(r8)
            if (r4 == 0) goto L85
            m58810g(r8)     // Catch: java.lang.Exception -> L72
            m58806c(r8)     // Catch: java.lang.Exception -> L72
            goto L7e
        L72:
            r4 = move-exception
            java.lang.String r5 = com.salesforce.marketingcloud.storage.p158db.C20309f.f69480i
            java.lang.String r6 = "iam_view"
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            com.salesforce.marketingcloud.C20144g.m57928b(r5, r4, r1, r6)
        L7e:
            boolean r4 = m58815l(r8)
            if (r4 == 0) goto L85
            return r2
        L85:
            java.lang.String r4 = "trigger"
            java.lang.String r5 = "iam_state_init"
            boolean r6 = com.salesforce.marketingcloud.storage.p158db.C20306c.m58783a(r8, r4, r5)
            if (r6 == 0) goto La4
            m58805b(r8)     // Catch: java.lang.Exception -> L93
            goto L9d
        L93:
            r0 = move-exception
            java.lang.String r6 = com.salesforce.marketingcloud.storage.p158db.C20309f.f69480i
            java.lang.Object[] r7 = new java.lang.Object[]{r5}
            com.salesforce.marketingcloud.C20144g.m57928b(r6, r0, r1, r7)
        L9d:
            boolean r0 = com.salesforce.marketingcloud.storage.p158db.C20306c.m58783a(r8, r4, r5)
            if (r0 == 0) goto La6
            return r2
        La4:
            if (r0 == 0) goto Lb6
        La6:
            java.lang.String r0 = "INSERT OR IGNORE INTO iam_state(id) SELECT id FROM in_app_messages;"
            r8.execSQL(r0)     // Catch: java.lang.Exception -> Lac
            goto Lb6
        Lac:
            r8 = move-exception
            java.lang.String r0 = com.salesforce.marketingcloud.storage.p158db.C20309f.f69480i
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.String r2 = "Unable to correct relationship between iam data and iam state."
            com.salesforce.marketingcloud.C20144g.m57928b(r0, r8, r2, r1)
        Lb6:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.salesforce.marketingcloud.storage.p158db.C20309f.m58816m(android.database.sqlite.SQLiteDatabase):boolean");
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20330e
    /* renamed from: a */
    public int mo58817a(@NonNull InAppMessage inAppMessage, @NonNull Crypto crypto) throws Exception {
        ContentValues contentValuesM58803b = m58803b(inAppMessage, crypto);
        if (this.f69470c.update(f69476e, contentValuesM58803b, "id = ?", new String[]{inAppMessage.m58415id()}) != 0) {
            return 2;
        }
        this.f69470c.insert(f69476e, null, contentValuesM58803b);
        return 1;
    }

    @Override // com.salesforce.marketingcloud.storage.p158db.AbstractC20305b
    /* renamed from: o */
    public String mo58766o() {
        return null;
    }

    /* renamed from: a */
    private static void m58802a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TABLE iam_state(id TEXT PRIMARY KEY, display_count integer default 0, FOREIGN KEY (id) REFERENCES in_app_messages(id) ON DELETE CASCADE);");
    }

    /* renamed from: b */
    private static InAppMessage m58804b(@NonNull Cursor cursor, @NonNull Crypto crypto) {
        try {
            return new InAppMessage(new JSONObject(crypto.decString(cursor.getString(cursor.getColumnIndex("message_json")))));
        } catch (Exception e14) {
            C20144g.m57928b(f69480i, e14, "Unable to retrieve InAppMessage from db cursor", new Object[0]);
            return null;
        }
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20330e
    @NonNull
    /* renamed from: d */
    public JSONArray mo58823d(@NonNull Crypto crypto) {
        JSONArray jSONArray = new JSONArray();
        Cursor cursorM58772a = m58772a(f69478g, new String[]{"message_json", "display_count"}, null, null);
        if (cursorM58772a == null) {
            return jSONArray;
        }
        try {
            if (cursorM58772a.moveToFirst()) {
                int columnIndex = cursorM58772a.getColumnIndex("message_json");
                int columnIndex2 = cursorM58772a.getColumnIndex("display_count");
                do {
                    try {
                        JSONObject jSONObject = new JSONObject(crypto.decString(cursorM58772a.getString(columnIndex)));
                        jSONObject.put("displayCount", cursorM58772a.getInt(columnIndex2));
                        jSONArray.put(jSONObject);
                    } catch (Exception e14) {
                        C20144g.m57928b(f69480i, e14, "Unable to read message information from cursor.", new Object[0]);
                    }
                } while (cursorM58772a.moveToNext());
            }
            return jSONArray;
        } finally {
            cursorM58772a.close();
        }
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20330e
    @NonNull
    /* renamed from: e */
    public List<String> mo58824e(@NonNull Crypto crypto) {
        ArrayList arrayList = null;
        Cursor cursorM58772a = m58772a(f69476e, new String[]{"media_url"}, "media_url IS NOT NULL", null);
        try {
            if (cursorM58772a.moveToFirst()) {
                arrayList = new ArrayList(cursorM58772a.getCount());
                do {
                    String strM58801a = m58801a(cursorM58772a, crypto);
                    if (strM58801a != null) {
                        arrayList.add(strM58801a);
                    }
                } while (cursorM58772a.moveToNext());
            }
            cursorM58772a.close();
            return arrayList != null ? arrayList : Collections.EMPTY_LIST;
        } catch (Throwable th4) {
            cursorM58772a.close();
            throw th4;
        }
    }

    /* renamed from: a */
    private static String m58801a(@NonNull Cursor cursor, @NonNull Crypto crypto) {
        try {
            return crypto.decString(cursor.getString(cursor.getColumnIndex("media_url")));
        } catch (Exception e14) {
            C20144g.m57928b(f69480i, e14, "Unable to retrieve media_url from db cursor", new Object[0]);
            return null;
        }
    }

    /* renamed from: b */
    private static ContentValues m58803b(InAppMessage inAppMessage, @NonNull Crypto crypto) throws Exception {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", inAppMessage.m58415id());
        contentValues.put("priority", Integer.valueOf(inAppMessage.priority()));
        contentValues.put(C20312i.a.f69505h, inAppMessage.startDateUtc() != null ? Long.valueOf(inAppMessage.startDateUtc().getTime()) : null);
        contentValues.put(C20312i.a.f69506i, inAppMessage.endDateUtc() != null ? Long.valueOf(inAppMessage.endDateUtc().getTime()) : null);
        contentValues.put("modified_date", Long.valueOf(inAppMessage.modifiedDateUtc().getTime()));
        contentValues.put("display_limit", Integer.valueOf(inAppMessage.displayLimit()));
        InAppMessage.Media media = inAppMessage.media();
        if (media != null && !TextUtils.isEmpty(media.url())) {
            contentValues.put("media_url", crypto.encString(media.url()));
        }
        contentValues.put("message_json", crypto.encString(C20152a.m58047b(inAppMessage).toString()));
        return contentValues;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20330e
    /* renamed from: a */
    public InAppMessage mo58819a(@NonNull String str, @NonNull Crypto crypto) {
        Cursor cursorM58772a = m58772a(f69476e, new String[]{"message_json"}, "id = ?", new String[]{str});
        if (cursorM58772a != null) {
            inAppMessageM58804b = cursorM58772a.moveToFirst() ? m58804b(cursorM58772a, crypto) : null;
            cursorM58772a.close();
        }
        return inAppMessageM58804b;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20330e
    /* renamed from: b */
    public void mo58822b(@NonNull String str, int i14) throws SQLException {
        if (str == null || i14 < 0) {
            return;
        }
        this.f69470c.execSQL("UPDATE iam_state SET display_count = MAX(display_count, ?) WHERE id = ?", new Object[]{Integer.valueOf(i14), str});
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20330e
    /* renamed from: a */
    public void mo58821a(@NonNull InAppMessage inAppMessage) throws SQLException {
        if (inAppMessage != null) {
            this.f69470c.execSQL("UPDATE iam_state SET display_count = display_count + 1 WHERE id = ?", new String[]{inAppMessage.m58415id()});
        }
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20330e
    /* renamed from: a */
    public int mo58818a(@NonNull Collection<String> collection) {
        if (collection.size() == 0) {
            return this.f69470c.delete(f69476e, null, null);
        }
        try {
            return m58769a(f69476e, collection);
        } catch (SQLException unused) {
            C20144g.m57937e(f69480i, "Unable to clean up %s table.", f69476e);
            return 0;
        }
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20330e
    /* renamed from: a */
    public InAppMessage mo58820a(@NonNull Collection<String> collection, @NonNull Crypto crypto) throws SQLException {
        if (collection.size() > 0) {
            this.f69470c.beginTransaction();
            m58778b(f69478g, collection);
            String strM58782a = C20306c.m58782a(f69481j, C20306c.m58782a("SELECT %1$s.id FROM %1$s LEFT JOIN tmp_%1$s ON %1$s.id = tmp_%1$s.id WHERE tmp_%1$s.id IS NOT NULL", f69478g));
            String strValueOf = String.valueOf(System.currentTimeMillis());
            Cursor cursorM58772a = m58772a(f69478g, new String[]{"message_json"}, strM58782a, new String[]{strValueOf, strValueOf});
            if (cursorM58772a != null) {
                inAppMessageM58804b = cursorM58772a.moveToFirst() ? m58804b(cursorM58772a, crypto) : null;
                cursorM58772a.close();
            }
            m58780h(f69478g);
            this.f69470c.setTransactionSuccessful();
            this.f69470c.endTransaction();
        }
        return inAppMessageM58804b;
    }
}
