package nu;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.jt1;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechBanner;

/* compiled from: InsurtechUpdateProductSelectionResponse.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B3\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0016\u0010!¨\u0006\""}, m122960d2 = {"Lnu/m3;", "Lma/m0;", "", "Lnu/m3$a;", "banners", "", "insuranceContinuationToken", GrowthMobileProviderImpl.MESSAGE, "Lmd0/jt1;", "status", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lmd0/jt1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lmd0/jt1;", "()Lmd0/jt1;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nu.m3, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsurtechUpdateProductSelectionResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Banner> banners;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String insuranceContinuationToken;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String message;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final jt1 status;

    /* compiled from: InsurtechUpdateProductSelectionResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/m3$a;", "", "", "__typename", "Lku/u;", "insurtechBanner", "<init>", "(Ljava/lang/String;Lku/u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/u;", "()Lku/u;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.m3$a, reason: from toString */
    public static final /* data */ class Banner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechBanner insurtechBanner;

        public Banner(@NotNull String __typename, @NotNull InsurtechBanner insurtechBanner) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechBanner, "insurtechBanner");
            this.__typename = __typename;
            this.insurtechBanner = insurtechBanner;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechBanner getInsurtechBanner() {
            return this.insurtechBanner;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Banner)) {
                return false;
            }
            Banner banner = (Banner) other;
            return Intrinsics.m123810e(this.__typename, banner.__typename) && Intrinsics.m123810e(this.insurtechBanner, banner.insurtechBanner);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechBanner.hashCode();
        }

        @NotNull
        public String toString() {
            return "Banner(__typename=" + this.__typename + ", insurtechBanner=" + this.insurtechBanner + ")";
        }
    }

    public InsurtechUpdateProductSelectionResponse(List<Banner> list, String str, String str2, @NotNull jt1 status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.banners = list;
        this.insuranceContinuationToken = str;
        this.message = str2;
        this.status = status;
    }

    /* renamed from: a */
    public final List<Banner> m175101a() {
        return this.banners;
    }

    /* renamed from: b, reason: from getter */
    public final String getInsuranceContinuationToken() {
        return this.insuranceContinuationToken;
    }

    /* renamed from: c, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final jt1 getStatus() {
        return this.status;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechUpdateProductSelectionResponse)) {
            return false;
        }
        InsurtechUpdateProductSelectionResponse insurtechUpdateProductSelectionResponse = (InsurtechUpdateProductSelectionResponse) other;
        return Intrinsics.m123810e(this.banners, insurtechUpdateProductSelectionResponse.banners) && Intrinsics.m123810e(this.insuranceContinuationToken, insurtechUpdateProductSelectionResponse.insuranceContinuationToken) && Intrinsics.m123810e(this.message, insurtechUpdateProductSelectionResponse.message) && this.status == insurtechUpdateProductSelectionResponse.status;
    }

    public int hashCode() {
        List<Banner> list = this.banners;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.insuranceContinuationToken;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.status.hashCode();
    }

    @NotNull
    public String toString() {
        return "InsurtechUpdateProductSelectionResponse(banners=" + this.banners + ", insuranceContinuationToken=" + this.insuranceContinuationToken + ", message=" + this.message + ", status=" + this.status + ")";
    }
}
