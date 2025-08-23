package ax1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jx1.DealsSearchFormData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealSearchFormLinkData.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u001c\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0011\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lax1/n;", "Lax1/j;", "Ljx1/b$a;", "linkData", "<init>", "(Ljx1/b$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljx1/b$a;", "b", "()Ljx1/b$a;", "Ljava/lang/String;", "getId", "id", "Lax1/m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lax1/m;", "()Lax1/m;", "itemType", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ax1.n, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealSearchFormLinkData implements InterfaceC5661j {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final DealsSearchFormData.DealsSearchFormLink linkData;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC5664m itemType;

    public DealSearchFormLinkData(@NotNull DealsSearchFormData.DealsSearchFormLink linkData) {
        Intrinsics.checkNotNullParameter(linkData, "linkData");
        this.linkData = linkData;
        this.id = "deal_search_form_link";
        this.itemType = EnumC5664m.f30173j;
    }

    @Override // ax1.InterfaceC5666o
    @NotNull
    /* renamed from: a, reason: from getter */
    public EnumC5664m getItemType() {
        return this.itemType;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DealsSearchFormData.DealsSearchFormLink getLinkData() {
        return this.linkData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DealSearchFormLinkData) && Intrinsics.m123810e(this.linkData, ((DealSearchFormLinkData) other).linkData);
    }

    public int hashCode() {
        return this.linkData.hashCode();
    }

    @NotNull
    public String toString() {
        return "DealSearchFormLinkData(linkData=" + this.linkData + ")";
    }
}
