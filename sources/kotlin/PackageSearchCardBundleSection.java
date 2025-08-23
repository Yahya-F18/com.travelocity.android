package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageSeachVO.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ldh1/m;", "Ljava/io/Serializable;", "Ldh1/o;", "lodgingBundleSection", "Ldh1/n;", "flightBundleSection", "<init>", "(Ldh1/o;Ldh1/n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ldh1/o;", "b", "()Ldh1/o;", "e", "Ldh1/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldh1/n;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh1.m, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PackageSearchCardBundleSection implements Serializable {

    /* renamed from: f */
    public static final int f75534f = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final PackageSearchCardLodgingSection lodgingBundleSection;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final PackageSearchCardFlightSection flightBundleSection;

    /* JADX WARN: Multi-variable type inference failed */
    public PackageSearchCardBundleSection() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final PackageSearchCardFlightSection getFlightBundleSection() {
        return this.flightBundleSection;
    }

    /* renamed from: b, reason: from getter */
    public final PackageSearchCardLodgingSection getLodgingBundleSection() {
        return this.lodgingBundleSection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageSearchCardBundleSection)) {
            return false;
        }
        PackageSearchCardBundleSection packageSearchCardBundleSection = (PackageSearchCardBundleSection) other;
        return Intrinsics.m123810e(this.lodgingBundleSection, packageSearchCardBundleSection.lodgingBundleSection) && Intrinsics.m123810e(this.flightBundleSection, packageSearchCardBundleSection.flightBundleSection);
    }

    public int hashCode() {
        PackageSearchCardLodgingSection packageSearchCardLodgingSection = this.lodgingBundleSection;
        int iHashCode = (packageSearchCardLodgingSection == null ? 0 : packageSearchCardLodgingSection.hashCode()) * 31;
        PackageSearchCardFlightSection packageSearchCardFlightSection = this.flightBundleSection;
        return iHashCode + (packageSearchCardFlightSection != null ? packageSearchCardFlightSection.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PackageSearchCardBundleSection(lodgingBundleSection=" + this.lodgingBundleSection + ", flightBundleSection=" + this.flightBundleSection + ")";
    }

    public PackageSearchCardBundleSection(PackageSearchCardLodgingSection packageSearchCardLodgingSection, PackageSearchCardFlightSection packageSearchCardFlightSection) {
        this.lodgingBundleSection = packageSearchCardLodgingSection;
        this.flightBundleSection = packageSearchCardFlightSection;
    }

    public /* synthetic */ PackageSearchCardBundleSection(PackageSearchCardLodgingSection packageSearchCardLodgingSection, PackageSearchCardFlightSection packageSearchCardFlightSection, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : packageSearchCardLodgingSection, (i14 & 2) != 0 ? null : packageSearchCardFlightSection);
    }
}
