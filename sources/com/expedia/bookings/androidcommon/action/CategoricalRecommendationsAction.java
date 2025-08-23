package com.expedia.bookings.androidcommon.action;

import c02.AbstractC7318s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n02.InterfaceC53526a;
import org.jetbrains.annotations.NotNull;

/* compiled from: CategoricalRecommendationsAction.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/CategoricalRecommendationsAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "Interaction", "Analytics", "Lcom/expedia/bookings/androidcommon/action/CategoricalRecommendationsAction$Analytics;", "Lcom/expedia/bookings/androidcommon/action/CategoricalRecommendationsAction$Interaction;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface CategoricalRecommendationsAction extends NavigateFromStorefrontAction {

    /* compiled from: CategoricalRecommendationsAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/CategoricalRecommendationsAction$Analytics;", "Lcom/expedia/bookings/androidcommon/action/CategoricalRecommendationsAction;", "Ln02/a;", "event", "<init>", "(Ln02/a;)V", "Ln02/a;", "getEvent", "()Ln02/a;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Analytics implements CategoricalRecommendationsAction {
        public static final int $stable = 8;

        @NotNull
        private final InterfaceC53526a event;

        public Analytics(@NotNull InterfaceC53526a event) {
            Intrinsics.checkNotNullParameter(event, "event");
            this.event = event;
        }

        @NotNull
        public final InterfaceC53526a getEvent() {
            return this.event;
        }
    }

    /* compiled from: CategoricalRecommendationsAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/CategoricalRecommendationsAction$Interaction;", "Lcom/expedia/bookings/androidcommon/action/CategoricalRecommendationsAction;", "Lc02/s;", "interaction", "<init>", "(Lc02/s;)V", "Lc02/s;", "getInteraction", "()Lc02/s;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Interaction implements CategoricalRecommendationsAction {
        public static final int $stable = AbstractC7318s.f37963a;

        @NotNull
        private final AbstractC7318s interaction;

        public Interaction(@NotNull AbstractC7318s interaction) {
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            this.interaction = interaction;
        }

        @NotNull
        public final AbstractC7318s getInteraction() {
            return this.interaction;
        }
    }
}
