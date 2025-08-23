package aw3;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20875c0;
import kotlin.C7174r;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import zv3.EnumC88742a;

/* compiled from: StateFlow.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a=\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010\"\u0014\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, m122960d2 = {"T", "value", "Law3/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Law3/e0;", "Law3/s0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Lzv3/a;", "onBufferOverflow", "Law3/i;", "d", "(Law3/s0;Lkotlin/coroutines/CoroutineContext;ILzv3/a;)Law3/i;", "Lcw3/c0;", "Lcw3/c0;", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "b", "PENDING", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aw3.u0 */
/* loaded from: classes11.dex */
public final class C5629u0 {

    /* renamed from: a */
    @NotNull
    public static final C20875c0 f29925a = new C20875c0(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE);

    /* renamed from: b */
    @NotNull
    public static final C20875c0 f29926b = new C20875c0("PENDING");

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC5597e0<T> m25784a(T t14) {
        if (t14 == null) {
            t14 = (T) C7174r.f37368a;
        }
        return new C5627t0(t14);
    }

    @NotNull
    /* renamed from: d */
    public static final <T> InterfaceC5604i<T> m25787d(@NotNull InterfaceC5625s0<? extends T> interfaceC5625s0, @NotNull CoroutineContext coroutineContext, int i14, @NotNull EnumC88742a enumC88742a) {
        return (((i14 < 0 || i14 >= 2) && i14 != -2) || enumC88742a != EnumC88742a.f367005e) ? C5609k0.m25718e(interfaceC5625s0, coroutineContext, i14, enumC88742a) : interfaceC5625s0;
    }
}
