package com.expedia.bookings.androidcommon.action;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechPostPurchaseAction.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/InsurtechPostPurchaseAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "interaction", "Lcom/expedia/bookings/androidcommon/action/InsurtechPostPurchaseCardInteraction;", "<init>", "(Lcom/expedia/bookings/androidcommon/action/InsurtechPostPurchaseCardInteraction;)V", "getInteraction", "()Lcom/expedia/bookings/androidcommon/action/InsurtechPostPurchaseCardInteraction;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class InsurtechPostPurchaseAction implements NavigateFromStorefrontAction {
    public static final int $stable = 0;

    @NotNull
    private final InsurtechPostPurchaseCardInteraction interaction;

    public InsurtechPostPurchaseAction(@NotNull InsurtechPostPurchaseCardInteraction interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.interaction = interaction;
    }

    @NotNull
    public final InsurtechPostPurchaseCardInteraction getInteraction() {
        return this.interaction;
    }
}
