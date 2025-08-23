package il1;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.Option;

/* compiled from: BookingServicingStepperData.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, m122960d2 = {"Lil1/a;", "", "", "selectChildLabel", "", "Lsb3/t;", UrlParamsAndKeys.optionsParam, "youngestChildAgeText", "childAgeUpdatedLabel", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getSelectChildLabel", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getYoungestChildAgeText", "d", "getChildAgeUpdatedLabel", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: il1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AgeSelectorData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String selectChildLabel;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Option> options;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String youngestChildAgeText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String childAgeUpdatedLabel;

    public AgeSelectorData(@NotNull String selectChildLabel, @NotNull List<Option> options, @NotNull String youngestChildAgeText, @NotNull String childAgeUpdatedLabel) {
        Intrinsics.checkNotNullParameter(selectChildLabel, "selectChildLabel");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(youngestChildAgeText, "youngestChildAgeText");
        Intrinsics.checkNotNullParameter(childAgeUpdatedLabel, "childAgeUpdatedLabel");
        this.selectChildLabel = selectChildLabel;
        this.options = options;
        this.youngestChildAgeText = youngestChildAgeText;
        this.childAgeUpdatedLabel = childAgeUpdatedLabel;
    }

    @NotNull
    /* renamed from: a */
    public final List<Option> m104338a() {
        return this.options;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AgeSelectorData)) {
            return false;
        }
        AgeSelectorData ageSelectorData = (AgeSelectorData) other;
        return Intrinsics.m123810e(this.selectChildLabel, ageSelectorData.selectChildLabel) && Intrinsics.m123810e(this.options, ageSelectorData.options) && Intrinsics.m123810e(this.youngestChildAgeText, ageSelectorData.youngestChildAgeText) && Intrinsics.m123810e(this.childAgeUpdatedLabel, ageSelectorData.childAgeUpdatedLabel);
    }

    public int hashCode() {
        return (((((this.selectChildLabel.hashCode() * 31) + this.options.hashCode()) * 31) + this.youngestChildAgeText.hashCode()) * 31) + this.childAgeUpdatedLabel.hashCode();
    }

    @NotNull
    public String toString() {
        return "AgeSelectorData(selectChildLabel=" + this.selectChildLabel + ", options=" + this.options + ", youngestChildAgeText=" + this.youngestChildAgeText + ", childAgeUpdatedLabel=" + this.childAgeUpdatedLabel + ")";
    }
}
