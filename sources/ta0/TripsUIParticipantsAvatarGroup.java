package ta0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIParticipantsAvatarGroup.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0017\u001d!B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lta0/v1;", "Lma/m0;", "Lta0/v1$a;", "action", "Lta0/v1$b;", "avatarGroup", "Lta0/v1$c;", "manageParticipantsAction", "<init>", "(Lta0/v1$a;Lta0/v1$b;Lta0/v1$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lta0/v1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lta0/v1$a;", "getAction$annotations", "()V", "e", "Lta0/v1$b;", "b", "()Lta0/v1$b;", PhoneLaunchActivity.TAG, "Lta0/v1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lta0/v1$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ta0.v1, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIParticipantsAvatarGroup implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Action action;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AvatarGroup avatarGroup;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final ManageParticipantsAction manageParticipantsAction;

    /* compiled from: TripsUIParticipantsAvatarGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lta0/v1$a;", "", "", "__typename", "Lke/s3;", "uiLinkAction", "<init>", "(Ljava/lang/String;Lke/s3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/s3;", "()Lke/s3;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ta0.v1$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiLinkAction uiLinkAction;

        public Action(@NotNull String __typename, @NotNull UiLinkAction uiLinkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
            this.__typename = __typename;
            this.uiLinkAction = uiLinkAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiLinkAction getUiLinkAction() {
            return this.uiLinkAction;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.uiLinkAction, action.uiLinkAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiLinkAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", uiLinkAction=" + this.uiLinkAction + ")";
        }
    }

    /* compiled from: TripsUIParticipantsAvatarGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lta0/v1$b;", "", "", "__typename", "Lta0/a;", "tripsUIAvatarGroup", "<init>", "(Ljava/lang/String;Lta0/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lta0/a;", "()Lta0/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ta0.v1$b, reason: from toString */
    public static final /* data */ class AvatarGroup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIAvatarGroup tripsUIAvatarGroup;

        public AvatarGroup(@NotNull String __typename, @NotNull TripsUIAvatarGroup tripsUIAvatarGroup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIAvatarGroup, "tripsUIAvatarGroup");
            this.__typename = __typename;
            this.tripsUIAvatarGroup = tripsUIAvatarGroup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIAvatarGroup getTripsUIAvatarGroup() {
            return this.tripsUIAvatarGroup;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AvatarGroup)) {
                return false;
            }
            AvatarGroup avatarGroup = (AvatarGroup) other;
            return Intrinsics.m123810e(this.__typename, avatarGroup.__typename) && Intrinsics.m123810e(this.tripsUIAvatarGroup, avatarGroup.tripsUIAvatarGroup);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIAvatarGroup.hashCode();
        }

        @NotNull
        public String toString() {
            return "AvatarGroup(__typename=" + this.__typename + ", tripsUIAvatarGroup=" + this.tripsUIAvatarGroup + ")";
        }
    }

    /* compiled from: TripsUIParticipantsAvatarGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lta0/v1$c;", "", "", "__typename", "Lta0/n1;", "tripsUIOpenManageParticipantsSheetAction", "<init>", "(Ljava/lang/String;Lta0/n1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lta0/n1;", "()Lta0/n1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ta0.v1$c, reason: from toString */
    public static final /* data */ class ManageParticipantsAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsUIOpenManageParticipantsSheetAction tripsUIOpenManageParticipantsSheetAction;

        public ManageParticipantsAction(@NotNull String __typename, TripsUIOpenManageParticipantsSheetAction tripsUIOpenManageParticipantsSheetAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsUIOpenManageParticipantsSheetAction = tripsUIOpenManageParticipantsSheetAction;
        }

        /* renamed from: a, reason: from getter */
        public final TripsUIOpenManageParticipantsSheetAction getTripsUIOpenManageParticipantsSheetAction() {
            return this.tripsUIOpenManageParticipantsSheetAction;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ManageParticipantsAction)) {
                return false;
            }
            ManageParticipantsAction manageParticipantsAction = (ManageParticipantsAction) other;
            return Intrinsics.m123810e(this.__typename, manageParticipantsAction.__typename) && Intrinsics.m123810e(this.tripsUIOpenManageParticipantsSheetAction, manageParticipantsAction.tripsUIOpenManageParticipantsSheetAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsUIOpenManageParticipantsSheetAction tripsUIOpenManageParticipantsSheetAction = this.tripsUIOpenManageParticipantsSheetAction;
            return iHashCode + (tripsUIOpenManageParticipantsSheetAction == null ? 0 : tripsUIOpenManageParticipantsSheetAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "ManageParticipantsAction(__typename=" + this.__typename + ", tripsUIOpenManageParticipantsSheetAction=" + this.tripsUIOpenManageParticipantsSheetAction + ")";
        }
    }

    public TripsUIParticipantsAvatarGroup(@NotNull Action action, @NotNull AvatarGroup avatarGroup, @NotNull ManageParticipantsAction manageParticipantsAction) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(avatarGroup, "avatarGroup");
        Intrinsics.checkNotNullParameter(manageParticipantsAction, "manageParticipantsAction");
        this.action = action;
        this.avatarGroup = avatarGroup;
        this.manageParticipantsAction = manageParticipantsAction;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AvatarGroup getAvatarGroup() {
        return this.avatarGroup;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ManageParticipantsAction getManageParticipantsAction() {
        return this.manageParticipantsAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIParticipantsAvatarGroup)) {
            return false;
        }
        TripsUIParticipantsAvatarGroup tripsUIParticipantsAvatarGroup = (TripsUIParticipantsAvatarGroup) other;
        return Intrinsics.m123810e(this.action, tripsUIParticipantsAvatarGroup.action) && Intrinsics.m123810e(this.avatarGroup, tripsUIParticipantsAvatarGroup.avatarGroup) && Intrinsics.m123810e(this.manageParticipantsAction, tripsUIParticipantsAvatarGroup.manageParticipantsAction);
    }

    public int hashCode() {
        return (((this.action.hashCode() * 31) + this.avatarGroup.hashCode()) * 31) + this.manageParticipantsAction.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIParticipantsAvatarGroup(action=" + this.action + ", avatarGroup=" + this.avatarGroup + ", manageParticipantsAction=" + this.manageParticipantsAction + ")";
    }
}
