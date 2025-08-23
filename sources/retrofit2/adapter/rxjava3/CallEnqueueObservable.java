package retrofit2.adapter.rxjava3;

import io.reactivex.rxjava3.exceptions.CompositeException;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;

/* loaded from: classes11.dex */
final class CallEnqueueObservable<T> extends AbstractC80849q<Response<T>> {
    private final Call<T> originalCall;

    public static final class CallCallback<T> implements InterfaceC83962c, Callback<T> {
        private final Call<?> call;
        private volatile boolean disposed;
        private final InterfaceC80856x<? super Response<T>> observer;
        boolean terminated = false;

        public CallCallback(Call<?> call, InterfaceC80856x<? super Response<T>> interfaceC80856x) {
            this.call = call;
            this.observer = interfaceC80856x;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.disposed = true;
            this.call.cancel();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<T> call, Throwable th4) {
            if (call.isCanceled()) {
                return;
            }
            try {
                this.observer.onError(th4);
            } catch (Throwable th5) {
                C86095a.m270326b(th5);
                C74134a.m233755t(new CompositeException(th4, th5));
            }
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<T> call, Response<T> response) {
            if (this.disposed) {
                return;
            }
            try {
                this.observer.onNext(response);
                if (this.disposed) {
                    return;
                }
                this.terminated = true;
                this.observer.onComplete();
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                if (this.terminated) {
                    C74134a.m233755t(th4);
                    return;
                }
                if (this.disposed) {
                    return;
                }
                try {
                    this.observer.onError(th4);
                } catch (Throwable th5) {
                    C86095a.m270326b(th5);
                    C74134a.m233755t(new CompositeException(th4, th5));
                }
            }
        }
    }

    public CallEnqueueObservable(Call<T> call) {
        this.originalCall = call;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super Response<T>> interfaceC80856x) {
        Call<T> callClone = this.originalCall.clone();
        CallCallback callCallback = new CallCallback(callClone, interfaceC80856x);
        interfaceC80856x.onSubscribe(callCallback);
        if (callCallback.isDisposed()) {
            return;
        }
        callClone.enqueue(callCallback);
    }
}
