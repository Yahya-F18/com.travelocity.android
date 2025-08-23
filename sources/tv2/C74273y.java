package tv2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsEGSignal.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ltv2/y;", "Ltv2/l0;", "Ltv2/w0;", "payload", "Ltv2/r0;", "topic", "<init>", "(Ltv2/w0;Ltv2/r0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltv2/w0;", "()Ltv2/w0;", "b", "Ltv2/r0;", "()Ltv2/r0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tv2.y */
/* loaded from: classes2.dex */
public final class C74273y extends AbstractC74249l0<InterfaceC74271w0> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74271w0 payload;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EnumC74261r0 topic;

    public /* synthetic */ C74273y(InterfaceC74271w0 interfaceC74271w0, EnumC74261r0 enumC74261r0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC74271w0, (i14 & 2) != 0 ? EnumC74261r0.f300084j : enumC74261r0);
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: from getter */
    public InterfaceC74271w0 getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public EnumC74261r0 getTopic() {
        return this.topic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74273y(@NotNull InterfaceC74271w0 payload, @NotNull EnumC74261r0 topic) {
        super(null);
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.payload = payload;
        this.topic = topic;
    }
}
