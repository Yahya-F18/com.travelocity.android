package retrofit2.adapter.rxjava3;

import io.reactivex.rxjava3.exceptions.CompositeException;
import retrofit2.Call;
import retrofit2.Response;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;

/* loaded from: classes11.dex */
final class CallExecuteObservable<T> extends AbstractC80849q<Response<T>> {
    private final Call<T> originalCall;

    public static final class CallDisposable implements InterfaceC83962c {
        private final Call<?> call;
        private volatile boolean disposed;

        public CallDisposable(Call<?> call) {
            this.call = call;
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
    }

    public CallExecuteObservable(Call<T> call) {
        this.originalCall = call;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super Response<T>> interfaceC80856x) {
        Call<T> callClone = this.originalCall.clone();
        CallDisposable callDisposable = new CallDisposable(callClone);
        interfaceC80856x.onSubscribe(callDisposable);
        if (callDisposable.isDisposed()) {
            return;
        }
        boolean z14 = false;
        try {
            Response<T> responseExecute = callClone.execute();
            if (!callDisposable.isDisposed()) {
                interfaceC80856x.onNext(responseExecute);
            }
            if (callDisposable.isDisposed()) {
                return;
            }
            try {
                interfaceC80856x.onComplete();
            } catch (Throwable th4) {
                th = th4;
                z14 = true;
                C86095a.m270326b(th);
                if (z14) {
                    C74134a.m233755t(th);
                    return;
                }
                if (callDisposable.isDisposed()) {
                    return;
                }
                try {
                    interfaceC80856x.onError(th);
                } catch (Throwable th5) {
                    C86095a.m270326b(th5);
                    C74134a.m233755t(new CompositeException(th, th5));
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
