package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AncillaryJourneySelectionsInput.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0010R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lmd0/yk;", "", "", "journeyIndex", "Lma/w0;", "Lmd0/ny0;", "journeyStatus", "", "Lmd0/hp3;", "travellerAncillarySelections", "<init>", "(ILma/w0;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.yk, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class AncillaryJourneySelectionsInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int journeyIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ny0> journeyStatus;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TravellerAncillarySelectionInput> travellerAncillarySelections;

    /* JADX WARN: Multi-variable type inference failed */
    public AncillaryJourneySelectionsInput(int i14, @NotNull AbstractC46506w0<? extends ny0> journeyStatus, @NotNull List<TravellerAncillarySelectionInput> travellerAncillarySelections) {
        Intrinsics.checkNotNullParameter(journeyStatus, "journeyStatus");
        Intrinsics.checkNotNullParameter(travellerAncillarySelections, "travellerAncillarySelections");
        this.journeyIndex = i14;
        this.journeyStatus = journeyStatus;
        this.travellerAncillarySelections = travellerAncillarySelections;
    }

    /* renamed from: a, reason: from getter */
    public final int getJourneyIndex() {
        return this.journeyIndex;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<ny0> m162874b() {
        return this.journeyStatus;
    }

    @NotNull
    /* renamed from: c */
    public final List<TravellerAncillarySelectionInput> m162875c() {
        return this.travellerAncillarySelections;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AncillaryJourneySelectionsInput)) {
            return false;
        }
        AncillaryJourneySelectionsInput ancillaryJourneySelectionsInput = (AncillaryJourneySelectionsInput) other;
        return this.journeyIndex == ancillaryJourneySelectionsInput.journeyIndex && Intrinsics.m123810e(this.journeyStatus, ancillaryJourneySelectionsInput.journeyStatus) && Intrinsics.m123810e(this.travellerAncillarySelections, ancillaryJourneySelectionsInput.travellerAncillarySelections);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.journeyIndex) * 31) + this.journeyStatus.hashCode()) * 31) + this.travellerAncillarySelections.hashCode();
    }

    @NotNull
    public String toString() {
        return "AncillaryJourneySelectionsInput(journeyIndex=" + this.journeyIndex + ", journeyStatus=" + this.journeyStatus + ", travellerAncillarySelections=" + this.travellerAncillarySelections + ")";
    }

    public /* synthetic */ AncillaryJourneySelectionsInput(int i14, AbstractC46506w0 abstractC46506w0, List list, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, (i15 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, list);
    }
}
