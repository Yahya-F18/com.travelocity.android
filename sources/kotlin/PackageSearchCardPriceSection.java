package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBadge;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageSeachVO.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Ldh1/t;", "Ljava/io/Serializable;", "Lge/s;", "badge", "Ldh1/y;", "priceSummary", "", "Ldh1/x;", "priceSectionMessageItems", "<init>", "(Lge/s;Ldh1/y;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lge/s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lge/s;", "e", "Ldh1/y;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ldh1/y;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "b", "()Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh1.t, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PackageSearchCardPriceSection implements Serializable {

    /* renamed from: g */
    public static final int f75551g = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EgdsBadge badge;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final PriceSummary priceSummary;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<PriceSectionMessageItem> priceSectionMessageItems;

    public PackageSearchCardPriceSection() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final EgdsBadge getBadge() {
        return this.badge;
    }

    @NotNull
    /* renamed from: b */
    public final List<PriceSectionMessageItem> m64126b() {
        return this.priceSectionMessageItems;
    }

    /* renamed from: c, reason: from getter */
    public final PriceSummary getPriceSummary() {
        return this.priceSummary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageSearchCardPriceSection)) {
            return false;
        }
        PackageSearchCardPriceSection packageSearchCardPriceSection = (PackageSearchCardPriceSection) other;
        return Intrinsics.m123810e(this.badge, packageSearchCardPriceSection.badge) && Intrinsics.m123810e(this.priceSummary, packageSearchCardPriceSection.priceSummary) && Intrinsics.m123810e(this.priceSectionMessageItems, packageSearchCardPriceSection.priceSectionMessageItems);
    }

    public int hashCode() {
        EgdsBadge egdsBadge = this.badge;
        int iHashCode = (egdsBadge == null ? 0 : egdsBadge.hashCode()) * 31;
        PriceSummary priceSummary = this.priceSummary;
        return ((iHashCode + (priceSummary != null ? priceSummary.hashCode() : 0)) * 31) + this.priceSectionMessageItems.hashCode();
    }

    @NotNull
    public String toString() {
        return "PackageSearchCardPriceSection(badge=" + this.badge + ", priceSummary=" + this.priceSummary + ", priceSectionMessageItems=" + this.priceSectionMessageItems + ")";
    }

    public PackageSearchCardPriceSection(EgdsBadge egdsBadge, PriceSummary priceSummary, @NotNull List<PriceSectionMessageItem> priceSectionMessageItems) {
        Intrinsics.checkNotNullParameter(priceSectionMessageItems, "priceSectionMessageItems");
        this.badge = egdsBadge;
        this.priceSummary = priceSummary;
        this.priceSectionMessageItems = priceSectionMessageItems;
    }

    public /* synthetic */ PackageSearchCardPriceSection(EgdsBadge egdsBadge, PriceSummary priceSummary, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : egdsBadge, (i14 & 2) != 0 ? null : priceSummary, (i14 & 4) != 0 ? C41063f.m123527n() : list);
    }
}
