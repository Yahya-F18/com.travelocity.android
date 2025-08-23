package lq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ak2;
import md0.zl2;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesSearchFormParams.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\b\u0081\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001cR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b \u0010#R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b!\u0010$\u001a\u0004\b\u001d\u0010%¨\u0006&"}, m122960d2 = {"Llq2/m;", "", "", "title", "", "fullScreenMode", "Lmd0/ak2;", "packageType", "useSearchLocationBFF", "Lmd0/zl2;", "pageLocation", "Llq2/f;", "paddings", "<init>", "(Ljava/lang/String;ZLmd0/ak2;ZLmd0/zl2;Llq2/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Z", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/ak2;", "()Lmd0/ak2;", "d", PhoneLaunchActivity.TAG, "Lmd0/zl2;", "()Lmd0/zl2;", "Llq2/f;", "()Llq2/f;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq2.m, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PackagesSearchFormParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean fullScreenMode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ak2 packageType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean useSearchLocationBFF;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final zl2 pageLocation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final PackageSearchFormPaddings paddings;

    public PackagesSearchFormParams() {
        this(null, false, null, false, null, null, 63, null);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getFullScreenMode() {
        return this.fullScreenMode;
    }

    /* renamed from: b, reason: from getter */
    public final ak2 getPackageType() {
        return this.packageType;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final PackageSearchFormPaddings getPaddings() {
        return this.paddings;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final zl2 getPageLocation() {
        return this.pageLocation;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesSearchFormParams)) {
            return false;
        }
        PackagesSearchFormParams packagesSearchFormParams = (PackagesSearchFormParams) other;
        return Intrinsics.m123810e(this.title, packagesSearchFormParams.title) && this.fullScreenMode == packagesSearchFormParams.fullScreenMode && this.packageType == packagesSearchFormParams.packageType && this.useSearchLocationBFF == packagesSearchFormParams.useSearchLocationBFF && this.pageLocation == packagesSearchFormParams.pageLocation && Intrinsics.m123810e(this.paddings, packagesSearchFormParams.paddings);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getUseSearchLocationBFF() {
        return this.useSearchLocationBFF;
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + Boolean.hashCode(this.fullScreenMode)) * 31;
        ak2 ak2Var = this.packageType;
        return ((((((iHashCode + (ak2Var == null ? 0 : ak2Var.hashCode())) * 31) + Boolean.hashCode(this.useSearchLocationBFF)) * 31) + this.pageLocation.hashCode()) * 31) + this.paddings.hashCode();
    }

    @NotNull
    public String toString() {
        return "PackagesSearchFormParams(title=" + this.title + ", fullScreenMode=" + this.fullScreenMode + ", packageType=" + this.packageType + ", useSearchLocationBFF=" + this.useSearchLocationBFF + ", pageLocation=" + this.pageLocation + ", paddings=" + this.paddings + ")";
    }

    public PackagesSearchFormParams(@NotNull String title, boolean z14, ak2 ak2Var, boolean z15, @NotNull zl2 pageLocation, @NotNull PackageSearchFormPaddings paddings) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(paddings, "paddings");
        this.title = title;
        this.fullScreenMode = z14;
        this.packageType = ak2Var;
        this.useSearchLocationBFF = z15;
        this.pageLocation = pageLocation;
        this.paddings = paddings;
    }

    public /* synthetic */ PackagesSearchFormParams(String str, boolean z14, ak2 ak2Var, boolean z15, zl2 zl2Var, PackageSearchFormPaddings packageSearchFormPaddings, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? null : ak2Var, (i14 & 8) != 0 ? true : z15, (i14 & 16) != 0 ? zl2.f207716l : zl2Var, (i14 & 32) != 0 ? new PackageSearchFormPaddings(null, null, null, null, 0.0f, 31, null) : packageSearchFormPaddings);
    }
}
