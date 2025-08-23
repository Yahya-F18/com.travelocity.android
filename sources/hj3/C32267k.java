package hj3;

import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: JsonParserSequence.java */
/* renamed from: hj3.k */
/* loaded from: classes9.dex */
public class C32267k extends C32266j {

    /* renamed from: g */
    public final AbstractC6657h[] f121283g;

    /* renamed from: h */
    public final boolean f121284h;

    /* renamed from: i */
    public int f121285i;

    /* renamed from: j */
    public boolean f121286j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C32267k(boolean z14, AbstractC6657h[] abstractC6657hArr) {
        super(abstractC6657hArr[0]);
        boolean z15 = false;
        this.f121284h = z14;
        if (z14 && this.f121282f.mo28920W0()) {
            z15 = true;
        }
        this.f121286j = z15;
        this.f121283g = abstractC6657hArr;
        this.f121285i = 1;
    }

    /* renamed from: w1 */
    public static C32267k m95559w1(boolean z14, AbstractC6657h abstractC6657h, AbstractC6657h abstractC6657h2) {
        boolean z15 = abstractC6657h instanceof C32267k;
        if (!z15 && !(abstractC6657h2 instanceof C32267k)) {
            return new C32267k(z14, new AbstractC6657h[]{abstractC6657h, abstractC6657h2});
        }
        ArrayList arrayList = new ArrayList();
        if (z15) {
            ((C32267k) abstractC6657h).m95560v1(arrayList);
        } else {
            arrayList.add(abstractC6657h);
        }
        if (abstractC6657h2 instanceof C32267k) {
            ((C32267k) abstractC6657h2).m95560v1(arrayList);
        } else {
            arrayList.add(abstractC6657h2);
        }
        return new C32267k(z14, (AbstractC6657h[]) arrayList.toArray(new AbstractC6657h[arrayList.size()]));
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        do {
            this.f121282f.close();
        } while (m95562y1());
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: l1 */
    public EnumC6659j mo4128l1() throws IOException {
        AbstractC6657h abstractC6657h = this.f121282f;
        if (abstractC6657h == null) {
            return null;
        }
        if (this.f121286j) {
            this.f121286j = false;
            return abstractC6657h.mo28929g();
        }
        EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
        return enumC6659jMo4128l1 == null ? m95561x1() : enumC6659jMo4128l1;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: u1 */
    public AbstractC6657h mo28945u1() throws IOException {
        if (this.f121282f.mo28929g() == EnumC6659j.START_OBJECT || this.f121282f.mo28929g() == EnumC6659j.START_ARRAY) {
            int i14 = 1;
            while (true) {
                EnumC6659j enumC6659jMo4128l1 = mo4128l1();
                if (enumC6659jMo4128l1 == null) {
                    break;
                }
                if (!enumC6659jMo4128l1.m28963q()) {
                    if (enumC6659jMo4128l1.m28962p() && i14 - 1 == 0) {
                        break;
                    }
                } else {
                    i14++;
                }
            }
        }
        return this;
    }

    /* renamed from: v1 */
    public void m95560v1(List<AbstractC6657h> list) {
        int length = this.f121283g.length;
        for (int i14 = this.f121285i - 1; i14 < length; i14++) {
            AbstractC6657h abstractC6657h = this.f121283g[i14];
            if (abstractC6657h instanceof C32267k) {
                ((C32267k) abstractC6657h).m95560v1(list);
            } else {
                list.add(abstractC6657h);
            }
        }
    }

    /* renamed from: x1 */
    public EnumC6659j m95561x1() throws IOException {
        EnumC6659j enumC6659jMo4128l1;
        do {
            int i14 = this.f121285i;
            AbstractC6657h[] abstractC6657hArr = this.f121283g;
            if (i14 >= abstractC6657hArr.length) {
                return null;
            }
            this.f121285i = i14 + 1;
            AbstractC6657h abstractC6657h = abstractC6657hArr[i14];
            this.f121282f = abstractC6657h;
            if (this.f121284h && abstractC6657h.mo28920W0()) {
                return this.f121282f.mo28946z();
            }
            enumC6659jMo4128l1 = this.f121282f.mo4128l1();
        } while (enumC6659jMo4128l1 == null);
        return enumC6659jMo4128l1;
    }

    /* renamed from: y1 */
    public boolean m95562y1() {
        int i14 = this.f121285i;
        AbstractC6657h[] abstractC6657hArr = this.f121283g;
        if (i14 >= abstractC6657hArr.length) {
            return false;
        }
        this.f121285i = i14 + 1;
        this.f121282f = abstractC6657hArr[i14];
        return true;
    }
}
