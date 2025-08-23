package p378kc;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesPagingButton.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lkc/vk;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "disabled", MJExtensionShareKt.SHARE_TRIP_ICON_ID, "iconTitle", "Lkc/vk$a;", "action", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lkc/vk$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Boolean;", PhoneLaunchActivity.TAG, "g", "h", "Lkc/vk$a;", "b", "()Lkc/vk$a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.vk, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesPagingButton implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean disabled;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String iconId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String iconTitle;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Action action;

    /* compiled from: AffiliatesPagingButton.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lkc/vk$a;", "", "", "__typename", "Lkc/yk;", "affiliatesPagingNextAction", "Lkc/bl;", "affiliatesPagingPrevAction", "<init>", "(Ljava/lang/String;Lkc/yk;Lkc/bl;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lkc/yk;", "()Lkc/yk;", "Lkc/bl;", "()Lkc/bl;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.vk$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesPagingNextAction affiliatesPagingNextAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final AffiliatesPagingPrevAction affiliatesPagingPrevAction;

        public Action(@NotNull String __typename, AffiliatesPagingNextAction affiliatesPagingNextAction, AffiliatesPagingPrevAction affiliatesPagingPrevAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesPagingNextAction = affiliatesPagingNextAction;
            this.affiliatesPagingPrevAction = affiliatesPagingPrevAction;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesPagingNextAction getAffiliatesPagingNextAction() {
            return this.affiliatesPagingNextAction;
        }

        /* renamed from: b, reason: from getter */
        public final AffiliatesPagingPrevAction getAffiliatesPagingPrevAction() {
            return this.affiliatesPagingPrevAction;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.affiliatesPagingNextAction, action.affiliatesPagingNextAction) && Intrinsics.m123810e(this.affiliatesPagingPrevAction, action.affiliatesPagingPrevAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesPagingNextAction affiliatesPagingNextAction = this.affiliatesPagingNextAction;
            int iHashCode2 = (iHashCode + (affiliatesPagingNextAction == null ? 0 : affiliatesPagingNextAction.hashCode())) * 31;
            AffiliatesPagingPrevAction affiliatesPagingPrevAction = this.affiliatesPagingPrevAction;
            return iHashCode2 + (affiliatesPagingPrevAction != null ? affiliatesPagingPrevAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", affiliatesPagingNextAction=" + this.affiliatesPagingNextAction + ", affiliatesPagingPrevAction=" + this.affiliatesPagingPrevAction + ")";
        }
    }

    public AffiliatesPagingButton(String str, Boolean bool, @NotNull String iconId, @NotNull String iconTitle, @NotNull Action action) {
        Intrinsics.checkNotNullParameter(iconId, "iconId");
        Intrinsics.checkNotNullParameter(iconTitle, "iconTitle");
        Intrinsics.checkNotNullParameter(action, "action");
        this.accessibility = str;
        this.disabled = bool;
        this.iconId = iconId;
        this.iconTitle = iconTitle;
        this.action = action;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: c, reason: from getter */
    public final Boolean getDisabled() {
        return this.disabled;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getIconId() {
        return this.iconId;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getIconTitle() {
        return this.iconTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesPagingButton)) {
            return false;
        }
        AffiliatesPagingButton affiliatesPagingButton = (AffiliatesPagingButton) other;
        return Intrinsics.m123810e(this.accessibility, affiliatesPagingButton.accessibility) && Intrinsics.m123810e(this.disabled, affiliatesPagingButton.disabled) && Intrinsics.m123810e(this.iconId, affiliatesPagingButton.iconId) && Intrinsics.m123810e(this.iconTitle, affiliatesPagingButton.iconTitle) && Intrinsics.m123810e(this.action, affiliatesPagingButton.action);
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.disabled;
        return ((((((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31) + this.iconId.hashCode()) * 31) + this.iconTitle.hashCode()) * 31) + this.action.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesPagingButton(accessibility=" + this.accessibility + ", disabled=" + this.disabled + ", iconId=" + this.iconId + ", iconTitle=" + this.iconTitle + ", action=" + this.action + ")";
    }
}
