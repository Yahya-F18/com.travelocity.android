package s72;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TrackingExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\n¨\u0006\u0016"}, m122960d2 = {"Ls72/s;", "", "", CarConstants.KEY_FUNNEL_LOCATION, "", CarConstants.KEY_LINE_OF_BUSINESS, CarConstants.KEY_PAGE_IDENTIFIER, "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s72.s, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class UISPrimePageIdentity {

    /* renamed from: d */
    public static final int f272094d = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int funnelLocation;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String lineOfBusiness;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pageIdentifier;

    public UISPrimePageIdentity(int i14, @NotNull String lineOfBusiness, @NotNull String pageIdentifier) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(pageIdentifier, "pageIdentifier");
        this.funnelLocation = i14;
        this.lineOfBusiness = lineOfBusiness;
        this.pageIdentifier = pageIdentifier;
    }

    /* renamed from: a, reason: from getter */
    public final int getFunnelLocation() {
        return this.funnelLocation;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPageIdentifier() {
        return this.pageIdentifier;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UISPrimePageIdentity)) {
            return false;
        }
        UISPrimePageIdentity uISPrimePageIdentity = (UISPrimePageIdentity) other;
        return this.funnelLocation == uISPrimePageIdentity.funnelLocation && Intrinsics.m123810e(this.lineOfBusiness, uISPrimePageIdentity.lineOfBusiness) && Intrinsics.m123810e(this.pageIdentifier, uISPrimePageIdentity.pageIdentifier);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.funnelLocation) * 31) + this.lineOfBusiness.hashCode()) * 31) + this.pageIdentifier.hashCode();
    }

    @NotNull
    public String toString() {
        return "UISPrimePageIdentity(funnelLocation=" + this.funnelLocation + ", lineOfBusiness=" + this.lineOfBusiness + ", pageIdentifier=" + this.pageIdentifier + ")";
    }
}
