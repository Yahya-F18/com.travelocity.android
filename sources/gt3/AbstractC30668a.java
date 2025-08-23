package gt3;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ot3.EnumC58361b;
import pt3.C60980d;
import rx3.InterfaceC66731b;
import rx3.InterfaceC66732c;
import ws3.InterfaceC80841i;

/* compiled from: AbstractBackpressureThrottlingSubscriber.java */
/* renamed from: gt3.a */
/* loaded from: classes11.dex */
public abstract class AbstractC30668a<T, R> extends AtomicInteger implements InterfaceC80841i<T>, InterfaceC66732c {
    private static final long serialVersionUID = -5050301752721603566L;

    /* renamed from: d */
    public final InterfaceC66731b<? super R> f114610d;

    /* renamed from: e */
    public InterfaceC66732c f114611e;

    /* renamed from: f */
    public volatile boolean f114612f;

    /* renamed from: g */
    public Throwable f114613g;

    /* renamed from: h */
    public volatile boolean f114614h;

    /* renamed from: i */
    public final AtomicLong f114615i = new AtomicLong();

    /* renamed from: j */
    public final AtomicReference<R> f114616j = new AtomicReference<>();

    public AbstractC30668a(InterfaceC66731b<? super R> interfaceC66731b) {
        this.f114610d = interfaceC66731b;
    }

    @Override // ws3.InterfaceC80841i, rx3.InterfaceC66731b
    /* renamed from: a */
    public void mo91540a(InterfaceC66732c interfaceC66732c) {
        if (EnumC58361b.m182629q(this.f114611e, interfaceC66732c)) {
            this.f114611e = interfaceC66732c;
            this.f114610d.mo91540a(this);
            interfaceC66732c.request(Long.MAX_VALUE);
        }
    }

    /* renamed from: b */
    public boolean m91541b(boolean z14, boolean z15, InterfaceC66731b<?> interfaceC66731b, AtomicReference<R> atomicReference) {
        if (this.f114614h) {
            atomicReference.lazySet(null);
            return true;
        }
        if (!z14) {
            return false;
        }
        Throwable th4 = this.f114613g;
        if (th4 != null) {
            atomicReference.lazySet(null);
            interfaceC66731b.onError(th4);
            return true;
        }
        if (!z15) {
            return false;
        }
        interfaceC66731b.onComplete();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        if (r7 != r1.get()) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        r9 = r13.f114612f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
    
        if (r2.get() != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        if (m91541b(r9, r10, r0, r2) == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
    
        if (r7 == 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        pt3.C60980d.m190444c(r1, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0057, code lost:
    
        r4 = addAndGet(-r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        return;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m91542c() {
        /*
            r13 = this;
            int r0 = r13.getAndIncrement()
            if (r0 == 0) goto L7
            goto L5e
        L7:
            rx3.b<? super R> r0 = r13.f114610d
            java.util.concurrent.atomic.AtomicLong r1 = r13.f114615i
            java.util.concurrent.atomic.AtomicReference<R> r2 = r13.f114616j
            r3 = 1
            r4 = r3
        Lf:
            r5 = 0
            r7 = r5
        L12:
            long r9 = r1.get()
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r10 = 0
            if (r9 == 0) goto L38
            boolean r9 = r13.f114612f
            r11 = 0
            java.lang.Object r11 = r2.getAndSet(r11)
            if (r11 != 0) goto L26
            r12 = r3
            goto L27
        L26:
            r12 = r10
        L27:
            boolean r9 = r13.m91541b(r9, r12, r0, r2)
            if (r9 == 0) goto L2e
            goto L5e
        L2e:
            if (r12 == 0) goto L31
            goto L38
        L31:
            r0.onNext(r11)
            r9 = 1
            long r7 = r7 + r9
            goto L12
        L38:
            long r11 = r1.get()
            int r9 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r9 != 0) goto L50
            boolean r9 = r13.f114612f
            java.lang.Object r11 = r2.get()
            if (r11 != 0) goto L49
            r10 = r3
        L49:
            boolean r9 = r13.m91541b(r9, r10, r0, r2)
            if (r9 == 0) goto L50
            goto L5e
        L50:
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 == 0) goto L57
            pt3.C60980d.m190444c(r1, r7)
        L57:
            int r4 = -r4
            int r4 = r13.addAndGet(r4)
            if (r4 != 0) goto Lf
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gt3.AbstractC30668a.m91542c():void");
    }

    @Override // rx3.InterfaceC66732c
    public void cancel() {
        if (this.f114614h) {
            return;
        }
        this.f114614h = true;
        this.f114611e.cancel();
        if (getAndIncrement() == 0) {
            this.f114616j.lazySet(null);
        }
    }

    @Override // rx3.InterfaceC66731b
    public void onComplete() {
        this.f114612f = true;
        m91542c();
    }

    @Override // rx3.InterfaceC66731b
    public void onError(Throwable th4) {
        this.f114613g = th4;
        this.f114612f = true;
        m91542c();
    }

    @Override // rx3.InterfaceC66732c
    public void request(long j14) {
        if (EnumC58361b.m182628p(j14)) {
            C60980d.m190442a(this.f114615i, j14);
            m91542c();
        }
    }
}
