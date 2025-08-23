package p377kb;

import java.util.HashMap;
import java.util.WeakHashMap;

/* renamed from: kb.r */
/* loaded from: classes12.dex */
public final class C39037r {

    /* renamed from: m */
    public static final HashMap f151356m = new HashMap();

    /* renamed from: a */
    public final WeakHashMap f151357a = new WeakHashMap();

    /* renamed from: b */
    public final WeakHashMap f151358b = new WeakHashMap();

    /* renamed from: c */
    public final WeakHashMap f151359c = new WeakHashMap();

    /* renamed from: d */
    public final WeakHashMap f151360d = new WeakHashMap();

    /* renamed from: e */
    public final WeakHashMap f151361e = new WeakHashMap();

    /* renamed from: f */
    public final WeakHashMap f151362f = new WeakHashMap();

    /* renamed from: g */
    public final WeakHashMap f151363g = new WeakHashMap();

    /* renamed from: h */
    public final WeakHashMap f151364h = new WeakHashMap();

    /* renamed from: i */
    public final WeakHashMap f151365i = new WeakHashMap();

    /* renamed from: j */
    public final WeakHashMap f151366j = new WeakHashMap();

    /* renamed from: k */
    public final WeakHashMap f151367k = new WeakHashMap();

    /* renamed from: l */
    public final WeakHashMap f151368l = new WeakHashMap();

    /* renamed from: a */
    public static synchronized C39037r m116570a(int i14) {
        if (i14 == 0) {
            return null;
        }
        try {
            HashMap map = f151356m;
            if (!map.containsKey(Integer.valueOf(i14))) {
                map.put(Integer.valueOf(i14), new C39037r());
            }
            return (C39037r) map.get(Integer.valueOf(i14));
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: b */
    public static synchronized void m116571b(int i14) {
        if (i14 != 0) {
            try {
                HashMap map = f151356m;
                if (map.containsKey(Integer.valueOf(i14))) {
                    C39037r c39037r = (C39037r) map.get(Integer.valueOf(i14));
                    if (c39037r != null) {
                        c39037r.f151357a.clear();
                        c39037r.f151358b.clear();
                        c39037r.f151359c.clear();
                        c39037r.f151360d.clear();
                        c39037r.f151361e.clear();
                        c39037r.f151362f.clear();
                        c39037r.f151363g.clear();
                        c39037r.f151364h.clear();
                        c39037r.f151365i.clear();
                        c39037r.f151366j.clear();
                        c39037r.f151367k.clear();
                        c39037r.f151368l.clear();
                    }
                    map.remove(Integer.valueOf(i14));
                }
            } finally {
            }
        }
    }
}
