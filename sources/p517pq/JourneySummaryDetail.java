package p517pq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.sn3;
import org.jetbrains.annotations.NotNull;

/* compiled from: JourneySummaryDetail.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0003$\u0019\u001dB/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0017\u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u000e¨\u0006%"}, m122960d2 = {"Lpq/r0;", "Lma/m0;", "", "Lpq/r0$a;", "basicFlightDetails", "Lpq/r0$b;", "differentDayArrival", "Lpq/r0$c;", "heading", "", "arrivalDayInformation", "<init>", "(Ljava/util/List;Lpq/r0$b;Lpq/r0$c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", "b", "()Ljava/util/List;", "e", "Lpq/r0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lpq/r0$b;", PhoneLaunchActivity.TAG, "Lpq/r0$c;", "()Lpq/r0$c;", "g", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pq.r0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class JourneySummaryDetail implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<BasicFlightDetail> basicFlightDetails;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final DifferentDayArrival differentDayArrival;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Heading heading;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String arrivalDayInformation;

    /* compiled from: JourneySummaryDetail.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lpq/r0$a;", "", "", "accessibilityMessage", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pq.r0$a, reason: from toString */
    public static final /* data */ class BasicFlightDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibilityMessage;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public BasicFlightDetail(@NotNull String accessibilityMessage, @NotNull String text) {
            Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
            Intrinsics.checkNotNullParameter(text, "text");
            this.accessibilityMessage = accessibilityMessage;
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAccessibilityMessage() {
            return this.accessibilityMessage;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BasicFlightDetail)) {
                return false;
            }
            BasicFlightDetail basicFlightDetail = (BasicFlightDetail) other;
            return Intrinsics.m123810e(this.accessibilityMessage, basicFlightDetail.accessibilityMessage) && Intrinsics.m123810e(this.text, basicFlightDetail.text);
        }

        public int hashCode() {
            return (this.accessibilityMessage.hashCode() * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "BasicFlightDetail(accessibilityMessage=" + this.accessibilityMessage + ", text=" + this.text + ")";
        }
    }

    /* compiled from: JourneySummaryDetail.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lpq/r0$b;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pq.r0$b, reason: from toString */
    public static final /* data */ class DifferentDayArrival {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public DifferentDayArrival(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DifferentDayArrival) && Intrinsics.m123810e(this.text, ((DifferentDayArrival) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "DifferentDayArrival(text=" + this.text + ")";
        }
    }

    /* compiled from: JourneySummaryDetail.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lpq/r0$c;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/sn3;", "theme", "accessibilityMessage", "<init>", "(Ljava/lang/String;Lmd0/sn3;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/sn3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/sn3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pq.r0$c, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final sn3 theme;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibilityMessage;

        public Heading(@NotNull String text, sn3 sn3Var, @NotNull String accessibilityMessage) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
            this.text = text;
            this.theme = sn3Var;
            this.accessibilityMessage = accessibilityMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAccessibilityMessage() {
            return this.accessibilityMessage;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: c, reason: from getter */
        public final sn3 getTheme() {
            return this.theme;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.text, heading.text) && this.theme == heading.theme && Intrinsics.m123810e(this.accessibilityMessage, heading.accessibilityMessage);
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            sn3 sn3Var = this.theme;
            return ((iHashCode + (sn3Var == null ? 0 : sn3Var.hashCode())) * 31) + this.accessibilityMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(text=" + this.text + ", theme=" + this.theme + ", accessibilityMessage=" + this.accessibilityMessage + ")";
        }
    }

    public JourneySummaryDetail(@NotNull List<BasicFlightDetail> basicFlightDetails, DifferentDayArrival differentDayArrival, @NotNull Heading heading, @NotNull String arrivalDayInformation) {
        Intrinsics.checkNotNullParameter(basicFlightDetails, "basicFlightDetails");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(arrivalDayInformation, "arrivalDayInformation");
        this.basicFlightDetails = basicFlightDetails;
        this.differentDayArrival = differentDayArrival;
        this.heading = heading;
        this.arrivalDayInformation = arrivalDayInformation;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getArrivalDayInformation() {
        return this.arrivalDayInformation;
    }

    @NotNull
    /* renamed from: b */
    public final List<BasicFlightDetail> m190130b() {
        return this.basicFlightDetails;
    }

    /* renamed from: c, reason: from getter */
    public final DifferentDayArrival getDifferentDayArrival() {
        return this.differentDayArrival;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Heading getHeading() {
        return this.heading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneySummaryDetail)) {
            return false;
        }
        JourneySummaryDetail journeySummaryDetail = (JourneySummaryDetail) other;
        return Intrinsics.m123810e(this.basicFlightDetails, journeySummaryDetail.basicFlightDetails) && Intrinsics.m123810e(this.differentDayArrival, journeySummaryDetail.differentDayArrival) && Intrinsics.m123810e(this.heading, journeySummaryDetail.heading) && Intrinsics.m123810e(this.arrivalDayInformation, journeySummaryDetail.arrivalDayInformation);
    }

    public int hashCode() {
        int iHashCode = this.basicFlightDetails.hashCode() * 31;
        DifferentDayArrival differentDayArrival = this.differentDayArrival;
        return ((((iHashCode + (differentDayArrival == null ? 0 : differentDayArrival.hashCode())) * 31) + this.heading.hashCode()) * 31) + this.arrivalDayInformation.hashCode();
    }

    @NotNull
    public String toString() {
        return "JourneySummaryDetail(basicFlightDetails=" + this.basicFlightDetails + ", differentDayArrival=" + this.differentDayArrival + ", heading=" + this.heading + ", arrivalDayInformation=" + this.arrivalDayInformation + ")";
    }
}
