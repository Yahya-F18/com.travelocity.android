package com.salesforce.marketingcloud.storage.p158db;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.messages.inbox.InboxMessage;
import com.salesforce.marketingcloud.storage.InterfaceC20333f;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@SuppressLint({"UnknownNullness", "Range"})
/* renamed from: com.salesforce.marketingcloud.storage.db.g */
/* loaded from: classes11.dex */
public final class C20310g extends AbstractC20305b implements InterfaceC20333f {

    /* renamed from: e */
    public static final String f69482e = "inbox_messages";

    /* renamed from: f */
    private static final String f69483f = "(start_date IS NULL OR start_date<?) AND (end_date IS NULL OR end_date>?)";

    /* renamed from: g */
    static final String f69484g = C20144g.m57918a("InboxMessageDbStorage");

    /* renamed from: h */
    private static final String[] f69485h = {"id", C20312i.a.f69505h, "is_deleted", "is_read", "message_hash", "is_dirty"};

    /* renamed from: com.salesforce.marketingcloud.storage.db.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f69486a;

        static {
            int[] iArr = new int[InterfaceC20333f.a.values().length];
            f69486a = iArr;
            try {
                iArr[InterfaceC20333f.a.READ.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69486a[InterfaceC20333f.a.UNREAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69486a[InterfaceC20333f.a.DELETED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f69486a[InterfaceC20333f.a.NOT_DELETED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C20310g(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    /* renamed from: b */
    public static void m58828b(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TABLE inbox_messages(id TEXT PRIMARY KEY, start_date INTEGER DEFAULT NULL, end_date INTEGER DEFAULT NULL, is_deleted INTEGER DEFAULT 0, is_read INTEGER DEFAULT 0, is_dirty INTEGER DEFAULT 0, message_hash TEXT DEFAULT NULL, message_json TEXT);");
    }

    /* renamed from: c */
    private static boolean m58831c(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.compileStatement("SELECT id,start_date,end_date,is_deleted,is_read,is_dirty,message_hash,message_json FROM inbox_messages");
            return true;
        } catch (Exception e14) {
            C20144g.m57938e(f69484g, e14, "%s is invalid", f69482e);
            return false;
        }
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20333f
    /* renamed from: a */
    public void mo58837a(@NonNull InboxMessage inboxMessage, @NonNull Crypto crypto) {
        ContentValues contentValuesM58784a = C20307d.m58784a(inboxMessage, crypto);
        if (m58768a(contentValuesM58784a, "id = ?", new String[]{inboxMessage.m58519id()}) == 0) {
            m58771a(contentValuesM58784a);
        }
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20333f
    /* renamed from: d */
    public void mo58841d(@NonNull String str) throws SQLException {
        String strValueOf = String.valueOf(System.currentTimeMillis());
        this.f69470c.execSQL("UPDATE inbox_messages SET   is_read = 1,  is_dirty = CASE WHEN is_dirty=1 OR is_deleted=0 THEN 1 ELSE 0 END WHERE   id=? AND (start_date IS NULL OR start_date<?) AND (end_date IS NULL OR end_date>?) AND is_read=0", new String[]{str, strValueOf, strValueOf});
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20333f
    /* renamed from: e */
    public boolean mo58842e(@NonNull String str) {
        return DatabaseUtils.queryNumEntries(this.f69470c, f69482e, "id=?", new String[]{str}) > 0;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20333f
    /* renamed from: f */
    public InterfaceC20333f.b mo58843f(@NonNull String str) {
        Cursor cursorM58774a = m58774a(f69485h, "id=?", new String[]{str});
        if (cursorM58774a != null) {
            bVarM58825a = cursorM58774a.moveToFirst() ? m58825a(cursorM58774a) : null;
            cursorM58774a.close();
        }
        return bVarM58825a;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20333f
    /* renamed from: h */
    public int mo58844h() {
        return m58781i(null);
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20333f
    @NonNull
    /* renamed from: i */
    public List<InterfaceC20333f.b> mo58845i() {
        ArrayList arrayList = null;
        Cursor cursorM58774a = m58774a(f69485h, "is_dirty=1", (String[]) null);
        if (cursorM58774a != null) {
            if (cursorM58774a.moveToFirst()) {
                ArrayList arrayList2 = new ArrayList(cursorM58774a.getCount());
                do {
                    arrayList2.add(m58825a(cursorM58774a));
                } while (cursorM58774a.moveToNext());
                arrayList = arrayList2;
            }
            cursorM58774a.close();
        }
        return arrayList != null ? arrayList : Collections.EMPTY_LIST;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20333f
    /* renamed from: j */
    public void mo58846j() throws SQLException {
        String strValueOf = String.valueOf(System.currentTimeMillis());
        this.f69470c.execSQL("UPDATE inbox_messages SET   is_read = 1,  is_dirty = CASE WHEN is_dirty=1 OR is_deleted=0 THEN 1 ELSE 0 END WHERE (start_date IS NULL OR start_date<?) AND (end_date IS NULL OR end_date>?) AND is_read=0", new String[]{strValueOf, strValueOf});
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20333f
    @NonNull
    /* renamed from: n */
    public List<InboxMessage> mo58847n(@NonNull Crypto crypto) {
        return m58826a(m58774a((String[]) null, (String) null, (String[]) null), crypto);
    }

    @Override // com.salesforce.marketingcloud.storage.p158db.AbstractC20305b
    /* renamed from: o */
    public String mo58766o() {
        return f69482e;
    }

    /* renamed from: a */
    public static void m58827a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS inbox_messages");
    }

    /* renamed from: d */
    public static boolean m58832d(SQLiteDatabase sQLiteDatabase) throws SQLException {
        boolean zM58831c = m58831c(sQLiteDatabase);
        if (!zM58831c) {
            try {
                m58827a(sQLiteDatabase);
                m58828b(sQLiteDatabase);
                return m58831c(sQLiteDatabase);
            } catch (Exception e14) {
                C20144g.m57928b(f69484g, e14, "Unable to recover %s", f69482e);
            }
        }
        return zM58831c;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20333f
    /* renamed from: b */
    public void mo58838b() {
        ContentValues contentValues = new ContentValues(2);
        contentValues.put("is_dirty", (Integer) 1);
        contentValues.put("is_deleted", (Integer) 1);
        String strValueOf = String.valueOf(System.currentTimeMillis());
        m58768a(contentValues, "(start_date IS NULL OR start_date<?) AND (end_date IS NULL OR end_date>?) AND is_deleted=0", new String[]{strValueOf, strValueOf});
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20333f
    /* renamed from: c */
    public void mo58840c(@NonNull String str) {
        ContentValues contentValues = new ContentValues(2);
        contentValues.put("is_dirty", (Integer) 1);
        contentValues.put("is_deleted", (Integer) 1);
        String strValueOf = String.valueOf(System.currentTimeMillis());
        m58768a(contentValues, "id=? AND (start_date IS NULL OR start_date<?) AND (end_date IS NULL OR end_date>?) AND is_deleted=0", new String[]{str, strValueOf, strValueOf});
    }

    /* renamed from: c */
    private static String m58830c(InterfaceC20333f.a aVar) {
        String str;
        StringBuilder sb4 = new StringBuilder(101);
        sb4.append(f69483f);
        int i14 = a.f69486a[aVar.ordinal()];
        if (i14 == 1 || i14 == 2) {
            str = " AND is_read=? AND is_deleted=?";
        } else {
            if (i14 != 3 && i14 != 4) {
                throw new IllegalArgumentException("Unknown MessageStatus while getting message counts.");
            }
            str = " AND is_deleted=?";
        }
        sb4.append(str);
        return sb4.toString();
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20333f
    /* renamed from: a */
    public InboxMessage mo58835a(@NonNull String str, @NonNull Crypto crypto) {
        Cursor cursorM58776a = m58776a(null, "id=?", new String[]{str}, null, null, null, "1");
        if (cursorM58776a != null) {
            inboxMessageM58785a = cursorM58776a.moveToFirst() ? C20307d.m58785a(cursorM58776a, crypto) : null;
            cursorM58776a.close();
        }
        return inboxMessageM58785a;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20333f
    /* renamed from: b */
    public void mo58839b(@NonNull String[] strArr) {
        if (strArr.length > 0) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_dirty", (Integer) 0);
            try {
                m58777a(contentValues, Arrays.asList(strArr));
            } catch (Exception unused) {
                C20144g.m57937e(f69484g, "Unable to update %s table.", mo58766o());
            }
        }
    }

    /* renamed from: b */
    private static String[] m58829b(InterfaceC20333f.a aVar) {
        String strValueOf = String.valueOf(System.currentTimeMillis());
        int i14 = a.f69486a[aVar.ordinal()];
        if (i14 == 1 || i14 == 2) {
            return new String[]{strValueOf, strValueOf, aVar != InterfaceC20333f.a.READ ? "0" : "1", "0"};
        }
        if (i14 == 3 || i14 == 4) {
            return new String[]{strValueOf, strValueOf, aVar != InterfaceC20333f.a.DELETED ? "0" : "1"};
        }
        throw new IllegalArgumentException("Unknown MessageStatus while getting message counts.");
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20333f
    /* renamed from: a */
    public int mo58833a(@NonNull InterfaceC20333f.a aVar) {
        return (int) DatabaseUtils.queryNumEntries(this.f69470c, f69482e, m58830c(aVar), m58829b(aVar));
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20333f
    @NonNull
    /* renamed from: a */
    public List<InboxMessage> mo58836a(@NonNull Crypto crypto, InterfaceC20333f.a aVar) {
        return m58826a(m58775a(null, m58830c(aVar), m58829b(aVar), null, null, "IFNULL(start_date, " + System.currentTimeMillis() + ") DESC"), crypto);
    }

    @NonNull
    /* renamed from: a */
    private static List<InboxMessage> m58826a(@NonNull Cursor cursor, @NonNull Crypto crypto) {
        List<InboxMessage> list = Collections.EMPTY_LIST;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                ArrayList arrayList = new ArrayList();
                do {
                    InboxMessage inboxMessageM58785a = C20307d.m58785a(cursor, crypto);
                    if (inboxMessageM58785a != null) {
                        arrayList.add(inboxMessageM58785a);
                    }
                } while (cursor.moveToNext());
                list = arrayList;
            }
            cursor.close();
        }
        return list;
    }

    @NonNull
    /* renamed from: a */
    private static InterfaceC20333f.b m58825a(@NonNull Cursor cursor) {
        boolean z14;
        boolean z15;
        int columnIndex = cursor.getColumnIndex(C20312i.a.f69505h);
        String string = cursor.getString(cursor.getColumnIndex("id"));
        String string2 = cursor.getString(cursor.getColumnIndex("message_hash"));
        Date date = cursor.isNull(columnIndex) ? null : new Date(cursor.getLong(columnIndex));
        boolean z16 = false;
        boolean z17 = true;
        if (cursor.getInt(cursor.getColumnIndex("is_read")) == 1) {
            z14 = false;
            z16 = true;
        } else {
            z14 = false;
        }
        if (cursor.getInt(cursor.getColumnIndex("is_deleted")) == 1) {
            z15 = true;
        } else {
            z15 = true;
            z17 = z14;
        }
        if (cursor.getInt(cursor.getColumnIndex("is_dirty")) != z15) {
            z15 = z14;
        }
        return new InterfaceC20333f.b(string, string2, date, z16, z17, z15);
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20333f
    /* renamed from: a */
    public int mo58834a(@NonNull List<String> list) {
        if (list.size() == 0) {
            return m58770a((String) null, (String[]) null);
        }
        try {
            return m58769a(mo58766o(), list);
        } catch (Exception unused) {
            C20144g.m57937e(f69484g, "Unable to clean up %s table.", this.mo58766o());
            return 0;
        }
    }
}
