package fe0;

import android.graphics.Bitmap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import xe0.C82588l;

/* compiled from: SizeConfigStrategy.java */
/* renamed from: fe0.m */
/* loaded from: classes17.dex */
public class C27050m implements InterfaceC27048k {

    /* renamed from: d */
    public static final Bitmap.Config[] f99166d;

    /* renamed from: e */
    public static final Bitmap.Config[] f99167e;

    /* renamed from: f */
    public static final Bitmap.Config[] f99168f;

    /* renamed from: g */
    public static final Bitmap.Config[] f99169g;

    /* renamed from: h */
    public static final Bitmap.Config[] f99170h;

    /* renamed from: a */
    public final c f99171a = new c();

    /* renamed from: b */
    public final C27044g<b, Bitmap> f99172b = new C27044g<>();

    /* renamed from: c */
    public final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f99173c = new HashMap();

    /* compiled from: SizeConfigStrategy.java */
    /* renamed from: fe0.m$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f99174a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f99174a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f99174a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f99174a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f99174a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: SizeConfigStrategy.java */
    /* renamed from: fe0.m$b */
    public static final class b implements InterfaceC27049l {

        /* renamed from: a */
        public final c f99175a;

        /* renamed from: b */
        public int f99176b;

        /* renamed from: c */
        public Bitmap.Config f99177c;

        public b(c cVar) {
            this.f99175a = cVar;
        }

        @Override // fe0.InterfaceC27049l
        /* renamed from: a */
        public void mo80271a() {
            this.f99175a.m80240c(this);
        }

        /* renamed from: b */
        public void m80299b(int i14, Bitmap.Config config) {
            this.f99176b = i14;
            this.f99177c = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f99176b == bVar.f99176b && C82588l.m260880c(this.f99177c, bVar.f99177c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i14 = this.f99176b * 31;
            Bitmap.Config config = this.f99177c;
            return i14 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return C27050m.m80294h(this.f99176b, this.f99177c);
        }
    }

    /* compiled from: SizeConfigStrategy.java */
    /* renamed from: fe0.m$c */
    public static class c extends AbstractC27040c<b> {
        @Override // fe0.AbstractC27040c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public b mo80238a() {
            return new b(this);
        }

        /* renamed from: e */
        public b m80301e(int i14, Bitmap.Config config) {
            b bVarM80239b = m80239b();
            bVarM80239b.m80299b(i14, config);
            return bVarM80239b;
        }
    }

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        f99166d = configArr;
        f99167e = configArr;
        f99168f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f99169g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f99170h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    /* renamed from: h */
    public static String m80294h(int i14, Bitmap.Config config) {
        return "[" + i14 + "](" + config + ")";
    }

    /* renamed from: i */
    public static Bitmap.Config[] m80295i(Bitmap.Config config) {
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            return f99167e;
        }
        int i14 = a.f99174a[config.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? new Bitmap.Config[]{config} : f99170h : f99169g : f99168f : f99166d;
    }

    @Override // fe0.InterfaceC27048k
    /* renamed from: a */
    public String mo80289a(int i14, int i15, Bitmap.Config config) {
        return m80294h(C82588l.m260883f(i14, i15, config), config);
    }

    @Override // fe0.InterfaceC27048k
    /* renamed from: b */
    public int mo80290b(Bitmap bitmap) {
        return C82588l.m260884g(bitmap);
    }

    @Override // fe0.InterfaceC27048k
    /* renamed from: c */
    public void mo80291c(Bitmap bitmap) {
        b bVarM80301e = this.f99171a.m80301e(C82588l.m260884g(bitmap), bitmap.getConfig());
        this.f99172b.m80253d(bVarM80301e, bitmap);
        NavigableMap<Integer, Integer> navigableMapM80298j = m80298j(bitmap.getConfig());
        Integer num = navigableMapM80298j.get(Integer.valueOf(bVarM80301e.f99176b));
        navigableMapM80298j.put(Integer.valueOf(bVarM80301e.f99176b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // fe0.InterfaceC27048k
    /* renamed from: d */
    public Bitmap mo80292d(int i14, int i15, Bitmap.Config config) {
        b bVarM80297g = m80297g(C82588l.m260883f(i14, i15, config), config);
        Bitmap bitmapM80250a = this.f99172b.m80250a(bVarM80297g);
        if (bitmapM80250a != null) {
            m80296f(Integer.valueOf(bVarM80297g.f99176b), bitmapM80250a);
            bitmapM80250a.reconfigure(i14, i15, config);
        }
        return bitmapM80250a;
    }

    @Override // fe0.InterfaceC27048k
    /* renamed from: e */
    public String mo80293e(Bitmap bitmap) {
        return m80294h(C82588l.m260884g(bitmap), bitmap.getConfig());
    }

    /* renamed from: f */
    public final void m80296f(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapM80298j = m80298j(bitmap.getConfig());
        Integer num2 = navigableMapM80298j.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapM80298j.remove(num);
                return;
            } else {
                navigableMapM80298j.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + mo80293e(bitmap) + ", this: " + this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        return r0;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final fe0.C27050m.b m80297g(int r9, android.graphics.Bitmap.Config r10) {
        /*
            r8 = this;
            fe0.m$c r0 = r8.f99171a
            fe0.m$b r0 = r0.m80301e(r9, r10)
            android.graphics.Bitmap$Config[] r1 = m80295i(r10)
            int r2 = r1.length
            r3 = 0
        Lc:
            if (r3 >= r2) goto L4c
            r4 = r1[r3]
            java.util.NavigableMap r5 = r8.m80298j(r4)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)
            java.lang.Object r5 = r5.ceilingKey(r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L49
            int r6 = r5.intValue()
            int r7 = r9 * 8
            if (r6 > r7) goto L49
            int r1 = r5.intValue()
            if (r1 != r9) goto L39
            if (r4 != 0) goto L33
            if (r10 == 0) goto L4c
            goto L39
        L33:
            boolean r9 = r4.equals(r10)
            if (r9 != 0) goto L4c
        L39:
            fe0.m$c r9 = r8.f99171a
            r9.m80240c(r0)
            fe0.m$c r8 = r8.f99171a
            int r9 = r5.intValue()
            fe0.m$b r8 = r8.m80301e(r9, r4)
            return r8
        L49:
            int r3 = r3 + 1
            goto Lc
        L4c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: fe0.C27050m.m80297g(int, android.graphics.Bitmap$Config):fe0.m$b");
    }

    /* renamed from: j */
    public final NavigableMap<Integer, Integer> m80298j(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f99173c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f99173c.put(config, treeMap);
        return treeMap;
    }

    @Override // fe0.InterfaceC27048k
    public Bitmap removeLast() {
        Bitmap bitmapM80254f = this.f99172b.m80254f();
        if (bitmapM80254f != null) {
            m80296f(Integer.valueOf(C82588l.m260884g(bitmapM80254f)), bitmapM80254f);
        }
        return bitmapM80254f;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("SizeConfigStrategy{groupedMap=");
        sb4.append(this.f99172b);
        sb4.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f99173c.entrySet()) {
            sb4.append(entry.getKey());
            sb4.append('[');
            sb4.append(entry.getValue());
            sb4.append("], ");
        }
        if (!this.f99173c.isEmpty()) {
            sb4.replace(sb4.length() - 2, sb4.length(), "");
        }
        sb4.append(")}");
        return sb4.toString();
    }
}
