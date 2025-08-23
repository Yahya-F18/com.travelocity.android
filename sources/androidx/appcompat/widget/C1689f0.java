package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import p034b3.C5939h;
import p273h.C31123a;

/* compiled from: TintTypedArray.java */
/* renamed from: androidx.appcompat.widget.f0 */
/* loaded from: classes.dex */
public class C1689f0 {

    /* renamed from: a */
    public final Context f8292a;

    /* renamed from: b */
    public final TypedArray f8293b;

    /* renamed from: c */
    public TypedValue f8294c;

    public C1689f0(Context context, TypedArray typedArray) {
        this.f8292a = context;
        this.f8293b = typedArray;
    }

    /* renamed from: t */
    public static C1689f0 m5655t(Context context, int i14, int[] iArr) {
        return new C1689f0(context, context.obtainStyledAttributes(i14, iArr));
    }

    /* renamed from: u */
    public static C1689f0 m5656u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new C1689f0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* renamed from: v */
    public static C1689f0 m5657v(Context context, AttributeSet attributeSet, int[] iArr, int i14, int i15) {
        return new C1689f0(context, context.obtainStyledAttributes(attributeSet, iArr, i14, i15));
    }

    /* renamed from: a */
    public boolean m5658a(int i14, boolean z14) {
        return this.f8293b.getBoolean(i14, z14);
    }

    /* renamed from: b */
    public int m5659b(int i14, int i15) {
        return this.f8293b.getColor(i14, i15);
    }

    /* renamed from: c */
    public ColorStateList m5660c(int i14) {
        int resourceId;
        ColorStateList colorStateListM92801a;
        return (!this.f8293b.hasValue(i14) || (resourceId = this.f8293b.getResourceId(i14, 0)) == 0 || (colorStateListM92801a = C31123a.m92801a(this.f8292a, resourceId)) == null) ? this.f8293b.getColorStateList(i14) : colorStateListM92801a;
    }

    /* renamed from: d */
    public float m5661d(int i14, float f14) {
        return this.f8293b.getDimension(i14, f14);
    }

    /* renamed from: e */
    public int m5662e(int i14, int i15) {
        return this.f8293b.getDimensionPixelOffset(i14, i15);
    }

    /* renamed from: f */
    public int m5663f(int i14, int i15) {
        return this.f8293b.getDimensionPixelSize(i14, i15);
    }

    /* renamed from: g */
    public Drawable m5664g(int i14) {
        int resourceId;
        return (!this.f8293b.hasValue(i14) || (resourceId = this.f8293b.getResourceId(i14, 0)) == 0) ? this.f8293b.getDrawable(i14) : C31123a.m92802b(this.f8292a, resourceId);
    }

    /* renamed from: h */
    public Drawable m5665h(int i14) {
        int resourceId;
        if (!this.f8293b.hasValue(i14) || (resourceId = this.f8293b.getResourceId(i14, 0)) == 0) {
            return null;
        }
        return C1684d.m5621b().m5626d(this.f8292a, resourceId, true);
    }

    /* renamed from: i */
    public float m5666i(int i14, float f14) {
        return this.f8293b.getFloat(i14, f14);
    }

    /* renamed from: j */
    public Typeface m5667j(int i14, int i15, C5939h.e eVar) {
        int resourceId = this.f8293b.getResourceId(i14, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f8294c == null) {
            this.f8294c = new TypedValue();
        }
        return C5939h.m26626h(this.f8292a, resourceId, this.f8294c, i15, eVar);
    }

    /* renamed from: k */
    public int m5668k(int i14, int i15) {
        return this.f8293b.getInt(i14, i15);
    }

    /* renamed from: l */
    public int m5669l(int i14, int i15) {
        return this.f8293b.getInteger(i14, i15);
    }

    /* renamed from: m */
    public int m5670m(int i14, int i15) {
        return this.f8293b.getLayoutDimension(i14, i15);
    }

    /* renamed from: n */
    public int m5671n(int i14, int i15) {
        return this.f8293b.getResourceId(i14, i15);
    }

    /* renamed from: o */
    public String m5672o(int i14) {
        return this.f8293b.getString(i14);
    }

    /* renamed from: p */
    public CharSequence m5673p(int i14) {
        return this.f8293b.getText(i14);
    }

    /* renamed from: q */
    public CharSequence[] m5674q(int i14) {
        return this.f8293b.getTextArray(i14);
    }

    /* renamed from: r */
    public TypedArray m5675r() {
        return this.f8293b;
    }

    /* renamed from: s */
    public boolean m5676s(int i14) {
        return this.f8293b.hasValue(i14);
    }

    /* renamed from: w */
    public TypedValue m5677w(int i14) {
        return this.f8293b.peekValue(i14);
    }

    /* renamed from: x */
    public void m5678x() {
        this.f8293b.recycle();
    }
}
