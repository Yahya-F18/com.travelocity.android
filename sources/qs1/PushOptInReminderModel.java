package qs1;

import as1.AnalyticsUiState;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PushOptInReminderModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%¨\u0006*"}, m122960d2 = {"Lqs1/z;", "", "", "title", GrowthMobileProviderImpl.MESSAGE, "imageUrl", "dismissText", "enableText", "Las1/c;", "impressionAnalytics", "enableClickAnalytics", "dismissClickAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Las1/c;Las1/c;Las1/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getTitle", "b", "getMessage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getImageUrl", "d", "getDismissText", "e", "getEnableText", PhoneLaunchActivity.TAG, "Las1/c;", "getImpressionAnalytics", "()Las1/c;", "g", "getEnableClickAnalytics", "h", "getDismissClickAnalytics", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qs1.z, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PushOptInReminderModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String imageUrl;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dismissText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String enableText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState impressionAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState enableClickAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState dismissClickAnalytics;

    public PushOptInReminderModel(@NotNull String title, @NotNull String message, @NotNull String imageUrl, @NotNull String dismissText, @NotNull String enableText, AnalyticsUiState analyticsUiState, AnalyticsUiState analyticsUiState2, AnalyticsUiState analyticsUiState3) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(dismissText, "dismissText");
        Intrinsics.checkNotNullParameter(enableText, "enableText");
        this.title = title;
        this.message = message;
        this.imageUrl = imageUrl;
        this.dismissText = dismissText;
        this.enableText = enableText;
        this.impressionAnalytics = analyticsUiState;
        this.enableClickAnalytics = analyticsUiState2;
        this.dismissClickAnalytics = analyticsUiState3;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PushOptInReminderModel)) {
            return false;
        }
        PushOptInReminderModel pushOptInReminderModel = (PushOptInReminderModel) other;
        return Intrinsics.m123810e(this.title, pushOptInReminderModel.title) && Intrinsics.m123810e(this.message, pushOptInReminderModel.message) && Intrinsics.m123810e(this.imageUrl, pushOptInReminderModel.imageUrl) && Intrinsics.m123810e(this.dismissText, pushOptInReminderModel.dismissText) && Intrinsics.m123810e(this.enableText, pushOptInReminderModel.enableText) && Intrinsics.m123810e(this.impressionAnalytics, pushOptInReminderModel.impressionAnalytics) && Intrinsics.m123810e(this.enableClickAnalytics, pushOptInReminderModel.enableClickAnalytics) && Intrinsics.m123810e(this.dismissClickAnalytics, pushOptInReminderModel.dismissClickAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.imageUrl.hashCode()) * 31) + this.dismissText.hashCode()) * 31) + this.enableText.hashCode()) * 31;
        AnalyticsUiState analyticsUiState = this.impressionAnalytics;
        int iHashCode2 = (iHashCode + (analyticsUiState == null ? 0 : analyticsUiState.hashCode())) * 31;
        AnalyticsUiState analyticsUiState2 = this.enableClickAnalytics;
        int iHashCode3 = (iHashCode2 + (analyticsUiState2 == null ? 0 : analyticsUiState2.hashCode())) * 31;
        AnalyticsUiState analyticsUiState3 = this.dismissClickAnalytics;
        return iHashCode3 + (analyticsUiState3 != null ? analyticsUiState3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PushOptInReminderModel(title=" + this.title + ", message=" + this.message + ", imageUrl=" + this.imageUrl + ", dismissText=" + this.dismissText + ", enableText=" + this.enableText + ", impressionAnalytics=" + this.impressionAnalytics + ", enableClickAnalytics=" + this.enableClickAnalytics + ", dismissClickAnalytics=" + this.dismissClickAnalytics + ")";
    }
}
