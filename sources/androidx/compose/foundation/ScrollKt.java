package androidx.compose.foundation;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.gestures.InterfaceC1951z;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p723x0.C81225c;
import p723x0.InterfaceC81233k;

/* compiled from: Scroll.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a9\u0010\f\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\r\u001a9\u0010\u000e\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\r\u001a=\u0010\u0011\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"", "initial", "Landroidx/compose/foundation/ScrollState;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroidx/compose/runtime/a;II)Landroidx/compose/foundation/ScrollState;", "Landroidx/compose/ui/Modifier;", "state", "", "enabled", "Landroidx/compose/foundation/gestures/z;", "flingBehavior", "reverseScrolling", "e", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/foundation/gestures/z;Z)Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "isScrollable", "isVertical", "d", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/foundation/gestures/z;ZZ)Landroidx/compose/ui/Modifier;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class ScrollKt {

    /* compiled from: Scroll.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/ScrollState;", "g", "()Landroidx/compose/foundation/ScrollState;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.ScrollKt$a */
    public static final class C1858a extends Lambda implements Function0<ScrollState> {

        /* renamed from: d */
        public final /* synthetic */ int f9036d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1858a(int i14) {
            super(0);
            this.f9036d = i14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final ScrollState invoke() {
            return new ScrollState(this.f9036d);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m6662a(@NotNull Modifier modifier, @NotNull ScrollState scrollState, boolean z14, InterfaceC1951z interfaceC1951z, boolean z15) {
        return m6665d(modifier, scrollState, z15, interfaceC1951z, z14, false);
    }

    /* renamed from: b */
    public static /* synthetic */ Modifier m6663b(Modifier modifier, ScrollState scrollState, boolean z14, InterfaceC1951z interfaceC1951z, boolean z15, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        if ((i14 & 4) != 0) {
            interfaceC1951z = null;
        }
        if ((i14 & 8) != 0) {
            z15 = false;
        }
        return m6662a(modifier, scrollState, z14, interfaceC1951z, z15);
    }

    @NotNull
    /* renamed from: c */
    public static final ScrollState m6664c(int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        boolean z14 = true;
        if ((i16 & 1) != 0) {
            i14 = 0;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1464256199, i15, -1, "androidx.compose.foundation.rememberScrollState (Scroll.kt:69)");
        }
        Object[] objArr = new Object[0];
        InterfaceC81233k<ScrollState, ?> interfaceC81233kM6685a = ScrollState.INSTANCE.m6685a();
        if ((((i15 & 14) ^ 6) <= 4 || !interfaceC3048a.mo12283y(i14)) && (i15 & 6) != 4) {
            z14 = false;
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C1858a(i14);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        ScrollState scrollState = (ScrollState) C81225c.m256795d(objArr, interfaceC81233kM6685a, null, (Function0) objMo12199O, interfaceC3048a, 0, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return scrollState;
    }

    /* renamed from: d */
    public static final Modifier m6665d(Modifier modifier, ScrollState scrollState, boolean z14, InterfaceC1951z interfaceC1951z, boolean z15, boolean z16) {
        final ScrollState scrollState2;
        final boolean z17;
        final InterfaceC1951z interfaceC1951z2;
        final boolean z18;
        final boolean z19;
        Function1<C3523r1, Unit> function1M15202a;
        if (C3513p1.m15203b()) {
            scrollState2 = scrollState;
            z17 = z14;
            interfaceC1951z2 = interfaceC1951z;
            z18 = z15;
            z19 = z16;
            function1M15202a = new Function1<C3523r1, Unit>() { // from class: androidx.compose.foundation.ScrollKt$scroll$$inlined$debugInspectorInfo$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
                    invoke2(c3523r1);
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull C3523r1 c3523r1) {
                    c3523r1.m15214d("scroll");
                    c3523r1.getProperties().m15356c("state", scrollState2);
                    c3523r1.getProperties().m15356c("reverseScrolling", Boolean.valueOf(z17));
                    c3523r1.getProperties().m15356c("flingBehavior", interfaceC1951z2);
                    c3523r1.getProperties().m15356c("isScrollable", Boolean.valueOf(z18));
                    c3523r1.getProperties().m15356c("isVertical", Boolean.valueOf(z19));
                }
            };
        } else {
            scrollState2 = scrollState;
            z17 = z14;
            interfaceC1951z2 = interfaceC1951z;
            z18 = z15;
            z19 = z16;
            function1M15202a = C3513p1.m15202a();
        }
        final boolean z24 = z19;
        final boolean z25 = z18;
        final InterfaceC1951z interfaceC1951z3 = interfaceC1951z2;
        final boolean z26 = z17;
        final ScrollState scrollState3 = scrollState2;
        return C3093f.m12879b(modifier, function1M15202a, new Function3<Modifier, InterfaceC3048a, Integer, Modifier>() { // from class: androidx.compose.foundation.ScrollKt$scroll$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @NotNull
            /* renamed from: a */
            public final Modifier m6669a(@NotNull Modifier modifier2, InterfaceC3048a interfaceC3048a, int i14) {
                interfaceC3048a.mo12271u(1478351300);
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1478351300, i14, -1, "androidx.compose.foundation.scroll.<anonymous> (Scroll.kt:276)");
                }
                Modifier modifierThen = Modifier.INSTANCE.then(new ScrollSemanticsElement(scrollState3, z26, interfaceC1951z3, z25, z24));
                ScrollState scrollState4 = scrollState3;
                Modifier modifierThen2 = C2260n1.m8486a(modifierThen, scrollState4, z24 ? EnumC1906c0.Vertical : EnumC1906c0.Horizontal, z25, z26, interfaceC1951z3, scrollState4.getInternalInteractionSource(), null, interfaceC3048a, 0, 64).then(new ScrollingLayoutElement(scrollState3, z26, z24));
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                return modifierThen2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier2, InterfaceC3048a interfaceC3048a, Integer num) {
                return m6669a(modifier2, interfaceC3048a, num.intValue());
            }
        });
    }

    @NotNull
    /* renamed from: e */
    public static final Modifier m6666e(@NotNull Modifier modifier, @NotNull ScrollState scrollState, boolean z14, InterfaceC1951z interfaceC1951z, boolean z15) {
        return m6665d(modifier, scrollState, z15, interfaceC1951z, z14, true);
    }

    /* renamed from: f */
    public static /* synthetic */ Modifier m6667f(Modifier modifier, ScrollState scrollState, boolean z14, InterfaceC1951z interfaceC1951z, boolean z15, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        if ((i14 & 4) != 0) {
            interfaceC1951z = null;
        }
        if ((i14 & 8) != 0) {
            z15 = false;
        }
        return m6666e(modifier, scrollState, z14, interfaceC1951z, z15);
    }
}
