package p32;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p296hp.FlightsDetailMarkPhrasesFragment;
import p714wr.FlightsSustainabilityCard;

/* compiled from: FlightsJourneyDetails.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b\u001c\u0010\u0014R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b$\u0010(\u001a\u0004\b \u0010)R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b&\u0010*\u001a\u0004\b#\u0010+R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.¨\u0006/"}, m122960d2 = {"Lp32/a0;", "", "", "Lp32/y;", "journeySection", "", "pillId", "pillLabel", "Lhp/d3$b;", "pillMark", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lke/l;", "clientSideAnalytics", "Lp32/s;", "interLineMessage", "Lwr/mg;", "sustainabilityBanner", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lhp/d3$b;Ljava/lang/String;Lke/l;Lp32/s;Lwr/mg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "d", "()Ljava/util/List;", "b", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Lhp/d3$b;", "g", "()Lhp/d3$b;", "Lke/l;", "()Lke/l;", "Lp32/s;", "()Lp32/s;", "h", "Lwr/mg;", "()Lwr/mg;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p32.a0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class Pill {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<JourneySections> journeySection;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String pillId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pillLabel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FlightsDetailMarkPhrasesFragment.Mark pillMark;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clientSideAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final InterLineMessage interLineMessage;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final FlightsSustainabilityCard sustainabilityBanner;

    public Pill(@NotNull List<JourneySections> journeySection, String str, @NotNull String pillLabel, FlightsDetailMarkPhrasesFragment.Mark mark, String str2, ClientSideAnalytics clientSideAnalytics, InterLineMessage interLineMessage, FlightsSustainabilityCard flightsSustainabilityCard) {
        Intrinsics.checkNotNullParameter(journeySection, "journeySection");
        Intrinsics.checkNotNullParameter(pillLabel, "pillLabel");
        this.journeySection = journeySection;
        this.pillId = str;
        this.pillLabel = pillLabel;
        this.pillMark = mark;
        this.accessibility = str2;
        this.clientSideAnalytics = clientSideAnalytics;
        this.interLineMessage = interLineMessage;
        this.sustainabilityBanner = flightsSustainabilityCard;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getClientSideAnalytics() {
        return this.clientSideAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final InterLineMessage getInterLineMessage() {
        return this.interLineMessage;
    }

    @NotNull
    /* renamed from: d */
    public final List<JourneySections> m185865d() {
        return this.journeySection;
    }

    /* renamed from: e, reason: from getter */
    public final String getPillId() {
        return this.pillId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Pill)) {
            return false;
        }
        Pill pill = (Pill) other;
        return Intrinsics.m123810e(this.journeySection, pill.journeySection) && Intrinsics.m123810e(this.pillId, pill.pillId) && Intrinsics.m123810e(this.pillLabel, pill.pillLabel) && Intrinsics.m123810e(this.pillMark, pill.pillMark) && Intrinsics.m123810e(this.accessibility, pill.accessibility) && Intrinsics.m123810e(this.clientSideAnalytics, pill.clientSideAnalytics) && Intrinsics.m123810e(this.interLineMessage, pill.interLineMessage) && Intrinsics.m123810e(this.sustainabilityBanner, pill.sustainabilityBanner);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getPillLabel() {
        return this.pillLabel;
    }

    /* renamed from: g, reason: from getter */
    public final FlightsDetailMarkPhrasesFragment.Mark getPillMark() {
        return this.pillMark;
    }

    /* renamed from: h, reason: from getter */
    public final FlightsSustainabilityCard getSustainabilityBanner() {
        return this.sustainabilityBanner;
    }

    public int hashCode() {
        int iHashCode = this.journeySection.hashCode() * 31;
        String str = this.pillId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.pillLabel.hashCode()) * 31;
        FlightsDetailMarkPhrasesFragment.Mark mark = this.pillMark;
        int iHashCode3 = (iHashCode2 + (mark == null ? 0 : mark.hashCode())) * 31;
        String str2 = this.accessibility;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.clientSideAnalytics;
        int iHashCode5 = (iHashCode4 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        InterLineMessage interLineMessage = this.interLineMessage;
        int iHashCode6 = (iHashCode5 + (interLineMessage == null ? 0 : interLineMessage.hashCode())) * 31;
        FlightsSustainabilityCard flightsSustainabilityCard = this.sustainabilityBanner;
        return iHashCode6 + (flightsSustainabilityCard != null ? flightsSustainabilityCard.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Pill(journeySection=" + this.journeySection + ", pillId=" + this.pillId + ", pillLabel=" + this.pillLabel + ", pillMark=" + this.pillMark + ", accessibility=" + this.accessibility + ", clientSideAnalytics=" + this.clientSideAnalytics + ", interLineMessage=" + this.interLineMessage + ", sustainabilityBanner=" + this.sustainabilityBanner + ")";
    }
}
