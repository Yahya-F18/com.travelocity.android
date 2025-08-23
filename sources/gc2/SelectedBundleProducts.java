package gc2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStylizedText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;

/* compiled from: FlightDetailsCardData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b\u0017\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\"\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b!\u0010 ¨\u0006#"}, m122960d2 = {"Lgc2/j;", "", "Llq/fi;", "graphics", "Lgc2/h;", "primarySection", "Lge/c9;", "airportCodes", "cabinClass", "stops", "legDuration", "<init>", "(Llq/fi;Lgc2/h;Lge/c9;Lge/c9;Lge/c9;Lge/c9;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/fi;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llq/fi;", "b", "Lgc2/h;", "e", "()Lgc2/h;", "Lge/c9;", "()Lge/c9;", "d", PhoneLaunchActivity.TAG, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gc2.j, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SelectedBundleProducts {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final UIGraphicFragment graphics;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final SelectedBundlePrimarySection primarySection;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EgdsStylizedText airportCodes;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EgdsStylizedText cabinClass;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EgdsStylizedText stops;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EgdsStylizedText legDuration;

    public SelectedBundleProducts(UIGraphicFragment uIGraphicFragment, SelectedBundlePrimarySection selectedBundlePrimarySection, EgdsStylizedText egdsStylizedText, EgdsStylizedText egdsStylizedText2, EgdsStylizedText egdsStylizedText3, EgdsStylizedText egdsStylizedText4) {
        this.graphics = uIGraphicFragment;
        this.primarySection = selectedBundlePrimarySection;
        this.airportCodes = egdsStylizedText;
        this.cabinClass = egdsStylizedText2;
        this.stops = egdsStylizedText3;
        this.legDuration = egdsStylizedText4;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsStylizedText getAirportCodes() {
        return this.airportCodes;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsStylizedText getCabinClass() {
        return this.cabinClass;
    }

    /* renamed from: c, reason: from getter */
    public final UIGraphicFragment getGraphics() {
        return this.graphics;
    }

    /* renamed from: d, reason: from getter */
    public final EgdsStylizedText getLegDuration() {
        return this.legDuration;
    }

    /* renamed from: e, reason: from getter */
    public final SelectedBundlePrimarySection getPrimarySection() {
        return this.primarySection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedBundleProducts)) {
            return false;
        }
        SelectedBundleProducts selectedBundleProducts = (SelectedBundleProducts) other;
        return Intrinsics.m123810e(this.graphics, selectedBundleProducts.graphics) && Intrinsics.m123810e(this.primarySection, selectedBundleProducts.primarySection) && Intrinsics.m123810e(this.airportCodes, selectedBundleProducts.airportCodes) && Intrinsics.m123810e(this.cabinClass, selectedBundleProducts.cabinClass) && Intrinsics.m123810e(this.stops, selectedBundleProducts.stops) && Intrinsics.m123810e(this.legDuration, selectedBundleProducts.legDuration);
    }

    /* renamed from: f, reason: from getter */
    public final EgdsStylizedText getStops() {
        return this.stops;
    }

    public int hashCode() {
        UIGraphicFragment uIGraphicFragment = this.graphics;
        int iHashCode = (uIGraphicFragment == null ? 0 : uIGraphicFragment.hashCode()) * 31;
        SelectedBundlePrimarySection selectedBundlePrimarySection = this.primarySection;
        int iHashCode2 = (iHashCode + (selectedBundlePrimarySection == null ? 0 : selectedBundlePrimarySection.hashCode())) * 31;
        EgdsStylizedText egdsStylizedText = this.airportCodes;
        int iHashCode3 = (iHashCode2 + (egdsStylizedText == null ? 0 : egdsStylizedText.hashCode())) * 31;
        EgdsStylizedText egdsStylizedText2 = this.cabinClass;
        int iHashCode4 = (iHashCode3 + (egdsStylizedText2 == null ? 0 : egdsStylizedText2.hashCode())) * 31;
        EgdsStylizedText egdsStylizedText3 = this.stops;
        int iHashCode5 = (iHashCode4 + (egdsStylizedText3 == null ? 0 : egdsStylizedText3.hashCode())) * 31;
        EgdsStylizedText egdsStylizedText4 = this.legDuration;
        return iHashCode5 + (egdsStylizedText4 != null ? egdsStylizedText4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SelectedBundleProducts(graphics=" + this.graphics + ", primarySection=" + this.primarySection + ", airportCodes=" + this.airportCodes + ", cabinClass=" + this.cabinClass + ", stops=" + this.stops + ", legDuration=" + this.legDuration + ")";
    }
}
