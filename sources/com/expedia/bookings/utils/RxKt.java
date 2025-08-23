package com.expedia.bookings.utils;

import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: rx.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"", "T", "Lkotlin/Function1;", "", "body", "Lws3/x;", "endlessObserver", "(Lkotlin/jvm/functions/Function1;)Lws3/x;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class RxKt {
    @NotNull
    public static final <T> InterfaceC80856x<T> endlessObserver(@NotNull final Function1<? super T, Unit> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        return new InterfaceC80856x<T>() { // from class: com.expedia.bookings.utils.RxKt.endlessObserver.1
            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                throw new OnErrorNotImplementedException(new RuntimeException("Cannot call completed on endless observer " + body.getClass()));
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                throw new OnErrorNotImplementedException("Error at " + body.getClass(), e14);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(T t14) {
                Intrinsics.checkNotNullParameter(t14, "t");
                body.invoke(t14);
            }

            @Override // ws3.InterfaceC80856x
            public void onSubscribe(InterfaceC83962c d14) {
                Intrinsics.checkNotNullParameter(d14, "d");
            }
        };
    }
}
