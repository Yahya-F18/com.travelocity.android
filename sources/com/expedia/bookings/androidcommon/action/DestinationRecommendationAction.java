package com.expedia.bookings.androidcommon.action;

import c02.AbstractC7318s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationRecommendationAction.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/DestinationRecommendationAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "Lc02/s;", "interaction", "<init>", "(Lc02/s;)V", "Lc02/s;", "getInteraction", "()Lc02/s;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DestinationRecommendationAction implements NavigateFromStorefrontAction {
    public static final int $stable = AbstractC7318s.f37963a;

    @NotNull
    private final AbstractC7318s interaction;

    public DestinationRecommendationAction(@NotNull AbstractC7318s interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.interaction = interaction;
    }

    @NotNull
    public final AbstractC7318s getInteraction() {
        return this.interaction;
    }
}
