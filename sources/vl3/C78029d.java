package vl3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import androidx.annotation.NonNull;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.google.android.material.C18818R;
import p034b3.C5939h;

/* compiled from: TextAppearance.java */
/* renamed from: vl3.d */
/* loaded from: classes10.dex */
public class C78029d {

    /* renamed from: a */
    public final ColorStateList f319649a;

    /* renamed from: b */
    public final ColorStateList f319650b;

    /* renamed from: c */
    public final ColorStateList f319651c;

    /* renamed from: d */
    public final String f319652d;

    /* renamed from: e */
    public final int f319653e;

    /* renamed from: f */
    public final int f319654f;

    /* renamed from: g */
    public final boolean f319655g;

    /* renamed from: h */
    public final float f319656h;

    /* renamed from: i */
    public final float f319657i;

    /* renamed from: j */
    public final float f319658j;

    /* renamed from: k */
    public final boolean f319659k;

    /* renamed from: l */
    public final float f319660l;

    /* renamed from: m */
    public ColorStateList f319661m;

    /* renamed from: n */
    public float f319662n;

    /* renamed from: o */
    public final int f319663o;

    /* renamed from: p */
    public boolean f319664p = false;

    /* renamed from: q */
    public Typeface f319665q;

    /* compiled from: TextAppearance.java */
    /* renamed from: vl3.d$a */
    public class a extends C5939h.e {

        /* renamed from: a */
        public final /* synthetic */ AbstractC78031f f319666a;

        public a(AbstractC78031f abstractC78031f) {
            this.f319666a = abstractC78031f;
        }

        @Override // p034b3.C5939h.e
        /* renamed from: f */
        public void mo5784f(int i14) {
            C78029d.this.f319664p = true;
            this.f319666a.mo50457a(i14);
        }

        @Override // p034b3.C5939h.e
        /* renamed from: g */
        public void mo5785g(@NonNull Typeface typeface) {
            C78029d c78029d = C78029d.this;
            c78029d.f319665q = Typeface.create(typeface, c78029d.f319653e);
            C78029d.this.f319664p = true;
            this.f319666a.mo50458b(C78029d.this.f319665q, false);
        }
    }

    /* compiled from: TextAppearance.java */
    /* renamed from: vl3.d$b */
    public class b extends AbstractC78031f {

        /* renamed from: a */
        public final /* synthetic */ Context f319668a;

        /* renamed from: b */
        public final /* synthetic */ TextPaint f319669b;

        /* renamed from: c */
        public final /* synthetic */ AbstractC78031f f319670c;

        public b(Context context, TextPaint textPaint, AbstractC78031f abstractC78031f) {
            this.f319668a = context;
            this.f319669b = textPaint;
            this.f319670c = abstractC78031f;
        }

        @Override // vl3.AbstractC78031f
        /* renamed from: a */
        public void mo50457a(int i14) {
            this.f319670c.mo50457a(i14);
        }

        @Override // vl3.AbstractC78031f
        /* renamed from: b */
        public void mo50458b(@NonNull Typeface typeface, boolean z14) {
            C78029d.this.m245215p(this.f319668a, this.f319669b, typeface);
            this.f319670c.mo50458b(typeface, z14);
        }
    }

    public C78029d(@NonNull Context context, int i14) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i14, C18818R.styleable.TextAppearance);
        m245211l(typedArrayObtainStyledAttributes.getDimension(C18818R.styleable.TextAppearance_android_textSize, 0.0f));
        m245210k(C78028c.m245190a(context, typedArrayObtainStyledAttributes, C18818R.styleable.TextAppearance_android_textColor));
        this.f319649a = C78028c.m245190a(context, typedArrayObtainStyledAttributes, C18818R.styleable.TextAppearance_android_textColorHint);
        this.f319650b = C78028c.m245190a(context, typedArrayObtainStyledAttributes, C18818R.styleable.TextAppearance_android_textColorLink);
        this.f319653e = typedArrayObtainStyledAttributes.getInt(C18818R.styleable.TextAppearance_android_textStyle, 0);
        this.f319654f = typedArrayObtainStyledAttributes.getInt(C18818R.styleable.TextAppearance_android_typeface, 1);
        int iM245195f = C78028c.m245195f(typedArrayObtainStyledAttributes, C18818R.styleable.TextAppearance_fontFamily, C18818R.styleable.TextAppearance_android_fontFamily);
        this.f319663o = typedArrayObtainStyledAttributes.getResourceId(iM245195f, 0);
        this.f319652d = typedArrayObtainStyledAttributes.getString(iM245195f);
        this.f319655g = typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.TextAppearance_textAllCaps, false);
        this.f319651c = C78028c.m245190a(context, typedArrayObtainStyledAttributes, C18818R.styleable.TextAppearance_android_shadowColor);
        this.f319656h = typedArrayObtainStyledAttributes.getFloat(C18818R.styleable.TextAppearance_android_shadowDx, 0.0f);
        this.f319657i = typedArrayObtainStyledAttributes.getFloat(C18818R.styleable.TextAppearance_android_shadowDy, 0.0f);
        this.f319658j = typedArrayObtainStyledAttributes.getFloat(C18818R.styleable.TextAppearance_android_shadowRadius, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i14, C18818R.styleable.MaterialTextAppearance);
        this.f319659k = typedArrayObtainStyledAttributes2.hasValue(C18818R.styleable.MaterialTextAppearance_android_letterSpacing);
        this.f319660l = typedArrayObtainStyledAttributes2.getFloat(C18818R.styleable.MaterialTextAppearance_android_letterSpacing, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    /* renamed from: d */
    public final void m245203d() {
        String str;
        if (this.f319665q == null && (str = this.f319652d) != null) {
            this.f319665q = Typeface.create(str, this.f319653e);
        }
        if (this.f319665q == null) {
            int i14 = this.f319654f;
            if (i14 == 1) {
                this.f319665q = Typeface.SANS_SERIF;
            } else if (i14 == 2) {
                this.f319665q = Typeface.SERIF;
            } else if (i14 != 3) {
                this.f319665q = Typeface.DEFAULT;
            } else {
                this.f319665q = Typeface.MONOSPACE;
            }
            this.f319665q = Typeface.create(this.f319665q, this.f319653e);
        }
    }

    /* renamed from: e */
    public Typeface m245204e() {
        m245203d();
        return this.f319665q;
    }

    @NonNull
    /* renamed from: f */
    public Typeface m245205f(@NonNull Context context) {
        if (this.f319664p) {
            return this.f319665q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM26625g = C5939h.m26625g(context, this.f319663o);
                this.f319665q = typefaceM26625g;
                if (typefaceM26625g != null) {
                    this.f319665q = Typeface.create(typefaceM26625g, this.f319653e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e14) {
                Log.d("TextAppearance", "Error loading font " + this.f319652d, e14);
            }
        }
        m245203d();
        this.f319664p = true;
        return this.f319665q;
    }

    /* renamed from: g */
    public void m245206g(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull AbstractC78031f abstractC78031f) {
        m245215p(context, textPaint, m245204e());
        m245207h(context, new b(context, textPaint, abstractC78031f));
    }

    /* renamed from: h */
    public void m245207h(@NonNull Context context, @NonNull AbstractC78031f abstractC78031f) {
        if (m245212m(context)) {
            m245205f(context);
        } else {
            m245203d();
        }
        int i14 = this.f319663o;
        if (i14 == 0) {
            this.f319664p = true;
        }
        if (this.f319664p) {
            abstractC78031f.mo50458b(this.f319665q, true);
            return;
        }
        try {
            C5939h.m26627i(context, i14, new a(abstractC78031f), null);
        } catch (Resources.NotFoundException unused) {
            this.f319664p = true;
            abstractC78031f.mo50457a(1);
        } catch (Exception e14) {
            Log.d("TextAppearance", "Error loading font " + this.f319652d, e14);
            this.f319664p = true;
            abstractC78031f.mo50457a(-3);
        }
    }

    /* renamed from: i */
    public ColorStateList m245208i() {
        return this.f319661m;
    }

    /* renamed from: j */
    public float m245209j() {
        return this.f319662n;
    }

    /* renamed from: k */
    public void m245210k(ColorStateList colorStateList) {
        this.f319661m = colorStateList;
    }

    /* renamed from: l */
    public void m245211l(float f14) {
        this.f319662n = f14;
    }

    /* renamed from: m */
    public final boolean m245212m(Context context) {
        if (C78030e.m245216a()) {
            return true;
        }
        int i14 = this.f319663o;
        return (i14 != 0 ? C5939h.m26621c(context, i14) : null) != null;
    }

    /* renamed from: n */
    public void m245213n(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull AbstractC78031f abstractC78031f) {
        m245214o(context, textPaint, abstractC78031f);
        ColorStateList colorStateList = this.f319661m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : DefaultPolylineConfiguration.color);
        float f14 = this.f319658j;
        float f15 = this.f319656h;
        float f16 = this.f319657i;
        ColorStateList colorStateList2 = this.f319651c;
        textPaint.setShadowLayer(f14, f15, f16, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    /* renamed from: o */
    public void m245214o(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull AbstractC78031f abstractC78031f) {
        if (m245212m(context)) {
            m245215p(context, textPaint, m245205f(context));
        } else {
            m245206g(context, textPaint, abstractC78031f);
        }
    }

    /* renamed from: p */
    public void m245215p(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull Typeface typeface) {
        Typeface typefaceM245217a = C78032g.m245217a(context, typeface);
        if (typefaceM245217a != null) {
            typeface = typefaceM245217a;
        }
        textPaint.setTypeface(typeface);
        int i14 = this.f319653e & (~typeface.getStyle());
        textPaint.setFakeBoldText((i14 & 1) != 0);
        textPaint.setTextSkewX((i14 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f319662n);
        if (this.f319659k) {
            textPaint.setLetterSpacing(this.f319660l);
        }
    }
}
