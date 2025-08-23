package androidx.compose.material;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C53512x1;
import kotlin.C76886c;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.InterfaceC42755d;

/* compiled from: TabRow.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\fJ\u0019\u0010\u0011\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0016\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0018\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001d\u0010\u001a\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d²\u0006\f\u0010\u001b\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/material/q3;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "modifier", "Ll2/h;", "thickness", "Landroidx/compose/ui/graphics/Color;", "color", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;FJLandroidx/compose/runtime/a;II)V", OTUXParamsKeys.OT_UX_HEIGHT, "b", "Landroidx/compose/material/p3;", "currentTabPosition", "e", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/p3;)Landroidx/compose/ui/Modifier;", "F", "getDividerThickness-D9Ej5fM", "()F", "DividerThickness", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "IndicatorHeight", "d", "ScrollableTabRowPadding", "currentTabWidth", "indicatorOffset", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.q3 */
/* loaded from: classes.dex */
public final class C2799q3 {

    /* renamed from: a */
    @NotNull
    public static final C2799q3 f15321a = new C2799q3();

    /* renamed from: b, reason: from kotlin metadata */
    public static final float DividerThickness = C42759h.m134762p(1);

    /* renamed from: c, reason: from kotlin metadata */
    public static final float IndicatorHeight = C42759h.m134762p(2);

    /* renamed from: d, reason: from kotlin metadata */
    public static final float ScrollableTabRowPadding = C42759h.m134762p(52);

    /* renamed from: e */
    public static final int f15325e = 0;

    /* compiled from: TabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.q3$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Modifier f15327e;

        /* renamed from: f */
        public final /* synthetic */ float f15328f;

        /* renamed from: g */
        public final /* synthetic */ long f15329g;

        /* renamed from: h */
        public final /* synthetic */ int f15330h;

        /* renamed from: i */
        public final /* synthetic */ int f15331i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Modifier modifier, float f14, long j14, int i14, int i15) {
            super(2);
            this.f15327e = modifier;
            this.f15328f = f14;
            this.f15329g = j14;
            this.f15330h = i14;
            this.f15331i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2799q3.this.m11121a(this.f15327e, this.f15328f, this.f15329g, interfaceC3048a, C53512x1.m167679a(this.f15330h | 1), this.f15331i);
        }
    }

    /* compiled from: TabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.q3$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Modifier f15333e;

        /* renamed from: f */
        public final /* synthetic */ float f15334f;

        /* renamed from: g */
        public final /* synthetic */ long f15335g;

        /* renamed from: h */
        public final /* synthetic */ int f15336h;

        /* renamed from: i */
        public final /* synthetic */ int f15337i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Modifier modifier, float f14, long j14, int i14, int i15) {
            super(2);
            this.f15333e = modifier;
            this.f15334f = f14;
            this.f15335g = j14;
            this.f15336h = i14;
            this.f15337i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2799q3.this.m11122b(this.f15333e, this.f15334f, this.f15335g, interfaceC3048a, C53512x1.m167679a(this.f15336h | 1), this.f15337i);
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.q3$c */
    public static final class c extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TabPosition f15338d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(TabPosition tabPosition) {
            super(1);
            this.f15338d = tabPosition;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("tabIndicatorOffset");
            c3523r1.m15215e(this.f15338d);
        }
    }

    /* compiled from: TabRow.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.q3$d */
    public static final class d extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ TabPosition f15339d;

        /* compiled from: TabRow.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ll2/d;", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.q3$d$a */
        public static final class a extends Lambda implements Function1<InterfaceC42755d, C42765n> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53426d3<C42759h> f15340d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53426d3<C42759h> interfaceC53426d3) {
                super(1);
                this.f15340d = interfaceC53426d3;
            }

            /* renamed from: a */
            public final long m11130a(@NotNull InterfaceC42755d interfaceC42755d) {
                return C42766o.m134819a(interfaceC42755d.mo6757S0(d.m11128i(this.f15340d)), 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C42765n invoke(InterfaceC42755d interfaceC42755d) {
                return C42765n.m134802b(m11130a(interfaceC42755d));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(TabPosition tabPosition) {
            super(3);
            this.f15339d = tabPosition;
        }

        /* renamed from: h */
        public static final float m11127h(InterfaceC53426d3<C42759h> interfaceC53426d3) {
            return interfaceC53426d3.getValue().m134769v();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final float m11128i(InterfaceC53426d3<C42759h> interfaceC53426d3) {
            return interfaceC53426d3.getValue().m134769v();
        }

        @NotNull
        /* renamed from: g */
        public final Modifier m11129g(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-398757863);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-398757863, i14, -1, "androidx.compose.material.TabRowDefaults.tabIndicatorOffset.<anonymous> (TabRow.kt:413)");
            }
            InterfaceC53426d3<C42759h> interfaceC53426d3M240889c = C76886c.m240889c(this.f15339d.getWidth(), C76914j.m240974n(Constants.SWIPE_THRESHOLD_VELOCITY, 0, C76927m0.m241042d(), 2, null), null, null, interfaceC3048a, 0, 12);
            InterfaceC53426d3<C42759h> interfaceC53426d3M240889c2 = C76886c.m240889c(this.f15339d.getLeft(), C76914j.m240974n(Constants.SWIPE_THRESHOLD_VELOCITY, 0, C76927m0.m241042d(), 2, null), null, null, interfaceC3048a, 0, 12);
            Modifier modifierM7563G = C2043r1.m7563G(C2043r1.m7573h(modifier, 0.0f, 1, null), InterfaceC3070c.INSTANCE.m12801d(), false, 2, null);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53426d3M240889c2);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(interfaceC53426d3M240889c2);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Modifier modifierM7557A = C2043r1.m7557A(C2066z0.m7642c(modifierM7563G, (Function1) objMo12199O), m11127h(interfaceC53426d3M240889c));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM7557A;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m11129g(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m11121a(androidx.compose.p019ui.Modifier r22, float r23, long r24, androidx.compose.runtime.InterfaceC3048a r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2799q3.m11121a(androidx.compose.ui.Modifier, float, long, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m11122b(androidx.compose.p019ui.Modifier r17, float r18, long r19, androidx.compose.runtime.InterfaceC3048a r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2799q3.m11122b(androidx.compose.ui.Modifier, float, long, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public final float m11123c() {
        return IndicatorHeight;
    }

    /* renamed from: d */
    public final float m11124d() {
        return ScrollableTabRowPadding;
    }

    @NotNull
    /* renamed from: e */
    public final Modifier m11125e(@NotNull Modifier modifier, @NotNull TabPosition tabPosition) {
        return C3093f.m12879b(modifier, C3513p1.m15203b() ? new c(tabPosition) : C3513p1.m15202a(), new d(tabPosition));
    }
}
