package com.expedia.bookings.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.InterfaceC80856x;

/* compiled from: ObserverExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a+\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "T", "Lws3/x;", "t", "", "safeOnNext", "(Lws3/x;Ljava/lang/Object;)V", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ObserverExtensionsKt {
    public static final <T> void safeOnNext(@NotNull InterfaceC80856x<T> interfaceC80856x, T t14) {
        Intrinsics.checkNotNullParameter(interfaceC80856x, "<this>");
        if (t14 != null) {
            interfaceC80856x.onNext(t14);
        }
    }
}
