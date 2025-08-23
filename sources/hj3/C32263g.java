package hj3;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: InternCache.java */
/* renamed from: hj3.g */
/* loaded from: classes9.dex */
public final class C32263g extends ConcurrentHashMap<String, String> {

    /* renamed from: e */
    public static final C32263g f121279e = new C32263g();
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final Object f121280d;

    public C32263g() {
        super(180, 0.8f, 4);
        this.f121280d = new Object();
    }

    /* renamed from: a */
    public String m95555a(String str) {
        String str2 = get(str);
        if (str2 != null) {
            return str2;
        }
        if (size() >= 180) {
            synchronized (this.f121280d) {
                try {
                    if (size() >= 180) {
                        clear();
                    }
                } finally {
                }
            }
        }
        String strIntern = str.intern();
        put(strIntern, strIntern);
        return strIntern;
    }
}
