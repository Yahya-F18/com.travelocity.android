package p32;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneyDetails.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u001a\u0010!R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lp32/e;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, NotificationMessage.NOTIF_KEY_SUB_TITLE, "terminal", "", "isLayover", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lp32/v;", "journeyDateAndTime", "Lp32/n;", "warningInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lp32/v;Lp32/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Z", PhoneLaunchActivity.TAG, "()Z", "Lp32/v;", "()Lp32/v;", "g", "Lp32/n;", "getWarningInfo", "()Lp32/n;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p32.e, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AirportDetails {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subtitle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String terminal;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isLayover;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final JourneyDateAndTime journeyDateAndTime;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final FlightsIconAndLabel warningInfo;

    public AirportDetails(@NotNull String text, @NotNull String subtitle, String str, boolean z14, String str2, @NotNull JourneyDateAndTime journeyDateAndTime, FlightsIconAndLabel flightsIconAndLabel) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(journeyDateAndTime, "journeyDateAndTime");
        this.text = text;
        this.subtitle = subtitle;
        this.terminal = str;
        this.isLayover = z14;
        this.accessibility = str2;
        this.journeyDateAndTime = journeyDateAndTime;
        this.warningInfo = flightsIconAndLabel;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final JourneyDateAndTime getJourneyDateAndTime() {
        return this.journeyDateAndTime;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: d, reason: from getter */
    public final String getTerminal() {
        return this.terminal;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AirportDetails)) {
            return false;
        }
        AirportDetails airportDetails = (AirportDetails) other;
        return Intrinsics.m123810e(this.text, airportDetails.text) && Intrinsics.m123810e(this.subtitle, airportDetails.subtitle) && Intrinsics.m123810e(this.terminal, airportDetails.terminal) && this.isLayover == airportDetails.isLayover && Intrinsics.m123810e(this.accessibility, airportDetails.accessibility) && Intrinsics.m123810e(this.journeyDateAndTime, airportDetails.journeyDateAndTime) && Intrinsics.m123810e(this.warningInfo, airportDetails.warningInfo);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsLayover() {
        return this.isLayover;
    }

    public int hashCode() {
        int iHashCode = ((this.text.hashCode() * 31) + this.subtitle.hashCode()) * 31;
        String str = this.terminal;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isLayover)) * 31;
        String str2 = this.accessibility;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.journeyDateAndTime.hashCode()) * 31;
        FlightsIconAndLabel flightsIconAndLabel = this.warningInfo;
        return iHashCode3 + (flightsIconAndLabel != null ? flightsIconAndLabel.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AirportDetails(text=" + this.text + ", subtitle=" + this.subtitle + ", terminal=" + this.terminal + ", isLayover=" + this.isLayover + ", accessibility=" + this.accessibility + ", journeyDateAndTime=" + this.journeyDateAndTime + ", warningInfo=" + this.warningInfo + ")";
    }
}
