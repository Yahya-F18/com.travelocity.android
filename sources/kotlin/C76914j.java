package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import kotlin.C76971z0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u001a;\u0010\u0005\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a9\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00018\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a:\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b\"\u0004\b\u0000\u0010\u00002\u001d\u0010\u001a\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0017\u0012\u0004\u0012\u00020\u00180\u0016¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001aH\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000%\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u001e\u001a\u00020\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a@\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(\"\u0004\b\u0000\u0010\u00002\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#H\u0007ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001a%\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000+\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b,\u0010-\u001a1\u00102\u001a\b\u0012\u0004\u0012\u00028\u00000.\"\u0004\b\u0000\u0010\u00002\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000.2\u0006\u00101\u001a\u000200H\u0001¢\u0006\u0004\b2\u00103\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00064"}, m122960d2 = {"T", "Lv/q;", "V", "Lv/z1;", "data", "b", "(Lv/z1;Ljava/lang/Object;)Lv/q;", "", "durationMillis", "delayMillis", "Lv/d0;", "easing", "Lv/y1;", "m", "(IILv/d0;)Lv/y1;", "", "dampingRatio", "stiffness", "visibilityThreshold", "Lv/o1;", "k", "(FFLjava/lang/Object;)Lv/o1;", "Lkotlin/Function1;", "Lv/z0$b;", "", "Lkotlin/ExtensionFunctionType;", "init", "Lv/z0;", PhoneLaunchActivity.TAG, "(Lkotlin/jvm/functions/Function1;)Lv/z0;", "iterations", "Lv/c0;", DialogElement.JSON_PROPERTY_ANIMATION, "Lv/h1;", "repeatMode", "Lv/r1;", "initialStartOffset", "Lv/i1;", "g", "(ILv/c0;Lv/h1;J)Lv/i1;", "Lv/u0;", "d", "(Lv/c0;Lv/h1;J)Lv/u0;", "Lv/k1;", "i", "(I)Lv/k1;", "Lv/i;", "animationSpec", "", "startDelayNanos", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lv/i;J)Lv/i;", "animation-core_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.j */
/* loaded from: classes.dex */
public final class C76914j {
    /* renamed from: b */
    public static final <T, V extends AbstractC76942q> V m240962b(InterfaceC76972z1<T, V> interfaceC76972z1, T t14) {
        if (t14 == null) {
            return null;
        }
        return interfaceC76972z1.mo240839a().invoke(t14);
    }

    @NotNull
    /* renamed from: c */
    public static final <T> InterfaceC76910i<T> m240963c(@NotNull InterfaceC76910i<T> interfaceC76910i, long j14) {
        return new C76940p1(interfaceC76910i, j14);
    }

    @NotNull
    /* renamed from: d */
    public static final <T> C76956u0<T> m240964d(@NotNull InterfaceC76887c0<T> interfaceC76887c0, @NotNull EnumC76908h1 enumC76908h1, long j14) {
        return new C76956u0<>(interfaceC76887c0, enumC76908h1, j14, null);
    }

    /* renamed from: e */
    public static /* synthetic */ C76956u0 m240965e(InterfaceC76887c0 interfaceC76887c0, EnumC76908h1 enumC76908h1, long j14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            enumC76908h1 = EnumC76908h1.Restart;
        }
        if ((i14 & 4) != 0) {
            j14 = C76948r1.m241090c(0, 0, 2, null);
        }
        return m240964d(interfaceC76887c0, enumC76908h1, j14);
    }

    @NotNull
    /* renamed from: f */
    public static final <T> C76971z0<T> m240966f(@NotNull Function1<? super C76971z0.b<T>, Unit> function1) {
        C76971z0.b bVar = new C76971z0.b();
        function1.invoke(bVar);
        return new C76971z0<>(bVar);
    }

    @NotNull
    /* renamed from: g */
    public static final <T> C76912i1<T> m240967g(int i14, @NotNull InterfaceC76887c0<T> interfaceC76887c0, @NotNull EnumC76908h1 enumC76908h1, long j14) {
        return new C76912i1<>(i14, interfaceC76887c0, enumC76908h1, j14, null);
    }

    /* renamed from: h */
    public static /* synthetic */ C76912i1 m240968h(int i14, InterfaceC76887c0 interfaceC76887c0, EnumC76908h1 enumC76908h1, long j14, int i15, Object obj) {
        if ((i15 & 4) != 0) {
            enumC76908h1 = EnumC76908h1.Restart;
        }
        if ((i15 & 8) != 0) {
            j14 = C76948r1.m241090c(0, 0, 2, null);
        }
        return m240967g(i14, interfaceC76887c0, enumC76908h1, j14);
    }

    @NotNull
    /* renamed from: i */
    public static final <T> C76920k1<T> m240969i(int i14) {
        return new C76920k1<>(i14);
    }

    /* renamed from: j */
    public static /* synthetic */ C76920k1 m240970j(int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = 0;
        }
        return m240969i(i14);
    }

    @NotNull
    /* renamed from: k */
    public static final <T> C76936o1<T> m240971k(float f14, float f15, T t14) {
        return new C76936o1<>(f14, f15, t14);
    }

    /* renamed from: l */
    public static /* synthetic */ C76936o1 m240972l(float f14, float f15, Object obj, int i14, Object obj2) {
        if ((i14 & 1) != 0) {
            f14 = 1.0f;
        }
        if ((i14 & 2) != 0) {
            f15 = 1500.0f;
        }
        if ((i14 & 4) != 0) {
            obj = null;
        }
        return m240971k(f14, f15, obj);
    }

    @NotNull
    /* renamed from: m */
    public static final <T> C76969y1<T> m240973m(int i14, int i15, @NotNull InterfaceC76891d0 interfaceC76891d0) {
        return new C76969y1<>(i14, i15, interfaceC76891d0);
    }

    /* renamed from: n */
    public static /* synthetic */ C76969y1 m240974n(int i14, int i15, InterfaceC76891d0 interfaceC76891d0, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = 300;
        }
        if ((i16 & 2) != 0) {
            i15 = 0;
        }
        if ((i16 & 4) != 0) {
            interfaceC76891d0 = C76927m0.m241042d();
        }
        return m240973m(i14, i15, interfaceC76891d0);
    }
}
