package eo3;

import android.content.Context;
import android.content.SharedPreferences;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: HeartBeatInfoStorage.java */
/* renamed from: eo3.k */
/* loaded from: classes10.dex */
public class C25367k {

    /* renamed from: a */
    public final SharedPreferences f91425a;

    public C25367k(Context context, String str) {
        this.f91425a = context.getSharedPreferences("FirebaseHeartBeat" + str, 0);
    }

    /* renamed from: a */
    public final synchronized void m75246a() {
        try {
            long j14 = this.f91425a.getLong("fire-count", 0L);
            String key = "";
            String str = null;
            for (Map.Entry<String, ?> entry : this.f91425a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    for (String str2 : (Set) entry.getValue()) {
                        if (str == null || str.compareTo(str2) > 0) {
                            key = entry.getKey();
                            str = str2;
                        }
                    }
                }
            }
            HashSet hashSet = new HashSet(this.f91425a.getStringSet(key, new HashSet()));
            hashSet.remove(str);
            this.f91425a.edit().putStringSet(key, hashSet).putLong("fire-count", j14 - 1).commit();
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: b */
    public synchronized void m75247b() {
        try {
            SharedPreferences.Editor editorEdit = this.f91425a.edit();
            int i14 = 0;
            for (Map.Entry<String, ?> entry : this.f91425a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Set set = (Set) entry.getValue();
                    String strM75249d = m75249d(System.currentTimeMillis());
                    String key = entry.getKey();
                    if (set.contains(strM75249d)) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(strM75249d);
                        i14++;
                        editorEdit.putStringSet(key, hashSet);
                    } else {
                        editorEdit.remove(key);
                    }
                }
            }
            if (i14 == 0) {
                editorEdit.remove("fire-count");
            } else {
                editorEdit.putLong("fire-count", i14);
            }
            editorEdit.commit();
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: c */
    public synchronized List<AbstractC25368l> m75248c() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (Map.Entry<String, ?> entry : this.f91425a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(m75249d(System.currentTimeMillis()));
                    if (!hashSet.isEmpty()) {
                        arrayList.add(AbstractC25368l.m75259a(entry.getKey(), new ArrayList(hashSet)));
                    }
                }
            }
            m75257l(System.currentTimeMillis());
        } catch (Throwable th4) {
            throw th4;
        }
        return arrayList;
    }

    /* renamed from: d */
    public final synchronized String m75249d(long j14) {
        return new Date(j14).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    /* renamed from: e */
    public final synchronized String m75250e(String str) {
        for (Map.Entry<String, ?> entry : this.f91425a.getAll().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return entry.getKey();
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: f */
    public synchronized boolean m75251f(long j14, long j15) {
        return m75249d(j14).equals(m75249d(j15));
    }

    /* renamed from: g */
    public synchronized void m75252g() {
        String strM75249d = m75249d(System.currentTimeMillis());
        this.f91425a.edit().putString("last-used-date", strM75249d).commit();
        m75253h(strM75249d);
    }

    /* renamed from: h */
    public final synchronized void m75253h(String str) {
        try {
            String strM75250e = m75250e(str);
            if (strM75250e == null) {
                return;
            }
            HashSet hashSet = new HashSet(this.f91425a.getStringSet(strM75250e, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                this.f91425a.edit().remove(strM75250e).commit();
            } else {
                this.f91425a.edit().putStringSet(strM75250e, hashSet).commit();
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: i */
    public synchronized boolean m75254i(long j14) {
        return m75255j("fire-global", j14);
    }

    /* renamed from: j */
    public synchronized boolean m75255j(String str, long j14) {
        if (!this.f91425a.contains(str)) {
            this.f91425a.edit().putLong(str, j14).commit();
            return true;
        }
        if (m75251f(this.f91425a.getLong(str, -1L), j14)) {
            return false;
        }
        this.f91425a.edit().putLong(str, j14).commit();
        return true;
    }

    /* renamed from: k */
    public synchronized void m75256k(long j14, String str) {
        String strM75249d = m75249d(j14);
        if (this.f91425a.getString("last-used-date", "").equals(strM75249d)) {
            String strM75250e = m75250e(strM75249d);
            if (strM75250e == null) {
                return;
            }
            if (strM75250e.equals(str)) {
                return;
            }
            m75258m(str, strM75249d);
            return;
        }
        long j15 = this.f91425a.getLong("fire-count", 0L);
        if (j15 + 1 == 30) {
            m75246a();
            j15 = this.f91425a.getLong("fire-count", 0L);
        }
        HashSet hashSet = new HashSet(this.f91425a.getStringSet(str, new HashSet()));
        hashSet.add(strM75249d);
        this.f91425a.edit().putStringSet(str, hashSet).putLong("fire-count", j15 + 1).putString("last-used-date", strM75249d).commit();
    }

    /* renamed from: l */
    public synchronized void m75257l(long j14) {
        this.f91425a.edit().putLong("fire-global", j14).commit();
    }

    /* renamed from: m */
    public final synchronized void m75258m(String str, String str2) {
        m75253h(str2);
        HashSet hashSet = new HashSet(this.f91425a.getStringSet(str, new HashSet()));
        hashSet.add(str2);
        this.f91425a.edit().putStringSet(str, hashSet).commit();
    }
}
