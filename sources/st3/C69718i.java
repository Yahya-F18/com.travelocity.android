package st3;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import pt3.C60992p;

/* compiled from: SpscLinkedArrayQueue.java */
/* renamed from: st3.i */
/* loaded from: classes11.dex */
public final class C69718i<T> implements InterfaceC69715f<T> {

    /* renamed from: l */
    public static final int f279333l = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: m */
    public static final Object f279334m = new Object();

    /* renamed from: e */
    public int f279336e;

    /* renamed from: f */
    public long f279337f;

    /* renamed from: g */
    public final int f279338g;

    /* renamed from: h */
    public AtomicReferenceArray<Object> f279339h;

    /* renamed from: i */
    public final int f279340i;

    /* renamed from: j */
    public AtomicReferenceArray<Object> f279341j;

    /* renamed from: d */
    public final AtomicLong f279335d = new AtomicLong();

    /* renamed from: k */
    public final AtomicLong f279342k = new AtomicLong();

    public C69718i(int i14) {
        int iM190485a = C60992p.m190485a(Math.max(8, i14));
        int i15 = iM190485a - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iM190485a + 1);
        this.f279339h = atomicReferenceArray;
        this.f279338g = i15;
        m217682a(iM190485a);
        this.f279341j = atomicReferenceArray;
        this.f279340i = i15;
        this.f279337f = iM190485a - 2;
        m217681t(0L);
    }

    /* renamed from: d */
    public static int m217677d(long j14, int i14) {
        return m217676c(((int) j14) & i14);
    }

    /* renamed from: h */
    public static Object m217678h(AtomicReferenceArray<Object> atomicReferenceArray, int i14) {
        return atomicReferenceArray.get(i14);
    }

    /* renamed from: q */
    private void m217679q(long j14) {
        this.f279342k.lazySet(j14);
    }

    /* renamed from: r */
    public static void m217680r(AtomicReferenceArray<Object> atomicReferenceArray, int i14, Object obj) {
        atomicReferenceArray.lazySet(i14, obj);
    }

    /* renamed from: t */
    private void m217681t(long j14) {
        this.f279335d.lazySet(j14);
    }

    /* renamed from: a */
    public final void m217682a(int i14) {
        this.f279336e = Math.min(i14 / 4, f279333l);
    }

    @Override // st3.InterfaceC69716g
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    /* renamed from: e */
    public final long m217683e() {
        return this.f279342k.get();
    }

    /* renamed from: f */
    public final long m217684f() {
        return this.f279335d.get();
    }

    /* renamed from: g */
    public final long m217685g() {
        return this.f279342k.get();
    }

    /* renamed from: i */
    public final AtomicReferenceArray<Object> m217686i(AtomicReferenceArray<Object> atomicReferenceArray, int i14) {
        int iM217676c = m217676c(i14);
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) m217678h(atomicReferenceArray, iM217676c);
        m217680r(atomicReferenceArray, iM217676c, null);
        return atomicReferenceArray2;
    }

    @Override // st3.InterfaceC69716g
    public boolean isEmpty() {
        return m217687j() == m217685g();
    }

    /* renamed from: j */
    public final long m217687j() {
        return this.f279335d.get();
    }

    /* renamed from: k */
    public final T m217688k(AtomicReferenceArray<Object> atomicReferenceArray, long j14, int i14) {
        this.f279341j = atomicReferenceArray;
        return (T) m217678h(atomicReferenceArray, m217677d(j14, i14));
    }

    /* renamed from: l */
    public final T m217689l(AtomicReferenceArray<Object> atomicReferenceArray, long j14, int i14) {
        this.f279341j = atomicReferenceArray;
        int iM217677d = m217677d(j14, i14);
        T t14 = (T) m217678h(atomicReferenceArray, iM217677d);
        if (t14 != null) {
            m217680r(atomicReferenceArray, iM217677d, null);
            m217679q(j14 + 1);
        }
        return t14;
    }

    /* renamed from: m */
    public boolean m217690m(T t14, T t15) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f279339h;
        long jM217687j = m217687j();
        int i14 = this.f279338g;
        long j14 = 2 + jM217687j;
        if (m217678h(atomicReferenceArray, m217677d(j14, i14)) == null) {
            int iM217677d = m217677d(jM217687j, i14);
            m217680r(atomicReferenceArray, iM217677d + 1, t15);
            m217680r(atomicReferenceArray, iM217677d, t14);
            m217681t(j14);
            return true;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f279339h = atomicReferenceArray2;
        int iM217677d2 = m217677d(jM217687j, i14);
        m217680r(atomicReferenceArray2, iM217677d2 + 1, t15);
        m217680r(atomicReferenceArray2, iM217677d2, t14);
        m217694s(atomicReferenceArray, atomicReferenceArray2);
        m217680r(atomicReferenceArray, iM217677d2, f279334m);
        m217681t(j14);
        return true;
    }

    /* renamed from: n */
    public T m217691n() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f279341j;
        long jM217683e = m217683e();
        int i14 = this.f279340i;
        T t14 = (T) m217678h(atomicReferenceArray, m217677d(jM217683e, i14));
        return t14 == f279334m ? m217688k(m217686i(atomicReferenceArray, i14 + 1), jM217683e, i14) : t14;
    }

    /* renamed from: o */
    public final void m217692o(AtomicReferenceArray<Object> atomicReferenceArray, long j14, int i14, T t14, long j15) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f279339h = atomicReferenceArray2;
        this.f279337f = (j15 + j14) - 1;
        m217680r(atomicReferenceArray2, i14, t14);
        m217694s(atomicReferenceArray, atomicReferenceArray2);
        m217680r(atomicReferenceArray, i14, f279334m);
        m217681t(j14 + 1);
    }

    @Override // st3.InterfaceC69716g
    public boolean offer(T t14) {
        if (t14 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray<Object> atomicReferenceArray = this.f279339h;
        long jM217684f = m217684f();
        int i14 = this.f279338g;
        int iM217677d = m217677d(jM217684f, i14);
        if (jM217684f < this.f279337f) {
            return m217695u(atomicReferenceArray, t14, jM217684f, iM217677d);
        }
        long j14 = this.f279336e + jM217684f;
        if (m217678h(atomicReferenceArray, m217677d(j14, i14)) == null) {
            this.f279337f = j14 - 1;
            return m217695u(atomicReferenceArray, t14, jM217684f, iM217677d);
        }
        if (m217678h(atomicReferenceArray, m217677d(jM217684f + 1, i14)) == null) {
            return m217695u(atomicReferenceArray, t14, jM217684f, iM217677d);
        }
        m217692o(atomicReferenceArray, jM217684f, iM217677d, t14, i14);
        return true;
    }

    /* renamed from: p */
    public int m217693p() {
        long jM217685g = m217685g();
        while (true) {
            long jM217687j = m217687j();
            long jM217685g2 = m217685g();
            if (jM217685g == jM217685g2) {
                return (int) (jM217687j - jM217685g2);
            }
            jM217685g = jM217685g2;
        }
    }

    @Override // st3.InterfaceC69715f, st3.InterfaceC69716g
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f279341j;
        long jM217683e = m217683e();
        int i14 = this.f279340i;
        int iM217677d = m217677d(jM217683e, i14);
        T t14 = (T) m217678h(atomicReferenceArray, iM217677d);
        boolean z14 = t14 == f279334m;
        if (t14 == null || z14) {
            if (z14) {
                return m217689l(m217686i(atomicReferenceArray, i14 + 1), jM217683e, i14);
            }
            return null;
        }
        m217680r(atomicReferenceArray, iM217677d, null);
        m217679q(jM217683e + 1);
        return t14;
    }

    /* renamed from: s */
    public final void m217694s(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        m217680r(atomicReferenceArray, m217676c(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    /* renamed from: u */
    public final boolean m217695u(AtomicReferenceArray<Object> atomicReferenceArray, T t14, long j14, int i14) {
        m217680r(atomicReferenceArray, i14, t14);
        m217681t(j14 + 1);
        return true;
    }

    /* renamed from: c */
    public static int m217676c(int i14) {
        return i14;
    }
}
