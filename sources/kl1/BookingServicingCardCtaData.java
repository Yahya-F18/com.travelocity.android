package kl1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.BookingServicingClientActionFragment;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: BookingServicingCardElement.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R%\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lkl1/a;", "", "Lkotlin/Function1;", "Lre/g3;", "", "onClick", "Lxb3/k;", "buttonType", "<init>", "(Lkotlin/jvm/functions/Function1;Lxb3/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "Lxb3/k;", "()Lxb3/k;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kl1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class BookingServicingCardCtaData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Function1<BookingServicingClientActionFragment, Unit> onClick;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC82441k buttonType;

    /* JADX WARN: Multi-variable type inference failed */
    public BookingServicingCardCtaData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC82441k getButtonType() {
        return this.buttonType;
    }

    /* renamed from: b */
    public final Function1<BookingServicingClientActionFragment, Unit> m122351b() {
        return this.onClick;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingCardCtaData)) {
            return false;
        }
        BookingServicingCardCtaData bookingServicingCardCtaData = (BookingServicingCardCtaData) other;
        return Intrinsics.m123810e(this.onClick, bookingServicingCardCtaData.onClick) && Intrinsics.m123810e(this.buttonType, bookingServicingCardCtaData.buttonType);
    }

    public int hashCode() {
        Function1<BookingServicingClientActionFragment, Unit> function1 = this.onClick;
        return ((function1 == null ? 0 : function1.hashCode()) * 31) + this.buttonType.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingCardCtaData(onClick=" + this.onClick + ", buttonType=" + this.buttonType + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BookingServicingCardCtaData(Function1<? super BookingServicingClientActionFragment, Unit> function1, @NotNull AbstractC82441k buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.onClick = function1;
        this.buttonType = buttonType;
    }

    public /* synthetic */ BookingServicingCardCtaData(Function1 function1, AbstractC82441k abstractC82441k, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : function1, (i14 & 2) != 0 ? new AbstractC82441k.Primary(EnumC82438h.f340253g) : abstractC82441k);
    }
}
