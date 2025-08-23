package p794z;

import androidx.compose.foundation.gestures.InterfaceC1916h0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C76922l;
import kotlin.C76926m;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnapFlingBehavior.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JW\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\fH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lz/m;", "Lz/b;", "", "Lv/m;", "Lv/i;", "animationSpec", "<init>", "(Lv/i;)V", "Landroidx/compose/foundation/gestures/h0;", "scope", "offset", "velocity", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "delta", "", "onAnimationStep", "Lz/a;", "b", "(Landroidx/compose/foundation/gestures/h0;FFLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/i;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: z.m */
/* loaded from: classes.dex */
public final class C86422m implements InterfaceC86411b<Float, C76926m> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76910i<Float> animationSpec;

    public C86422m(@NotNull InterfaceC76910i<Float> interfaceC76910i) {
        this.animationSpec = interfaceC76910i;
    }

    @Override // p794z.InterfaceC86411b
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Object mo271151a(InterfaceC1916h0 interfaceC1916h0, Float f14, Float f15, Function1<? super Float, Unit> function1, Continuation continuation) {
        return m271210b(interfaceC1916h0, f14.floatValue(), f15.floatValue(), function1, continuation);
    }

    /* renamed from: b */
    public Object m271210b(@NotNull InterfaceC1916h0 interfaceC1916h0, float f14, float f15, @NotNull Function1<? super Float, Unit> function1, @NotNull Continuation<? super C86410a<Float, C76926m>> continuation) {
        Object objM271199h = C86418i.m271199h(interfaceC1916h0, Math.abs(f14) * Math.signum(f15), f14, C76922l.m241014c(0.0f, f15, 0L, 0L, false, 28, null), this.animationSpec, function1, continuation);
        return objM271199h == C23268a.m68194g() ? objM271199h : (C86410a) objM271199h;
    }
}
