package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import ba.C6260c;
import ba.C6262e;
import ba.C6265h;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.flights.shared.FlightsConstants;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import ga.C29194v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p012aa.C0406a;
import p012aa.C0407b;
import p205ea.C24351c;
import p315ia.C33940d;
import p315ia.C33943g;
import p315ia.ChoreographerFrameCallbackC33941e;
import p341ja.C36310c;
import p697w9.C79009a;

/* loaded from: classes12.dex */
public class LottieDrawable extends Drawable implements Drawable.Callback, Animatable {

    /* renamed from: A */
    public final Matrix f43560A;

    /* renamed from: B */
    public Bitmap f43561B;

    /* renamed from: C */
    public Canvas f43562C;

    /* renamed from: D */
    public Rect f43563D;

    /* renamed from: E */
    public RectF f43564E;

    /* renamed from: F */
    public Paint f43565F;

    /* renamed from: G */
    public Rect f43566G;

    /* renamed from: H */
    public Rect f43567H;

    /* renamed from: I */
    public RectF f43568I;

    /* renamed from: J */
    public RectF f43569J;

    /* renamed from: K */
    public Matrix f43570K;

    /* renamed from: L */
    public Matrix f43571L;

    /* renamed from: M */
    public boolean f43572M;

    /* renamed from: d */
    public C8619h f43573d;

    /* renamed from: e */
    public final ChoreographerFrameCallbackC33941e f43574e;

    /* renamed from: f */
    public boolean f43575f;

    /* renamed from: g */
    public boolean f43576g;

    /* renamed from: h */
    public boolean f43577h;

    /* renamed from: i */
    public EnumC8602c f43578i;

    /* renamed from: j */
    public final ArrayList<InterfaceC8601b> f43579j;

    /* renamed from: k */
    public final ValueAnimator.AnimatorUpdateListener f43580k;

    /* renamed from: l */
    public C0407b f43581l;

    /* renamed from: m */
    public String f43582m;

    /* renamed from: n */
    public C0406a f43583n;

    /* renamed from: o */
    public Map<String, Typeface> f43584o;

    /* renamed from: p */
    public String f43585p;

    /* renamed from: q */
    public boolean f43586q;

    /* renamed from: r */
    public boolean f43587r;

    /* renamed from: s */
    public boolean f43588s;

    /* renamed from: t */
    public C24351c f43589t;

    /* renamed from: u */
    public int f43590u;

    /* renamed from: v */
    public boolean f43591v;

    /* renamed from: w */
    public boolean f43592w;

    /* renamed from: x */
    public boolean f43593x;

    /* renamed from: y */
    public EnumC8638q0 f43594y;

    /* renamed from: z */
    public boolean f43595z;

    /* renamed from: com.airbnb.lottie.LottieDrawable$a */
    public class C8600a implements ValueAnimator.AnimatorUpdateListener {
        public C8600a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (LottieDrawable.this.f43589t != null) {
                LottieDrawable.this.f43589t.mo71967K(LottieDrawable.this.f43574e.m100977k());
            }
        }
    }

    /* renamed from: com.airbnb.lottie.LottieDrawable$b */
    public interface InterfaceC8601b {
        /* renamed from: a */
        void mo34833a(C8619h c8619h);
    }

    /* renamed from: com.airbnb.lottie.LottieDrawable$c */
    public enum EnumC8602c {
        NONE,
        PLAY,
        RESUME
    }

    public LottieDrawable() {
        ChoreographerFrameCallbackC33941e choreographerFrameCallbackC33941e = new ChoreographerFrameCallbackC33941e();
        this.f43574e = choreographerFrameCallbackC33941e;
        this.f43575f = true;
        this.f43576g = false;
        this.f43577h = false;
        this.f43578i = EnumC8602c.NONE;
        this.f43579j = new ArrayList<>();
        C8600a c8600a = new C8600a();
        this.f43580k = c8600a;
        this.f43587r = false;
        this.f43588s = true;
        this.f43590u = SuggestionResultType.REGION;
        this.f43594y = EnumC8638q0.AUTOMATIC;
        this.f43595z = false;
        this.f43560A = new Matrix();
        this.f43572M = false;
        choreographerFrameCallbackC33941e.addUpdateListener(c8600a);
    }

    /* renamed from: A */
    public boolean m34757A() {
        return this.f43586q;
    }

    /* renamed from: A0 */
    public void m34758A0(final float f14) {
        C8619h c8619h = this.f43573d;
        if (c8619h == null) {
            this.f43579j.add(new InterfaceC8601b() { // from class: com.airbnb.lottie.b0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC8601b
                /* renamed from: a */
                public final void mo34833a(C8619h c8619h2) {
                    this.f43604a.m34758A0(f14);
                }
            });
        } else {
            m34830y0((int) C33943g.m101001i(c8619h.m34862p(), this.f43573d.m34852f(), f14));
        }
    }

    /* renamed from: B */
    public void m34759B() {
        this.f43579j.clear();
        this.f43574e.m100976j();
        if (isVisible()) {
            return;
        }
        this.f43578i = EnumC8602c.NONE;
    }

    /* renamed from: B0 */
    public void m34760B0(boolean z14) {
        if (this.f43592w == z14) {
            return;
        }
        this.f43592w = z14;
        C24351c c24351c = this.f43589t;
        if (c24351c != null) {
            c24351c.mo71965I(z14);
        }
    }

    /* renamed from: C */
    public final void m34761C(int i14, int i15) {
        Bitmap bitmap = this.f43561B;
        if (bitmap == null || bitmap.getWidth() < i14 || this.f43561B.getHeight() < i15) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i14, i15, Bitmap.Config.ARGB_8888);
            this.f43561B = bitmapCreateBitmap;
            this.f43562C.setBitmap(bitmapCreateBitmap);
            this.f43572M = true;
            return;
        }
        if (this.f43561B.getWidth() > i14 || this.f43561B.getHeight() > i15) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f43561B, 0, 0, i14, i15);
            this.f43561B = bitmapCreateBitmap2;
            this.f43562C.setBitmap(bitmapCreateBitmap2);
            this.f43572M = true;
        }
    }

    /* renamed from: C0 */
    public void m34762C0(boolean z14) {
        this.f43591v = z14;
        C8619h c8619h = this.f43573d;
        if (c8619h != null) {
            c8619h.m34869w(z14);
        }
    }

    /* renamed from: D */
    public final void m34763D() {
        if (this.f43562C != null) {
            return;
        }
        this.f43562C = new Canvas();
        this.f43569J = new RectF();
        this.f43570K = new Matrix();
        this.f43571L = new Matrix();
        this.f43563D = new Rect();
        this.f43564E = new RectF();
        this.f43565F = new C79009a();
        this.f43566G = new Rect();
        this.f43567H = new Rect();
        this.f43568I = new RectF();
    }

    /* renamed from: D0 */
    public void m34764D0(final float f14) {
        if (this.f43573d == null) {
            this.f43579j.add(new InterfaceC8601b() { // from class: com.airbnb.lottie.c0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC8601b
                /* renamed from: a */
                public final void mo34833a(C8619h c8619h) {
                    this.f43619a.m34764D0(f14);
                }
            });
            return;
        }
        C8608c.m34835a("Drawable#setProgress");
        this.f43574e.m100968A(this.f43573d.m34854h(f14));
        C8608c.m34836b("Drawable#setProgress");
    }

    /* renamed from: E */
    public Bitmap m34765E(String str) {
        C0407b c0407bM34777K = m34777K();
        if (c0407bM34777K != null) {
            return c0407bM34777K.m1203a(str);
        }
        return null;
    }

    /* renamed from: E0 */
    public void m34766E0(EnumC8638q0 enumC8638q0) {
        this.f43594y = enumC8638q0;
        m34821u();
    }

    /* renamed from: F */
    public boolean m34767F() {
        return this.f43588s;
    }

    /* renamed from: F0 */
    public void m34768F0(int i14) {
        this.f43574e.setRepeatCount(i14);
    }

    /* renamed from: G */
    public C8619h m34769G() {
        return this.f43573d;
    }

    /* renamed from: G0 */
    public void m34770G0(int i14) {
        this.f43574e.setRepeatMode(i14);
    }

    /* renamed from: H */
    public final Context m34771H() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    /* renamed from: H0 */
    public void m34772H0(boolean z14) {
        this.f43577h = z14;
    }

    /* renamed from: I */
    public final C0406a m34773I() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f43583n == null) {
            C0406a c0406a = new C0406a(getCallback(), null);
            this.f43583n = c0406a;
            String str = this.f43585p;
            if (str != null) {
                c0406a.m1200c(str);
            }
        }
        return this.f43583n;
    }

    /* renamed from: I0 */
    public void m34774I0(float f14) {
        this.f43574e.m100972E(f14);
    }

    /* renamed from: J */
    public int m34775J() {
        return (int) this.f43574e.m100978l();
    }

    /* renamed from: J0 */
    public void m34776J0(Boolean bool) {
        this.f43575f = bool.booleanValue();
    }

    /* renamed from: K */
    public final C0407b m34777K() {
        C0407b c0407b = this.f43581l;
        if (c0407b != null && !c0407b.m1204b(m34771H())) {
            this.f43581l = null;
        }
        if (this.f43581l == null) {
            this.f43581l = new C0407b(getCallback(), this.f43582m, null, this.f43573d.m34856j());
        }
        return this.f43581l;
    }

    /* renamed from: L */
    public String m34779L() {
        return this.f43582m;
    }

    /* renamed from: L0 */
    public void m34780L0(boolean z14) {
        this.f43574e.m100973F(z14);
    }

    /* renamed from: M */
    public C8618g0 m34781M(String str) {
        C8619h c8619h = this.f43573d;
        if (c8619h == null) {
            return null;
        }
        return c8619h.m34856j().get(str);
    }

    /* renamed from: M0 */
    public boolean m34782M0() {
        return this.f43584o == null && this.f43573d.m34849c().m6002o() > 0;
    }

    /* renamed from: N */
    public boolean m34783N() {
        return this.f43587r;
    }

    /* renamed from: O */
    public float m34784O() {
        return this.f43574e.m100980n();
    }

    /* renamed from: P */
    public float m34785P() {
        return this.f43574e.m100981o();
    }

    /* renamed from: Q */
    public C8636p0 m34786Q() {
        C8619h c8619h = this.f43573d;
        if (c8619h != null) {
            return c8619h.m34860n();
        }
        return null;
    }

    /* renamed from: R */
    public float m34787R() {
        return this.f43574e.m100977k();
    }

    /* renamed from: S */
    public EnumC8638q0 m34788S() {
        return this.f43595z ? EnumC8638q0.SOFTWARE : EnumC8638q0.HARDWARE;
    }

    /* renamed from: T */
    public int m34789T() {
        return this.f43574e.getRepeatCount();
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: U */
    public int m34790U() {
        return this.f43574e.getRepeatMode();
    }

    /* renamed from: V */
    public float m34791V() {
        return this.f43574e.m100982p();
    }

    /* renamed from: W */
    public C8639r0 m34792W() {
        return null;
    }

    /* renamed from: X */
    public Typeface m34793X(C6260c c6260c) {
        Map<String, Typeface> map = this.f43584o;
        if (map != null) {
            String strM27517a = c6260c.m27517a();
            if (map.containsKey(strM27517a)) {
                return map.get(strM27517a);
            }
            String strM27518b = c6260c.m27518b();
            if (map.containsKey(strM27518b)) {
                return map.get(strM27518b);
            }
            String str = c6260c.m27517a() + FlightsConstants.MINUS_OPERATOR + c6260c.m27519c();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        C0406a c0406aM34773I = m34773I();
        if (c0406aM34773I != null) {
            return c0406aM34773I.m1199b(c6260c);
        }
        return null;
    }

    /* renamed from: Y */
    public final boolean m34794Y() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        if (((View) callback).getParent() instanceof ViewGroup) {
            return !((ViewGroup) r2).getClipChildren();
        }
        return false;
    }

    /* renamed from: Z */
    public boolean m34795Z() {
        ChoreographerFrameCallbackC33941e choreographerFrameCallbackC33941e = this.f43574e;
        if (choreographerFrameCallbackC33941e == null) {
            return false;
        }
        return choreographerFrameCallbackC33941e.isRunning();
    }

    /* renamed from: a0 */
    public boolean m34796a0() {
        if (isVisible()) {
            return this.f43574e.isRunning();
        }
        EnumC8602c enumC8602c = this.f43578i;
        return enumC8602c == EnumC8602c.PLAY || enumC8602c == EnumC8602c.RESUME;
    }

    /* renamed from: b0 */
    public boolean m34797b0() {
        return this.f43593x;
    }

    /* renamed from: c0 */
    public void m34798c0() {
        this.f43579j.clear();
        this.f43574e.m100984r();
        if (isVisible()) {
            return;
        }
        this.f43578i = EnumC8602c.NONE;
    }

    /* renamed from: d0 */
    public void m34799d0() {
        if (this.f43589t == null) {
            this.f43579j.add(new InterfaceC8601b() { // from class: com.airbnb.lottie.a0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC8601b
                /* renamed from: a */
                public final void mo34833a(C8619h c8619h) {
                    this.f43603a.m34799d0();
                }
            });
            return;
        }
        m34821u();
        if (m34815r() || m34789T() == 0) {
            if (isVisible()) {
                this.f43574e.m100985t();
                this.f43578i = EnumC8602c.NONE;
            } else {
                this.f43578i = EnumC8602c.PLAY;
            }
        }
        if (m34815r()) {
            return;
        }
        m34810o0((int) (m34791V() < 0.0f ? m34785P() : m34784O()));
        this.f43574e.m100976j();
        if (isVisible()) {
            return;
        }
        this.f43578i = EnumC8602c.NONE;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        C8608c.m34835a("Drawable#draw");
        if (this.f43577h) {
            try {
                if (this.f43595z) {
                    m34800e0(canvas, this.f43589t);
                } else {
                    m34829y(canvas);
                }
            } catch (Throwable th4) {
                C33940d.m100965b("Lottie crashed in draw!", th4);
            }
        } else if (this.f43595z) {
            m34800e0(canvas, this.f43589t);
        } else {
            m34829y(canvas);
        }
        this.f43572M = false;
        C8608c.m34836b("Drawable#draw");
    }

    /* renamed from: e0 */
    public final void m34800e0(Canvas canvas, C24351c c24351c) {
        if (this.f43573d == null || c24351c == null) {
            return;
        }
        m34763D();
        canvas.getMatrix(this.f43570K);
        canvas.getClipBounds(this.f43563D);
        m34823v(this.f43563D, this.f43564E);
        this.f43570K.mapRect(this.f43564E);
        m34825w(this.f43564E, this.f43563D);
        if (this.f43588s) {
            this.f43569J.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            c24351c.mo71970c(this.f43569J, null, false);
        }
        this.f43570K.mapRect(this.f43569J);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        m34803h0(this.f43569J, fWidth, fHeight);
        if (!m34794Y()) {
            RectF rectF = this.f43569J;
            Rect rect = this.f43563D;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.f43569J.width());
        int iCeil2 = (int) Math.ceil(this.f43569J.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        m34761C(iCeil, iCeil2);
        if (this.f43572M) {
            this.f43560A.set(this.f43570K);
            this.f43560A.preScale(fWidth, fHeight);
            Matrix matrix = this.f43560A;
            RectF rectF2 = this.f43569J;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.f43561B.eraseColor(0);
            c24351c.mo71971e(this.f43562C, this.f43560A, this.f43590u);
            this.f43570K.invert(this.f43571L);
            this.f43571L.mapRect(this.f43568I, this.f43569J);
            m34825w(this.f43568I, this.f43567H);
        }
        this.f43566G.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.f43561B, this.f43566G, this.f43567H, this.f43565F);
    }

    /* renamed from: f0 */
    public List<C6262e> m34801f0(C6262e c6262e) {
        if (this.f43589t == null) {
            C33940d.m100966c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.f43589t.mo27535h(c6262e, 0, arrayList, new C6262e(new String[0]));
        return arrayList;
    }

    /* renamed from: g0 */
    public void m34802g0() {
        if (this.f43589t == null) {
            this.f43579j.add(new InterfaceC8601b() { // from class: com.airbnb.lottie.x
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC8601b
                /* renamed from: a */
                public final void mo34833a(C8619h c8619h) {
                    this.f43751a.m34802g0();
                }
            });
            return;
        }
        m34821u();
        if (m34815r() || m34789T() == 0) {
            if (isVisible()) {
                this.f43574e.m100989x();
                this.f43578i = EnumC8602c.NONE;
            } else {
                this.f43578i = EnumC8602c.RESUME;
            }
        }
        if (m34815r()) {
            return;
        }
        m34810o0((int) (m34791V() < 0.0f ? m34785P() : m34784O()));
        this.f43574e.m100976j();
        if (isVisible()) {
            return;
        }
        this.f43578i = EnumC8602c.NONE;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f43590u;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        C8619h c8619h = this.f43573d;
        if (c8619h == null) {
            return -1;
        }
        return c8619h.m34848b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        C8619h c8619h = this.f43573d;
        if (c8619h == null) {
            return -1;
        }
        return c8619h.m34848b().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: h0 */
    public final void m34803h0(RectF rectF, float f14, float f15) {
        rectF.set(rectF.left * f14, rectF.top * f15, rectF.right * f14, rectF.bottom * f15);
    }

    /* renamed from: i0 */
    public void m34804i0(boolean z14) {
        this.f43593x = z14;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f43572M) {
            return;
        }
        this.f43572M = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return m34795Z();
    }

    /* renamed from: j0 */
    public void m34805j0(boolean z14) {
        if (z14 != this.f43588s) {
            this.f43588s = z14;
            C24351c c24351c = this.f43589t;
            if (c24351c != null) {
                c24351c.m71990N(z14);
            }
            invalidateSelf();
        }
    }

    /* renamed from: k0 */
    public boolean m34806k0(C8619h c8619h) {
        if (this.f43573d == c8619h) {
            return false;
        }
        this.f43572M = true;
        m34819t();
        this.f43573d = c8619h;
        m34817s();
        this.f43574e.m100991z(c8619h);
        m34764D0(this.f43574e.getAnimatedFraction());
        Iterator it = new ArrayList(this.f43579j).iterator();
        while (it.hasNext()) {
            InterfaceC8601b interfaceC8601b = (InterfaceC8601b) it.next();
            if (interfaceC8601b != null) {
                interfaceC8601b.mo34833a(c8619h);
            }
            it.remove();
        }
        this.f43579j.clear();
        c8619h.m34869w(this.f43591v);
        m34821u();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    /* renamed from: l0 */
    public void m34807l0(String str) {
        this.f43585p = str;
        C0406a c0406aM34773I = m34773I();
        if (c0406aM34773I != null) {
            c0406aM34773I.m1200c(str);
        }
    }

    /* renamed from: m0 */
    public void m34808m0(C8604a c8604a) {
        C0406a c0406a = this.f43583n;
        if (c0406a != null) {
            c0406a.m1201d(c8604a);
        }
    }

    /* renamed from: n0 */
    public void m34809n0(Map<String, Typeface> map) {
        if (map == this.f43584o) {
            return;
        }
        this.f43584o = map;
        invalidateSelf();
    }

    /* renamed from: o0 */
    public void m34810o0(final int i14) {
        if (this.f43573d == null) {
            this.f43579j.add(new InterfaceC8601b() { // from class: com.airbnb.lottie.d0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC8601b
                /* renamed from: a */
                public final void mo34833a(C8619h c8619h) {
                    this.f43625a.m34810o0(i14);
                }
            });
        } else {
            this.f43574e.m100968A(i14);
        }
    }

    /* renamed from: p */
    public void m34811p(Animator.AnimatorListener animatorListener) {
        this.f43574e.addListener(animatorListener);
    }

    /* renamed from: p0 */
    public void m34812p0(boolean z14) {
        this.f43576g = z14;
    }

    /* renamed from: q */
    public <T> void m34813q(final C6262e c6262e, final T t14, final C36310c<T> c36310c) {
        C24351c c24351c = this.f43589t;
        if (c24351c == null) {
            this.f43579j.add(new InterfaceC8601b() { // from class: com.airbnb.lottie.w
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC8601b
                /* renamed from: a */
                public final void mo34833a(C8619h c8619h) {
                    this.f43747a.m34813q(c6262e, t14, c36310c);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (c6262e == C6262e.f32562c) {
            c24351c.mo27534a(t14, c36310c);
        } else if (c6262e.m27528d() != null) {
            c6262e.m27528d().mo27534a(t14, c36310c);
        } else {
            List<C6262e> listM34801f0 = m34801f0(c6262e);
            for (int i14 = 0; i14 < listM34801f0.size(); i14++) {
                listM34801f0.get(i14).m27528d().mo27534a(t14, c36310c);
            }
            zIsEmpty = true ^ listM34801f0.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t14 == InterfaceC8626k0.f43666E) {
                m34764D0(m34787R());
            }
        }
    }

    /* renamed from: q0 */
    public void m34814q0(InterfaceC8606b interfaceC8606b) {
        C0407b c0407b = this.f43581l;
        if (c0407b != null) {
            c0407b.m1206d(interfaceC8606b);
        }
    }

    /* renamed from: r */
    public final boolean m34815r() {
        return this.f43575f || this.f43576g;
    }

    /* renamed from: r0 */
    public void m34816r0(String str) {
        this.f43582m = str;
    }

    /* renamed from: s */
    public final void m34817s() {
        C8619h c8619h = this.f43573d;
        if (c8619h == null) {
            return;
        }
        C24351c c24351c = new C24351c(this, C29194v.m86891a(c8619h), c8619h.m34857k(), c8619h);
        this.f43589t = c24351c;
        if (this.f43592w) {
            c24351c.mo71965I(true);
        }
        this.f43589t.m71990N(this.f43588s);
    }

    /* renamed from: s0 */
    public void m34818s0(boolean z14) {
        this.f43587r = z14;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j14) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j14);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
        this.f43590u = i14;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        C33940d.m100966c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z14, boolean z15) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z14, z15);
        if (z14) {
            EnumC8602c enumC8602c = this.f43578i;
            if (enumC8602c == EnumC8602c.PLAY) {
                m34799d0();
                return visible;
            }
            if (enumC8602c == EnumC8602c.RESUME) {
                m34802g0();
                return visible;
            }
        } else {
            if (this.f43574e.isRunning()) {
                m34798c0();
                this.f43578i = EnumC8602c.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.f43578i = EnumC8602c.NONE;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        m34799d0();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        m34759B();
    }

    /* renamed from: t */
    public void m34819t() {
        if (this.f43574e.isRunning()) {
            this.f43574e.cancel();
            if (!isVisible()) {
                this.f43578i = EnumC8602c.NONE;
            }
        }
        this.f43573d = null;
        this.f43589t = null;
        this.f43581l = null;
        this.f43574e.m100975i();
        invalidateSelf();
    }

    /* renamed from: t0 */
    public void m34820t0(final int i14) {
        if (this.f43573d == null) {
            this.f43579j.add(new InterfaceC8601b() { // from class: com.airbnb.lottie.e0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC8601b
                /* renamed from: a */
                public final void mo34833a(C8619h c8619h) {
                    this.f43627a.m34820t0(i14);
                }
            });
        } else {
            this.f43574e.m100969B(i14 + 0.99f);
        }
    }

    /* renamed from: u */
    public final void m34821u() {
        C8619h c8619h = this.f43573d;
        if (c8619h == null) {
            return;
        }
        this.f43595z = this.f43594y.m34891b(Build.VERSION.SDK_INT, c8619h.m34863q(), c8619h.m34859m());
    }

    /* renamed from: u0 */
    public void m34822u0(final String str) {
        C8619h c8619h = this.f43573d;
        if (c8619h == null) {
            this.f43579j.add(new InterfaceC8601b() { // from class: com.airbnb.lottie.y
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC8601b
                /* renamed from: a */
                public final void mo34833a(C8619h c8619h2) {
                    this.f43752a.m34822u0(str);
                }
            });
            return;
        }
        C6265h c6265hM34858l = c8619h.m34858l(str);
        if (c6265hM34858l != null) {
            m34820t0((int) (c6265hM34858l.f32568b + c6265hM34858l.f32569c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + TypeaheadConstants.DOT_VALUE);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    /* renamed from: v */
    public final void m34823v(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: v0 */
    public void m34824v0(final float f14) {
        C8619h c8619h = this.f43573d;
        if (c8619h == null) {
            this.f43579j.add(new InterfaceC8601b() { // from class: com.airbnb.lottie.u
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC8601b
                /* renamed from: a */
                public final void mo34833a(C8619h c8619h2) {
                    this.f43742a.m34824v0(f14);
                }
            });
        } else {
            this.f43574e.m100969B(C33943g.m101001i(c8619h.m34862p(), this.f43573d.m34852f(), f14));
        }
    }

    /* renamed from: w */
    public final void m34825w(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    /* renamed from: w0 */
    public void m34826w0(final int i14, final int i15) {
        if (this.f43573d == null) {
            this.f43579j.add(new InterfaceC8601b() { // from class: com.airbnb.lottie.v
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC8601b
                /* renamed from: a */
                public final void mo34833a(C8619h c8619h) {
                    this.f43744a.m34826w0(i14, i15);
                }
            });
        } else {
            this.f43574e.m100970C(i14, i15 + 0.99f);
        }
    }

    /* renamed from: x */
    public void m34827x(Canvas canvas, Matrix matrix) {
        C24351c c24351c = this.f43589t;
        C8619h c8619h = this.f43573d;
        if (c24351c == null || c8619h == null) {
            return;
        }
        if (this.f43595z) {
            canvas.save();
            canvas.concat(matrix);
            m34800e0(canvas, c24351c);
            canvas.restore();
        } else {
            c24351c.mo71971e(canvas, matrix, this.f43590u);
        }
        this.f43572M = false;
    }

    /* renamed from: x0 */
    public void m34828x0(final String str) {
        C8619h c8619h = this.f43573d;
        if (c8619h == null) {
            this.f43579j.add(new InterfaceC8601b() { // from class: com.airbnb.lottie.t
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC8601b
                /* renamed from: a */
                public final void mo34833a(C8619h c8619h2) {
                    this.f43740a.m34828x0(str);
                }
            });
            return;
        }
        C6265h c6265hM34858l = c8619h.m34858l(str);
        if (c6265hM34858l != null) {
            int i14 = (int) c6265hM34858l.f32568b;
            m34826w0(i14, ((int) c6265hM34858l.f32569c) + i14);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + TypeaheadConstants.DOT_VALUE);
        }
    }

    /* renamed from: y */
    public final void m34829y(Canvas canvas) {
        C24351c c24351c = this.f43589t;
        C8619h c8619h = this.f43573d;
        if (c24351c == null || c8619h == null) {
            return;
        }
        this.f43560A.reset();
        if (!getBounds().isEmpty()) {
            this.f43560A.preScale(r2.width() / c8619h.m34848b().width(), r2.height() / c8619h.m34848b().height());
            this.f43560A.preTranslate(r2.left, r2.top);
        }
        c24351c.mo71971e(canvas, this.f43560A, this.f43590u);
    }

    /* renamed from: y0 */
    public void m34830y0(final int i14) {
        if (this.f43573d == null) {
            this.f43579j.add(new InterfaceC8601b() { // from class: com.airbnb.lottie.f0
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC8601b
                /* renamed from: a */
                public final void mo34833a(C8619h c8619h) {
                    this.f43631a.m34830y0(i14);
                }
            });
        } else {
            this.f43574e.m100971D(i14);
        }
    }

    /* renamed from: z */
    public void m34831z(boolean z14) {
        if (this.f43586q == z14) {
            return;
        }
        this.f43586q = z14;
        if (this.f43573d != null) {
            m34817s();
        }
    }

    /* renamed from: z0 */
    public void m34832z0(final String str) {
        C8619h c8619h = this.f43573d;
        if (c8619h == null) {
            this.f43579j.add(new InterfaceC8601b() { // from class: com.airbnb.lottie.z
                @Override // com.airbnb.lottie.LottieDrawable.InterfaceC8601b
                /* renamed from: a */
                public final void mo34833a(C8619h c8619h2) {
                    this.f43754a.m34832z0(str);
                }
            });
            return;
        }
        C6265h c6265hM34858l = c8619h.m34858l(str);
        if (c6265hM34858l != null) {
            m34830y0((int) c6265hM34858l.f32568b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + TypeaheadConstants.DOT_VALUE);
    }

    /* renamed from: K0 */
    public void m34778K0(C8639r0 c8639r0) {
    }
}
