package yw1;

import ax1.DealGroupHeaderData;
import ax1.InterfaceC5655d;
import ax1.InterfaceC5670s;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealSection.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0019\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lyw1/f;", "", "Lax1/c;", "header", "Lax1/s;", "button", "", "Lax1/d;", "dealList", "<init>", "(Lax1/c;Lax1/s;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lax1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lax1/c;", "b", "Lax1/s;", "()Lax1/s;", "Ljava/util/List;", "()Ljava/util/List;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yw1.f, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealSection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final DealGroupHeaderData header;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final InterfaceC5670s button;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<InterfaceC5655d> dealList;

    /* JADX WARN: Multi-variable type inference failed */
    public DealSection(DealGroupHeaderData dealGroupHeaderData, InterfaceC5670s interfaceC5670s, @NotNull List<? extends InterfaceC5655d> dealList) {
        Intrinsics.checkNotNullParameter(dealList, "dealList");
        this.header = dealGroupHeaderData;
        this.button = interfaceC5670s;
        this.dealList = dealList;
    }

    /* renamed from: a, reason: from getter */
    public final InterfaceC5670s getButton() {
        return this.button;
    }

    @NotNull
    /* renamed from: b */
    public final List<InterfaceC5655d> m270731b() {
        return this.dealList;
    }

    /* renamed from: c, reason: from getter */
    public final DealGroupHeaderData getHeader() {
        return this.header;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealSection)) {
            return false;
        }
        DealSection dealSection = (DealSection) other;
        return Intrinsics.m123810e(this.header, dealSection.header) && Intrinsics.m123810e(this.button, dealSection.button) && Intrinsics.m123810e(this.dealList, dealSection.dealList);
    }

    public int hashCode() {
        DealGroupHeaderData dealGroupHeaderData = this.header;
        int iHashCode = (dealGroupHeaderData == null ? 0 : dealGroupHeaderData.hashCode()) * 31;
        InterfaceC5670s interfaceC5670s = this.button;
        return ((iHashCode + (interfaceC5670s != null ? interfaceC5670s.hashCode() : 0)) * 31) + this.dealList.hashCode();
    }

    @NotNull
    public String toString() {
        return "DealSection(header=" + this.header + ", button=" + this.button + ", dealList=" + this.dealList + ")";
    }
}
