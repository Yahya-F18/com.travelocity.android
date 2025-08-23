package q22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsEgdsStylizedText;

/* compiled from: AncillaryCardData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B=\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lq22/o;", "", "", "Lq22/n;", "primary", "secondaryContent", "", "tertiary", "Llq/m5;", "tertiaryContent", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Llq/m5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "Llq/m5;", "()Llq/m5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q22.o, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsCategorizedListSection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AbstractC61876n> primary;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AbstractC61876n> secondaryContent;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String tertiary;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FlightsEgdsStylizedText tertiaryContent;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsCategorizedListSection(@NotNull List<? extends AbstractC61876n> primary, @NotNull List<? extends AbstractC61876n> secondaryContent, String str, FlightsEgdsStylizedText flightsEgdsStylizedText) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaryContent, "secondaryContent");
        this.primary = primary;
        this.secondaryContent = secondaryContent;
        this.tertiary = str;
        this.tertiaryContent = flightsEgdsStylizedText;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC61876n> m193053a() {
        return this.primary;
    }

    @NotNull
    /* renamed from: b */
    public final List<AbstractC61876n> m193054b() {
        return this.secondaryContent;
    }

    /* renamed from: c, reason: from getter */
    public final String getTertiary() {
        return this.tertiary;
    }

    /* renamed from: d, reason: from getter */
    public final FlightsEgdsStylizedText getTertiaryContent() {
        return this.tertiaryContent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsCategorizedListSection)) {
            return false;
        }
        FlightsCategorizedListSection flightsCategorizedListSection = (FlightsCategorizedListSection) other;
        return Intrinsics.m123810e(this.primary, flightsCategorizedListSection.primary) && Intrinsics.m123810e(this.secondaryContent, flightsCategorizedListSection.secondaryContent) && Intrinsics.m123810e(this.tertiary, flightsCategorizedListSection.tertiary) && Intrinsics.m123810e(this.tertiaryContent, flightsCategorizedListSection.tertiaryContent);
    }

    public int hashCode() {
        int iHashCode = ((this.primary.hashCode() * 31) + this.secondaryContent.hashCode()) * 31;
        String str = this.tertiary;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        FlightsEgdsStylizedText flightsEgdsStylizedText = this.tertiaryContent;
        return iHashCode2 + (flightsEgdsStylizedText != null ? flightsEgdsStylizedText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsCategorizedListSection(primary=" + this.primary + ", secondaryContent=" + this.secondaryContent + ", tertiary=" + this.tertiary + ", tertiaryContent=" + this.tertiaryContent + ")";
    }
}
