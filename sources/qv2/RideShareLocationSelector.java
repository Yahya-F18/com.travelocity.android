package qv2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RideShareSummaryModels.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lqv2/d;", "", "Lqv2/a;", "displayValue", "", "inputValue", "<init>", "(Lqv2/a;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqv2/a;Ljava/lang/String;)Lqv2/d;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lqv2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lqv2/a;", "b", "Ljava/lang/String;", "d", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qv2.d, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class RideShareLocationSelector {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final InterfaceC63244a displayValue;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String inputValue;

    /* JADX WARN: Multi-variable type inference failed */
    public RideShareLocationSelector() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: b */
    public static /* synthetic */ RideShareLocationSelector m196667b(RideShareLocationSelector rideShareLocationSelector, InterfaceC63244a interfaceC63244a, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC63244a = rideShareLocationSelector.displayValue;
        }
        if ((i14 & 2) != 0) {
            str = rideShareLocationSelector.inputValue;
        }
        return rideShareLocationSelector.m196668a(interfaceC63244a, str);
    }

    @NotNull
    /* renamed from: a */
    public final RideShareLocationSelector m196668a(InterfaceC63244a displayValue, String inputValue) {
        return new RideShareLocationSelector(displayValue, inputValue);
    }

    /* renamed from: c, reason: from getter */
    public final InterfaceC63244a getDisplayValue() {
        return this.displayValue;
    }

    /* renamed from: d, reason: from getter */
    public final String getInputValue() {
        return this.inputValue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RideShareLocationSelector)) {
            return false;
        }
        RideShareLocationSelector rideShareLocationSelector = (RideShareLocationSelector) other;
        return Intrinsics.m123810e(this.displayValue, rideShareLocationSelector.displayValue) && Intrinsics.m123810e(this.inputValue, rideShareLocationSelector.inputValue);
    }

    public int hashCode() {
        InterfaceC63244a interfaceC63244a = this.displayValue;
        int iHashCode = (interfaceC63244a == null ? 0 : interfaceC63244a.hashCode()) * 31;
        String str = this.inputValue;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RideShareLocationSelector(displayValue=" + this.displayValue + ", inputValue=" + this.inputValue + ")";
    }

    public RideShareLocationSelector(InterfaceC63244a interfaceC63244a, String str) {
        this.displayValue = interfaceC63244a;
        this.inputValue = str;
    }

    public /* synthetic */ RideShareLocationSelector(InterfaceC63244a interfaceC63244a, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : interfaceC63244a, (i14 & 2) != 0 ? null : str);
    }
}
