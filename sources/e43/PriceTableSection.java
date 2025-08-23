package e43;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceTableSection.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Le43/t0;", "", "Le43/v;", "header", "", "Le43/w0;", "subsections", "<init>", "(Le43/v;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Le43/v;", "()Le43/v;", "b", "Ljava/util/List;", "()Ljava/util/List;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e43.t0, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class PriceTableSection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final PriceTableLineItem header;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<PriceTableSubsection> subsections;

    public PriceTableSection(PriceTableLineItem priceTableLineItem, @NotNull List<PriceTableSubsection> subsections) {
        Intrinsics.checkNotNullParameter(subsections, "subsections");
        this.header = priceTableLineItem;
        this.subsections = subsections;
    }

    /* renamed from: a, reason: from getter */
    public final PriceTableLineItem getHeader() {
        return this.header;
    }

    @NotNull
    /* renamed from: b */
    public final List<PriceTableSubsection> m70482b() {
        return this.subsections;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceTableSection)) {
            return false;
        }
        PriceTableSection priceTableSection = (PriceTableSection) other;
        return Intrinsics.m123810e(this.header, priceTableSection.header) && Intrinsics.m123810e(this.subsections, priceTableSection.subsections);
    }

    public int hashCode() {
        PriceTableLineItem priceTableLineItem = this.header;
        return ((priceTableLineItem == null ? 0 : priceTableLineItem.hashCode()) * 31) + this.subsections.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceTableSection(header=" + this.header + ", subsections=" + this.subsections + ")";
    }
}
