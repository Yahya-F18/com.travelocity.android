package retrofit2.adapter.rxjava3;

import io.reactivex.rxjava3.exceptions.CompositeException;
import retrofit2.Response;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;

/* loaded from: classes11.dex */
final class ResultObservable<T> extends AbstractC80849q<Result<T>> {
    private final AbstractC80849q<Response<T>> upstream;

    public static class ResultObserver<R> implements InterfaceC80856x<Response<R>> {
        private final InterfaceC80856x<? super Result<R>> observer;

        public ResultObserver(InterfaceC80856x<? super Result<R>> interfaceC80856x) {
            this.observer = interfaceC80856x;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.observer.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            try {
                this.observer.onNext(Result.error(th4));
                this.observer.onComplete();
            } catch (Throwable th5) {
                try {
                    this.observer.onError(th5);
                } catch (Throwable th6) {
                    C86095a.m270326b(th6);
                    C74134a.m233755t(new CompositeException(th5, th6));
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.observer.onSubscribe(interfaceC83962c);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(Response<R> response) {
            this.observer.onNext(Result.response(response));
        }
    }

    public ResultObservable(AbstractC80849q<Response<T>> abstractC80849q) {
        this.upstream = abstractC80849q;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super Result<T>> interfaceC80856x) {
        this.upstream.subscribe(new ResultObserver(interfaceC80856x));
    }
}
