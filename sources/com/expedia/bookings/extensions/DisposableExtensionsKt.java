package com.expedia.bookings.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;
import xs3.InterfaceC83962c;

/* compiled from: DisposableExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lxs3/c;", "Lxs3/b;", "compositeDisposable", "", "addTo", "(Lxs3/c;Lxs3/b;)V", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DisposableExtensionsKt {
    public static final void addTo(@NotNull InterfaceC83962c interfaceC83962c, @NotNull C83961b compositeDisposable) {
        Intrinsics.checkNotNullParameter(interfaceC83962c, "<this>");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        compositeDisposable.mo25118a(interfaceC83962c);
    }
}
