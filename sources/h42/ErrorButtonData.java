package h42;

import as.FlightsExperienceActionButtonFragment;
import as.FlightsIconFragment;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.cl0;
import md0.s11;
import md0.u41;
import org.jetbrains.annotations.NotNull;
import p185dq.FlightClickActionFragment;

/* compiled from: FlightInfoSiteErrorModel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b\"\u0010'R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b\u001f\u0010\u0017R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b)\u00100\u001a\u0004\b1\u00102R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b,\u00104R\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b+\u00107¨\u00068"}, m122960d2 = {"Lh42/a;", "", "", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "Lmd0/cl0;", "buttonStyle", "Las/x0$b;", "action", "Lmd0/u41;", "iconPosition", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lke/l;", "clientSideAnalytics", "Lmd0/s11;", OTUXParamsKeys.OT_UX_WIDTH, "Las/d1;", IconElement.JSON_PROPERTY_ICON, "", "Ldq/e$b;", "clickStreamAnalyticsActionFragment", "<init>", "(Ljava/lang/String;Lmd0/cl0;Las/x0$b;Lmd0/u41;Ljava/lang/String;Lke/l;Lmd0/s11;Las/d1;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lmd0/cl0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/cl0;", "Las/x0$b;", "()Las/x0$b;", "Lmd0/u41;", "g", "()Lmd0/u41;", "e", PhoneLaunchActivity.TAG, "Lke/l;", "getClientSideAnalytics", "()Lke/l;", "Lmd0/s11;", "h", "()Lmd0/s11;", "Las/d1;", "()Las/d1;", "i", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h42.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ErrorButtonData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String buttonText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final cl0 buttonStyle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsExperienceActionButtonFragment.ClientAction action;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final u41 iconPosition;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clientSideAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final s11 width;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final FlightsIconFragment icon;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<FlightClickActionFragment.EgcsAnalytic> clickStreamAnalyticsActionFragment;

    public ErrorButtonData(@NotNull String buttonText, @NotNull cl0 buttonStyle, @NotNull FlightsExperienceActionButtonFragment.ClientAction action, u41 u41Var, String str, ClientSideAnalytics clientSideAnalytics, s11 s11Var, FlightsIconFragment flightsIconFragment, List<FlightClickActionFragment.EgcsAnalytic> list) {
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(buttonStyle, "buttonStyle");
        Intrinsics.checkNotNullParameter(action, "action");
        this.buttonText = buttonText;
        this.buttonStyle = buttonStyle;
        this.action = action;
        this.iconPosition = u41Var;
        this.accessibility = str;
        this.clientSideAnalytics = clientSideAnalytics;
        this.width = s11Var;
        this.icon = flightsIconFragment;
        this.clickStreamAnalyticsActionFragment = list;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FlightsExperienceActionButtonFragment.ClientAction getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final cl0 getButtonStyle() {
        return this.buttonStyle;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* renamed from: e */
    public final List<FlightClickActionFragment.EgcsAnalytic> m93407e() {
        return this.clickStreamAnalyticsActionFragment;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorButtonData)) {
            return false;
        }
        ErrorButtonData errorButtonData = (ErrorButtonData) other;
        return Intrinsics.m123810e(this.buttonText, errorButtonData.buttonText) && this.buttonStyle == errorButtonData.buttonStyle && Intrinsics.m123810e(this.action, errorButtonData.action) && this.iconPosition == errorButtonData.iconPosition && Intrinsics.m123810e(this.accessibility, errorButtonData.accessibility) && Intrinsics.m123810e(this.clientSideAnalytics, errorButtonData.clientSideAnalytics) && this.width == errorButtonData.width && Intrinsics.m123810e(this.icon, errorButtonData.icon) && Intrinsics.m123810e(this.clickStreamAnalyticsActionFragment, errorButtonData.clickStreamAnalyticsActionFragment);
    }

    /* renamed from: f, reason: from getter */
    public final FlightsIconFragment getIcon() {
        return this.icon;
    }

    /* renamed from: g, reason: from getter */
    public final u41 getIconPosition() {
        return this.iconPosition;
    }

    /* renamed from: h, reason: from getter */
    public final s11 getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = ((((this.buttonText.hashCode() * 31) + this.buttonStyle.hashCode()) * 31) + this.action.hashCode()) * 31;
        u41 u41Var = this.iconPosition;
        int iHashCode2 = (iHashCode + (u41Var == null ? 0 : u41Var.hashCode())) * 31;
        String str = this.accessibility;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.clientSideAnalytics;
        int iHashCode4 = (iHashCode3 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        s11 s11Var = this.width;
        int iHashCode5 = (iHashCode4 + (s11Var == null ? 0 : s11Var.hashCode())) * 31;
        FlightsIconFragment flightsIconFragment = this.icon;
        int iHashCode6 = (iHashCode5 + (flightsIconFragment == null ? 0 : flightsIconFragment.hashCode())) * 31;
        List<FlightClickActionFragment.EgcsAnalytic> list = this.clickStreamAnalyticsActionFragment;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ErrorButtonData(buttonText=" + this.buttonText + ", buttonStyle=" + this.buttonStyle + ", action=" + this.action + ", iconPosition=" + this.iconPosition + ", accessibility=" + this.accessibility + ", clientSideAnalytics=" + this.clientSideAnalytics + ", width=" + this.width + ", icon=" + this.icon + ", clickStreamAnalyticsActionFragment=" + this.clickStreamAnalyticsActionFragment + ")";
    }

    public /* synthetic */ ErrorButtonData(String str, cl0 cl0Var, FlightsExperienceActionButtonFragment.ClientAction clientAction, u41 u41Var, String str2, ClientSideAnalytics clientSideAnalytics, s11 s11Var, FlightsIconFragment flightsIconFragment, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, cl0Var, clientAction, u41Var, str2, clientSideAnalytics, s11Var, (i14 & 128) != 0 ? null : flightsIconFragment, list);
    }
}
