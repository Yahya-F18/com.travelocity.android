package com.expedia.packages.common;

import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseComponents.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a:\u0010\f\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"T", "event", "Law3/d0;", CancelUrlParams.flow, "", "sendEvent", "(Ljava/lang/Object;Law3/d0;)V", "Law3/e0;", "state", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "reducer", "setState", "(Law3/e0;Lkotlin/jvm/functions/Function1;)V", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class BaseComponentsKt {
    public static final <T> void sendEvent(T t14, @NotNull InterfaceC5595d0<T> flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        flow.mo25601h(t14);
    }

    public static final <T> void setState(@NotNull InterfaceC5597e0<T> state, @NotNull Function1<? super T, ? extends T> reducer) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        state.setValue(reducer.invoke(state.getValue()));
    }
}
