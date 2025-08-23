package p714wr;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneySectionFragment.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/m9;", "Lma/m0;", "", "Lwr/m9$a;", "journeyConnectionInformation", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.m9, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsJourneySectionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<JourneyConnectionInformation> journeyConnectionInformation;

    /* compiled from: FlightsJourneySectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/m9$a;", "", "", "__typename", "Lwr/rh;", "journeyConnectionInformationFragment", "<init>", "(Ljava/lang/String;Lwr/rh;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/rh;", "()Lwr/rh;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.m9$a, reason: from toString */
    public static final /* data */ class JourneyConnectionInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final JourneyConnectionInformationFragment journeyConnectionInformationFragment;

        public JourneyConnectionInformation(@NotNull String __typename, @NotNull JourneyConnectionInformationFragment journeyConnectionInformationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(journeyConnectionInformationFragment, "journeyConnectionInformationFragment");
            this.__typename = __typename;
            this.journeyConnectionInformationFragment = journeyConnectionInformationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final JourneyConnectionInformationFragment getJourneyConnectionInformationFragment() {
            return this.journeyConnectionInformationFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JourneyConnectionInformation)) {
                return false;
            }
            JourneyConnectionInformation journeyConnectionInformation = (JourneyConnectionInformation) other;
            return Intrinsics.m123810e(this.__typename, journeyConnectionInformation.__typename) && Intrinsics.m123810e(this.journeyConnectionInformationFragment, journeyConnectionInformation.journeyConnectionInformationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.journeyConnectionInformationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyConnectionInformation(__typename=" + this.__typename + ", journeyConnectionInformationFragment=" + this.journeyConnectionInformationFragment + ")";
        }
    }

    public FlightsJourneySectionFragment(@NotNull List<JourneyConnectionInformation> journeyConnectionInformation) {
        Intrinsics.checkNotNullParameter(journeyConnectionInformation, "journeyConnectionInformation");
        this.journeyConnectionInformation = journeyConnectionInformation;
    }

    @NotNull
    /* renamed from: a */
    public final List<JourneyConnectionInformation> m254693a() {
        return this.journeyConnectionInformation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FlightsJourneySectionFragment) && Intrinsics.m123810e(this.journeyConnectionInformation, ((FlightsJourneySectionFragment) other).journeyConnectionInformation);
    }

    public int hashCode() {
        return this.journeyConnectionInformation.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsJourneySectionFragment(journeyConnectionInformation=" + this.journeyConnectionInformation + ")";
    }
}
