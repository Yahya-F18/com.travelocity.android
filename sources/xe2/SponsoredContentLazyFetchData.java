package xe2;

import cd2.SponsoredContentCarouselLodgingData;
import cd2.SponsoredContentLodgingData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.cm3;
import org.jetbrains.annotations.NotNull;

/* compiled from: SponsoredContentLazyFetch.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\u001a\u0010\"R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010#\u001a\u0004\b\u0017\u0010$\"\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lxe2/f;", "", "", "sponsoredPrefetchContentIndex", "Lmd0/cm3;", "sponsoredContentType", "Lcd2/g3;", "sponsoredContentLodgingData", "Lcd2/f3;", "sponsoredContentCarouselData", "Lxe2/a;", "loaderState", "<init>", "(ILmd0/cm3;Lcd2/g3;Lcd2/f3;Lxe2/a;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "e", "b", "Lmd0/cm3;", "d", "()Lmd0/cm3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcd2/g3;", "()Lcd2/g3;", "Lcd2/f3;", "()Lcd2/f3;", "Lxe2/a;", "()Lxe2/a;", PhoneLaunchActivity.TAG, "(Lxe2/a;)V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xe2.f, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SponsoredContentLazyFetchData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int sponsoredPrefetchContentIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final cm3 sponsoredContentType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final SponsoredContentLodgingData sponsoredContentLodgingData;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final SponsoredContentCarouselLodgingData sponsoredContentCarouselData;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public EnumC82592a loaderState;

    public SponsoredContentLazyFetchData(int i14, @NotNull cm3 sponsoredContentType, SponsoredContentLodgingData sponsoredContentLodgingData, SponsoredContentCarouselLodgingData sponsoredContentCarouselLodgingData, @NotNull EnumC82592a loaderState) {
        Intrinsics.checkNotNullParameter(sponsoredContentType, "sponsoredContentType");
        Intrinsics.checkNotNullParameter(loaderState, "loaderState");
        this.sponsoredPrefetchContentIndex = i14;
        this.sponsoredContentType = sponsoredContentType;
        this.sponsoredContentLodgingData = sponsoredContentLodgingData;
        this.sponsoredContentCarouselData = sponsoredContentCarouselLodgingData;
        this.loaderState = loaderState;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC82592a getLoaderState() {
        return this.loaderState;
    }

    /* renamed from: b, reason: from getter */
    public final SponsoredContentCarouselLodgingData getSponsoredContentCarouselData() {
        return this.sponsoredContentCarouselData;
    }

    /* renamed from: c, reason: from getter */
    public final SponsoredContentLodgingData getSponsoredContentLodgingData() {
        return this.sponsoredContentLodgingData;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final cm3 getSponsoredContentType() {
        return this.sponsoredContentType;
    }

    /* renamed from: e, reason: from getter */
    public final int getSponsoredPrefetchContentIndex() {
        return this.sponsoredPrefetchContentIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SponsoredContentLazyFetchData)) {
            return false;
        }
        SponsoredContentLazyFetchData sponsoredContentLazyFetchData = (SponsoredContentLazyFetchData) other;
        return this.sponsoredPrefetchContentIndex == sponsoredContentLazyFetchData.sponsoredPrefetchContentIndex && this.sponsoredContentType == sponsoredContentLazyFetchData.sponsoredContentType && Intrinsics.m123810e(this.sponsoredContentLodgingData, sponsoredContentLazyFetchData.sponsoredContentLodgingData) && Intrinsics.m123810e(this.sponsoredContentCarouselData, sponsoredContentLazyFetchData.sponsoredContentCarouselData) && this.loaderState == sponsoredContentLazyFetchData.loaderState;
    }

    /* renamed from: f */
    public final void m260921f(@NotNull EnumC82592a enumC82592a) {
        Intrinsics.checkNotNullParameter(enumC82592a, "<set-?>");
        this.loaderState = enumC82592a;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.sponsoredPrefetchContentIndex) * 31) + this.sponsoredContentType.hashCode()) * 31;
        SponsoredContentLodgingData sponsoredContentLodgingData = this.sponsoredContentLodgingData;
        int iHashCode2 = (iHashCode + (sponsoredContentLodgingData == null ? 0 : sponsoredContentLodgingData.hashCode())) * 31;
        SponsoredContentCarouselLodgingData sponsoredContentCarouselLodgingData = this.sponsoredContentCarouselData;
        return ((iHashCode2 + (sponsoredContentCarouselLodgingData != null ? sponsoredContentCarouselLodgingData.hashCode() : 0)) * 31) + this.loaderState.hashCode();
    }

    @NotNull
    public String toString() {
        return "SponsoredContentLazyFetchData(sponsoredPrefetchContentIndex=" + this.sponsoredPrefetchContentIndex + ", sponsoredContentType=" + this.sponsoredContentType + ", sponsoredContentLodgingData=" + this.sponsoredContentLodgingData + ", sponsoredContentCarouselData=" + this.sponsoredContentCarouselData + ", loaderState=" + this.loaderState + ")";
    }

    public /* synthetic */ SponsoredContentLazyFetchData(int i14, cm3 cm3Var, SponsoredContentLodgingData sponsoredContentLodgingData, SponsoredContentCarouselLodgingData sponsoredContentCarouselLodgingData, EnumC82592a enumC82592a, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, cm3Var, (i15 & 4) != 0 ? null : sponsoredContentLodgingData, (i15 & 8) != 0 ? null : sponsoredContentCarouselLodgingData, (i15 & 16) != 0 ? EnumC82592a.f340905d : enumC82592a);
    }
}
