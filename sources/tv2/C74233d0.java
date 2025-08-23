package tv2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsEGSignal.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u0006\u0010\f¨\u0006\u000e"}, m122960d2 = {"Ltv2/d0;", "Ltv2/l0;", "", "<init>", "()V", "Ltv2/r0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltv2/r0;", "b", "()Ltv2/r0;", "topic", "Lkotlin/Unit;", "()Lkotlin/Unit;", "payload", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tv2.d0 */
/* loaded from: classes2.dex */
public final class C74233d0 extends AbstractC74249l0<Unit> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC74261r0 topic;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Unit payload;

    public C74233d0() {
        super(null);
        this.topic = EnumC74261r0.f300089o;
        this.payload = Unit.f159932a;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: from getter */
    public Unit getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public EnumC74261r0 getTopic() {
        return this.topic;
    }
}
