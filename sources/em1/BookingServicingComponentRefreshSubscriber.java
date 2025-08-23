package em1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingReviewRefreshSignal.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lem1/a;", "", "Lkotlin/Function1;", "Lem1/b;", "", "onSignal", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: em1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class BookingServicingComponentRefreshSubscriber {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<AbstractC25168b, Unit> onSignal;

    /* JADX WARN: Multi-variable type inference failed */
    public BookingServicingComponentRefreshSubscriber(@NotNull Function1<? super AbstractC25168b, Unit> onSignal) {
        Intrinsics.checkNotNullParameter(onSignal, "onSignal");
        this.onSignal = onSignal;
    }

    @NotNull
    /* renamed from: a */
    public final Function1<AbstractC25168b, Unit> m74822a() {
        return this.onSignal;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BookingServicingComponentRefreshSubscriber) && Intrinsics.m123810e(this.onSignal, ((BookingServicingComponentRefreshSubscriber) other).onSignal);
    }

    public int hashCode() {
        return this.onSignal.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingComponentRefreshSubscriber(onSignal=" + this.onSignal + ")";
    }
}
