package ml1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kl1.BookingServicingCardProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;

/* compiled from: BookingServicingElement.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\r¨\u0006\u0017"}, m122960d2 = {"Lml1/p;", "", "Lkl1/o;", "cardProperties", "Li2/j;", "textAlign", "<init>", "(Lkl1/o;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkl1/o;", "()Lkl1/o;", "b", "I", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ml1.p, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class BookingServicingElementProperties {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final BookingServicingCardProperties cardProperties;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int textAlign;

    public /* synthetic */ BookingServicingElementProperties(BookingServicingCardProperties bookingServicingCardProperties, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(bookingServicingCardProperties, i14);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final BookingServicingCardProperties getCardProperties() {
        return this.cardProperties;
    }

    /* renamed from: b, reason: from getter */
    public final int getTextAlign() {
        return this.textAlign;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingElementProperties)) {
            return false;
        }
        BookingServicingElementProperties bookingServicingElementProperties = (BookingServicingElementProperties) other;
        return Intrinsics.m123810e(this.cardProperties, bookingServicingElementProperties.cardProperties) && C33519j.m99521k(this.textAlign, bookingServicingElementProperties.textAlign);
    }

    public int hashCode() {
        return (this.cardProperties.hashCode() * 31) + C33519j.m99522l(this.textAlign);
    }

    @NotNull
    public String toString() {
        return "BookingServicingElementProperties(cardProperties=" + this.cardProperties + ", textAlign=" + C33519j.m99523m(this.textAlign) + ")";
    }

    public BookingServicingElementProperties(BookingServicingCardProperties cardProperties, int i14) {
        Intrinsics.checkNotNullParameter(cardProperties, "cardProperties");
        this.cardProperties = cardProperties;
        this.textAlign = i14;
    }

    public /* synthetic */ BookingServicingElementProperties(BookingServicingCardProperties bookingServicingCardProperties, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? new BookingServicingCardProperties(null, null, 2, null) : bookingServicingCardProperties, (i15 & 2) != 0 ? C33519j.INSTANCE.m99530f() : i14, null);
    }
}
