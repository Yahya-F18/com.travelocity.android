package kl1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.FlightSearchCriteriaInput;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingCard.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lkl1/o;", "", "Lmd0/uy0;", "criteria", "Lmd3/e;", "cardHeadingStyle", "<init>", "(Lmd0/uy0;Lmd3/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/uy0;", "b", "()Lmd0/uy0;", "Lmd3/e;", "()Lmd3/e;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kl1.o, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class BookingServicingCardProperties {

    /* renamed from: c */
    public static final int f158614c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final FlightSearchCriteriaInput criteria;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC52077e cardHeadingStyle;

    public BookingServicingCardProperties(FlightSearchCriteriaInput flightSearchCriteriaInput, @NotNull AbstractC52077e cardHeadingStyle) {
        Intrinsics.checkNotNullParameter(cardHeadingStyle, "cardHeadingStyle");
        this.criteria = flightSearchCriteriaInput;
        this.cardHeadingStyle = cardHeadingStyle;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC52077e getCardHeadingStyle() {
        return this.cardHeadingStyle;
    }

    /* renamed from: b, reason: from getter */
    public final FlightSearchCriteriaInput getCriteria() {
        return this.criteria;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingCardProperties)) {
            return false;
        }
        BookingServicingCardProperties bookingServicingCardProperties = (BookingServicingCardProperties) other;
        return Intrinsics.m123810e(this.criteria, bookingServicingCardProperties.criteria) && Intrinsics.m123810e(this.cardHeadingStyle, bookingServicingCardProperties.cardHeadingStyle);
    }

    public int hashCode() {
        FlightSearchCriteriaInput flightSearchCriteriaInput = this.criteria;
        return ((flightSearchCriteriaInput == null ? 0 : flightSearchCriteriaInput.hashCode()) * 31) + this.cardHeadingStyle.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingCardProperties(criteria=" + this.criteria + ", cardHeadingStyle=" + this.cardHeadingStyle + ")";
    }

    public /* synthetic */ BookingServicingCardProperties(FlightSearchCriteriaInput flightSearchCriteriaInput, AbstractC52077e abstractC52077e, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(flightSearchCriteriaInput, (i14 & 2) != 0 ? AbstractC52077e.i.f208233b : abstractC52077e);
    }
}
