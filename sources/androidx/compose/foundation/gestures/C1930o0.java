package androidx.compose.foundation.gestures;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScrollableState.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u0006\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lkotlin/Function1;", "", "consumeScrollDelta", "Landroidx/compose/foundation/gestures/n0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/n0;", "b", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/gestures/n0;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.gestures.o0 */
/* loaded from: classes.dex */
public final class C1930o0 {

    /* compiled from: ScrollableState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.o0$a */
    public static final class a extends Lambda implements Function1<Float, Float> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<Function1<Float, Float>> f9472d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53426d3<? extends Function1<? super Float, Float>> interfaceC53426d3) {
            super(1);
            this.f9472d = interfaceC53426d3;
        }

        @NotNull
        /* renamed from: a */
        public final Float m6978a(float f14) {
            return this.f9472d.getValue().invoke(Float.valueOf(f14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Float f14) {
            return m6978a(f14.floatValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC1928n0 m6976a(@NotNull Function1<? super Float, Float> function1) {
        return new DefaultScrollableState(function1);
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC1928n0 m6977b(@NotNull Function1<? super Float, Float> function1, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-180460798, i14, -1, "androidx.compose.foundation.gestures.rememberScrollableState (ScrollableState.kt:161)");
        }
        InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(function1, interfaceC3048a, i14 & 14);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = m6976a(new a(interfaceC53426d3M167631r));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC1928n0 interfaceC1928n0 = (InterfaceC1928n0) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC1928n0;
    }
}
