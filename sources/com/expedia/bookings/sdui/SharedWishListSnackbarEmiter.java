package com.expedia.bookings.sdui;

import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: SharedWishListSnackbarEmiter.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/sdui/SharedWishListSnackbarEmiter;", "", "<init>", "()V", "", "value", "", "updateData", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/d0;", "_wishlistSnackbar", "Law3/d0;", "Law3/i0;", "wishlistSnackbar", "Law3/i0;", "getWishlistSnackbar", "()Law3/i0;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SharedWishListSnackbarEmiter {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<String> _wishlistSnackbar;

    @NotNull
    private final InterfaceC5605i0<String> wishlistSnackbar;

    public SharedWishListSnackbarEmiter() {
        InterfaceC5595d0<String> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 6, null);
        this._wishlistSnackbar = interfaceC5595d0M25715b;
        this.wishlistSnackbar = C5608k.m25676a(interfaceC5595d0M25715b);
    }

    @NotNull
    public final InterfaceC5605i0<String> getWishlistSnackbar() {
        return this.wishlistSnackbar;
    }

    public final Object updateData(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Object objEmit = this._wishlistSnackbar.emit(str, continuation);
        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
    }
}
