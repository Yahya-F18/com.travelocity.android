package w32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mp.FlightSelectableBaggageCardFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSelectableBaggageCardContent.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lw32/l;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lw32/l$a;", "Lw32/l$b;", "Lw32/l$c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w32.l */
/* loaded from: classes19.dex */
public abstract class AbstractC78820l {

    /* compiled from: FlightSelectableBaggageCardContent.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001a\u0010\"¨\u0006#"}, m122960d2 = {"Lw32/l$a;", "Lw32/l;", "Lmp/k0$a;", "ancillaryApplicability", "Lmp/k0$b;", "bagsSteppedExpandoLink", "Lmp/k0$h;", "weightSelectionRadioGroup", "Lw32/f;", "baggageInfo", "<init>", "(Lmp/k0$a;Lmp/k0$b;Lmp/k0$h;Lw32/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmp/k0$a;", "()Lmp/k0$a;", "b", "Lmp/k0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmp/k0$b;", "Lmp/k0$h;", "d", "()Lmp/k0$h;", "Lw32/f;", "()Lw32/f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w32.l$a, reason: from toString */
    public static final /* data */ class AncillaryApplicabilityContent extends AbstractC78820l {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightSelectableBaggageCardFragment.AncillaryApplicability ancillaryApplicability;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightSelectableBaggageCardFragment.BagSelectionExpando bagsSteppedExpandoLink;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightSelectableBaggageCardFragment.WeightSelectionRadioGroup weightSelectionRadioGroup;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final BaggageCardInfo baggageInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AncillaryApplicabilityContent(@NotNull FlightSelectableBaggageCardFragment.AncillaryApplicability ancillaryApplicability, FlightSelectableBaggageCardFragment.BagSelectionExpando bagSelectionExpando, FlightSelectableBaggageCardFragment.WeightSelectionRadioGroup weightSelectionRadioGroup, @NotNull BaggageCardInfo baggageInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(ancillaryApplicability, "ancillaryApplicability");
            Intrinsics.checkNotNullParameter(baggageInfo, "baggageInfo");
            this.ancillaryApplicability = ancillaryApplicability;
            this.bagsSteppedExpandoLink = bagSelectionExpando;
            this.weightSelectionRadioGroup = weightSelectionRadioGroup;
            this.baggageInfo = baggageInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightSelectableBaggageCardFragment.AncillaryApplicability getAncillaryApplicability() {
            return this.ancillaryApplicability;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final BaggageCardInfo getBaggageInfo() {
            return this.baggageInfo;
        }

        /* renamed from: c, reason: from getter */
        public final FlightSelectableBaggageCardFragment.BagSelectionExpando getBagsSteppedExpandoLink() {
            return this.bagsSteppedExpandoLink;
        }

        /* renamed from: d, reason: from getter */
        public final FlightSelectableBaggageCardFragment.WeightSelectionRadioGroup getWeightSelectionRadioGroup() {
            return this.weightSelectionRadioGroup;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AncillaryApplicabilityContent)) {
                return false;
            }
            AncillaryApplicabilityContent ancillaryApplicabilityContent = (AncillaryApplicabilityContent) other;
            return Intrinsics.m123810e(this.ancillaryApplicability, ancillaryApplicabilityContent.ancillaryApplicability) && Intrinsics.m123810e(this.bagsSteppedExpandoLink, ancillaryApplicabilityContent.bagsSteppedExpandoLink) && Intrinsics.m123810e(this.weightSelectionRadioGroup, ancillaryApplicabilityContent.weightSelectionRadioGroup) && Intrinsics.m123810e(this.baggageInfo, ancillaryApplicabilityContent.baggageInfo);
        }

        public int hashCode() {
            int iHashCode = this.ancillaryApplicability.hashCode() * 31;
            FlightSelectableBaggageCardFragment.BagSelectionExpando bagSelectionExpando = this.bagsSteppedExpandoLink;
            int iHashCode2 = (iHashCode + (bagSelectionExpando == null ? 0 : bagSelectionExpando.hashCode())) * 31;
            FlightSelectableBaggageCardFragment.WeightSelectionRadioGroup weightSelectionRadioGroup = this.weightSelectionRadioGroup;
            return ((iHashCode2 + (weightSelectionRadioGroup != null ? weightSelectionRadioGroup.hashCode() : 0)) * 31) + this.baggageInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "AncillaryApplicabilityContent(ancillaryApplicability=" + this.ancillaryApplicability + ", bagsSteppedExpandoLink=" + this.bagsSteppedExpandoLink + ", weightSelectionRadioGroup=" + this.weightSelectionRadioGroup + ", baggageInfo=" + this.baggageInfo + ")";
        }
    }

    /* compiled from: FlightSelectableBaggageCardContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lw32/l$b;", "Lw32/l;", "<init>", "()V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w32.l$b */
    public static final class b extends AbstractC78820l {

        /* renamed from: a */
        @NotNull
        public static final b f323462a = new b();

        public b() {
            super(null);
        }
    }

    /* compiled from: FlightSelectableBaggageCardContent.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lw32/l$c;", "Lw32/l;", "Lmp/k0$f;", "selectableAncillary", "Lw32/f;", "baggageInfo", "<init>", "(Lmp/k0$f;Lw32/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmp/k0$f;", "b", "()Lmp/k0$f;", "Lw32/f;", "()Lw32/f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w32.l$c, reason: from toString */
    public static final /* data */ class SelectableAncillaryContent extends AbstractC78820l {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightSelectableBaggageCardFragment.SelectableBaggageAncillary selectableAncillary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BaggageCardInfo baggageInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectableAncillaryContent(@NotNull FlightSelectableBaggageCardFragment.SelectableBaggageAncillary selectableAncillary, @NotNull BaggageCardInfo baggageInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(selectableAncillary, "selectableAncillary");
            Intrinsics.checkNotNullParameter(baggageInfo, "baggageInfo");
            this.selectableAncillary = selectableAncillary;
            this.baggageInfo = baggageInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BaggageCardInfo getBaggageInfo() {
            return this.baggageInfo;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final FlightSelectableBaggageCardFragment.SelectableBaggageAncillary getSelectableAncillary() {
            return this.selectableAncillary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SelectableAncillaryContent)) {
                return false;
            }
            SelectableAncillaryContent selectableAncillaryContent = (SelectableAncillaryContent) other;
            return Intrinsics.m123810e(this.selectableAncillary, selectableAncillaryContent.selectableAncillary) && Intrinsics.m123810e(this.baggageInfo, selectableAncillaryContent.baggageInfo);
        }

        public int hashCode() {
            return (this.selectableAncillary.hashCode() * 31) + this.baggageInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectableAncillaryContent(selectableAncillary=" + this.selectableAncillary + ", baggageInfo=" + this.baggageInfo + ")";
        }
    }

    public /* synthetic */ AbstractC78820l(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC78820l() {
    }
}
