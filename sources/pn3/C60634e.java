package pn3;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kn3.C40948g;
import nn3.C55698i;

/* compiled from: KeysMap.java */
/* renamed from: pn3.e */
/* loaded from: classes10.dex */
public class C60634e {

    /* renamed from: a */
    public final Map<String, String> f241041a = new HashMap();

    /* renamed from: b */
    public final int f241042b;

    /* renamed from: c */
    public final int f241043c;

    public C60634e(int i14, int i15) {
        this.f241042b = i14;
        this.f241043c = i15;
    }

    /* renamed from: c */
    public static String m189331c(String str, int i14) {
        if (str == null) {
            return str;
        }
        String strTrim = str.trim();
        return strTrim.length() > i14 ? strTrim.substring(0, i14) : strTrim;
    }

    @NonNull
    /* renamed from: a */
    public synchronized Map<String, String> m189332a() {
        return Collections.unmodifiableMap(new HashMap(this.f241041a));
    }

    /* renamed from: b */
    public final String m189333b(String str) {
        if (str != null) {
            return m189331c(str, this.f241043c);
        }
        throw new IllegalArgumentException("Custom attribute key must not be null.");
    }

    /* renamed from: d */
    public synchronized boolean m189334d(String str, String str2) {
        String strM189333b = m189333b(str);
        if (this.f241041a.size() >= this.f241042b && !this.f241041a.containsKey(strM189333b)) {
            C40948g.m122788f().m122798k("Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.f241042b);
            return false;
        }
        String strM189331c = m189331c(str2, this.f241043c);
        if (C55698i.m173756y(this.f241041a.get(strM189333b), strM189331c)) {
            return false;
        }
        Map<String, String> map = this.f241041a;
        if (str2 == null) {
            strM189331c = "";
        }
        map.put(strM189333b, strM189331c);
        return true;
    }

    /* renamed from: e */
    public synchronized void m189335e(Map<String, String> map) {
        try {
            int i14 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String strM189333b = m189333b(entry.getKey());
                if (this.f241041a.size() < this.f241042b || this.f241041a.containsKey(strM189333b)) {
                    String value = entry.getValue();
                    this.f241041a.put(strM189333b, value == null ? "" : m189331c(value, this.f241043c));
                } else {
                    i14++;
                }
            }
            if (i14 > 0) {
                C40948g.m122788f().m122798k("Ignored " + i14 + " entries when adding custom keys. Maximum allowable: " + this.f241042b);
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
