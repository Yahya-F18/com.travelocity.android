package androidx.compose.foundation;

import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.C41123b;
import kotlin.ranges.ClosedFloatingPointRange;
import lu3.C45420c;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p659v1.ProgressBarRangeInfo;

/* compiled from: ProgressSemantics.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u001a5\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "value", "Lkotlin/ranges/ClosedFloatingPointRange;", "valueRange", "", "steps", "b", "(Landroidx/compose/ui/Modifier;FLkotlin/ranges/ClosedFloatingPointRange;I)Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.k1 */
/* loaded from: classes.dex */
public final class C1964k1 {

    /* compiled from: ProgressSemantics.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.k1$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f9908d;

        /* renamed from: e */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f9909e;

        /* renamed from: f */
        public final /* synthetic */ int f9910f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f14, ClosedFloatingPointRange<Float> closedFloatingPointRange, int i14) {
            super(1);
            this.f9908d = f14;
            this.f9909e = closedFloatingPointRange;
            this.f9910f = i14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            C77035t.m241652n0(interfaceC77038w, new ProgressBarRangeInfo(((Number) C41123b.m123984v(Float.valueOf(this.f9908d), this.f9909e)).floatValue(), this.f9909e, this.f9910f));
        }
    }

    /* compiled from: ProgressSemantics.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.k1$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final b f9911d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            C77035t.m241652n0(interfaceC77038w, ProgressBarRangeInfo.INSTANCE.m241430a());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m7190a(@NotNull Modifier modifier) {
        return C77028m.m241497e(modifier, true, b.f9911d);
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m7191b(@NotNull Modifier modifier, float f14, @NotNull ClosedFloatingPointRange<Float> closedFloatingPointRange, int i14) {
        return C77028m.m241497e(modifier, true, new a(f14, closedFloatingPointRange, i14));
    }

    /* renamed from: c */
    public static /* synthetic */ Modifier m7192c(Modifier modifier, float f14, ClosedFloatingPointRange closedFloatingPointRange, int i14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            closedFloatingPointRange = C45420c.m143229b(0.0f, 1.0f);
        }
        if ((i15 & 4) != 0) {
            i14 = 0;
        }
        return m7191b(modifier, f14, closedFloatingPointRange, i14);
    }
}
