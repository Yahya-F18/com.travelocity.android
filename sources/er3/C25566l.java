package er3;

import java.util.concurrent.CountDownLatch;

/* compiled from: Ping.java */
/* renamed from: er3.l */
/* loaded from: classes11.dex */
public final class C25566l {

    /* renamed from: a */
    public final CountDownLatch f92377a = new CountDownLatch(1);

    /* renamed from: b */
    public long f92378b = -1;

    /* renamed from: c */
    public long f92379c = -1;

    /* renamed from: a */
    public void m76018a() {
        if (this.f92379c == -1) {
            long j14 = this.f92378b;
            if (j14 != -1) {
                this.f92379c = j14 - 1;
                this.f92377a.countDown();
                return;
            }
        }
        throw new IllegalStateException();
    }

    /* renamed from: b */
    public void m76019b() {
        if (this.f92379c != -1 || this.f92378b == -1) {
            throw new IllegalStateException();
        }
        this.f92379c = System.nanoTime();
        this.f92377a.countDown();
    }

    /* renamed from: c */
    public void m76020c() {
        if (this.f92378b != -1) {
            throw new IllegalStateException();
        }
        this.f92378b = System.nanoTime();
    }
}
