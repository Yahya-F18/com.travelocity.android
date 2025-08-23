package com.quantummetric.instrument.internal;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import java.text.DecimalFormat;

/* renamed from: com.quantummetric.instrument.internal.bd */
/* loaded from: classes11.dex */
public final class C19936bd extends C19965ce {

    /* renamed from: A */
    private int f66933A;

    /* renamed from: B */
    private int f66934B;

    /* renamed from: C */
    private int f66935C;

    /* renamed from: D */
    private int f66936D;

    /* renamed from: F */
    private boolean f66937F;

    /* renamed from: G */
    private boolean f66938G;

    /* renamed from: H */
    private ImageView.ScaleType f66939H;

    /* renamed from: com.quantummetric.instrument.internal.bd$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f66940a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f66940a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f66940a[ImageView.ScaleType.FIT_XY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C19936bd(View view) {
        super(view);
        this.f66937F = true;
        this.f66938G = false;
    }

    /* renamed from: a */
    private String m56475a(int i14) {
        if (i14 <= 0 || !this.f66937F) {
            return "100%";
        }
        return "calc(100% - " + i14 + "px)";
    }

    @Override // com.quantummetric.instrument.internal.C19965ce, com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: j */
    public final void mo56335j() {
        super.mo56335j();
        View view = this.f67128E.get();
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            ImageView.ScaleType scaleType = imageView.getScaleType();
            this.f66939H = scaleType;
            boolean z14 = true;
            if (scaleType == ImageView.ScaleType.FIT_XY) {
                C19984cx.m56770d();
                this.f66937F = !C19984cx.m56751a(imageView.getDrawable());
            } else if (scaleType == ImageView.ScaleType.MATRIX && (imageView.getDrawable() instanceof BitmapDrawable)) {
                Drawable drawable = imageView.getDrawable();
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicWidth * intrinsicHeight * imageView.getWidth() * imageView.getHeight() <= 0 || (intrinsicWidth <= imageView.getWidth() && intrinsicHeight <= imageView.getHeight())) {
                    z14 = false;
                }
                this.f66938G = z14;
            }
            this.f66933A = imageView.getPaddingLeft();
            this.f66934B = imageView.getPaddingTop();
            this.f66935C = imageView.getPaddingRight();
            this.f66936D = imageView.getPaddingBottom();
            if (imageView.getDrawable() != null) {
                ImageView.ScaleType scaleType2 = this.f66939H;
                if (scaleType2 == ImageView.ScaleType.CENTER || scaleType2 == ImageView.ScaleType.CENTER_INSIDE) {
                    int intrinsicWidth2 = imageView.getDrawable().getIntrinsicWidth();
                    int intrinsicHeight2 = imageView.getDrawable().getIntrinsicHeight();
                    if (intrinsicWidth2 <= 0 || intrinsicHeight2 <= 0) {
                        return;
                    }
                    int width = imageView.getWidth() - intrinsicWidth2;
                    int i14 = this.f66933A;
                    int i15 = this.f66935C;
                    int i16 = (width - i14) - i15;
                    if (i16 > 0) {
                        int i17 = i16 / 2;
                        this.f66933A = i14 + i17;
                        this.f66935C = i15 + i17;
                    }
                    int height = imageView.getHeight() - intrinsicHeight2;
                    int i18 = this.f66934B;
                    int i19 = this.f66936D;
                    int i24 = (height - i18) - i19;
                    if (i24 > 0) {
                        int i25 = i24 / 2;
                        this.f66934B = i18 + i25;
                        this.f66936D = i19 + i25;
                    }
                }
            }
        }
    }

    @Override // com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: l */
    public final void mo56337l() {
        int i14;
        super.mo56337l();
        AbstractC19924at abstractC19924at = this.f66776e;
        if (!(abstractC19924at instanceof C19953bu) || (i14 = ((C19953bu) abstractC19924at).f67058p) == 255) {
            return;
        }
        this.f66794w.m57009a("opacity", new DecimalFormat("#0.00").format(i14 / 255.0f));
    }

    /* renamed from: u */
    public final String m56477u() {
        C20001dm c20001dm = new C20001dm();
        int iM57222b = C20020ed.m57222b(this.f66933A + this.f66935C);
        int iM57222b2 = C20020ed.m57222b(this.f66934B + this.f66936D);
        int i14 = AnonymousClass1.f66940a[this.f66939H.ordinal()];
        String str = i14 != 1 ? i14 != 2 ? "" : "fill" : "cover";
        AbstractC19924at abstractC19924at = this.f66776e;
        return c20001dm.m57009a(C19994df.f67386Z, m56475a(iM57222b)).m57012a(C19994df.f67385Y, m56475a(iM57222b2), !this.f66938G).m57011a(C19994df.f67388aa, Integer.valueOf(C20020ed.m57222b(this.f66933A)), C19994df.f67397e, this.f66933A > 0).m57011a(C19994df.f67389ab, Integer.valueOf(C20020ed.m57222b(this.f66934B)), C19994df.f67397e, this.f66934B > 0).m57012a("object-fit", str, !C20020ed.m57232b(str)).m57012a("visibility", C19994df.f67382V, (abstractC19924at instanceof C19953bu) && C20020ed.m57232b(abstractC19924at.f66811n)).toString();
    }

    /* renamed from: v */
    public final boolean m56478v() {
        if (this.f66795x) {
            return false;
        }
        return (this.f66933A == 0 && this.f66934B == 0 && this.f66935C == 0 && this.f66936D == 0 && !this.f66938G) ? false : true;
    }

    @Override // com.quantummetric.instrument.internal.C19965ce, com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: a */
    public final void mo56320a(C20001dm c20001dm) {
        String str = !C20020ed.m57232b(this.f66776e.f66811n) ? this.f66776e.f66811n : "";
        if (this.f66795x) {
            super.mo56320a(c20001dm);
        } else {
            c20001dm.m57008a((C20001dm) "<img src=\"").m57008a((C20001dm) str).m57008a((C20001dm) "\" style=\"").m57008a((C20001dm) m56477u()).m57008a((C20001dm) "\" class=\"i\"></img>");
        }
    }

    @Override // com.quantummetric.instrument.internal.C19965ce
    /* renamed from: a */
    public final boolean mo56476a(Drawable drawable) {
        boolean z14 = drawable instanceof C19919ao;
        if (z14) {
            AbstractC19924at abstractC19924at = this.f66776e;
            if (abstractC19924at instanceof C19953bu) {
                ((C19953bu) abstractC19924at).m56550c();
            }
        }
        return z14;
    }
}
