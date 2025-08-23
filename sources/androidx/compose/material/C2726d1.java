package androidx.compose.material;

import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C76878a;
import kotlin.C76927m0;
import kotlin.C76969y1;
import kotlin.CubicBezierEasing;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0013i;
import p396l2.C42759h;

/* compiled from: Elevation.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001aA\u0010\u0007\u001a\u00020\u0006*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000b\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, m122960d2 = {"Lv/a;", "Ll2/h;", "target", "La0/i;", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "", "d", "(Lv/a;FLa0/i;La0/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lv/y1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/y1;", "DefaultIncomingSpec", "b", "DefaultOutgoingSpec", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "HoveredOutgoingSpec", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.d1 */
/* loaded from: classes.dex */
public final class C2726d1 {

    /* renamed from: a */
    @NotNull
    public static final C76969y1<C42759h> f14467a = new C76969y1<>(Constants.SWIPE_MIN_DISTANCE, 0, C76927m0.m241042d(), 2, null);

    /* renamed from: b */
    @NotNull
    public static final C76969y1<C42759h> f14468b = new C76969y1<>(150, 0, new CubicBezierEasing(0.4f, 0.0f, 0.6f, 1.0f), 2, null);

    /* renamed from: c */
    @NotNull
    public static final C76969y1<C42759h> f14469c = new C76969y1<>(Constants.SWIPE_MIN_DISTANCE, 0, new CubicBezierEasing(0.4f, 0.0f, 0.6f, 1.0f), 2, null);

    /* renamed from: d */
    public static final Object m10755d(@NotNull C76878a<C42759h, ?> c76878a, float f14, InterfaceC0013i interfaceC0013i, InterfaceC0013i interfaceC0013i2, @NotNull Continuation<? super Unit> continuation) {
        InterfaceC76910i<C42759h> interfaceC76910iM10694a = interfaceC0013i2 != null ? C2720c1.f14244a.m10694a(interfaceC0013i2) : interfaceC0013i != null ? C2720c1.f14244a.m10695b(interfaceC0013i) : null;
        if (interfaceC76910iM10694a != null) {
            Object objM240813g = C76878a.m240813g(c76878a, C42759h.m134760k(f14), interfaceC76910iM10694a, null, null, continuation, 12, null);
            return objM240813g == C23268a.m68194g() ? objM240813g : Unit.f159932a;
        }
        Object objM240829u = c76878a.m240829u(C42759h.m134760k(f14), continuation);
        return objM240829u == C23268a.m68194g() ? objM240829u : Unit.f159932a;
    }
}
