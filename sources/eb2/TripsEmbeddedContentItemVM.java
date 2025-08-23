package eb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OpenDialogAction.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Leb2/b0;", "", "Leb2/i0;", IconElement.JSON_PROPERTY_ICON, "", "primary", "Leb2/p;", "action", "<init>", "(Leb2/i0;Ljava/lang/String;Leb2/p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leb2/i0;", "getIcon", "()Leb2/i0;", "b", "Ljava/lang/String;", "getPrimary", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Leb2/p;", "getAction", "()Leb2/p;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.b0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsEmbeddedContentItemVM {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final TripsIconVM icon;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AbstractC24458p action;

    public TripsEmbeddedContentItemVM(TripsIconVM tripsIconVM, String str, AbstractC24458p abstractC24458p) {
        this.icon = tripsIconVM;
        this.primary = str;
        this.action = abstractC24458p;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsEmbeddedContentItemVM)) {
            return false;
        }
        TripsEmbeddedContentItemVM tripsEmbeddedContentItemVM = (TripsEmbeddedContentItemVM) other;
        return Intrinsics.m123810e(this.icon, tripsEmbeddedContentItemVM.icon) && Intrinsics.m123810e(this.primary, tripsEmbeddedContentItemVM.primary) && Intrinsics.m123810e(this.action, tripsEmbeddedContentItemVM.action);
    }

    public int hashCode() {
        TripsIconVM tripsIconVM = this.icon;
        int iHashCode = (tripsIconVM == null ? 0 : tripsIconVM.hashCode()) * 31;
        String str = this.primary;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AbstractC24458p abstractC24458p = this.action;
        return iHashCode2 + (abstractC24458p != null ? abstractC24458p.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsEmbeddedContentItemVM(icon=" + this.icon + ", primary=" + this.primary + ", action=" + this.action + ")";
    }
}
