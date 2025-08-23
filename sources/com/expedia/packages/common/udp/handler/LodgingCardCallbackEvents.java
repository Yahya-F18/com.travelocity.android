package com.expedia.packages.common.udp.handler;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import sy.RatePlan;

/* compiled from: LodgingCardInteractionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/packages/common/udp/handler/LodgingCardCallbackEvents;", "", "<init>", "()V", "ChangeRoomButtonClick", "StayDetailsLinkClick", "FooterButtonActionClick", "RoomDetailsLinkClick", "Lcom/expedia/packages/common/udp/handler/LodgingCardCallbackEvents$ChangeRoomButtonClick;", "Lcom/expedia/packages/common/udp/handler/LodgingCardCallbackEvents$FooterButtonActionClick;", "Lcom/expedia/packages/common/udp/handler/LodgingCardCallbackEvents$RoomDetailsLinkClick;", "Lcom/expedia/packages/common/udp/handler/LodgingCardCallbackEvents$StayDetailsLinkClick;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class LodgingCardCallbackEvents {
    public static final int $stable = 0;

    /* compiled from: LodgingCardInteractionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/packages/common/udp/handler/LodgingCardCallbackEvents$ChangeRoomButtonClick;", "Lcom/expedia/packages/common/udp/handler/LodgingCardCallbackEvents;", "Lsy/qt;", "ratePlan", "<init>", "(Lsy/qt;)V", "Lsy/qt;", "getRatePlan", "()Lsy/qt;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ChangeRoomButtonClick extends LodgingCardCallbackEvents {
        public static final int $stable = 8;

        @NotNull
        private final RatePlan ratePlan;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChangeRoomButtonClick(@NotNull RatePlan ratePlan) {
            super(null);
            Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
            this.ratePlan = ratePlan;
        }

        @NotNull
        public final RatePlan getRatePlan() {
            return this.ratePlan;
        }
    }

    /* compiled from: LodgingCardInteractionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/packages/common/udp/handler/LodgingCardCallbackEvents$FooterButtonActionClick;", "Lcom/expedia/packages/common/udp/handler/LodgingCardCallbackEvents;", "actionId", "", "misId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getActionId", "()Ljava/lang/String;", "getMisId", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class FooterButtonActionClick extends LodgingCardCallbackEvents {
        public static final int $stable = 0;

        @NotNull
        private final String actionId;

        @NotNull
        private final String misId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FooterButtonActionClick(@NotNull String actionId, @NotNull String misId) {
            super(null);
            Intrinsics.checkNotNullParameter(actionId, "actionId");
            Intrinsics.checkNotNullParameter(misId, "misId");
            this.actionId = actionId;
            this.misId = misId;
        }

        @NotNull
        public final String getActionId() {
            return this.actionId;
        }

        @NotNull
        public final String getMisId() {
            return this.misId;
        }
    }

    /* compiled from: LodgingCardInteractionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/packages/common/udp/handler/LodgingCardCallbackEvents$RoomDetailsLinkClick;", "Lcom/expedia/packages/common/udp/handler/LodgingCardCallbackEvents;", "Lsy/qt;", "ratePlan", "<init>", "(Lsy/qt;)V", "Lsy/qt;", "getRatePlan", "()Lsy/qt;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RoomDetailsLinkClick extends LodgingCardCallbackEvents {
        public static final int $stable = 8;

        @NotNull
        private final RatePlan ratePlan;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RoomDetailsLinkClick(@NotNull RatePlan ratePlan) {
            super(null);
            Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
            this.ratePlan = ratePlan;
        }

        @NotNull
        public final RatePlan getRatePlan() {
            return this.ratePlan;
        }
    }

    /* compiled from: LodgingCardInteractionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/packages/common/udp/handler/LodgingCardCallbackEvents$StayDetailsLinkClick;", "Lcom/expedia/packages/common/udp/handler/LodgingCardCallbackEvents;", "Loy/c1$j0;", "linkAction", "", "propertyId", "<init>", "(Loy/c1$j0;Ljava/lang/String;)V", "Loy/c1$j0;", "getLinkAction", "()Loy/c1$j0;", "Ljava/lang/String;", "getPropertyId", "()Ljava/lang/String;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class StayDetailsLinkClick extends LodgingCardCallbackEvents {
        public static final int $stable = 8;

        @NotNull
        private final LodgingCard.OnShoppingNavigateToURI linkAction;

        @NotNull
        private final String propertyId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StayDetailsLinkClick(@NotNull LodgingCard.OnShoppingNavigateToURI linkAction, @NotNull String propertyId) {
            super(null);
            Intrinsics.checkNotNullParameter(linkAction, "linkAction");
            Intrinsics.checkNotNullParameter(propertyId, "propertyId");
            this.linkAction = linkAction;
            this.propertyId = propertyId;
        }

        @NotNull
        public final LodgingCard.OnShoppingNavigateToURI getLinkAction() {
            return this.linkAction;
        }

        @NotNull
        public final String getPropertyId() {
            return this.propertyId;
        }
    }

    public /* synthetic */ LodgingCardCallbackEvents(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private LodgingCardCallbackEvents() {
    }
}
