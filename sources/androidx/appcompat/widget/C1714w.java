package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.NonNull;
import androidx.appcompat.resources.C1584R;
import androidx.collection.C1738a0;
import androidx.collection.C1739a1;
import androidx.collection.C1742b1;
import androidx.collection.C1789y;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p005a3.C0149a;
import p167d3.C21209a;

/* compiled from: ResourceManagerInternal.java */
/* renamed from: androidx.appcompat.widget.w */
/* loaded from: classes.dex */
public final class C1714w {

    /* renamed from: i */
    public static C1714w f8428i;

    /* renamed from: a */
    public WeakHashMap<Context, C1742b1<ColorStateList>> f8430a;

    /* renamed from: b */
    public C1739a1<String, b> f8431b;

    /* renamed from: c */
    public C1742b1<String> f8432c;

    /* renamed from: d */
    public final WeakHashMap<Context, C1789y<WeakReference<Drawable.ConstantState>>> f8433d = new WeakHashMap<>(0);

    /* renamed from: e */
    public TypedValue f8434e;

    /* renamed from: f */
    public boolean f8435f;

    /* renamed from: g */
    public c f8436g;

    /* renamed from: h */
    public static final PorterDuff.Mode f8427h = PorterDuff.Mode.SRC_IN;

    /* renamed from: j */
    public static final a f8429j = new a(6);

    /* compiled from: ResourceManagerInternal.java */
    /* renamed from: androidx.appcompat.widget.w$a */
    public static class a extends C1738a0<Integer, PorterDuffColorFilter> {
        public a(int i14) {
            super(i14);
        }

        /* renamed from: a */
        public static int m5896a(int i14, PorterDuff.Mode mode) {
            return ((i14 + 31) * 31) + mode.hashCode();
        }

        /* renamed from: b */
        public PorterDuffColorFilter m5897b(int i14, PorterDuff.Mode mode) {
            return get(Integer.valueOf(m5896a(i14, mode)));
        }

        /* renamed from: c */
        public PorterDuffColorFilter m5898c(int i14, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return put(Integer.valueOf(m5896a(i14, mode)), porterDuffColorFilter);
        }
    }

    /* compiled from: ResourceManagerInternal.java */
    /* renamed from: androidx.appcompat.widget.w$b */
    public interface b {
        /* renamed from: a */
        Drawable m5899a(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, Resources.Theme theme);
    }

    /* compiled from: ResourceManagerInternal.java */
    /* renamed from: androidx.appcompat.widget.w$c */
    public interface c {
        /* renamed from: a */
        Drawable mo5629a(@NonNull C1714w c1714w, @NonNull Context context, int i14);

        /* renamed from: b */
        ColorStateList mo5630b(@NonNull Context context, int i14);

        /* renamed from: c */
        PorterDuff.Mode mo5631c(int i14);

        /* renamed from: d */
        boolean mo5632d(@NonNull Context context, int i14, @NonNull Drawable drawable);

        /* renamed from: e */
        boolean mo5633e(@NonNull Context context, int i14, @NonNull Drawable drawable);
    }

    /* renamed from: d */
    public static long m5873d(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    /* renamed from: f */
    public static PorterDuffColorFilter m5874f(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return m5876k(colorStateList.getColorForState(iArr, 0), mode);
    }

    /* renamed from: g */
    public static synchronized C1714w m5875g() {
        try {
            if (f8428i == null) {
                C1714w c1714w = new C1714w();
                f8428i = c1714w;
                m5877o(c1714w);
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f8428i;
    }

    /* renamed from: k */
    public static synchronized PorterDuffColorFilter m5876k(int i14, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterM5897b;
        a aVar = f8429j;
        porterDuffColorFilterM5897b = aVar.m5897b(i14, mode);
        if (porterDuffColorFilterM5897b == null) {
            porterDuffColorFilterM5897b = new PorterDuffColorFilter(i14, mode);
            aVar.m5898c(i14, mode, porterDuffColorFilterM5897b);
        }
        return porterDuffColorFilterM5897b;
    }

    /* renamed from: p */
    public static boolean m5878p(@NonNull Drawable drawable) {
        return (drawable instanceof VectorDrawableCompat) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    /* renamed from: v */
    public static void m5879v(Drawable drawable, C1685d0 c1685d0, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z14 = c1685d0.f8286d;
        if (z14 || c1685d0.f8285c) {
            drawable.setColorFilter(m5874f(z14 ? c1685d0.f8283a : null, c1685d0.f8285c ? c1685d0.f8284b : f8427h, iArr));
        } else {
            drawable.clearColorFilter();
        }
    }

    /* renamed from: a */
    public final synchronized boolean m5880a(@NonNull Context context, long j14, @NonNull Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            C1789y<WeakReference<Drawable.ConstantState>> c1789y = this.f8433d.get(context);
            if (c1789y == null) {
                c1789y = new C1789y<>();
                this.f8433d.put(context, c1789y);
            }
            c1789y.m6288i(j14, new WeakReference<>(constantState));
            return true;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: b */
    public final void m5881b(@NonNull Context context, int i14, @NonNull ColorStateList colorStateList) {
        if (this.f8430a == null) {
            this.f8430a = new WeakHashMap<>();
        }
        C1742b1<ColorStateList> c1742b1 = this.f8430a.get(context);
        if (c1742b1 == null) {
            c1742b1 = new C1742b1<>();
            this.f8430a.put(context, c1742b1);
        }
        c1742b1.m5989a(i14, colorStateList);
    }

    /* renamed from: c */
    public final void m5882c(@NonNull Context context) {
        if (this.f8435f) {
            return;
        }
        this.f8435f = true;
        Drawable drawableM5885i = m5885i(context, C1584R.drawable.abc_vector_test);
        if (drawableM5885i == null || !m5878p(drawableM5885i)) {
            this.f8435f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    /* renamed from: e */
    public final Drawable m5883e(@NonNull Context context, int i14) throws Resources.NotFoundException {
        if (this.f8434e == null) {
            this.f8434e = new TypedValue();
        }
        TypedValue typedValue = this.f8434e;
        context.getResources().getValue(i14, typedValue, true);
        long jM5873d = m5873d(typedValue);
        Drawable drawableM5884h = m5884h(context, jM5873d);
        if (drawableM5884h != null) {
            return drawableM5884h;
        }
        c cVar = this.f8436g;
        Drawable drawableMo5629a = cVar == null ? null : cVar.mo5629a(this, context, i14);
        if (drawableMo5629a != null) {
            drawableMo5629a.setChangingConfigurations(typedValue.changingConfigurations);
            m5880a(context, jM5873d, drawableMo5629a);
        }
        return drawableMo5629a;
    }

    /* renamed from: h */
    public final synchronized Drawable m5884h(@NonNull Context context, long j14) {
        C1789y<WeakReference<Drawable.ConstantState>> c1789y = this.f8433d.get(context);
        if (c1789y == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReferenceM6284e = c1789y.m6284e(j14);
        if (weakReferenceM6284e != null) {
            Drawable.ConstantState constantState = weakReferenceM6284e.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            c1789y.m6289j(j14);
        }
        return null;
    }

    /* renamed from: i */
    public synchronized Drawable m5885i(@NonNull Context context, int i14) {
        return m5886j(context, i14, false);
    }

    /* renamed from: j */
    public synchronized Drawable m5886j(@NonNull Context context, int i14, boolean z14) {
        Drawable drawableM5890q;
        try {
            m5882c(context);
            drawableM5890q = m5890q(context, i14);
            if (drawableM5890q == null) {
                drawableM5890q = m5883e(context, i14);
            }
            if (drawableM5890q == null) {
                drawableM5890q = C0149a.getDrawable(context, i14);
            }
            if (drawableM5890q != null) {
                drawableM5890q = m5894u(context, i14, z14, drawableM5890q);
            }
            if (drawableM5890q != null) {
                C1709r.m5824b(drawableM5890q);
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return drawableM5890q;
    }

    /* renamed from: l */
    public synchronized ColorStateList m5887l(@NonNull Context context, int i14) {
        ColorStateList colorStateListM5888m;
        colorStateListM5888m = m5888m(context, i14);
        if (colorStateListM5888m == null) {
            c cVar = this.f8436g;
            colorStateListM5888m = cVar == null ? null : cVar.mo5630b(context, i14);
            if (colorStateListM5888m != null) {
                m5881b(context, i14, colorStateListM5888m);
            }
        }
        return colorStateListM5888m;
    }

    /* renamed from: m */
    public final ColorStateList m5888m(@NonNull Context context, int i14) {
        C1742b1<ColorStateList> c1742b1;
        WeakHashMap<Context, C1742b1<ColorStateList>> weakHashMap = this.f8430a;
        if (weakHashMap == null || (c1742b1 = weakHashMap.get(context)) == null) {
            return null;
        }
        return c1742b1.m5994g(i14);
    }

    /* renamed from: n */
    public PorterDuff.Mode m5889n(int i14) {
        c cVar = this.f8436g;
        if (cVar == null) {
            return null;
        }
        return cVar.mo5631c(i14);
    }

    /* renamed from: q */
    public final Drawable m5890q(@NonNull Context context, int i14) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int next;
        C1739a1<String, b> c1739a1 = this.f8431b;
        if (c1739a1 == null || c1739a1.isEmpty()) {
            return null;
        }
        C1742b1<String> c1742b1 = this.f8432c;
        if (c1742b1 != null) {
            String strM5994g = c1742b1.m5994g(i14);
            if ("appcompat_skip_skip".equals(strM5994g) || (strM5994g != null && this.f8431b.get(strM5994g) == null)) {
                return null;
            }
        } else {
            this.f8432c = new C1742b1<>();
        }
        if (this.f8434e == null) {
            this.f8434e = new TypedValue();
        }
        TypedValue typedValue = this.f8434e;
        Resources resources = context.getResources();
        resources.getValue(i14, typedValue, true);
        long jM5873d = m5873d(typedValue);
        Drawable drawableM5884h = m5884h(context, jM5873d);
        if (drawableM5884h != null) {
            return drawableM5884h;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i14);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f8432c.m5989a(i14, name);
                b bVar = this.f8431b.get(name);
                if (bVar != null) {
                    drawableM5884h = bVar.m5899a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableM5884h != null) {
                    drawableM5884h.setChangingConfigurations(typedValue.changingConfigurations);
                    m5880a(context, jM5873d, drawableM5884h);
                }
            } catch (Exception e14) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e14);
            }
        }
        if (drawableM5884h == null) {
            this.f8432c.m5989a(i14, "appcompat_skip_skip");
        }
        return drawableM5884h;
    }

    /* renamed from: r */
    public synchronized void m5891r(@NonNull Context context) {
        C1789y<WeakReference<Drawable.ConstantState>> c1789y = this.f8433d.get(context);
        if (c1789y != null) {
            c1789y.m6281a();
        }
    }

    /* renamed from: s */
    public synchronized Drawable m5892s(@NonNull Context context, @NonNull C1701l0 c1701l0, int i14) {
        try {
            Drawable drawableM5890q = m5890q(context, i14);
            if (drawableM5890q == null) {
                drawableM5890q = c1701l0.m5900a(i14);
            }
            if (drawableM5890q == null) {
                return null;
            }
            return m5894u(context, i14, false, drawableM5890q);
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: t */
    public synchronized void m5893t(c cVar) {
        this.f8436g = cVar;
    }

    /* renamed from: u */
    public final Drawable m5894u(@NonNull Context context, int i14, boolean z14, @NonNull Drawable drawable) {
        ColorStateList colorStateListM5887l = m5887l(context, i14);
        if (colorStateListM5887l != null) {
            Drawable drawableM62335r = C21209a.m62335r(drawable.mutate());
            C21209a.m62332o(drawableM62335r, colorStateListM5887l);
            PorterDuff.Mode modeM5889n = m5889n(i14);
            if (modeM5889n != null) {
                C21209a.m62333p(drawableM62335r, modeM5889n);
            }
            return drawableM62335r;
        }
        c cVar = this.f8436g;
        if ((cVar == null || !cVar.mo5632d(context, i14, drawable)) && !m5895w(context, i14, drawable) && z14) {
            return null;
        }
        return drawable;
    }

    /* renamed from: w */
    public boolean m5895w(@NonNull Context context, int i14, @NonNull Drawable drawable) {
        c cVar = this.f8436g;
        return cVar != null && cVar.mo5633e(context, i14, drawable);
    }

    /* renamed from: o */
    public static void m5877o(@NonNull C1714w c1714w) {
    }
}
