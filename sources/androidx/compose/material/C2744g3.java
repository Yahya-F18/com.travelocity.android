package androidx.compose.material;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.InterfaceC3471h;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import du3.C23268a;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C76878a;
import kotlin.C76882b;
import kotlin.C76914j;
import kotlin.C76926m;
import kotlin.C76927m0;
import kotlin.C76969y1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC53508w1;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41068k;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p437n2.C53611a;
import p659v1.C77022g;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: SnackbarHost.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0014\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a;\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u000b2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001aH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a+\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001f\u0010 *N\b\u0002\u0010#\"#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u001a¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00060\u00042#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u001a¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00060\u0004¨\u0006$"}, m122960d2 = {"Landroidx/compose/material/h3;", "hostState", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/material/d3;", "", "snackbar", "b", "(Landroidx/compose/material/h3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/material/f3;", "", "hasAction", "Landroidx/compose/ui/platform/h;", "accessibilityManager", "", "h", "(Landroidx/compose/material/f3;ZLandroidx/compose/ui/platform/h;)J", "current", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material/d3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lv/i;", "", DialogElement.JSON_PROPERTY_ANIMATION, "visible", "Lkotlin/Function0;", "onAnimationFinish", "Ln0/d3;", PhoneLaunchActivity.TAG, "(Lv/i;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)Ln0/d3;", "g", "(Lv/i;ZLandroidx/compose/runtime/a;I)Ln0/d3;", "Lkotlin/ParameterName;", "name", "FadeInFadeOutTransition", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.g3 */
/* loaded from: classes.dex */
public final class C2744g3 {

    /* compiled from: SnackbarHost.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Function0;", "", "children", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.g3$a */
    public static final class a extends Lambda implements Function3<Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2728d3 f14668d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2728d3 f14669e;

        /* renamed from: f */
        public final /* synthetic */ List<InterfaceC2728d3> f14670f;

        /* renamed from: g */
        public final /* synthetic */ C2762j1<InterfaceC2728d3> f14671g;

        /* compiled from: SnackbarHost.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.g3$a$a, reason: collision with other inner class name */
        public static final class C89171a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2728d3 f14672d;

            /* compiled from: SnackbarHost.kt */
            @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.compose.material.g3$a$a$a, reason: collision with other inner class name */
            public static final class C89172a extends Lambda implements Function0<Boolean> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC2728d3 f14673d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89172a(InterfaceC2728d3 interfaceC2728d3) {
                    super(0);
                    this.f14673d = interfaceC2728d3;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Boolean invoke() {
                    this.f14673d.dismiss();
                    return Boolean.TRUE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89171a(InterfaceC2728d3 interfaceC2728d3) {
                super(1);
                this.f14672d = interfaceC2728d3;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
                C77035t.m241644j0(interfaceC77038w, C77022g.INSTANCE.m241425b());
                C77035t.m241651n(interfaceC77038w, null, new C89172a(this.f14672d), 1, null);
            }
        }

        /* compiled from: SnackbarHost.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.g3$a$b */
        public static final class b extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2728d3 f14674d;

            /* renamed from: e */
            public final /* synthetic */ C2762j1<InterfaceC2728d3> f14675e;

            /* compiled from: SnackbarHost.kt */
            @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/material/i1;", "Landroidx/compose/material/d3;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material/i1;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.material.g3$a$b$a, reason: collision with other inner class name */
            public static final class C89173a extends Lambda implements Function1<FadeInFadeOutAnimationItem<InterfaceC2728d3>, Boolean> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC2728d3 f14676d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89173a(InterfaceC2728d3 interfaceC2728d3) {
                    super(1);
                    this.f14676d = interfaceC2728d3;
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(@NotNull FadeInFadeOutAnimationItem<InterfaceC2728d3> fadeInFadeOutAnimationItem) {
                    return Boolean.valueOf(Intrinsics.m123810e(fadeInFadeOutAnimationItem.m10873c(), this.f14676d));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC2728d3 interfaceC2728d3, C2762j1<InterfaceC2728d3> c2762j1) {
                super(0);
                this.f14674d = interfaceC2728d3;
                this.f14675e = c2762j1;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (Intrinsics.m123810e(this.f14674d, this.f14675e.getCurrent())) {
                    return;
                }
                C41068k.m123551L(this.f14675e.m10893b(), new C89173a(this.f14674d));
                InterfaceC53508w1 scope = this.f14675e.getScope();
                if (scope != null) {
                    scope.invalidate();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC2728d3 interfaceC2728d3, InterfaceC2728d3 interfaceC2728d32, List<InterfaceC2728d3> list, C2762j1<InterfaceC2728d3> c2762j1) {
            super(3);
            this.f14668d = interfaceC2728d3;
            this.f14669e = interfaceC2728d32;
            this.f14670f = list;
            this.f14671g = c2762j1;
        }

        /* renamed from: a */
        public final void m10841a(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12203Q(function2) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1471040642, i15, -1, "androidx.compose.material.FadeInFadeOutWithScale.<anonymous>.<anonymous> (SnackbarHost.kt:274)");
            }
            boolean zM123810e = Intrinsics.m123810e(this.f14668d, this.f14669e);
            int i16 = zM123810e ? 150 : 75;
            int i17 = (!zM123810e || C53611a.m168068b(this.f14670f).size() == 1) ? 0 : 75;
            C76969y1 c76969y1M240973m = C76914j.m240973m(i16, i17, C76927m0.m241043e());
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f14668d) | interfaceC3048a.mo12203Q(this.f14671g);
            InterfaceC2728d3 interfaceC2728d3 = this.f14668d;
            C2762j1<InterfaceC2728d3> c2762j1 = this.f14671g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(interfaceC2728d3, c2762j1);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC53426d3 interfaceC53426d3M10838f = C2744g3.m10838f(c76969y1M240973m, zM123810e, (Function0) objMo12199O, interfaceC3048a, 0, 0);
            InterfaceC53426d3 interfaceC53426d3M10839g = C2744g3.m10839g(C76914j.m240973m(i16, i17, C76927m0.m241042d()), zM123810e, interfaceC3048a, 0);
            Modifier modifierM13760c = C3244y0.m13760c(Modifier.INSTANCE, ((Number) interfaceC53426d3M10839g.getValue()).floatValue(), ((Number) interfaceC53426d3M10839g.getValue()).floatValue(), ((Number) interfaceC53426d3M10838f.getValue()).floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131064, null);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f14668d);
            InterfaceC2728d3 interfaceC2728d32 = this.f14668d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new C89171a(interfaceC2728d32);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Modifier modifierM241498f = C77028m.m241498f(modifierM13760c, false, (Function1) objMo12199O2, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241498f);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            function2.invoke(interfaceC3048a, Integer.valueOf(i15 & 14));
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit> function2, InterfaceC3048a interfaceC3048a, Integer num) {
            m10841a(function2, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SnackbarHost.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.g3$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<InterfaceC2728d3, InterfaceC3048a, Integer, Unit> f14677d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2728d3 f14678e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function3<? super InterfaceC2728d3, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC2728d3 interfaceC2728d3) {
            super(2);
            this.f14677d = function3;
            this.f14678e = interfaceC2728d3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2041982076, i14, -1, "androidx.compose.material.FadeInFadeOutWithScale.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SnackbarHost.kt:327)");
            }
            Function3<InterfaceC2728d3, InterfaceC3048a, Integer, Unit> function3 = this.f14677d;
            InterfaceC2728d3 interfaceC2728d3 = this.f14678e;
            Intrinsics.m123812g(interfaceC2728d3);
            function3.invoke(interfaceC2728d3, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: SnackbarHost.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.g3$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2728d3 f14679d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f14680e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC2728d3, InterfaceC3048a, Integer, Unit> f14681f;

        /* renamed from: g */
        public final /* synthetic */ int f14682g;

        /* renamed from: h */
        public final /* synthetic */ int f14683h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC2728d3 interfaceC2728d3, Modifier modifier, Function3<? super InterfaceC2728d3, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f14679d = interfaceC2728d3;
            this.f14680e = modifier;
            this.f14681f = function3;
            this.f14682g = i14;
            this.f14683h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2744g3.m10833a(this.f14679d, this.f14680e, this.f14681f, interfaceC3048a, C53512x1.m167679a(this.f14682g | 1), this.f14683h);
        }
    }

    /* compiled from: SnackbarHost.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.SnackbarHostKt$SnackbarHost$1$1", m123675f = "SnackbarHost.kt", m123676l = {167}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material.g3$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f14684d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2728d3 f14685e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3471h f14686f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC2728d3 interfaceC2728d3, InterfaceC3471h interfaceC3471h, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f14685e = interfaceC2728d3;
            this.f14686f = interfaceC3471h;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new d(this.f14685e, this.f14686f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f14684d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC2728d3 interfaceC2728d3 = this.f14685e;
                if (interfaceC2728d3 != null) {
                    long jM10840h = C2744g3.m10840h(interfaceC2728d3.getDuration(), this.f14685e.getActionLabel() != null, this.f14686f);
                    this.f14684d = 1;
                    if (C84143y0.m264760b(jM10840h, this) == objM68194g) {
                        return objM68194g;
                    }
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f14685e.dismiss();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SnackbarHost.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.g3$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2749h3 f14687d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f14688e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC2728d3, InterfaceC3048a, Integer, Unit> f14689f;

        /* renamed from: g */
        public final /* synthetic */ int f14690g;

        /* renamed from: h */
        public final /* synthetic */ int f14691h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(C2749h3 c2749h3, Modifier modifier, Function3<? super InterfaceC2728d3, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f14687d = c2749h3;
            this.f14688e = modifier;
            this.f14689f = function3;
            this.f14690g = i14;
            this.f14691h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2744g3.m10834b(this.f14687d, this.f14688e, this.f14689f, interfaceC3048a, C53512x1.m167679a(this.f14690g | 1), this.f14691h);
        }
    }

    /* compiled from: SnackbarHost.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.g3$f */
    public /* synthetic */ class f {

        /* renamed from: a */
        public static final /* synthetic */ int[] f14692a;

        static {
            int[] iArr = new int[EnumC2739f3.values().length];
            try {
                iArr[EnumC2739f3.Indefinite.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2739f3.Long.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2739f3.Short.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14692a = iArr;
        }
    }

    /* compiled from: SnackbarHost.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.g3$g */
    public static final class g extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final g f14693d = new g();

        public g() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    /* compiled from: SnackbarHost.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.SnackbarHostKt$animatedOpacity$2$1", m123675f = "SnackbarHost.kt", m123676l = {357}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material.g3$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f14694d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Float, C76926m> f14695e;

        /* renamed from: f */
        public final /* synthetic */ boolean f14696f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC76910i<Float> f14697g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f14698h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C76878a<Float, C76926m> c76878a, boolean z14, InterfaceC76910i<Float> interfaceC76910i, Function0<Unit> function0, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f14695e = c76878a;
            this.f14696f = z14;
            this.f14697g = interfaceC76910i;
            this.f14698h = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new h(this.f14695e, this.f14696f, this.f14697g, this.f14698h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            h hVar;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f14694d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a<Float, C76926m> c76878a = this.f14695e;
                Float fM123671c = Boxing.m123671c(this.f14696f ? 1.0f : 0.0f);
                InterfaceC76910i<Float> interfaceC76910i = this.f14697g;
                this.f14694d = 1;
                hVar = this;
                if (C76878a.m240813g(c76878a, fM123671c, interfaceC76910i, null, null, hVar, 12, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                hVar = this;
            }
            hVar.f14698h.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SnackbarHost.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.SnackbarHostKt$animatedScale$1$1", m123675f = "SnackbarHost.kt", m123676l = {370}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material.g3$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f14699d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Float, C76926m> f14700e;

        /* renamed from: f */
        public final /* synthetic */ boolean f14701f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC76910i<Float> f14702g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C76878a<Float, C76926m> c76878a, boolean z14, InterfaceC76910i<Float> interfaceC76910i, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f14700e = c76878a;
            this.f14701f = z14;
            this.f14702g = interfaceC76910i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new i(this.f14700e, this.f14701f, this.f14702g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f14699d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a<Float, C76926m> c76878a = this.f14700e;
                Float fM123671c = Boxing.m123671c(this.f14701f ? 1.0f : 0.8f);
                InterfaceC76910i<Float> interfaceC76910i = this.f14702g;
                this.f14699d = 1;
                if (C76878a.m240813g(c76878a, fM123671c, interfaceC76910i, null, null, this, 12, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01bb A[LOOP:2: B:78:0x01b9->B:79:0x01bb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m10833a(androidx.compose.material.InterfaceC2728d3 r16, androidx.compose.p019ui.Modifier r17, kotlin.jvm.functions.Function3<? super androidx.compose.material.InterfaceC2728d3, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2744g3.m10833a(androidx.compose.material.d3, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m10834b(@NotNull C2749h3 c2749h3, Modifier modifier, Function3<? super InterfaceC2728d3, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Modifier modifier2;
        Function3<? super InterfaceC2728d3, ? super InterfaceC3048a, ? super Integer, Unit> function32;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(431012348);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(c2749h3) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            function32 = function3;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                function3 = C2725d0.f14464a.m10750a();
            }
            Function3<? super InterfaceC2728d3, ? super InterfaceC3048a, ? super Integer, Unit> function33 = function3;
            if (C3049b.m12463J()) {
                C3049b.m12472S(431012348, i16, -1, "androidx.compose.material.SnackbarHost (SnackbarHost.kt:157)");
            }
            InterfaceC2728d3 interfaceC2728d3M10860b = c2749h3.m10860b();
            InterfaceC3471h interfaceC3471h = (InterfaceC3471h) interfaceC3048aMo12172C.mo12231e(C3448c1.m14922c());
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC2728d3M10860b) | interfaceC3048aMo12172C.mo12203Q(interfaceC3471h);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new d(interfaceC2728d3M10860b, interfaceC3471h, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C90423g0.m167427g(interfaceC2728d3M10860b, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
            Modifier modifier3 = modifier;
            m10833a(c2749h3.m10860b(), modifier3, function33, interfaceC3048aMo12172C, i16 & 1008, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
            function32 = function33;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(c2749h3, modifier2, function32, i14, i15));
        }
    }

    /* renamed from: f */
    public static final InterfaceC53426d3<Float> m10838f(InterfaceC76910i<Float> interfaceC76910i, boolean z14, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 4) != 0) {
            function0 = g.f14693d;
        }
        Function0<Unit> function02 = function0;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1016418159, i14, -1, "androidx.compose.material.animatedOpacity (SnackbarHost.kt:353)");
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C76882b.m240842b(!z14 ? 1.0f : 0.0f, 0.0f, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C76878a c76878a = (C76878a) objMo12199O;
        Boolean boolValueOf = Boolean.valueOf(z14);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(c76878a) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12274v(z14)) || (i14 & 48) == 32) | interfaceC3048a.mo12203Q(interfaceC76910i) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(function02)) || (i14 & 384) == 256);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            Object hVar = new h(c76878a, z14, interfaceC76910i, function02, null);
            interfaceC3048a.mo12187I(hVar);
            objMo12199O2 = hVar;
        }
        C90423g0.m167427g(boolValueOf, (Function2) objMo12199O2, interfaceC3048a, (i14 >> 3) & 14);
        InterfaceC53426d3<Float> interfaceC53426d3M240816h = c76878a.m240816h();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC53426d3M240816h;
    }

    /* renamed from: g */
    public static final InterfaceC53426d3<Float> m10839g(InterfaceC76910i<Float> interfaceC76910i, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(2003504988, i14, -1, "androidx.compose.material.animatedScale (SnackbarHost.kt:366)");
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C76882b.m240842b(!z14 ? 1.0f : 0.8f, 0.0f, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C76878a c76878a = (C76878a) objMo12199O;
        Boolean boolValueOf = Boolean.valueOf(z14);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(c76878a) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12274v(z14)) || (i14 & 48) == 32) | interfaceC3048a.mo12203Q(interfaceC76910i);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new i(c76878a, z14, interfaceC76910i, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        C90423g0.m167427g(boolValueOf, (Function2) objMo12199O2, interfaceC3048a, (i14 >> 3) & 14);
        InterfaceC53426d3<Float> interfaceC53426d3M240816h = c76878a.m240816h();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC53426d3M240816h;
    }

    /* renamed from: h */
    public static final long m10840h(@NotNull EnumC2739f3 enumC2739f3, boolean z14, InterfaceC3471h interfaceC3471h) {
        long j14;
        int i14 = f.f14692a[enumC2739f3.ordinal()];
        if (i14 == 1) {
            j14 = Long.MAX_VALUE;
        } else if (i14 == 2) {
            j14 = ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY;
        } else {
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            j14 = 4000;
        }
        long j15 = j14;
        return interfaceC3471h == null ? j15 : interfaceC3471h.mo15050a(j15, true, true, z14);
    }
}
