package tk0;

import com.expedia.bookings.androidcommon.checkout.CheckoutFlow;
import com.expedia.bookings.apollographql.type.UISignal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorReason.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ltk0/g0;", "Ltk0/z;", "Lcom/expedia/bookings/apollographql/type/UISignal;", "signal", "<init>", "(Lcom/expedia/bookings/apollographql/type/UISignal;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lcom/expedia/bookings/apollographql/type/UISignal;", "getSignal", "()Lcom/expedia/bookings/apollographql/type/UISignal;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk0.g0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UnrecoverableSignal extends AbstractC72893z {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final UISignal signal;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnrecoverableSignal(@NotNull UISignal signal) {
        super(signal.name(), CheckoutFlow.BOOKING, null, 4, null);
        Intrinsics.checkNotNullParameter(signal, "signal");
        this.signal = signal;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UnrecoverableSignal) && this.signal == ((UnrecoverableSignal) other).signal;
    }

    public int hashCode() {
        return this.signal.hashCode();
    }

    @NotNull
    public String toString() {
        return "UnrecoverableSignal(signal=" + this.signal + ")";
    }
}
