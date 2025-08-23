package kb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import eb2.AbstractC24458p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;

/* compiled from: TripsButtonVM.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001d\u0010)R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001f\u0010*\u001a\u0004\b'\u0010+R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b\u001a\u0010\u0012¨\u0006,"}, m122960d2 = {"Lkb2/m0;", "Lkb2/s0;", "", "primary", "Lkb2/o0;", OTUXParamsKeys.OT_UX_WIDTH, "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "", "isEnabled", "Leb2/p;", "action", "Lkb2/l0;", "type", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Lkb2/o0;Lqr1/d;ZLeb2/p;Lkb2/l0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lkb2/o0;", PhoneLaunchActivity.TAG, "()Lkb2/o0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lqr1/d;", "()Lqr1/d;", "Z", "g", "()Z", "e", "Leb2/p;", "()Leb2/p;", "Lkb2/l0;", "()Lkb2/l0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.m0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsButtonVM implements InterfaceC39110s0 {

    /* renamed from: h */
    public static final int f151576h = C62959d.f251130g;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC39098o0 width;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final C62959d icon;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isEnabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final AbstractC24458p action;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC39087l0 type;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String accessibility;

    public TripsButtonVM(String str, @NotNull EnumC39098o0 width, C62959d c62959d, boolean z14, AbstractC24458p abstractC24458p, @NotNull EnumC39087l0 type, String str2) {
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(type, "type");
        this.primary = str;
        this.width = width;
        this.icon = c62959d;
        this.isEnabled = z14;
        this.action = abstractC24458p;
        this.type = type;
        this.accessibility = str2;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final AbstractC24458p getAction() {
        return this.action;
    }

    /* renamed from: c, reason: from getter */
    public final C62959d getIcon() {
        return this.icon;
    }

    /* renamed from: d, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EnumC39087l0 getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsButtonVM)) {
            return false;
        }
        TripsButtonVM tripsButtonVM = (TripsButtonVM) other;
        return Intrinsics.m123810e(this.primary, tripsButtonVM.primary) && this.width == tripsButtonVM.width && Intrinsics.m123810e(this.icon, tripsButtonVM.icon) && this.isEnabled == tripsButtonVM.isEnabled && Intrinsics.m123810e(this.action, tripsButtonVM.action) && this.type == tripsButtonVM.type && Intrinsics.m123810e(this.accessibility, tripsButtonVM.accessibility);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final EnumC39098o0 getWidth() {
        return this.width;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public int hashCode() {
        String str = this.primary;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.width.hashCode()) * 31;
        C62959d c62959d = this.icon;
        int iHashCode2 = (((iHashCode + (c62959d == null ? 0 : c62959d.hashCode())) * 31) + Boolean.hashCode(this.isEnabled)) * 31;
        AbstractC24458p abstractC24458p = this.action;
        int iHashCode3 = (((iHashCode2 + (abstractC24458p == null ? 0 : abstractC24458p.hashCode())) * 31) + this.type.hashCode()) * 31;
        String str2 = this.accessibility;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsButtonVM(primary=" + this.primary + ", width=" + this.width + ", icon=" + this.icon + ", isEnabled=" + this.isEnabled + ", action=" + this.action + ", type=" + this.type + ", accessibility=" + this.accessibility + ")";
    }
}
