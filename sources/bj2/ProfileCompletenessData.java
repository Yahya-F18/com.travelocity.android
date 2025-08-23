package bj2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.UniversalProfileAccountTakeOverWidgetRequestInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileCompletenessData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u0016\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lbj2/a0;", "", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "primaryButtonText", "secondaryButtonText", "Lmd0/cs4;", "accountTakeOverWidgetRequestInput", "Lbj2/b;", "profileCompletenessAnalyticsData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/cs4;Lbj2/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/cs4;", "()Lmd0/cs4;", PhoneLaunchActivity.TAG, "Lbj2/b;", "getProfileCompletenessAnalyticsData", "()Lbj2/b;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bj2.a0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ProfileCompletenessData {

    /* renamed from: g */
    public static final int f34789g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String subtitle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String primaryButtonText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String secondaryButtonText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileAccountTakeOverWidgetRequestInput accountTakeOverWidgetRequestInput;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final ProfileCompletenessAnalyticsData profileCompletenessAnalyticsData;

    public ProfileCompletenessData(String str, String str2, String str3, String str4, @NotNull UniversalProfileAccountTakeOverWidgetRequestInput accountTakeOverWidgetRequestInput, @NotNull ProfileCompletenessAnalyticsData profileCompletenessAnalyticsData) {
        Intrinsics.checkNotNullParameter(accountTakeOverWidgetRequestInput, "accountTakeOverWidgetRequestInput");
        Intrinsics.checkNotNullParameter(profileCompletenessAnalyticsData, "profileCompletenessAnalyticsData");
        this.title = str;
        this.subtitle = str2;
        this.primaryButtonText = str3;
        this.secondaryButtonText = str4;
        this.accountTakeOverWidgetRequestInput = accountTakeOverWidgetRequestInput;
        this.profileCompletenessAnalyticsData = profileCompletenessAnalyticsData;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final UniversalProfileAccountTakeOverWidgetRequestInput getAccountTakeOverWidgetRequestInput() {
        return this.accountTakeOverWidgetRequestInput;
    }

    /* renamed from: b, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    /* renamed from: c, reason: from getter */
    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    /* renamed from: d, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileCompletenessData)) {
            return false;
        }
        ProfileCompletenessData profileCompletenessData = (ProfileCompletenessData) other;
        return Intrinsics.m123810e(this.title, profileCompletenessData.title) && Intrinsics.m123810e(this.subtitle, profileCompletenessData.subtitle) && Intrinsics.m123810e(this.primaryButtonText, profileCompletenessData.primaryButtonText) && Intrinsics.m123810e(this.secondaryButtonText, profileCompletenessData.secondaryButtonText) && Intrinsics.m123810e(this.accountTakeOverWidgetRequestInput, profileCompletenessData.accountTakeOverWidgetRequestInput) && Intrinsics.m123810e(this.profileCompletenessAnalyticsData, profileCompletenessData.profileCompletenessAnalyticsData);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.primaryButtonText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.secondaryButtonText;
        return ((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.accountTakeOverWidgetRequestInput.hashCode()) * 31) + this.profileCompletenessAnalyticsData.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProfileCompletenessData(title=" + this.title + ", subtitle=" + this.subtitle + ", primaryButtonText=" + this.primaryButtonText + ", secondaryButtonText=" + this.secondaryButtonText + ", accountTakeOverWidgetRequestInput=" + this.accountTakeOverWidgetRequestInput + ", profileCompletenessAnalyticsData=" + this.profileCompletenessAnalyticsData + ")";
    }
}
