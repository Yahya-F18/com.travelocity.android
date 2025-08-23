package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C3711R;
import androidx.constraintlayout.widget.C3714c;
import androidx.constraintlayout.widget.C3717f;
import com.expedia.p125lx.common.MapConstants;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p561r2.C63575c;
import p762y2.C84668a;
import p762y2.C84674g;

/* compiled from: MotionScene.java */
/* renamed from: androidx.constraintlayout.motion.widget.a */
/* loaded from: classes.dex */
public class C3703a {

    /* renamed from: a */
    public final MotionLayout f20537a;

    /* renamed from: n */
    public MotionEvent f20550n;

    /* renamed from: q */
    public MotionLayout.InterfaceC3698f f20553q;

    /* renamed from: r */
    public boolean f20554r;

    /* renamed from: s */
    public final C3706d f20555s;

    /* renamed from: t */
    public float f20556t;

    /* renamed from: u */
    public float f20557u;

    /* renamed from: b */
    public C3717f f20538b = null;

    /* renamed from: c */
    public b f20539c = null;

    /* renamed from: d */
    public boolean f20540d = false;

    /* renamed from: e */
    public ArrayList<b> f20541e = new ArrayList<>();

    /* renamed from: f */
    public b f20542f = null;

    /* renamed from: g */
    public ArrayList<b> f20543g = new ArrayList<>();

    /* renamed from: h */
    public SparseArray<C3714c> f20544h = new SparseArray<>();

    /* renamed from: i */
    public HashMap<String, Integer> f20545i = new HashMap<>();

    /* renamed from: j */
    public SparseIntArray f20546j = new SparseIntArray();

    /* renamed from: k */
    public boolean f20547k = false;

    /* renamed from: l */
    public int f20548l = 400;

    /* renamed from: m */
    public int f20549m = 0;

    /* renamed from: o */
    public boolean f20551o = false;

    /* renamed from: p */
    public boolean f20552p = false;

    /* compiled from: MotionScene.java */
    /* renamed from: androidx.constraintlayout.motion.widget.a$a */
    public class a implements Interpolator {

        /* renamed from: a */
        public final /* synthetic */ C63575c f20558a;

        public a(C3703a c3703a, C63575c c63575c) {
            this.f20558a = c63575c;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f14) {
            return (float) this.f20558a.mo197968a(f14);
        }
    }

    public C3703a(Context context, MotionLayout motionLayout, int i14) throws XmlPullParserException, Resources.NotFoundException, IOException {
        this.f20537a = motionLayout;
        this.f20555s = new C3706d(motionLayout);
        m15892G(context, i14);
        this.f20544h.put(C3711R.id.motion_base, new C3714c());
        this.f20545i.put("motion_base", Integer.valueOf(C3711R.id.motion_base));
    }

    /* renamed from: W */
    public static String m15880W(String str) {
        if (str == null) {
            return "";
        }
        int iIndexOf = str.indexOf(47);
        return iIndexOf < 0 ? str : str.substring(iIndexOf + 1);
    }

    /* renamed from: A */
    public float m15886A() {
        b bVar = this.f20539c;
        if (bVar == null || bVar.f20570l == null) {
            return 0.0f;
        }
        return this.f20539c.f20570l.m15979o();
    }

    /* renamed from: B */
    public int m15887B() {
        b bVar = this.f20539c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f20562d;
    }

    /* renamed from: C */
    public b m15888C(int i14) {
        Iterator<b> it = this.f20541e.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next.f20559a == i14) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: D */
    public List<b> m15889D(int i14) {
        int iM15926v = m15926v(i14);
        ArrayList arrayList = new ArrayList();
        Iterator<b> it = this.f20541e.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next.f20562d == iM15926v || next.f20561c == iM15926v) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* renamed from: E */
    public final boolean m15890E(int i14) {
        int i15 = this.f20546j.get(i14);
        int size = this.f20546j.size();
        while (i15 > 0) {
            if (i15 == i14) {
                return true;
            }
            int i16 = size - 1;
            if (size < 0) {
                return true;
            }
            i15 = this.f20546j.get(i15);
            size = i16;
        }
        return false;
    }

    /* renamed from: F */
    public final boolean m15891F() {
        return this.f20553q != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a4  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m15892G(android.content.Context r9, int r10) throws org.xmlpull.v1.XmlPullParserException, android.content.res.Resources.NotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.C3703a.m15892G(android.content.Context, int):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m15893H(android.content.Context r14, org.xmlpull.v1.XmlPullParser r15) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.C3703a.m15893H(android.content.Context, org.xmlpull.v1.XmlPullParser):int");
    }

    /* renamed from: I */
    public final int m15894I(Context context, int i14) throws XmlPullParserException, Resources.NotFoundException, IOException {
        XmlResourceParser xml = context.getResources().getXml(i14);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return m15893H(context, xml);
                }
            }
            return -1;
        } catch (IOException e14) {
            e14.printStackTrace();
            return -1;
        } catch (XmlPullParserException e15) {
            e15.printStackTrace();
            return -1;
        }
    }

    /* renamed from: J */
    public final void m15895J(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, Resources.NotFoundException, IOException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C3711R.styleable.include);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i14 = 0; i14 < indexCount; i14++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i14);
            if (index == C3711R.styleable.include_constraintSet) {
                m15894I(context, typedArrayObtainStyledAttributes.getResourceId(index, -1));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: K */
    public final void m15896K(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C3711R.styleable.MotionScene);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i14 = 0; i14 < indexCount; i14++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i14);
            if (index == C3711R.styleable.MotionScene_defaultDuration) {
                int i15 = typedArrayObtainStyledAttributes.getInt(index, this.f20548l);
                this.f20548l = i15;
                if (i15 < 8) {
                    this.f20548l = 8;
                }
            } else if (index == C3711R.styleable.MotionScene_layoutDuringTransition) {
                this.f20549m = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: L */
    public void m15897L(float f14, float f15) {
        b bVar = this.f20539c;
        if (bVar == null || bVar.f20570l == null) {
            return;
        }
        this.f20539c.f20570l.m15985u(f14, f15);
    }

    /* renamed from: M */
    public void m15898M(float f14, float f15) {
        b bVar = this.f20539c;
        if (bVar == null || bVar.f20570l == null) {
            return;
        }
        this.f20539c.f20570l.m15986v(f14, f15);
    }

    /* renamed from: N */
    public void m15899N(MotionEvent motionEvent, int i14, MotionLayout motionLayout) {
        MotionLayout.InterfaceC3698f interfaceC3698f;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.f20553q == null) {
            this.f20553q = this.f20537a.m15845s();
        }
        this.f20553q.mo15866b(motionEvent);
        if (i14 != -1) {
            int action = motionEvent.getAction();
            boolean z14 = false;
            if (action == 0) {
                this.f20556t = motionEvent.getRawX();
                this.f20557u = motionEvent.getRawY();
                this.f20550n = motionEvent;
                this.f20551o = false;
                if (this.f20539c.f20570l != null) {
                    RectF rectFM15970f = this.f20539c.f20570l.m15970f(this.f20537a, rectF);
                    if (rectFM15970f != null && !rectFM15970f.contains(this.f20550n.getX(), this.f20550n.getY())) {
                        this.f20550n = null;
                        this.f20551o = true;
                        return;
                    }
                    RectF rectFM15980p = this.f20539c.f20570l.m15980p(this.f20537a, rectF);
                    if (rectFM15980p == null || rectFM15980p.contains(this.f20550n.getX(), this.f20550n.getY())) {
                        this.f20552p = false;
                    } else {
                        this.f20552p = true;
                    }
                    this.f20539c.f20570l.m15987w(this.f20556t, this.f20557u);
                    return;
                }
                return;
            }
            if (action == 2 && !this.f20551o) {
                float rawY = motionEvent.getRawY() - this.f20557u;
                float rawX = motionEvent.getRawX() - this.f20556t;
                if ((rawX == MapConstants.DEFAULT_COORDINATE && rawY == MapConstants.DEFAULT_COORDINATE) || (motionEvent2 = this.f20550n) == null) {
                    return;
                }
                b bVarM15912h = m15912h(i14, rawX, rawY, motionEvent2);
                if (bVarM15912h != null) {
                    motionLayout.setTransition(bVarM15912h);
                    RectF rectFM15980p2 = this.f20539c.f20570l.m15980p(this.f20537a, rectF);
                    if (rectFM15980p2 != null && !rectFM15980p2.contains(this.f20550n.getX(), this.f20550n.getY())) {
                        z14 = true;
                    }
                    this.f20552p = z14;
                    this.f20539c.f20570l.m15989y(this.f20556t, this.f20557u);
                }
            }
        }
        if (this.f20551o) {
            return;
        }
        b bVar = this.f20539c;
        if (bVar != null && bVar.f20570l != null && !this.f20552p) {
            this.f20539c.f20570l.m15983s(motionEvent, this.f20553q, i14, this);
        }
        this.f20556t = motionEvent.getRawX();
        this.f20557u = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (interfaceC3698f = this.f20553q) == null) {
            return;
        }
        interfaceC3698f.mo15865a();
        this.f20553q = null;
        int i15 = motionLayout.f20472i;
        if (i15 != -1) {
            m15911g(motionLayout, i15);
        }
    }

    /* renamed from: O */
    public final void m15900O(int i14, MotionLayout motionLayout) {
        C3714c c3714c = this.f20544h.get(i14);
        c3714c.f20824c = c3714c.f20823b;
        int i15 = this.f20546j.get(i14);
        if (i15 > 0) {
            m15900O(i15, motionLayout);
            C3714c c3714c2 = this.f20544h.get(i15);
            if (c3714c2 == null) {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + C84668a.m266464b(this.f20537a.getContext(), i15));
                return;
            }
            c3714c.f20824c += AgentHeaderCreator.AGENT_DIVIDER + c3714c2.f20824c;
            c3714c.m16078H(c3714c2);
        } else {
            c3714c.f20824c += "  layout";
            c3714c.m16077G(motionLayout);
        }
        c3714c.m16085h(c3714c);
    }

    /* renamed from: P */
    public void m15901P(MotionLayout motionLayout) {
        for (int i14 = 0; i14 < this.f20544h.size(); i14++) {
            int iKeyAt = this.f20544h.keyAt(i14);
            if (m15890E(iKeyAt)) {
                Log.e("MotionScene", "Cannot be derived from yourself");
                return;
            }
            m15900O(iKeyAt, motionLayout);
        }
    }

    /* renamed from: Q */
    public void m15902Q(int i14, C3714c c3714c) {
        this.f20544h.put(i14, c3714c);
    }

    /* renamed from: R */
    public void m15903R(int i14) {
        b bVar = this.f20539c;
        if (bVar != null) {
            bVar.m15950C(i14);
        } else {
            this.f20548l = i14;
        }
    }

    /* renamed from: S */
    public void m15904S(boolean z14) {
        this.f20554r = z14;
        b bVar = this.f20539c;
        if (bVar == null || bVar.f20570l == null) {
            return;
        }
        this.f20539c.f20570l.m15988x(this.f20554r);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0096  */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m15905T(int r7, int r8) {
        /*
            r6 = this;
            androidx.constraintlayout.widget.f r0 = r6.f20538b
            r1 = -1
            if (r0 == 0) goto L18
            int r0 = r0.m16128c(r7, r1, r1)
            if (r0 == r1) goto Lc
            goto Ld
        Lc:
            r0 = r7
        Ld:
            androidx.constraintlayout.widget.f r2 = r6.f20538b
            int r2 = r2.m16128c(r8, r1, r1)
            if (r2 == r1) goto L16
            goto L1a
        L16:
            r2 = r8
            goto L1a
        L18:
            r0 = r7
            goto L16
        L1a:
            androidx.constraintlayout.motion.widget.a$b r3 = r6.f20539c
            if (r3 == 0) goto L2d
            int r3 = androidx.constraintlayout.motion.widget.C3703a.b.m15931a(r3)
            if (r3 != r8) goto L2d
            androidx.constraintlayout.motion.widget.a$b r3 = r6.f20539c
            int r3 = androidx.constraintlayout.motion.widget.C3703a.b.m15933c(r3)
            if (r3 != r7) goto L2d
            goto L6c
        L2d:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.a$b> r3 = r6.f20541e
            java.util.Iterator r3 = r3.iterator()
        L33:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L6d
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.a$b r4 = (androidx.constraintlayout.motion.widget.C3703a.b) r4
            int r5 = androidx.constraintlayout.motion.widget.C3703a.b.m15931a(r4)
            if (r5 != r2) goto L4b
            int r5 = androidx.constraintlayout.motion.widget.C3703a.b.m15933c(r4)
            if (r5 == r0) goto L57
        L4b:
            int r5 = androidx.constraintlayout.motion.widget.C3703a.b.m15931a(r4)
            if (r5 != r8) goto L33
            int r5 = androidx.constraintlayout.motion.widget.C3703a.b.m15933c(r4)
            if (r5 != r7) goto L33
        L57:
            r6.f20539c = r4
            if (r4 == 0) goto L6c
            androidx.constraintlayout.motion.widget.b r7 = androidx.constraintlayout.motion.widget.C3703a.b.m15941k(r4)
            if (r7 == 0) goto L6c
            androidx.constraintlayout.motion.widget.a$b r7 = r6.f20539c
            androidx.constraintlayout.motion.widget.b r7 = androidx.constraintlayout.motion.widget.C3703a.b.m15941k(r7)
            boolean r6 = r6.f20554r
            r7.m15988x(r6)
        L6c:
            return
        L6d:
            androidx.constraintlayout.motion.widget.a$b r7 = r6.f20542f
            java.util.ArrayList<androidx.constraintlayout.motion.widget.a$b> r3 = r6.f20543g
            java.util.Iterator r3 = r3.iterator()
        L75:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L89
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.a$b r4 = (androidx.constraintlayout.motion.widget.C3703a.b) r4
            int r5 = androidx.constraintlayout.motion.widget.C3703a.b.m15931a(r4)
            if (r5 != r8) goto L75
            r7 = r4
            goto L75
        L89:
            androidx.constraintlayout.motion.widget.a$b r8 = new androidx.constraintlayout.motion.widget.a$b
            r8.<init>(r6, r7)
            androidx.constraintlayout.motion.widget.C3703a.b.m15934d(r8, r0)
            androidx.constraintlayout.motion.widget.C3703a.b.m15932b(r8, r2)
            if (r0 == r1) goto L9b
            java.util.ArrayList<androidx.constraintlayout.motion.widget.a$b> r7 = r6.f20541e
            r7.add(r8)
        L9b:
            r6.f20539c = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.C3703a.m15905T(int, int):void");
    }

    /* renamed from: U */
    public void m15906U(b bVar) {
        this.f20539c = bVar;
        if (bVar == null || bVar.f20570l == null) {
            return;
        }
        this.f20539c.f20570l.m15988x(this.f20554r);
    }

    /* renamed from: V */
    public void m15907V() {
        b bVar = this.f20539c;
        if (bVar == null || bVar.f20570l == null) {
            return;
        }
        this.f20539c.f20570l.m15990z();
    }

    /* renamed from: X */
    public boolean m15908X() {
        Iterator<b> it = this.f20541e.iterator();
        while (it.hasNext()) {
            if (it.next().f20570l != null) {
                return true;
            }
        }
        b bVar = this.f20539c;
        return (bVar == null || bVar.f20570l == null) ? false : true;
    }

    /* renamed from: Y */
    public void m15909Y(int i14, View... viewArr) {
        this.f20555s.m16017h(i14, viewArr);
    }

    /* renamed from: f */
    public void m15910f(MotionLayout motionLayout, int i14) {
        Iterator<b> it = this.f20541e.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next.f20571m.size() > 0) {
                Iterator it4 = next.f20571m.iterator();
                while (it4.hasNext()) {
                    ((b.a) it4.next()).m15964c(motionLayout);
                }
            }
        }
        Iterator<b> it5 = this.f20543g.iterator();
        while (it5.hasNext()) {
            b next2 = it5.next();
            if (next2.f20571m.size() > 0) {
                Iterator it6 = next2.f20571m.iterator();
                while (it6.hasNext()) {
                    ((b.a) it6.next()).m15964c(motionLayout);
                }
            }
        }
        Iterator<b> it7 = this.f20541e.iterator();
        while (it7.hasNext()) {
            b next3 = it7.next();
            if (next3.f20571m.size() > 0) {
                Iterator it8 = next3.f20571m.iterator();
                while (it8.hasNext()) {
                    ((b.a) it8.next()).m15962a(motionLayout, i14, next3);
                }
            }
        }
        Iterator<b> it9 = this.f20543g.iterator();
        while (it9.hasNext()) {
            b next4 = it9.next();
            if (next4.f20571m.size() > 0) {
                Iterator it10 = next4.f20571m.iterator();
                while (it10.hasNext()) {
                    ((b.a) it10.next()).m15962a(motionLayout, i14, next4);
                }
            }
        }
    }

    /* renamed from: g */
    public boolean m15911g(MotionLayout motionLayout, int i14) {
        b bVar;
        if (m15891F() || this.f20540d) {
            return false;
        }
        Iterator<b> it = this.f20541e.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next.f20572n != 0 && ((bVar = this.f20539c) != next || !bVar.m15949B(2))) {
                if (i14 == next.f20562d && (next.f20572n == 4 || next.f20572n == 2)) {
                    MotionLayout.EnumC3702j enumC3702j = MotionLayout.EnumC3702j.FINISHED;
                    motionLayout.setState(enumC3702j);
                    motionLayout.setTransition(next);
                    if (next.f20572n == 4) {
                        motionLayout.m15852z();
                        motionLayout.setState(MotionLayout.EnumC3702j.SETUP);
                        motionLayout.setState(MotionLayout.EnumC3702j.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.m15834h(true);
                        motionLayout.setState(MotionLayout.EnumC3702j.SETUP);
                        motionLayout.setState(MotionLayout.EnumC3702j.MOVING);
                        motionLayout.setState(enumC3702j);
                        motionLayout.m15846t();
                    }
                    return true;
                }
                if (i14 == next.f20561c && (next.f20572n == 3 || next.f20572n == 1)) {
                    MotionLayout.EnumC3702j enumC3702j2 = MotionLayout.EnumC3702j.FINISHED;
                    motionLayout.setState(enumC3702j2);
                    motionLayout.setTransition(next);
                    if (next.f20572n == 3) {
                        motionLayout.m15824B();
                        motionLayout.setState(MotionLayout.EnumC3702j.SETUP);
                        motionLayout.setState(MotionLayout.EnumC3702j.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.m15834h(true);
                        motionLayout.setState(MotionLayout.EnumC3702j.SETUP);
                        motionLayout.setState(MotionLayout.EnumC3702j.MOVING);
                        motionLayout.setState(enumC3702j2);
                        motionLayout.m15846t();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: h */
    public b m15912h(int i14, float f14, float f15, MotionEvent motionEvent) {
        if (i14 == -1) {
            return this.f20539c;
        }
        List<b> listM15889D = m15889D(i14);
        RectF rectF = new RectF();
        float f16 = 0.0f;
        b bVar = null;
        for (b bVar2 : listM15889D) {
            if (!bVar2.f20573o && bVar2.f20570l != null) {
                bVar2.f20570l.m15988x(this.f20554r);
                RectF rectFM15980p = bVar2.f20570l.m15980p(this.f20537a, rectF);
                if (rectFM15980p == null || motionEvent == null || rectFM15980p.contains(motionEvent.getX(), motionEvent.getY())) {
                    RectF rectFM15970f = bVar2.f20570l.m15970f(this.f20537a, rectF);
                    if (rectFM15970f == null || motionEvent == null || rectFM15970f.contains(motionEvent.getX(), motionEvent.getY())) {
                        float fM15965a = bVar2.f20570l.m15965a(f14, f15);
                        if (bVar2.f20570l.f20599l && motionEvent != null) {
                            fM15965a = ((float) (Math.atan2(f15 + r10, f14 + r9) - Math.atan2(motionEvent.getX() - bVar2.f20570l.f20596i, motionEvent.getY() - bVar2.f20570l.f20597j))) * 10.0f;
                        }
                        float f17 = fM15965a * (bVar2.f20561c == i14 ? -1.0f : 1.1f);
                        if (f17 > f16) {
                            bVar = bVar2;
                            f16 = f17;
                        }
                    }
                }
            }
        }
        return bVar;
    }

    /* renamed from: i */
    public int m15913i() {
        b bVar = this.f20539c;
        if (bVar == null || bVar.f20570l == null) {
            return 0;
        }
        return this.f20539c.f20570l.m15968d();
    }

    /* renamed from: j */
    public C3714c m15914j(int i14) {
        return m15915k(i14, -1, -1);
    }

    /* renamed from: k */
    public C3714c m15915k(int i14, int i15, int i16) {
        int iM16128c;
        if (this.f20547k) {
            System.out.println("id " + i14);
            System.out.println("size " + this.f20544h.size());
        }
        C3717f c3717f = this.f20538b;
        if (c3717f != null && (iM16128c = c3717f.m16128c(i14, i15, i16)) != -1) {
            i14 = iM16128c;
        }
        if (this.f20544h.get(i14) != null) {
            return this.f20544h.get(i14);
        }
        Log.e("MotionScene", "Warning could not find ConstraintSet id/" + C84668a.m266464b(this.f20537a.getContext(), i14) + " In MotionScene");
        SparseArray<C3714c> sparseArray = this.f20544h;
        return sparseArray.get(sparseArray.keyAt(0));
    }

    /* renamed from: l */
    public int[] m15916l() {
        int size = this.f20544h.size();
        int[] iArr = new int[size];
        for (int i14 = 0; i14 < size; i14++) {
            iArr[i14] = this.f20544h.keyAt(i14);
        }
        return iArr;
    }

    /* renamed from: m */
    public ArrayList<b> m15917m() {
        return this.f20541e;
    }

    /* renamed from: n */
    public int m15918n() {
        b bVar = this.f20539c;
        return bVar != null ? bVar.f20566h : this.f20548l;
    }

    /* renamed from: o */
    public int m15919o() {
        b bVar = this.f20539c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f20561c;
    }

    /* renamed from: p */
    public final int m15920p(Context context, String str) {
        int identifier;
        if (str.contains(AgentHeaderCreator.AGENT_DIVIDER)) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
            if (this.f20547k) {
                System.out.println("id getMap res = " + identifier);
            }
        } else {
            identifier = -1;
        }
        if (identifier == -1) {
            if (str.length() > 1) {
                return Integer.parseInt(str.substring(1));
            }
            Log.e("MotionScene", "error in parsing id");
        }
        return identifier;
    }

    /* renamed from: q */
    public Interpolator m15921q() {
        int i14 = this.f20539c.f20563e;
        if (i14 == -2) {
            return AnimationUtils.loadInterpolator(this.f20537a.getContext(), this.f20539c.f20565g);
        }
        if (i14 == -1) {
            return new a(this, C63575c.m197967c(this.f20539c.f20564f));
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

    /* renamed from: r */
    public float m15922r() {
        b bVar = this.f20539c;
        if (bVar == null || bVar.f20570l == null) {
            return 0.0f;
        }
        return this.f20539c.f20570l.m15971g();
    }

    /* renamed from: s */
    public float m15923s() {
        b bVar = this.f20539c;
        if (bVar == null || bVar.f20570l == null) {
            return 0.0f;
        }
        return this.f20539c.f20570l.m15972h();
    }

    /* renamed from: t */
    public boolean m15924t() {
        b bVar = this.f20539c;
        if (bVar == null || bVar.f20570l == null) {
            return false;
        }
        return this.f20539c.f20570l.m15973i();
    }

    /* renamed from: u */
    public float m15925u(float f14, float f15) {
        b bVar = this.f20539c;
        if (bVar == null || bVar.f20570l == null) {
            return 0.0f;
        }
        return this.f20539c.f20570l.m15974j(f14, f15);
    }

    /* renamed from: v */
    public final int m15926v(int i14) {
        int iM16128c;
        C3717f c3717f = this.f20538b;
        return (c3717f == null || (iM16128c = c3717f.m16128c(i14, -1, -1)) == -1) ? i14 : iM16128c;
    }

    /* renamed from: w */
    public int m15927w() {
        b bVar = this.f20539c;
        if (bVar == null || bVar.f20570l == null) {
            return 0;
        }
        return this.f20539c.f20570l.m15975k();
    }

    /* renamed from: x */
    public float m15928x() {
        b bVar = this.f20539c;
        if (bVar == null || bVar.f20570l == null) {
            return 0.0f;
        }
        return this.f20539c.f20570l.m15976l();
    }

    /* renamed from: y */
    public float m15929y() {
        b bVar = this.f20539c;
        if (bVar == null || bVar.f20570l == null) {
            return 0.0f;
        }
        return this.f20539c.f20570l.m15977m();
    }

    /* renamed from: z */
    public float m15930z() {
        b bVar = this.f20539c;
        if (bVar == null || bVar.f20570l == null) {
            return 0.0f;
        }
        return this.f20539c.f20570l.m15978n();
    }

    /* compiled from: MotionScene.java */
    /* renamed from: androidx.constraintlayout.motion.widget.a$b */
    public static class b {

        /* renamed from: a */
        public int f20559a;

        /* renamed from: b */
        public boolean f20560b;

        /* renamed from: c */
        public int f20561c;

        /* renamed from: d */
        public int f20562d;

        /* renamed from: e */
        public int f20563e;

        /* renamed from: f */
        public String f20564f;

        /* renamed from: g */
        public int f20565g;

        /* renamed from: h */
        public int f20566h;

        /* renamed from: i */
        public float f20567i;

        /* renamed from: j */
        public final C3703a f20568j;

        /* renamed from: k */
        public ArrayList<C84674g> f20569k;

        /* renamed from: l */
        public C3704b f20570l;

        /* renamed from: m */
        public ArrayList<a> f20571m;

        /* renamed from: n */
        public int f20572n;

        /* renamed from: o */
        public boolean f20573o;

        /* renamed from: p */
        public int f20574p;

        /* renamed from: q */
        public int f20575q;

        /* renamed from: r */
        public int f20576r;

        /* compiled from: MotionScene.java */
        /* renamed from: androidx.constraintlayout.motion.widget.a$b$a */
        public static class a implements View.OnClickListener {

            /* renamed from: d */
            public final b f20577d;

            /* renamed from: e */
            public int f20578e;

            /* renamed from: f */
            public int f20579f;

            public a(Context context, b bVar, XmlPullParser xmlPullParser) {
                this.f20578e = -1;
                this.f20579f = 17;
                this.f20577d = bVar;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C3711R.styleable.OnClick);
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i14 = 0; i14 < indexCount; i14++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i14);
                    if (index == C3711R.styleable.OnClick_targetId) {
                        this.f20578e = typedArrayObtainStyledAttributes.getResourceId(index, this.f20578e);
                    } else if (index == C3711R.styleable.OnClick_clickAction) {
                        this.f20579f = typedArrayObtainStyledAttributes.getInt(index, this.f20579f);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v4, types: [android.view.View] */
            /* renamed from: a */
            public void m15962a(MotionLayout motionLayout, int i14, b bVar) {
                int i15 = this.f20578e;
                MotionLayout motionLayoutFindViewById = motionLayout;
                if (i15 != -1) {
                    motionLayoutFindViewById = motionLayout.findViewById(i15);
                }
                if (motionLayoutFindViewById == null) {
                    Log.e("MotionScene", "OnClick could not find id " + this.f20578e);
                    return;
                }
                int i16 = bVar.f20562d;
                int i17 = bVar.f20561c;
                if (i16 == -1) {
                    motionLayoutFindViewById.setOnClickListener(this);
                    return;
                }
                int i18 = this.f20579f;
                boolean z14 = false;
                boolean z15 = ((i18 & 1) != 0 && i14 == i16) | ((i18 & 1) != 0 && i14 == i16) | ((i18 & 256) != 0 && i14 == i16) | ((i18 & 16) != 0 && i14 == i17);
                if ((i18 & 4096) != 0 && i14 == i17) {
                    z14 = true;
                }
                if (z15 || z14) {
                    motionLayoutFindViewById.setOnClickListener(this);
                }
            }

            /* renamed from: b */
            public boolean m15963b(b bVar, MotionLayout motionLayout) {
                b bVar2 = this.f20577d;
                if (bVar2 == bVar) {
                    return true;
                }
                int i14 = bVar2.f20561c;
                int i15 = this.f20577d.f20562d;
                if (i15 == -1) {
                    return motionLayout.f20472i != i14;
                }
                int i16 = motionLayout.f20472i;
                return i16 == i15 || i16 == i14;
            }

            /* renamed from: c */
            public void m15964c(MotionLayout motionLayout) {
                int i14 = this.f20578e;
                if (i14 == -1) {
                    return;
                }
                View viewFindViewById = motionLayout.findViewById(i14);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(null);
                    return;
                }
                Log.e("MotionScene", " (*)  could not find id " + this.f20578e);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MotionLayout motionLayout = this.f20577d.f20568j.f20537a;
                if (motionLayout.m15844r()) {
                    if (this.f20577d.f20562d == -1) {
                        int currentState = motionLayout.getCurrentState();
                        if (currentState == -1) {
                            motionLayout.m15825C(this.f20577d.f20561c);
                            return;
                        }
                        b bVar = new b(this.f20577d.f20568j, this.f20577d);
                        bVar.f20562d = currentState;
                        bVar.f20561c = this.f20577d.f20561c;
                        motionLayout.setTransition(bVar);
                        motionLayout.m15852z();
                        return;
                    }
                    b bVar2 = this.f20577d.f20568j.f20539c;
                    int i14 = this.f20579f;
                    boolean z14 = false;
                    boolean z15 = ((i14 & 1) == 0 && (i14 & 256) == 0) ? false : true;
                    boolean z16 = ((i14 & 16) == 0 && (i14 & 4096) == 0) ? false : true;
                    if (z15 && z16) {
                        b bVar3 = this.f20577d.f20568j.f20539c;
                        b bVar4 = this.f20577d;
                        if (bVar3 != bVar4) {
                            motionLayout.setTransition(bVar4);
                        }
                        if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                            z16 = false;
                            z14 = z15;
                        }
                    } else {
                        z14 = z15;
                    }
                    if (m15963b(bVar2, motionLayout)) {
                        if (z14 && (this.f20579f & 1) != 0) {
                            motionLayout.setTransition(this.f20577d);
                            motionLayout.m15852z();
                            return;
                        }
                        if (z16 && (this.f20579f & 16) != 0) {
                            motionLayout.setTransition(this.f20577d);
                            motionLayout.m15824B();
                        } else if (z14 && (this.f20579f & 256) != 0) {
                            motionLayout.setTransition(this.f20577d);
                            motionLayout.setProgress(1.0f);
                        } else {
                            if (!z16 || (this.f20579f & 4096) == 0) {
                                return;
                            }
                            motionLayout.setTransition(this.f20577d);
                            motionLayout.setProgress(0.0f);
                        }
                    }
                }
            }
        }

        public b(C3703a c3703a, b bVar) {
            this.f20559a = -1;
            this.f20560b = false;
            this.f20561c = -1;
            this.f20562d = -1;
            this.f20563e = 0;
            this.f20564f = null;
            this.f20565g = -1;
            this.f20566h = 400;
            this.f20567i = 0.0f;
            this.f20569k = new ArrayList<>();
            this.f20570l = null;
            this.f20571m = new ArrayList<>();
            this.f20572n = 0;
            this.f20573o = false;
            this.f20574p = -1;
            this.f20575q = 0;
            this.f20576r = 0;
            this.f20568j = c3703a;
            this.f20566h = c3703a.f20548l;
            if (bVar != null) {
                this.f20574p = bVar.f20574p;
                this.f20563e = bVar.f20563e;
                this.f20564f = bVar.f20564f;
                this.f20565g = bVar.f20565g;
                this.f20566h = bVar.f20566h;
                this.f20569k = bVar.f20569k;
                this.f20567i = bVar.f20567i;
                this.f20575q = bVar.f20575q;
            }
        }

        /* renamed from: A */
        public boolean m15948A() {
            return !this.f20573o;
        }

        /* renamed from: B */
        public boolean m15949B(int i14) {
            return (this.f20576r & i14) != 0;
        }

        /* renamed from: C */
        public void m15950C(int i14) {
            this.f20566h = Math.max(i14, 8);
        }

        /* renamed from: D */
        public void m15951D(int i14, String str, int i15) {
            this.f20563e = i14;
            this.f20564f = str;
            this.f20565g = i15;
        }

        /* renamed from: E */
        public void m15952E(int i14) {
            this.f20574p = i14;
        }

        /* renamed from: r */
        public void m15953r(C84674g c84674g) {
            this.f20569k.add(c84674g);
        }

        /* renamed from: s */
        public void m15954s(Context context, XmlPullParser xmlPullParser) {
            this.f20571m.add(new a(context, this, xmlPullParser));
        }

        /* renamed from: t */
        public final void m15955t(C3703a c3703a, Context context, TypedArray typedArray) throws Resources.NotFoundException {
            int indexCount = typedArray.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArray.getIndex(i14);
                if (index == C3711R.styleable.Transition_constraintSetEnd) {
                    this.f20561c = typedArray.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f20561c);
                    if ("layout".equals(resourceTypeName)) {
                        C3714c c3714c = new C3714c();
                        c3714c.m16101y(context, this.f20561c);
                        c3703a.f20544h.append(this.f20561c, c3714c);
                    } else if ("xml".equals(resourceTypeName)) {
                        this.f20561c = c3703a.m15894I(context, this.f20561c);
                    }
                } else if (index == C3711R.styleable.Transition_constraintSetStart) {
                    this.f20562d = typedArray.getResourceId(index, this.f20562d);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(this.f20562d);
                    if ("layout".equals(resourceTypeName2)) {
                        C3714c c3714c2 = new C3714c();
                        c3714c2.m16101y(context, this.f20562d);
                        c3703a.f20544h.append(this.f20562d, c3714c2);
                    } else if ("xml".equals(resourceTypeName2)) {
                        this.f20562d = c3703a.m15894I(context, this.f20562d);
                    }
                } else if (index == C3711R.styleable.Transition_motionInterpolator) {
                    int i15 = typedArray.peekValue(index).type;
                    if (i15 == 1) {
                        int resourceId = typedArray.getResourceId(index, -1);
                        this.f20565g = resourceId;
                        if (resourceId != -1) {
                            this.f20563e = -2;
                        }
                    } else if (i15 == 3) {
                        String string = typedArray.getString(index);
                        this.f20564f = string;
                        if (string != null) {
                            if (string.indexOf(AgentHeaderCreator.AGENT_DIVIDER) > 0) {
                                this.f20565g = typedArray.getResourceId(index, -1);
                                this.f20563e = -2;
                            } else {
                                this.f20563e = -1;
                            }
                        }
                    } else {
                        this.f20563e = typedArray.getInteger(index, this.f20563e);
                    }
                } else if (index == C3711R.styleable.Transition_duration) {
                    int i16 = typedArray.getInt(index, this.f20566h);
                    this.f20566h = i16;
                    if (i16 < 8) {
                        this.f20566h = 8;
                    }
                } else if (index == C3711R.styleable.Transition_staggered) {
                    this.f20567i = typedArray.getFloat(index, this.f20567i);
                } else if (index == C3711R.styleable.Transition_autoTransition) {
                    this.f20572n = typedArray.getInteger(index, this.f20572n);
                } else if (index == C3711R.styleable.Transition_android_id) {
                    this.f20559a = typedArray.getResourceId(index, this.f20559a);
                } else if (index == C3711R.styleable.Transition_transitionDisable) {
                    this.f20573o = typedArray.getBoolean(index, this.f20573o);
                } else if (index == C3711R.styleable.Transition_pathMotionArc) {
                    this.f20574p = typedArray.getInteger(index, -1);
                } else if (index == C3711R.styleable.Transition_layoutDuringTransition) {
                    this.f20575q = typedArray.getInteger(index, 0);
                } else if (index == C3711R.styleable.Transition_transitionFlags) {
                    this.f20576r = typedArray.getInteger(index, 0);
                }
            }
            if (this.f20562d == -1) {
                this.f20560b = true;
            }
        }

        /* renamed from: u */
        public final void m15956u(C3703a c3703a, Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3711R.styleable.Transition);
            m15955t(c3703a, context, typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* renamed from: v */
        public int m15957v() {
            return this.f20572n;
        }

        /* renamed from: w */
        public int m15958w() {
            return this.f20561c;
        }

        /* renamed from: x */
        public int m15959x() {
            return this.f20575q;
        }

        /* renamed from: y */
        public int m15960y() {
            return this.f20562d;
        }

        /* renamed from: z */
        public C3704b m15961z() {
            return this.f20570l;
        }

        public b(int i14, C3703a c3703a, int i15, int i16) {
            this.f20559a = -1;
            this.f20560b = false;
            this.f20561c = -1;
            this.f20562d = -1;
            this.f20563e = 0;
            this.f20564f = null;
            this.f20565g = -1;
            this.f20566h = 400;
            this.f20567i = 0.0f;
            this.f20569k = new ArrayList<>();
            this.f20570l = null;
            this.f20571m = new ArrayList<>();
            this.f20572n = 0;
            this.f20573o = false;
            this.f20574p = -1;
            this.f20575q = 0;
            this.f20576r = 0;
            this.f20559a = i14;
            this.f20568j = c3703a;
            this.f20562d = i15;
            this.f20561c = i16;
            this.f20566h = c3703a.f20548l;
            this.f20575q = c3703a.f20549m;
        }

        public b(C3703a c3703a, Context context, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
            this.f20559a = -1;
            this.f20560b = false;
            this.f20561c = -1;
            this.f20562d = -1;
            this.f20563e = 0;
            this.f20564f = null;
            this.f20565g = -1;
            this.f20566h = 400;
            this.f20567i = 0.0f;
            this.f20569k = new ArrayList<>();
            this.f20570l = null;
            this.f20571m = new ArrayList<>();
            this.f20572n = 0;
            this.f20573o = false;
            this.f20574p = -1;
            this.f20575q = 0;
            this.f20576r = 0;
            this.f20566h = c3703a.f20548l;
            this.f20575q = c3703a.f20549m;
            this.f20568j = c3703a;
            m15956u(c3703a, context, Xml.asAttributeSet(xmlPullParser));
        }
    }
}
