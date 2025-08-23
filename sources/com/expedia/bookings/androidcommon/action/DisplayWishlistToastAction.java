package com.expedia.bookings.androidcommon.action;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p183dn.WishlistToast;

/* compiled from: DisplayWishlistToastAction.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/DisplayWishlistToastAction;", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "Ldn/g9;", "wishlistToast", "Lkotlin/Function0;", "", "actionLink", "<init>", "(Ldn/g9;Lkotlin/jvm/functions/Function0;)V", "Ldn/g9;", "getWishlistToast", "()Ldn/g9;", "Lkotlin/jvm/functions/Function0;", "getActionLink", "()Lkotlin/jvm/functions/Function0;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DisplayWishlistToastAction implements StorefrontAction {
    public static final int $stable = 8;
    private final Function0<Unit> actionLink;

    @NotNull
    private final WishlistToast wishlistToast;

    public DisplayWishlistToastAction(@NotNull WishlistToast wishlistToast, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(wishlistToast, "wishlistToast");
        this.wishlistToast = wishlistToast;
        this.actionLink = function0;
    }

    public final Function0<Unit> getActionLink() {
        return this.actionLink;
    }

    @NotNull
    public final WishlistToast getWishlistToast() {
        return this.wishlistToast;
    }

    public /* synthetic */ DisplayWishlistToastAction(WishlistToast wishlistToast, Function0 function0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(wishlistToast, (i14 & 2) != 0 ? null : function0);
    }
}
