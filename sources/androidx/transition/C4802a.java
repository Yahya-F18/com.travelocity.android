package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.Map;
import p172d8.AbstractC21337d;
import p172d8.C21336c;
import p172d8.C21338e;
import p172d8.C21339f;
import p172d8.C21341h;
import p172d8.C21342i;
import p172d8.C21346m;
import p172d8.C21349p;
import p423m3.C46023c1;

/* compiled from: ChangeBounds.java */
/* renamed from: androidx.transition.a */
/* loaded from: classes12.dex */
public class C4802a extends AbstractC4806e {

    /* renamed from: O */
    public static final String[] f26411O = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: P */
    public static final Property<Drawable, PointF> f26412P = new b(PointF.class, "boundsOrigin");

    /* renamed from: Q */
    public static final Property<k, PointF> f26413Q = new c(PointF.class, "topLeft");

    /* renamed from: R */
    public static final Property<k, PointF> f26414R = new d(PointF.class, "bottomRight");

    /* renamed from: S */
    public static final Property<View, PointF> f26415S = new e(PointF.class, "bottomRight");

    /* renamed from: T */
    public static final Property<View, PointF> f26416T = new f(PointF.class, "topLeft");

    /* renamed from: U */
    public static final Property<View, PointF> f26417U = new g(PointF.class, "position");

    /* renamed from: V */
    public static C21339f f26418V = new C21339f();

    /* renamed from: L */
    public int[] f26419L = new int[2];

    /* renamed from: M */
    public boolean f26420M = false;

    /* renamed from: N */
    public boolean f26421N = false;

    /* compiled from: ChangeBounds.java */
    /* renamed from: androidx.transition.a$a */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ ViewGroup f26422d;

        /* renamed from: e */
        public final /* synthetic */ BitmapDrawable f26423e;

        /* renamed from: f */
        public final /* synthetic */ View f26424f;

        /* renamed from: g */
        public final /* synthetic */ float f26425g;

        public a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f14) {
            this.f26422d = viewGroup;
            this.f26423e = bitmapDrawable;
            this.f26424f = view;
            this.f26425g = f14;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C21349p.m62721b(this.f26422d).mo62714a(this.f26423e);
            C21349p.m62726g(this.f26424f, this.f26425g);
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: androidx.transition.a$b */
    public class b extends Property<Drawable, PointF> {

        /* renamed from: a */
        public Rect f26427a;

        public b(Class cls, String str) {
            super(cls, str);
            this.f26427a = new Rect();
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f26427a);
            Rect rect = this.f26427a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f26427a);
            this.f26427a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f26427a);
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: androidx.transition.a$c */
    public class c extends Property<k, PointF> {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, PointF pointF) {
            kVar.m22967c(pointF);
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: androidx.transition.a$d */
    public class d extends Property<k, PointF> {
        public d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, PointF pointF) {
            kVar.m22965a(pointF);
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: androidx.transition.a$e */
    public class e extends Property<View, PointF> {
        public e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            C21349p.m62725f(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: androidx.transition.a$f */
    public class f extends Property<View, PointF> {
        public f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            C21349p.m62725f(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: androidx.transition.a$g */
    public class g extends Property<View, PointF> {
        public g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            C21349p.m62725f(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: androidx.transition.a$h */
    public class h extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ k f26428d;
        private k mViewBounds;

        public h(k kVar) {
            this.f26428d = kVar;
            this.mViewBounds = kVar;
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: androidx.transition.a$i */
    public class i extends AnimatorListenerAdapter {

        /* renamed from: d */
        public boolean f26430d;

        /* renamed from: e */
        public final /* synthetic */ View f26431e;

        /* renamed from: f */
        public final /* synthetic */ Rect f26432f;

        /* renamed from: g */
        public final /* synthetic */ int f26433g;

        /* renamed from: h */
        public final /* synthetic */ int f26434h;

        /* renamed from: i */
        public final /* synthetic */ int f26435i;

        /* renamed from: j */
        public final /* synthetic */ int f26436j;

        public i(View view, Rect rect, int i14, int i15, int i16, int i17) {
            this.f26431e = view;
            this.f26432f = rect;
            this.f26433g = i14;
            this.f26434h = i15;
            this.f26435i = i16;
            this.f26436j = i17;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f26430d = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f26430d) {
                return;
            }
            C46023c1.m145035u0(this.f26431e, this.f26432f);
            C21349p.m62725f(this.f26431e, this.f26433g, this.f26434h, this.f26435i, this.f26436j);
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: androidx.transition.a$j */
    public class j extends C4807f {

        /* renamed from: d */
        public boolean f26438d = false;

        /* renamed from: e */
        public final /* synthetic */ ViewGroup f26439e;

        public j(ViewGroup viewGroup) {
            this.f26439e = viewGroup;
        }

        @Override // androidx.transition.C4807f, androidx.transition.AbstractC4806e.g
        /* renamed from: a */
        public void mo22961a(@NonNull AbstractC4806e abstractC4806e) {
            C21346m.m62719b(this.f26439e, true);
        }

        @Override // androidx.transition.C4807f, androidx.transition.AbstractC4806e.g
        /* renamed from: c */
        public void mo22962c(@NonNull AbstractC4806e abstractC4806e) {
            C21346m.m62719b(this.f26439e, false);
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: d */
        public void mo22963d(@NonNull AbstractC4806e abstractC4806e) {
            if (!this.f26438d) {
                C21346m.m62719b(this.f26439e, false);
            }
            abstractC4806e.mo22996S(this);
        }

        @Override // androidx.transition.C4807f, androidx.transition.AbstractC4806e.g
        /* renamed from: e */
        public void mo22964e(@NonNull AbstractC4806e abstractC4806e) {
            C21346m.m62719b(this.f26439e, false);
            this.f26438d = true;
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: androidx.transition.a$k */
    public static class k {

        /* renamed from: a */
        public int f26441a;

        /* renamed from: b */
        public int f26442b;

        /* renamed from: c */
        public int f26443c;

        /* renamed from: d */
        public int f26444d;

        /* renamed from: e */
        public View f26445e;

        /* renamed from: f */
        public int f26446f;

        /* renamed from: g */
        public int f26447g;

        public k(View view) {
            this.f26445e = view;
        }

        /* renamed from: a */
        public void m22965a(PointF pointF) {
            this.f26443c = Math.round(pointF.x);
            this.f26444d = Math.round(pointF.y);
            int i14 = this.f26447g + 1;
            this.f26447g = i14;
            if (this.f26446f == i14) {
                m22966b();
            }
        }

        /* renamed from: b */
        public final void m22966b() {
            C21349p.m62725f(this.f26445e, this.f26441a, this.f26442b, this.f26443c, this.f26444d);
            this.f26446f = 0;
            this.f26447g = 0;
        }

        /* renamed from: c */
        public void m22967c(PointF pointF) {
            this.f26441a = Math.round(pointF.x);
            this.f26442b = Math.round(pointF.y);
            int i14 = this.f26446f + 1;
            this.f26446f = i14;
            if (i14 == this.f26447g) {
                m22966b();
            }
        }
    }

    @Override // androidx.transition.AbstractC4806e
    @NonNull
    /* renamed from: G */
    public String[] mo22943G() {
        return f26411O;
    }

    /* renamed from: f0 */
    public final void m22944f0(C21342i c21342i) {
        View view = c21342i.f73630b;
        if (!C46023c1.m144986S(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        c21342i.f73629a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        c21342i.f73629a.put("android:changeBounds:parent", c21342i.f73630b.getParent());
        if (this.f26421N) {
            c21342i.f73630b.getLocationInWindow(this.f26419L);
            c21342i.f73629a.put("android:changeBounds:windowX", Integer.valueOf(this.f26419L[0]));
            c21342i.f73629a.put("android:changeBounds:windowY", Integer.valueOf(this.f26419L[1]));
        }
        if (this.f26420M) {
            c21342i.f73629a.put("android:changeBounds:clip", C46023c1.m145030s(view));
        }
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: g */
    public void mo22945g(@NonNull C21342i c21342i) {
        m22944f0(c21342i);
    }

    /* renamed from: g0 */
    public final boolean m22946g0(View view, View view2) {
        if (!this.f26421N) {
            return true;
        }
        C21342i c21342iM23025w = m23025w(view, true);
        return c21342iM23025w == null ? view == view2 : view2 == c21342iM23025w.f73630b;
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: j */
    public void mo22947j(@NonNull C21342i c21342i) {
        m22944f0(c21342i);
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: n */
    public Animator mo22948n(@NonNull ViewGroup viewGroup, C21342i c21342i, C21342i c21342i2) {
        Animator animator;
        int i14;
        int i15;
        Rect rect;
        View view;
        ObjectAnimator objectAnimator;
        Animator animatorM62713c;
        if (c21342i == null || c21342i2 == null) {
            return null;
        }
        Map<String, Object> map = c21342i.f73629a;
        Map<String, Object> map2 = c21342i2.f73629a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = c21342i2.f73630b;
        if (m22946g0(viewGroup2, viewGroup3)) {
            Rect rect2 = (Rect) c21342i.f73629a.get("android:changeBounds:bounds");
            Rect rect3 = (Rect) c21342i2.f73629a.get("android:changeBounds:bounds");
            int i16 = rect2.left;
            int i17 = rect3.left;
            int i18 = rect2.top;
            int i19 = rect3.top;
            int i24 = rect2.right;
            int i25 = rect3.right;
            int i26 = rect2.bottom;
            int i27 = rect3.bottom;
            int i28 = i24 - i16;
            animator = null;
            int i29 = i26 - i18;
            int i34 = i25 - i17;
            int i35 = i27 - i19;
            Rect rect4 = (Rect) c21342i.f73629a.get("android:changeBounds:clip");
            Rect rect5 = (Rect) c21342i2.f73629a.get("android:changeBounds:clip");
            if ((i28 == 0 || i29 == 0) && (i34 == 0 || i35 == 0)) {
                i14 = 0;
            } else {
                i14 = (i16 == i17 && i18 == i19) ? 0 : 1;
                if (i24 != i25 || i26 != i27) {
                    i14++;
                }
            }
            if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
                i14++;
            }
            if (i14 > 0) {
                if (this.f26420M) {
                    C21349p.m62725f(view2, i16, i18, Math.max(i28, i34) + i16, Math.max(i29, i35) + i18);
                    ObjectAnimator objectAnimatorM62708a = (i16 == i17 && i18 == i19) ? null : C21336c.m62708a(view2, f26417U, m23027y().mo23029a(i16, i18, i17, i19));
                    if (rect4 == null) {
                        i15 = 0;
                        rect = new Rect(0, 0, i28, i29);
                    } else {
                        i15 = 0;
                        rect = rect4;
                    }
                    Rect rect6 = rect5 == null ? new Rect(i15, i15, i34, i35) : rect5;
                    if (rect.equals(rect6)) {
                        view = view2;
                        objectAnimator = null;
                    } else {
                        C46023c1.m145035u0(view2, rect);
                        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(view2, "clipBounds", f26418V, rect, rect6);
                        view = view2;
                        objectAnimatorOfObject.addListener(new i(view2, rect5, i17, i19, i25, i27));
                        objectAnimator = objectAnimatorOfObject;
                    }
                    animatorM62713c = C21341h.m62713c(objectAnimatorM62708a, objectAnimator);
                } else {
                    C21349p.m62725f(view2, i16, i18, i24, i26);
                    if (i14 != 2) {
                        animatorM62713c = (i16 == i17 && i18 == i19) ? C21336c.m62708a(view2, f26415S, m23027y().mo23029a(i24, i26, i25, i27)) : C21336c.m62708a(view2, f26416T, m23027y().mo23029a(i16, i18, i17, i19));
                    } else if (i28 == i34 && i29 == i35) {
                        animatorM62713c = C21336c.m62708a(view2, f26417U, m23027y().mo23029a(i16, i18, i17, i19));
                    } else {
                        k kVar = new k(view2);
                        ObjectAnimator objectAnimatorM62708a2 = C21336c.m62708a(kVar, f26413Q, m23027y().mo23029a(i16, i18, i17, i19));
                        ObjectAnimator objectAnimatorM62708a3 = C21336c.m62708a(kVar, f26414R, m23027y().mo23029a(i24, i26, i25, i27));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(objectAnimatorM62708a2, objectAnimatorM62708a3);
                        animatorSet.addListener(new h(kVar));
                        animatorM62713c = animatorSet;
                    }
                    view = view2;
                }
                if (view.getParent() instanceof ViewGroup) {
                    ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                    C21346m.m62719b(viewGroup4, true);
                    mo23004a(new j(viewGroup4));
                }
                return animatorM62713c;
            }
        } else {
            animator = null;
            int iIntValue = ((Integer) c21342i.f73629a.get("android:changeBounds:windowX")).intValue();
            int iIntValue2 = ((Integer) c21342i.f73629a.get("android:changeBounds:windowY")).intValue();
            int iIntValue3 = ((Integer) c21342i2.f73629a.get("android:changeBounds:windowX")).intValue();
            int iIntValue4 = ((Integer) c21342i2.f73629a.get("android:changeBounds:windowY")).intValue();
            if (iIntValue != iIntValue3 || iIntValue2 != iIntValue4) {
                viewGroup.getLocationInWindow(this.f26419L);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
                view2.draw(new Canvas(bitmapCreateBitmap));
                BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                float fM62722c = C21349p.m62722c(view2);
                C21349p.m62726g(view2, 0.0f);
                C21349p.m62721b(viewGroup).mo62715b(bitmapDrawable);
                AbstractC21337d abstractC21337dM23027y = m23027y();
                int[] iArr = this.f26419L;
                int i36 = iArr[0];
                int i37 = iArr[1];
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, C21338e.m62709a(f26412P, abstractC21337dM23027y.mo23029a(iIntValue - i36, iIntValue2 - i37, iIntValue3 - i36, iIntValue4 - i37)));
                objectAnimatorOfPropertyValuesHolder.addListener(new a(viewGroup, bitmapDrawable, view2, fM62722c));
                return objectAnimatorOfPropertyValuesHolder;
            }
        }
        return animator;
    }
}
