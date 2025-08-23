package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m02.InterfaceC45746d1;
import n02.InterfaceC53526a;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesCollectionCarouselAction.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/PackagesCollectionCarouselAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "Interaction", "Analytics", "Lcom/expedia/bookings/androidcommon/action/PackagesCollectionCarouselAction$Analytics;", "Lcom/expedia/bookings/androidcommon/action/PackagesCollectionCarouselAction$Interaction;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface PackagesCollectionCarouselAction extends NavigateFromStorefrontAction {

    /* compiled from: PackagesCollectionCarouselAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/PackagesCollectionCarouselAction$Analytics;", "Lcom/expedia/bookings/androidcommon/action/PackagesCollectionCarouselAction;", "Ln02/a;", "event", "<init>", "(Ln02/a;)V", "Ln02/a;", "getEvent", "()Ln02/a;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Analytics implements PackagesCollectionCarouselAction {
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

    /* compiled from: PackagesCollectionCarouselAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/PackagesCollectionCarouselAction$Interaction;", "Lcom/expedia/bookings/androidcommon/action/PackagesCollectionCarouselAction;", "Lm02/d1;", "interaction", "<init>", "(Lm02/d1;)V", "Lm02/d1;", "getInteraction", "()Lm02/d1;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Interaction implements PackagesCollectionCarouselAction {
        public static final int $stable = 8;

        @NotNull
        private final InterfaceC45746d1 interaction;

        public Interaction(@NotNull InterfaceC45746d1 interaction) {
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            this.interaction = interaction;
        }

        @NotNull
        public final InterfaceC45746d1 getInteraction() {
            return this.interaction;
        }
    }
}
