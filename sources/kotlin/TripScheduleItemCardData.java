package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import db0.TripsUIPlannedItemCardBadge;
import db0.TripsUIScheduleItemCardSheet;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p60.TripsUIExternalRating;
import t50.TripsUIEnrichedSecondary;
import t50.TripsUITertiaryButton;

/* compiled from: SelectPlanBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b+\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b&\u0010/R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010\"\u001a\u0004\b*\u0010\u0019R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b,\u00108R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b0\u0010;R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b1\u0010>¨\u0006?"}, m122960d2 = {"Lyw2/p0;", "", "", "background", "Ldb0/j;", "badge", "Lk50/c;", "clickstreamAnalytics", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lke/c2;", "logo", "media", "primary", "Lp60/p0;", "rating", "Ldb0/h0;", "scheduleItemAction", "", "Lt50/r2;", "secondaries", "Lt50/p4;", "trailingButton", "<init>", "(Ljava/lang/String;Ldb0/j;Lk50/c;Ljava/lang/String;Lke/c2;Lke/c2;Ljava/lang/String;Lp60/p0;Ldb0/h0;Ljava/util/List;Lt50/p4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldb0/j;", "()Ldb0/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lk50/c;", "getClickstreamAnalytics", "()Lk50/c;", "d", "getIdentifier", "e", "Lke/c2;", "getLogo", "()Lke/c2;", PhoneLaunchActivity.TAG, "g", "h", "Lp60/p0;", "getRating", "()Lp60/p0;", "i", "Ldb0/h0;", "()Ldb0/h0;", "j", "Ljava/util/List;", "()Ljava/util/List;", "k", "Lt50/p4;", "()Lt50/p4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yw2.p0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TripScheduleItemCardData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String background;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsUIPlannedItemCardBadge badge;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final TripsUIClickstreamAnalytics clickstreamAnalytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String identifier;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Image logo;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Image media;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final TripsUIExternalRating rating;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final TripsUIScheduleItemCardSheet scheduleItemAction;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TripsUIEnrichedSecondary> secondaries;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final TripsUITertiaryButton trailingButton;

    public TripScheduleItemCardData(@NotNull String background, @NotNull TripsUIPlannedItemCardBadge badge, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics, @NotNull String identifier, Image image, Image image2, @NotNull String primary, TripsUIExternalRating tripsUIExternalRating, TripsUIScheduleItemCardSheet tripsUIScheduleItemCardSheet, @NotNull List<TripsUIEnrichedSecondary> secondaries, TripsUITertiaryButton tripsUITertiaryButton) {
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(badge, "badge");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        this.background = background;
        this.badge = badge;
        this.clickstreamAnalytics = tripsUIClickstreamAnalytics;
        this.identifier = identifier;
        this.logo = image;
        this.media = image2;
        this.primary = primary;
        this.rating = tripsUIExternalRating;
        this.scheduleItemAction = tripsUIScheduleItemCardSheet;
        this.secondaries = secondaries;
        this.trailingButton = tripsUITertiaryButton;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getBackground() {
        return this.background;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TripsUIPlannedItemCardBadge getBadge() {
        return this.badge;
    }

    /* renamed from: c, reason: from getter */
    public final Image getMedia() {
        return this.media;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: e, reason: from getter */
    public final TripsUIScheduleItemCardSheet getScheduleItemAction() {
        return this.scheduleItemAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripScheduleItemCardData)) {
            return false;
        }
        TripScheduleItemCardData tripScheduleItemCardData = (TripScheduleItemCardData) other;
        return Intrinsics.m123810e(this.background, tripScheduleItemCardData.background) && Intrinsics.m123810e(this.badge, tripScheduleItemCardData.badge) && Intrinsics.m123810e(this.clickstreamAnalytics, tripScheduleItemCardData.clickstreamAnalytics) && Intrinsics.m123810e(this.identifier, tripScheduleItemCardData.identifier) && Intrinsics.m123810e(this.logo, tripScheduleItemCardData.logo) && Intrinsics.m123810e(this.media, tripScheduleItemCardData.media) && Intrinsics.m123810e(this.primary, tripScheduleItemCardData.primary) && Intrinsics.m123810e(this.rating, tripScheduleItemCardData.rating) && Intrinsics.m123810e(this.scheduleItemAction, tripScheduleItemCardData.scheduleItemAction) && Intrinsics.m123810e(this.secondaries, tripScheduleItemCardData.secondaries) && Intrinsics.m123810e(this.trailingButton, tripScheduleItemCardData.trailingButton);
    }

    @NotNull
    /* renamed from: f */
    public final List<TripsUIEnrichedSecondary> m270875f() {
        return this.secondaries;
    }

    /* renamed from: g, reason: from getter */
    public final TripsUITertiaryButton getTrailingButton() {
        return this.trailingButton;
    }

    public int hashCode() {
        int iHashCode = ((this.background.hashCode() * 31) + this.badge.hashCode()) * 31;
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = this.clickstreamAnalytics;
        int iHashCode2 = (((iHashCode + (tripsUIClickstreamAnalytics == null ? 0 : tripsUIClickstreamAnalytics.hashCode())) * 31) + this.identifier.hashCode()) * 31;
        Image image = this.logo;
        int iHashCode3 = (iHashCode2 + (image == null ? 0 : image.hashCode())) * 31;
        Image image2 = this.media;
        int iHashCode4 = (((iHashCode3 + (image2 == null ? 0 : image2.hashCode())) * 31) + this.primary.hashCode()) * 31;
        TripsUIExternalRating tripsUIExternalRating = this.rating;
        int iHashCode5 = (iHashCode4 + (tripsUIExternalRating == null ? 0 : tripsUIExternalRating.hashCode())) * 31;
        TripsUIScheduleItemCardSheet tripsUIScheduleItemCardSheet = this.scheduleItemAction;
        int iHashCode6 = (((iHashCode5 + (tripsUIScheduleItemCardSheet == null ? 0 : tripsUIScheduleItemCardSheet.hashCode())) * 31) + this.secondaries.hashCode()) * 31;
        TripsUITertiaryButton tripsUITertiaryButton = this.trailingButton;
        return iHashCode6 + (tripsUITertiaryButton != null ? tripsUITertiaryButton.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripScheduleItemCardData(background=" + this.background + ", badge=" + this.badge + ", clickstreamAnalytics=" + this.clickstreamAnalytics + ", identifier=" + this.identifier + ", logo=" + this.logo + ", media=" + this.media + ", primary=" + this.primary + ", rating=" + this.rating + ", scheduleItemAction=" + this.scheduleItemAction + ", secondaries=" + this.secondaries + ", trailingButton=" + this.trailingButton + ")";
    }

    public /* synthetic */ TripScheduleItemCardData(String str, TripsUIPlannedItemCardBadge tripsUIPlannedItemCardBadge, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics, String str2, Image image, Image image2, String str3, TripsUIExternalRating tripsUIExternalRating, TripsUIScheduleItemCardSheet tripsUIScheduleItemCardSheet, List list, TripsUITertiaryButton tripsUITertiaryButton, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, tripsUIPlannedItemCardBadge, (i14 & 4) != 0 ? null : tripsUIClickstreamAnalytics, str2, (i14 & 16) != 0 ? null : image, (i14 & 32) != 0 ? null : image2, str3, (i14 & 128) != 0 ? null : tripsUIExternalRating, (i14 & 256) != 0 ? null : tripsUIScheduleItemCardSheet, list, (i14 & 1024) != 0 ? null : tripsUITertiaryButton);
    }
}
