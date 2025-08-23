package et3;

import at3.EnumC5403c;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import pt3.C60981e;
import pt3.C60986j;
import tt3.C74134a;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: FutureObserver.java */
/* renamed from: et3.p */
/* loaded from: classes11.dex */
public final class FutureC25675p<T> extends CountDownLatch implements InterfaceC80856x<T>, Future<T>, InterfaceC83962c {

    /* renamed from: d */
    public T f92791d;

    /* renamed from: e */
    public Throwable f92792e;

    /* renamed from: f */
    public final AtomicReference<InterfaceC83962c> f92793f;

    public FutureC25675p() {
        super(1);
        this.f92793f = new AtomicReference<>();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z14) {
        InterfaceC83962c interfaceC83962c;
        EnumC5403c enumC5403c;
        do {
            interfaceC83962c = this.f92793f.get();
            if (interfaceC83962c == this || interfaceC83962c == (enumC5403c = EnumC5403c.DISPOSED)) {
                return false;
            }
        } while (!C76896e1.m240924a(this.f92793f, interfaceC83962c, enumC5403c));
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        countDown();
        return true;
    }

    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, InterruptedException {
        if (getCount() != 0) {
            C60981e.m190446b();
            await();
        }
        if (isCancelled()) {
            throw new CancellationException();
        }
        Throwable th4 = this.f92792e;
        if (th4 == null) {
            return this.f92791d;
        }
        throw new ExecutionException(th4);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return EnumC5403c.m25105b(this.f92793f.get());
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return isDone();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return getCount() == 0;
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
        if (this.f92791d == null) {
            onError(new NoSuchElementException("The source is empty"));
            return;
        }
        InterfaceC83962c interfaceC83962c = this.f92793f.get();
        if (interfaceC83962c == this || interfaceC83962c == EnumC5403c.DISPOSED || !C76896e1.m240924a(this.f92793f, interfaceC83962c, this)) {
            return;
        }
        countDown();
    }

    @Override // ws3.InterfaceC80856x
    public void onError(Throwable th4) {
        InterfaceC83962c interfaceC83962c;
        if (this.f92792e != null || (interfaceC83962c = this.f92793f.get()) == this || interfaceC83962c == EnumC5403c.DISPOSED || !C76896e1.m240924a(this.f92793f, interfaceC83962c, this)) {
            C74134a.m233755t(th4);
        } else {
            this.f92792e = th4;
            countDown();
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        if (this.f92791d == null) {
            this.f92791d = t14;
        } else {
            this.f92793f.get().dispose();
            onError(new IndexOutOfBoundsException("More than one element received"));
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        EnumC5403c.m25109s(this.f92793f, interfaceC83962c);
    }

    @Override // java.util.concurrent.Future
    public T get(long j14, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (getCount() != 0) {
            C60981e.m190446b();
            if (!await(j14, timeUnit)) {
                throw new TimeoutException(C60986j.m190458f(j14, timeUnit));
            }
        }
        if (!isCancelled()) {
            Throwable th4 = this.f92792e;
            if (th4 == null) {
                return this.f92791d;
            }
            throw new ExecutionException(th4);
        }
        throw new CancellationException();
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
    }
}
