package p205ea;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import ba.C6262e;
import ba.InterfaceC6263f;
import com.airbnb.lottie.C8608c;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.LottieDrawable;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.expedia.bookings.data.SuggestionResultType;
import ga.C29177j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p174da.C21389a;
import p174da.C21396h;
import p174da.C21402n;
import p205ea.C24353e;
import p315ia.C33940d;
import p315ia.C33944h;
import p341ja.C36310c;
import p697w9.C79009a;
import p732x9.InterfaceC81830c;
import p732x9.InterfaceC81832e;
import p769y9.AbstractC85093a;
import p769y9.C85096d;
import p769y9.C85100h;
import p769y9.C85108p;

/* compiled from: BaseLayer.java */
/* renamed from: ea.b */
/* loaded from: classes12.dex */
public abstract class AbstractC24350b implements InterfaceC81832e, AbstractC85093a.b, InterfaceC6263f {

    /* renamed from: A */
    public Paint f86514A;

    /* renamed from: B */
    public float f86515B;

    /* renamed from: C */
    public BlurMaskFilter f86516C;

    /* renamed from: a */
    public final Path f86517a = new Path();

    /* renamed from: b */
    public final Matrix f86518b = new Matrix();

    /* renamed from: c */
    public final Matrix f86519c = new Matrix();

    /* renamed from: d */
    public final Paint f86520d = new C79009a(1);

    /* renamed from: e */
    public final Paint f86521e;

    /* renamed from: f */
    public final Paint f86522f;

    /* renamed from: g */
    public final Paint f86523g;

    /* renamed from: h */
    public final Paint f86524h;

    /* renamed from: i */
    public final RectF f86525i;

    /* renamed from: j */
    public final RectF f86526j;

    /* renamed from: k */
    public final RectF f86527k;

    /* renamed from: l */
    public final RectF f86528l;

    /* renamed from: m */
    public final RectF f86529m;

    /* renamed from: n */
    public final String f86530n;

    /* renamed from: o */
    public final Matrix f86531o;

    /* renamed from: p */
    public final LottieDrawable f86532p;

    /* renamed from: q */
    public final C24353e f86533q;

    /* renamed from: r */
    public C85100h f86534r;

    /* renamed from: s */
    public C85096d f86535s;

    /* renamed from: t */
    public AbstractC24350b f86536t;

    /* renamed from: u */
    public AbstractC24350b f86537u;

    /* renamed from: v */
    public List<AbstractC24350b> f86538v;

    /* renamed from: w */
    public final List<AbstractC85093a<?, ?>> f86539w;

    /* renamed from: x */
    public final C85108p f86540x;

    /* renamed from: y */
    public boolean f86541y;

    /* renamed from: z */
    public boolean f86542z;

    /* compiled from: BaseLayer.java */
    /* renamed from: ea.b$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f86543a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f86544b;

        static {
            int[] iArr = new int[C21396h.a.values().length];
            f86544b = iArr;
            try {
                iArr[C21396h.a.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86544b[C21396h.a.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86544b[C21396h.a.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86544b[C21396h.a.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[C24353e.a.values().length];
            f86543a = iArr2;
            try {
                iArr2[C24353e.a.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86543a[C24353e.a.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86543a[C24353e.a.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f86543a[C24353e.a.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f86543a[C24353e.a.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f86543a[C24353e.a.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f86543a[C24353e.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public AbstractC24350b(LottieDrawable lottieDrawable, C24353e c24353e) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f86521e = new C79009a(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f86522f = new C79009a(1, mode2);
        C79009a c79009a = new C79009a(1);
        this.f86523g = c79009a;
        this.f86524h = new C79009a(PorterDuff.Mode.CLEAR);
        this.f86525i = new RectF();
        this.f86526j = new RectF();
        this.f86527k = new RectF();
        this.f86528l = new RectF();
        this.f86529m = new RectF();
        this.f86531o = new Matrix();
        this.f86539w = new ArrayList();
        this.f86541y = true;
        this.f86515B = 0.0f;
        this.f86532p = lottieDrawable;
        this.f86533q = c24353e;
        this.f86530n = c24353e.m72000i() + "#draw";
        if (c24353e.m71999h() == C24353e.b.INVERT) {
            c79009a.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            c79009a.setXfermode(new PorterDuffXfermode(mode));
        }
        C85108p c85108pM32156b = c24353e.m72014w().m32156b();
        this.f86540x = c85108pM32156b;
        c85108pM32156b.m267601b(this);
        if (c24353e.m71998g() != null && !c24353e.m71998g().isEmpty()) {
            C85100h c85100h = new C85100h(c24353e.m71998g());
            this.f86534r = c85100h;
            Iterator<AbstractC85093a<C21402n, Path>> it = c85100h.m267582a().iterator();
            while (it.hasNext()) {
                it.next().m267545a(this);
            }
            for (AbstractC85093a<Integer, Integer> abstractC85093a : this.f86534r.m267584c()) {
                m71973i(abstractC85093a);
                abstractC85093a.m267545a(this);
            }
        }
        m71969M();
    }

    /* renamed from: u */
    public static AbstractC24350b m71956u(C24351c c24351c, C24353e c24353e, LottieDrawable lottieDrawable, C8619h c8619h) {
        switch (a.f86543a[c24353e.m71997f().ordinal()]) {
            case 1:
                return new C24355g(lottieDrawable, c24353e, c24351c, c8619h);
            case 2:
                return new C24351c(lottieDrawable, c24353e, c8619h.m34861o(c24353e.m72004m()), c8619h);
            case 3:
                return new C24356h(lottieDrawable, c24353e);
            case 4:
                return new C24352d(lottieDrawable, c24353e);
            case 5:
                return new C24354f(lottieDrawable, c24353e);
            case 6:
                return new C24357i(lottieDrawable, c24353e);
            default:
                C33940d.m100966c("Unknown layer type " + c24353e.m71997f());
                return null;
        }
    }

    /* renamed from: A */
    public boolean m71957A() {
        return this.f86536t != null;
    }

    /* renamed from: B */
    public final void m71958B(RectF rectF, Matrix matrix) {
        this.f86527k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (m71989z()) {
            int size = this.f86534r.m267583b().size();
            for (int i14 = 0; i14 < size; i14++) {
                C21396h c21396h = this.f86534r.m267583b().get(i14);
                Path pathMo267552h = this.f86534r.m267582a().get(i14).mo267552h();
                if (pathMo267552h != null) {
                    this.f86517a.set(pathMo267552h);
                    this.f86517a.transform(matrix);
                    int i15 = a.f86544b[c21396h.m62809a().ordinal()];
                    if (i15 == 1 || i15 == 2) {
                        return;
                    }
                    if ((i15 == 3 || i15 == 4) && c21396h.m62812d()) {
                        return;
                    }
                    this.f86517a.computeBounds(this.f86529m, false);
                    if (i14 == 0) {
                        this.f86527k.set(this.f86529m);
                    } else {
                        RectF rectF2 = this.f86527k;
                        rectF2.set(Math.min(rectF2.left, this.f86529m.left), Math.min(this.f86527k.top, this.f86529m.top), Math.max(this.f86527k.right, this.f86529m.right), Math.max(this.f86527k.bottom, this.f86529m.bottom));
                    }
                }
            }
            if (rectF.intersect(this.f86527k)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* renamed from: C */
    public final void m71959C(RectF rectF, Matrix matrix) {
        if (m71957A() && this.f86533q.m71999h() != C24353e.b.INVERT) {
            this.f86528l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f86536t.mo71970c(this.f86528l, matrix, true);
            if (rectF.intersect(this.f86528l)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* renamed from: D */
    public final void m71960D() {
        this.f86532p.invalidateSelf();
    }

    /* renamed from: E */
    public final void m71961E(float f14) {
        this.f86532p.m34769G().m34860n().m34886a(this.f86533q.m72000i(), f14);
    }

    /* renamed from: F */
    public void m71962F(AbstractC85093a<?, ?> abstractC85093a) {
        this.f86539w.remove(abstractC85093a);
    }

    /* renamed from: H */
    public void m71964H(AbstractC24350b abstractC24350b) {
        this.f86536t = abstractC24350b;
    }

    /* renamed from: I */
    public void mo71965I(boolean z14) {
        if (z14 && this.f86514A == null) {
            this.f86514A = new C79009a();
        }
        this.f86542z = z14;
    }

    /* renamed from: J */
    public void m71966J(AbstractC24350b abstractC24350b) {
        this.f86537u = abstractC24350b;
    }

    /* renamed from: K */
    public void mo71967K(float f14) {
        this.f86540x.m267609j(f14);
        if (this.f86534r != null) {
            for (int i14 = 0; i14 < this.f86534r.m267582a().size(); i14++) {
                this.f86534r.m267582a().get(i14).mo267557m(f14);
            }
        }
        C85096d c85096d = this.f86535s;
        if (c85096d != null) {
            c85096d.mo267557m(f14);
        }
        AbstractC24350b abstractC24350b = this.f86536t;
        if (abstractC24350b != null) {
            abstractC24350b.mo71967K(f14);
        }
        for (int i15 = 0; i15 < this.f86539w.size(); i15++) {
            this.f86539w.get(i15).mo267557m(f14);
        }
    }

    /* renamed from: L */
    public final void m71968L(boolean z14) {
        if (z14 != this.f86541y) {
            this.f86541y = z14;
            m71960D();
        }
    }

    /* renamed from: M */
    public final void m71969M() {
        if (this.f86533q.m71996e().isEmpty()) {
            m71968L(true);
            return;
        }
        C85096d c85096d = new C85096d(this.f86533q.m71996e());
        this.f86535s = c85096d;
        c85096d.m267556l();
        this.f86535s.m267545a(new AbstractC85093a.b() { // from class: ea.a
            @Override // p769y9.AbstractC85093a.b
            /* renamed from: f */
            public final void mo71954f() {
                AbstractC24350b abstractC24350b = this.f86513a;
                abstractC24350b.m71968L(abstractC24350b.f86535s.m267575p() == 1.0f);
            }
        });
        m71968L(this.f86535s.mo267552h().floatValue() == 1.0f);
        m71973i(this.f86535s);
    }

    @Override // ba.InterfaceC6263f
    /* renamed from: a */
    public <T> void mo27534a(T t14, C36310c<T> c36310c) {
        this.f86540x.m267602c(t14, c36310c);
    }

    @Override // p732x9.InterfaceC81832e
    /* renamed from: c */
    public void mo71970c(RectF rectF, Matrix matrix, boolean z14) {
        this.f86525i.set(0.0f, 0.0f, 0.0f, 0.0f);
        m71982r();
        this.f86531o.set(matrix);
        if (z14) {
            List<AbstractC24350b> list = this.f86538v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f86531o.preConcat(this.f86538v.get(size).f86540x.m267605f());
                }
            } else {
                AbstractC24350b abstractC24350b = this.f86537u;
                if (abstractC24350b != null) {
                    this.f86531o.preConcat(abstractC24350b.f86540x.m267605f());
                }
            }
        }
        this.f86531o.preConcat(this.f86540x.m267605f());
    }

    @Override // p732x9.InterfaceC81832e
    /* renamed from: e */
    public void mo71971e(Canvas canvas, Matrix matrix, int i14) {
        Paint paint;
        Integer numMo267552h;
        C8608c.m34835a(this.f86530n);
        if (!this.f86541y || this.f86533q.m72015x()) {
            C8608c.m34836b(this.f86530n);
            return;
        }
        m71982r();
        C8608c.m34835a("Layer#parentMatrix");
        this.f86518b.reset();
        this.f86518b.set(matrix);
        for (int size = this.f86538v.size() - 1; size >= 0; size--) {
            this.f86518b.preConcat(this.f86538v.get(size).f86540x.m267605f());
        }
        C8608c.m34836b("Layer#parentMatrix");
        AbstractC85093a<?, Integer> abstractC85093aM267607h = this.f86540x.m267607h();
        int iIntValue = (int) ((((i14 / 255.0f) * ((abstractC85093aM267607h == null || (numMo267552h = abstractC85093aM267607h.mo267552h()) == null) ? 100 : numMo267552h.intValue())) / 100.0f) * 255.0f);
        if (!m71957A() && !m71989z()) {
            this.f86518b.preConcat(this.f86540x.m267605f());
            C8608c.m34835a("Layer#drawLayer");
            mo71984t(canvas, this.f86518b, iIntValue);
            C8608c.m34836b("Layer#drawLayer");
            m71961E(C8608c.m34836b(this.f86530n));
            return;
        }
        C8608c.m34835a("Layer#computeBounds");
        mo71970c(this.f86525i, this.f86518b, false);
        m71959C(this.f86525i, matrix);
        this.f86518b.preConcat(this.f86540x.m267605f());
        m71958B(this.f86525i, this.f86518b);
        this.f86526j.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.f86519c);
        if (!this.f86519c.isIdentity()) {
            Matrix matrix2 = this.f86519c;
            matrix2.invert(matrix2);
            this.f86519c.mapRect(this.f86526j);
        }
        if (!this.f86525i.intersect(this.f86526j)) {
            this.f86525i.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        C8608c.m34836b("Layer#computeBounds");
        if (this.f86525i.width() >= 1.0f && this.f86525i.height() >= 1.0f) {
            C8608c.m34835a("Layer#saveLayer");
            this.f86520d.setAlpha(SuggestionResultType.REGION);
            C33944h.m101016m(canvas, this.f86525i, this.f86520d);
            C8608c.m34836b("Layer#saveLayer");
            m71983s(canvas);
            C8608c.m34835a("Layer#drawLayer");
            mo71984t(canvas, this.f86518b, iIntValue);
            C8608c.m34836b("Layer#drawLayer");
            if (m71989z()) {
                m71979o(canvas, this.f86518b);
            }
            if (m71957A()) {
                C8608c.m34835a("Layer#drawMatte");
                C8608c.m34835a("Layer#saveLayer");
                C33944h.m101017n(canvas, this.f86525i, this.f86523g, 19);
                C8608c.m34836b("Layer#saveLayer");
                m71983s(canvas);
                this.f86536t.mo71971e(canvas, matrix, iIntValue);
                C8608c.m34835a("Layer#restoreLayer");
                canvas.restore();
                C8608c.m34836b("Layer#restoreLayer");
                C8608c.m34836b("Layer#drawMatte");
            }
            C8608c.m34835a("Layer#restoreLayer");
            canvas.restore();
            C8608c.m34836b("Layer#restoreLayer");
        }
        if (this.f86542z && (paint = this.f86514A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.f86514A.setColor(-251901);
            this.f86514A.setStrokeWidth(4.0f);
            canvas.drawRect(this.f86525i, this.f86514A);
            this.f86514A.setStyle(Paint.Style.FILL);
            this.f86514A.setColor(1357638635);
            canvas.drawRect(this.f86525i, this.f86514A);
        }
        m71961E(C8608c.m34836b(this.f86530n));
    }

    @Override // p769y9.AbstractC85093a.b
    /* renamed from: f */
    public void mo71954f() {
        m71960D();
    }

    @Override // p732x9.InterfaceC81830c
    public String getName() {
        return this.f86533q.m72000i();
    }

    @Override // ba.InterfaceC6263f
    /* renamed from: h */
    public void mo27535h(C6262e c6262e, int i14, List<C6262e> list, C6262e c6262e2) {
        AbstractC24350b abstractC24350b = this.f86536t;
        if (abstractC24350b != null) {
            C6262e c6262eM27525a = c6262e2.m27525a(abstractC24350b.getName());
            if (c6262e.m27527c(this.f86536t.getName(), i14)) {
                list.add(c6262eM27525a.m27533i(this.f86536t));
            }
            if (c6262e.m27532h(getName(), i14)) {
                this.f86536t.mo71963G(c6262e, c6262e.m27529e(this.f86536t.getName(), i14) + i14, list, c6262eM27525a);
            }
        }
        if (c6262e.m27531g(getName(), i14)) {
            if (!"__container".equals(getName())) {
                c6262e2 = c6262e2.m27525a(getName());
                if (c6262e.m27527c(getName(), i14)) {
                    list.add(c6262e2.m27533i(this));
                }
            }
            if (c6262e.m27532h(getName(), i14)) {
                mo71963G(c6262e, i14 + c6262e.m27529e(getName(), i14), list, c6262e2);
            }
        }
    }

    /* renamed from: i */
    public void m71973i(AbstractC85093a<?, ?> abstractC85093a) {
        if (abstractC85093a == null) {
            return;
        }
        this.f86539w.add(abstractC85093a);
    }

    /* renamed from: j */
    public final void m71974j(Canvas canvas, Matrix matrix, AbstractC85093a<C21402n, Path> abstractC85093a, AbstractC85093a<Integer, Integer> abstractC85093a2) {
        this.f86517a.set(abstractC85093a.mo267552h());
        this.f86517a.transform(matrix);
        this.f86520d.setAlpha((int) (abstractC85093a2.mo267552h().intValue() * 2.55f));
        canvas.drawPath(this.f86517a, this.f86520d);
    }

    /* renamed from: k */
    public final void m71975k(Canvas canvas, Matrix matrix, AbstractC85093a<C21402n, Path> abstractC85093a, AbstractC85093a<Integer, Integer> abstractC85093a2) {
        C33944h.m101016m(canvas, this.f86525i, this.f86521e);
        this.f86517a.set(abstractC85093a.mo267552h());
        this.f86517a.transform(matrix);
        this.f86520d.setAlpha((int) (abstractC85093a2.mo267552h().intValue() * 2.55f));
        canvas.drawPath(this.f86517a, this.f86520d);
        canvas.restore();
    }

    /* renamed from: l */
    public final void m71976l(Canvas canvas, Matrix matrix, AbstractC85093a<C21402n, Path> abstractC85093a, AbstractC85093a<Integer, Integer> abstractC85093a2) {
        C33944h.m101016m(canvas, this.f86525i, this.f86520d);
        canvas.drawRect(this.f86525i, this.f86520d);
        this.f86517a.set(abstractC85093a.mo267552h());
        this.f86517a.transform(matrix);
        this.f86520d.setAlpha((int) (abstractC85093a2.mo267552h().intValue() * 2.55f));
        canvas.drawPath(this.f86517a, this.f86522f);
        canvas.restore();
    }

    /* renamed from: m */
    public final void m71977m(Canvas canvas, Matrix matrix, AbstractC85093a<C21402n, Path> abstractC85093a, AbstractC85093a<Integer, Integer> abstractC85093a2) {
        C33944h.m101016m(canvas, this.f86525i, this.f86521e);
        canvas.drawRect(this.f86525i, this.f86520d);
        this.f86522f.setAlpha((int) (abstractC85093a2.mo267552h().intValue() * 2.55f));
        this.f86517a.set(abstractC85093a.mo267552h());
        this.f86517a.transform(matrix);
        canvas.drawPath(this.f86517a, this.f86522f);
        canvas.restore();
    }

    /* renamed from: n */
    public final void m71978n(Canvas canvas, Matrix matrix, AbstractC85093a<C21402n, Path> abstractC85093a, AbstractC85093a<Integer, Integer> abstractC85093a2) {
        C33944h.m101016m(canvas, this.f86525i, this.f86522f);
        canvas.drawRect(this.f86525i, this.f86520d);
        this.f86522f.setAlpha((int) (abstractC85093a2.mo267552h().intValue() * 2.55f));
        this.f86517a.set(abstractC85093a.mo267552h());
        this.f86517a.transform(matrix);
        canvas.drawPath(this.f86517a, this.f86522f);
        canvas.restore();
    }

    /* renamed from: o */
    public final void m71979o(Canvas canvas, Matrix matrix) {
        C8608c.m34835a("Layer#saveLayer");
        C33944h.m101017n(canvas, this.f86525i, this.f86521e, 19);
        C8608c.m34836b("Layer#saveLayer");
        for (int i14 = 0; i14 < this.f86534r.m267583b().size(); i14++) {
            C21396h c21396h = this.f86534r.m267583b().get(i14);
            AbstractC85093a<C21402n, Path> abstractC85093a = this.f86534r.m267582a().get(i14);
            AbstractC85093a<Integer, Integer> abstractC85093a2 = this.f86534r.m267584c().get(i14);
            int i15 = a.f86544b[c21396h.m62809a().ordinal()];
            if (i15 != 1) {
                if (i15 == 2) {
                    if (i14 == 0) {
                        this.f86520d.setColor(DefaultPolylineConfiguration.color);
                        this.f86520d.setAlpha(SuggestionResultType.REGION);
                        canvas.drawRect(this.f86525i, this.f86520d);
                    }
                    if (c21396h.m62812d()) {
                        m71978n(canvas, matrix, abstractC85093a, abstractC85093a2);
                    } else {
                        m71980p(canvas, matrix, abstractC85093a);
                    }
                } else if (i15 != 3) {
                    if (i15 == 4) {
                        if (c21396h.m62812d()) {
                            m71976l(canvas, matrix, abstractC85093a, abstractC85093a2);
                        } else {
                            m71974j(canvas, matrix, abstractC85093a, abstractC85093a2);
                        }
                    }
                } else if (c21396h.m62812d()) {
                    m71977m(canvas, matrix, abstractC85093a, abstractC85093a2);
                } else {
                    m71975k(canvas, matrix, abstractC85093a, abstractC85093a2);
                }
            } else if (m71981q()) {
                this.f86520d.setAlpha(SuggestionResultType.REGION);
                canvas.drawRect(this.f86525i, this.f86520d);
            }
        }
        C8608c.m34835a("Layer#restoreLayer");
        canvas.restore();
        C8608c.m34836b("Layer#restoreLayer");
    }

    /* renamed from: p */
    public final void m71980p(Canvas canvas, Matrix matrix, AbstractC85093a<C21402n, Path> abstractC85093a) {
        this.f86517a.set(abstractC85093a.mo267552h());
        this.f86517a.transform(matrix);
        canvas.drawPath(this.f86517a, this.f86522f);
    }

    /* renamed from: q */
    public final boolean m71981q() {
        if (this.f86534r.m267582a().isEmpty()) {
            return false;
        }
        for (int i14 = 0; i14 < this.f86534r.m267583b().size(); i14++) {
            if (this.f86534r.m267583b().get(i14).m62809a() != C21396h.a.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: r */
    public final void m71982r() {
        if (this.f86538v != null) {
            return;
        }
        if (this.f86537u == null) {
            this.f86538v = Collections.EMPTY_LIST;
            return;
        }
        this.f86538v = new ArrayList();
        for (AbstractC24350b abstractC24350b = this.f86537u; abstractC24350b != null; abstractC24350b = abstractC24350b.f86537u) {
            this.f86538v.add(abstractC24350b);
        }
    }

    /* renamed from: s */
    public final void m71983s(Canvas canvas) {
        C8608c.m34835a("Layer#clearLayer");
        RectF rectF = this.f86525i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f86524h);
        C8608c.m34836b("Layer#clearLayer");
    }

    /* renamed from: t */
    public abstract void mo71984t(Canvas canvas, Matrix matrix, int i14);

    /* renamed from: v */
    public C21389a mo71985v() {
        return this.f86533q.m71992a();
    }

    /* renamed from: w */
    public BlurMaskFilter m71986w(float f14) {
        if (this.f86515B == f14) {
            return this.f86516C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f14 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.f86516C = blurMaskFilter;
        this.f86515B = f14;
        return blurMaskFilter;
    }

    /* renamed from: x */
    public C29177j mo71987x() {
        return this.f86533q.m71994c();
    }

    /* renamed from: y */
    public C24353e m71988y() {
        return this.f86533q;
    }

    /* renamed from: z */
    public boolean m71989z() {
        C85100h c85100h = this.f86534r;
        return (c85100h == null || c85100h.m267582a().isEmpty()) ? false : true;
    }

    @Override // p732x9.InterfaceC81830c
    /* renamed from: g */
    public void mo71972g(List<InterfaceC81830c> list, List<InterfaceC81830c> list2) {
    }

    /* renamed from: G */
    public void mo71963G(C6262e c6262e, int i14, List<C6262e> list, C6262e c6262e2) {
    }
}
