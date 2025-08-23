package com.expedia.bookings.apollographql.fragment;

import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SlimCard.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001:\u0004;<=>Bi\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0015J\u0082\u0001\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0013J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0013R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u0015R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b/\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b1\u0010\u0018R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b3\u0010\u001aR\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u00104\u0012\u0004\b6\u00107\u001a\u0004\b5\u0010\u001cR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00108\u001a\u0004\b9\u0010\u001eR\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010-\u001a\u0004\b:\u0010\u0015¨\u0006?"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/SlimCard;", "Lma/m0;", "", "slimCardPrimary", "", "secondaries", "tertiaries", "Lcom/expedia/bookings/apollographql/fragment/SlimCard$ImpressionTracking;", "impressionTracking", "Lcom/expedia/bookings/apollographql/fragment/SlimCard$Icon;", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/apollographql/fragment/SlimCard$Action;", "action", "Lcom/expedia/bookings/apollographql/fragment/SlimCard$ProfileAction;", "profileAction", "alertMessages", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/expedia/bookings/apollographql/fragment/SlimCard$ImpressionTracking;Lcom/expedia/bookings/apollographql/fragment/SlimCard$Icon;Lcom/expedia/bookings/apollographql/fragment/SlimCard$Action;Lcom/expedia/bookings/apollographql/fragment/SlimCard$ProfileAction;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "component4", "()Lcom/expedia/bookings/apollographql/fragment/SlimCard$ImpressionTracking;", "component5", "()Lcom/expedia/bookings/apollographql/fragment/SlimCard$Icon;", "component6", "()Lcom/expedia/bookings/apollographql/fragment/SlimCard$Action;", "component7", "()Lcom/expedia/bookings/apollographql/fragment/SlimCard$ProfileAction;", "component8", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/expedia/bookings/apollographql/fragment/SlimCard$ImpressionTracking;Lcom/expedia/bookings/apollographql/fragment/SlimCard$Icon;Lcom/expedia/bookings/apollographql/fragment/SlimCard$Action;Lcom/expedia/bookings/apollographql/fragment/SlimCard$ProfileAction;Ljava/util/List;)Lcom/expedia/bookings/apollographql/fragment/SlimCard;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSlimCardPrimary", "Ljava/util/List;", "getSecondaries", "getTertiaries", "Lcom/expedia/bookings/apollographql/fragment/SlimCard$ImpressionTracking;", "getImpressionTracking", "Lcom/expedia/bookings/apollographql/fragment/SlimCard$Icon;", "getIcon", "Lcom/expedia/bookings/apollographql/fragment/SlimCard$Action;", "getAction", "getAction$annotations", "()V", "Lcom/expedia/bookings/apollographql/fragment/SlimCard$ProfileAction;", "getProfileAction", "getAlertMessages", "ImpressionTracking", "Icon", "Action", "ProfileAction", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SlimCard implements InterfaceC46486m0 {
    private final Action action;
    private final List<String> alertMessages;
    private final Icon icon;
    private final ImpressionTracking impressionTracking;
    private final ProfileAction profileAction;
    private final List<String> secondaries;
    private final String slimCardPrimary;
    private final List<String> tertiaries;

    /* compiled from: SlimCard.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/SlimCard$Action;", "", "__typename", "", "rewardProgramAction", "Lcom/expedia/bookings/apollographql/fragment/RewardProgramAction;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/RewardProgramAction;)V", "get__typename", "()Ljava/lang/String;", "getRewardProgramAction", "()Lcom/expedia/bookings/apollographql/fragment/RewardProgramAction;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Action {

        @NotNull
        private final String __typename;
        private final RewardProgramAction rewardProgramAction;

        public Action(@NotNull String __typename, RewardProgramAction rewardProgramAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.rewardProgramAction = rewardProgramAction;
        }

        public static /* synthetic */ Action copy$default(Action action, String str, RewardProgramAction rewardProgramAction, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = action.__typename;
            }
            if ((i14 & 2) != 0) {
                rewardProgramAction = action.rewardProgramAction;
            }
            return action.copy(str, rewardProgramAction);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component2, reason: from getter */
        public final RewardProgramAction getRewardProgramAction() {
            return this.rewardProgramAction;
        }

        @NotNull
        public final Action copy(@NotNull String __typename, RewardProgramAction rewardProgramAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Action(__typename, rewardProgramAction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.rewardProgramAction, action.rewardProgramAction);
        }

        public final RewardProgramAction getRewardProgramAction() {
            return this.rewardProgramAction;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            RewardProgramAction rewardProgramAction = this.rewardProgramAction;
            return iHashCode + (rewardProgramAction == null ? 0 : rewardProgramAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", rewardProgramAction=" + this.rewardProgramAction + ")";
        }
    }

    /* compiled from: SlimCard.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/SlimCard$Icon;", "", "description", "", "id", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Icon {

        @NotNull
        private final String description;

        @NotNull
        private final String id;

        public Icon(@NotNull String description, @NotNull String id4) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(id4, "id");
            this.description = description;
            this.id = id4;
        }

        public static /* synthetic */ Icon copy$default(Icon icon, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = icon.description;
            }
            if ((i14 & 2) != 0) {
                str2 = icon.id;
            }
            return icon.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final Icon copy(@NotNull String description, @NotNull String id4) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(id4, "id");
            return new Icon(description, id4);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.description, icon.description) && Intrinsics.m123810e(this.id, icon.id);
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public int hashCode() {
            return (this.description.hashCode() * 31) + this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(description=" + this.description + ", id=" + this.id + ")";
        }
    }

    /* compiled from: SlimCard.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/SlimCard$ImpressionTracking;", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "", "event", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReferrerId", "()Ljava/lang/String;", "getEvent", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ImpressionTracking {

        @NotNull
        private final String event;

        @NotNull
        private final String referrerId;

        public ImpressionTracking(@NotNull String referrerId, @NotNull String event) {
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            Intrinsics.checkNotNullParameter(event, "event");
            this.referrerId = referrerId;
            this.event = event;
        }

        public static /* synthetic */ ImpressionTracking copy$default(ImpressionTracking impressionTracking, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = impressionTracking.referrerId;
            }
            if ((i14 & 2) != 0) {
                str2 = impressionTracking.event;
            }
            return impressionTracking.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getEvent() {
            return this.event;
        }

        @NotNull
        public final ImpressionTracking copy(@NotNull String referrerId, @NotNull String event) {
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            Intrinsics.checkNotNullParameter(event, "event");
            return new ImpressionTracking(referrerId, event);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImpressionTracking)) {
                return false;
            }
            ImpressionTracking impressionTracking = (ImpressionTracking) other;
            return Intrinsics.m123810e(this.referrerId, impressionTracking.referrerId) && Intrinsics.m123810e(this.event, impressionTracking.event);
        }

        @NotNull
        public final String getEvent() {
            return this.event;
        }

        @NotNull
        public final String getReferrerId() {
            return this.referrerId;
        }

        public int hashCode() {
            return (this.referrerId.hashCode() * 31) + this.event.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionTracking(referrerId=" + this.referrerId + ", event=" + this.event + ")";
        }
    }

    /* compiled from: SlimCard.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/SlimCard$ProfileAction;", "", "__typename", "", "passportFormAction", "Lcom/expedia/bookings/apollographql/fragment/PassportFormAction;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/PassportFormAction;)V", "get__typename", "()Ljava/lang/String;", "getPassportFormAction", "()Lcom/expedia/bookings/apollographql/fragment/PassportFormAction;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ProfileAction {

        @NotNull
        private final String __typename;
        private final PassportFormAction passportFormAction;

        public ProfileAction(@NotNull String __typename, PassportFormAction passportFormAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.passportFormAction = passportFormAction;
        }

        public static /* synthetic */ ProfileAction copy$default(ProfileAction profileAction, String str, PassportFormAction passportFormAction, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = profileAction.__typename;
            }
            if ((i14 & 2) != 0) {
                passportFormAction = profileAction.passportFormAction;
            }
            return profileAction.copy(str, passportFormAction);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component2, reason: from getter */
        public final PassportFormAction getPassportFormAction() {
            return this.passportFormAction;
        }

        @NotNull
        public final ProfileAction copy(@NotNull String __typename, PassportFormAction passportFormAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new ProfileAction(__typename, passportFormAction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProfileAction)) {
                return false;
            }
            ProfileAction profileAction = (ProfileAction) other;
            return Intrinsics.m123810e(this.__typename, profileAction.__typename) && Intrinsics.m123810e(this.passportFormAction, profileAction.passportFormAction);
        }

        public final PassportFormAction getPassportFormAction() {
            return this.passportFormAction;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PassportFormAction passportFormAction = this.passportFormAction;
            return iHashCode + (passportFormAction == null ? 0 : passportFormAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "ProfileAction(__typename=" + this.__typename + ", passportFormAction=" + this.passportFormAction + ")";
        }
    }

    public SlimCard(String str, List<String> list, List<String> list2, ImpressionTracking impressionTracking, Icon icon, Action action, ProfileAction profileAction, List<String> list3) {
        this.slimCardPrimary = str;
        this.secondaries = list;
        this.tertiaries = list2;
        this.impressionTracking = impressionTracking;
        this.icon = icon;
        this.action = action;
        this.profileAction = profileAction;
        this.alertMessages = list3;
    }

    public static /* synthetic */ SlimCard copy$default(SlimCard slimCard, String str, List list, List list2, ImpressionTracking impressionTracking, Icon icon, Action action, ProfileAction profileAction, List list3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = slimCard.slimCardPrimary;
        }
        if ((i14 & 2) != 0) {
            list = slimCard.secondaries;
        }
        if ((i14 & 4) != 0) {
            list2 = slimCard.tertiaries;
        }
        if ((i14 & 8) != 0) {
            impressionTracking = slimCard.impressionTracking;
        }
        if ((i14 & 16) != 0) {
            icon = slimCard.icon;
        }
        if ((i14 & 32) != 0) {
            action = slimCard.action;
        }
        if ((i14 & 64) != 0) {
            profileAction = slimCard.profileAction;
        }
        if ((i14 & 128) != 0) {
            list3 = slimCard.alertMessages;
        }
        ProfileAction profileAction2 = profileAction;
        List list4 = list3;
        Icon icon2 = icon;
        Action action2 = action;
        return slimCard.copy(str, list, list2, impressionTracking, icon2, action2, profileAction2, list4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getSlimCardPrimary() {
        return this.slimCardPrimary;
    }

    public final List<String> component2() {
        return this.secondaries;
    }

    public final List<String> component3() {
        return this.tertiaries;
    }

    /* renamed from: component4, reason: from getter */
    public final ImpressionTracking getImpressionTracking() {
        return this.impressionTracking;
    }

    /* renamed from: component5, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: component6, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: component7, reason: from getter */
    public final ProfileAction getProfileAction() {
        return this.profileAction;
    }

    public final List<String> component8() {
        return this.alertMessages;
    }

    @NotNull
    public final SlimCard copy(String slimCardPrimary, List<String> secondaries, List<String> tertiaries, ImpressionTracking impressionTracking, Icon icon, Action action, ProfileAction profileAction, List<String> alertMessages) {
        return new SlimCard(slimCardPrimary, secondaries, tertiaries, impressionTracking, icon, action, profileAction, alertMessages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SlimCard)) {
            return false;
        }
        SlimCard slimCard = (SlimCard) other;
        return Intrinsics.m123810e(this.slimCardPrimary, slimCard.slimCardPrimary) && Intrinsics.m123810e(this.secondaries, slimCard.secondaries) && Intrinsics.m123810e(this.tertiaries, slimCard.tertiaries) && Intrinsics.m123810e(this.impressionTracking, slimCard.impressionTracking) && Intrinsics.m123810e(this.icon, slimCard.icon) && Intrinsics.m123810e(this.action, slimCard.action) && Intrinsics.m123810e(this.profileAction, slimCard.profileAction) && Intrinsics.m123810e(this.alertMessages, slimCard.alertMessages);
    }

    public final Action getAction() {
        return this.action;
    }

    public final List<String> getAlertMessages() {
        return this.alertMessages;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final ImpressionTracking getImpressionTracking() {
        return this.impressionTracking;
    }

    public final ProfileAction getProfileAction() {
        return this.profileAction;
    }

    public final List<String> getSecondaries() {
        return this.secondaries;
    }

    public final String getSlimCardPrimary() {
        return this.slimCardPrimary;
    }

    public final List<String> getTertiaries() {
        return this.tertiaries;
    }

    public int hashCode() {
        String str = this.slimCardPrimary;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.secondaries;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.tertiaries;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ImpressionTracking impressionTracking = this.impressionTracking;
        int iHashCode4 = (iHashCode3 + (impressionTracking == null ? 0 : impressionTracking.hashCode())) * 31;
        Icon icon = this.icon;
        int iHashCode5 = (iHashCode4 + (icon == null ? 0 : icon.hashCode())) * 31;
        Action action = this.action;
        int iHashCode6 = (iHashCode5 + (action == null ? 0 : action.hashCode())) * 31;
        ProfileAction profileAction = this.profileAction;
        int iHashCode7 = (iHashCode6 + (profileAction == null ? 0 : profileAction.hashCode())) * 31;
        List<String> list3 = this.alertMessages;
        return iHashCode7 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SlimCard(slimCardPrimary=" + this.slimCardPrimary + ", secondaries=" + this.secondaries + ", tertiaries=" + this.tertiaries + ", impressionTracking=" + this.impressionTracking + ", icon=" + this.icon + ", action=" + this.action + ", profileAction=" + this.profileAction + ", alertMessages=" + this.alertMessages + ")";
    }

    @Deprecated
    public static /* synthetic */ void getAction$annotations() {
    }
}
