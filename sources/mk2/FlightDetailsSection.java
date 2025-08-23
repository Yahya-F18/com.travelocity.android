package mk2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsJourneyDetailsInformation;

/* compiled from: FlightsCardData.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lmk2/a;", "Ljava/io/Serializable;", "Llq/f9$c;", "expando", "", "Lmk2/h;", "expandoContent", "<init>", "(Llq/f9$c;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Llq/f9$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Llq/f9$c;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mk2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class FlightDetailsSection implements Serializable {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsJourneyDetailsInformation.Expando expando;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsJourneyDetailsInfo> expandoContent;

    public FlightDetailsSection(@NotNull FlightsJourneyDetailsInformation.Expando expando, @NotNull List<FlightsJourneyDetailsInfo> expandoContent) {
        Intrinsics.checkNotNullParameter(expando, "expando");
        Intrinsics.checkNotNullParameter(expandoContent, "expandoContent");
        this.expando = expando;
        this.expandoContent = expandoContent;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final FlightsJourneyDetailsInformation.Expando getExpando() {
        return this.expando;
    }

    @NotNull
    /* renamed from: b */
    public final List<FlightsJourneyDetailsInfo> m164813b() {
        return this.expandoContent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightDetailsSection)) {
            return false;
        }
        FlightDetailsSection flightDetailsSection = (FlightDetailsSection) other;
        return Intrinsics.m123810e(this.expando, flightDetailsSection.expando) && Intrinsics.m123810e(this.expandoContent, flightDetailsSection.expandoContent);
    }

    public int hashCode() {
        return (this.expando.hashCode() * 31) + this.expandoContent.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightDetailsSection(expando=" + this.expando + ", expandoContent=" + this.expandoContent + ")";
    }
}
