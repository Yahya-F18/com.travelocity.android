package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.UiBanner;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesGenerateVideoUploadUrlFailureResponse;
import p378kc.AffiliatesGenerateVideoUploadUrlSuccessResponse;
import p378kc.AffiliatesSubmitVideoFailureResponse;
import p378kc.AffiliatesSubmitVideoSuccessResponse;

/* compiled from: AffiliateUploadVideoViewModel.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011Jb\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u001d\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\"\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b+\u0010-\u001a\u0004\b)\u0010.R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b \u0010/\u001a\u0004\b&\u00100¨\u00061"}, m122960d2 = {"Lrj1/a;", "", "", "uploadReference", "Lkc/mr;", "submitVideoSuccessResponse", "", "isLoading", "Lke/h3;", "error", "Lkc/ar;", "submitVideoFailureResponse", "Lkc/kd;", "generateVideoUploadUrlSuccessResponse", "Lkc/fd;", "generateVideoUploadUrlFailureResponse", "<init>", "(Ljava/lang/String;Lkc/mr;ZLke/h3;Lkc/ar;Lkc/kd;Lkc/fd;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lkc/mr;ZLke/h3;Lkc/ar;Lkc/kd;Lkc/fd;)Lrj1/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "h", "b", "Lkc/mr;", "g", "()Lkc/mr;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "i", "()Z", "d", "Lke/h3;", "()Lke/h3;", "e", "Lkc/ar;", PhoneLaunchActivity.TAG, "()Lkc/ar;", "Lkc/kd;", "()Lkc/kd;", "Lkc/fd;", "()Lkc/fd;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rj1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AffiliateUploadVideo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String uploadReference;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final AffiliatesSubmitVideoSuccessResponse submitVideoSuccessResponse;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isLoading;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final UiBanner error;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final AffiliatesSubmitVideoFailureResponse submitVideoFailureResponse;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final AffiliatesGenerateVideoUploadUrlSuccessResponse generateVideoUploadUrlSuccessResponse;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final AffiliatesGenerateVideoUploadUrlFailureResponse generateVideoUploadUrlFailureResponse;

    public AffiliateUploadVideo() {
        this(null, null, false, null, null, null, null, 127, null);
    }

    /* renamed from: b */
    public static /* synthetic */ AffiliateUploadVideo m204861b(AffiliateUploadVideo affiliateUploadVideo, String str, AffiliatesSubmitVideoSuccessResponse affiliatesSubmitVideoSuccessResponse, boolean z14, UiBanner uiBanner, AffiliatesSubmitVideoFailureResponse affiliatesSubmitVideoFailureResponse, AffiliatesGenerateVideoUploadUrlSuccessResponse affiliatesGenerateVideoUploadUrlSuccessResponse, AffiliatesGenerateVideoUploadUrlFailureResponse affiliatesGenerateVideoUploadUrlFailureResponse, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = affiliateUploadVideo.uploadReference;
        }
        if ((i14 & 2) != 0) {
            affiliatesSubmitVideoSuccessResponse = affiliateUploadVideo.submitVideoSuccessResponse;
        }
        if ((i14 & 4) != 0) {
            z14 = affiliateUploadVideo.isLoading;
        }
        if ((i14 & 8) != 0) {
            uiBanner = affiliateUploadVideo.error;
        }
        if ((i14 & 16) != 0) {
            affiliatesSubmitVideoFailureResponse = affiliateUploadVideo.submitVideoFailureResponse;
        }
        if ((i14 & 32) != 0) {
            affiliatesGenerateVideoUploadUrlSuccessResponse = affiliateUploadVideo.generateVideoUploadUrlSuccessResponse;
        }
        if ((i14 & 64) != 0) {
            affiliatesGenerateVideoUploadUrlFailureResponse = affiliateUploadVideo.generateVideoUploadUrlFailureResponse;
        }
        AffiliatesGenerateVideoUploadUrlSuccessResponse affiliatesGenerateVideoUploadUrlSuccessResponse2 = affiliatesGenerateVideoUploadUrlSuccessResponse;
        AffiliatesGenerateVideoUploadUrlFailureResponse affiliatesGenerateVideoUploadUrlFailureResponse2 = affiliatesGenerateVideoUploadUrlFailureResponse;
        AffiliatesSubmitVideoFailureResponse affiliatesSubmitVideoFailureResponse2 = affiliatesSubmitVideoFailureResponse;
        boolean z15 = z14;
        return affiliateUploadVideo.m204862a(str, affiliatesSubmitVideoSuccessResponse, z15, uiBanner, affiliatesSubmitVideoFailureResponse2, affiliatesGenerateVideoUploadUrlSuccessResponse2, affiliatesGenerateVideoUploadUrlFailureResponse2);
    }

    @NotNull
    /* renamed from: a */
    public final AffiliateUploadVideo m204862a(String uploadReference, AffiliatesSubmitVideoSuccessResponse submitVideoSuccessResponse, boolean isLoading, UiBanner error, AffiliatesSubmitVideoFailureResponse submitVideoFailureResponse, AffiliatesGenerateVideoUploadUrlSuccessResponse generateVideoUploadUrlSuccessResponse, AffiliatesGenerateVideoUploadUrlFailureResponse generateVideoUploadUrlFailureResponse) {
        return new AffiliateUploadVideo(uploadReference, submitVideoSuccessResponse, isLoading, error, submitVideoFailureResponse, generateVideoUploadUrlSuccessResponse, generateVideoUploadUrlFailureResponse);
    }

    /* renamed from: c, reason: from getter */
    public final UiBanner getError() {
        return this.error;
    }

    /* renamed from: d, reason: from getter */
    public final AffiliatesGenerateVideoUploadUrlFailureResponse getGenerateVideoUploadUrlFailureResponse() {
        return this.generateVideoUploadUrlFailureResponse;
    }

    /* renamed from: e, reason: from getter */
    public final AffiliatesGenerateVideoUploadUrlSuccessResponse getGenerateVideoUploadUrlSuccessResponse() {
        return this.generateVideoUploadUrlSuccessResponse;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliateUploadVideo)) {
            return false;
        }
        AffiliateUploadVideo affiliateUploadVideo = (AffiliateUploadVideo) other;
        return Intrinsics.m123810e(this.uploadReference, affiliateUploadVideo.uploadReference) && Intrinsics.m123810e(this.submitVideoSuccessResponse, affiliateUploadVideo.submitVideoSuccessResponse) && this.isLoading == affiliateUploadVideo.isLoading && Intrinsics.m123810e(this.error, affiliateUploadVideo.error) && Intrinsics.m123810e(this.submitVideoFailureResponse, affiliateUploadVideo.submitVideoFailureResponse) && Intrinsics.m123810e(this.generateVideoUploadUrlSuccessResponse, affiliateUploadVideo.generateVideoUploadUrlSuccessResponse) && Intrinsics.m123810e(this.generateVideoUploadUrlFailureResponse, affiliateUploadVideo.generateVideoUploadUrlFailureResponse);
    }

    /* renamed from: f, reason: from getter */
    public final AffiliatesSubmitVideoFailureResponse getSubmitVideoFailureResponse() {
        return this.submitVideoFailureResponse;
    }

    /* renamed from: g, reason: from getter */
    public final AffiliatesSubmitVideoSuccessResponse getSubmitVideoSuccessResponse() {
        return this.submitVideoSuccessResponse;
    }

    /* renamed from: h, reason: from getter */
    public final String getUploadReference() {
        return this.uploadReference;
    }

    public int hashCode() {
        String str = this.uploadReference;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AffiliatesSubmitVideoSuccessResponse affiliatesSubmitVideoSuccessResponse = this.submitVideoSuccessResponse;
        int iHashCode2 = (((iHashCode + (affiliatesSubmitVideoSuccessResponse == null ? 0 : affiliatesSubmitVideoSuccessResponse.hashCode())) * 31) + Boolean.hashCode(this.isLoading)) * 31;
        UiBanner uiBanner = this.error;
        int iHashCode3 = (iHashCode2 + (uiBanner == null ? 0 : uiBanner.hashCode())) * 31;
        AffiliatesSubmitVideoFailureResponse affiliatesSubmitVideoFailureResponse = this.submitVideoFailureResponse;
        int iHashCode4 = (iHashCode3 + (affiliatesSubmitVideoFailureResponse == null ? 0 : affiliatesSubmitVideoFailureResponse.hashCode())) * 31;
        AffiliatesGenerateVideoUploadUrlSuccessResponse affiliatesGenerateVideoUploadUrlSuccessResponse = this.generateVideoUploadUrlSuccessResponse;
        int iHashCode5 = (iHashCode4 + (affiliatesGenerateVideoUploadUrlSuccessResponse == null ? 0 : affiliatesGenerateVideoUploadUrlSuccessResponse.hashCode())) * 31;
        AffiliatesGenerateVideoUploadUrlFailureResponse affiliatesGenerateVideoUploadUrlFailureResponse = this.generateVideoUploadUrlFailureResponse;
        return iHashCode5 + (affiliatesGenerateVideoUploadUrlFailureResponse != null ? affiliatesGenerateVideoUploadUrlFailureResponse.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    @NotNull
    public String toString() {
        return "AffiliateUploadVideo(uploadReference=" + this.uploadReference + ", submitVideoSuccessResponse=" + this.submitVideoSuccessResponse + ", isLoading=" + this.isLoading + ", error=" + this.error + ", submitVideoFailureResponse=" + this.submitVideoFailureResponse + ", generateVideoUploadUrlSuccessResponse=" + this.generateVideoUploadUrlSuccessResponse + ", generateVideoUploadUrlFailureResponse=" + this.generateVideoUploadUrlFailureResponse + ")";
    }

    public AffiliateUploadVideo(String str, AffiliatesSubmitVideoSuccessResponse affiliatesSubmitVideoSuccessResponse, boolean z14, UiBanner uiBanner, AffiliatesSubmitVideoFailureResponse affiliatesSubmitVideoFailureResponse, AffiliatesGenerateVideoUploadUrlSuccessResponse affiliatesGenerateVideoUploadUrlSuccessResponse, AffiliatesGenerateVideoUploadUrlFailureResponse affiliatesGenerateVideoUploadUrlFailureResponse) {
        this.uploadReference = str;
        this.submitVideoSuccessResponse = affiliatesSubmitVideoSuccessResponse;
        this.isLoading = z14;
        this.error = uiBanner;
        this.submitVideoFailureResponse = affiliatesSubmitVideoFailureResponse;
        this.generateVideoUploadUrlSuccessResponse = affiliatesGenerateVideoUploadUrlSuccessResponse;
        this.generateVideoUploadUrlFailureResponse = affiliatesGenerateVideoUploadUrlFailureResponse;
    }

    public /* synthetic */ AffiliateUploadVideo(String str, AffiliatesSubmitVideoSuccessResponse affiliatesSubmitVideoSuccessResponse, boolean z14, UiBanner uiBanner, AffiliatesSubmitVideoFailureResponse affiliatesSubmitVideoFailureResponse, AffiliatesGenerateVideoUploadUrlSuccessResponse affiliatesGenerateVideoUploadUrlSuccessResponse, AffiliatesGenerateVideoUploadUrlFailureResponse affiliatesGenerateVideoUploadUrlFailureResponse, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : affiliatesSubmitVideoSuccessResponse, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? null : uiBanner, (i14 & 16) != 0 ? null : affiliatesSubmitVideoFailureResponse, (i14 & 32) != 0 ? null : affiliatesGenerateVideoUploadUrlSuccessResponse, (i14 & 64) != 0 ? null : affiliatesGenerateVideoUploadUrlFailureResponse);
    }
}
