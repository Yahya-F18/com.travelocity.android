package dl2;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsLoyaltyBadge;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sy.FreeCancellation;

/* compiled from: PriceDetailsData.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0015R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b&\u0010\u0015R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010'\u001a\u0004\b \u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b$\u0010+R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u001f\u0010,\u001a\u0004\b\u001d\u0010-R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b%\u0010.\u001a\u0004\b)\u0010/¨\u00060"}, m122960d2 = {"Ldl2/r;", "", "", "priceLinkTitle", "", "Ldl2/u;", "lineItems", "totalItems", "header", "Ldl2/e;", "footer", "Lsy/f3;", "freeCancellation", "Lkotlin/Function0;", "", "bottomInfoSection", "Lge/d5;", "loyaltyBadge", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ldl2/e;Lsy/f3;Lkotlin/jvm/functions/Function2;Lge/d5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Ljava/util/List;", "e", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "d", "Ldl2/e;", "()Ldl2/e;", PhoneLaunchActivity.TAG, "Lsy/f3;", "()Lsy/f3;", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "Lge/d5;", "()Lge/d5;", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dl2.r, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PriceDetailsData {

    /* renamed from: i */
    public static final int f77313i = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String priceLinkTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<PriceDetailsLineItem> lineItems;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<PriceDetailsLineItem> totalItems;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String header;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Footer footer;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FreeCancellation freeCancellation;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function2<InterfaceC3048a, Integer, Unit> bottomInfoSection;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final EgdsLoyaltyBadge loyaltyBadge;

    /* JADX WARN: Multi-variable type inference failed */
    public PriceDetailsData(String str, List<PriceDetailsLineItem> list, List<PriceDetailsLineItem> list2, String str2, @NotNull Footer footer, FreeCancellation freeCancellation, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> bottomInfoSection, EgdsLoyaltyBadge egdsLoyaltyBadge) {
        Intrinsics.checkNotNullParameter(footer, "footer");
        Intrinsics.checkNotNullParameter(bottomInfoSection, "bottomInfoSection");
        this.priceLinkTitle = str;
        this.lineItems = list;
        this.totalItems = list2;
        this.header = str2;
        this.footer = footer;
        this.freeCancellation = freeCancellation;
        this.bottomInfoSection = bottomInfoSection;
        this.loyaltyBadge = egdsLoyaltyBadge;
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m65430a() {
        return this.bottomInfoSection;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Footer getFooter() {
        return this.footer;
    }

    /* renamed from: c, reason: from getter */
    public final FreeCancellation getFreeCancellation() {
        return this.freeCancellation;
    }

    /* renamed from: d, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* renamed from: e */
    public final List<PriceDetailsLineItem> m65434e() {
        return this.lineItems;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDetailsData)) {
            return false;
        }
        PriceDetailsData priceDetailsData = (PriceDetailsData) other;
        return Intrinsics.m123810e(this.priceLinkTitle, priceDetailsData.priceLinkTitle) && Intrinsics.m123810e(this.lineItems, priceDetailsData.lineItems) && Intrinsics.m123810e(this.totalItems, priceDetailsData.totalItems) && Intrinsics.m123810e(this.header, priceDetailsData.header) && Intrinsics.m123810e(this.footer, priceDetailsData.footer) && Intrinsics.m123810e(this.freeCancellation, priceDetailsData.freeCancellation) && Intrinsics.m123810e(this.bottomInfoSection, priceDetailsData.bottomInfoSection) && Intrinsics.m123810e(this.loyaltyBadge, priceDetailsData.loyaltyBadge);
    }

    /* renamed from: f, reason: from getter */
    public final EgdsLoyaltyBadge getLoyaltyBadge() {
        return this.loyaltyBadge;
    }

    /* renamed from: g, reason: from getter */
    public final String getPriceLinkTitle() {
        return this.priceLinkTitle;
    }

    /* renamed from: h */
    public final List<PriceDetailsLineItem> m65437h() {
        return this.totalItems;
    }

    public int hashCode() {
        String str = this.priceLinkTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<PriceDetailsLineItem> list = this.lineItems;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<PriceDetailsLineItem> list2 = this.totalItems;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.header;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.footer.hashCode()) * 31;
        FreeCancellation freeCancellation = this.freeCancellation;
        int iHashCode5 = (((iHashCode4 + (freeCancellation == null ? 0 : freeCancellation.hashCode())) * 31) + this.bottomInfoSection.hashCode()) * 31;
        EgdsLoyaltyBadge egdsLoyaltyBadge = this.loyaltyBadge;
        return iHashCode5 + (egdsLoyaltyBadge != null ? egdsLoyaltyBadge.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceDetailsData(priceLinkTitle=" + this.priceLinkTitle + ", lineItems=" + this.lineItems + ", totalItems=" + this.totalItems + ", header=" + this.header + ", footer=" + this.footer + ", freeCancellation=" + this.freeCancellation + ", bottomInfoSection=" + this.bottomInfoSection + ", loyaltyBadge=" + this.loyaltyBadge + ")";
    }

    public /* synthetic */ PriceDetailsData(String str, List list, List list2, String str2, Footer footer, FreeCancellation freeCancellation, Function2 function2, EgdsLoyaltyBadge egdsLoyaltyBadge, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : list, (i14 & 4) != 0 ? null : list2, str2, footer, freeCancellation, (i14 & 64) != 0 ? C22304a.f77084a.m65237a() : function2, (i14 & 128) != 0 ? null : egdsLoyaltyBadge);
    }
}
