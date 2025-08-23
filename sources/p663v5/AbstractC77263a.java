package p663v5;

import java.util.NoSuchElementException;

/* compiled from: BaseMediaChunkIterator.java */
/* renamed from: v5.a */
/* loaded from: classes.dex */
public abstract class AbstractC77263a implements InterfaceC77267e {

    /* renamed from: b */
    public final long f313972b;

    /* renamed from: c */
    public final long f313973c;

    /* renamed from: d */
    public long f313974d;

    public AbstractC77263a(long j14, long j15) {
        this.f313972b = j14;
        this.f313973c = j15;
        m242525f();
    }

    /* renamed from: c */
    public final void m242522c() {
        long j14 = this.f313974d;
        if (j14 < this.f313972b || j14 > this.f313973c) {
            throw new NoSuchElementException();
        }
    }

    /* renamed from: d */
    public final long m242523d() {
        return this.f313974d;
    }

    /* renamed from: e */
    public boolean m242524e() {
        return this.f313974d > this.f313973c;
    }

    /* renamed from: f */
    public void m242525f() {
        this.f313974d = this.f313972b - 1;
    }

    @Override // p663v5.InterfaceC77267e
    public boolean next() {
        this.f313974d++;
        return !m242524e();
    }
}
