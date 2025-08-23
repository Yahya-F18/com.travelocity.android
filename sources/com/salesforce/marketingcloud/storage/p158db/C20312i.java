package com.salesforce.marketingcloud.storage.p158db;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.internal.C20157f;
import com.salesforce.marketingcloud.messages.Message;
import com.salesforce.marketingcloud.storage.InterfaceC20336i;
import com.salesforce.marketingcloud.util.C20354j;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.storage.db.i */
/* loaded from: classes11.dex */
public final class C20312i extends AbstractC20305b implements InterfaceC20336i {

    /* renamed from: e */
    public static final String f69494e = "messages";

    /* renamed from: g */
    private static final String f69496g = "CREATE TABLE messages (id VARCHAR PRIMARY KEY, title VARCHAR, alert VARCHAR, sound VARCHAR, mediaUrl VARCHAR, mediaAlt VARCHAR, open_direct VARCHAR, start_date VARCHAR, end_date VARCHAR, message_type INTEGER, content_type INTEGER, url VARCHAR, custom VARCHAR, keys VARCHAR, period_show_count INTEGER, last_shown_date VARCHAR, next_allowed_show VARCHAR, show_count INTEGER, message_limit INTEGER, rolling_period SMALLINT, period_type INTEGER, number_of_periods INTEGER, messages_per_period INTEGER, proximity INTEGER, notify_id INTEGER );";

    /* renamed from: f */
    private static final String[] f69495f = {"id", "title", "alert", "sound", a.f69502e, a.f69503f, a.f69504g, a.f69505h, a.f69506i, a.f69507j, a.f69508k, "url", a.f69510m, a.f69511n, a.f69512o, a.f69514q, a.f69515r, a.f69513p, a.f69516s, a.f69517t, a.f69518u, a.f69519v, a.f69520w, a.f69521x, a.f69522y};

    /* renamed from: h */
    private static final String f69497h = C20144g.m57918a("MessageDbStorage");

    /* renamed from: com.salesforce.marketingcloud.storage.db.i$a */
    public static class a {

        /* renamed from: a */
        public static final String f69498a = "id";

        /* renamed from: b */
        public static final String f69499b = "title";

        /* renamed from: c */
        public static final String f69500c = "alert";

        /* renamed from: d */
        public static final String f69501d = "sound";

        /* renamed from: e */
        public static final String f69502e = "mediaUrl";

        /* renamed from: f */
        public static final String f69503f = "mediaAlt";

        /* renamed from: g */
        public static final String f69504g = "open_direct";

        /* renamed from: h */
        public static final String f69505h = "start_date";

        /* renamed from: i */
        public static final String f69506i = "end_date";

        /* renamed from: j */
        public static final String f69507j = "message_type";

        /* renamed from: k */
        public static final String f69508k = "content_type";

        /* renamed from: l */
        public static final String f69509l = "url";

        /* renamed from: m */
        public static final String f69510m = "custom";

        /* renamed from: n */
        public static final String f69511n = "keys";

        /* renamed from: o */
        public static final String f69512o = "period_show_count";

        /* renamed from: p */
        public static final String f69513p = "show_count";

        /* renamed from: q */
        public static final String f69514q = "last_shown_date";

        /* renamed from: r */
        public static final String f69515r = "next_allowed_show";

        /* renamed from: s */
        public static final String f69516s = "message_limit";

        /* renamed from: t */
        public static final String f69517t = "rolling_period";

        /* renamed from: u */
        public static final String f69518u = "period_type";

        /* renamed from: v */
        public static final String f69519v = "number_of_periods";

        /* renamed from: w */
        public static final String f69520w = "messages_per_period";

        /* renamed from: x */
        public static final String f69521x = "proximity";

        /* renamed from: y */
        public static final String f69522y = "notify_id";
    }

    public C20312i(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    /* renamed from: c */
    private static boolean m58860c(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.compileStatement(C20306c.m58782a("SELECT %s FROM %s", TextUtils.join(",", f69495f), f69494e));
            return true;
        } catch (Exception e14) {
            C20144g.m57938e(f69497h, e14, "%s is invalid", f69494e);
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m58861d(SQLiteDatabase sQLiteDatabase) throws SQLException {
        boolean zM58860c = m58860c(sQLiteDatabase);
        if (!zM58860c) {
            try {
                m58857a(sQLiteDatabase);
                m58859b(sQLiteDatabase);
                return m58860c(sQLiteDatabase);
            } catch (Exception e14) {
                C20144g.m57928b(f69497h, e14, "Unable to recover %s", f69494e);
            }
        }
        return zM58860c;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20336i
    /* renamed from: a */
    public void mo58866a(@NonNull Message message, @NonNull Crypto crypto) throws Exception {
        ContentValues contentValuesM58858b = m58858b(message, crypto);
        if (m58768a(contentValuesM58858b, m58855a("%s = ?", "id"), new String[]{message.m58349id()}) == 0) {
            m58771a(contentValuesM58858b);
        }
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20336i
    @NonNull
    /* renamed from: b */
    public List<Message> mo58867b(@NonNull Crypto crypto) {
        List<Message> list = Collections.EMPTY_LIST;
        Cursor cursorM58773a = m58773a(f69495f, m58856a(5));
        if (cursorM58773a != null) {
            if (cursorM58773a.moveToFirst()) {
                ArrayList arrayList = new ArrayList(cursorM58773a.getCount());
                do {
                    Message messageM58787b = C20307d.m58787b(cursorM58773a, crypto);
                    if (messageM58787b != null) {
                        arrayList.add(messageM58787b);
                    }
                } while (cursorM58773a.moveToNext());
                list = arrayList;
            }
            cursorM58773a.close();
        }
        return list;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20336i
    /* renamed from: e */
    public int mo58868e(int i14) {
        return m58770a(m58855a("%s = ?", a.f69507j), new String[]{String.valueOf(i14)});
    }

    @Override // com.salesforce.marketingcloud.storage.p158db.AbstractC20305b
    /* renamed from: o */
    public String mo58766o() {
        return f69494e;
    }

    /* renamed from: a */
    private String m58856a(int... iArr) {
        StringBuilder sb4 = new StringBuilder();
        boolean z14 = true;
        for (int i14 : iArr) {
            if (z14) {
                sb4.append(a.f69507j);
                sb4.append(" IN(");
                z14 = false;
            } else {
                sb4.append(',');
            }
            sb4.append(i14);
        }
        sb4.append(");");
        return sb4.toString();
    }

    /* renamed from: b */
    public static void m58859b(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL(f69496g);
    }

    /* renamed from: b */
    private static ContentValues m58858b(Message message, @NonNull Crypto crypto) throws Exception {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", message.m58349id());
        contentValues.put("title", crypto.encString(message.title()));
        contentValues.put("alert", crypto.encString(message.alert()));
        contentValues.put("sound", message.sound());
        if (message.media() != null) {
            contentValues.put(a.f69502e, crypto.encString(message.media().url()));
            contentValues.put(a.f69503f, crypto.encString(message.media().altText()));
        }
        contentValues.put(a.f69505h, C20354j.m59071a(message.startDateUtc()));
        contentValues.put(a.f69506i, C20354j.m59071a(message.endDateUtc()));
        contentValues.put(a.f69507j, Integer.valueOf(message.messageType()));
        contentValues.put(a.f69508k, Integer.valueOf(message.contentType()));
        contentValues.put("url", crypto.encString(message.url()));
        contentValues.put(a.f69510m, crypto.encString(message.custom()));
        contentValues.put(a.f69520w, Integer.valueOf(message.messagesPerPeriod()));
        contentValues.put(a.f69519v, Integer.valueOf(message.numberOfPeriods()));
        contentValues.put(a.f69518u, Integer.valueOf(message.periodType()));
        contentValues.put(a.f69517t, Integer.valueOf(message.isRollingPeriod() ? 1 : 0));
        contentValues.put(a.f69516s, Integer.valueOf(message.messageLimit()));
        contentValues.put(a.f69521x, Integer.valueOf(message.proximity()));
        contentValues.put(a.f69504g, crypto.encString(message.openDirect()));
        contentValues.put(a.f69511n, crypto.encString(C20354j.m59072a(message.customKeys())));
        contentValues.put(a.f69515r, C20354j.m59071a(C20157f.m58082b(message)));
        contentValues.put(a.f69512o, Integer.valueOf(C20157f.m58087d(message)));
        contentValues.put(a.f69522y, Integer.valueOf(C20157f.m58085c(message)));
        contentValues.put(a.f69513p, Integer.valueOf(C20157f.m58088e(message)));
        contentValues.put(a.f69514q, C20354j.m59071a(C20157f.m58079a(message)));
        return contentValues;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20336i
    /* renamed from: a */
    public int mo58862a(@NonNull String str) {
        return m58770a(m58855a("%s = ?", "id"), new String[]{str});
    }

    /* renamed from: a */
    public static void m58857a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS messages");
    }

    /* renamed from: a */
    private static String m58855a(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, str, objArr);
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20336i
    @NonNull
    /* renamed from: a */
    public List<Message> mo58865a(@NonNull Crypto crypto) {
        List<Message> list = Collections.EMPTY_LIST;
        Cursor cursorM58773a = m58773a(f69495f, m58856a(3, 4));
        if (cursorM58773a != null) {
            if (cursorM58773a.moveToFirst()) {
                ArrayList arrayList = new ArrayList(cursorM58773a.getCount());
                do {
                    Message messageM58787b = C20307d.m58787b(cursorM58773a, crypto);
                    if (messageM58787b != null) {
                        arrayList.add(messageM58787b);
                    }
                } while (cursorM58773a.moveToNext());
                list = arrayList;
            }
            cursorM58773a.close();
        }
        return list;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20336i
    /* renamed from: a */
    public Message mo58864a(@NonNull String str, @NonNull Crypto crypto) {
        Cursor cursorM58776a = m58776a(f69495f, m58855a("%s = ?", "id"), new String[]{str}, null, null, null, "1");
        if (cursorM58776a != null) {
            messageM58787b = cursorM58776a.moveToFirst() ? C20307d.m58787b(cursorM58776a, crypto) : null;
            cursorM58776a.close();
        }
        return messageM58787b;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20336i
    /* renamed from: a */
    public int mo58863a(@NonNull String str, int i14) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(a.f69522y, Integer.valueOf(i14));
        return m58768a(contentValues, m58855a("%s = ?", "id"), new String[]{str});
    }
}
