package com.google.android.material.shape;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.NonNull;
import com.expedia.bookings.data.SuggestionResultType;
import com.google.android.material.C18818R;
import com.google.android.material.shape.C19006a;
import com.google.android.material.shape.C19007b;
import com.google.android.material.shape.C19008c;
import java.util.BitSet;
import nl3.C55414a;
import p397l3.C42821d;
import pl3.C60556a;
import ql3.C62640a;
import xl3.C83222a;
import yl3.C85704b;
import yl3.C85710h;
import yl3.InterfaceC85705c;
import yl3.InterfaceC85712j;

/* loaded from: classes10.dex */
public class MaterialShapeDrawable extends Drawable implements InterfaceC85712j {

    /* renamed from: A */
    public static final Paint f62555A;

    /* renamed from: z */
    public static final String f62556z = "MaterialShapeDrawable";

    /* renamed from: d */
    public final C19008c.g[] f62557d;
    private C19005c drawableState;

    /* renamed from: e */
    public final C19008c.g[] f62558e;

    /* renamed from: f */
    public final BitSet f62559f;

    /* renamed from: g */
    public boolean f62560g;

    /* renamed from: h */
    public final Matrix f62561h;

    /* renamed from: i */
    public final Path f62562i;

    /* renamed from: j */
    public final Path f62563j;

    /* renamed from: k */
    public final RectF f62564k;

    /* renamed from: l */
    public final RectF f62565l;

    /* renamed from: m */
    public final Region f62566m;

    /* renamed from: n */
    public final Region f62567n;

    /* renamed from: o */
    public C19006a f62568o;

    /* renamed from: p */
    public final Paint f62569p;

    /* renamed from: q */
    public final Paint f62570q;

    /* renamed from: r */
    public final C83222a f62571r;

    /* renamed from: s */
    @NonNull
    public final C19007b.b f62572s;

    /* renamed from: t */
    public final C19007b f62573t;

    /* renamed from: u */
    public PorterDuffColorFilter f62574u;

    /* renamed from: v */
    public PorterDuffColorFilter f62575v;

    /* renamed from: w */
    public int f62576w;

    /* renamed from: x */
    @NonNull
    public final RectF f62577x;

    /* renamed from: y */
    public boolean f62578y;

    /* renamed from: com.google.android.material.shape.MaterialShapeDrawable$a */
    public class C19003a implements C19007b.b {
        public C19003a() {
        }

        @Override // com.google.android.material.shape.C19007b.b
        /* renamed from: a */
        public void mo51318a(@NonNull C19008c c19008c, Matrix matrix, int i14) {
            MaterialShapeDrawable.this.f62559f.set(i14, c19008c.m51396e());
            MaterialShapeDrawable.this.f62557d[i14] = c19008c.m51397f(matrix);
        }

        @Override // com.google.android.material.shape.C19007b.b
        /* renamed from: b */
        public void mo51319b(@NonNull C19008c c19008c, Matrix matrix, int i14) {
            MaterialShapeDrawable.this.f62559f.set(i14 + 4, c19008c.m51396e());
            MaterialShapeDrawable.this.f62558e[i14] = c19008c.m51397f(matrix);
        }
    }

    /* renamed from: com.google.android.material.shape.MaterialShapeDrawable$b */
    public class C19004b implements C19006a.c {

        /* renamed from: a */
        public final /* synthetic */ float f62580a;

        public C19004b(float f14) {
            this.f62580a = f14;
        }

        @Override // com.google.android.material.shape.C19006a.c
        @NonNull
        /* renamed from: a */
        public InterfaceC85705c mo51320a(@NonNull InterfaceC85705c interfaceC85705c) {
            return interfaceC85705c instanceof C85710h ? interfaceC85705c : new C85704b(this.f62580a, interfaceC85705c);
        }
    }

    static {
        Paint paint = new Paint(1);
        f62555A = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public MaterialShapeDrawable() {
        this(new C19006a());
    }

    /* renamed from: V */
    public static int m51253V(int i14, int i15) {
        return (i14 * (i15 + (i15 >>> 7))) >>> 8;
    }

    @NonNull
    /* renamed from: m */
    public static MaterialShapeDrawable m51258m(Context context, float f14) {
        int iM172600c = C55414a.m172600c(context, C18818R.attr.colorSurface, MaterialShapeDrawable.class.getSimpleName());
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        materialShapeDrawable.m51275Q(context);
        materialShapeDrawable.m51285b0(ColorStateList.valueOf(iM172600c));
        materialShapeDrawable.m51284a0(f14);
        return materialShapeDrawable;
    }

    /* renamed from: A */
    public int m51259A() {
        return this.f62576w;
    }

    /* renamed from: B */
    public int m51260B() {
        C19005c c19005c = this.drawableState;
        return (int) (c19005c.f62600s * Math.sin(Math.toRadians(c19005c.f62601t)));
    }

    /* renamed from: C */
    public int m51261C() {
        C19005c c19005c = this.drawableState;
        return (int) (c19005c.f62600s * Math.cos(Math.toRadians(c19005c.f62601t)));
    }

    /* renamed from: D */
    public int m51262D() {
        return this.drawableState.f62599r;
    }

    @NonNull
    /* renamed from: E */
    public C19006a m51263E() {
        return this.drawableState.f62582a;
    }

    /* renamed from: F */
    public ColorStateList m51264F() {
        return this.drawableState.f62586e;
    }

    /* renamed from: G */
    public final float m51265G() {
        if (m51274P()) {
            return this.f62570q.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    /* renamed from: H */
    public float m51266H() {
        return this.drawableState.f62593l;
    }

    /* renamed from: I */
    public ColorStateList m51267I() {
        return this.drawableState.f62588g;
    }

    /* renamed from: J */
    public float m51268J() {
        return this.drawableState.f62582a.m51338r().mo269158a(m51312u());
    }

    /* renamed from: K */
    public float m51269K() {
        return this.drawableState.f62582a.m51340t().mo269158a(m51312u());
    }

    /* renamed from: L */
    public float m51270L() {
        return this.drawableState.f62597p;
    }

    /* renamed from: M */
    public float m51271M() {
        return m51314w() + m51270L();
    }

    /* renamed from: N */
    public final boolean m51272N() {
        C19005c c19005c = this.drawableState;
        int i14 = c19005c.f62598q;
        if (i14 == 1 || c19005c.f62599r <= 0) {
            return false;
        }
        return i14 == 2 || m51281X();
    }

    /* renamed from: O */
    public final boolean m51273O() {
        Paint.Style style = this.drawableState.f62603v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    /* renamed from: P */
    public final boolean m51274P() {
        Paint.Style style = this.drawableState.f62603v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f62570q.getStrokeWidth() > 0.0f;
    }

    /* renamed from: Q */
    public void m51275Q(Context context) {
        this.drawableState.f62583b = new C62640a(context);
        m51305n0();
    }

    /* renamed from: R */
    public final void m51276R() {
        super.invalidateSelf();
    }

    /* renamed from: S */
    public boolean m51277S() {
        C62640a c62640a = this.drawableState.f62583b;
        return c62640a != null && c62640a.m194962e();
    }

    /* renamed from: T */
    public boolean m51278T() {
        return this.drawableState.f62582a.m51341u(m51312u());
    }

    /* renamed from: U */
    public final void m51279U(@NonNull Canvas canvas) {
        if (m51272N()) {
            canvas.save();
            m51280W(canvas);
            if (!this.f62578y) {
                m51304n(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.f62577x.width() - getBounds().width());
            int iHeight = (int) (this.f62577x.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.f62577x.width()) + (this.drawableState.f62599r * 2) + iWidth, ((int) this.f62577x.height()) + (this.drawableState.f62599r * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f14 = (getBounds().left - this.drawableState.f62599r) - iWidth;
            float f15 = (getBounds().top - this.drawableState.f62599r) - iHeight;
            canvas2.translate(-f14, -f15);
            m51304n(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f14, f15, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    /* renamed from: W */
    public final void m51280W(@NonNull Canvas canvas) {
        canvas.translate(m51260B(), m51261C());
    }

    /* renamed from: X */
    public boolean m51281X() {
        if (m51278T()) {
            return false;
        }
        this.f62562i.isConvex();
        return false;
    }

    /* renamed from: Y */
    public void m51282Y(float f14) {
        setShapeAppearanceModel(this.drawableState.f62582a.m51343w(f14));
    }

    /* renamed from: Z */
    public void m51283Z(@NonNull InterfaceC85705c interfaceC85705c) {
        setShapeAppearanceModel(this.drawableState.f62582a.m51344x(interfaceC85705c));
    }

    /* renamed from: a0 */
    public void m51284a0(float f14) {
        C19005c c19005c = this.drawableState;
        if (c19005c.f62596o != f14) {
            c19005c.f62596o = f14;
            m51305n0();
        }
    }

    /* renamed from: b0 */
    public void m51285b0(ColorStateList colorStateList) {
        C19005c c19005c = this.drawableState;
        if (c19005c.f62585d != colorStateList) {
            c19005c.f62585d = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: c0 */
    public void m51286c0(float f14) {
        C19005c c19005c = this.drawableState;
        if (c19005c.f62592k != f14) {
            c19005c.f62592k = f14;
            this.f62560g = true;
            invalidateSelf();
        }
    }

    /* renamed from: d0 */
    public void m51287d0(int i14, int i15, int i16, int i17) {
        C19005c c19005c = this.drawableState;
        if (c19005c.f62590i == null) {
            c19005c.f62590i = new Rect();
        }
        this.drawableState.f62590i.set(i14, i15, i16, i17);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        this.f62569p.setColorFilter(this.f62574u);
        int alpha = this.f62569p.getAlpha();
        this.f62569p.setAlpha(m51253V(alpha, this.drawableState.f62594m));
        this.f62570q.setColorFilter(this.f62575v);
        this.f62570q.setStrokeWidth(this.drawableState.f62593l);
        int alpha2 = this.f62570q.getAlpha();
        this.f62570q.setAlpha(m51253V(alpha2, this.drawableState.f62594m));
        if (this.f62560g) {
            m51295i();
            m51291g(m51312u(), this.f62562i);
            this.f62560g = false;
        }
        m51279U(canvas);
        if (m51273O()) {
            m51306o(canvas);
        }
        if (m51274P()) {
            mo51309r(canvas);
        }
        this.f62569p.setAlpha(alpha);
        this.f62570q.setAlpha(alpha2);
    }

    /* renamed from: e0 */
    public void m51288e0(float f14) {
        C19005c c19005c = this.drawableState;
        if (c19005c.f62595n != f14) {
            c19005c.f62595n = f14;
            m51305n0();
        }
    }

    /* renamed from: f */
    public final PorterDuffColorFilter m51289f(@NonNull Paint paint, boolean z14) {
        if (!z14) {
            return null;
        }
        int color = paint.getColor();
        int iM51301l = m51301l(color);
        this.f62576w = iM51301l;
        if (iM51301l != color) {
            return new PorterDuffColorFilter(iM51301l, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    /* renamed from: f0 */
    public void m51290f0(boolean z14) {
        this.f62578y = z14;
    }

    /* renamed from: g */
    public final void m51291g(@NonNull RectF rectF, @NonNull Path path) {
        m51293h(rectF, path);
        if (this.drawableState.f62591j != 1.0f) {
            this.f62561h.reset();
            Matrix matrix = this.f62561h;
            float f14 = this.drawableState.f62591j;
            matrix.setScale(f14, f14, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f62561h);
        }
        path.computeBounds(this.f62577x, true);
    }

    /* renamed from: g0 */
    public void m51292g0(int i14) {
        this.f62571r.m262578d(i14);
        this.drawableState.f62602u = false;
        m51276R();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.drawableState.f62594m;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.drawableState;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(@NonNull Outline outline) {
        if (this.drawableState.f62598q == 2) {
            return;
        }
        if (m51278T()) {
            outline.setRoundRect(getBounds(), m51268J() * this.drawableState.f62592k);
        } else {
            m51291g(m51312u(), this.f62562i);
            C60556a.m189143f(outline, this.f62562i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        Rect rect2 = this.drawableState.f62590i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f62566m.set(getBounds());
        m51291g(m51312u(), this.f62562i);
        this.f62567n.setPath(this.f62562i, this.f62566m);
        this.f62566m.op(this.f62567n, Region.Op.DIFFERENCE);
        return this.f62566m;
    }

    /* renamed from: h */
    public final void m51293h(@NonNull RectF rectF, @NonNull Path path) {
        C19007b c19007b = this.f62573t;
        C19005c c19005c = this.drawableState;
        c19007b.m51383e(c19005c.f62582a, c19005c.f62592k, rectF, this.f62572s, path);
    }

    /* renamed from: h0 */
    public void m51294h0(float f14, int i14) {
        m51300k0(f14);
        m51298j0(ColorStateList.valueOf(i14));
    }

    /* renamed from: i */
    public final void m51295i() {
        C19006a c19006aM51345y = m51263E().m51345y(new C19004b(-m51265G()));
        this.f62568o = c19006aM51345y;
        this.f62573t.m51382d(c19006aM51345y, this.drawableState.f62592k, m51313v(), this.f62563j);
    }

    /* renamed from: i0 */
    public void m51296i0(float f14, ColorStateList colorStateList) {
        m51300k0(f14);
        m51298j0(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f62560g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.drawableState.f62588g;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.drawableState.f62587f;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.drawableState.f62586e;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.drawableState.f62585d;
        return colorStateList4 != null && colorStateList4.isStateful();
    }

    @NonNull
    /* renamed from: j */
    public final PorterDuffColorFilter m51297j(@NonNull ColorStateList colorStateList, @NonNull PorterDuff.Mode mode, boolean z14) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z14) {
            colorForState = m51301l(colorForState);
        }
        this.f62576w = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    /* renamed from: j0 */
    public void m51298j0(ColorStateList colorStateList) {
        C19005c c19005c = this.drawableState;
        if (c19005c.f62586e != colorStateList) {
            c19005c.f62586e = colorStateList;
            onStateChange(getState());
        }
    }

    @NonNull
    /* renamed from: k */
    public final PorterDuffColorFilter m51299k(ColorStateList colorStateList, PorterDuff.Mode mode, @NonNull Paint paint, boolean z14) {
        return (colorStateList == null || mode == null) ? m51289f(paint, z14) : m51297j(colorStateList, mode, z14);
    }

    /* renamed from: k0 */
    public void m51300k0(float f14) {
        this.drawableState.f62593l = f14;
        invalidateSelf();
    }

    /* renamed from: l */
    public int m51301l(int i14) {
        float fM51271M = m51271M() + m51317z();
        C62640a c62640a = this.drawableState.f62583b;
        return c62640a != null ? c62640a.m194960c(i14, fM51271M) : i14;
    }

    /* renamed from: l0 */
    public final boolean m51302l0(int[] iArr) {
        boolean z14;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.drawableState.f62585d == null || color2 == (colorForState2 = this.drawableState.f62585d.getColorForState(iArr, (color2 = this.f62569p.getColor())))) {
            z14 = false;
        } else {
            this.f62569p.setColor(colorForState2);
            z14 = true;
        }
        if (this.drawableState.f62586e == null || color == (colorForState = this.drawableState.f62586e.getColorForState(iArr, (color = this.f62570q.getColor())))) {
            return z14;
        }
        this.f62570q.setColor(colorForState);
        return true;
    }

    /* renamed from: m0 */
    public final boolean m51303m0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f62574u;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f62575v;
        C19005c c19005c = this.drawableState;
        this.f62574u = m51299k(c19005c.f62588g, c19005c.f62589h, this.f62569p, true);
        C19005c c19005c2 = this.drawableState;
        this.f62575v = m51299k(c19005c2.f62587f, c19005c2.f62589h, this.f62570q, false);
        C19005c c19005c3 = this.drawableState;
        if (c19005c3.f62602u) {
            this.f62571r.m262578d(c19005c3.f62588g.getColorForState(getState(), 0));
        }
        return (C42821d.m135045a(porterDuffColorFilter, this.f62574u) && C42821d.m135045a(porterDuffColorFilter2, this.f62575v)) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        this.drawableState = new C19005c(this.drawableState);
        return this;
    }

    /* renamed from: n */
    public final void m51304n(@NonNull Canvas canvas) {
        if (this.f62559f.cardinality() > 0) {
            Log.w(f62556z, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.drawableState.f62600s != 0) {
            canvas.drawPath(this.f62562i, this.f62571r.m262577c());
        }
        for (int i14 = 0; i14 < 4; i14++) {
            this.f62557d[i14].m51440b(this.f62571r, this.drawableState.f62599r, canvas);
            this.f62558e[i14].m51440b(this.f62571r, this.drawableState.f62599r, canvas);
        }
        if (this.f62578y) {
            int iM51260B = m51260B();
            int iM51261C = m51261C();
            canvas.translate(-iM51260B, -iM51261C);
            canvas.drawPath(this.f62562i, f62555A);
            canvas.translate(iM51260B, iM51261C);
        }
    }

    /* renamed from: n0 */
    public final void m51305n0() {
        float fM51271M = m51271M();
        this.drawableState.f62599r = (int) Math.ceil(0.75f * fM51271M);
        this.drawableState.f62600s = (int) Math.ceil(fM51271M * 0.25f);
        m51303m0();
        m51276R();
    }

    /* renamed from: o */
    public final void m51306o(@NonNull Canvas canvas) {
        m51308q(canvas, this.f62569p, this.f62562i, this.drawableState.f62582a, m51312u());
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f62560g = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.C18973k.b
    public boolean onStateChange(int[] iArr) {
        boolean z14 = m51302l0(iArr) || m51303m0();
        if (z14) {
            invalidateSelf();
        }
        return z14;
    }

    /* renamed from: p */
    public void m51307p(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull Path path, @NonNull RectF rectF) {
        m51308q(canvas, paint, path, this.drawableState.f62582a, rectF);
    }

    /* renamed from: q */
    public final void m51308q(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull Path path, @NonNull C19006a c19006a, @NonNull RectF rectF) {
        if (!c19006a.m51341u(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fMo269158a = c19006a.m51340t().mo269158a(rectF) * this.drawableState.f62592k;
            canvas.drawRoundRect(rectF, fMo269158a, fMo269158a, paint);
        }
    }

    /* renamed from: r */
    public void mo51309r(@NonNull Canvas canvas) {
        m51308q(canvas, this.f62570q, this.f62563j, this.f62568o, m51313v());
    }

    /* renamed from: s */
    public float m51310s() {
        return this.drawableState.f62582a.m51331j().mo269158a(m51312u());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
        C19005c c19005c = this.drawableState;
        if (c19005c.f62594m != i14) {
            c19005c.f62594m = i14;
            m51276R();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.drawableState.f62584c = colorFilter;
        m51276R();
    }

    @Override // yl3.InterfaceC85712j
    public void setShapeAppearanceModel(@NonNull C19006a c19006a) {
        this.drawableState.f62582a = c19006a;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i14) {
        setTintList(ColorStateList.valueOf(i14));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.drawableState.f62588g = colorStateList;
        m51303m0();
        m51276R();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        C19005c c19005c = this.drawableState;
        if (c19005c.f62589h != mode) {
            c19005c.f62589h = mode;
            m51303m0();
            m51276R();
        }
    }

    /* renamed from: t */
    public float m51311t() {
        return this.drawableState.f62582a.m51333l().mo269158a(m51312u());
    }

    @NonNull
    /* renamed from: u */
    public RectF m51312u() {
        this.f62564k.set(getBounds());
        return this.f62564k;
    }

    @NonNull
    /* renamed from: v */
    public final RectF m51313v() {
        this.f62565l.set(m51312u());
        float fM51265G = m51265G();
        this.f62565l.inset(fM51265G, fM51265G);
        return this.f62565l;
    }

    /* renamed from: w */
    public float m51314w() {
        return this.drawableState.f62596o;
    }

    /* renamed from: x */
    public ColorStateList m51315x() {
        return this.drawableState.f62585d;
    }

    /* renamed from: y */
    public float m51316y() {
        return this.drawableState.f62592k;
    }

    /* renamed from: z */
    public float m51317z() {
        return this.drawableState.f62595n;
    }

    public MaterialShapeDrawable(@NonNull Context context, AttributeSet attributeSet, int i14, int i15) {
        this(C19006a.m51325e(context, attributeSet, i14, i15).m51365m());
    }

    public MaterialShapeDrawable(@NonNull C19006a c19006a) {
        this(new C19005c(c19006a, null));
    }

    public MaterialShapeDrawable(@NonNull C19005c c19005c) {
        C19007b c19007b;
        this.f62557d = new C19008c.g[4];
        this.f62558e = new C19008c.g[4];
        this.f62559f = new BitSet(8);
        this.f62561h = new Matrix();
        this.f62562i = new Path();
        this.f62563j = new Path();
        this.f62564k = new RectF();
        this.f62565l = new RectF();
        this.f62566m = new Region();
        this.f62567n = new Region();
        Paint paint = new Paint(1);
        this.f62569p = paint;
        Paint paint2 = new Paint(1);
        this.f62570q = paint2;
        this.f62571r = new C83222a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            c19007b = C19007b.m51378k();
        } else {
            c19007b = new C19007b();
        }
        this.f62573t = c19007b;
        this.f62577x = new RectF();
        this.f62578y = true;
        this.drawableState = c19005c;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m51303m0();
        m51302l0(getState());
        this.f62572s = new C19003a();
    }

    /* renamed from: com.google.android.material.shape.MaterialShapeDrawable$c */
    public static class C19005c extends Drawable.ConstantState {

        /* renamed from: a */
        @NonNull
        public C19006a f62582a;

        /* renamed from: b */
        public C62640a f62583b;

        /* renamed from: c */
        public ColorFilter f62584c;

        /* renamed from: d */
        public ColorStateList f62585d;

        /* renamed from: e */
        public ColorStateList f62586e;

        /* renamed from: f */
        public ColorStateList f62587f;

        /* renamed from: g */
        public ColorStateList f62588g;

        /* renamed from: h */
        public PorterDuff.Mode f62589h;

        /* renamed from: i */
        public Rect f62590i;

        /* renamed from: j */
        public float f62591j;

        /* renamed from: k */
        public float f62592k;

        /* renamed from: l */
        public float f62593l;

        /* renamed from: m */
        public int f62594m;

        /* renamed from: n */
        public float f62595n;

        /* renamed from: o */
        public float f62596o;

        /* renamed from: p */
        public float f62597p;

        /* renamed from: q */
        public int f62598q;

        /* renamed from: r */
        public int f62599r;

        /* renamed from: s */
        public int f62600s;

        /* renamed from: t */
        public int f62601t;

        /* renamed from: u */
        public boolean f62602u;

        /* renamed from: v */
        public Paint.Style f62603v;

        public C19005c(@NonNull C19006a c19006a, C62640a c62640a) {
            this.f62585d = null;
            this.f62586e = null;
            this.f62587f = null;
            this.f62588g = null;
            this.f62589h = PorterDuff.Mode.SRC_IN;
            this.f62590i = null;
            this.f62591j = 1.0f;
            this.f62592k = 1.0f;
            this.f62594m = SuggestionResultType.REGION;
            this.f62595n = 0.0f;
            this.f62596o = 0.0f;
            this.f62597p = 0.0f;
            this.f62598q = 0;
            this.f62599r = 0;
            this.f62600s = 0;
            this.f62601t = 0;
            this.f62602u = false;
            this.f62603v = Paint.Style.FILL_AND_STROKE;
            this.f62582a = c19006a;
            this.f62583b = c62640a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this);
            materialShapeDrawable.f62560g = true;
            return materialShapeDrawable;
        }

        public C19005c(@NonNull C19005c c19005c) {
            this.f62585d = null;
            this.f62586e = null;
            this.f62587f = null;
            this.f62588g = null;
            this.f62589h = PorterDuff.Mode.SRC_IN;
            this.f62590i = null;
            this.f62591j = 1.0f;
            this.f62592k = 1.0f;
            this.f62594m = SuggestionResultType.REGION;
            this.f62595n = 0.0f;
            this.f62596o = 0.0f;
            this.f62597p = 0.0f;
            this.f62598q = 0;
            this.f62599r = 0;
            this.f62600s = 0;
            this.f62601t = 0;
            this.f62602u = false;
            this.f62603v = Paint.Style.FILL_AND_STROKE;
            this.f62582a = c19005c.f62582a;
            this.f62583b = c19005c.f62583b;
            this.f62593l = c19005c.f62593l;
            this.f62584c = c19005c.f62584c;
            this.f62585d = c19005c.f62585d;
            this.f62586e = c19005c.f62586e;
            this.f62589h = c19005c.f62589h;
            this.f62588g = c19005c.f62588g;
            this.f62594m = c19005c.f62594m;
            this.f62591j = c19005c.f62591j;
            this.f62600s = c19005c.f62600s;
            this.f62598q = c19005c.f62598q;
            this.f62602u = c19005c.f62602u;
            this.f62592k = c19005c.f62592k;
            this.f62595n = c19005c.f62595n;
            this.f62596o = c19005c.f62596o;
            this.f62597p = c19005c.f62597p;
            this.f62599r = c19005c.f62599r;
            this.f62601t = c19005c.f62601t;
            this.f62587f = c19005c.f62587f;
            this.f62603v = c19005c.f62603v;
            if (c19005c.f62590i != null) {
                this.f62590i = new Rect(c19005c.f62590i);
            }
        }
    }
}
