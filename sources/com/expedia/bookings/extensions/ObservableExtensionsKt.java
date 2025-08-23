package com.expedia.bookings.extensions;

import com.expedia.util.Optional;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import ws3.AbstractC80858z;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;

/* compiled from: ObservableExtensions.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a/\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\t\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\t\u0010\n\u001ac\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u0002\"\b\b\u0000\u0010\u000b*\u00020\u0000\"\b\b\u0001\u0010\f*\u00020\u0000\"\b\b\u0002\u0010\r*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a5\u0010\u0014\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0014\u0010\u0007\u001a5\u0010\u0018\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0018\u0010\u0019\u001a=\u0010\u0014\u001a\u00020\u0005\"\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u00022\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"", "T", "Lws3/q;", "Lws3/x;", "observer", "Lxs3/c;", "subscribeObserver", "(Lws3/q;Lws3/x;)Lxs3/c;", "Lws3/z;", "subscribe", "(Lws3/z;Lws3/x;)Lxs3/c;", "T1", "T2", "R", "other", "Lkotlin/Function2;", "block", "zipWith", "(Lws3/q;Lws3/q;Lkotlin/jvm/functions/Function2;)Lws3/q;", "Lcom/expedia/util/Optional;", "safeSubscribeOptional", "Lkotlin/Function1;", "", "onNextFunc", "safeSubscribe", "(Lws3/q;Lkotlin/jvm/functions/Function1;)Lxs3/c;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ObservableExtensionsKt {
    @NotNull
    public static final <T> InterfaceC83962c safeSubscribe(@NotNull AbstractC80849q<T> abstractC80849q, @NotNull final Function1<? super T, Unit> onNextFunc) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(onNextFunc, "onNextFunc");
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.extensions.ObservableExtensionsKt.safeSubscribe.1
            @Override // zs3.InterfaceC88517g
            public final void accept(T it) {
                Intrinsics.checkNotNullParameter(it, "it");
                onNextFunc.invoke(it);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        return interfaceC83962cSubscribe;
    }

    @NotNull
    public static final <T> InterfaceC83962c safeSubscribeOptional(@NotNull AbstractC80849q<Optional<T>> abstractC80849q, @NotNull final InterfaceC80856x<T> observer) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        return subscribeObserver(abstractC80849q, new AbstractC35179c<Optional<T>>() { // from class: com.expedia.bookings.extensions.ObservableExtensionsKt.safeSubscribeOptional.1
            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                observer.onComplete();
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                observer.onError(e14);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(Optional<T> t14) {
                Intrinsics.checkNotNullParameter(t14, "t");
                T value = t14.getValue();
                if (value != null) {
                    observer.onNext(value);
                }
            }
        });
    }

    @NotNull
    public static final <T> InterfaceC83962c subscribe(@NotNull AbstractC80858z<T> abstractC80858z, @NotNull final InterfaceC80856x<T> observer) {
        Intrinsics.checkNotNullParameter(abstractC80858z, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC83962c interfaceC83962cM255847q = abstractC80858z.m255847q(new InterfaceC88517g() { // from class: com.expedia.bookings.extensions.ObservableExtensionsKt.subscribe.1
            @Override // zs3.InterfaceC88517g
            public final void accept(T it) {
                Intrinsics.checkNotNullParameter(it, "it");
                observer.onNext(it);
            }
        }, new InterfaceC88517g() { // from class: com.expedia.bookings.extensions.ObservableExtensionsKt.subscribe.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                observer.onError(it);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cM255847q, "subscribe(...)");
        return interfaceC83962cM255847q;
    }

    @NotNull
    public static final <T> InterfaceC83962c subscribeObserver(@NotNull AbstractC80849q<T> abstractC80849q, @NotNull final InterfaceC80856x<T> observer) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.extensions.ObservableExtensionsKt.subscribeObserver.1
            @Override // zs3.InterfaceC88517g
            public final void accept(T it) {
                Intrinsics.checkNotNullParameter(it, "it");
                observer.onNext(it);
            }
        }, new InterfaceC88517g() { // from class: com.expedia.bookings.extensions.ObservableExtensionsKt.subscribeObserver.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                observer.onError(it);
            }
        }, new InterfaceC88511a() { // from class: com.expedia.bookings.extensions.n
            @Override // zs3.InterfaceC88511a
            public final void run() {
                observer.onComplete();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        return interfaceC83962cSubscribe;
    }

    @NotNull
    public static final <T1, T2, R> AbstractC80849q<R> zipWith(@NotNull AbstractC80849q<T1> abstractC80849q, @NotNull AbstractC80849q<T2> other, @NotNull final Function2<? super T1, ? super T2, ? extends R> block) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(block, "block");
        AbstractC80849q<R> abstractC80849qZipWith = abstractC80849q.zipWith(other, new InterfaceC88513c() { // from class: com.expedia.bookings.extensions.o
            @Override // zs3.InterfaceC88513c
            public final Object apply(Object obj, Object obj2) {
                return ObservableExtensionsKt.zipWith$lambda$1(block, obj, obj2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qZipWith, "zipWith(...)");
        return abstractC80849qZipWith;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object zipWith$lambda$1(Function2 function2, Object t14, Object t24) {
        Intrinsics.checkNotNullParameter(t14, "t1");
        Intrinsics.checkNotNullParameter(t24, "t2");
        return function2.invoke(t14, t24);
    }

    @NotNull
    public static final <T> InterfaceC83962c safeSubscribeOptional(@NotNull AbstractC80849q<Optional<T>> abstractC80849q, @NotNull final Function1<? super T, Unit> onNextFunc) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(onNextFunc, "onNextFunc");
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.extensions.ObservableExtensionsKt.safeSubscribeOptional.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Optional<T> optional) {
                Intrinsics.checkNotNullParameter(optional, "optional");
                T value = optional.getValue();
                if (value != null) {
                    onNextFunc.invoke(value);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        return interfaceC83962cSubscribe;
    }
}
