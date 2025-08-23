package p034b3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;
import p397l3.C42821d;
import p397l3.C42826i;

/* compiled from: ResourcesCompat.java */
/* renamed from: b3.h */
/* loaded from: classes.dex */
public final class C5939h {

    /* renamed from: a */
    public static final ThreadLocal<TypedValue> f31113a = new ThreadLocal<>();

    /* renamed from: b */
    public static final WeakHashMap<d, SparseArray<c>> f31114b = new WeakHashMap<>(0);

    /* renamed from: c */
    public static final Object f31115c = new Object();

    /* compiled from: ResourcesCompat.java */
    /* renamed from: b3.h$a */
    public static class a {
        /* renamed from: a */
        public static Drawable m26633a(Resources resources, int i14, Resources.Theme theme) {
            return resources.getDrawable(i14, theme);
        }

        /* renamed from: b */
        public static Drawable m26634b(Resources resources, int i14, int i15, Resources.Theme theme) {
            return resources.getDrawableForDensity(i14, i15, theme);
        }
    }

    /* compiled from: ResourcesCompat.java */
    /* renamed from: b3.h$b */
    public static class b {
        /* renamed from: a */
        public static int m26635a(Resources resources, int i14, Resources.Theme theme) {
            return resources.getColor(i14, theme);
        }

        @NonNull
        /* renamed from: b */
        public static ColorStateList m26636b(@NonNull Resources resources, int i14, Resources.Theme theme) {
            return resources.getColorStateList(i14, theme);
        }
    }

    /* compiled from: ResourcesCompat.java */
    /* renamed from: b3.h$c */
    public static class c {

        /* renamed from: a */
        public final ColorStateList f31116a;

        /* renamed from: b */
        public final Configuration f31117b;

        /* renamed from: c */
        public final int f31118c;

        public c(@NonNull ColorStateList colorStateList, @NonNull Configuration configuration, Resources.Theme theme) {
            this.f31116a = colorStateList;
            this.f31117b = configuration;
            this.f31118c = theme == null ? 0 : theme.hashCode();
        }
    }

    /* compiled from: ResourcesCompat.java */
    /* renamed from: b3.h$d */
    public static final class d {

        /* renamed from: a */
        public final Resources f31119a;

        /* renamed from: b */
        public final Resources.Theme f31120b;

        public d(@NonNull Resources resources, Resources.Theme theme) {
            this.f31119a = resources;
            this.f31120b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f31119a.equals(dVar.f31119a) && C42821d.m135045a(this.f31120b, dVar.f31120b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return C42821d.m135046b(this.f31119a, this.f31120b);
        }
    }

    /* compiled from: ResourcesCompat.java */
    /* renamed from: b3.h$e */
    public static abstract class e {
        @NonNull
        /* renamed from: e */
        public static Handler m26639e(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        /* renamed from: c */
        public final void m26640c(final int i14, Handler handler) {
            m26639e(handler).post(new Runnable() { // from class: b3.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f31123d.mo5784f(i14);
                }
            });
        }

        /* renamed from: d */
        public final void m26641d(@NonNull final Typeface typeface, Handler handler) {
            m26639e(handler).post(new Runnable() { // from class: b3.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f31121d.mo5785g(typeface);
                }
            });
        }

        /* renamed from: f */
        public abstract void mo5784f(int i14);

        /* renamed from: g */
        public abstract void mo5785g(@NonNull Typeface typeface);
    }

    /* compiled from: ResourcesCompat.java */
    /* renamed from: b3.h$f */
    public static final class f {

        /* compiled from: ResourcesCompat.java */
        /* renamed from: b3.h$f$a */
        public static class a {
            /* renamed from: a */
            public static void m26643a(@NonNull Resources.Theme theme) {
                theme.rebase();
            }
        }

        /* renamed from: a */
        public static void m26642a(@NonNull Resources.Theme theme) {
            a.m26643a(theme);
        }
    }

    /* renamed from: a */
    public static void m26619a(@NonNull d dVar, int i14, @NonNull ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f31115c) {
            try {
                WeakHashMap<d, SparseArray<c>> weakHashMap = f31114b;
                SparseArray<c> sparseArray = weakHashMap.get(dVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                    weakHashMap.put(dVar, sparseArray);
                }
                sparseArray.append(i14, new c(colorStateList, dVar.f31119a.getConfiguration(), theme));
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r2.f31118c == r5.hashCode()) goto L22;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.res.ColorStateList m26620b(@androidx.annotation.NonNull p034b3.C5939h.d r5, int r6) {
        /*
            java.lang.Object r0 = p034b3.C5939h.f31115c
            monitor-enter(r0)
            java.util.WeakHashMap<b3.h$d, android.util.SparseArray<b3.h$c>> r1 = p034b3.C5939h.f31114b     // Catch: java.lang.Throwable -> L32
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> L32
            android.util.SparseArray r1 = (android.util.SparseArray) r1     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L45
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L32
            if (r2 <= 0) goto L45
            java.lang.Object r2 = r1.get(r6)     // Catch: java.lang.Throwable -> L32
            b3.h$c r2 = (p034b3.C5939h.c) r2     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L45
            android.content.res.Configuration r3 = r2.f31117b     // Catch: java.lang.Throwable -> L32
            android.content.res.Resources r4 = r5.f31119a     // Catch: java.lang.Throwable -> L32
            android.content.res.Configuration r4 = r4.getConfiguration()     // Catch: java.lang.Throwable -> L32
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L42
            android.content.res.Resources$Theme r5 = r5.f31120b     // Catch: java.lang.Throwable -> L32
            if (r5 != 0) goto L34
            int r3 = r2.f31118c     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L3e
            goto L34
        L32:
            r5 = move-exception
            goto L48
        L34:
            if (r5 == 0) goto L42
            int r3 = r2.f31118c     // Catch: java.lang.Throwable -> L32
            int r5 = r5.hashCode()     // Catch: java.lang.Throwable -> L32
            if (r3 != r5) goto L42
        L3e:
            android.content.res.ColorStateList r5 = r2.f31116a     // Catch: java.lang.Throwable -> L32
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            return r5
        L42:
            r1.remove(r6)     // Catch: java.lang.Throwable -> L32
        L45:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            r5 = 0
            return r5
        L48:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p034b3.C5939h.m26620b(b3.h$d, int):android.content.res.ColorStateList");
    }

    /* renamed from: c */
    public static Typeface m26621c(@NonNull Context context, int i14) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return m26631m(context, i14, new TypedValue(), 0, null, null, false, true);
    }

    /* renamed from: d */
    public static ColorStateList m26622d(@NonNull Resources resources, int i14, Resources.Theme theme) throws Resources.NotFoundException {
        d dVar = new d(resources, theme);
        ColorStateList colorStateListM26620b = m26620b(dVar, i14);
        if (colorStateListM26620b != null) {
            return colorStateListM26620b;
        }
        ColorStateList colorStateListM26629k = m26629k(resources, i14, theme);
        if (colorStateListM26629k == null) {
            return b.m26636b(resources, i14, theme);
        }
        m26619a(dVar, i14, colorStateListM26629k, theme);
        return colorStateListM26629k;
    }

    /* renamed from: e */
    public static Drawable m26623e(@NonNull Resources resources, int i14, Resources.Theme theme) throws Resources.NotFoundException {
        return a.m26633a(resources, i14, theme);
    }

    /* renamed from: f */
    public static Drawable m26624f(@NonNull Resources resources, int i14, int i15, Resources.Theme theme) throws Resources.NotFoundException {
        return a.m26634b(resources, i14, i15, theme);
    }

    /* renamed from: g */
    public static Typeface m26625g(@NonNull Context context, int i14) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return m26631m(context, i14, new TypedValue(), 0, null, null, false, false);
    }

    /* renamed from: h */
    public static Typeface m26626h(@NonNull Context context, int i14, @NonNull TypedValue typedValue, int i15, e eVar) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return m26631m(context, i14, typedValue, i15, eVar, null, true, false);
    }

    /* renamed from: i */
    public static void m26627i(@NonNull Context context, int i14, @NonNull e eVar, Handler handler) throws Resources.NotFoundException {
        C42826i.m135060g(eVar);
        if (context.isRestricted()) {
            eVar.m26640c(-4, handler);
        } else {
            m26631m(context, i14, new TypedValue(), 0, eVar, handler, false, false);
        }
    }

    @NonNull
    /* renamed from: j */
    public static TypedValue m26628j() {
        ThreadLocal<TypedValue> threadLocal = f31113a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* renamed from: k */
    public static ColorStateList m26629k(Resources resources, int i14, Resources.Theme theme) {
        if (m26630l(resources, i14)) {
            return null;
        }
        try {
            return C5934c.m26573a(resources, resources.getXml(i14), theme);
        } catch (Exception e14) {
            Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e14);
            return null;
        }
    }

    /* renamed from: l */
    public static boolean m26630l(@NonNull Resources resources, int i14) throws Resources.NotFoundException {
        TypedValue typedValueM26628j = m26628j();
        resources.getValue(i14, typedValueM26628j, true);
        int i15 = typedValueM26628j.type;
        return i15 >= 28 && i15 <= 31;
    }

    /* renamed from: m */
    public static Typeface m26631m(@NonNull Context context, int i14, @NonNull TypedValue typedValue, int i15, e eVar, Handler handler, boolean z14, boolean z15) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        resources.getValue(i14, typedValue, true);
        Typeface typefaceM26632n = m26632n(context, resources, typedValue, i14, i15, eVar, handler, z14, z15);
        if (typefaceM26632n != null || eVar != null || z15) {
            return typefaceM26632n;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i14) + " could not be retrieved.");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b3  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Typeface m26632n(@androidx.annotation.NonNull android.content.Context r13, android.content.res.Resources r14, @androidx.annotation.NonNull android.util.TypedValue r15, int r16, int r17, p034b3.C5939h.e r18, android.os.Handler r19, boolean r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p034b3.C5939h.m26632n(android.content.Context, android.content.res.Resources, android.util.TypedValue, int, int, b3.h$e, android.os.Handler, boolean, boolean):android.graphics.Typeface");
    }
}
