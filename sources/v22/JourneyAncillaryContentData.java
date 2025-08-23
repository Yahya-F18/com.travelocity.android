package v22;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import er.FlightsBaggageAvailableFlightLegSelectionFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.EGDSTextFragment;
import p724x1.C81400d;

/* compiled from: BaggageAncillaryDetailsLoadedData.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0081\b\u0018\u00002\u00020\u0001B[\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b \u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001c\u0010\u0014R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u001e\u0010)\u001a\u0004\b*\u0010+R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001d\u001a\u0004\b$\u0010\u001f¨\u0006,"}, m122960d2 = {"Lv22/m;", "", "", "Lv22/l;", "section", "Lv22/c;", "ancillaryPerTravellerList", "Lv22/e;", "applySameAncillaryCheckBox", "", "additionalInfoText", "Llq/x0;", "errorMessage", "Lx1/d;", "weightConceptMessage", "Ler/a0$c;", "egcsDisplayAnalytic", "<init>", "(Ljava/util/List;Ljava/util/List;Lv22/e;Ljava/lang/String;Llq/x0;Lx1/d;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv22/e;", "()Lv22/e;", "d", "Ljava/lang/String;", "e", "Llq/x0;", "()Llq/x0;", "Lx1/d;", "g", "()Lx1/d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v22.m, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class JourneyAncillaryContentData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsCategorizedListData> section;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<AncillaryPerTravellerListData> ancillaryPerTravellerList;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ApplySameAncillaryCheckBox applySameAncillaryCheckBox;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String additionalInfoText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EGDSTextFragment errorMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final C81400d weightConceptMessage;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsBaggageAvailableFlightLegSelectionFragment.EgcsDisplayAnalytic> egcsDisplayAnalytic;

    public JourneyAncillaryContentData(@NotNull List<FlightsCategorizedListData> section, List<AncillaryPerTravellerListData> list, ApplySameAncillaryCheckBox applySameAncillaryCheckBox, String str, EGDSTextFragment eGDSTextFragment, C81400d c81400d, @NotNull List<FlightsBaggageAvailableFlightLegSelectionFragment.EgcsDisplayAnalytic> egcsDisplayAnalytic) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(egcsDisplayAnalytic, "egcsDisplayAnalytic");
        this.section = section;
        this.ancillaryPerTravellerList = list;
        this.applySameAncillaryCheckBox = applySameAncillaryCheckBox;
        this.additionalInfoText = str;
        this.errorMessage = eGDSTextFragment;
        this.weightConceptMessage = c81400d;
        this.egcsDisplayAnalytic = egcsDisplayAnalytic;
    }

    /* renamed from: a, reason: from getter */
    public final String getAdditionalInfoText() {
        return this.additionalInfoText;
    }

    /* renamed from: b */
    public final List<AncillaryPerTravellerListData> m242395b() {
        return this.ancillaryPerTravellerList;
    }

    /* renamed from: c, reason: from getter */
    public final ApplySameAncillaryCheckBox getApplySameAncillaryCheckBox() {
        return this.applySameAncillaryCheckBox;
    }

    @NotNull
    /* renamed from: d */
    public final List<FlightsBaggageAvailableFlightLegSelectionFragment.EgcsDisplayAnalytic> m242397d() {
        return this.egcsDisplayAnalytic;
    }

    /* renamed from: e, reason: from getter */
    public final EGDSTextFragment getErrorMessage() {
        return this.errorMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyAncillaryContentData)) {
            return false;
        }
        JourneyAncillaryContentData journeyAncillaryContentData = (JourneyAncillaryContentData) other;
        return Intrinsics.m123810e(this.section, journeyAncillaryContentData.section) && Intrinsics.m123810e(this.ancillaryPerTravellerList, journeyAncillaryContentData.ancillaryPerTravellerList) && Intrinsics.m123810e(this.applySameAncillaryCheckBox, journeyAncillaryContentData.applySameAncillaryCheckBox) && Intrinsics.m123810e(this.additionalInfoText, journeyAncillaryContentData.additionalInfoText) && Intrinsics.m123810e(this.errorMessage, journeyAncillaryContentData.errorMessage) && Intrinsics.m123810e(this.weightConceptMessage, journeyAncillaryContentData.weightConceptMessage) && Intrinsics.m123810e(this.egcsDisplayAnalytic, journeyAncillaryContentData.egcsDisplayAnalytic);
    }

    @NotNull
    /* renamed from: f */
    public final List<FlightsCategorizedListData> m242399f() {
        return this.section;
    }

    /* renamed from: g, reason: from getter */
    public final C81400d getWeightConceptMessage() {
        return this.weightConceptMessage;
    }

    public int hashCode() {
        int iHashCode = this.section.hashCode() * 31;
        List<AncillaryPerTravellerListData> list = this.ancillaryPerTravellerList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        ApplySameAncillaryCheckBox applySameAncillaryCheckBox = this.applySameAncillaryCheckBox;
        int iHashCode3 = (iHashCode2 + (applySameAncillaryCheckBox == null ? 0 : applySameAncillaryCheckBox.hashCode())) * 31;
        String str = this.additionalInfoText;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        EGDSTextFragment eGDSTextFragment = this.errorMessage;
        int iHashCode5 = (iHashCode4 + (eGDSTextFragment == null ? 0 : eGDSTextFragment.hashCode())) * 31;
        C81400d c81400d = this.weightConceptMessage;
        return ((iHashCode5 + (c81400d != null ? c81400d.hashCode() : 0)) * 31) + this.egcsDisplayAnalytic.hashCode();
    }

    @NotNull
    public String toString() {
        List<FlightsCategorizedListData> list = this.section;
        List<AncillaryPerTravellerListData> list2 = this.ancillaryPerTravellerList;
        ApplySameAncillaryCheckBox applySameAncillaryCheckBox = this.applySameAncillaryCheckBox;
        String str = this.additionalInfoText;
        EGDSTextFragment eGDSTextFragment = this.errorMessage;
        C81400d c81400d = this.weightConceptMessage;
        return "JourneyAncillaryContentData(section=" + list + ", ancillaryPerTravellerList=" + list2 + ", applySameAncillaryCheckBox=" + applySameAncillaryCheckBox + ", additionalInfoText=" + str + ", errorMessage=" + eGDSTextFragment + ", weightConceptMessage=" + ((Object) c81400d) + ", egcsDisplayAnalytic=" + this.egcsDisplayAnalytic + ")";
    }
}
