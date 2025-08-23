package mk2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsIconAndLabel;
import p415lq.FlightsMessageAndAccessibility;

/* compiled from: FlightsCardData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010 ¨\u0006!"}, m122960d2 = {"Lmk2/f;", "", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Llq/o7;", "flightDetailsWarningInfo", "Llq/za;", "titleAndAccessibilityMessage", "<init>", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Ljava/lang/String;Llq/o7;Llq/za;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Llq/o7;", "getFlightDetailsWarningInfo", "()Llq/o7;", "d", "Llq/za;", "()Llq/za;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mk2.f, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class FlightsCoordinateInformation {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Icon icon;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subtitle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final FlightsIconAndLabel flightDetailsWarningInfo;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsMessageAndAccessibility titleAndAccessibilityMessage;

    public FlightsCoordinateInformation(@NotNull Icon icon, @NotNull String subtitle, FlightsIconAndLabel flightsIconAndLabel, @NotNull FlightsMessageAndAccessibility titleAndAccessibilityMessage) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(titleAndAccessibilityMessage, "titleAndAccessibilityMessage");
        this.icon = icon;
        this.subtitle = subtitle;
        this.flightDetailsWarningInfo = flightsIconAndLabel;
        this.titleAndAccessibilityMessage = titleAndAccessibilityMessage;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final FlightsMessageAndAccessibility getTitleAndAccessibilityMessage() {
        return this.titleAndAccessibilityMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsCoordinateInformation)) {
            return false;
        }
        FlightsCoordinateInformation flightsCoordinateInformation = (FlightsCoordinateInformation) other;
        return Intrinsics.m123810e(this.icon, flightsCoordinateInformation.icon) && Intrinsics.m123810e(this.subtitle, flightsCoordinateInformation.subtitle) && Intrinsics.m123810e(this.flightDetailsWarningInfo, flightsCoordinateInformation.flightDetailsWarningInfo) && Intrinsics.m123810e(this.titleAndAccessibilityMessage, flightsCoordinateInformation.titleAndAccessibilityMessage);
    }

    public int hashCode() {
        int iHashCode = ((this.icon.hashCode() * 31) + this.subtitle.hashCode()) * 31;
        FlightsIconAndLabel flightsIconAndLabel = this.flightDetailsWarningInfo;
        return ((iHashCode + (flightsIconAndLabel == null ? 0 : flightsIconAndLabel.hashCode())) * 31) + this.titleAndAccessibilityMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsCoordinateInformation(icon=" + this.icon + ", subtitle=" + this.subtitle + ", flightDetailsWarningInfo=" + this.flightDetailsWarningInfo + ", titleAndAccessibilityMessage=" + this.titleAndAccessibilityMessage + ")";
    }
}
