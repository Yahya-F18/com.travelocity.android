package u33;

import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C90394k1;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p789yv.LodgingTripUpgradeCallToAction;
import u33.C74754e;
import uz2.EnumC76865f;
import vh2.C77795p;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;

/* compiled from: EGLodgingUpgradesViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lu33/e;", "Lj23/o;", "Lu33/f;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "<init>", "(Landroidx/compose/ui/platform/ComposeView;)V", "viewModel", "", "d", "(Lu33/f;)V", "onViewRecycled", "()V", "Landroidx/compose/ui/platform/ComposeView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u33.e */
/* loaded from: classes3.dex */
public final class C74754e extends AbstractC36073o<InterfaceC74755f> {

    /* renamed from: e */
    public static final int f302276e = ComposeView.f19384f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ComposeView composeView;

    /* compiled from: EGLodgingUpgradesViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u33.e$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f302278d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74755f f302279e;

        /* renamed from: f */
        public final /* synthetic */ Boolean f302280f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74755f f302281g;

        /* renamed from: h */
        public final /* synthetic */ C74754e f302282h;

        /* compiled from: EGLodgingUpgradesViewHolder.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: u33.e$a$a, reason: collision with other inner class name */
        public static final class C90168a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f302283d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74755f f302284e;

            /* renamed from: f */
            public final /* synthetic */ Boolean f302285f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC74755f f302286g;

            /* renamed from: h */
            public final /* synthetic */ C74754e f302287h;

            public C90168a(String str, InterfaceC74755f interfaceC74755f, Boolean bool, InterfaceC74755f interfaceC74755f2, C74754e c74754e) {
                this.f302283d = str;
                this.f302284e = interfaceC74755f;
                this.f302285f = bool;
                this.f302286g = interfaceC74755f2;
                this.f302287h = c74754e;
            }

            /* renamed from: i */
            public static final Unit m235039i(InterfaceC74755f interfaceC74755f) {
                interfaceC74755f.setCached(true);
                return Unit.f159932a;
            }

            /* renamed from: k */
            public static final Unit m235040k(InterfaceC74755f interfaceC74755f, C74754e c74754e, LodgingTripUpgradeCallToAction.Action action) {
                interfaceC74755f.setCached(false);
                interfaceC74755f.onClick(c74754e.composeView, action);
                return Unit.f159932a;
            }

            /* renamed from: h */
            public final void m235041h(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(770649578, i14, -1, "com.egcomponents.lodgingUpgrades.EGLodgingUpgradesViewHolder.bindViewModel.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EGLodgingUpgradesViewHolder.kt:33)");
                }
                AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(this.f302283d);
                EnumC81214a enumC81214a = EnumC81214a.f335355e;
                EnumC76865f enumC76865f = this.f302284e.isCached() ? EnumC76865f.f311914f : EnumC76865f.f311913e;
                AbstractC78634e.a aVar = AbstractC78634e.a.f322199b;
                Boolean bool = this.f302285f;
                interfaceC3048a.mo12271u(602634319);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f302286g);
                final InterfaceC74755f interfaceC74755f = this.f302286g;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: u33.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C74754e.a.C90168a.m235039i(interfaceC74755f);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(602636365);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f302286g) | interfaceC3048a.mo12203Q(this.f302287h);
                final InterfaceC74755f interfaceC74755f2 = this.f302286g;
                final C74754e c74754e = this.f302287h;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: u33.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C74754e.a.C90168a.m235040k(interfaceC74755f2, c74754e, (LodgingTripUpgradeCallToAction.Action) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C77795p.m244638b(null, presentM146518b, enumC81214a, enumC76865f, aVar, false, false, null, null, null, bool, function0, (Function1) objMo12199O2, interfaceC3048a, (AbstractC78634e.a.f322200c << 12) | 384, 0, 993);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m235041h(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(String str, InterfaceC74755f interfaceC74755f, Boolean bool, InterfaceC74755f interfaceC74755f2, C74754e c74754e) {
            this.f302278d = str;
            this.f302279e = interfaceC74755f;
            this.f302280f = bool;
            this.f302281g = interfaceC74755f2;
            this.f302282h = c74754e;
        }

        /* renamed from: a */
        public final void m235036a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1499557968, i14, -1, "com.egcomponents.lodgingUpgrades.EGLodgingUpgradesViewHolder.bindViewModel.<anonymous>.<anonymous>.<anonymous> (EGLodgingUpgradesViewHolder.kt:32)");
            }
            kotlin.Function0.m31516e(C76975c.m241308e(770649578, true, new C90168a(this.f302278d, this.f302279e, this.f302280f, this.f302281g, this.f302282h), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m235036a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74754e(@NotNull ComposeView composeView) {
        super(composeView);
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        this.composeView = composeView;
        composeView.setViewCompositionStrategy(InterfaceC3552y2.b.f19884b);
        C90394k1.m18713b(composeView, C90394k1.m18712a(composeView));
    }

    @Override // j23.AbstractC36073o
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC74755f viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        String itineraryNumber = viewModel.getItineraryNumber();
        if (itineraryNumber == null) {
            this.composeView.setVisibility(8);
            this.composeView.setContent(C74750a.f302269a.m235031a());
        } else {
            this.composeView.setVisibility(0);
            this.composeView.setContent(C76975c.m241306c(1499557968, true, new a(itineraryNumber, viewModel, viewModel.isImpressionTracked(), viewModel, this)));
            viewModel.setImpressionTracked(Boolean.TRUE);
        }
    }

    @Override // j23.AbstractC36073o
    public void onViewRecycled() {
        super.onViewRecycled();
        this.composeView.disposeComposition();
    }
}
