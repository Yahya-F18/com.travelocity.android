package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18970h;
import com.google.android.material.shape.C19006a;
import com.google.android.material.shape.MaterialShapeDrawable;
import hl3.C32369a;
import hl3.C32370b;
import hl3.C32374f;
import hl3.C32375g;
import hl3.C32376h;
import java.util.ArrayList;
import java.util.Iterator;
import p167d3.C21209a;
import p397l3.C42826i;
import p423m3.C46023c1;
import tl3.C73236a;
import wl3.C80033a;
import xl3.InterfaceC83223b;
import yl3.C85709g;
import yl3.InterfaceC85712j;

/* compiled from: FloatingActionButtonImpl.java */
/* renamed from: com.google.android.material.floatingactionbutton.a */
/* loaded from: classes10.dex */
public class C18955a {

    /* renamed from: D */
    public static final TimeInterpolator f62177D = C32369a.f121742c;

    /* renamed from: E */
    public static final int f62178E = C18818R.attr.motionDurationLong2;

    /* renamed from: F */
    public static final int f62179F = C18818R.attr.motionEasingEmphasizedInterpolator;

    /* renamed from: G */
    public static final int f62180G = C18818R.attr.motionDurationMedium1;

    /* renamed from: H */
    public static final int f62181H = C18818R.attr.motionEasingEmphasizedAccelerateInterpolator;

    /* renamed from: I */
    public static final int[] f62182I = {R.attr.state_pressed, R.attr.state_enabled};

    /* renamed from: J */
    public static final int[] f62183J = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};

    /* renamed from: K */
    public static final int[] f62184K = {R.attr.state_focused, R.attr.state_enabled};

    /* renamed from: L */
    public static final int[] f62185L = {R.attr.state_hovered, R.attr.state_enabled};

    /* renamed from: M */
    public static final int[] f62186M = {R.attr.state_enabled};

    /* renamed from: N */
    public static final int[] f62187N = new int[0];

    /* renamed from: C */
    public ViewTreeObserver.OnPreDrawListener f62190C;

    /* renamed from: a */
    public C19006a f62191a;

    /* renamed from: b */
    public MaterialShapeDrawable f62192b;

    /* renamed from: c */
    public Drawable f62193c;

    /* renamed from: d */
    public BorderDrawable f62194d;

    /* renamed from: e */
    public Drawable f62195e;

    /* renamed from: f */
    public boolean f62196f;

    /* renamed from: h */
    public float f62198h;

    /* renamed from: i */
    public float f62199i;

    /* renamed from: j */
    public float f62200j;

    /* renamed from: k */
    public int f62201k;

    /* renamed from: l */
    @NonNull
    public final C18970h f62202l;

    /* renamed from: m */
    public Animator f62203m;

    /* renamed from: n */
    public C32376h f62204n;

    /* renamed from: o */
    public C32376h f62205o;

    /* renamed from: p */
    public float f62206p;

    /* renamed from: r */
    public int f62208r;

    /* renamed from: t */
    public ArrayList<Animator.AnimatorListener> f62210t;

    /* renamed from: u */
    public ArrayList<Animator.AnimatorListener> f62211u;

    /* renamed from: v */
    public ArrayList<i> f62212v;

    /* renamed from: w */
    public final FloatingActionButton f62213w;

    /* renamed from: x */
    public final InterfaceC83223b f62214x;

    /* renamed from: g */
    public boolean f62197g = true;

    /* renamed from: q */
    public float f62207q = 1.0f;

    /* renamed from: s */
    public int f62209s = 0;

    /* renamed from: y */
    public final Rect f62215y = new Rect();

    /* renamed from: z */
    public final RectF f62216z = new RectF();

    /* renamed from: A */
    public final RectF f62188A = new RectF();

    /* renamed from: B */
    public final Matrix f62189B = new Matrix();

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$a */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: d */
        public boolean f62217d;

        /* renamed from: e */
        public final /* synthetic */ boolean f62218e;

        /* renamed from: f */
        public final /* synthetic */ j f62219f;

        public a(boolean z14, j jVar) {
            this.f62218e = z14;
            this.f62219f = jVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f62217d = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C18955a.this.f62209s = 0;
            C18955a.this.f62203m = null;
            if (this.f62217d) {
                return;
            }
            FloatingActionButton floatingActionButton = C18955a.this.f62213w;
            boolean z14 = this.f62218e;
            floatingActionButton.m50969b(z14 ? 8 : 4, z14);
            j jVar = this.f62219f;
            if (jVar != null) {
                jVar.mo50872a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C18955a.this.f62213w.m50969b(0, this.f62218e);
            C18955a.this.f62209s = 1;
            C18955a.this.f62203m = animator;
            this.f62217d = false;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$b */
    public class b extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ boolean f62221d;

        /* renamed from: e */
        public final /* synthetic */ j f62222e;

        public b(boolean z14, j jVar) {
            this.f62221d = z14;
            this.f62222e = jVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C18955a.this.f62209s = 0;
            C18955a.this.f62203m = null;
            j jVar = this.f62222e;
            if (jVar != null) {
                jVar.onShown();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C18955a.this.f62213w.m50969b(0, this.f62221d);
            C18955a.this.f62209s = 2;
            C18955a.this.f62203m = animator;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$c */
    public class c extends C32375g {
        public c() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f14, @NonNull Matrix matrix, @NonNull Matrix matrix2) {
            C18955a.this.f62207q = f14;
            return super.evaluate(f14, matrix, matrix2);
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$d */
    public class d implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: d */
        public final /* synthetic */ float f62225d;

        /* renamed from: e */
        public final /* synthetic */ float f62226e;

        /* renamed from: f */
        public final /* synthetic */ float f62227f;

        /* renamed from: g */
        public final /* synthetic */ float f62228g;

        /* renamed from: h */
        public final /* synthetic */ float f62229h;

        /* renamed from: i */
        public final /* synthetic */ float f62230i;

        /* renamed from: j */
        public final /* synthetic */ float f62231j;

        /* renamed from: k */
        public final /* synthetic */ Matrix f62232k;

        public d(float f14, float f15, float f16, float f17, float f18, float f19, float f24, Matrix matrix) {
            this.f62225d = f14;
            this.f62226e = f15;
            this.f62227f = f16;
            this.f62228g = f17;
            this.f62229h = f18;
            this.f62230i = f19;
            this.f62231j = f24;
            this.f62232k = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            C18955a.this.f62213w.setAlpha(C32369a.m95829b(this.f62225d, this.f62226e, 0.0f, 0.2f, fFloatValue));
            C18955a.this.f62213w.setScaleX(C32369a.m95828a(this.f62227f, this.f62228g, fFloatValue));
            C18955a.this.f62213w.setScaleY(C32369a.m95828a(this.f62229h, this.f62228g, fFloatValue));
            C18955a.this.f62207q = C32369a.m95828a(this.f62230i, this.f62231j, fFloatValue);
            C18955a.this.m50926h(C32369a.m95828a(this.f62230i, this.f62231j, fFloatValue), this.f62232k);
            C18955a.this.f62213w.setImageMatrix(this.f62232k);
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$e */
    public class e implements ViewTreeObserver.OnPreDrawListener {
        public e() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            C18955a.this.m50900G();
            return true;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$f */
    public class f extends l {
        public f() {
            super(C18955a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C18955a.l
        /* renamed from: a */
        public float mo50942a() {
            return 0.0f;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$g */
    public class g extends l {
        public g() {
            super(C18955a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C18955a.l
        /* renamed from: a */
        public float mo50942a() {
            C18955a c18955a = C18955a.this;
            return c18955a.f62198h + c18955a.f62199i;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$h */
    public class h extends l {
        public h() {
            super(C18955a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C18955a.l
        /* renamed from: a */
        public float mo50942a() {
            C18955a c18955a = C18955a.this;
            return c18955a.f62198h + c18955a.f62200j;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$i */
    public interface i {
        /* renamed from: a */
        void mo50876a();

        /* renamed from: b */
        void mo50877b();
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$j */
    public interface j {
        /* renamed from: a */
        void mo50872a();

        void onShown();
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$k */
    public class k extends l {
        public k() {
            super(C18955a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C18955a.l
        /* renamed from: a */
        public float mo50942a() {
            return C18955a.this.f62198h;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$l */
    public abstract class l extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: d */
        public boolean f62239d;

        /* renamed from: e */
        public float f62240e;

        /* renamed from: f */
        public float f62241f;

        public l() {
        }

        /* renamed from: a */
        public abstract float mo50942a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C18955a.this.m50923f0((int) this.f62241f);
            this.f62239d = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            if (!this.f62239d) {
                MaterialShapeDrawable materialShapeDrawable = C18955a.this.f62192b;
                this.f62240e = materialShapeDrawable == null ? 0.0f : materialShapeDrawable.m51314w();
                this.f62241f = mo50942a();
                this.f62239d = true;
            }
            C18955a c18955a = C18955a.this;
            float f14 = this.f62240e;
            c18955a.m50923f0((int) (f14 + ((this.f62241f - f14) * valueAnimator.getAnimatedFraction())));
        }

        public /* synthetic */ l(C18955a c18955a, a aVar) {
            this();
        }
    }

    public C18955a(FloatingActionButton floatingActionButton, InterfaceC83223b interfaceC83223b) {
        this.f62213w = floatingActionButton;
        this.f62214x = interfaceC83223b;
        C18970h c18970h = new C18970h();
        this.f62202l = c18970h;
        c18970h.m51079a(f62182I, m50929k(new h()));
        c18970h.m51079a(f62183J, m50929k(new g()));
        c18970h.m51079a(f62184K, m50929k(new g()));
        c18970h.m51079a(f62185L, m50929k(new g()));
        c18970h.m51079a(f62186M, m50929k(new k()));
        c18970h.m51079a(f62187N, m50929k(new f()));
        this.f62206p = floatingActionButton.getRotation();
    }

    /* renamed from: A */
    public void m50897A() {
        MaterialShapeDrawable materialShapeDrawable = this.f62192b;
        if (materialShapeDrawable != null) {
            C85709g.m269168f(this.f62213w, materialShapeDrawable);
        }
        if (mo50881J()) {
            this.f62213w.getViewTreeObserver().addOnPreDrawListener(m50934q());
        }
    }

    /* renamed from: B */
    public void mo50878B() {
        throw null;
    }

    /* renamed from: C */
    public void m50898C() {
        ViewTreeObserver viewTreeObserver = this.f62213w.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.f62190C;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.f62190C = null;
        }
    }

    /* renamed from: D */
    public void mo50879D(int[] iArr) {
        throw null;
    }

    /* renamed from: E */
    public void mo50880E(float f14, float f15, float f16) {
        throw null;
    }

    /* renamed from: F */
    public void m50899F(@NonNull Rect rect) {
        C42826i.m135061h(this.f62195e, "Didn't initialize content background");
        if (!mo50883Y()) {
            this.f62214x.mo50874b(this.f62195e);
        } else {
            this.f62214x.mo50874b(new InsetDrawable(this.f62195e, rect.left, rect.top, rect.right, rect.bottom));
        }
    }

    /* renamed from: G */
    public void m50900G() {
        float rotation = this.f62213w.getRotation();
        if (this.f62206p != rotation) {
            this.f62206p = rotation;
            mo50884c0();
        }
    }

    /* renamed from: H */
    public void m50901H() {
        ArrayList<i> arrayList = this.f62212v;
        if (arrayList != null) {
            Iterator<i> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo50876a();
            }
        }
    }

    /* renamed from: I */
    public void m50902I() {
        ArrayList<i> arrayList = this.f62212v;
        if (arrayList != null) {
            Iterator<i> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo50877b();
            }
        }
    }

    /* renamed from: J */
    public boolean mo50881J() {
        throw null;
    }

    /* renamed from: K */
    public void m50903K(ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = this.f62192b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setTintList(colorStateList);
        }
        BorderDrawable borderDrawable = this.f62194d;
        if (borderDrawable != null) {
            borderDrawable.m50819c(colorStateList);
        }
    }

    /* renamed from: L */
    public void m50904L(PorterDuff.Mode mode) {
        MaterialShapeDrawable materialShapeDrawable = this.f62192b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setTintMode(mode);
        }
    }

    /* renamed from: M */
    public final void m50905M(float f14) {
        if (this.f62198h != f14) {
            this.f62198h = f14;
            mo50880E(f14, this.f62199i, this.f62200j);
        }
    }

    /* renamed from: N */
    public void m50906N(boolean z14) {
        this.f62196f = z14;
    }

    /* renamed from: O */
    public final void m50907O(C32376h c32376h) {
        this.f62205o = c32376h;
    }

    /* renamed from: P */
    public final void m50908P(float f14) {
        if (this.f62199i != f14) {
            this.f62199i = f14;
            mo50880E(this.f62198h, f14, this.f62200j);
        }
    }

    /* renamed from: Q */
    public final void m50909Q(float f14) {
        this.f62207q = f14;
        Matrix matrix = this.f62189B;
        m50926h(f14, matrix);
        this.f62213w.setImageMatrix(matrix);
    }

    /* renamed from: R */
    public final void m50910R(int i14) {
        if (this.f62208r != i14) {
            this.f62208r = i14;
            m50919d0();
        }
    }

    /* renamed from: S */
    public void m50911S(int i14) {
        this.f62201k = i14;
    }

    /* renamed from: T */
    public final void m50912T(float f14) {
        if (this.f62200j != f14) {
            this.f62200j = f14;
            mo50880E(this.f62198h, this.f62199i, f14);
        }
    }

    /* renamed from: U */
    public void mo50882U(ColorStateList colorStateList) {
        Drawable drawable = this.f62193c;
        if (drawable != null) {
            C21209a.m62332o(drawable, C80033a.m252421d(colorStateList));
        }
    }

    /* renamed from: V */
    public void m50913V(boolean z14) {
        this.f62197g = z14;
        m50921e0();
    }

    /* renamed from: W */
    public final void m50914W(@NonNull C19006a c19006a) {
        this.f62191a = c19006a;
        MaterialShapeDrawable materialShapeDrawable = this.f62192b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(c19006a);
        }
        Object obj = this.f62193c;
        if (obj instanceof InterfaceC85712j) {
            ((InterfaceC85712j) obj).setShapeAppearanceModel(c19006a);
        }
        BorderDrawable borderDrawable = this.f62194d;
        if (borderDrawable != null) {
            borderDrawable.m50822f(c19006a);
        }
    }

    /* renamed from: X */
    public final void m50915X(C32376h c32376h) {
        this.f62204n = c32376h;
    }

    /* renamed from: Y */
    public boolean mo50883Y() {
        throw null;
    }

    /* renamed from: Z */
    public final boolean m50916Z() {
        return C46023c1.m144986S(this.f62213w) && !this.f62213w.isInEditMode();
    }

    /* renamed from: a0 */
    public final boolean m50917a0() {
        return !this.f62196f || this.f62213w.getSizeDimension() >= this.f62201k;
    }

    /* renamed from: b0 */
    public void m50918b0(j jVar, boolean z14) {
        if (m50940y()) {
            return;
        }
        Animator animator = this.f62203m;
        if (animator != null) {
            animator.cancel();
        }
        boolean z15 = this.f62204n == null;
        if (!m50916Z()) {
            this.f62213w.m50969b(0, z14);
            this.f62213w.setAlpha(1.0f);
            this.f62213w.setScaleY(1.0f);
            this.f62213w.setScaleX(1.0f);
            m50909Q(1.0f);
            if (jVar != null) {
                jVar.onShown();
                return;
            }
            return;
        }
        if (this.f62213w.getVisibility() != 0) {
            this.f62213w.setAlpha(0.0f);
            this.f62213w.setScaleY(z15 ? 0.4f : 0.0f);
            this.f62213w.setScaleX(z15 ? 0.4f : 0.0f);
            m50909Q(z15 ? 0.4f : 0.0f);
        }
        C32376h c32376h = this.f62204n;
        AnimatorSet animatorSetM50927i = c32376h != null ? m50927i(c32376h, 1.0f, 1.0f, 1.0f) : m50928j(1.0f, 1.0f, 1.0f, f62178E, f62179F);
        animatorSetM50927i.addListener(new b(z14, jVar));
        ArrayList<Animator.AnimatorListener> arrayList = this.f62210t;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetM50927i.addListener(it.next());
            }
        }
        animatorSetM50927i.start();
    }

    /* renamed from: c0 */
    public void mo50884c0() {
        throw null;
    }

    /* renamed from: d0 */
    public final void m50919d0() {
        m50909Q(this.f62207q);
    }

    /* renamed from: e */
    public void m50920e(@NonNull Animator.AnimatorListener animatorListener) {
        if (this.f62211u == null) {
            this.f62211u = new ArrayList<>();
        }
        this.f62211u.add(animatorListener);
    }

    /* renamed from: e0 */
    public final void m50921e0() {
        Rect rect = this.f62215y;
        mo50890r(rect);
        m50899F(rect);
        this.f62214x.mo50873a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: f */
    public void m50922f(@NonNull Animator.AnimatorListener animatorListener) {
        if (this.f62210t == null) {
            this.f62210t = new ArrayList<>();
        }
        this.f62210t.add(animatorListener);
    }

    /* renamed from: f0 */
    public void m50923f0(float f14) {
        MaterialShapeDrawable materialShapeDrawable = this.f62192b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.m51284a0(f14);
        }
    }

    /* renamed from: g */
    public void m50924g(@NonNull i iVar) {
        if (this.f62212v == null) {
            this.f62212v = new ArrayList<>();
        }
        this.f62212v.add(iVar);
    }

    /* renamed from: h */
    public final void m50926h(float f14, @NonNull Matrix matrix) {
        matrix.reset();
        if (this.f62213w.getDrawable() == null || this.f62208r == 0) {
            return;
        }
        RectF rectF = this.f62216z;
        RectF rectF2 = this.f62188A;
        rectF.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        int i14 = this.f62208r;
        rectF2.set(0.0f, 0.0f, i14, i14);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i15 = this.f62208r;
        matrix.postScale(f14, f14, i15 / 2.0f, i15 / 2.0f);
    }

    @NonNull
    /* renamed from: i */
    public final AnimatorSet m50927i(@NonNull C32376h c32376h, float f14, float f15, float f16) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f62213w, (Property<FloatingActionButton, Float>) View.ALPHA, f14);
        c32376h.m95844e("opacity").m95851a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f62213w, (Property<FloatingActionButton, Float>) View.SCALE_X, f15);
        c32376h.m95844e("scale").m95851a(objectAnimatorOfFloat2);
        m50925g0(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f62213w, (Property<FloatingActionButton, Float>) View.SCALE_Y, f15);
        c32376h.m95844e("scale").m95851a(objectAnimatorOfFloat3);
        m50925g0(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        m50926h(f16, this.f62189B);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.f62213w, new C32374f(), new c(), new Matrix(this.f62189B));
        c32376h.m95844e("iconScale").m95851a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        C32370b.m95831a(animatorSet, arrayList);
        return animatorSet;
    }

    /* renamed from: j */
    public final AnimatorSet m50928j(float f14, float f15, float f16, int i14, int i15) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new d(this.f62213w.getAlpha(), f14, this.f62213w.getScaleX(), f15, this.f62213w.getScaleY(), this.f62207q, f16, new Matrix(this.f62189B)));
        arrayList.add(valueAnimatorOfFloat);
        C32370b.m95831a(animatorSet, arrayList);
        animatorSet.setDuration(C73236a.m230851f(this.f62213w.getContext(), i14, this.f62213w.getContext().getResources().getInteger(C18818R.integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(C73236a.m230852g(this.f62213w.getContext(), i15, C32369a.f121741b));
        return animatorSet;
    }

    @NonNull
    /* renamed from: k */
    public final ValueAnimator m50929k(@NonNull l lVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f62177D);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(lVar);
        valueAnimator.addUpdateListener(lVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    /* renamed from: l */
    public final Drawable m50930l() {
        return this.f62195e;
    }

    /* renamed from: m */
    public float mo50889m() {
        throw null;
    }

    /* renamed from: n */
    public boolean m50931n() {
        return this.f62196f;
    }

    /* renamed from: o */
    public final C32376h m50932o() {
        return this.f62205o;
    }

    /* renamed from: p */
    public float m50933p() {
        return this.f62199i;
    }

    @NonNull
    /* renamed from: q */
    public final ViewTreeObserver.OnPreDrawListener m50934q() {
        if (this.f62190C == null) {
            this.f62190C = new e();
        }
        return this.f62190C;
    }

    /* renamed from: r */
    public void mo50890r(@NonNull Rect rect) {
        int sizeDimension = this.f62196f ? (this.f62201k - this.f62213w.getSizeDimension()) / 2 : 0;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(this.f62197g ? mo50889m() + this.f62200j : 0.0f));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(r1 * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    /* renamed from: s */
    public float m50935s() {
        return this.f62200j;
    }

    /* renamed from: t */
    public final C19006a m50936t() {
        return this.f62191a;
    }

    /* renamed from: u */
    public final C32376h m50937u() {
        return this.f62204n;
    }

    /* renamed from: v */
    public void m50938v(j jVar, boolean z14) {
        C18955a c18955a;
        AnimatorSet animatorSetM50928j;
        if (m50939x()) {
            return;
        }
        Animator animator = this.f62203m;
        if (animator != null) {
            animator.cancel();
        }
        if (!m50916Z()) {
            this.f62213w.m50969b(z14 ? 8 : 4, z14);
            if (jVar != null) {
                jVar.mo50872a();
                return;
            }
            return;
        }
        C32376h c32376h = this.f62205o;
        if (c32376h != null) {
            animatorSetM50928j = m50927i(c32376h, 0.0f, 0.0f, 0.0f);
            c18955a = this;
        } else {
            c18955a = this;
            animatorSetM50928j = c18955a.m50928j(0.0f, 0.4f, 0.4f, f62180G, f62181H);
        }
        animatorSetM50928j.addListener(c18955a.new a(z14, jVar));
        ArrayList<Animator.AnimatorListener> arrayList = c18955a.f62211u;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetM50928j.addListener(it.next());
            }
        }
        animatorSetM50928j.start();
    }

    /* renamed from: w */
    public void mo50891w(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i14) {
        throw null;
    }

    /* renamed from: x */
    public boolean m50939x() {
        return this.f62213w.getVisibility() == 0 ? this.f62209s == 1 : this.f62209s != 2;
    }

    /* renamed from: y */
    public boolean m50940y() {
        return this.f62213w.getVisibility() != 0 ? this.f62209s == 2 : this.f62209s != 1;
    }

    /* renamed from: z */
    public void mo50892z() {
        throw null;
    }

    /* renamed from: g0 */
    public final void m50925g0(ObjectAnimator objectAnimator) {
    }
}
