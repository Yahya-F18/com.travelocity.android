package st3;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import pt3.C60992p;

/* compiled from: SpscArrayQueue.java */
/* renamed from: st3.h */
/* loaded from: classes11.dex */
public final class C69717h<E> extends AtomicReferenceArray<E> implements InterfaceC69715f<E> {

    /* renamed from: i */
    public static final Integer f279327i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    private static final long serialVersionUID = -1296597691183856449L;

    /* renamed from: d */
    public final int f279328d;

    /* renamed from: e */
    public final AtomicLong f279329e;

    /* renamed from: f */
    public long f279330f;

    /* renamed from: g */
    public final AtomicLong f279331g;

    /* renamed from: h */
    public final int f279332h;

    public C69717h(int i14) {
        super(C60992p.m190485a(i14));
        this.f279328d = length() - 1;
        this.f279329e = new AtomicLong();
        this.f279331g = new AtomicLong();
        this.f279332h = Math.min(i14 / 4, f279327i.intValue());
    }

    /* renamed from: a */
    public int m217670a(long j14) {
        return this.f279328d & ((int) j14);
    }

    /* renamed from: c */
    public int m217671c(long j14, int i14) {
        return ((int) j14) & i14;
    }

    @Override // st3.InterfaceC69716g
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    /* renamed from: d */
    public E m217672d(int i14) {
        return get(i14);
    }

    /* renamed from: e */
    public void m217673e(long j14) {
        this.f279331g.lazySet(j14);
    }

    /* renamed from: f */
    public void m217674f(int i14, E e14) {
        lazySet(i14, e14);
    }

    /* renamed from: g */
    public void m217675g(long j14) {
        this.f279329e.lazySet(j14);
    }

    @Override // st3.InterfaceC69716g
    public boolean isEmpty() {
        return this.f279329e.get() == this.f279331g.get();
    }

    @Override // st3.InterfaceC69716g
    public boolean offer(E e14) {
        if (e14 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        int i14 = this.f279328d;
        long j14 = this.f279329e.get();
        int iM217671c = m217671c(j14, i14);
        if (j14 >= this.f279330f) {
            long j15 = this.f279332h + j14;
            if (m217672d(m217671c(j15, i14)) == null) {
                this.f279330f = j15;
            } else if (m217672d(iM217671c) != null) {
                return false;
            }
        }
        m217674f(iM217671c, e14);
        m217675g(j14 + 1);
        return true;
    }

    @Override // st3.InterfaceC69715f, st3.InterfaceC69716g
    public E poll() {
        long j14 = this.f279331g.get();
        int iM217670a = m217670a(j14);
        E eM217672d = m217672d(iM217670a);
        if (eM217672d == null) {
            return null;
        }
        m217673e(j14 + 1);
        m217674f(iM217670a, null);
        return eM217672d;
    }
}
