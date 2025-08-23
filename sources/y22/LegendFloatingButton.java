package y22;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;

/* compiled from: LegendData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Ly22/o;", "", "", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, Constants.HOTEL_FILTER_ACCESSIBILITY, "Lke/l;", "tracking", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lke/l;Lqr1/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/l;", "d", "()Lke/l;", "Lqr1/d;", "()Lqr1/d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y22.o, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LegendFloatingButton {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String buttonText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics tracking;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final C62959d icon;

    public LegendFloatingButton(String str, String str2, ClientSideAnalytics clientSideAnalytics, C62959d c62959d) {
        this.buttonText = str;
        this.accessibility = str2;
        this.tracking = clientSideAnalytics;
        this.icon = c62959d;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* renamed from: c, reason: from getter */
    public final C62959d getIcon() {
        return this.icon;
    }

    /* renamed from: d, reason: from getter */
    public final ClientSideAnalytics getTracking() {
        return this.tracking;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegendFloatingButton)) {
            return false;
        }
        LegendFloatingButton legendFloatingButton = (LegendFloatingButton) other;
        return Intrinsics.m123810e(this.buttonText, legendFloatingButton.buttonText) && Intrinsics.m123810e(this.accessibility, legendFloatingButton.accessibility) && Intrinsics.m123810e(this.tracking, legendFloatingButton.tracking) && Intrinsics.m123810e(this.icon, legendFloatingButton.icon);
    }

    public int hashCode() {
        String str = this.buttonText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.tracking;
        int iHashCode3 = (iHashCode2 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        C62959d c62959d = this.icon;
        return iHashCode3 + (c62959d != null ? c62959d.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LegendFloatingButton(buttonText=" + this.buttonText + ", accessibility=" + this.accessibility + ", tracking=" + this.tracking + ", icon=" + this.icon + ")";
    }
}
