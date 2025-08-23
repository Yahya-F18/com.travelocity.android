package od2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ke.ImpressionTrackingFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p519pv.PropertyListingFlexibleDateSearchCardFragment;

/* compiled from: LodgingFlexibleDateSearchData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001b\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0017\u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b\u001f\u0010#¨\u0006$"}, m122960d2 = {"Lod2/d;", "", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "", "heading", GrowthMobileProviderImpl.MESSAGE, "changeDatesButtonTitle", "Lpv/d1$a;", "changeDatesButtonClickTracking", "Lke/f2;", "impressionTracking", "<init>", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lpv/d1$a;Lke/f2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "d", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "e", "Lpv/d1$a;", "()Lpv/d1$a;", "Lke/f2;", "()Lke/f2;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: od2.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingFlexibleDateSearchData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String message;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String changeDatesButtonTitle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final PropertyListingFlexibleDateSearchCardFragment.Analytics changeDatesButtonClickTracking;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ImpressionTrackingFragment impressionTracking;

    public LodgingFlexibleDateSearchData(Icon icon, String str, String str2, String str3, PropertyListingFlexibleDateSearchCardFragment.Analytics analytics, ImpressionTrackingFragment impressionTrackingFragment) {
        this.icon = icon;
        this.heading = str;
        this.message = str2;
        this.changeDatesButtonTitle = str3;
        this.changeDatesButtonClickTracking = analytics;
        this.impressionTracking = impressionTrackingFragment;
    }

    /* renamed from: a, reason: from getter */
    public final PropertyListingFlexibleDateSearchCardFragment.Analytics getChangeDatesButtonClickTracking() {
        return this.changeDatesButtonClickTracking;
    }

    /* renamed from: b, reason: from getter */
    public final String getChangeDatesButtonTitle() {
        return this.changeDatesButtonTitle;
    }

    /* renamed from: c, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: d, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: e, reason: from getter */
    public final ImpressionTrackingFragment getImpressionTracking() {
        return this.impressionTracking;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingFlexibleDateSearchData)) {
            return false;
        }
        LodgingFlexibleDateSearchData lodgingFlexibleDateSearchData = (LodgingFlexibleDateSearchData) other;
        return Intrinsics.m123810e(this.icon, lodgingFlexibleDateSearchData.icon) && Intrinsics.m123810e(this.heading, lodgingFlexibleDateSearchData.heading) && Intrinsics.m123810e(this.message, lodgingFlexibleDateSearchData.message) && Intrinsics.m123810e(this.changeDatesButtonTitle, lodgingFlexibleDateSearchData.changeDatesButtonTitle) && Intrinsics.m123810e(this.changeDatesButtonClickTracking, lodgingFlexibleDateSearchData.changeDatesButtonClickTracking) && Intrinsics.m123810e(this.impressionTracking, lodgingFlexibleDateSearchData.impressionTracking);
    }

    /* renamed from: f, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        Icon icon = this.icon;
        int iHashCode = (icon == null ? 0 : icon.hashCode()) * 31;
        String str = this.heading;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.changeDatesButtonTitle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PropertyListingFlexibleDateSearchCardFragment.Analytics analytics = this.changeDatesButtonClickTracking;
        int iHashCode5 = (iHashCode4 + (analytics == null ? 0 : analytics.hashCode())) * 31;
        ImpressionTrackingFragment impressionTrackingFragment = this.impressionTracking;
        return iHashCode5 + (impressionTrackingFragment != null ? impressionTrackingFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingFlexibleDateSearchData(icon=" + this.icon + ", heading=" + this.heading + ", message=" + this.message + ", changeDatesButtonTitle=" + this.changeDatesButtonTitle + ", changeDatesButtonClickTracking=" + this.changeDatesButtonClickTracking + ", impressionTracking=" + this.impressionTracking + ")";
    }
}
