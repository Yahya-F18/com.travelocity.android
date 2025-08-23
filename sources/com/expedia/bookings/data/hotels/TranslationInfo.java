package com.expedia.bookings.data.hotels;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelReviewsScreenResponse.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/TranslationInfo;", "", "loadingTranslationText", "", "originalReviewLocale", "seeOriginalText", "translationCallToActionLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLoadingTranslationText", "()Ljava/lang/String;", "getOriginalReviewLocale", "getSeeOriginalText", "getTranslationCallToActionLabel", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TranslationInfo {

    @NotNull
    private final String loadingTranslationText;

    @NotNull
    private final String originalReviewLocale;

    @NotNull
    private final String seeOriginalText;

    @NotNull
    private final String translationCallToActionLabel;

    public TranslationInfo(@NotNull String loadingTranslationText, @NotNull String originalReviewLocale, @NotNull String seeOriginalText, @NotNull String translationCallToActionLabel) {
        Intrinsics.checkNotNullParameter(loadingTranslationText, "loadingTranslationText");
        Intrinsics.checkNotNullParameter(originalReviewLocale, "originalReviewLocale");
        Intrinsics.checkNotNullParameter(seeOriginalText, "seeOriginalText");
        Intrinsics.checkNotNullParameter(translationCallToActionLabel, "translationCallToActionLabel");
        this.loadingTranslationText = loadingTranslationText;
        this.originalReviewLocale = originalReviewLocale;
        this.seeOriginalText = seeOriginalText;
        this.translationCallToActionLabel = translationCallToActionLabel;
    }

    public static /* synthetic */ TranslationInfo copy$default(TranslationInfo translationInfo, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = translationInfo.loadingTranslationText;
        }
        if ((i14 & 2) != 0) {
            str2 = translationInfo.originalReviewLocale;
        }
        if ((i14 & 4) != 0) {
            str3 = translationInfo.seeOriginalText;
        }
        if ((i14 & 8) != 0) {
            str4 = translationInfo.translationCallToActionLabel;
        }
        return translationInfo.copy(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getLoadingTranslationText() {
        return this.loadingTranslationText;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getOriginalReviewLocale() {
        return this.originalReviewLocale;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getSeeOriginalText() {
        return this.seeOriginalText;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getTranslationCallToActionLabel() {
        return this.translationCallToActionLabel;
    }

    @NotNull
    public final TranslationInfo copy(@NotNull String loadingTranslationText, @NotNull String originalReviewLocale, @NotNull String seeOriginalText, @NotNull String translationCallToActionLabel) {
        Intrinsics.checkNotNullParameter(loadingTranslationText, "loadingTranslationText");
        Intrinsics.checkNotNullParameter(originalReviewLocale, "originalReviewLocale");
        Intrinsics.checkNotNullParameter(seeOriginalText, "seeOriginalText");
        Intrinsics.checkNotNullParameter(translationCallToActionLabel, "translationCallToActionLabel");
        return new TranslationInfo(loadingTranslationText, originalReviewLocale, seeOriginalText, translationCallToActionLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranslationInfo)) {
            return false;
        }
        TranslationInfo translationInfo = (TranslationInfo) other;
        return Intrinsics.m123810e(this.loadingTranslationText, translationInfo.loadingTranslationText) && Intrinsics.m123810e(this.originalReviewLocale, translationInfo.originalReviewLocale) && Intrinsics.m123810e(this.seeOriginalText, translationInfo.seeOriginalText) && Intrinsics.m123810e(this.translationCallToActionLabel, translationInfo.translationCallToActionLabel);
    }

    @NotNull
    public final String getLoadingTranslationText() {
        return this.loadingTranslationText;
    }

    @NotNull
    public final String getOriginalReviewLocale() {
        return this.originalReviewLocale;
    }

    @NotNull
    public final String getSeeOriginalText() {
        return this.seeOriginalText;
    }

    @NotNull
    public final String getTranslationCallToActionLabel() {
        return this.translationCallToActionLabel;
    }

    public int hashCode() {
        return (((((this.loadingTranslationText.hashCode() * 31) + this.originalReviewLocale.hashCode()) * 31) + this.seeOriginalText.hashCode()) * 31) + this.translationCallToActionLabel.hashCode();
    }

    @NotNull
    public String toString() {
        return "TranslationInfo(loadingTranslationText=" + this.loadingTranslationText + ", originalReviewLocale=" + this.originalReviewLocale + ", seeOriginalText=" + this.seeOriginalText + ", translationCallToActionLabel=" + this.translationCallToActionLabel + ")";
    }
}
