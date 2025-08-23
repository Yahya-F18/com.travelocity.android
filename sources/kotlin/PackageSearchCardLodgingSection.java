package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsGraphicText;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageSeachVO.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ldh1/o;", "Ljava/io/Serializable;", "Lge/c4;", "productTitle", "", "Ldh1/z;", "productDetails", "<init>", "(Lge/c4;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lge/c4;", "b", "()Lge/c4;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh1.o, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PackageSearchCardLodgingSection implements Serializable {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EgdsGraphicText productTitle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<ProductDetail> productDetails;

    /* JADX WARN: Multi-variable type inference failed */
    public PackageSearchCardLodgingSection() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    public final List<ProductDetail> m64115a() {
        return this.productDetails;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsGraphicText getProductTitle() {
        return this.productTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageSearchCardLodgingSection)) {
            return false;
        }
        PackageSearchCardLodgingSection packageSearchCardLodgingSection = (PackageSearchCardLodgingSection) other;
        return Intrinsics.m123810e(this.productTitle, packageSearchCardLodgingSection.productTitle) && Intrinsics.m123810e(this.productDetails, packageSearchCardLodgingSection.productDetails);
    }

    public int hashCode() {
        EgdsGraphicText egdsGraphicText = this.productTitle;
        int iHashCode = (egdsGraphicText == null ? 0 : egdsGraphicText.hashCode()) * 31;
        List<ProductDetail> list = this.productDetails;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PackageSearchCardLodgingSection(productTitle=" + this.productTitle + ", productDetails=" + this.productDetails + ")";
    }

    public PackageSearchCardLodgingSection(EgdsGraphicText egdsGraphicText, List<ProductDetail> list) {
        this.productTitle = egdsGraphicText;
        this.productDetails = list;
    }

    public /* synthetic */ PackageSearchCardLodgingSection(EgdsGraphicText egdsGraphicText, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : egdsGraphicText, (i14 & 2) != 0 ? C41063f.m123527n() : list);
    }
}
