package p32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneyDetails.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lp32/y;", "", "", "sectionLabel", "", "Lp32/u;", "journeyConnectionInformation", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p32.y, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class JourneySections {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String sectionLabel;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<JourneyConnectionInformation> journeyConnectionInformation;

    public JourneySections(String str, @NotNull List<JourneyConnectionInformation> journeyConnectionInformation) {
        Intrinsics.checkNotNullParameter(journeyConnectionInformation, "journeyConnectionInformation");
        this.sectionLabel = str;
        this.journeyConnectionInformation = journeyConnectionInformation;
    }

    @NotNull
    /* renamed from: a */
    public final List<JourneyConnectionInformation> m185949a() {
        return this.journeyConnectionInformation;
    }

    /* renamed from: b, reason: from getter */
    public final String getSectionLabel() {
        return this.sectionLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneySections)) {
            return false;
        }
        JourneySections journeySections = (JourneySections) other;
        return Intrinsics.m123810e(this.sectionLabel, journeySections.sectionLabel) && Intrinsics.m123810e(this.journeyConnectionInformation, journeySections.journeyConnectionInformation);
    }

    public int hashCode() {
        String str = this.sectionLabel;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.journeyConnectionInformation.hashCode();
    }

    @NotNull
    public String toString() {
        return "JourneySections(sectionLabel=" + this.sectionLabel + ", journeyConnectionInformation=" + this.journeyConnectionInformation + ")";
    }
}
