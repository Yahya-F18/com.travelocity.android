package tv2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import tv2.InterfaceC74271w0;

/* compiled from: TripMutationSignals.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u0005\u0010\b¨\u0006\u000e"}, m122960d2 = {"Ltv2/z;", "", "<init>", "()V", "Ltv2/y;", "b", "Ltv2/y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltv2/y;", "mutationEndSignal", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "mutationStartSignal", "d", "mutationErrorSignal", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tv2.z */
/* loaded from: classes2.dex */
public final class C74274z {

    /* renamed from: a */
    @NotNull
    public static final C74274z f300130a = new C74274z();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final C74273y mutationEndSignal = new C74273y(InterfaceC74271w0.a.f300123a, null, 2, null);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final C74273y mutationStartSignal = new C74273y(InterfaceC74271w0.c.f300125a, null, 2, null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final C74273y mutationErrorSignal = new C74273y(InterfaceC74271w0.b.f300124a, null, 2, null);

    @NotNull
    /* renamed from: a */
    public final C74273y m234046a() {
        return mutationEndSignal;
    }

    @NotNull
    /* renamed from: b */
    public final C74273y m234047b() {
        return mutationErrorSignal;
    }

    @NotNull
    /* renamed from: c */
    public final C74273y m234048c() {
        return mutationStartSignal;
    }
}
