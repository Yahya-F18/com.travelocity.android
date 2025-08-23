package pt3;

import java.util.concurrent.CountDownLatch;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;

/* compiled from: BlockingIgnoringReceiver.java */
/* renamed from: pt3.f */
/* loaded from: classes11.dex */
public final class C60982f extends CountDownLatch implements InterfaceC88517g<Throwable>, InterfaceC88511a {

    /* renamed from: d */
    public Throwable f242636d;

    public C60982f() {
        super(1);
    }

    @Override // zs3.InterfaceC88517g
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void accept(Throwable th4) {
        this.f242636d = th4;
        countDown();
    }

    @Override // zs3.InterfaceC88511a
    public void run() {
        countDown();
    }
}
