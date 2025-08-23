package h52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsDetailsAndFaresContent.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lh52/e;", "", "Lh52/c;", "messagingCardData", "Lh52/y;", "journeyHeaderInformationData", "Lh52/b;", "faresInformationData", "<init>", "(Lh52/c;Lh52/y;Lh52/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lh52/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lh52/c;", "b", "Lh52/b;", "()Lh52/b;", "Lh52/y;", "()Lh52/y;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h52.e, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsDetailsAndFaresContentData {

    /* renamed from: c */
    public static final int f117535c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final DnfFlightsMessagingCardData messagingCardData;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final DnfFlightsFaresInformationData faresInformationData;

    public FlightsDetailsAndFaresContentData() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final DnfFlightsFaresInformationData getFaresInformationData() {
        return this.faresInformationData;
    }

    /* renamed from: b */
    public final C31402y m93472b() {
        return null;
    }

    /* renamed from: c, reason: from getter */
    public final DnfFlightsMessagingCardData getMessagingCardData() {
        return this.messagingCardData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsDetailsAndFaresContentData)) {
            return false;
        }
        FlightsDetailsAndFaresContentData flightsDetailsAndFaresContentData = (FlightsDetailsAndFaresContentData) other;
        return Intrinsics.m123810e(this.messagingCardData, flightsDetailsAndFaresContentData.messagingCardData) && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.faresInformationData, flightsDetailsAndFaresContentData.faresInformationData);
    }

    public int hashCode() {
        DnfFlightsMessagingCardData dnfFlightsMessagingCardData = this.messagingCardData;
        int iHashCode = (dnfFlightsMessagingCardData == null ? 0 : dnfFlightsMessagingCardData.hashCode()) * 961;
        DnfFlightsFaresInformationData dnfFlightsFaresInformationData = this.faresInformationData;
        return iHashCode + (dnfFlightsFaresInformationData != null ? dnfFlightsFaresInformationData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsDetailsAndFaresContentData(messagingCardData=" + this.messagingCardData + ", journeyHeaderInformationData=" + ((Object) null) + ", faresInformationData=" + this.faresInformationData + ")";
    }

    public FlightsDetailsAndFaresContentData(DnfFlightsMessagingCardData dnfFlightsMessagingCardData, C31402y c31402y, DnfFlightsFaresInformationData dnfFlightsFaresInformationData) {
        this.messagingCardData = dnfFlightsMessagingCardData;
        this.faresInformationData = dnfFlightsFaresInformationData;
    }

    public /* synthetic */ FlightsDetailsAndFaresContentData(DnfFlightsMessagingCardData dnfFlightsMessagingCardData, C31402y c31402y, DnfFlightsFaresInformationData dnfFlightsFaresInformationData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : dnfFlightsMessagingCardData, (i14 & 2) != 0 ? null : c31402y, (i14 & 4) != 0 ? null : dnfFlightsFaresInformationData);
    }
}
