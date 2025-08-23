package p804z9;

import androidx.compose.runtime.InterfaceC3048a;
import com.airbnb.lottie.C8619h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import p804z9.InterfaceC86933b;

/* compiled from: LottieAnimatable.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u0005*\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\u000e\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, m122960d2 = {"Lz9/b;", "d", "(Landroidx/compose/runtime/a;I)Lz9/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lz9/b;", "", "e", "(Lz9/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/airbnb/lottie/h;", "composition", "Lz9/h;", "clipSpec", "", "speed", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcom/airbnb/lottie/h;Lz9/h;F)F", "lottie-compose_release"}, m122961k = 2, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: z9.d */
/* loaded from: classes12.dex */
public final class C86935d {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC86933b m272828a() {
        return new C86934c();
    }

    /* renamed from: c */
    public static final float m272830c(C8619h c8619h, AbstractC86939h abstractC86939h, float f14) {
        if (f14 < 0.0f && c8619h == null) {
            return 1.0f;
        }
        if (c8619h == null) {
            return 0.0f;
        }
        if (f14 < 0.0f) {
            if (abstractC86939h == null) {
                return 1.0f;
            }
            return abstractC86939h.m272844a(c8619h);
        }
        if (abstractC86939h == null) {
            return 0.0f;
        }
        return abstractC86939h.m272845b(c8619h);
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC86933b m272831d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-610207901);
        interfaceC3048a.mo12197N(-3687241);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = m272828a();
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        InterfaceC86933b interfaceC86933b = (InterfaceC86933b) objMo12199O;
        interfaceC3048a.mo12221Z();
        return interfaceC86933b;
    }

    /* renamed from: e */
    public static final Object m272832e(@NotNull InterfaceC86933b interfaceC86933b, @NotNull Continuation<? super Unit> continuation) {
        Object objM272784b = InterfaceC86933b.a.m272784b(interfaceC86933b, null, m272830c(interfaceC86933b.mo272822o(), interfaceC86933b.mo272825w(), interfaceC86933b.mo272820j()), 1, false, continuation, 9, null);
        return objM272784b == C23268a.m68194g() ? objM272784b : Unit.f159932a;
    }
}
