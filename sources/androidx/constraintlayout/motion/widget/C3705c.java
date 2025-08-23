package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.C3703a;
import androidx.constraintlayout.motion.widget.C3705c;
import androidx.constraintlayout.widget.C3711R;
import androidx.constraintlayout.widget.C3714c;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import p561r2.C63575c;
import p561r2.C63576d;
import p762y2.AbstractC84671d;
import p762y2.C84668a;
import p762y2.C84674g;
import p762y2.C84680m;

/* compiled from: ViewTransition.java */
/* renamed from: androidx.constraintlayout.motion.widget.c */
/* loaded from: classes.dex */
public class C3705c {

    /* renamed from: w */
    public static String f20614w = "ViewTransition";

    /* renamed from: a */
    public int f20615a;

    /* renamed from: e */
    public int f20619e;

    /* renamed from: f */
    public C84674g f20620f;

    /* renamed from: g */
    public C3714c.a f20621g;

    /* renamed from: j */
    public int f20624j;

    /* renamed from: k */
    public String f20625k;

    /* renamed from: o */
    public Context f20629o;

    /* renamed from: b */
    public int f20616b = -1;

    /* renamed from: c */
    public boolean f20617c = false;

    /* renamed from: d */
    public int f20618d = 0;

    /* renamed from: h */
    public int f20622h = -1;

    /* renamed from: i */
    public int f20623i = -1;

    /* renamed from: l */
    public int f20626l = 0;

    /* renamed from: m */
    public String f20627m = null;

    /* renamed from: n */
    public int f20628n = -1;

    /* renamed from: p */
    public int f20630p = -1;

    /* renamed from: q */
    public int f20631q = -1;

    /* renamed from: r */
    public int f20632r = -1;

    /* renamed from: s */
    public int f20633s = -1;

    /* renamed from: t */
    public int f20634t = -1;

    /* renamed from: u */
    public int f20635u = -1;

    /* renamed from: v */
    public int f20636v = -1;

    /* compiled from: ViewTransition.java */
    /* renamed from: androidx.constraintlayout.motion.widget.c$a */
    public class a implements Interpolator {

        /* renamed from: a */
        public final /* synthetic */ C63575c f20637a;

        public a(C3705c c3705c, C63575c c63575c) {
            this.f20637a = c63575c;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f14) {
            return (float) this.f20637a.mo197968a(f14);
        }
    }

    /* compiled from: ViewTransition.java */
    /* renamed from: androidx.constraintlayout.motion.widget.c$b */
    public static class b {

        /* renamed from: a */
        public final int f20638a;

        /* renamed from: b */
        public final int f20639b;

        /* renamed from: c */
        public long f20640c;

        /* renamed from: d */
        public C84680m f20641d;

        /* renamed from: e */
        public int f20642e;

        /* renamed from: f */
        public int f20643f;

        /* renamed from: h */
        public C3706d f20645h;

        /* renamed from: i */
        public Interpolator f20646i;

        /* renamed from: k */
        public float f20648k;

        /* renamed from: l */
        public float f20649l;

        /* renamed from: m */
        public long f20650m;

        /* renamed from: o */
        public boolean f20652o;

        /* renamed from: g */
        public C63576d f20644g = new C63576d();

        /* renamed from: j */
        public boolean f20647j = false;

        /* renamed from: n */
        public Rect f20651n = new Rect();

        public b(C3706d c3706d, C84680m c84680m, int i14, int i15, int i16, Interpolator interpolator, int i17, int i18) {
            this.f20652o = false;
            this.f20645h = c3706d;
            this.f20641d = c84680m;
            this.f20642e = i14;
            this.f20643f = i15;
            long jNanoTime = System.nanoTime();
            this.f20640c = jNanoTime;
            this.f20650m = jNanoTime;
            this.f20645h.m16011b(this);
            this.f20646i = interpolator;
            this.f20638a = i17;
            this.f20639b = i18;
            if (i16 == 3) {
                this.f20652o = true;
            }
            this.f20649l = i14 == 0 ? Float.MAX_VALUE : 1.0f / i14;
            m16005a();
        }

        /* renamed from: a */
        public void m16005a() {
            if (this.f20647j) {
                m16007c();
            } else {
                m16006b();
            }
        }

        /* renamed from: b */
        public void m16006b() {
            long jNanoTime = System.nanoTime();
            long j14 = jNanoTime - this.f20650m;
            this.f20650m = jNanoTime;
            float f14 = this.f20648k + (((float) (j14 * 1.0E-6d)) * this.f20649l);
            this.f20648k = f14;
            if (f14 >= 1.0f) {
                this.f20648k = 1.0f;
            }
            Interpolator interpolator = this.f20646i;
            float interpolation = interpolator == null ? this.f20648k : interpolator.getInterpolation(this.f20648k);
            C84680m c84680m = this.f20641d;
            boolean zM266632q = c84680m.m266632q(c84680m.f348793b, interpolation, jNanoTime, this.f20644g);
            if (this.f20648k >= 1.0f) {
                if (this.f20638a != -1) {
                    this.f20641d.m266630o().setTag(this.f20638a, Long.valueOf(System.nanoTime()));
                }
                if (this.f20639b != -1) {
                    this.f20641d.m266630o().setTag(this.f20639b, null);
                }
                if (!this.f20652o) {
                    this.f20645h.m16015f(this);
                }
            }
            if (this.f20648k < 1.0f || zM266632q) {
                this.f20645h.m16013d();
            }
        }

        /* renamed from: c */
        public void m16007c() {
            long jNanoTime = System.nanoTime();
            long j14 = jNanoTime - this.f20650m;
            this.f20650m = jNanoTime;
            float f14 = this.f20648k - (((float) (j14 * 1.0E-6d)) * this.f20649l);
            this.f20648k = f14;
            if (f14 < 0.0f) {
                this.f20648k = 0.0f;
            }
            Interpolator interpolator = this.f20646i;
            float interpolation = interpolator == null ? this.f20648k : interpolator.getInterpolation(this.f20648k);
            C84680m c84680m = this.f20641d;
            boolean zM266632q = c84680m.m266632q(c84680m.f348793b, interpolation, jNanoTime, this.f20644g);
            if (this.f20648k <= 0.0f) {
                if (this.f20638a != -1) {
                    this.f20641d.m266630o().setTag(this.f20638a, Long.valueOf(System.nanoTime()));
                }
                if (this.f20639b != -1) {
                    this.f20641d.m266630o().setTag(this.f20639b, null);
                }
                this.f20645h.m16015f(this);
            }
            if (this.f20648k > 0.0f || zM266632q) {
                this.f20645h.m16013d();
            }
        }

        /* renamed from: d */
        public void m16008d(int i14, float f14, float f15) {
            if (i14 == 1) {
                if (this.f20647j) {
                    return;
                }
                m16009e(true);
            } else {
                if (i14 != 2) {
                    return;
                }
                this.f20641d.m266630o().getHitRect(this.f20651n);
                if (this.f20651n.contains((int) f14, (int) f15) || this.f20647j) {
                    return;
                }
                m16009e(true);
            }
        }

        /* renamed from: e */
        public void m16009e(boolean z14) {
            int i14;
            this.f20647j = z14;
            if (z14 && (i14 = this.f20643f) != -1) {
                this.f20649l = i14 == 0 ? Float.MAX_VALUE : 1.0f / i14;
            }
            this.f20645h.m16013d();
            this.f20650m = System.nanoTime();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C3705c(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.C3705c.<init>(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    /* renamed from: a */
    public static /* synthetic */ void m15992a(C3705c c3705c, View[] viewArr) {
        if (c3705c.f20630p != -1) {
            for (View view : viewArr) {
                view.setTag(c3705c.f20630p, Long.valueOf(System.nanoTime()));
            }
        }
        if (c3705c.f20631q != -1) {
            for (View view2 : viewArr) {
                view2.setTag(c3705c.f20631q, null);
            }
        }
    }

    /* renamed from: b */
    public void m15993b(C3706d c3706d, MotionLayout motionLayout, View view) {
        C84680m c84680m = new C84680m(view);
        c84680m.m266634s(view);
        this.f20620f.m266551a(c84680m);
        c84680m.m266636u(motionLayout.getWidth(), motionLayout.getHeight(), this.f20622h, System.nanoTime());
        new b(c3706d, c84680m, this.f20622h, this.f20623i, this.f20616b, m15997f(motionLayout.getContext()), this.f20630p, this.f20631q);
    }

    /* renamed from: c */
    public void m15994c(C3706d c3706d, MotionLayout motionLayout, int i14, C3714c c3714c, final View... viewArr) {
        if (this.f20617c) {
            return;
        }
        int i15 = this.f20619e;
        if (i15 == 2) {
            m15993b(c3706d, motionLayout, viewArr[0]);
            return;
        }
        if (i15 == 1) {
            for (int i16 : motionLayout.getConstraintSetIds()) {
                if (i16 != i14) {
                    C3714c c3714cM15840n = motionLayout.m15840n(i16);
                    for (View view : viewArr) {
                        C3714c.a aVarM16100x = c3714cM15840n.m16100x(view.getId());
                        C3714c.a aVar = this.f20621g;
                        if (aVar != null) {
                            aVar.m16106d(aVarM16100x);
                            aVarM16100x.f20835g.putAll(this.f20621g.f20835g);
                        }
                    }
                }
            }
        }
        C3714c c3714c2 = new C3714c();
        c3714c2.m16091o(c3714c);
        for (View view2 : viewArr) {
            C3714c.a aVarM16100x2 = c3714c2.m16100x(view2.getId());
            C3714c.a aVar2 = this.f20621g;
            if (aVar2 != null) {
                aVar2.m16106d(aVarM16100x2);
                aVarM16100x2.f20835g.putAll(this.f20621g.f20835g);
            }
        }
        motionLayout.m15829G(i14, c3714c2);
        motionLayout.m15829G(C3711R.id.view_transition, c3714c);
        motionLayout.setState(C3711R.id.view_transition, -1, -1);
        C3703a.b bVar = new C3703a.b(-1, motionLayout.f20467d, C3711R.id.view_transition, i14);
        for (View view3 : viewArr) {
            m16004m(bVar, view3);
        }
        motionLayout.setTransition(bVar);
        motionLayout.m15823A(new Runnable() { // from class: y2.p
            @Override // java.lang.Runnable
            public final void run() {
                C3705c.m15992a(this.f348837d, viewArr);
            }
        });
    }

    /* renamed from: d */
    public boolean m15995d(View view) {
        int i14 = this.f20632r;
        boolean z14 = i14 == -1 || view.getTag(i14) != null;
        int i15 = this.f20633s;
        return z14 && (i15 == -1 || view.getTag(i15) == null);
    }

    /* renamed from: e */
    public int m15996e() {
        return this.f20615a;
    }

    /* renamed from: f */
    public Interpolator m15997f(Context context) {
        int i14 = this.f20626l;
        if (i14 == -2) {
            return AnimationUtils.loadInterpolator(context, this.f20628n);
        }
        if (i14 == -1) {
            return new a(this, C63575c.m197967c(this.f20627m));
        }
        if (i14 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i14 == 1) {
            return new AccelerateInterpolator();
        }
        if (i14 == 2) {
            return new DecelerateInterpolator();
        }
        if (i14 == 4) {
            return new BounceInterpolator();
        }
        if (i14 == 5) {
            return new OvershootInterpolator();
        }
        if (i14 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    /* renamed from: g */
    public int m15998g() {
        return this.f20634t;
    }

    /* renamed from: h */
    public int m15999h() {
        return this.f20635u;
    }

    /* renamed from: i */
    public int m16000i() {
        return this.f20616b;
    }

    /* renamed from: j */
    public boolean m16001j(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.f20624j == -1 && this.f20625k == null) || !m15995d(view)) {
            return false;
        }
        if (view.getId() == this.f20624j) {
            return true;
        }
        return this.f20625k != null && (view.getLayoutParams() instanceof ConstraintLayout.C3708b) && (str = ((ConstraintLayout.C3708b) view.getLayoutParams()).f20708c0) != null && str.matches(this.f20625k);
    }

    /* renamed from: k */
    public final void m16002k(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C3711R.styleable.ViewTransition);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i14 = 0; i14 < indexCount; i14++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i14);
            if (index == C3711R.styleable.ViewTransition_android_id) {
                this.f20615a = typedArrayObtainStyledAttributes.getResourceId(index, this.f20615a);
            } else if (index == C3711R.styleable.ViewTransition_motionTarget) {
                if (MotionLayout.f20427Q0) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f20624j);
                    this.f20624j = resourceId;
                    if (resourceId == -1) {
                        this.f20625k = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.f20625k = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.f20624j = typedArrayObtainStyledAttributes.getResourceId(index, this.f20624j);
                }
            } else if (index == C3711R.styleable.ViewTransition_onStateTransition) {
                this.f20616b = typedArrayObtainStyledAttributes.getInt(index, this.f20616b);
            } else if (index == C3711R.styleable.ViewTransition_transitionDisable) {
                this.f20617c = typedArrayObtainStyledAttributes.getBoolean(index, this.f20617c);
            } else if (index == C3711R.styleable.ViewTransition_pathMotionArc) {
                this.f20618d = typedArrayObtainStyledAttributes.getInt(index, this.f20618d);
            } else if (index == C3711R.styleable.ViewTransition_duration) {
                this.f20622h = typedArrayObtainStyledAttributes.getInt(index, this.f20622h);
            } else if (index == C3711R.styleable.ViewTransition_upDuration) {
                this.f20623i = typedArrayObtainStyledAttributes.getInt(index, this.f20623i);
            } else if (index == C3711R.styleable.ViewTransition_viewTransitionMode) {
                this.f20619e = typedArrayObtainStyledAttributes.getInt(index, this.f20619e);
            } else if (index == C3711R.styleable.ViewTransition_motionInterpolator) {
                int i15 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i15 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.f20628n = resourceId2;
                    if (resourceId2 != -1) {
                        this.f20626l = -2;
                    }
                } else if (i15 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f20627m = string;
                    if (string == null || string.indexOf(AgentHeaderCreator.AGENT_DIVIDER) <= 0) {
                        this.f20626l = -1;
                    } else {
                        this.f20628n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f20626l = -2;
                    }
                } else {
                    this.f20626l = typedArrayObtainStyledAttributes.getInteger(index, this.f20626l);
                }
            } else if (index == C3711R.styleable.ViewTransition_setsTag) {
                this.f20630p = typedArrayObtainStyledAttributes.getResourceId(index, this.f20630p);
            } else if (index == C3711R.styleable.ViewTransition_clearsTag) {
                this.f20631q = typedArrayObtainStyledAttributes.getResourceId(index, this.f20631q);
            } else if (index == C3711R.styleable.ViewTransition_ifTagSet) {
                this.f20632r = typedArrayObtainStyledAttributes.getResourceId(index, this.f20632r);
            } else if (index == C3711R.styleable.ViewTransition_ifTagNotSet) {
                this.f20633s = typedArrayObtainStyledAttributes.getResourceId(index, this.f20633s);
            } else if (index == C3711R.styleable.ViewTransition_SharedValueId) {
                this.f20635u = typedArrayObtainStyledAttributes.getResourceId(index, this.f20635u);
            } else if (index == C3711R.styleable.ViewTransition_SharedValue) {
                this.f20634t = typedArrayObtainStyledAttributes.getInteger(index, this.f20634t);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: l */
    public boolean m16003l(int i14) {
        int i15 = this.f20616b;
        return i15 == 1 ? i14 == 0 : i15 == 2 ? i14 == 1 : i15 == 3 && i14 == 0;
    }

    /* renamed from: m */
    public final void m16004m(C3703a.b bVar, View view) {
        int i14 = this.f20622h;
        if (i14 != -1) {
            bVar.m15950C(i14);
        }
        bVar.m15952E(this.f20618d);
        bVar.m15951D(this.f20626l, this.f20627m, this.f20628n);
        int id4 = view.getId();
        C84674g c84674g = this.f20620f;
        if (c84674g != null) {
            ArrayList<AbstractC84671d> arrayListM266553c = c84674g.m266553c(-1);
            C84674g c84674g2 = new C84674g();
            Iterator<AbstractC84671d> it = arrayListM266553c.iterator();
            while (it.hasNext()) {
                c84674g2.m266552b(it.next().clone().m266476g(id4));
            }
            bVar.m15953r(c84674g2);
        }
    }

    public String toString() {
        return "ViewTransition(" + C84668a.m266464b(this.f20629o, this.f20615a) + ")";
    }
}
