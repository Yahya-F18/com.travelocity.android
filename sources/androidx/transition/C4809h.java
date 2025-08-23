package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.transition.AbstractC4806e;
import java.util.ArrayList;
import java.util.Iterator;
import p172d8.AbstractC21337d;
import p172d8.AbstractC21340g;
import p172d8.C21342i;
import p172d8.C21343j;

/* compiled from: TransitionSet.java */
/* renamed from: androidx.transition.h */
/* loaded from: classes12.dex */
public class C4809h extends AbstractC4806e {

    /* renamed from: N */
    public int f26523N;

    /* renamed from: L */
    public ArrayList<AbstractC4806e> f26521L = new ArrayList<>();

    /* renamed from: M */
    public boolean f26522M = true;

    /* renamed from: O */
    public boolean f26524O = false;

    /* renamed from: P */
    public int f26525P = 0;

    /* compiled from: TransitionSet.java */
    /* renamed from: androidx.transition.h$a */
    public class a extends C4807f {

        /* renamed from: d */
        public final /* synthetic */ AbstractC4806e f26526d;

        public a(AbstractC4806e abstractC4806e) {
            this.f26526d = abstractC4806e;
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: d */
        public void mo22963d(@NonNull AbstractC4806e abstractC4806e) {
            this.f26526d.mo23000W();
            abstractC4806e.mo22996S(this);
        }
    }

    /* compiled from: TransitionSet.java */
    /* renamed from: androidx.transition.h$b */
    public static class b extends C4807f {

        /* renamed from: d */
        public C4809h f26528d;

        public b(C4809h c4809h) {
            this.f26528d = c4809h;
        }

        @Override // androidx.transition.C4807f, androidx.transition.AbstractC4806e.g
        /* renamed from: b */
        public void mo22974b(@NonNull AbstractC4806e abstractC4806e) {
            C4809h c4809h = this.f26528d;
            if (c4809h.f26524O) {
                return;
            }
            c4809h.m23010d0();
            this.f26528d.f26524O = true;
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: d */
        public void mo22963d(@NonNull AbstractC4806e abstractC4806e) {
            C4809h c4809h = this.f26528d;
            int i14 = c4809h.f26523N - 1;
            c4809h.f26523N = i14;
            if (i14 == 0) {
                c4809h.f26524O = false;
                c4809h.m23019p();
            }
            abstractC4806e.mo22996S(this);
        }
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: Q */
    public void mo22994Q(View view) {
        super.mo22994Q(view);
        int size = this.f26521L.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.f26521L.get(i14).mo22994Q(view);
        }
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: U */
    public void mo22998U(View view) {
        super.mo22998U(view);
        int size = this.f26521L.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.f26521L.get(i14).mo22998U(view);
        }
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: W */
    public void mo23000W() {
        if (this.f26521L.isEmpty()) {
            m23010d0();
            m23019p();
            return;
        }
        m23049r0();
        if (this.f26522M) {
            Iterator<AbstractC4806e> it = this.f26521L.iterator();
            while (it.hasNext()) {
                it.next().mo23000W();
            }
            return;
        }
        for (int i14 = 1; i14 < this.f26521L.size(); i14++) {
            this.f26521L.get(i14 - 1).mo23004a(new a(this.f26521L.get(i14)));
        }
        AbstractC4806e abstractC4806e = this.f26521L.get(0);
        if (abstractC4806e != null) {
            abstractC4806e.mo23000W();
        }
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: Y */
    public void mo23002Y(AbstractC4806e.f fVar) {
        super.mo23002Y(fVar);
        this.f26525P |= 8;
        int size = this.f26521L.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.f26521L.get(i14).mo23002Y(fVar);
        }
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: a0 */
    public void mo23005a0(AbstractC21337d abstractC21337d) {
        super.mo23005a0(abstractC21337d);
        this.f26525P |= 4;
        if (this.f26521L != null) {
            for (int i14 = 0; i14 < this.f26521L.size(); i14++) {
                this.f26521L.get(i14).mo23005a0(abstractC21337d);
            }
        }
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: b0 */
    public void mo23006b0(AbstractC21340g abstractC21340g) {
        super.mo23006b0(abstractC21340g);
        this.f26525P |= 2;
        int size = this.f26521L.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.f26521L.get(i14).mo23006b0(abstractC21340g);
        }
    }

    @Override // androidx.transition.AbstractC4806e
    public void cancel() {
        super.cancel();
        int size = this.f26521L.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.f26521L.get(i14).cancel();
        }
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: e0 */
    public String mo23011e0(String str) {
        String strMo23011e0 = super.mo23011e0(str);
        for (int i14 = 0; i14 < this.f26521L.size(); i14++) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(strMo23011e0);
            sb4.append("\n");
            sb4.append(this.f26521L.get(i14).mo23011e0(str + "  "));
            strMo23011e0 = sb4.toString();
        }
        return strMo23011e0;
    }

    @Override // androidx.transition.AbstractC4806e
    @NonNull
    /* renamed from: f0, reason: merged with bridge method [inline-methods] */
    public C4809h mo23004a(@NonNull AbstractC4806e.g gVar) {
        return (C4809h) super.mo23004a(gVar);
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: g */
    public void mo22945g(@NonNull C21342i c21342i) {
        if (m22988J(c21342i.f73630b)) {
            Iterator<AbstractC4806e> it = this.f26521L.iterator();
            while (it.hasNext()) {
                AbstractC4806e next = it.next();
                if (next.m22988J(c21342i.f73630b)) {
                    next.mo22945g(c21342i);
                    c21342i.f73631c.add(next);
                }
            }
        }
    }

    @Override // androidx.transition.AbstractC4806e
    @NonNull
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public C4809h mo23007c(@NonNull View view) {
        for (int i14 = 0; i14 < this.f26521L.size(); i14++) {
            this.f26521L.get(i14).mo23007c(view);
        }
        return (C4809h) super.mo23007c(view);
    }

    @NonNull
    /* renamed from: h0 */
    public C4809h m23039h0(@NonNull AbstractC4806e abstractC4806e) {
        m23040i0(abstractC4806e);
        long j14 = this.f26485f;
        if (j14 >= 0) {
            abstractC4806e.mo23001X(j14);
        }
        if ((this.f26525P & 1) != 0) {
            abstractC4806e.mo23003Z(m23024v());
        }
        if ((this.f26525P & 2) != 0) {
            m23028z();
            abstractC4806e.mo23006b0(null);
        }
        if ((this.f26525P & 4) != 0) {
            abstractC4806e.mo23005a0(m23027y());
        }
        if ((this.f26525P & 8) != 0) {
            abstractC4806e.mo23002Y(m23023u());
        }
        return this;
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: i */
    public void mo23014i(C21342i c21342i) {
        super.mo23014i(c21342i);
        int size = this.f26521L.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.f26521L.get(i14).mo23014i(c21342i);
        }
    }

    /* renamed from: i0 */
    public final void m23040i0(@NonNull AbstractC4806e abstractC4806e) {
        this.f26521L.add(abstractC4806e);
        abstractC4806e.f26500u = this;
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: j */
    public void mo22947j(@NonNull C21342i c21342i) {
        if (m22988J(c21342i.f73630b)) {
            Iterator<AbstractC4806e> it = this.f26521L.iterator();
            while (it.hasNext()) {
                AbstractC4806e next = it.next();
                if (next.m22988J(c21342i.f73630b)) {
                    next.mo22947j(c21342i);
                    c21342i.f73631c.add(next);
                }
            }
        }
    }

    /* renamed from: j0 */
    public AbstractC4806e m23041j0(int i14) {
        if (i14 < 0 || i14 >= this.f26521L.size()) {
            return null;
        }
        return this.f26521L.get(i14);
    }

    /* renamed from: k0 */
    public int m23042k0() {
        return this.f26521L.size();
    }

    @Override // androidx.transition.AbstractC4806e
    @NonNull
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public C4809h mo22996S(@NonNull AbstractC4806e.g gVar) {
        return (C4809h) super.mo22996S(gVar);
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public AbstractC4806e clone() {
        C4809h c4809h = (C4809h) super.clone();
        c4809h.f26521L = new ArrayList<>();
        int size = this.f26521L.size();
        for (int i14 = 0; i14 < size; i14++) {
            c4809h.m23040i0(this.f26521L.get(i14).clone());
        }
        return c4809h;
    }

    @Override // androidx.transition.AbstractC4806e
    @NonNull
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public C4809h mo22997T(@NonNull View view) {
        for (int i14 = 0; i14 < this.f26521L.size(); i14++) {
            this.f26521L.get(i14).mo22997T(view);
        }
        return (C4809h) super.mo22997T(view);
    }

    @Override // androidx.transition.AbstractC4806e
    @NonNull
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public C4809h mo23001X(long j14) {
        ArrayList<AbstractC4806e> arrayList;
        super.mo23001X(j14);
        if (this.f26485f >= 0 && (arrayList = this.f26521L) != null) {
            int size = arrayList.size();
            for (int i14 = 0; i14 < size; i14++) {
                this.f26521L.get(i14).mo23001X(j14);
            }
        }
        return this;
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: o */
    public void mo23018o(ViewGroup viewGroup, C21343j c21343j, C21343j c21343j2, ArrayList<C21342i> arrayList, ArrayList<C21342i> arrayList2) {
        long jM22981B = m22981B();
        int size = this.f26521L.size();
        for (int i14 = 0; i14 < size; i14++) {
            AbstractC4806e abstractC4806e = this.f26521L.get(i14);
            if (jM22981B > 0 && (this.f26522M || i14 == 0)) {
                long jM22981B2 = abstractC4806e.m22981B();
                if (jM22981B2 > 0) {
                    abstractC4806e.mo23008c0(jM22981B2 + jM22981B);
                } else {
                    abstractC4806e.mo23008c0(jM22981B);
                }
            }
            abstractC4806e.mo23018o(viewGroup, c21343j, c21343j2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.AbstractC4806e
    @NonNull
    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public C4809h mo23003Z(TimeInterpolator timeInterpolator) {
        this.f26525P |= 1;
        ArrayList<AbstractC4806e> arrayList = this.f26521L;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i14 = 0; i14 < size; i14++) {
                this.f26521L.get(i14).mo23003Z(timeInterpolator);
            }
        }
        return (C4809h) super.mo23003Z(timeInterpolator);
    }

    @NonNull
    /* renamed from: p0 */
    public C4809h m23047p0(int i14) {
        if (i14 == 0) {
            this.f26522M = true;
            return this;
        }
        if (i14 == 1) {
            this.f26522M = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i14);
    }

    @Override // androidx.transition.AbstractC4806e
    @NonNull
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public C4809h mo23008c0(long j14) {
        return (C4809h) super.mo23008c0(j14);
    }

    /* renamed from: r0 */
    public final void m23049r0() {
        b bVar = new b(this);
        Iterator<AbstractC4806e> it = this.f26521L.iterator();
        while (it.hasNext()) {
            it.next().mo23004a(bVar);
        }
        this.f26523N = this.f26521L.size();
    }
}
