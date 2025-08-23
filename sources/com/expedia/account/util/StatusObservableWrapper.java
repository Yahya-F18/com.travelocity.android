package com.expedia.account.util;

import androidx.annotation.NonNull;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* loaded from: classes3.dex */
public class StatusObservableWrapper {
    private InterfaceC80856x<? super Boolean> mDummySubscriber;
    private StatusEmitter mEmitter;
    private InterfaceC80856x<? super Boolean> mSubscriber;

    public interface StatusEmitter {
        boolean isGood();
    }

    public StatusObservableWrapper(@NonNull StatusEmitter statusEmitter) {
        InterfaceC80856x<Boolean> interfaceC80856x = new InterfaceC80856x<Boolean>() { // from class: com.expedia.account.util.StatusObservableWrapper.1
            @Override // ws3.InterfaceC80856x
            public void onNext(Boolean bool) {
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable th4) {
            }

            @Override // ws3.InterfaceC80856x
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            }
        };
        this.mDummySubscriber = interfaceC80856x;
        this.mSubscriber = interfaceC80856x;
        if (statusEmitter == null) {
            throw new IllegalArgumentException("Emitter passed to StatusEmitter can not be null, but it is");
        }
        this.mEmitter = statusEmitter;
    }

    public void clearSubscriber() {
        this.mSubscriber = this.mDummySubscriber;
    }

    public void emit(boolean z14) {
        this.mSubscriber.onNext(Boolean.valueOf(z14));
    }

    public void subscribe(InterfaceC80856x<Boolean> interfaceC80856x) {
        this.mSubscriber = interfaceC80856x;
        interfaceC80856x.onNext(Boolean.valueOf(this.mEmitter.isGood()));
    }
}
