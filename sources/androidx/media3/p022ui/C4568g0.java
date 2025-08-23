package androidx.media3.p022ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import p261g5.C28880a;

/* compiled from: SubtitlePainter.java */
/* renamed from: androidx.media3.ui.g0 */
/* loaded from: classes12.dex */
public final class C4568g0 {

    /* renamed from: A */
    public int f25442A;

    /* renamed from: B */
    public int f25443B;

    /* renamed from: C */
    public int f25444C;

    /* renamed from: D */
    public int f25445D;

    /* renamed from: E */
    public StaticLayout f25446E;

    /* renamed from: F */
    public StaticLayout f25447F;

    /* renamed from: G */
    public int f25448G;

    /* renamed from: H */
    public int f25449H;

    /* renamed from: I */
    public int f25450I;

    /* renamed from: J */
    public Rect f25451J;

    /* renamed from: a */
    public final float f25452a;

    /* renamed from: b */
    public final float f25453b;

    /* renamed from: c */
    public final float f25454c;

    /* renamed from: d */
    public final float f25455d;

    /* renamed from: e */
    public final float f25456e;

    /* renamed from: f */
    public final TextPaint f25457f;

    /* renamed from: g */
    public final Paint f25458g;

    /* renamed from: h */
    public final Paint f25459h;

    /* renamed from: i */
    public CharSequence f25460i;

    /* renamed from: j */
    public Layout.Alignment f25461j;

    /* renamed from: k */
    public Bitmap f25462k;

    /* renamed from: l */
    public float f25463l;

    /* renamed from: m */
    public int f25464m;

    /* renamed from: n */
    public int f25465n;

    /* renamed from: o */
    public float f25466o;

    /* renamed from: p */
    public int f25467p;

    /* renamed from: q */
    public float f25468q;

    /* renamed from: r */
    public float f25469r;

    /* renamed from: s */
    public int f25470s;

    /* renamed from: t */
    public int f25471t;

    /* renamed from: u */
    public int f25472u;

    /* renamed from: v */
    public int f25473v;

    /* renamed from: w */
    public int f25474w;

    /* renamed from: x */
    public float f25475x;

    /* renamed from: y */
    public float f25476y;

    /* renamed from: z */
    public float f25477z;

    public C4568g0(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f25456e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f25455d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f25452a = fRound;
        this.f25453b = fRound;
        this.f25454c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f25457f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f25458g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f25459h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    /* renamed from: a */
    public static boolean m21967a(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence != charSequence2) {
            return charSequence != null && charSequence.equals(charSequence2);
        }
        return true;
    }

    /* renamed from: b */
    public void m21968b(C28880a c28880a, C4555a c4555a, float f14, float f15, float f16, Canvas canvas, int i14, int i15, int i16, int i17) {
        int i18;
        boolean z14 = c28880a.f107117d == null;
        if (!z14) {
            i18 = DefaultPolylineConfiguration.color;
        } else if (TextUtils.isEmpty(c28880a.f107114a)) {
            return;
        } else {
            i18 = c28880a.f107125l ? c28880a.f107126m : c4555a.f25380c;
        }
        if (m21967a(this.f25460i, c28880a.f107114a) && C4197k0.m19242c(this.f25461j, c28880a.f107115b) && this.f25462k == c28880a.f107117d && this.f25463l == c28880a.f107118e && this.f25464m == c28880a.f107119f && C4197k0.m19242c(Integer.valueOf(this.f25465n), Integer.valueOf(c28880a.f107120g)) && this.f25466o == c28880a.f107121h && C4197k0.m19242c(Integer.valueOf(this.f25467p), Integer.valueOf(c28880a.f107122i)) && this.f25468q == c28880a.f107123j && this.f25469r == c28880a.f107124k && this.f25470s == c4555a.f25378a && this.f25471t == c4555a.f25379b && this.f25472u == i18 && this.f25474w == c4555a.f25381d && this.f25473v == c4555a.f25382e && C4197k0.m19242c(this.f25457f.getTypeface(), c4555a.f25383f) && this.f25475x == f14 && this.f25476y == f15 && this.f25477z == f16 && this.f25442A == i14 && this.f25443B == i15 && this.f25444C == i16 && this.f25445D == i17) {
            m21970d(canvas, z14);
            return;
        }
        this.f25460i = c28880a.f107114a;
        this.f25461j = c28880a.f107115b;
        this.f25462k = c28880a.f107117d;
        this.f25463l = c28880a.f107118e;
        this.f25464m = c28880a.f107119f;
        this.f25465n = c28880a.f107120g;
        this.f25466o = c28880a.f107121h;
        this.f25467p = c28880a.f107122i;
        this.f25468q = c28880a.f107123j;
        this.f25469r = c28880a.f107124k;
        this.f25470s = c4555a.f25378a;
        this.f25471t = c4555a.f25379b;
        this.f25472u = i18;
        this.f25474w = c4555a.f25381d;
        this.f25473v = c4555a.f25382e;
        this.f25457f.setTypeface(c4555a.f25383f);
        this.f25475x = f14;
        this.f25476y = f15;
        this.f25477z = f16;
        this.f25442A = i14;
        this.f25443B = i15;
        this.f25444C = i16;
        this.f25445D = i17;
        if (z14) {
            C4176a.m19074e(this.f25460i);
            m21973g();
        } else {
            C4176a.m19074e(this.f25462k);
            m21972f();
        }
        m21970d(canvas, z14);
    }

    /* renamed from: c */
    public final void m21969c(Canvas canvas) {
        canvas.drawBitmap(this.f25462k, (Rect) null, this.f25451J, this.f25459h);
    }

    /* renamed from: d */
    public final void m21970d(Canvas canvas, boolean z14) {
        if (z14) {
            m21971e(canvas);
            return;
        }
        C4176a.m19074e(this.f25451J);
        C4176a.m19074e(this.f25462k);
        m21969c(canvas);
    }

    /* renamed from: e */
    public final void m21971e(Canvas canvas) {
        Canvas canvas2;
        StaticLayout staticLayout = this.f25446E;
        StaticLayout staticLayout2 = this.f25447F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.f25448G, this.f25449H);
        if (Color.alpha(this.f25472u) > 0) {
            this.f25458g.setColor(this.f25472u);
            canvas2 = canvas;
            canvas2.drawRect(-this.f25450I, 0.0f, staticLayout.getWidth() + this.f25450I, staticLayout.getHeight(), this.f25458g);
        } else {
            canvas2 = canvas;
        }
        int i14 = this.f25474w;
        if (i14 == 1) {
            this.f25457f.setStrokeJoin(Paint.Join.ROUND);
            this.f25457f.setStrokeWidth(this.f25452a);
            this.f25457f.setColor(this.f25473v);
            this.f25457f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas2);
        } else if (i14 == 2) {
            TextPaint textPaint = this.f25457f;
            float f14 = this.f25453b;
            float f15 = this.f25454c;
            textPaint.setShadowLayer(f14, f15, f15, this.f25473v);
        } else if (i14 == 3 || i14 == 4) {
            boolean z14 = i14 == 3;
            int i15 = z14 ? -1 : this.f25473v;
            int i16 = z14 ? this.f25473v : -1;
            float f16 = this.f25453b / 2.0f;
            this.f25457f.setColor(this.f25470s);
            this.f25457f.setStyle(Paint.Style.FILL);
            float f17 = -f16;
            this.f25457f.setShadowLayer(this.f25453b, f17, f17, i15);
            staticLayout2.draw(canvas2);
            this.f25457f.setShadowLayer(this.f25453b, f16, f16, i16);
        }
        this.f25457f.setColor(this.f25470s);
        this.f25457f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        this.f25457f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas2.restoreToCount(iSave);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m21972f() {
        /*
            r7 = this;
            android.graphics.Bitmap r0 = r7.f25462k
            int r1 = r7.f25444C
            int r2 = r7.f25442A
            int r1 = r1 - r2
            int r3 = r7.f25445D
            int r4 = r7.f25443B
            int r3 = r3 - r4
            float r2 = (float) r2
            float r1 = (float) r1
            float r5 = r7.f25466o
            float r5 = r5 * r1
            float r2 = r2 + r5
            float r4 = (float) r4
            float r3 = (float) r3
            float r5 = r7.f25463l
            float r5 = r5 * r3
            float r4 = r4 + r5
            float r5 = r7.f25468q
            float r1 = r1 * r5
            int r1 = java.lang.Math.round(r1)
            float r5 = r7.f25469r
            r6 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r6 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r6 == 0) goto L2e
            float r3 = r3 * r5
            int r0 = java.lang.Math.round(r3)
            goto L3f
        L2e:
            float r3 = (float) r1
            int r5 = r0.getHeight()
            float r5 = (float) r5
            int r0 = r0.getWidth()
            float r0 = (float) r0
            float r5 = r5 / r0
            float r3 = r3 * r5
            int r0 = java.lang.Math.round(r3)
        L3f:
            int r3 = r7.f25467p
            r5 = 1
            r6 = 2
            if (r3 != r6) goto L48
            float r3 = (float) r1
        L46:
            float r2 = r2 - r3
            goto L4e
        L48:
            if (r3 != r5) goto L4e
            int r3 = r1 / 2
            float r3 = (float) r3
            goto L46
        L4e:
            int r2 = java.lang.Math.round(r2)
            int r3 = r7.f25465n
            if (r3 != r6) goto L59
            float r3 = (float) r0
        L57:
            float r4 = r4 - r3
            goto L5f
        L59:
            if (r3 != r5) goto L5f
            int r3 = r0 / 2
            float r3 = (float) r3
            goto L57
        L5f:
            int r3 = java.lang.Math.round(r4)
            android.graphics.Rect r4 = new android.graphics.Rect
            int r1 = r1 + r2
            int r0 = r0 + r3
            r4.<init>(r2, r3, r1, r0)
            r7.f25451J = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.p022ui.C4568g0.m21972f():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019d  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m21973g() {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.p022ui.C4568g0.m21973g():void");
    }
}
