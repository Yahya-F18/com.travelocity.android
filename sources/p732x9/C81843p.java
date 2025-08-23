package p732x9;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import ba.C6262e;
import com.airbnb.lottie.InterfaceC8626k0;
import com.airbnb.lottie.LottieDrawable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import p174da.C21400l;
import p205ea.AbstractC24350b;
import p315ia.C33943g;
import p341ja.C36310c;
import p769y9.AbstractC85093a;
import p769y9.C85108p;

/* compiled from: RepeaterContent.java */
/* renamed from: x9.p */
/* loaded from: classes12.dex */
public class C81843p implements InterfaceC81832e, InterfaceC81840m, InterfaceC81837j, AbstractC85093a.b, InterfaceC81838k {

    /* renamed from: a */
    public final Matrix f338525a = new Matrix();

    /* renamed from: b */
    public final Path f338526b = new Path();

    /* renamed from: c */
    public final LottieDrawable f338527c;

    /* renamed from: d */
    public final AbstractC24350b f338528d;

    /* renamed from: e */
    public final String f338529e;

    /* renamed from: f */
    public final boolean f338530f;

    /* renamed from: g */
    public final AbstractC85093a<Float, Float> f338531g;

    /* renamed from: h */
    public final AbstractC85093a<Float, Float> f338532h;

    /* renamed from: i */
    public final C85108p f338533i;

    /* renamed from: j */
    public C81831d f338534j;

    public C81843p(LottieDrawable lottieDrawable, AbstractC24350b abstractC24350b, C21400l c21400l) {
        this.f338527c = lottieDrawable;
        this.f338528d = abstractC24350b;
        this.f338529e = c21400l.m62838c();
        this.f338530f = c21400l.m62841f();
        AbstractC85093a<Float, Float> abstractC85093aMo32148i = c21400l.m62837b().mo32148i();
        this.f338531g = abstractC85093aMo32148i;
        abstractC24350b.m71973i(abstractC85093aMo32148i);
        abstractC85093aMo32148i.m267545a(this);
        AbstractC85093a<Float, Float> abstractC85093aMo32148i2 = c21400l.m62839d().mo32148i();
        this.f338532h = abstractC85093aMo32148i2;
        abstractC24350b.m71973i(abstractC85093aMo32148i2);
        abstractC85093aMo32148i2.m267545a(this);
        C85108p c85108pM32156b = c21400l.m62840e().m32156b();
        this.f338533i = c85108pM32156b;
        c85108pM32156b.m267600a(abstractC24350b);
        c85108pM32156b.m267601b(this);
    }

    @Override // ba.InterfaceC6263f
    /* renamed from: a */
    public <T> void mo27534a(T t14, C36310c<T> c36310c) {
        if (this.f338533i.m267602c(t14, c36310c)) {
            return;
        }
        if (t14 == InterfaceC8626k0.f43697u) {
            this.f338531g.m267558n(c36310c);
        } else if (t14 == InterfaceC8626k0.f43698v) {
            this.f338532h.m267558n(c36310c);
        }
    }

    @Override // p732x9.InterfaceC81832e
    /* renamed from: c */
    public void mo71970c(RectF rectF, Matrix matrix, boolean z14) {
        this.f338534j.mo71970c(rectF, matrix, z14);
    }

    @Override // p732x9.InterfaceC81837j
    /* renamed from: d */
    public void mo259231d(ListIterator<InterfaceC81830c> listIterator) {
        if (this.f338534j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f338534j = new C81831d(this.f338527c, this.f338528d, "Repeater", this.f338530f, arrayList, null);
    }

    @Override // p732x9.InterfaceC81832e
    /* renamed from: e */
    public void mo71971e(Canvas canvas, Matrix matrix, int i14) {
        float fFloatValue = this.f338531g.mo267552h().floatValue();
        float fFloatValue2 = this.f338532h.mo267552h().floatValue();
        float fFloatValue3 = this.f338533i.m267608i().mo267552h().floatValue() / 100.0f;
        float fFloatValue4 = this.f338533i.m267604e().mo267552h().floatValue() / 100.0f;
        for (int i15 = ((int) fFloatValue) - 1; i15 >= 0; i15--) {
            this.f338525a.set(matrix);
            float f14 = i15;
            this.f338525a.preConcat(this.f338533i.m267606g(f14 + fFloatValue2));
            this.f338534j.mo71971e(canvas, this.f338525a, (int) (i14 * C33943g.m101001i(fFloatValue3, fFloatValue4, f14 / fFloatValue)));
        }
    }

    @Override // p769y9.AbstractC85093a.b
    /* renamed from: f */
    public void mo71954f() {
        this.f338527c.invalidateSelf();
    }

    @Override // p732x9.InterfaceC81830c
    /* renamed from: g */
    public void mo71972g(List<InterfaceC81830c> list, List<InterfaceC81830c> list2) {
        this.f338534j.mo71972g(list, list2);
    }

    @Override // p732x9.InterfaceC81830c
    public String getName() {
        return this.f338529e;
    }

    @Override // p732x9.InterfaceC81840m
    public Path getPath() {
        Path path = this.f338534j.getPath();
        this.f338526b.reset();
        float fFloatValue = this.f338531g.mo267552h().floatValue();
        float fFloatValue2 = this.f338532h.mo267552h().floatValue();
        for (int i14 = ((int) fFloatValue) - 1; i14 >= 0; i14--) {
            this.f338525a.set(this.f338533i.m267606g(i14 + fFloatValue2));
            this.f338526b.addPath(path, this.f338525a);
        }
        return this.f338526b;
    }

    @Override // ba.InterfaceC6263f
    /* renamed from: h */
    public void mo27535h(C6262e c6262e, int i14, List<C6262e> list, C6262e c6262e2) {
        C33943g.m101003k(c6262e, i14, list, c6262e2, this);
        for (int i15 = 0; i15 < this.f338534j.m259218j().size(); i15++) {
            InterfaceC81830c interfaceC81830c = this.f338534j.m259218j().get(i15);
            if (interfaceC81830c instanceof InterfaceC81838k) {
                C33943g.m101003k(c6262e, i14, list, c6262e2, (InterfaceC81838k) interfaceC81830c);
            }
        }
    }
}
