package retrofit2.adapter.rxjava3;

import io.reactivex.rxjava3.exceptions.CompositeException;
import retrofit2.Response;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;

/* loaded from: classes11.dex */
final class BodyObservable<T> extends AbstractC80849q<T> {
    private final AbstractC80849q<Response<T>> upstream;

    public static class BodyObserver<R> implements InterfaceC80856x<Response<R>> {
        private final InterfaceC80856x<? super R> observer;
        private boolean terminated;

        public BodyObserver(InterfaceC80856x<? super R> interfaceC80856x) {
            this.observer = interfaceC80856x;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.terminated) {
                return;
            }
            this.observer.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (!this.terminated) {
                this.observer.onError(th4);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th4);
            C74134a.m233755t(assertionError);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.observer.onSubscribe(interfaceC83962c);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(Response<R> response) {
            if (response.isSuccessful()) {
                this.observer.onNext(response.body());
                return;
            }
            this.terminated = true;
            HttpException httpException = new HttpException(response);
            try {
                this.observer.onError(httpException);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                C74134a.m233755t(new CompositeException(httpException, th4));
            }
        }
    }

    public BodyObservable(AbstractC80849q<Response<T>> abstractC80849q) {
        this.upstream = abstractC80849q;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.upstream.subscribe(new BodyObserver(interfaceC80856x));
    }
}
