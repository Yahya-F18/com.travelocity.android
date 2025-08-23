package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bumptech.glide.request.SingleRequest;
import ee0.AbstractC24619j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import te0.AbstractC72482a;
import te0.C72483b;
import te0.C72488g;
import te0.C72490i;
import te0.InterfaceC72485d;
import te0.InterfaceC72486e;
import te0.InterfaceC72487f;
import ue0.InterfaceC75551h;
import we0.C79349a;
import xe0.C82581e;
import xe0.C82587k;
import xe0.C82588l;

/* compiled from: RequestBuilder.java */
/* renamed from: com.bumptech.glide.i */
/* loaded from: classes17.dex */
public class C8788i<TranscodeType> extends AbstractC72482a<C8788i<TranscodeType>> implements Cloneable {

    /* renamed from: R */
    public static final C72488g f44025R = new C72488g().m226567h(AbstractC24619j.f87838c).m226552W(EnumC8785g.LOW).m226564f0(true);

    /* renamed from: D */
    public final Context f44026D;

    /* renamed from: E */
    public final ComponentCallbacks2C8789j f44027E;

    /* renamed from: F */
    public final Class<TranscodeType> f44028F;

    /* renamed from: G */
    public final ComponentCallbacks2C8780b f44029G;

    /* renamed from: H */
    public final C8782d f44030H;

    /* renamed from: I */
    @NonNull
    public AbstractC8790k<?, ? super TranscodeType> f44031I;

    /* renamed from: J */
    public Object f44032J;

    /* renamed from: K */
    public List<InterfaceC72487f<TranscodeType>> f44033K;

    /* renamed from: L */
    public C8788i<TranscodeType> f44034L;

    /* renamed from: M */
    public C8788i<TranscodeType> f44035M;

    /* renamed from: N */
    public Float f44036N;

    /* renamed from: O */
    public boolean f44037O = true;

    /* renamed from: P */
    public boolean f44038P;

    /* renamed from: Q */
    public boolean f44039Q;

    /* compiled from: RequestBuilder.java */
    /* renamed from: com.bumptech.glide.i$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f44040a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f44041b;

        static {
            int[] iArr = new int[EnumC8785g.values().length];
            f44041b = iArr;
            try {
                iArr[EnumC8785g.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44041b[EnumC8785g.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44041b[EnumC8785g.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44041b[EnumC8785g.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f44040a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44040a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44040a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f44040a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f44040a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f44040a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f44040a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f44040a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @SuppressLint({"CheckResult"})
    public C8788i(@NonNull ComponentCallbacks2C8780b componentCallbacks2C8780b, ComponentCallbacks2C8789j componentCallbacks2C8789j, Class<TranscodeType> cls, Context context) {
        this.f44029G = componentCallbacks2C8780b;
        this.f44027E = componentCallbacks2C8789j;
        this.f44028F = cls;
        this.f44026D = context;
        this.f44031I = componentCallbacks2C8789j.m35224o(cls);
        this.f44030H = componentCallbacks2C8780b.m35169i();
        m35213v0(componentCallbacks2C8789j.m35222m());
        mo35203a(componentCallbacks2C8789j.m35223n());
    }

    /* renamed from: A0 */
    public final boolean m35195A0(AbstractC72482a<?> abstractC72482a, InterfaceC72485d interfaceC72485d) {
        return !abstractC72482a.m226536F() && interfaceC72485d.mo35459g();
    }

    @NonNull
    /* renamed from: B0 */
    public C8788i<TranscodeType> m35196B0(InterfaceC72487f<TranscodeType> interfaceC72487f) {
        if (m226535E()) {
            return clone().m35196B0(interfaceC72487f);
        }
        this.f44033K = null;
        return m35205n0(interfaceC72487f);
    }

    @NonNull
    /* renamed from: C0 */
    public C8788i<TranscodeType> m35197C0(Drawable drawable) {
        return m35201G0(drawable).mo35203a(C72488g.m226604o0(AbstractC24619j.f87837b));
    }

    @NonNull
    /* renamed from: D0 */
    public C8788i<TranscodeType> m35198D0(Integer num) {
        return m35207p0(m35201G0(num));
    }

    @NonNull
    /* renamed from: E0 */
    public C8788i<TranscodeType> m35199E0(Object obj) {
        return m35201G0(obj);
    }

    @NonNull
    /* renamed from: F0 */
    public C8788i<TranscodeType> m35200F0(String str) {
        return m35201G0(str);
    }

    @NonNull
    /* renamed from: G0 */
    public final C8788i<TranscodeType> m35201G0(Object obj) {
        if (m226535E()) {
            return clone().m35201G0(obj);
        }
        this.f44032J = obj;
        this.f44038P = true;
        return m226557b0();
    }

    /* renamed from: H0 */
    public final InterfaceC72485d m35202H0(Object obj, InterfaceC75551h<TranscodeType> interfaceC75551h, InterfaceC72487f<TranscodeType> interfaceC72487f, AbstractC72482a<?> abstractC72482a, InterfaceC72486e interfaceC72486e, AbstractC8790k<?, ? super TranscodeType> abstractC8790k, EnumC8785g enumC8785g, int i14, int i15, Executor executor) {
        Context context = this.f44026D;
        C8782d c8782d = this.f44030H;
        return SingleRequest.m35449z(context, c8782d, obj, this.f44032J, this.f44028F, abstractC72482a, i14, i15, enumC8785g, interfaceC75551h, interfaceC72487f, this.f44033K, interfaceC72486e, c8782d.m35183f(), abstractC8790k.m35238c(), executor);
    }

    @Override // te0.AbstractC72482a
    public boolean equals(Object obj) {
        if (obj instanceof C8788i) {
            C8788i c8788i = (C8788i) obj;
            if (super.equals(c8788i) && Objects.equals(this.f44028F, c8788i.f44028F) && this.f44031I.equals(c8788i.f44031I) && Objects.equals(this.f44032J, c8788i.f44032J) && Objects.equals(this.f44033K, c8788i.f44033K) && Objects.equals(this.f44034L, c8788i.f44034L) && Objects.equals(this.f44035M, c8788i.f44035M) && Objects.equals(this.f44036N, c8788i.f44036N) && this.f44037O == c8788i.f44037O && this.f44038P == c8788i.f44038P) {
                return true;
            }
        }
        return false;
    }

    @Override // te0.AbstractC72482a
    public int hashCode() {
        return C82588l.m260892o(this.f44038P, C82588l.m260892o(this.f44037O, C82588l.m260891n(this.f44036N, C82588l.m260891n(this.f44035M, C82588l.m260891n(this.f44034L, C82588l.m260891n(this.f44033K, C82588l.m260891n(this.f44032J, C82588l.m260891n(this.f44031I, C82588l.m260891n(this.f44028F, super.hashCode())))))))));
    }

    @NonNull
    /* renamed from: n0 */
    public C8788i<TranscodeType> m35205n0(InterfaceC72487f<TranscodeType> interfaceC72487f) {
        if (m226535E()) {
            return clone().m35205n0(interfaceC72487f);
        }
        if (interfaceC72487f != null) {
            if (this.f44033K == null) {
                this.f44033K = new ArrayList();
            }
            this.f44033K.add(interfaceC72487f);
        }
        return m226557b0();
    }

    @Override // te0.AbstractC72482a
    @NonNull
    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public C8788i<TranscodeType> mo35203a(@NonNull AbstractC72482a<?> abstractC72482a) {
        C82587k.m260876d(abstractC72482a);
        return (C8788i) super.mo35203a(abstractC72482a);
    }

    /* renamed from: p0 */
    public final C8788i<TranscodeType> m35207p0(C8788i<TranscodeType> c8788i) {
        return c8788i.m226566g0(this.f44026D.getTheme()).m226561d0(C79349a.m250104c(this.f44026D));
    }

    /* renamed from: q0 */
    public final InterfaceC72485d m35208q0(InterfaceC75551h<TranscodeType> interfaceC75551h, InterfaceC72487f<TranscodeType> interfaceC72487f, AbstractC72482a<?> abstractC72482a, Executor executor) {
        return m35209r0(new Object(), interfaceC75551h, interfaceC72487f, null, this.f44031I, abstractC72482a.m226587w(), abstractC72482a.m226584t(), abstractC72482a.m226583r(), abstractC72482a, executor);
    }

    /* renamed from: r0 */
    public final InterfaceC72485d m35209r0(Object obj, InterfaceC75551h<TranscodeType> interfaceC75551h, InterfaceC72487f<TranscodeType> interfaceC72487f, InterfaceC72486e interfaceC72486e, AbstractC8790k<?, ? super TranscodeType> abstractC8790k, EnumC8785g enumC8785g, int i14, int i15, AbstractC72482a<?> abstractC72482a, Executor executor) {
        C72483b c72483b;
        if (this.f44035M != null) {
            c72483b = new C72483b(obj, interfaceC72486e);
            interfaceC72486e = c72483b;
        } else {
            c72483b = null;
        }
        InterfaceC72485d interfaceC72485dM35210s0 = m35210s0(obj, interfaceC75551h, interfaceC72487f, interfaceC72486e, abstractC8790k, enumC8785g, i14, i15, abstractC72482a, executor);
        if (c72483b == null) {
            return interfaceC72485dM35210s0;
        }
        int iM226584t = this.f44035M.m226584t();
        int iM226583r = this.f44035M.m226583r();
        if (C82588l.m260896s(i14, i15) && !this.f44035M.m226543N()) {
            iM226584t = abstractC72482a.m226584t();
            iM226583r = abstractC72482a.m226583r();
        }
        int i16 = iM226583r;
        C8788i<TranscodeType> c8788i = this.f44035M;
        C72483b c72483b2 = c72483b;
        c72483b2.m226600p(interfaceC72485dM35210s0, c8788i.m35209r0(obj, interfaceC75551h, interfaceC72487f, c72483b2, c8788i.f44031I, c8788i.m226587w(), iM226584t, i16, this.f44035M, executor));
        return c72483b2;
    }

    /* renamed from: s0 */
    public final InterfaceC72485d m35210s0(Object obj, InterfaceC75551h<TranscodeType> interfaceC75551h, InterfaceC72487f<TranscodeType> interfaceC72487f, InterfaceC72486e interfaceC72486e, AbstractC8790k<?, ? super TranscodeType> abstractC8790k, EnumC8785g enumC8785g, int i14, int i15, AbstractC72482a<?> abstractC72482a, Executor executor) {
        C8788i<TranscodeType> c8788i = this.f44034L;
        if (c8788i == null) {
            if (this.f44036N == null) {
                return m35202H0(obj, interfaceC75551h, interfaceC72487f, abstractC72482a, interfaceC72486e, abstractC8790k, enumC8785g, i14, i15, executor);
            }
            C72490i c72490i = new C72490i(obj, interfaceC72486e);
            c72490i.m226609o(m35202H0(obj, interfaceC75551h, interfaceC72487f, abstractC72482a, c72490i, abstractC8790k, enumC8785g, i14, i15, executor), m35202H0(obj, interfaceC75551h, interfaceC72487f, abstractC72482a.mo35204f().m226563e0(this.f44036N.floatValue()), c72490i, abstractC8790k, m35212u0(enumC8785g), i14, i15, executor));
            return c72490i;
        }
        if (this.f44039Q) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        AbstractC8790k<?, ? super TranscodeType> abstractC8790k2 = c8788i.f44037O ? abstractC8790k : c8788i.f44031I;
        EnumC8785g enumC8785gM226587w = c8788i.m226537G() ? this.f44034L.m226587w() : m35212u0(enumC8785g);
        int iM226584t = this.f44034L.m226584t();
        int iM226583r = this.f44034L.m226583r();
        if (C82588l.m260896s(i14, i15) && !this.f44034L.m226543N()) {
            iM226584t = abstractC72482a.m226584t();
            iM226583r = abstractC72482a.m226583r();
        }
        C72490i c72490i2 = new C72490i(obj, interfaceC72486e);
        InterfaceC72485d interfaceC72485dM35202H0 = m35202H0(obj, interfaceC75551h, interfaceC72487f, abstractC72482a, c72490i2, abstractC8790k, enumC8785g, i14, i15, executor);
        this.f44039Q = true;
        C8788i c8788i2 = (C8788i<TranscodeType>) this.f44034L;
        InterfaceC72485d interfaceC72485dM35209r0 = c8788i2.m35209r0(obj, interfaceC75551h, interfaceC72487f, c72490i2, abstractC8790k2, enumC8785gM226587w, iM226584t, iM226583r, c8788i2, executor);
        this.f44039Q = false;
        c72490i2.m226609o(interfaceC72485dM35202H0, interfaceC72485dM35209r0);
        return c72490i2;
    }

    @Override // te0.AbstractC72482a
    /* renamed from: t0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C8788i<TranscodeType> mo35204f() {
        C8788i<TranscodeType> c8788i = (C8788i) super.mo35204f();
        c8788i.f44031I = c8788i.f44031I.clone();
        if (c8788i.f44033K != null) {
            c8788i.f44033K = new ArrayList(c8788i.f44033K);
        }
        C8788i<TranscodeType> c8788i2 = c8788i.f44034L;
        if (c8788i2 != null) {
            c8788i.f44034L = c8788i2.clone();
        }
        C8788i<TranscodeType> c8788i3 = c8788i.f44035M;
        if (c8788i3 != null) {
            c8788i.f44035M = c8788i3.clone();
        }
        return c8788i;
    }

    @NonNull
    /* renamed from: u0 */
    public final EnumC8785g m35212u0(@NonNull EnumC8785g enumC8785g) {
        int i14 = a.f44041b[enumC8785g.ordinal()];
        if (i14 == 1) {
            return EnumC8785g.NORMAL;
        }
        if (i14 == 2) {
            return EnumC8785g.HIGH;
        }
        if (i14 == 3 || i14 == 4) {
            return EnumC8785g.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + m226587w());
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: v0 */
    public final void m35213v0(List<InterfaceC72487f<Object>> list) {
        Iterator<InterfaceC72487f<Object>> it = list.iterator();
        while (it.hasNext()) {
            m35205n0((InterfaceC72487f) it.next());
        }
    }

    @NonNull
    /* renamed from: w0 */
    public <Y extends InterfaceC75551h<TranscodeType>> Y m35214w0(@NonNull Y y14) {
        return (Y) m35215x0(y14, null, C82581e.m260859b());
    }

    @NonNull
    /* renamed from: x0 */
    public <Y extends InterfaceC75551h<TranscodeType>> Y m35215x0(@NonNull Y y14, InterfaceC72487f<TranscodeType> interfaceC72487f, Executor executor) {
        return (Y) m35216y0(y14, interfaceC72487f, this, executor);
    }

    /* renamed from: y0 */
    public final <Y extends InterfaceC75551h<TranscodeType>> Y m35216y0(@NonNull Y y14, InterfaceC72487f<TranscodeType> interfaceC72487f, AbstractC72482a<?> abstractC72482a, Executor executor) {
        C82587k.m260876d(y14);
        if (!this.f44038P) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        InterfaceC72485d interfaceC72485dM35208q0 = m35208q0(y14, interfaceC72487f, abstractC72482a, executor);
        InterfaceC72485d interfaceC72485dMo236758a = y14.mo236758a();
        if (interfaceC72485dM35208q0.mo35460h(interfaceC72485dMo236758a) && !m35195A0(abstractC72482a, interfaceC72485dMo236758a)) {
            if (!((InterfaceC72485d) C82587k.m260876d(interfaceC72485dMo236758a)).isRunning()) {
                interfaceC72485dMo236758a.mo35463k();
            }
            return y14;
        }
        this.f44027E.m35221l(y14);
        y14.mo236761g(interfaceC72485dM35208q0);
        this.f44027E.m35233x(y14, interfaceC72485dM35208q0);
        return y14;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    @androidx.annotation.NonNull
    /* renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ue0.AbstractC75552i<android.widget.ImageView, TranscodeType> m35217z0(@androidx.annotation.NonNull android.widget.ImageView r4) {
        /*
            r3 = this;
            xe0.C82588l.m260878a()
            xe0.C82587k.m260876d(r4)
            boolean r0 = r3.m226542M()
            if (r0 != 0) goto L4c
            boolean r0 = r3.m226540K()
            if (r0 == 0) goto L4c
            android.widget.ImageView$ScaleType r0 = r4.getScaleType()
            if (r0 == 0) goto L4c
            int[] r0 = com.bumptech.glide.C8788i.a.f44040a
            android.widget.ImageView$ScaleType r1 = r4.getScaleType()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L43;
                case 2: goto L3a;
                case 3: goto L31;
                case 4: goto L31;
                case 5: goto L31;
                case 6: goto L28;
                default: goto L27;
            }
        L27:
            goto L4c
        L28:
            te0.a r0 = r3.mo35204f()
            te0.a r0 = r0.m226546Q()
            goto L4d
        L31:
            te0.a r0 = r3.mo35204f()
            te0.a r0 = r0.m226547R()
            goto L4d
        L3a:
            te0.a r0 = r3.mo35204f()
            te0.a r0 = r0.m226546Q()
            goto L4d
        L43:
            te0.a r0 = r3.mo35204f()
            te0.a r0 = r0.m226545P()
            goto L4d
        L4c:
            r0 = r3
        L4d:
            com.bumptech.glide.d r1 = r3.f44030H
            java.lang.Class<TranscodeType> r2 = r3.f44028F
            ue0.i r4 = r1.m35178a(r4, r2)
            r1 = 0
            java.util.concurrent.Executor r2 = xe0.C82581e.m260859b()
            ue0.h r3 = r3.m35216y0(r4, r1, r0, r2)
            ue0.i r3 = (ue0.AbstractC75552i) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.C8788i.m35217z0(android.widget.ImageView):ue0.i");
    }
}
