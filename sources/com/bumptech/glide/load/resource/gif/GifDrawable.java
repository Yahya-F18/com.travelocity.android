package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.annotation.NonNull;
import be0.InterfaceC6428a;
import ce0.InterfaceC8019k;
import com.bumptech.glide.ComponentCallbacks2C8780b;
import com.bumptech.glide.load.resource.gif.C8813a;
import java.nio.ByteBuffer;
import java.util.List;
import p203e8.AbstractC24302b;
import xe0.C82587k;

/* loaded from: classes17.dex */
public class GifDrawable extends Drawable implements C8813a.b, Animatable {

    /* renamed from: d */
    public final C8812a f44123d;

    /* renamed from: e */
    public boolean f44124e;

    /* renamed from: f */
    public boolean f44125f;

    /* renamed from: g */
    public boolean f44126g;

    /* renamed from: h */
    public boolean f44127h;

    /* renamed from: i */
    public int f44128i;

    /* renamed from: j */
    public int f44129j;

    /* renamed from: k */
    public boolean f44130k;

    /* renamed from: l */
    public Paint f44131l;

    /* renamed from: m */
    public Rect f44132m;

    /* renamed from: n */
    public List<AbstractC24302b> f44133n;

    /* renamed from: com.bumptech.glide.load.resource.gif.GifDrawable$a */
    public static final class C8812a extends Drawable.ConstantState {

        /* renamed from: a */
        public final C8813a f44134a;

        public C8812a(C8813a c8813a) {
            this.f44134a = c8813a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new GifDrawable(this);
        }
    }

    public GifDrawable(Context context, InterfaceC6428a interfaceC6428a, InterfaceC8019k<Bitmap> interfaceC8019k, int i14, int i15, Bitmap bitmap) {
        this(new C8812a(new C8813a(ComponentCallbacks2C8780b.m35156c(context), interfaceC6428a, i14, i15, interfaceC8019k, bitmap)));
    }

    @Override // com.bumptech.glide.load.resource.gif.C8813a.b
    /* renamed from: a */
    public void mo35329a() {
        if (m35330b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (m35335g() == m35334f() - 1) {
            this.f44128i++;
        }
        int i14 = this.f44129j;
        if (i14 == -1 || this.f44128i < i14) {
            return;
        }
        m35338j();
        stop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final Drawable.Callback m35330b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    /* renamed from: c */
    public ByteBuffer m35331c() {
        return this.f44123d.f44134a.m35347b();
    }

    /* renamed from: d */
    public final Rect m35332d() {
        if (this.f44132m == null) {
            this.f44132m = new Rect();
        }
        return this.f44132m;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (this.f44126g) {
            return;
        }
        if (this.f44130k) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m35332d());
            this.f44130k = false;
        }
        canvas.drawBitmap(this.f44123d.f44134a.m35348c(), (Rect) null, m35332d(), m35336h());
    }

    /* renamed from: e */
    public Bitmap m35333e() {
        return this.f44123d.f44134a.m35350e();
    }

    /* renamed from: f */
    public int m35334f() {
        return this.f44123d.f44134a.m35351f();
    }

    /* renamed from: g */
    public int m35335g() {
        return this.f44123d.f44134a.m35349d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f44123d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f44123d.f44134a.m35352h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f44123d.f44134a.m35354k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    /* renamed from: h */
    public final Paint m35336h() {
        if (this.f44131l == null) {
            this.f44131l = new Paint(2);
        }
        return this.f44131l;
    }

    /* renamed from: i */
    public int m35337i() {
        return this.f44123d.f44134a.m35353j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f44124e;
    }

    /* renamed from: j */
    public final void m35338j() {
        List<AbstractC24302b> list = this.f44133n;
        if (list != null) {
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                this.f44133n.get(i14).mo50424b(this);
            }
        }
    }

    /* renamed from: k */
    public void m35339k() {
        this.f44126g = true;
        this.f44123d.f44134a.m35346a();
    }

    /* renamed from: l */
    public final void m35340l() {
        this.f44128i = 0;
    }

    /* renamed from: m */
    public void m35341m(InterfaceC8019k<Bitmap> interfaceC8019k, Bitmap bitmap) {
        this.f44123d.f44134a.m35358o(interfaceC8019k, bitmap);
    }

    /* renamed from: n */
    public final void m35342n() {
        C82587k.m260873a(!this.f44126g, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f44123d.f44134a.m35351f() == 1) {
            invalidateSelf();
        } else {
            if (this.f44124e) {
                return;
            }
            this.f44124e = true;
            this.f44123d.f44134a.m35361r(this);
            invalidateSelf();
        }
    }

    /* renamed from: o */
    public final void m35343o() {
        this.f44124e = false;
        this.f44123d.f44134a.m35362s(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f44130k = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
        m35336h().setAlpha(i14);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m35336h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z14, boolean z15) {
        C82587k.m260873a(!this.f44126g, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f44127h = z14;
        if (!z14) {
            m35343o();
        } else if (this.f44125f) {
            m35342n();
        }
        return super.setVisible(z14, z15);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f44125f = true;
        m35340l();
        if (this.f44127h) {
            m35342n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f44125f = false;
        m35343o();
    }

    public GifDrawable(C8812a c8812a) {
        this.f44127h = true;
        this.f44129j = -1;
        this.f44123d = (C8812a) C82587k.m260876d(c8812a);
    }
}
