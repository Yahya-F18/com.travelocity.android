package yb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: LodgingPriceAlertSignals.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lyb2/b;", "Lvj0/c;", "", "", "topic", "payload", "<init>", "(Ljava/lang/String;Lkotlin/Unit;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkotlin/Unit;", "()Lkotlin/Unit;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yb2.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingPriceAlertsNonBoundQueryReadySignal implements InterfaceC77834c<String, Unit> {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String topic;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Unit payload;

    public LodgingPriceAlertsNonBoundQueryReadySignal(@NotNull String topic, Unit unit) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.topic = topic;
        this.payload = unit;
    }

    @Override // vj0.InterfaceC77834c
    /* renamed from: a, reason: from getter */
    public Unit getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public String getTopic() {
        return this.topic;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingPriceAlertsNonBoundQueryReadySignal)) {
            return false;
        }
        LodgingPriceAlertsNonBoundQueryReadySignal lodgingPriceAlertsNonBoundQueryReadySignal = (LodgingPriceAlertsNonBoundQueryReadySignal) other;
        return Intrinsics.m123810e(this.topic, lodgingPriceAlertsNonBoundQueryReadySignal.topic) && Intrinsics.m123810e(this.payload, lodgingPriceAlertsNonBoundQueryReadySignal.payload);
    }

    public int hashCode() {
        int iHashCode = this.topic.hashCode() * 31;
        Unit unit = this.payload;
        return iHashCode + (unit == null ? 0 : unit.hashCode());
    }

    @NotNull
    public String toString() {
        return "LodgingPriceAlertsNonBoundQueryReadySignal(topic=" + this.topic + ", payload=" + this.payload + ")";
    }

    public /* synthetic */ LodgingPriceAlertsNonBoundQueryReadySignal(String str, Unit unit, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "NON_QUERY_COMPONENT_READY" : str, unit);
    }
}
