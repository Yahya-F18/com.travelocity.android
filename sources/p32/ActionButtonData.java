package p32;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.cl0;
import md0.s11;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneyDetails.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001a\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001b\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u0017\u0010(¨\u0006)"}, m122960d2 = {"Lp32/b;", "", "", PillElement.JSON_PROPERTY_LABEL, Constants.HOTEL_FILTER_ACCESSIBILITY, "", "disabled", "Lmd0/cl0;", "buttonStyle", "Lmd0/s11;", OTUXParamsKeys.OT_UX_WIDTH, "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lmd0/cl0;Lmd0/s11;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "getAccessibility", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Boolean;", "getDisabled", "()Ljava/lang/Boolean;", "d", "Lmd0/cl0;", "getButtonStyle", "()Lmd0/cl0;", "e", "Lmd0/s11;", "()Lmd0/s11;", PhoneLaunchActivity.TAG, "Lke/l;", "()Lke/l;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p32.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ActionButtonData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibility;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Boolean disabled;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final cl0 buttonStyle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final s11 width;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clientSideAnalytics;

    public ActionButtonData(@NotNull String label, @NotNull String accessibility, Boolean bool, @NotNull cl0 buttonStyle, @NotNull s11 width, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(buttonStyle, "buttonStyle");
        Intrinsics.checkNotNullParameter(width, "width");
        this.label = label;
        this.accessibility = accessibility;
        this.disabled = bool;
        this.buttonStyle = buttonStyle;
        this.width = width;
        this.clientSideAnalytics = clientSideAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getClientSideAnalytics() {
        return this.clientSideAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final s11 getWidth() {
        return this.width;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionButtonData)) {
            return false;
        }
        ActionButtonData actionButtonData = (ActionButtonData) other;
        return Intrinsics.m123810e(this.label, actionButtonData.label) && Intrinsics.m123810e(this.accessibility, actionButtonData.accessibility) && Intrinsics.m123810e(this.disabled, actionButtonData.disabled) && this.buttonStyle == actionButtonData.buttonStyle && this.width == actionButtonData.width && Intrinsics.m123810e(this.clientSideAnalytics, actionButtonData.clientSideAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((this.label.hashCode() * 31) + this.accessibility.hashCode()) * 31;
        Boolean bool = this.disabled;
        int iHashCode2 = (((((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.buttonStyle.hashCode()) * 31) + this.width.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.clientSideAnalytics;
        return iHashCode2 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActionButtonData(label=" + this.label + ", accessibility=" + this.accessibility + ", disabled=" + this.disabled + ", buttonStyle=" + this.buttonStyle + ", width=" + this.width + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
    }
}
