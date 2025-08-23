package tv2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsEGSignal.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0018\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u000f\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Ltv2/o0;", "Ltv2/l0;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Boolean;", "payload", "Ltv2/r0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltv2/r0;", "()Ltv2/r0;", "topic", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tv2.o0 */
/* loaded from: classes2.dex */
public final /* data */ class C74255o0 extends AbstractC74249l0<Boolean> {

    /* renamed from: a */
    @NotNull
    public static final C74255o0 f300043a = new C74255o0();

    /* renamed from: b, reason: from kotlin metadata */
    public static final boolean payload = true;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final EnumC74261r0 topic = EnumC74261r0.f300095u;

    public C74255o0() {
        super(null);
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean getPayload() {
        return Boolean.valueOf(payload);
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public EnumC74261r0 getTopic() {
        return topic;
    }

    public boolean equals(Object other) {
        return this == other || (other instanceof C74255o0);
    }

    public int hashCode() {
        return -1051122193;
    }

    @NotNull
    public String toString() {
        return "TripsItineraryTemplateChangeFailedSignal";
    }
}
