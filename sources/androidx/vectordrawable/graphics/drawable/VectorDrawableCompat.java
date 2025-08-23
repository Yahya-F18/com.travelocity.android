package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import com.expedia.bookings.data.SuggestionResultType;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p034b3.C5935d;
import p034b3.C5939h;
import p034b3.C5942k;
import p052c3.C7444e;
import p167d3.C21209a;
import p203e8.C24301a;

/* loaded from: classes12.dex */
public class VectorDrawableCompat extends VectorDrawableCommon {

    /* renamed from: n */
    public static final PorterDuff.Mode f26563n = PorterDuff.Mode.SRC_IN;

    /* renamed from: e */
    public C4825h f26564e;

    /* renamed from: f */
    public PorterDuffColorFilter f26565f;

    /* renamed from: g */
    public ColorFilter f26566g;

    /* renamed from: h */
    public boolean f26567h;

    /* renamed from: i */
    public boolean f26568i;

    /* renamed from: j */
    public Drawable.ConstantState f26569j;

    /* renamed from: k */
    public final float[] f26570k;

    /* renamed from: l */
    public final Matrix f26571l;

    /* renamed from: m */
    public final Rect f26572m;

    /* renamed from: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$b */
    public static class C4819b extends AbstractC4823f {
        public C4819b() {
        }

        /* renamed from: f */
        private void m23082f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f26599b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f26598a = C7444e.m31291d(string2);
            }
            this.f26600c = C5942k.m26654k(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.AbstractC4823f
        /* renamed from: c */
        public boolean mo23083c() {
            return true;
        }

        /* renamed from: e */
        public void m23084e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (C5942k.m26659p(xmlPullParser, "pathData")) {
                TypedArray typedArrayM26660q = C5942k.m26660q(resources, theme, attributeSet, C24301a.f86196d);
                m23082f(typedArrayM26660q, xmlPullParser);
                typedArrayM26660q.recycle();
            }
        }

        public C4819b(C4819b c4819b) {
            super(c4819b);
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$e */
    public static abstract class AbstractC4822e {
        public AbstractC4822e() {
        }

        /* renamed from: a */
        public boolean mo23085a() {
            return false;
        }

        /* renamed from: b */
        public boolean mo23086b(int[] iArr) {
            return false;
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$h */
    public static class C4825h extends Drawable.ConstantState {

        /* renamed from: a */
        public int f26619a;

        /* renamed from: b */
        public C4824g f26620b;

        /* renamed from: c */
        public ColorStateList f26621c;

        /* renamed from: d */
        public PorterDuff.Mode f26622d;

        /* renamed from: e */
        public boolean f26623e;

        /* renamed from: f */
        public Bitmap f26624f;

        /* renamed from: g */
        public ColorStateList f26625g;

        /* renamed from: h */
        public PorterDuff.Mode f26626h;

        /* renamed from: i */
        public int f26627i;

        /* renamed from: j */
        public boolean f26628j;

        /* renamed from: k */
        public boolean f26629k;

        /* renamed from: l */
        public Paint f26630l;

        public C4825h(C4825h c4825h) {
            this.f26621c = null;
            this.f26622d = VectorDrawableCompat.f26563n;
            if (c4825h != null) {
                this.f26619a = c4825h.f26619a;
                C4824g c4824g = new C4824g(c4825h.f26620b);
                this.f26620b = c4824g;
                if (c4825h.f26620b.f26607e != null) {
                    c4824g.f26607e = new Paint(c4825h.f26620b.f26607e);
                }
                if (c4825h.f26620b.f26606d != null) {
                    this.f26620b.f26606d = new Paint(c4825h.f26620b.f26606d);
                }
                this.f26621c = c4825h.f26621c;
                this.f26622d = c4825h.f26622d;
                this.f26623e = c4825h.f26623e;
            }
        }

        /* renamed from: a */
        public boolean m23102a(int i14, int i15) {
            return i14 == this.f26624f.getWidth() && i15 == this.f26624f.getHeight();
        }

        /* renamed from: b */
        public boolean m23103b() {
            return !this.f26629k && this.f26625g == this.f26621c && this.f26626h == this.f26622d && this.f26628j == this.f26623e && this.f26627i == this.f26620b.getRootAlpha();
        }

        /* renamed from: c */
        public void m23104c(int i14, int i15) {
            if (this.f26624f == null || !m23102a(i14, i15)) {
                this.f26624f = Bitmap.createBitmap(i14, i15, Bitmap.Config.ARGB_8888);
                this.f26629k = true;
            }
        }

        /* renamed from: d */
        public void m23105d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f26624f, (Rect) null, rect, m23106e(colorFilter));
        }

        /* renamed from: e */
        public Paint m23106e(ColorFilter colorFilter) {
            if (!m23107f() && colorFilter == null) {
                return null;
            }
            if (this.f26630l == null) {
                Paint paint = new Paint();
                this.f26630l = paint;
                paint.setFilterBitmap(true);
            }
            this.f26630l.setAlpha(this.f26620b.getRootAlpha());
            this.f26630l.setColorFilter(colorFilter);
            return this.f26630l;
        }

        /* renamed from: f */
        public boolean m23107f() {
            return this.f26620b.getRootAlpha() < 255;
        }

        /* renamed from: g */
        public boolean m23108g() {
            return this.f26620b.m23100f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f26619a;
        }

        /* renamed from: h */
        public boolean m23109h(int[] iArr) {
            boolean zM23101g = this.f26620b.m23101g(iArr);
            this.f26629k |= zM23101g;
            return zM23101g;
        }

        /* renamed from: i */
        public void m23110i() {
            this.f26625g = this.f26621c;
            this.f26626h = this.f26622d;
            this.f26627i = this.f26620b.getRootAlpha();
            this.f26628j = this.f26623e;
            this.f26629k = false;
        }

        /* renamed from: j */
        public void m23111j(int i14, int i15) {
            this.f26624f.eraseColor(0);
            this.f26620b.m23096b(new Canvas(this.f26624f), i14, i15, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new VectorDrawableCompat(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new VectorDrawableCompat(this);
        }

        public C4825h() {
            this.f26621c = null;
            this.f26622d = VectorDrawableCompat.f26563n;
            this.f26620b = new C4824g();
        }
    }

    public VectorDrawableCompat() {
        this.f26568i = true;
        this.f26570k = new float[9];
        this.f26571l = new Matrix();
        this.f26572m = new Rect();
        this.f26564e = new C4825h();
    }

    /* renamed from: a */
    public static int m23073a(int i14, float f14) {
        return (i14 & 16777215) | (((int) (Color.alpha(i14) * f14)) << 24);
    }

    /* renamed from: b */
    public static VectorDrawableCompat m23074b(@NonNull Resources resources, int i14, Resources.Theme theme) {
        VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
        vectorDrawableCompat.f26562d = C5939h.m26623e(resources, i14, theme);
        vectorDrawableCompat.f26569j = new C4826i(vectorDrawableCompat.f26562d.getConstantState());
        return vectorDrawableCompat;
    }

    /* renamed from: f */
    public static PorterDuff.Mode m23075f(int i14, PorterDuff.Mode mode) {
        if (i14 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i14 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i14 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i14) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    /* renamed from: c */
    public Object m23076c(String str) {
        return this.f26564e.f26620b.f26618p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f26562d;
        if (drawable == null) {
            return false;
        }
        C21209a.m62319b(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    /* renamed from: d */
    public final void m23077d(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C4825h c4825h = this.f26564e;
        C4824g c4824g = c4825h.f26620b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c4824g.f26610h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z14 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                C4821d c4821d = (C4821d) arrayDeque.peek();
                if ("path".equals(name)) {
                    C4820c c4820c = new C4820c();
                    c4820c.m23089g(resources, attributeSet, theme, xmlPullParser);
                    c4821d.f26586b.add(c4820c);
                    if (c4820c.getPathName() != null) {
                        c4824g.f26618p.put(c4820c.getPathName(), c4820c);
                    }
                    c4825h.f26619a = c4820c.f26601d | c4825h.f26619a;
                    z14 = false;
                } else if ("clip-path".equals(name)) {
                    C4819b c4819b = new C4819b();
                    c4819b.m23084e(resources, attributeSet, theme, xmlPullParser);
                    c4821d.f26586b.add(c4819b);
                    if (c4819b.getPathName() != null) {
                        c4824g.f26618p.put(c4819b.getPathName(), c4819b);
                    }
                    c4825h.f26619a = c4819b.f26601d | c4825h.f26619a;
                } else if ("group".equals(name)) {
                    C4821d c4821d2 = new C4821d();
                    c4821d2.m23091c(resources, attributeSet, theme, xmlPullParser);
                    c4821d.f26586b.add(c4821d2);
                    arrayDeque.push(c4821d2);
                    if (c4821d2.getGroupName() != null) {
                        c4824g.f26618p.put(c4821d2.getGroupName(), c4821d2);
                    }
                    c4825h.f26619a = c4821d2.f26595k | c4825h.f26619a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z14) {
            throw new XmlPullParserException("no path defined");
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f26572m);
        if (this.f26572m.width() <= 0 || this.f26572m.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f26566g;
        if (colorFilter == null) {
            colorFilter = this.f26565f;
        }
        canvas.getMatrix(this.f26571l);
        this.f26571l.getValues(this.f26570k);
        float fAbs = Math.abs(this.f26570k[0]);
        float fAbs2 = Math.abs(this.f26570k[4]);
        float fAbs3 = Math.abs(this.f26570k[1]);
        float fAbs4 = Math.abs(this.f26570k[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iMin = Math.min(2048, (int) (this.f26572m.width() * fAbs));
        int iMin2 = Math.min(2048, (int) (this.f26572m.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f26572m;
        canvas.translate(rect.left, rect.top);
        if (m23078e()) {
            canvas.translate(this.f26572m.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f26572m.offsetTo(0, 0);
        this.f26564e.m23104c(iMin, iMin2);
        if (!this.f26568i) {
            this.f26564e.m23111j(iMin, iMin2);
        } else if (!this.f26564e.m23103b()) {
            this.f26564e.m23111j(iMin, iMin2);
            this.f26564e.m23110i();
        }
        this.f26564e.m23105d(canvas, colorFilter, this.f26572m);
        canvas.restoreToCount(iSave);
    }

    /* renamed from: e */
    public final boolean m23078e() {
        return isAutoMirrored() && C21209a.m62323f(this) == 1;
    }

    /* renamed from: g */
    public void m23079g(boolean z14) {
        this.f26568i = z14;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f26562d;
        return drawable != null ? C21209a.m62321d(drawable) : this.f26564e.f26620b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.f26564e.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f26562d;
        return drawable != null ? C21209a.m62322e(drawable) : this.f26566g;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f26562d != null) {
            return new C4826i(this.f26562d.getConstantState());
        }
        this.f26564e.f26619a = getChangingConfigurations();
        return this.f26564e;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f26562d;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f26564e.f26620b.f26612j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f26562d;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f26564e.f26620b.f26611i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    /* renamed from: h */
    public final void m23080h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        C4825h c4825h = this.f26564e;
        C4824g c4824g = c4825h.f26620b;
        c4825h.f26622d = m23075f(C5942k.m26654k(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListM26650g = C5942k.m26650g(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListM26650g != null) {
            c4825h.f26621c = colorStateListM26650g;
        }
        c4825h.f26623e = C5942k.m26648e(typedArray, xmlPullParser, "autoMirrored", 5, c4825h.f26623e);
        c4824g.f26613k = C5942k.m26653j(typedArray, xmlPullParser, "viewportWidth", 7, c4824g.f26613k);
        float fM26653j = C5942k.m26653j(typedArray, xmlPullParser, "viewportHeight", 8, c4824g.f26614l);
        c4824g.f26614l = fM26653j;
        if (c4824g.f26613k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (fM26653j <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        c4824g.f26611i = typedArray.getDimension(3, c4824g.f26611i);
        float dimension = typedArray.getDimension(2, c4824g.f26612j);
        c4824g.f26612j = dimension;
        if (c4824g.f26611i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        c4824g.setAlpha(C5942k.m26653j(typedArray, xmlPullParser, "alpha", 4, c4824g.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            c4824g.f26616n = string;
            c4824g.f26618p.put(string, c4824g);
        }
    }

    /* renamed from: i */
    public PorterDuffColorFilter m23081i(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f26562d;
        return drawable != null ? C21209a.m62325h(drawable) : this.f26564e.f26623e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        C4825h c4825h = this.f26564e;
        if (c4825h == null) {
            return false;
        }
        if (c4825h.m23108g()) {
            return true;
        }
        ColorStateList colorStateList = this.f26564e.f26621c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f26567h && super.mutate() == this) {
            this.f26564e = new C4825h(this.f26564e);
            this.f26567h = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z14;
        PorterDuff.Mode mode;
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        C4825h c4825h = this.f26564e;
        ColorStateList colorStateList = c4825h.f26621c;
        if (colorStateList == null || (mode = c4825h.f26622d) == null) {
            z14 = false;
        } else {
            this.f26565f = m23081i(this.f26565f, colorStateList, mode);
            invalidateSelf();
            z14 = true;
        }
        if (!c4825h.m23108g() || !c4825h.m23109h(iArr)) {
            return z14;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j14) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j14);
        } else {
            super.scheduleSelf(runnable, j14);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            drawable.setAlpha(i14);
        } else if (this.f26564e.f26620b.getRootAlpha() != i14) {
            this.f26564e.f26620b.setRootAlpha(i14);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z14) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            C21209a.m62327j(drawable, z14);
        } else {
            this.f26564e.f26623e = z14;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i14) {
        super.setChangingConfigurations(i14);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i14, PorterDuff.Mode mode) {
        super.setColorFilter(i14, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z14) {
        super.setFilterBitmap(z14);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f14, float f15) {
        super.setHotspot(f14, f15);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i14, int i15, int i16, int i17) {
        super.setHotspotBounds(i14, i15, i16, i17);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i14) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            C21209a.m62331n(drawable, i14);
        } else {
            setTintList(ColorStateList.valueOf(i14));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            C21209a.m62332o(drawable, colorStateList);
            return;
        }
        C4825h c4825h = this.f26564e;
        if (c4825h.f26621c != colorStateList) {
            c4825h.f26621c = colorStateList;
            this.f26565f = m23081i(this.f26565f, colorStateList, c4825h.f26622d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            C21209a.m62333p(drawable, mode);
            return;
        }
        C4825h c4825h = this.f26564e;
        if (c4825h.f26622d != mode) {
            c4825h.f26622d = mode;
            this.f26565f = m23081i(this.f26565f, c4825h.f26621c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z14, boolean z15) {
        Drawable drawable = this.f26562d;
        return drawable != null ? drawable.setVisible(z14, z15) : super.setVisible(z14, z15);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$i */
    public static class C4826i extends Drawable.ConstantState {

        /* renamed from: a */
        public final Drawable.ConstantState f26631a;

        public C4826i(Drawable.ConstantState constantState) {
            this.f26631a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f26631a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f26631a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.f26562d = (VectorDrawable) this.f26631a.newDrawable();
            return vectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.f26562d = (VectorDrawable) this.f26631a.newDrawable(resources);
            return vectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.f26562d = (VectorDrawable) this.f26631a.newDrawable(resources, theme);
            return vectorDrawableCompat;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f26566g = colorFilter;
            invalidateSelf();
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$f */
    public static abstract class AbstractC4823f extends AbstractC4822e {

        /* renamed from: a */
        public C7444e.b[] f26598a;

        /* renamed from: b */
        public String f26599b;

        /* renamed from: c */
        public int f26600c;

        /* renamed from: d */
        public int f26601d;

        public AbstractC4823f() {
            super();
            this.f26598a = null;
            this.f26600c = 0;
        }

        /* renamed from: c */
        public boolean mo23083c() {
            return false;
        }

        /* renamed from: d */
        public void m23094d(Path path) {
            path.reset();
            C7444e.b[] bVarArr = this.f26598a;
            if (bVarArr != null) {
                C7444e.b.m31306h(bVarArr, path);
            }
        }

        public C7444e.b[] getPathData() {
            return this.f26598a;
        }

        public String getPathName() {
            return this.f26599b;
        }

        public void setPathData(C7444e.b[] bVarArr) {
            if (C7444e.m31289b(this.f26598a, bVarArr)) {
                C7444e.m31298k(this.f26598a, bVarArr);
            } else {
                this.f26598a = C7444e.m31293f(bVarArr);
            }
        }

        public AbstractC4823f(AbstractC4823f abstractC4823f) {
            super();
            this.f26598a = null;
            this.f26600c = 0;
            this.f26599b = abstractC4823f.f26599b;
            this.f26601d = abstractC4823f.f26601d;
            this.f26598a = C7444e.m31293f(abstractC4823f.f26598a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            C21209a.m62324g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C4825h c4825h = this.f26564e;
        c4825h.f26620b = new C4824g();
        TypedArray typedArrayM26660q = C5942k.m26660q(resources, theme, attributeSet, C24301a.f86193a);
        m23080h(typedArrayM26660q, xmlPullParser, theme);
        typedArrayM26660q.recycle();
        c4825h.f26619a = getChangingConfigurations();
        c4825h.f26629k = true;
        m23077d(resources, xmlPullParser, attributeSet, theme);
        this.f26565f = m23081i(this.f26565f, c4825h.f26621c, c4825h.f26622d);
    }

    public VectorDrawableCompat(@NonNull C4825h c4825h) {
        this.f26568i = true;
        this.f26570k = new float[9];
        this.f26571l = new Matrix();
        this.f26572m = new Rect();
        this.f26564e = c4825h;
        this.f26565f = m23081i(this.f26565f, c4825h.f26621c, c4825h.f26622d);
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$c */
    public static class C4820c extends AbstractC4823f {

        /* renamed from: e */
        public int[] f26573e;

        /* renamed from: f */
        public C5935d f26574f;

        /* renamed from: g */
        public float f26575g;

        /* renamed from: h */
        public C5935d f26576h;

        /* renamed from: i */
        public float f26577i;

        /* renamed from: j */
        public float f26578j;

        /* renamed from: k */
        public float f26579k;

        /* renamed from: l */
        public float f26580l;

        /* renamed from: m */
        public float f26581m;

        /* renamed from: n */
        public Paint.Cap f26582n;

        /* renamed from: o */
        public Paint.Join f26583o;

        /* renamed from: p */
        public float f26584p;

        public C4820c() {
            this.f26575g = 0.0f;
            this.f26577i = 1.0f;
            this.f26578j = 1.0f;
            this.f26579k = 0.0f;
            this.f26580l = 1.0f;
            this.f26581m = 0.0f;
            this.f26582n = Paint.Cap.BUTT;
            this.f26583o = Paint.Join.MITER;
            this.f26584p = 4.0f;
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.AbstractC4822e
        /* renamed from: a */
        public boolean mo23085a() {
            return this.f26576h.m26589i() || this.f26574f.m26589i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.AbstractC4822e
        /* renamed from: b */
        public boolean mo23086b(int[] iArr) {
            return this.f26574f.m26590j(iArr) | this.f26576h.m26590j(iArr);
        }

        /* renamed from: e */
        public final Paint.Cap m23087e(int i14, Paint.Cap cap) {
            return i14 != 0 ? i14 != 1 ? i14 != 2 ? cap : Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }

        /* renamed from: f */
        public final Paint.Join m23088f(int i14, Paint.Join join) {
            return i14 != 0 ? i14 != 1 ? i14 != 2 ? join : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER;
        }

        /* renamed from: g */
        public void m23089g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayM26660q = C5942k.m26660q(resources, theme, attributeSet, C24301a.f86195c);
            m23090h(typedArrayM26660q, xmlPullParser, theme);
            typedArrayM26660q.recycle();
        }

        public float getFillAlpha() {
            return this.f26578j;
        }

        public int getFillColor() {
            return this.f26576h.m26586e();
        }

        public float getStrokeAlpha() {
            return this.f26577i;
        }

        public int getStrokeColor() {
            return this.f26574f.m26586e();
        }

        public float getStrokeWidth() {
            return this.f26575g;
        }

        public float getTrimPathEnd() {
            return this.f26580l;
        }

        public float getTrimPathOffset() {
            return this.f26581m;
        }

        public float getTrimPathStart() {
            return this.f26579k;
        }

        /* renamed from: h */
        public final void m23090h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f26573e = null;
            if (C5942k.m26659p(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f26599b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f26598a = C7444e.m31291d(string2);
                }
                this.f26576h = C5942k.m26652i(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f26578j = C5942k.m26653j(typedArray, xmlPullParser, "fillAlpha", 12, this.f26578j);
                this.f26582n = m23087e(C5942k.m26654k(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f26582n);
                this.f26583o = m23088f(C5942k.m26654k(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f26583o);
                this.f26584p = C5942k.m26653j(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f26584p);
                this.f26574f = C5942k.m26652i(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f26577i = C5942k.m26653j(typedArray, xmlPullParser, "strokeAlpha", 11, this.f26577i);
                this.f26575g = C5942k.m26653j(typedArray, xmlPullParser, "strokeWidth", 4, this.f26575g);
                this.f26580l = C5942k.m26653j(typedArray, xmlPullParser, "trimPathEnd", 6, this.f26580l);
                this.f26581m = C5942k.m26653j(typedArray, xmlPullParser, "trimPathOffset", 7, this.f26581m);
                this.f26579k = C5942k.m26653j(typedArray, xmlPullParser, "trimPathStart", 5, this.f26579k);
                this.f26600c = C5942k.m26654k(typedArray, xmlPullParser, "fillType", 13, this.f26600c);
            }
        }

        public void setFillAlpha(float f14) {
            this.f26578j = f14;
        }

        public void setFillColor(int i14) {
            this.f26576h.m26591k(i14);
        }

        public void setStrokeAlpha(float f14) {
            this.f26577i = f14;
        }

        public void setStrokeColor(int i14) {
            this.f26574f.m26591k(i14);
        }

        public void setStrokeWidth(float f14) {
            this.f26575g = f14;
        }

        public void setTrimPathEnd(float f14) {
            this.f26580l = f14;
        }

        public void setTrimPathOffset(float f14) {
            this.f26581m = f14;
        }

        public void setTrimPathStart(float f14) {
            this.f26579k = f14;
        }

        public C4820c(C4820c c4820c) {
            super(c4820c);
            this.f26575g = 0.0f;
            this.f26577i = 1.0f;
            this.f26578j = 1.0f;
            this.f26579k = 0.0f;
            this.f26580l = 1.0f;
            this.f26581m = 0.0f;
            this.f26582n = Paint.Cap.BUTT;
            this.f26583o = Paint.Join.MITER;
            this.f26584p = 4.0f;
            this.f26573e = c4820c.f26573e;
            this.f26574f = c4820c.f26574f;
            this.f26575g = c4820c.f26575g;
            this.f26577i = c4820c.f26577i;
            this.f26576h = c4820c.f26576h;
            this.f26600c = c4820c.f26600c;
            this.f26578j = c4820c.f26578j;
            this.f26579k = c4820c.f26579k;
            this.f26580l = c4820c.f26580l;
            this.f26581m = c4820c.f26581m;
            this.f26582n = c4820c.f26582n;
            this.f26583o = c4820c.f26583o;
            this.f26584p = c4820c.f26584p;
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$g */
    public static class C4824g {

        /* renamed from: q */
        public static final Matrix f26602q = new Matrix();

        /* renamed from: a */
        public final Path f26603a;

        /* renamed from: b */
        public final Path f26604b;

        /* renamed from: c */
        public final Matrix f26605c;

        /* renamed from: d */
        public Paint f26606d;

        /* renamed from: e */
        public Paint f26607e;

        /* renamed from: f */
        public PathMeasure f26608f;

        /* renamed from: g */
        public int f26609g;

        /* renamed from: h */
        public final C4821d f26610h;

        /* renamed from: i */
        public float f26611i;

        /* renamed from: j */
        public float f26612j;

        /* renamed from: k */
        public float f26613k;

        /* renamed from: l */
        public float f26614l;

        /* renamed from: m */
        public int f26615m;

        /* renamed from: n */
        public String f26616n;

        /* renamed from: o */
        public Boolean f26617o;

        /* renamed from: p */
        public final C1737a<String, Object> f26618p;

        public C4824g() {
            this.f26605c = new Matrix();
            this.f26611i = 0.0f;
            this.f26612j = 0.0f;
            this.f26613k = 0.0f;
            this.f26614l = 0.0f;
            this.f26615m = SuggestionResultType.REGION;
            this.f26616n = null;
            this.f26617o = null;
            this.f26618p = new C1737a<>();
            this.f26610h = new C4821d();
            this.f26603a = new Path();
            this.f26604b = new Path();
        }

        /* renamed from: a */
        public static float m23095a(float f14, float f15, float f16, float f17) {
            return (f14 * f17) - (f15 * f16);
        }

        /* renamed from: b */
        public void m23096b(Canvas canvas, int i14, int i15, ColorFilter colorFilter) {
            m23097c(this.f26610h, f26602q, canvas, i14, i15, colorFilter);
        }

        /* renamed from: c */
        public final void m23097c(C4821d c4821d, Matrix matrix, Canvas canvas, int i14, int i15, ColorFilter colorFilter) {
            C4821d c4821d2 = c4821d;
            c4821d2.f26585a.set(matrix);
            c4821d2.f26585a.preConcat(c4821d2.f26594j);
            canvas.save();
            int i16 = 0;
            while (i16 < c4821d2.f26586b.size()) {
                AbstractC4822e abstractC4822e = c4821d2.f26586b.get(i16);
                if (abstractC4822e instanceof C4821d) {
                    m23097c((C4821d) abstractC4822e, c4821d2.f26585a, canvas, i14, i15, colorFilter);
                } else if (abstractC4822e instanceof AbstractC4823f) {
                    m23098d(c4821d2, (AbstractC4823f) abstractC4822e, canvas, i14, i15, colorFilter);
                }
                i16++;
                c4821d2 = c4821d;
            }
            canvas.restore();
        }

        /* renamed from: d */
        public final void m23098d(C4821d c4821d, AbstractC4823f abstractC4823f, Canvas canvas, int i14, int i15, ColorFilter colorFilter) {
            float f14 = i14 / this.f26613k;
            float f15 = i15 / this.f26614l;
            float fMin = Math.min(f14, f15);
            Matrix matrix = c4821d.f26585a;
            this.f26605c.set(matrix);
            this.f26605c.postScale(f14, f15);
            float fM23099e = m23099e(matrix);
            if (fM23099e == 0.0f) {
                return;
            }
            abstractC4823f.m23094d(this.f26603a);
            Path path = this.f26603a;
            this.f26604b.reset();
            if (abstractC4823f.mo23083c()) {
                this.f26604b.setFillType(abstractC4823f.f26600c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f26604b.addPath(path, this.f26605c);
                canvas.clipPath(this.f26604b);
                return;
            }
            C4820c c4820c = (C4820c) abstractC4823f;
            float f16 = c4820c.f26579k;
            if (f16 != 0.0f || c4820c.f26580l != 1.0f) {
                float f17 = c4820c.f26581m;
                float f18 = (f16 + f17) % 1.0f;
                float f19 = (c4820c.f26580l + f17) % 1.0f;
                if (this.f26608f == null) {
                    this.f26608f = new PathMeasure();
                }
                this.f26608f.setPath(this.f26603a, false);
                float length = this.f26608f.getLength();
                float f24 = f18 * length;
                float f25 = f19 * length;
                path.reset();
                if (f24 > f25) {
                    this.f26608f.getSegment(f24, length, path, true);
                    this.f26608f.getSegment(0.0f, f25, path, true);
                } else {
                    this.f26608f.getSegment(f24, f25, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f26604b.addPath(path, this.f26605c);
            if (c4820c.f26576h.m26592l()) {
                C5935d c5935d = c4820c.f26576h;
                if (this.f26607e == null) {
                    Paint paint = new Paint(1);
                    this.f26607e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f26607e;
                if (c5935d.m26588h()) {
                    Shader shaderM26587f = c5935d.m26587f();
                    shaderM26587f.setLocalMatrix(this.f26605c);
                    paint2.setShader(shaderM26587f);
                    paint2.setAlpha(Math.round(c4820c.f26578j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(SuggestionResultType.REGION);
                    paint2.setColor(VectorDrawableCompat.m23073a(c5935d.m26586e(), c4820c.f26578j));
                }
                paint2.setColorFilter(colorFilter);
                this.f26604b.setFillType(c4820c.f26600c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f26604b, paint2);
            }
            if (c4820c.f26574f.m26592l()) {
                C5935d c5935d2 = c4820c.f26574f;
                if (this.f26606d == null) {
                    Paint paint3 = new Paint(1);
                    this.f26606d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f26606d;
                Paint.Join join = c4820c.f26583o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = c4820c.f26582n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(c4820c.f26584p);
                if (c5935d2.m26588h()) {
                    Shader shaderM26587f2 = c5935d2.m26587f();
                    shaderM26587f2.setLocalMatrix(this.f26605c);
                    paint4.setShader(shaderM26587f2);
                    paint4.setAlpha(Math.round(c4820c.f26577i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(SuggestionResultType.REGION);
                    paint4.setColor(VectorDrawableCompat.m23073a(c5935d2.m26586e(), c4820c.f26577i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(c4820c.f26575g * fMin * fM23099e);
                canvas.drawPath(this.f26604b, paint4);
            }
        }

        /* renamed from: e */
        public final float m23099e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fM23095a = m23095a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fM23095a) / fMax;
            }
            return 0.0f;
        }

        /* renamed from: f */
        public boolean m23100f() {
            if (this.f26617o == null) {
                this.f26617o = Boolean.valueOf(this.f26610h.mo23085a());
            }
            return this.f26617o.booleanValue();
        }

        /* renamed from: g */
        public boolean m23101g(int[] iArr) {
            return this.f26610h.mo23086b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f26615m;
        }

        public void setAlpha(float f14) {
            setRootAlpha((int) (f14 * 255.0f));
        }

        public void setRootAlpha(int i14) {
            this.f26615m = i14;
        }

        public C4824g(C4824g c4824g) {
            this.f26605c = new Matrix();
            this.f26611i = 0.0f;
            this.f26612j = 0.0f;
            this.f26613k = 0.0f;
            this.f26614l = 0.0f;
            this.f26615m = SuggestionResultType.REGION;
            this.f26616n = null;
            this.f26617o = null;
            C1737a<String, Object> c1737a = new C1737a<>();
            this.f26618p = c1737a;
            this.f26610h = new C4821d(c4824g.f26610h, c1737a);
            this.f26603a = new Path(c4824g.f26603a);
            this.f26604b = new Path(c4824g.f26604b);
            this.f26611i = c4824g.f26611i;
            this.f26612j = c4824g.f26612j;
            this.f26613k = c4824g.f26613k;
            this.f26614l = c4824g.f26614l;
            this.f26609g = c4824g.f26609g;
            this.f26615m = c4824g.f26615m;
            this.f26616n = c4824g.f26616n;
            String str = c4824g.f26616n;
            if (str != null) {
                c1737a.put(str, this);
            }
            this.f26617o = c4824g.f26617o;
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$d */
    public static class C4821d extends AbstractC4822e {

        /* renamed from: a */
        public final Matrix f26585a;

        /* renamed from: b */
        public final ArrayList<AbstractC4822e> f26586b;

        /* renamed from: c */
        public float f26587c;

        /* renamed from: d */
        public float f26588d;

        /* renamed from: e */
        public float f26589e;

        /* renamed from: f */
        public float f26590f;

        /* renamed from: g */
        public float f26591g;

        /* renamed from: h */
        public float f26592h;

        /* renamed from: i */
        public float f26593i;

        /* renamed from: j */
        public final Matrix f26594j;

        /* renamed from: k */
        public int f26595k;

        /* renamed from: l */
        public int[] f26596l;

        /* renamed from: m */
        public String f26597m;

        public C4821d(C4821d c4821d, C1737a<String, Object> c1737a) {
            AbstractC4823f c4819b;
            super();
            this.f26585a = new Matrix();
            this.f26586b = new ArrayList<>();
            this.f26587c = 0.0f;
            this.f26588d = 0.0f;
            this.f26589e = 0.0f;
            this.f26590f = 1.0f;
            this.f26591g = 1.0f;
            this.f26592h = 0.0f;
            this.f26593i = 0.0f;
            Matrix matrix = new Matrix();
            this.f26594j = matrix;
            this.f26597m = null;
            this.f26587c = c4821d.f26587c;
            this.f26588d = c4821d.f26588d;
            this.f26589e = c4821d.f26589e;
            this.f26590f = c4821d.f26590f;
            this.f26591g = c4821d.f26591g;
            this.f26592h = c4821d.f26592h;
            this.f26593i = c4821d.f26593i;
            this.f26596l = c4821d.f26596l;
            String str = c4821d.f26597m;
            this.f26597m = str;
            this.f26595k = c4821d.f26595k;
            if (str != null) {
                c1737a.put(str, this);
            }
            matrix.set(c4821d.f26594j);
            ArrayList<AbstractC4822e> arrayList = c4821d.f26586b;
            for (int i14 = 0; i14 < arrayList.size(); i14++) {
                AbstractC4822e abstractC4822e = arrayList.get(i14);
                if (abstractC4822e instanceof C4821d) {
                    this.f26586b.add(new C4821d((C4821d) abstractC4822e, c1737a));
                } else {
                    if (abstractC4822e instanceof C4820c) {
                        c4819b = new C4820c((C4820c) abstractC4822e);
                    } else {
                        if (!(abstractC4822e instanceof C4819b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        c4819b = new C4819b((C4819b) abstractC4822e);
                    }
                    this.f26586b.add(c4819b);
                    String str2 = c4819b.f26599b;
                    if (str2 != null) {
                        c1737a.put(str2, c4819b);
                    }
                }
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.AbstractC4822e
        /* renamed from: a */
        public boolean mo23085a() {
            for (int i14 = 0; i14 < this.f26586b.size(); i14++) {
                if (this.f26586b.get(i14).mo23085a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.AbstractC4822e
        /* renamed from: b */
        public boolean mo23086b(int[] iArr) {
            boolean zMo23086b = false;
            for (int i14 = 0; i14 < this.f26586b.size(); i14++) {
                zMo23086b |= this.f26586b.get(i14).mo23086b(iArr);
            }
            return zMo23086b;
        }

        /* renamed from: c */
        public void m23091c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayM26660q = C5942k.m26660q(resources, theme, attributeSet, C24301a.f86194b);
            m23093e(typedArrayM26660q, xmlPullParser);
            typedArrayM26660q.recycle();
        }

        /* renamed from: d */
        public final void m23092d() {
            this.f26594j.reset();
            this.f26594j.postTranslate(-this.f26588d, -this.f26589e);
            this.f26594j.postScale(this.f26590f, this.f26591g);
            this.f26594j.postRotate(this.f26587c, 0.0f, 0.0f);
            this.f26594j.postTranslate(this.f26592h + this.f26588d, this.f26593i + this.f26589e);
        }

        /* renamed from: e */
        public final void m23093e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f26596l = null;
            this.f26587c = C5942k.m26653j(typedArray, xmlPullParser, "rotation", 5, this.f26587c);
            this.f26588d = typedArray.getFloat(1, this.f26588d);
            this.f26589e = typedArray.getFloat(2, this.f26589e);
            this.f26590f = C5942k.m26653j(typedArray, xmlPullParser, "scaleX", 3, this.f26590f);
            this.f26591g = C5942k.m26653j(typedArray, xmlPullParser, "scaleY", 4, this.f26591g);
            this.f26592h = C5942k.m26653j(typedArray, xmlPullParser, "translateX", 6, this.f26592h);
            this.f26593i = C5942k.m26653j(typedArray, xmlPullParser, "translateY", 7, this.f26593i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f26597m = string;
            }
            m23092d();
        }

        public String getGroupName() {
            return this.f26597m;
        }

        public Matrix getLocalMatrix() {
            return this.f26594j;
        }

        public float getPivotX() {
            return this.f26588d;
        }

        public float getPivotY() {
            return this.f26589e;
        }

        public float getRotation() {
            return this.f26587c;
        }

        public float getScaleX() {
            return this.f26590f;
        }

        public float getScaleY() {
            return this.f26591g;
        }

        public float getTranslateX() {
            return this.f26592h;
        }

        public float getTranslateY() {
            return this.f26593i;
        }

        public void setPivotX(float f14) {
            if (f14 != this.f26588d) {
                this.f26588d = f14;
                m23092d();
            }
        }

        public void setPivotY(float f14) {
            if (f14 != this.f26589e) {
                this.f26589e = f14;
                m23092d();
            }
        }

        public void setRotation(float f14) {
            if (f14 != this.f26587c) {
                this.f26587c = f14;
                m23092d();
            }
        }

        public void setScaleX(float f14) {
            if (f14 != this.f26590f) {
                this.f26590f = f14;
                m23092d();
            }
        }

        public void setScaleY(float f14) {
            if (f14 != this.f26591g) {
                this.f26591g = f14;
                m23092d();
            }
        }

        public void setTranslateX(float f14) {
            if (f14 != this.f26592h) {
                this.f26592h = f14;
                m23092d();
            }
        }

        public void setTranslateY(float f14) {
            if (f14 != this.f26593i) {
                this.f26593i = f14;
                m23092d();
            }
        }

        public C4821d() {
            super();
            this.f26585a = new Matrix();
            this.f26586b = new ArrayList<>();
            this.f26587c = 0.0f;
            this.f26588d = 0.0f;
            this.f26589e = 0.0f;
            this.f26590f = 1.0f;
            this.f26591g = 1.0f;
            this.f26592h = 0.0f;
            this.f26593i = 0.0f;
            this.f26594j = new Matrix();
            this.f26597m = null;
        }
    }
}
