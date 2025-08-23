package u22;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.k01;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAncillaryErrorMessage;
import p714wr.EGDSStylizedTextFragment;

/* compiled from: BaggageAncillaryErrorPage.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001b\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lu22/b0;", "", "Lwr/h1;", "heading", GrowthMobileProviderImpl.MESSAGE, "Llq/a3$a;", "accessibilityMessage", "Lmd0/k01;", "id", "", "Llq/a3$b;", "analyticsList", "<init>", "(Lwr/h1;Lwr/h1;Llq/a3$a;Lmd0/k01;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwr/h1;", "()Lwr/h1;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Llq/a3$a;", "getAccessibilityMessage", "()Llq/a3$a;", "d", "Lmd0/k01;", "getId", "()Lmd0/k01;", "e", "Ljava/util/List;", "getAnalyticsList", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u22.b0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class BaggageErrorStateData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EGDSStylizedTextFragment heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EGDSStylizedTextFragment message;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final FlightsAncillaryErrorMessage.AccessibilityMessage accessibilityMessage;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final k01 id;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<FlightsAncillaryErrorMessage.AnalyticsList> analyticsList;

    public BaggageErrorStateData(EGDSStylizedTextFragment eGDSStylizedTextFragment, EGDSStylizedTextFragment eGDSStylizedTextFragment2, FlightsAncillaryErrorMessage.AccessibilityMessage accessibilityMessage, k01 k01Var, List<FlightsAncillaryErrorMessage.AnalyticsList> list) {
        this.heading = eGDSStylizedTextFragment;
        this.message = eGDSStylizedTextFragment2;
        this.accessibilityMessage = accessibilityMessage;
        this.id = k01Var;
        this.analyticsList = list;
    }

    /* renamed from: a, reason: from getter */
    public final EGDSStylizedTextFragment getHeading() {
        return this.heading;
    }

    /* renamed from: b, reason: from getter */
    public final EGDSStylizedTextFragment getMessage() {
        return this.message;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaggageErrorStateData)) {
            return false;
        }
        BaggageErrorStateData baggageErrorStateData = (BaggageErrorStateData) other;
        return Intrinsics.m123810e(this.heading, baggageErrorStateData.heading) && Intrinsics.m123810e(this.message, baggageErrorStateData.message) && Intrinsics.m123810e(this.accessibilityMessage, baggageErrorStateData.accessibilityMessage) && this.id == baggageErrorStateData.id && Intrinsics.m123810e(this.analyticsList, baggageErrorStateData.analyticsList);
    }

    public int hashCode() {
        EGDSStylizedTextFragment eGDSStylizedTextFragment = this.heading;
        int iHashCode = (eGDSStylizedTextFragment == null ? 0 : eGDSStylizedTextFragment.hashCode()) * 31;
        EGDSStylizedTextFragment eGDSStylizedTextFragment2 = this.message;
        int iHashCode2 = (iHashCode + (eGDSStylizedTextFragment2 == null ? 0 : eGDSStylizedTextFragment2.hashCode())) * 31;
        FlightsAncillaryErrorMessage.AccessibilityMessage accessibilityMessage = this.accessibilityMessage;
        int iHashCode3 = (iHashCode2 + (accessibilityMessage == null ? 0 : accessibilityMessage.hashCode())) * 31;
        k01 k01Var = this.id;
        int iHashCode4 = (iHashCode3 + (k01Var == null ? 0 : k01Var.hashCode())) * 31;
        List<FlightsAncillaryErrorMessage.AnalyticsList> list = this.analyticsList;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BaggageErrorStateData(heading=" + this.heading + ", message=" + this.message + ", accessibilityMessage=" + this.accessibilityMessage + ", id=" + this.id + ", analyticsList=" + this.analyticsList + ")";
    }
}
