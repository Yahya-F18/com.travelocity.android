package com.expedia.bookings.androidcommon.action;

import im1.InterfaceC34928d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchAction.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/MerchAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "Lim1/d;", "merchTileAction", "", "isHero", "<init>", "(Lim1/d;Z)V", "component1", "()Lim1/d;", "component2", "()Z", "copy", "(Lim1/d;Z)Lcom/expedia/bookings/androidcommon/action/MerchAction;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lim1/d;", "getMerchTileAction", "Z", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MerchAction implements NavigateFromStorefrontAction {
    public static final int $stable = 8;
    private final boolean isHero;

    @NotNull
    private final InterfaceC34928d merchTileAction;

    public MerchAction(@NotNull InterfaceC34928d merchTileAction, boolean z14) {
        Intrinsics.checkNotNullParameter(merchTileAction, "merchTileAction");
        this.merchTileAction = merchTileAction;
        this.isHero = z14;
    }

    public static /* synthetic */ MerchAction copy$default(MerchAction merchAction, InterfaceC34928d interfaceC34928d, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC34928d = merchAction.merchTileAction;
        }
        if ((i14 & 2) != 0) {
            z14 = merchAction.isHero;
        }
        return merchAction.copy(interfaceC34928d, z14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final InterfaceC34928d getMerchTileAction() {
        return this.merchTileAction;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsHero() {
        return this.isHero;
    }

    @NotNull
    public final MerchAction copy(@NotNull InterfaceC34928d merchTileAction, boolean isHero) {
        Intrinsics.checkNotNullParameter(merchTileAction, "merchTileAction");
        return new MerchAction(merchTileAction, isHero);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MerchAction)) {
            return false;
        }
        MerchAction merchAction = (MerchAction) other;
        return Intrinsics.m123810e(this.merchTileAction, merchAction.merchTileAction) && this.isHero == merchAction.isHero;
    }

    @NotNull
    public final InterfaceC34928d getMerchTileAction() {
        return this.merchTileAction;
    }

    public int hashCode() {
        return (this.merchTileAction.hashCode() * 31) + Boolean.hashCode(this.isHero);
    }

    public final boolean isHero() {
        return this.isHero;
    }

    @NotNull
    public String toString() {
        return "MerchAction(merchTileAction=" + this.merchTileAction + ", isHero=" + this.isHero + ")";
    }
}
