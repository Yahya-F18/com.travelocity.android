package p732x9;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import ba.C6262e;
import ba.InterfaceC6263f;
import ca.C7791l;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.LottieDrawable;
import java.util.ArrayList;
import java.util.List;
import p174da.C21404p;
import p174da.InterfaceC21391c;
import p205ea.AbstractC24350b;
import p315ia.C33944h;
import p341ja.C36310c;
import p697w9.C79009a;
import p769y9.AbstractC85093a;
import p769y9.C85108p;

/* compiled from: ContentGroup.java */
/* renamed from: x9.d */
/* loaded from: classes12.dex */
public class C81831d implements InterfaceC81832e, InterfaceC81840m, AbstractC85093a.b, InterfaceC6263f {

    /* renamed from: a */
    public final Paint f338427a;

    /* renamed from: b */
    public final RectF f338428b;

    /* renamed from: c */
    public final Matrix f338429c;

    /* renamed from: d */
    public final Path f338430d;

    /* renamed from: e */
    public final RectF f338431e;

    /* renamed from: f */
    public final String f338432f;

    /* renamed from: g */
    public final boolean f338433g;

    /* renamed from: h */
    public final List<InterfaceC81830c> f338434h;

    /* renamed from: i */
    public final LottieDrawable f338435i;

    /* renamed from: j */
    public List<InterfaceC81840m> f338436j;

    /* renamed from: k */
    public C85108p f338437k;

    public C81831d(LottieDrawable lottieDrawable, AbstractC24350b abstractC24350b, C21404p c21404p, C8619h c8619h) {
        this(lottieDrawable, abstractC24350b, c21404p.m62856c(), c21404p.m62857d(), m259216d(lottieDrawable, c8619h, abstractC24350b, c21404p.m62855b()), m259217i(c21404p.m62855b()));
    }

    /* renamed from: d */
    public static List<InterfaceC81830c> m259216d(LottieDrawable lottieDrawable, C8619h c8619h, AbstractC24350b abstractC24350b, List<InterfaceC21391c> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i14 = 0; i14 < list.size(); i14++) {
            InterfaceC81830c interfaceC81830cMo32155a = list.get(i14).mo32155a(lottieDrawable, c8619h, abstractC24350b);
            if (interfaceC81830cMo32155a != null) {
                arrayList.add(interfaceC81830cMo32155a);
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public static C7791l m259217i(List<InterfaceC21391c> list) {
        for (int i14 = 0; i14 < list.size(); i14++) {
            InterfaceC21391c interfaceC21391c = list.get(i14);
            if (interfaceC21391c instanceof C7791l) {
                return (C7791l) interfaceC21391c;
            }
        }
        return null;
    }

    @Override // ba.InterfaceC6263f
    /* renamed from: a */
    public <T> void mo27534a(T t14, C36310c<T> c36310c) {
        C85108p c85108p = this.f338437k;
        if (c85108p != null) {
            c85108p.m267602c(t14, c36310c);
        }
    }

    @Override // p732x9.InterfaceC81832e
    /* renamed from: c */
    public void mo71970c(RectF rectF, Matrix matrix, boolean z14) {
        this.f338429c.set(matrix);
        C85108p c85108p = this.f338437k;
        if (c85108p != null) {
            this.f338429c.preConcat(c85108p.m267605f());
        }
        this.f338431e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f338434h.size() - 1; size >= 0; size--) {
            InterfaceC81830c interfaceC81830c = this.f338434h.get(size);
            if (interfaceC81830c instanceof InterfaceC81832e) {
                ((InterfaceC81832e) interfaceC81830c).mo71970c(this.f338431e, this.f338429c, z14);
                rectF.union(this.f338431e);
            }
        }
    }

    @Override // p732x9.InterfaceC81832e
    /* renamed from: e */
    public void mo71971e(Canvas canvas, Matrix matrix, int i14) {
        if (this.f338433g) {
            return;
        }
        this.f338429c.set(matrix);
        C85108p c85108p = this.f338437k;
        if (c85108p != null) {
            this.f338429c.preConcat(c85108p.m267605f());
            i14 = (int) (((((this.f338437k.m267607h() == null ? 100 : this.f338437k.m267607h().mo267552h().intValue()) / 100.0f) * i14) / 255.0f) * 255.0f);
        }
        boolean z14 = this.f338435i.m34797b0() && m259221m() && i14 != 255;
        if (z14) {
            this.f338428b.set(0.0f, 0.0f, 0.0f, 0.0f);
            mo71970c(this.f338428b, this.f338429c, true);
            this.f338427a.setAlpha(i14);
            C33944h.m101016m(canvas, this.f338428b, this.f338427a);
        }
        if (z14) {
            i14 = 255;
        }
        for (int size = this.f338434h.size() - 1; size >= 0; size--) {
            InterfaceC81830c interfaceC81830c = this.f338434h.get(size);
            if (interfaceC81830c instanceof InterfaceC81832e) {
                ((InterfaceC81832e) interfaceC81830c).mo71971e(canvas, this.f338429c, i14);
            }
        }
        if (z14) {
            canvas.restore();
        }
    }

    @Override // p769y9.AbstractC85093a.b
    /* renamed from: f */
    public void mo71954f() {
        this.f338435i.invalidateSelf();
    }

    @Override // p732x9.InterfaceC81830c
    /* renamed from: g */
    public void mo71972g(List<InterfaceC81830c> list, List<InterfaceC81830c> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f338434h.size());
        arrayList.addAll(list);
        for (int size = this.f338434h.size() - 1; size >= 0; size--) {
            InterfaceC81830c interfaceC81830c = this.f338434h.get(size);
            interfaceC81830c.mo71972g(arrayList, this.f338434h.subList(0, size));
            arrayList.add(interfaceC81830c);
        }
    }

    @Override // p732x9.InterfaceC81830c
    public String getName() {
        return this.f338432f;
    }

    @Override // p732x9.InterfaceC81840m
    public Path getPath() {
        this.f338429c.reset();
        C85108p c85108p = this.f338437k;
        if (c85108p != null) {
            this.f338429c.set(c85108p.m267605f());
        }
        this.f338430d.reset();
        if (this.f338433g) {
            return this.f338430d;
        }
        for (int size = this.f338434h.size() - 1; size >= 0; size--) {
            InterfaceC81830c interfaceC81830c = this.f338434h.get(size);
            if (interfaceC81830c instanceof InterfaceC81840m) {
                this.f338430d.addPath(((InterfaceC81840m) interfaceC81830c).getPath(), this.f338429c);
            }
        }
        return this.f338430d;
    }

    @Override // ba.InterfaceC6263f
    /* renamed from: h */
    public void mo27535h(C6262e c6262e, int i14, List<C6262e> list, C6262e c6262e2) {
        if (c6262e.m27531g(getName(), i14) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                c6262e2 = c6262e2.m27525a(getName());
                if (c6262e.m27527c(getName(), i14)) {
                    list.add(c6262e2.m27533i(this));
                }
            }
            if (c6262e.m27532h(getName(), i14)) {
                int iM27529e = i14 + c6262e.m27529e(getName(), i14);
                for (int i15 = 0; i15 < this.f338434h.size(); i15++) {
                    InterfaceC81830c interfaceC81830c = this.f338434h.get(i15);
                    if (interfaceC81830c instanceof InterfaceC6263f) {
                        ((InterfaceC6263f) interfaceC81830c).mo27535h(c6262e, iM27529e, list, c6262e2);
                    }
                }
            }
        }
    }

    /* renamed from: j */
    public List<InterfaceC81830c> m259218j() {
        return this.f338434h;
    }

    /* renamed from: k */
    public List<InterfaceC81840m> m259219k() {
        if (this.f338436j == null) {
            this.f338436j = new ArrayList();
            for (int i14 = 0; i14 < this.f338434h.size(); i14++) {
                InterfaceC81830c interfaceC81830c = this.f338434h.get(i14);
                if (interfaceC81830c instanceof InterfaceC81840m) {
                    this.f338436j.add((InterfaceC81840m) interfaceC81830c);
                }
            }
        }
        return this.f338436j;
    }

    /* renamed from: l */
    public Matrix m259220l() {
        C85108p c85108p = this.f338437k;
        if (c85108p != null) {
            return c85108p.m267605f();
        }
        this.f338429c.reset();
        return this.f338429c;
    }

    /* renamed from: m */
    public final boolean m259221m() {
        int i14 = 0;
        for (int i15 = 0; i15 < this.f338434h.size(); i15++) {
            if ((this.f338434h.get(i15) instanceof InterfaceC81832e) && (i14 = i14 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    public C81831d(LottieDrawable lottieDrawable, AbstractC24350b abstractC24350b, String str, boolean z14, List<InterfaceC81830c> list, C7791l c7791l) {
        this.f338427a = new C79009a();
        this.f338428b = new RectF();
        this.f338429c = new Matrix();
        this.f338430d = new Path();
        this.f338431e = new RectF();
        this.f338432f = str;
        this.f338435i = lottieDrawable;
        this.f338433g = z14;
        this.f338434h = list;
        if (c7791l != null) {
            C85108p c85108pM32156b = c7791l.m32156b();
            this.f338437k = c85108pM32156b;
            c85108pM32156b.m267600a(abstractC24350b);
            this.f338437k.m267601b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC81830c interfaceC81830c = list.get(size);
            if (interfaceC81830c instanceof InterfaceC81837j) {
                arrayList.add((InterfaceC81837j) interfaceC81830c);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((InterfaceC81837j) arrayList.get(size2)).mo259231d(list.listIterator(list.size()));
        }
    }
}
