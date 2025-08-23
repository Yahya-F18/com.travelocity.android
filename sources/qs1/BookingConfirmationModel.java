package qs1;

import as1.AnalyticsUiState;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingConfirmationModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lqs1/b;", "", "", "imageUrl", "deeplink", "Lqs1/a;", "card", "Las1/c;", "impressionAnalytics", "viewReceiptClickAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lqs1/a;Las1/c;Las1/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lqs1/a;", "()Lqs1/a;", "d", "Las1/c;", "()Las1/c;", "e", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qs1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class BookingConfirmationModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String imageUrl;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deeplink;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final BookingConfirmationCardModel card;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState impressionAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState viewReceiptClickAnalytics;

    public BookingConfirmationModel(@NotNull String imageUrl, @NotNull String deeplink, BookingConfirmationCardModel bookingConfirmationCardModel, AnalyticsUiState analyticsUiState, AnalyticsUiState analyticsUiState2) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        this.imageUrl = imageUrl;
        this.deeplink = deeplink;
        this.card = bookingConfirmationCardModel;
        this.impressionAnalytics = analyticsUiState;
        this.viewReceiptClickAnalytics = analyticsUiState2;
    }

    /* renamed from: a, reason: from getter */
    public final BookingConfirmationCardModel getCard() {
        return this.card;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* renamed from: d, reason: from getter */
    public final AnalyticsUiState getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final AnalyticsUiState getViewReceiptClickAnalytics() {
        return this.viewReceiptClickAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingConfirmationModel)) {
            return false;
        }
        BookingConfirmationModel bookingConfirmationModel = (BookingConfirmationModel) other;
        return Intrinsics.m123810e(this.imageUrl, bookingConfirmationModel.imageUrl) && Intrinsics.m123810e(this.deeplink, bookingConfirmationModel.deeplink) && Intrinsics.m123810e(this.card, bookingConfirmationModel.card) && Intrinsics.m123810e(this.impressionAnalytics, bookingConfirmationModel.impressionAnalytics) && Intrinsics.m123810e(this.viewReceiptClickAnalytics, bookingConfirmationModel.viewReceiptClickAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((this.imageUrl.hashCode() * 31) + this.deeplink.hashCode()) * 31;
        BookingConfirmationCardModel bookingConfirmationCardModel = this.card;
        int iHashCode2 = (iHashCode + (bookingConfirmationCardModel == null ? 0 : bookingConfirmationCardModel.hashCode())) * 31;
        AnalyticsUiState analyticsUiState = this.impressionAnalytics;
        int iHashCode3 = (iHashCode2 + (analyticsUiState == null ? 0 : analyticsUiState.hashCode())) * 31;
        AnalyticsUiState analyticsUiState2 = this.viewReceiptClickAnalytics;
        return iHashCode3 + (analyticsUiState2 != null ? analyticsUiState2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingConfirmationModel(imageUrl=" + this.imageUrl + ", deeplink=" + this.deeplink + ", card=" + this.card + ", impressionAnalytics=" + this.impressionAnalytics + ", viewReceiptClickAnalytics=" + this.viewReceiptClickAnalytics + ")";
    }
}
