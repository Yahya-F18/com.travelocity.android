package com.expedia.bookings.utils;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import du3.C23268a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InvokeStatus.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aS\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012(\u0010\u0007\u001a$\u0012\u0004\u0012\u00028\u0000\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00060\u0002H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a=\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a7\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aE\u0010\u0014\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00010\u00112\u001d\u0010\u0013\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0001\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0002\b\u0012H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0016"}, m122960d2 = {"T", "Lcom/expedia/bookings/utils/InvokeStatus;", "Lkotlin/Function2;", "", "", "", "", "perform", "onSuccess", "(Lcom/expedia/bookings/utils/InvokeStatus;Lkotlin/jvm/functions/Function2;)Lcom/expedia/bookings/utils/InvokeStatus;", "Lkotlin/Function1;", "", "onError", "(Lcom/expedia/bookings/utils/InvokeStatus;Lkotlin/jvm/functions/Function1;)Lcom/expedia/bookings/utils/InvokeStatus;", "Lkotlin/Function0;", "onStarted", "(Lcom/expedia/bookings/utils/InvokeStatus;Lkotlin/jvm/functions/Function0;)Lcom/expedia/bookings/utils/InvokeStatus;", "Law3/i;", "Lkotlin/ExtensionFunctionType;", "action", "watchStatus", "(Law3/i;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class InvokeStatusKt {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> InvokeStatus<T> onError(@NotNull InvokeStatus<? extends T> invokeStatus, @NotNull Function1<? super Throwable, Unit> perform) {
        Intrinsics.checkNotNullParameter(invokeStatus, "<this>");
        Intrinsics.checkNotNullParameter(perform, "perform");
        if (invokeStatus instanceof InvokeError) {
            perform.invoke(((InvokeError) invokeStatus).getThrowable());
        }
        return invokeStatus;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> InvokeStatus<T> onStarted(@NotNull InvokeStatus<? extends T> invokeStatus, @NotNull Function0<Unit> perform) {
        Intrinsics.checkNotNullParameter(invokeStatus, "<this>");
        Intrinsics.checkNotNullParameter(perform, "perform");
        if (invokeStatus instanceof InvokeStarted) {
            perform.invoke();
        }
        return invokeStatus;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> InvokeStatus<T> onSuccess(@NotNull InvokeStatus<? extends T> invokeStatus, @NotNull Function2<? super T, ? super Map<String, ? extends Object>, Unit> perform) {
        Intrinsics.checkNotNullParameter(invokeStatus, "<this>");
        Intrinsics.checkNotNullParameter(perform, "perform");
        if (invokeStatus instanceof InvokeSuccess) {
            InvokeSuccess invokeSuccess = (InvokeSuccess) invokeStatus;
            perform.invoke((Object) invokeSuccess.getData(), invokeSuccess.getExtensionsMap());
        }
        return invokeStatus;
    }

    public static final <T> Object watchStatus(@NotNull InterfaceC5604i<? extends InvokeStatus<? extends T>> interfaceC5604i, @NotNull final Function1<? super InvokeStatus<? extends T>, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = interfaceC5604i.collect(new InterfaceC5606j() { // from class: com.expedia.bookings.utils.InvokeStatusKt.watchStatus.2
            public final Object emit(InvokeStatus<? extends T> invokeStatus, Continuation<? super Unit> continuation2) {
                function1.invoke(invokeStatus);
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((InvokeStatus) obj, (Continuation<? super Unit>) continuation2);
            }
        }, continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }
}
