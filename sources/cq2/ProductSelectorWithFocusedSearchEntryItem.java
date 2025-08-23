package cq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.s73;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductSelectorWithFocusedSearchEntryItem.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcq2/d;", "", "", PillElement.JSON_PROPERTY_LABEL, "Lmd0/s73;", "type", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lmd0/s73;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getLabel", "b", "Lmd0/s73;", "getType", "()Lmd0/s73;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/l;", "getClientSideAnalytics", "()Lke/l;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cq2.d, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ProductSelectorWithFocusedSearchEntryItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final s73 type;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clientSideAnalytics;

    public ProductSelectorWithFocusedSearchEntryItem(@NotNull String label, @NotNull s73 type, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(type, "type");
        this.label = label;
        this.type = type;
        this.clientSideAnalytics = clientSideAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductSelectorWithFocusedSearchEntryItem)) {
            return false;
        }
        ProductSelectorWithFocusedSearchEntryItem productSelectorWithFocusedSearchEntryItem = (ProductSelectorWithFocusedSearchEntryItem) other;
        return Intrinsics.m123810e(this.label, productSelectorWithFocusedSearchEntryItem.label) && this.type == productSelectorWithFocusedSearchEntryItem.type && Intrinsics.m123810e(this.clientSideAnalytics, productSelectorWithFocusedSearchEntryItem.clientSideAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((this.label.hashCode() * 31) + this.type.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.clientSideAnalytics;
        return iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode());
    }

    @NotNull
    public String toString() {
        return "ProductSelectorWithFocusedSearchEntryItem(label=" + this.label + ", type=" + this.type + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
    }
}
