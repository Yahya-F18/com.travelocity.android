package androidx.compose.material3;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C53512x1;
import kotlin.C76886c;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p394l0.C42549j;
import p396l2.C42759h;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.InterfaceC42755d;

/* compiled from: TabRow.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0016R\u0017\u0010\u0019\u001a\u00020\b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c²\u0006\f\u0010\u001a\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u001b\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/material3/m1;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "modifier", "Ll2/h;", OTUXParamsKeys.OT_UX_HEIGHT, "Landroidx/compose/ui/graphics/Color;", "color", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;FJLandroidx/compose/runtime/a;II)V", "Landroidx/compose/material3/l1;", "currentTabPosition", "e", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/l1;)Landroidx/compose/ui/Modifier;", "b", "F", "d", "()F", "ScrollableTabRowEdgeStartPadding", "(Landroidx/compose/runtime/a;I)J", "primaryContainerColor", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "primaryContentColor", "currentTabWidth", "indicatorOffset", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.m1 */
/* loaded from: classes.dex */
public final class C2980m1 {

    /* renamed from: a */
    @NotNull
    public static final C2980m1 f17145a = new C2980m1();

    /* renamed from: b, reason: from kotlin metadata */
    public static final float ScrollableTabRowEdgeStartPadding = C42759h.m134762p(52);

    /* compiled from: TabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.m1$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Modifier f17148e;

        /* renamed from: f */
        public final /* synthetic */ float f17149f;

        /* renamed from: g */
        public final /* synthetic */ long f17150g;

        /* renamed from: h */
        public final /* synthetic */ int f17151h;

        /* renamed from: i */
        public final /* synthetic */ int f17152i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Modifier modifier, float f14, long j14, int i14, int i15) {
            super(2);
            this.f17148e = modifier;
            this.f17149f = f14;
            this.f17150g = j14;
            this.f17151h = i14;
            this.f17152i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2980m1.this.m11966a(this.f17148e, this.f17149f, this.f17150g, interfaceC3048a, C53512x1.m167679a(this.f17151h | 1), this.f17152i);
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material3.m1$b */
    public static final class b extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TabPosition f17153d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(TabPosition tabPosition) {
            super(1);
            this.f17153d = tabPosition;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("tabIndicatorOffset");
            c3523r1.m15215e(this.f17153d);
        }
    }

    /* compiled from: TabRow.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material3.m1$c */
    public static final class c extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ TabPosition f17154d;

        /* compiled from: TabRow.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ll2/d;", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.m1$c$a */
        public static final class a extends Lambda implements Function1<InterfaceC42755d, C42765n> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53426d3<C42759h> f17155d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53426d3<C42759h> interfaceC53426d3) {
                super(1);
                this.f17155d = interfaceC53426d3;
            }

            /* renamed from: a */
            public final long m11975a(@NotNull InterfaceC42755d interfaceC42755d) {
                return C42766o.m134819a(interfaceC42755d.mo6757S0(c.m11973i(this.f17155d)), 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C42765n invoke(InterfaceC42755d interfaceC42755d) {
                return C42765n.m134802b(m11975a(interfaceC42755d));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(TabPosition tabPosition) {
            super(3);
            this.f17154d = tabPosition;
        }

        /* renamed from: h */
        private static final float m11972h(InterfaceC53426d3<C42759h> interfaceC53426d3) {
            return interfaceC53426d3.getValue().m134769v();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final float m11973i(InterfaceC53426d3<C42759h> interfaceC53426d3) {
            return interfaceC53426d3.getValue().m134769v();
        }

        @NotNull
        /* renamed from: g */
        public final Modifier m11974g(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1541271084);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1541271084, i14, -1, "androidx.compose.material3.TabRowDefaults.tabIndicatorOffset.<anonymous> (TabRow.kt:1271)");
            }
            InterfaceC53426d3<C42759h> interfaceC53426d3M240889c = C76886c.m240889c(this.f17154d.getWidth(), C2983n1.f17171c, null, null, interfaceC3048a, 0, 12);
            InterfaceC53426d3<C42759h> interfaceC53426d3M240889c2 = C76886c.m240889c(this.f17154d.getLeft(), C2983n1.f17171c, null, null, interfaceC3048a, 0, 12);
            Modifier modifierM7563G = C2043r1.m7563G(C2043r1.m7573h(modifier, 0.0f, 1, null), InterfaceC3070c.INSTANCE.m12801d(), false, 2, null);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53426d3M240889c2);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(interfaceC53426d3M240889c2);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Modifier modifierM7557A = C2043r1.m7557A(C2066z0.m7642c(modifierM7563G, (Function1) objMo12199O), m11972h(interfaceC53426d3M240889c));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM7557A;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m11974g(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c8  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m11966a(androidx.compose.p019ui.Modifier r14, float r15, long r16, androidx.compose.runtime.InterfaceC3048a r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.C2980m1.m11966a(androidx.compose.ui.Modifier, float, long, androidx.compose.runtime.a, int, int):void");
    }

    @JvmName
    /* renamed from: b */
    public final long m11967b(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2069154037, i14, -1, "androidx.compose.material3.TabRowDefaults.<get-primaryContainerColor> (TabRow.kt:1169)");
        }
        long jM11708f = C2937f.m11708f(C42549j.f169308a.m134006d(), interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return jM11708f;
    }

    @JvmName
    /* renamed from: c */
    public final long m11968c(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1410362619, i14, -1, "androidx.compose.material3.TabRowDefaults.<get-primaryContentColor> (TabRow.kt:1185)");
        }
        long jM11708f = C2937f.m11708f(C42549j.f169308a.m134005c(), interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return jM11708f;
    }

    /* renamed from: d */
    public final float m11969d() {
        return ScrollableTabRowEdgeStartPadding;
    }

    @NotNull
    /* renamed from: e */
    public final Modifier m11970e(@NotNull Modifier modifier, @NotNull TabPosition tabPosition) {
        return C3093f.m12879b(modifier, C3513p1.m15203b() ? new b(tabPosition) : C3513p1.m15202a(), new c(tabPosition));
    }
}
