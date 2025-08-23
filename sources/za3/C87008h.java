package za3;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.material.C2839y0;
import androidx.compose.material.C2844z0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3179h1;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import cd3.AbstractC7990d;
import cd3.C7992f;
import cd3.C7994h;
import cd3.C7995i;
import cd3.SheetPadding;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import nb3.C53930f;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p165d1.C21067m;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: EGDSSideSheet.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aY\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a2\u0010\u0013\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001a\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0011H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001d\u001a\u00020\u00118CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, m122960d2 = {"Lcd3/d;", "style", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/material/z0;", "state", "", "modal", "gesturesEnabled", "Ll2/t;", "layoutDirection", "Lkotlin/Function0;", "", "otherContent", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcd3/d;Landroidx/compose/ui/Modifier;Landroidx/compose/material/z0;ZZLl2/t;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "localDirection", "Ll2/h;", "sheetWidth", "b", "(Ll2/t;Ll2/t;Lcd3/d;FLandroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcd3/d;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/graphics/f2;", "h", "(FLandroidx/compose/runtime/a;I)Landroidx/compose/ui/graphics/f2;", "g", "(Landroidx/compose/runtime/a;I)F", PhoneLaunchActivity.TAG, "minimumSheetWidth", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: za3.h */
/* loaded from: classes7.dex */
public final class C87008h {

    /* compiled from: EGDSSideSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: za3.h$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f359667d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC7990d f359668e;

        /* renamed from: f */
        public final /* synthetic */ boolean f359669f;

        /* renamed from: g */
        public final /* synthetic */ C2844z0 f359670g;

        /* renamed from: h */
        public final /* synthetic */ boolean f359671h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC3172f2 f359672i;

        /* renamed from: j */
        public final /* synthetic */ long f359673j;

        /* renamed from: k */
        public final /* synthetic */ EnumC42771t f359674k;

        /* renamed from: l */
        public final /* synthetic */ EnumC42771t f359675l;

        /* renamed from: m */
        public final /* synthetic */ float f359676m;

        /* renamed from: n */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359677n;

        /* compiled from: EGDSSideSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: za3.h$a$a, reason: collision with other inner class name */
        public static final class C90366a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC7990d f359678d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90366a(AbstractC7990d abstractC7990d) {
                super(1);
                this.f359678d = abstractC7990d;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241666u0(semantics, "EGDSSideSheet");
                C53930f.f216220a.m168951a(semantics, this.f359678d);
            }
        }

        /* compiled from: EGDSSideSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/q;", "", "invoke", "(Landroidx/compose/foundation/layout/q;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: za3.h$a$b */
        public static final class b extends Lambda implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ EnumC42771t f359679d;

            /* renamed from: e */
            public final /* synthetic */ EnumC42771t f359680e;

            /* renamed from: f */
            public final /* synthetic */ AbstractC7990d f359681f;

            /* renamed from: g */
            public final /* synthetic */ float f359682g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(EnumC42771t enumC42771t, EnumC42771t enumC42771t2, AbstractC7990d abstractC7990d, float f14) {
                super(3);
                this.f359679d = enumC42771t;
                this.f359680e = enumC42771t2;
                this.f359681f = abstractC7990d;
                this.f359682g = f14;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC2039q, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2039q ModalDrawer, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(ModalDrawer, "$this$ModalDrawer");
                if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1343631827, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.EGDSSideSheet.<anonymous>.<anonymous> (EGDSSideSheet.kt:71)");
                }
                C87008h.m273072b(this.f359679d, this.f359680e, this.f359681f, this.f359682g, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: EGDSSideSheet.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: za3.h$a$c */
        public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ EnumC42771t f359683d;

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359684e;

            /* compiled from: EGDSSideSheet.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: za3.h$a$c$a, reason: collision with other inner class name */
            public static final class C90367a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359685d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C90367a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                    super(2);
                    this.f359685d = function2;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1655442636, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.EGDSSideSheet.<anonymous>.<anonymous>.<anonymous> (EGDSSideSheet.kt:75)");
                    }
                    this.f359685d.invoke(interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(EnumC42771t enumC42771t, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                super(2);
                this.f359683d = enumC42771t;
                this.f359684e = function2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-2012055540, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.EGDSSideSheet.<anonymous>.<anonymous> (EGDSSideSheet.kt:74)");
                }
                C53482q.m167585a(C3448c1.m14932m().m167645d(this.f359683d), C76975c.m241308e(1655442636, true, new C90367a(this.f359684e), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, AbstractC7990d abstractC7990d, boolean z14, C2844z0 c2844z0, boolean z15, InterfaceC3172f2 interfaceC3172f2, long j14, EnumC42771t enumC42771t, EnumC42771t enumC42771t2, float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f359667d = modifier;
            this.f359668e = abstractC7990d;
            this.f359669f = z14;
            this.f359670g = c2844z0;
            this.f359671h = z15;
            this.f359672i = interfaceC3172f2;
            this.f359673j = j14;
            this.f359674k = enumC42771t;
            this.f359675l = enumC42771t2;
            this.f359676m = f14;
            this.f359677n = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1295480502, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.EGDSSideSheet.<anonymous> (EGDSSideSheet.kt:58)");
            }
            Modifier modifier = this.f359667d;
            interfaceC3048a.mo12271u(1489706681);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f359668e);
            AbstractC7990d abstractC7990d = this.f359668e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C90366a(abstractC7990d);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C2839y0.m11339a(C76975c.m241308e(1343631827, true, new b(this.f359674k, this.f359675l, this.f359668e, this.f359676m), interfaceC3048a, 54), C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null), this.f359670g, this.f359671h, this.f359672i, C7995i.m32983b(this.f359669f, interfaceC3048a, 0, 0), this.f359673j, 0L, C7995i.m32985d(this.f359669f, interfaceC3048a, 0, 0), C76975c.m241308e(-2012055540, true, new c(this.f359675l, this.f359677n), interfaceC3048a, 54), interfaceC3048a, 805306374, 128);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSSideSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.h$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f359686d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f359687e;

        /* renamed from: f */
        public final /* synthetic */ C2844z0 f359688f;

        /* renamed from: g */
        public final /* synthetic */ boolean f359689g;

        /* renamed from: h */
        public final /* synthetic */ boolean f359690h;

        /* renamed from: i */
        public final /* synthetic */ EnumC42771t f359691i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359692j;

        /* renamed from: k */
        public final /* synthetic */ int f359693k;

        /* renamed from: l */
        public final /* synthetic */ int f359694l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC7990d abstractC7990d, Modifier modifier, C2844z0 c2844z0, boolean z14, boolean z15, EnumC42771t enumC42771t, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f359686d = abstractC7990d;
            this.f359687e = modifier;
            this.f359688f = c2844z0;
            this.f359689g = z14;
            this.f359690h = z15;
            this.f359691i = enumC42771t;
            this.f359692j = function2;
            this.f359693k = i14;
            this.f359694l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87008h.m273071a(this.f359686d, this.f359687e, this.f359688f, this.f359689g, this.f359690h, this.f359691i, this.f359692j, interfaceC3048a, C53512x1.m167679a(this.f359693k | 1), this.f359694l);
        }
    }

    /* compiled from: EGDSSideSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: za3.h$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC42771t f359695d;

        /* renamed from: e */
        public final /* synthetic */ float f359696e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC7990d f359697f;

        /* compiled from: EGDSSideSheet.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: za3.h$c$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ConstraintLayoutScope f359698d;

            /* renamed from: e */
            public final /* synthetic */ float f359699e;

            /* renamed from: f */
            public final /* synthetic */ EnumC42771t f359700f;

            /* renamed from: g */
            public final /* synthetic */ AbstractC7990d f359701g;

            /* compiled from: EGDSSideSheet.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: za3.h$c$a$a, reason: collision with other inner class name */
            public static final class C90368a extends Lambda implements Function1<C3660f, Unit> {

                /* renamed from: d */
                public final /* synthetic */ float f359702d;

                /* renamed from: e */
                public final /* synthetic */ EnumC42771t f359703e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90368a(float f14, EnumC42771t enumC42771t) {
                    super(1);
                    this.f359702d = f14;
                    this.f359703e = enumC42771t;
                }

                /* renamed from: a */
                public final void m273079a(@NotNull C3660f constrainAs) {
                    Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                    C3660f.m15635e(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
                    constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15790f(this.f359702d));
                    if (this.f359703e == EnumC42771t.Ltr) {
                        InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                    } else {
                        InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                    m273079a(c3660f);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ConstraintLayoutScope constraintLayoutScope, float f14, EnumC42771t enumC42771t, AbstractC7990d abstractC7990d) {
                super(2);
                this.f359698d = constraintLayoutScope;
                this.f359699e = f14;
                this.f359700f = enumC42771t;
                this.f359701g = abstractC7990d;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(849602375, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.SideSheetContainer.<anonymous>.<anonymous>.<anonymous> (EGDSSideSheet.kt:92)");
                }
                C3662g c3662gM15581p = this.f359698d.m15581p();
                ConstraintLayoutScope constraintLayoutScope = this.f359698d;
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "sideSheetContent");
                interfaceC3048a.mo12271u(-271095397);
                boolean zMo12277w = interfaceC3048a.mo12277w(this.f359699e) | interfaceC3048a.mo12268t(this.f359700f);
                float f14 = this.f359699e;
                EnumC42771t enumC42771t = this.f359700f;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new C90368a(f14, enumC42771t);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C87008h.m273073c(this.f359701g, constraintLayoutScope.m15580o(modifierM15206a, c3662gM15581p, (Function1) objMo12199O), interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: za3.h$c$b */
        public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f359704d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C3673l0 c3673l0) {
                super(1);
                this.f359704d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f359704d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: za3.h$c$c, reason: collision with other inner class name */
        public static final class C90369c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f359705d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f359706e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f359707f;

            /* renamed from: g */
            public final /* synthetic */ EnumC42771t f359708g;

            /* renamed from: h */
            public final /* synthetic */ float f359709h;

            /* renamed from: i */
            public final /* synthetic */ AbstractC7990d f359710i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90369c(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, EnumC42771t enumC42771t, float f14, AbstractC7990d abstractC7990d) {
                super(2);
                this.f359706e = constraintLayoutScope;
                this.f359707f = function0;
                this.f359708g = enumC42771t;
                this.f359709h = f14;
                this.f359710i = abstractC7990d;
                this.f359705d = i14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                int helpersHashCode = this.f359706e.getHelpersHashCode();
                this.f359706e.mo15579m();
                ConstraintLayoutScope constraintLayoutScope = this.f359706e;
                interfaceC3048a.mo12271u(-1009634002);
                C53482q.m167585a(C3448c1.m14932m().m167645d(this.f359708g), C76975c.m241308e(849602375, true, new a(constraintLayoutScope, this.f359709h, this.f359708g, this.f359710i), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
                interfaceC3048a.mo12262r();
                if (this.f359706e.getHelpersHashCode() != helpersHashCode) {
                    this.f359707f.invoke();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(EnumC42771t enumC42771t, float f14, AbstractC7990d abstractC7990d) {
            super(2);
            this.f359695d = enumC42771t;
            this.f359696e = f14;
            this.f359697f = abstractC7990d;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1257648114, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.SideSheetContainer.<anonymous> (EGDSSideSheet.kt:90)");
            }
            EnumC42771t enumC42771t = this.f359695d;
            float f14 = this.f359696e;
            AbstractC7990d abstractC7990d = this.f359697f;
            interfaceC3048a.mo12197N(-270267587);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(companion, false, new b(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new C90369c(constraintLayoutScope, 0, pairM15574j.m122968b(), enumC42771t, f14, abstractC7990d)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSSideSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.h$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC42771t f359711d;

        /* renamed from: e */
        public final /* synthetic */ EnumC42771t f359712e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC7990d f359713f;

        /* renamed from: g */
        public final /* synthetic */ float f359714g;

        /* renamed from: h */
        public final /* synthetic */ int f359715h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(EnumC42771t enumC42771t, EnumC42771t enumC42771t2, AbstractC7990d abstractC7990d, float f14, int i14) {
            super(2);
            this.f359711d = enumC42771t;
            this.f359712e = enumC42771t2;
            this.f359713f = abstractC7990d;
            this.f359714g = f14;
            this.f359715h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87008h.m273072b(this.f359711d, this.f359712e, this.f359713f, this.f359714g, interfaceC3048a, C53512x1.m167679a(this.f359715h | 1));
        }
    }

    /* compiled from: EGDSSideSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: za3.h$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f359716d;

        /* renamed from: e */
        public final /* synthetic */ SheetPadding f359717e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f359718f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC7990d abstractC7990d, SheetPadding sheetPadding, Modifier modifier) {
            super(2);
            this.f359716d = abstractC7990d;
            this.f359717e = sheetPadding;
            this.f359718f = modifier;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1793378434, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.SideSheetContent.<anonymous> (EGDSSideSheet.kt:137)");
            }
            C7992f.m32967g(((AbstractC7990d.f) this.f359716d).getToolbarTitle(), ((AbstractC7990d.f) this.f359716d).getToolbarSubtitle(), ((AbstractC7990d.f) this.f359716d).getToolbarRating(), C7994h.m32981a(this.f359717e), C2043r1.m7572g(this.f359718f, 0.5f), null, EnumC54971t.f217476f, ((AbstractC7990d.f) this.f359716d).getNavigationIconContentDescription(), ((AbstractC7990d.f) this.f359716d).getNavigationItemEnabled(), ((AbstractC7990d.f) this.f359716d).getNavigationOnClickLabel(), ((AbstractC7990d.f) this.f359716d).getViewHeadingTransitionEnabled(), C42759h.m134762p(((AbstractC7990d.f) this.f359716d).getContentAboveViewHeadingHeight() + this.f359717e.getTop()), ((AbstractC7990d.f) this.f359716d).getPaddingAboveViewHeading(), ((AbstractC7990d.f) this.f359716d).m32941c(), ((AbstractC7990d.f) this.f359716d).m32948j(), null, this.f359716d.m32925b(), interfaceC3048a, 1572864, 4096, 32800);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSSideSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.h$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f359719d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f359720e;

        /* renamed from: f */
        public final /* synthetic */ int f359721f;

        /* renamed from: g */
        public final /* synthetic */ int f359722g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractC7990d abstractC7990d, Modifier modifier, int i14, int i15) {
            super(2);
            this.f359719d = abstractC7990d;
            this.f359720e = modifier;
            this.f359721f = i14;
            this.f359722g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87008h.m273073c(this.f359719d, this.f359720e, interfaceC3048a, C53512x1.m167679a(this.f359721f | 1), this.f359722g);
        }
    }

    /* compiled from: EGDSSideSheet.kt */
    @Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m122960d2 = {"za3/h$g", "Landroidx/compose/ui/graphics/f2;", "Ld1/m;", "size", "Ll2/t;", "layoutDirection", "Ll2/d;", "density", "Landroidx/compose/ui/graphics/h1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLl2/t;Ll2/d;)Landroidx/compose/ui/graphics/h1;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: za3.h$g */
    public static final class g implements InterfaceC3172f2 {

        /* renamed from: a */
        public final /* synthetic */ float f359723a;

        public g(float f14) {
            this.f359723a = f14;
        }

        @Override // androidx.compose.p019ui.graphics.InterfaceC3172f2
        @NotNull
        /* renamed from: a */
        public AbstractC3179h1 mo8675a(long size, @NotNull EnumC42771t layoutDirection, @NotNull InterfaceC42755d density) {
            Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
            Intrinsics.checkNotNullParameter(density, "density");
            float fMo6765w1 = density.mo6765w1(this.f359723a);
            EnumC42771t enumC42771t = EnumC42771t.Rtl;
            float fM61968i = layoutDirection == enumC42771t ? C21067m.m61968i(size) - fMo6765w1 : 0.0f;
            if (layoutDirection == enumC42771t) {
                fMo6765w1 = C21067m.m61968i(size);
            }
            return new AbstractC3179h1.b(new C21063i(fM61968i, 0.0f, fMo6765w1, C21067m.m61966g(size)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273071a(@org.jetbrains.annotations.NotNull cd3.AbstractC7990d r18, androidx.compose.p019ui.Modifier r19, androidx.compose.material.C2844z0 r20, boolean r21, boolean r22, p396l2.EnumC42771t r23, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za3.C87008h.m273071a(cd3.d, androidx.compose.ui.Modifier, androidx.compose.material.z0, boolean, boolean, l2.t, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m273072b(EnumC42771t enumC42771t, EnumC42771t enumC42771t2, AbstractC7990d abstractC7990d, float f14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-446510286);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(enumC42771t) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC42771t2) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC7990d) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-446510286, i15, -1, "com.expediagroup.egds.components.core.composables.sheet.SideSheetContainer (EGDSSideSheet.kt:88)");
            }
            C53482q.m167585a(C3448c1.m14932m().m167645d(enumC42771t), C76975c.m241308e(1257648114, true, new c(enumC42771t2, f14, abstractC7990d), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(enumC42771t, enumC42771t2, abstractC7990d, f14, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273073c(cd3.AbstractC7990d r24, androidx.compose.p019ui.Modifier r25, androidx.compose.runtime.InterfaceC3048a r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za3.C87008h.m273073c(cd3.d, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    @JvmName
    /* renamed from: f */
    public static final float m273076f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(2073584661);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2073584661, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.<get-minimumSheetWidth> (EGDSSideSheet.kt:206)");
        }
        float fM48255S4 = C18518c.f60317a.m48255S4(interfaceC3048a, C18518c.f60318b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48255S4;
    }

    /* renamed from: g */
    public static final float m273077g(InterfaceC3048a interfaceC3048a, int i14) {
        float fM134762p;
        interfaceC3048a.mo12271u(-1615099362);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1615099362, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.getSideSheetWidth (EGDSSideSheet.kt:192)");
        }
        Configuration configuration = (Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
        interfaceC3048a.mo12271u(177305451);
        boolean zMo12268t = interfaceC3048a.mo12268t(configuration);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C42759h.m134760k(C42759h.m134762p(configuration.screenWidthDp));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        float fM134769v = ((C42759h) objMo12199O).m134769v();
        interfaceC3048a.mo12262r();
        float fM134762p2 = C42759h.m134762p(fM134769v / 2);
        if (C42759h.m134761m(fM134762p2, m273076f(interfaceC3048a, 0)) < 0) {
            interfaceC3048a.mo12271u(177310032);
            fM134762p = m273076f(interfaceC3048a, 0);
        } else {
            interfaceC3048a.mo12271u(177310790);
            fM134762p = C42759h.m134762p(Math.max(fM134762p2, m273076f(interfaceC3048a, 0)));
        }
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    /* renamed from: h */
    public static final InterfaceC3172f2 m273078h(float f14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1923841808);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1923841808, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.sideSheetShape (EGDSSideSheet.kt:171)");
        }
        g gVar = new g(f14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return gVar;
    }
}
