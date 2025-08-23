package ji2;

import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: RewardsHubSignals.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lji2/g;", "", "", "", "topic", "payload", "<init>", "(Ljava/lang/String;Lkotlin/Unit;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkotlin/Unit;", "()Lkotlin/Unit;", "loyalty-signals_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ji2.g, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class Reload implements InterfaceC77834c {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String topic;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Unit payload;

    /* JADX WARN: Multi-variable type inference failed */
    public Reload() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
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
        if (!(other instanceof Reload)) {
            return false;
        }
        Reload reload = (Reload) other;
        return Intrinsics.m123810e(this.topic, reload.topic) && Intrinsics.m123810e(this.payload, reload.payload);
    }

    public int hashCode() {
        int iHashCode = this.topic.hashCode() * 31;
        Unit unit = this.payload;
        return iHashCode + (unit == null ? 0 : unit.hashCode());
    }

    @NotNull
    public String toString() {
        return "Reload(topic=" + this.topic + ", payload=" + this.payload + ")";
    }

    public Reload(@NotNull String topic, Unit unit) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.topic = topic;
        this.payload = unit;
    }

    public /* synthetic */ Reload(String str, Unit unit, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "RewardsHubReload" : str, (i14 & 2) != 0 ? null : unit);
    }
}
