package qs1;

import as1.AnalyticsUiState;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg1.EmptyState;
import md0.ss0;
import org.jetbrains.annotations.NotNull;
import vr1.C78266c;

/* compiled from: EmptyStateModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b&\u0010\u0012R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*¨\u0006-"}, m122960d2 = {"Lqs1/h;", "", "", "title", GrowthMobileProviderImpl.MESSAGE, "imageUrl", "Lqs1/i;", "type", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "Las1/c;", "impressionAnalytics", "clickAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lqs1/i;Ljava/lang/String;Las1/c;Las1/c;)V", "Llg1/s3;", "remoteEmptyState", "(Llg1/s3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getTitle", "b", "getMessage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getImageUrl", "d", "Lqs1/i;", "getType", "()Lqs1/i;", "e", "getButtonText", PhoneLaunchActivity.TAG, "Las1/c;", "getImpressionAnalytics", "()Las1/c;", "g", "getClickAnalytics", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qs1.h, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class EmptyStateModel {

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
    public final EnumC63000i type;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String buttonText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState impressionAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState clickAnalytics;

    public EmptyStateModel(@NotNull String title, @NotNull String message, @NotNull String imageUrl, @NotNull EnumC63000i type, String str, AnalyticsUiState analyticsUiState, AnalyticsUiState analyticsUiState2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(type, "type");
        this.title = title;
        this.message = message;
        this.imageUrl = imageUrl;
        this.type = type;
        this.buttonText = str;
        this.impressionAnalytics = analyticsUiState;
        this.clickAnalytics = analyticsUiState2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmptyStateModel)) {
            return false;
        }
        EmptyStateModel emptyStateModel = (EmptyStateModel) other;
        return Intrinsics.m123810e(this.title, emptyStateModel.title) && Intrinsics.m123810e(this.message, emptyStateModel.message) && Intrinsics.m123810e(this.imageUrl, emptyStateModel.imageUrl) && this.type == emptyStateModel.type && Intrinsics.m123810e(this.buttonText, emptyStateModel.buttonText) && Intrinsics.m123810e(this.impressionAnalytics, emptyStateModel.impressionAnalytics) && Intrinsics.m123810e(this.clickAnalytics, emptyStateModel.clickAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.imageUrl.hashCode()) * 31) + this.type.hashCode()) * 31;
        String str = this.buttonText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AnalyticsUiState analyticsUiState = this.impressionAnalytics;
        int iHashCode3 = (iHashCode2 + (analyticsUiState == null ? 0 : analyticsUiState.hashCode())) * 31;
        AnalyticsUiState analyticsUiState2 = this.clickAnalytics;
        return iHashCode3 + (analyticsUiState2 != null ? analyticsUiState2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EmptyStateModel(title=" + this.title + ", message=" + this.message + ", imageUrl=" + this.imageUrl + ", type=" + this.type + ", buttonText=" + this.buttonText + ", impressionAnalytics=" + this.impressionAnalytics + ", clickAnalytics=" + this.clickAnalytics + ")";
    }

    public /* synthetic */ EmptyStateModel(String str, String str2, String str3, EnumC63000i enumC63000i, String str4, AnalyticsUiState analyticsUiState, AnalyticsUiState analyticsUiState2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, enumC63000i, (i14 & 16) != 0 ? null : str4, (i14 & 32) != 0 ? null : analyticsUiState, (i14 & 64) != 0 ? null : analyticsUiState2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EmptyStateModel(@NotNull EmptyState remoteEmptyState) {
        EnumC63000i enumC63000iM196084a;
        Intrinsics.checkNotNullParameter(remoteEmptyState, "remoteEmptyState");
        String strM245852q = C78266c.m245852q(remoteEmptyState);
        String strM245837b = C78266c.m245837b(remoteEmptyState);
        String strM245842g = C78266c.m245842g(remoteEmptyState);
        String str = strM245842g == null ? "" : strM245842g;
        ss0 emptyStateType = remoteEmptyState.getEmptyStateType();
        this(strM245852q, strM245837b, str, (emptyStateType == null || (enumC63000iM196084a = EnumC63000i.INSTANCE.m196084a(emptyStateType)) == null) ? EnumC63000i.f251360h : enumC63000iM196084a, C78266c.m245838c(remoteEmptyState), null, null, 96, null);
    }
}
