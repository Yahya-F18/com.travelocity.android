package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Signals.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lc53/y;", "", "Lc53/x;", "signal", "", "Lc53/a0;", "values", "<init>", "(Lc53/x;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lc53/x;", "()Lc53/x;", "b", "Ljava/util/List;", "()Ljava/util/List;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c53.y, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class SignalEvent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Signal signal;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SignalPair> values;

    public SignalEvent(@NotNull Signal signal, @NotNull List<SignalPair> values) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(values, "values");
        this.signal = signal;
        this.values = values;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Signal getSignal() {
        return this.signal;
    }

    @NotNull
    /* renamed from: b */
    public final List<SignalPair> m31542b() {
        return this.values;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignalEvent)) {
            return false;
        }
        SignalEvent signalEvent = (SignalEvent) other;
        return Intrinsics.m123810e(this.signal, signalEvent.signal) && Intrinsics.m123810e(this.values, signalEvent.values);
    }

    public int hashCode() {
        return (this.signal.hashCode() * 31) + this.values.hashCode();
    }

    @NotNull
    public String toString() {
        return "SignalEvent(signal=" + this.signal + ", values=" + this.values + ")";
    }
}
