package eb2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kb2.EnumC39098o0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OpenDialogAction.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Leb2/w;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "disabled", "Leb2/i0;", IconElement.JSON_PROPERTY_ICON, "primary", "Lkb2/o0;", OTUXParamsKeys.OT_UX_WIDTH, "<init>", "(Ljava/lang/String;ZLeb2/i0;Ljava/lang/String;Lkb2/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getAccessibility", "b", "Z", "getDisabled", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Leb2/i0;", "getIcon", "()Leb2/i0;", "d", "getPrimary", "e", "Lkb2/o0;", "getWidth", "()Lkb2/o0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.w, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsButtonFieldsVM {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean disabled;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final TripsIconVM icon;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC39098o0 width;

    public TripsButtonFieldsVM(String str, boolean z14, TripsIconVM tripsIconVM, String str2, @NotNull EnumC39098o0 width) {
        Intrinsics.checkNotNullParameter(width, "width");
        this.accessibility = str;
        this.disabled = z14;
        this.icon = tripsIconVM;
        this.primary = str2;
        this.width = width;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsButtonFieldsVM)) {
            return false;
        }
        TripsButtonFieldsVM tripsButtonFieldsVM = (TripsButtonFieldsVM) other;
        return Intrinsics.m123810e(this.accessibility, tripsButtonFieldsVM.accessibility) && this.disabled == tripsButtonFieldsVM.disabled && Intrinsics.m123810e(this.icon, tripsButtonFieldsVM.icon) && Intrinsics.m123810e(this.primary, tripsButtonFieldsVM.primary) && this.width == tripsButtonFieldsVM.width;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.disabled)) * 31;
        TripsIconVM tripsIconVM = this.icon;
        int iHashCode2 = (iHashCode + (tripsIconVM == null ? 0 : tripsIconVM.hashCode())) * 31;
        String str2 = this.primary;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.width.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsButtonFieldsVM(accessibility=" + this.accessibility + ", disabled=" + this.disabled + ", icon=" + this.icon + ", primary=" + this.primary + ", width=" + this.width + ")";
    }
}
