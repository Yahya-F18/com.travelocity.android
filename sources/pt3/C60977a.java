package pt3;

import zs3.InterfaceC88527q;

/* compiled from: AppendOnlyLinkedArrayList.java */
/* renamed from: pt3.a */
/* loaded from: classes11.dex */
public class C60977a<T> {

    /* renamed from: a */
    public final int f242630a;

    /* renamed from: b */
    public final Object[] f242631b;

    /* renamed from: c */
    public Object[] f242632c;

    /* renamed from: d */
    public int f242633d;

    /* compiled from: AppendOnlyLinkedArrayList.java */
    /* renamed from: pt3.a$a */
    public interface a<T> extends InterfaceC88527q<T> {
        @Override // zs3.InterfaceC88527q
        boolean test(T t14);
    }

    public C60977a(int i14) {
        this.f242630a = i14;
        Object[] objArr = new Object[i14 + 1];
        this.f242631b = objArr;
        this.f242632c = objArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0019, code lost:
    
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <U> boolean m190427a(ws3.InterfaceC80856x<? super U> r4) {
        /*
            r3 = this;
            java.lang.Object[] r0 = r3.f242631b
            int r3 = r3.f242630a
        L4:
            r1 = 0
            if (r0 == 0) goto L1e
        L7:
            if (r1 >= r3) goto L19
            r2 = r0[r1]
            if (r2 != 0) goto Le
            goto L19
        Le:
            boolean r2 = pt3.EnumC60989m.m190469b(r2, r4)
            if (r2 == 0) goto L16
            r3 = 1
            return r3
        L16:
            int r1 = r1 + 1
            goto L7
        L19:
            r0 = r0[r3]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L4
        L1e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: pt3.C60977a.m190427a(ws3.x):boolean");
    }

    /* renamed from: b */
    public void m190428b(T t14) {
        int i14 = this.f242630a;
        int i15 = this.f242633d;
        if (i15 == i14) {
            Object[] objArr = new Object[i14 + 1];
            this.f242632c[i14] = objArr;
            this.f242632c = objArr;
            i15 = 0;
        }
        this.f242632c[i15] = t14;
        this.f242633d = i15 + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0018, code lost:
    
        continue;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m190429c(pt3.C60977a.a<? super T> r4) {
        /*
            r3 = this;
            java.lang.Object[] r0 = r3.f242631b
            int r3 = r3.f242630a
        L4:
            if (r0 == 0) goto L1d
            r1 = 0
        L7:
            if (r1 >= r3) goto L18
            r2 = r0[r1]
            if (r2 != 0) goto Le
            goto L18
        Le:
            boolean r2 = r4.test(r2)
            if (r2 == 0) goto L15
            goto L1d
        L15:
            int r1 = r1 + 1
            goto L7
        L18:
            r0 = r0[r3]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L4
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pt3.C60977a.m190429c(pt3.a$a):void");
    }

    /* renamed from: d */
    public void m190430d(T t14) {
        this.f242631b[0] = t14;
    }
}
