package androidx.compose.foundation.gestures;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;

/* compiled from: TransformableState.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aZ\u0010\u000b\u001a\u00020\n2K\u0010\t\u001aG\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\\\u0010\r\u001a\u00020\n2K\u0010\t\u001aG\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0000H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "zoomChange", "Ld1/g;", "panChange", "rotationChange", "", "onTransformation", "Landroidx/compose/foundation/gestures/z0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/gestures/z0;", "b", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/gestures/z0;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.gestures.a1 */
/* loaded from: classes.dex */
public final class C1901a1 {

    /* compiled from: TransformableState.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "z", "Ld1/g;", "p", "r", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FJF)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.a1$a */
    public static final class a extends Lambda implements Function3<Float, C21061g, Float, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<Function3<Float, C21061g, Float, Unit>> f9235d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53426d3<? extends Function3<? super Float, ? super C21061g, ? super Float, Unit>> interfaceC53426d3) {
            super(3);
            this.f9235d = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m6820a(float f14, long j14, float f15) {
            this.f9235d.getValue().invoke(Float.valueOf(f14), C21061g.m61887d(j14), Float.valueOf(f15));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Float f14, C21061g c21061g, Float f15) {
            m6820a(f14.floatValue(), c21061g.getPackedValue(), f15.floatValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC1952z0 m6818a(@NotNull Function3<? super Float, ? super C21061g, ? super Float, Unit> function3) {
        return new C1925m(function3);
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC1952z0 m6819b(@NotNull Function3<? super Float, ? super C21061g, ? super Float, Unit> function3, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1681419281, i14, -1, "androidx.compose.foundation.gestures.rememberTransformableState (TransformableState.kt:116)");
        }
        InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(function3, interfaceC3048a, i14 & 14);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = m6818a(new a(interfaceC53426d3M167631r));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC1952z0 interfaceC1952z0 = (InterfaceC1952z0) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC1952z0;
    }
}
