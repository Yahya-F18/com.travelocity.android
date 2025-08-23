package p378kc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesFileUploadValidationFragment.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001a\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001d\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lkc/zc;", "Lma/m0;", "", "__typename", "Lkc/oc;", "affiliatesFileFormatValidation", "Lkc/sc;", "affiliatesFileSizeValidation", "Lkc/hv;", "affiliatesVideoDimensionsValidation", "Lkc/mv;", "affiliatesVideoLengthValidation", "Lkc/zu;", "affiliatesVideoAspectRatioValidation", "<init>", "(Ljava/lang/String;Lkc/oc;Lkc/sc;Lkc/hv;Lkc/mv;Lkc/zu;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", "Lkc/oc;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkc/oc;", "Lkc/sc;", "b", "()Lkc/sc;", "g", "Lkc/hv;", "()Lkc/hv;", "h", "Lkc/mv;", "()Lkc/mv;", "i", "Lkc/zu;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkc/zu;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.zc, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesFileUploadValidationFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final AffiliatesFileFormatValidation affiliatesFileFormatValidation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final AffiliatesFileSizeValidation affiliatesFileSizeValidation;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final AffiliatesVideoDimensionsValidation affiliatesVideoDimensionsValidation;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final AffiliatesVideoLengthValidation affiliatesVideoLengthValidation;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final AffiliatesVideoAspectRatioValidation affiliatesVideoAspectRatioValidation;

    public AffiliatesFileUploadValidationFragment(@NotNull String __typename, AffiliatesFileFormatValidation affiliatesFileFormatValidation, AffiliatesFileSizeValidation affiliatesFileSizeValidation, AffiliatesVideoDimensionsValidation affiliatesVideoDimensionsValidation, AffiliatesVideoLengthValidation affiliatesVideoLengthValidation, AffiliatesVideoAspectRatioValidation affiliatesVideoAspectRatioValidation) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.affiliatesFileFormatValidation = affiliatesFileFormatValidation;
        this.affiliatesFileSizeValidation = affiliatesFileSizeValidation;
        this.affiliatesVideoDimensionsValidation = affiliatesVideoDimensionsValidation;
        this.affiliatesVideoLengthValidation = affiliatesVideoLengthValidation;
        this.affiliatesVideoAspectRatioValidation = affiliatesVideoAspectRatioValidation;
    }

    /* renamed from: a, reason: from getter */
    public final AffiliatesFileFormatValidation getAffiliatesFileFormatValidation() {
        return this.affiliatesFileFormatValidation;
    }

    /* renamed from: b, reason: from getter */
    public final AffiliatesFileSizeValidation getAffiliatesFileSizeValidation() {
        return this.affiliatesFileSizeValidation;
    }

    /* renamed from: c, reason: from getter */
    public final AffiliatesVideoAspectRatioValidation getAffiliatesVideoAspectRatioValidation() {
        return this.affiliatesVideoAspectRatioValidation;
    }

    /* renamed from: d, reason: from getter */
    public final AffiliatesVideoDimensionsValidation getAffiliatesVideoDimensionsValidation() {
        return this.affiliatesVideoDimensionsValidation;
    }

    /* renamed from: e, reason: from getter */
    public final AffiliatesVideoLengthValidation getAffiliatesVideoLengthValidation() {
        return this.affiliatesVideoLengthValidation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesFileUploadValidationFragment)) {
            return false;
        }
        AffiliatesFileUploadValidationFragment affiliatesFileUploadValidationFragment = (AffiliatesFileUploadValidationFragment) other;
        return Intrinsics.m123810e(this.__typename, affiliatesFileUploadValidationFragment.__typename) && Intrinsics.m123810e(this.affiliatesFileFormatValidation, affiliatesFileUploadValidationFragment.affiliatesFileFormatValidation) && Intrinsics.m123810e(this.affiliatesFileSizeValidation, affiliatesFileUploadValidationFragment.affiliatesFileSizeValidation) && Intrinsics.m123810e(this.affiliatesVideoDimensionsValidation, affiliatesFileUploadValidationFragment.affiliatesVideoDimensionsValidation) && Intrinsics.m123810e(this.affiliatesVideoLengthValidation, affiliatesFileUploadValidationFragment.affiliatesVideoLengthValidation) && Intrinsics.m123810e(this.affiliatesVideoAspectRatioValidation, affiliatesFileUploadValidationFragment.affiliatesVideoAspectRatioValidation);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        AffiliatesFileFormatValidation affiliatesFileFormatValidation = this.affiliatesFileFormatValidation;
        int iHashCode2 = (iHashCode + (affiliatesFileFormatValidation == null ? 0 : affiliatesFileFormatValidation.hashCode())) * 31;
        AffiliatesFileSizeValidation affiliatesFileSizeValidation = this.affiliatesFileSizeValidation;
        int iHashCode3 = (iHashCode2 + (affiliatesFileSizeValidation == null ? 0 : affiliatesFileSizeValidation.hashCode())) * 31;
        AffiliatesVideoDimensionsValidation affiliatesVideoDimensionsValidation = this.affiliatesVideoDimensionsValidation;
        int iHashCode4 = (iHashCode3 + (affiliatesVideoDimensionsValidation == null ? 0 : affiliatesVideoDimensionsValidation.hashCode())) * 31;
        AffiliatesVideoLengthValidation affiliatesVideoLengthValidation = this.affiliatesVideoLengthValidation;
        int iHashCode5 = (iHashCode4 + (affiliatesVideoLengthValidation == null ? 0 : affiliatesVideoLengthValidation.hashCode())) * 31;
        AffiliatesVideoAspectRatioValidation affiliatesVideoAspectRatioValidation = this.affiliatesVideoAspectRatioValidation;
        return iHashCode5 + (affiliatesVideoAspectRatioValidation != null ? affiliatesVideoAspectRatioValidation.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AffiliatesFileUploadValidationFragment(__typename=" + this.__typename + ", affiliatesFileFormatValidation=" + this.affiliatesFileFormatValidation + ", affiliatesFileSizeValidation=" + this.affiliatesFileSizeValidation + ", affiliatesVideoDimensionsValidation=" + this.affiliatesVideoDimensionsValidation + ", affiliatesVideoLengthValidation=" + this.affiliatesVideoLengthValidation + ", affiliatesVideoAspectRatioValidation=" + this.affiliatesVideoAspectRatioValidation + ")";
    }
}
