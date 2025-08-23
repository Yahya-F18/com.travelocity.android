package tv2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import u90.RefreshItineraryItem;

/* compiled from: TripsEGSignal.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u001a\u0010\r\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, m122960d2 = {"Ltv2/t;", "Ltv2/l0;", "Lu90/j$c;", "payload", "<init>", "(Lu90/j$c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lu90/j$c;", "()Lu90/j$c;", "Ltv2/r0;", "b", "Ltv2/r0;", "()Ltv2/r0;", "topic", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tv2.t */
/* loaded from: classes2.dex */
public final class C74264t extends AbstractC74249l0<RefreshItineraryItem.Primer> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RefreshItineraryItem.Primer payload;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EnumC74261r0 topic;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74264t(@NotNull RefreshItineraryItem.Primer payload) {
        super(null);
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.payload = payload;
        this.topic = EnumC74261r0.f300091q;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: from getter */
    public RefreshItineraryItem.Primer getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public EnumC74261r0 getTopic() {
        return this.topic;
    }
}
