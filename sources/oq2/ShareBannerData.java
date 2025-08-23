package oq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareBannerData.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\n¨\u0006\u0017"}, m122960d2 = {"Loq2/a;", "", "", "trailingIconToken", "textHeader", "textSubHeader", "textShareButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oq2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ShareBannerData {

    /* renamed from: e */
    public static final int f231588e = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String trailingIconToken;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String textHeader;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String textSubHeader;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String textShareButton;

    public ShareBannerData(@NotNull String trailingIconToken, @NotNull String textHeader, @NotNull String textSubHeader, @NotNull String textShareButton) {
        Intrinsics.checkNotNullParameter(trailingIconToken, "trailingIconToken");
        Intrinsics.checkNotNullParameter(textHeader, "textHeader");
        Intrinsics.checkNotNullParameter(textSubHeader, "textSubHeader");
        Intrinsics.checkNotNullParameter(textShareButton, "textShareButton");
        this.trailingIconToken = trailingIconToken;
        this.textHeader = textHeader;
        this.textSubHeader = textSubHeader;
        this.textShareButton = textShareButton;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getTextHeader() {
        return this.textHeader;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getTextShareButton() {
        return this.textShareButton;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTextSubHeader() {
        return this.textSubHeader;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTrailingIconToken() {
        return this.trailingIconToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareBannerData)) {
            return false;
        }
        ShareBannerData shareBannerData = (ShareBannerData) other;
        return Intrinsics.m123810e(this.trailingIconToken, shareBannerData.trailingIconToken) && Intrinsics.m123810e(this.textHeader, shareBannerData.textHeader) && Intrinsics.m123810e(this.textSubHeader, shareBannerData.textSubHeader) && Intrinsics.m123810e(this.textShareButton, shareBannerData.textShareButton);
    }

    public int hashCode() {
        return (((((this.trailingIconToken.hashCode() * 31) + this.textHeader.hashCode()) * 31) + this.textSubHeader.hashCode()) * 31) + this.textShareButton.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShareBannerData(trailingIconToken=" + this.trailingIconToken + ", textHeader=" + this.textHeader + ", textSubHeader=" + this.textSubHeader + ", textShareButton=" + this.textShareButton + ")";
    }
}
