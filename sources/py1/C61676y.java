package py1;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.EGDSColorTheme;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.UUID;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l01.FormLinkSelected;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import py1.C61676y;
import rz2.C66903q;
import s01.Event;
import s01.Experience;
import s01.Form;
import s01.FormPresented;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import vq1.C78233p;
import vq1.ComposableSize;
import w12.EnumC78671a;
import xv3.InterfaceC84103o0;

/* compiled from: RomieBanner.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\u001a3\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\"\u001a\u0010\u001a\u001a\u00020\u00118\u0000X\u0080D¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u001a\u0010 \u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u001a\u0010%\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006)²\u0006\u000e\u0010'\u001a\u00020&8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010(\u001a\u00020&8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "isBorderAnimationEnabled", "Lkotlin/Function0;", "", "onAction", "d", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "k", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Ldb3/c;", "u", "(Landroidx/compose/runtime/a;I)Ldb3/c;", "s", "(Landroidx/compose/runtime/a;I)Z", "t", "", "prompt", "Ll01/c;", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/String;)Ll01/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getEventCategory", "()Ljava/lang/String;", "eventCategory", "Ls01/d;", "b", "Ls01/d;", "q", "()Ls01/d;", "romieBannerImpressionDest", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll01/c;", "r", "()Ll01/c;", "romieBannerInteractionDest", "", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: py1.y */
/* loaded from: classes18.dex */
public final class C61676y {

    /* renamed from: a */
    @NotNull
    public static final String f245298a = "romie";

    /* renamed from: b */
    @NotNull
    public static final FormPresented f245299b = new FormPresented(new Event(null, "romie", null, null, "romie.destinationGuide.shown", null, 45, null), new Experience("destinationGuide", "Romie Entry Card Shown"), new Form("romie", String.valueOf(UUID.randomUUID())));

    /* renamed from: c */
    @NotNull
    public static final FormLinkSelected f245300c = new FormLinkSelected(new l01.Event(null, "romie", null, null, "romie.destinationGuide.banner", null, 45, null), new l01.Experience("destinationGuide", null, 2, null));

    /* compiled from: RomieBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: py1.y$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f245301d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f245301d = function2;
        }

        /* renamed from: a */
        public final void m192433a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-473857371, i14, -1, "com.eg.shareduicomponents.destination.guidance.RomieBanner.<anonymous> (RomieBanner.kt:122)");
            }
            this.f245301d.invoke(interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m192433a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RomieBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: py1.y$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f245302d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f245302d = function2;
        }

        /* renamed from: a */
        public final void m192434a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1200325948, i14, -1, "com.eg.shareduicomponents.destination.guidance.RomieBanner.<anonymous> (RomieBanner.kt:126)");
            }
            this.f245302d.invoke(interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m192434a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RomieBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.guidance.RomieBannerKt$RomieBanner$4$1", m123675f = "RomieBanner.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: py1.y$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f245303d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f245304e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f245305f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC74590v interfaceC74590v, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f245304e = interfaceC53449i1;
            this.f245305f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f245304e, this.f245305f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f245303d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f245304e.getValue().booleanValue()) {
                this.f245304e.setValue(Boxing.m123669a(false));
                InterfaceC74590v.a.m234668b(this.f245305f, C61676y.m192428r(), null, 2, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RomieBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: py1.y$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f245306d;

        /* renamed from: e */
        public final /* synthetic */ boolean f245307e;

        /* renamed from: f */
        public final /* synthetic */ boolean f245308f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0016l f245309g;

        /* renamed from: h */
        public final /* synthetic */ boolean f245310h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f245311i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f245312j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f245313k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1<Integer> f245314l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53449i1<Integer> f245315m;

        /* compiled from: RomieBanner.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: py1.y$d$a */
        public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC0016l f245316d;

            /* renamed from: e */
            public final /* synthetic */ boolean f245317e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f245318f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC74590v f245319g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f245320h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53449i1<Integer> f245321i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC53449i1<Integer> f245322j;

            public a(InterfaceC0016l interfaceC0016l, boolean z14, Function0<Unit> function0, InterfaceC74590v interfaceC74590v, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Integer> interfaceC53449i12, InterfaceC53449i1<Integer> interfaceC53449i13) {
                this.f245316d = interfaceC0016l;
                this.f245317e = z14;
                this.f245318f = function0;
                this.f245319g = interfaceC74590v;
                this.f245320h = interfaceC53449i1;
                this.f245321i = interfaceC53449i12;
                this.f245322j = interfaceC53449i13;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: m */
            public static final Unit m192440m(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: n */
            public static final Unit m192441n(InterfaceC53449i1 interfaceC53449i1, Function0 function0) {
                interfaceC53449i1.setValue(Boolean.TRUE);
                function0.invoke();
                return Unit.f159932a;
            }

            /* renamed from: r */
            public static final Unit m192442r(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
                Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
                C61676y.m192418h(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
                C61676y.m192420j(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
                return Unit.f159932a;
            }

            /* renamed from: v */
            public static final Unit m192443v(InterfaceC74590v interfaceC74590v) {
                InterfaceC74590v.a.m234668b(interfaceC74590v, C61676y.m192427q(), null, 2, null);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
                m192444k(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            /* renamed from: k */
            public final void m192444k(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(206756438, i14, -1, "com.eg.shareduicomponents.destination.guidance.RomieBanner.<anonymous>.<anonymous> (RomieBanner.kt:85)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                interfaceC3048a.mo12271u(-1316841642);
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion2.m12453a()) {
                    objMo12199O = new Function1() { // from class: py1.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C61676y.d.a.m192440m((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O, 1, null);
                InterfaceC0016l interfaceC0016l = this.f245316d;
                boolean z14 = this.f245317e;
                interfaceC3048a.mo12271u(-1316833383);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f245318f);
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f245320h;
                final Function0<Unit> function0 = this.f245318f;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: py1.a0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C61676y.d.a.m192441n(interfaceC53449i1, function0);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM8469b = C2258n.m8469b(modifierM241498f, interfaceC0016l, null, z14, null, null, (Function0) objMo12199O2, 24, null);
                interfaceC3048a.mo12271u(-1316827352);
                final InterfaceC53449i1<Integer> interfaceC53449i12 = this.f245321i;
                final InterfaceC53449i1<Integer> interfaceC53449i13 = this.f245322j;
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: py1.b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C61676y.d.a.m192442r(interfaceC53449i12, interfaceC53449i13, (InterfaceC3348w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM14150a = C3343t0.m14150a(modifierM8469b, (Function1) objMo12199O3);
                ComposableSize composableSize = new ComposableSize(C61676y.m192417g(this.f245321i), C61676y.m192419i(this.f245322j));
                interfaceC3048a.mo12271u(-1316814951);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f245319g);
                final InterfaceC74590v interfaceC74590v = this.f245319g;
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O4 == companion2.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: py1.c0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C61676y.d.a.m192443v(interfaceC74590v);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, "romie", composableSize, false, false, true, null, (Function0) objMo12199O4, 44, null);
                C2008g c2008g = C2008g.f10113a;
                C2008g.m mVarM7427h = c2008g.m7427h();
                InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM245735z);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                C2044s c2044s = C2044s.f10280a;
                Modifier modifierM7348k = C1998d1.m7348k(companion, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion3.m12806i(), interfaceC3048a, 48);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7348k);
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                C61676y.m192421k(null, interfaceC3048a, 0, 1);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        public d(Modifier modifier, boolean z14, boolean z15, InterfaceC0016l interfaceC0016l, boolean z16, Function0<Unit> function0, InterfaceC74590v interfaceC74590v, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Integer> interfaceC53449i12, InterfaceC53449i1<Integer> interfaceC53449i13) {
            this.f245306d = modifier;
            this.f245307e = z14;
            this.f245308f = z15;
            this.f245309g = interfaceC0016l;
            this.f245310h = z16;
            this.f245311i = function0;
            this.f245312j = interfaceC74590v;
            this.f245313k = interfaceC53449i1;
            this.f245314l = interfaceC53449i12;
            this.f245315m = interfaceC53449i13;
        }

        /* renamed from: a */
        public final void m192435a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1143657512, i14, -1, "com.eg.shareduicomponents.destination.guidance.RomieBanner.<anonymous> (RomieBanner.kt:78)");
            }
            C18436j.m46020j(false, C2043r1.m7573h(this.f245306d, 0.0f, 1, null), null, EnumC68177b.f272714f, (this.f245307e || this.f245308f) ? EnumC68178c.f272730g : EnumC68178c.f272727d, false, false, false, null, null, C76975c.m241308e(206756438, true, new a(this.f245309g, this.f245310h, this.f245311i, this.f245312j, this.f245313k, this.f245314l, this.f245315m), interfaceC3048a, 54), interfaceC3048a, 3078, 6, 996);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m192435a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m192414d(androidx.compose.p019ui.Modifier r24, boolean r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: py1.C61676y.m192414d(androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m192415e() {
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m192416f(Modifier modifier, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m192414d(modifier, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final int m192417g(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: h */
    public static final void m192418h(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: i */
    public static final int m192419i(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: j */
    public static final void m192420j(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: k */
    public static final void m192421k(Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(466057751);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(466057751, i16, -1, "com.eg.shareduicomponents.destination.guidance.RomieBannerContents (RomieBanner.kt:141)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifier5 = modifier4;
            C18470y.m46500a(C18515R.drawable.mark__romie__symbol, EnumC59867a.f237975f, modifier5, "Romie logo", null, interfaceC3048aMo12172C, ((i16 << 6) & 896) | 3120, 16);
            AbstractC52073a.e eVar = new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C18465v0.m46468a("Ask Romie", eVar, C1998d1.m7352o(modifier5, c18518c.m48112A5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 0.0f, 14, null), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.e.f208129f << 3) | 6, 56);
            C7810a.m32195a(new AbstractC77610d.Standard(EnumC77615i.f316544e, EnumC77608b.f316456j), C1998d1.m7352o(modifier5, c18518c.m48112A5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 0.0f, 14, null), "Beta", null, null, interfaceC3048aMo12172C, AbstractC77610d.Standard.f316509e | 384, 24);
            interfaceC3048aMo12172C.mo12244l();
            modifier3 = modifier5;
            C18465v0.m46468a("Explore, discover, and plan your trip with AI.", new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null), C1998d1.m7352o(modifier5, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 6, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: py1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61676y.m192422l(modifier3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m192422l(Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m192421k(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: q */
    public static final FormPresented m192427q() {
        return f245299b;
    }

    @NotNull
    /* renamed from: r */
    public static final FormLinkSelected m192428r() {
        return f245300c;
    }

    /* renamed from: s */
    public static final boolean m192429s(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(274133278);
        if (C3049b.m12463J()) {
            C3049b.m12472S(274133278, i14, -1, "com.eg.shareduicomponents.destination.guidance.isAIAgentEnabled (RomieBanner.kt:241)");
        }
        AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M());
        boolean z14 = (abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322426N.getId()).isControl() && abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322431O.getId()).isControl()) ? false : true;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: t */
    public static final boolean m192430t(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-996600017);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-996600017, i14, -1, "com.eg.shareduicomponents.destination.guidance.isRomieEnabled (RomieBanner.kt:248)");
        }
        if (m192429s(interfaceC3048a, 0)) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return false;
        }
        boolean z14 = !((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperimentAndLog(EnumC78671a.f322421M.getId()).isControl();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    @NotNull
    /* renamed from: u */
    public static final EGDSColorTheme m192431u(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(796967309);
        if (C3049b.m12463J()) {
            C3049b.m12472S(796967309, i14, -1, "com.eg.shareduicomponents.destination.guidance.romieColorTheme (RomieBanner.kt:181)");
        }
        C18516a c18516a = C18516a.f60310a;
        int i15 = C18516a.f60311b;
        long jM47622hn = c18516a.m47622hn(interfaceC3048a, i15);
        long jM47251Tm = c18516a.m47251Tm(interfaceC3048a, i15);
        long jM47702kn = c18516a.m47702kn(interfaceC3048a, i15);
        long jM47648in = c18516a.m47648in(interfaceC3048a, i15);
        long jM47277Um = c18516a.m47277Um(interfaceC3048a, i15);
        long jM47675jn = c18516a.m47675jn(interfaceC3048a, i15);
        long jM47860qn = c18516a.m47860qn(interfaceC3048a, i15);
        long jM47303Vm = c18516a.m47303Vm(interfaceC3048a, i15);
        long jM47886rn = c18516a.m47886rn(interfaceC3048a, i15);
        long jM47329Wm = c18516a.m47329Wm(interfaceC3048a, i15);
        long jM47912sn = c18516a.m47912sn(interfaceC3048a, i15);
        long jM46862En = c18516a.m46862En(interfaceC3048a, i15);
        long jM47407Zm = c18516a.m47407Zm(interfaceC3048a, i15);
        long jM46888Fn = c18516a.m46888Fn(interfaceC3048a, i15);
        long jM47434an = c18516a.m47434an(interfaceC3048a, i15);
        EGDSColorTheme eGDSColorTheme = new EGDSColorTheme(jM47622hn, jM47251Tm, jM47648in, jM47675jn, jM47277Um, jM47702kn, jM47860qn, jM47303Vm, jM47886rn, jM47912sn, jM47329Wm, jM46862En, jM47407Zm, jM46888Fn, c18516a.m46914Gn(interfaceC3048a, i15), jM47434an, c18516a.m47964un(interfaceC3048a, i15), c18516a.m47355Xm(interfaceC3048a, i15), c18516a.m47381Ym(interfaceC3048a, i15), c18516a.m47990vn(interfaceC3048a, i15), c18516a.m48016wn(interfaceC3048a, i15), c18516a.m48094zn(interfaceC3048a, i15), c18516a.m46758An(interfaceC3048a, i15), c18516a.m48068yn(interfaceC3048a, i15), c18516a.m46991Jm(interfaceC3048a, i15), c18516a.m46965Im(interfaceC3048a, i15), c18516a.m47461bn(interfaceC3048a, i15), c18516a.m47515dn(interfaceC3048a, i15), c18516a.m47488cn(interfaceC3048a, i15), c18516a.m47541en(interfaceC3048a, i15), c18516a.m47173Qm(interfaceC3048a, i15), c18516a.m46809Cm(interfaceC3048a, i15), c18516a.m47017Km(interfaceC3048a, i15), c18516a.m46835Dm(interfaceC3048a, i15), c18516a.m47043Lm(interfaceC3048a, i15), c18516a.m47568fn(interfaceC3048a, i15), c18516a.m47199Rm(interfaceC3048a, i15), c18516a.m47595gn(interfaceC3048a, i15), c18516a.m47225Sm(interfaceC3048a, i15), c18516a.m46913Gm(interfaceC3048a, i15), c18516a.m47121Om(interfaceC3048a, i15), c18516a.m46939Hm(interfaceC3048a, i15), c18516a.m47147Pm(interfaceC3048a, i15), c18516a.m46861Em(interfaceC3048a, i15), c18516a.m47069Mm(interfaceC3048a, i15), c18516a.m46887Fm(interfaceC3048a, i15), c18516a.m47095Nm(interfaceC3048a, i15), c18516a.m47938tn(interfaceC3048a, i15), c18516a.m47729ln(interfaceC3048a, i15), c18516a.m47808on(interfaceC3048a, i15), c18516a.m47834pn(interfaceC3048a, i15), c18516a.m47782nn(interfaceC3048a, i15), c18516a.m47756mn(interfaceC3048a, i15), c18516a.m48042xn(interfaceC3048a, i15), c18516a.m46810Cn(interfaceC3048a, i15), c18516a.m46784Bn(interfaceC3048a, i15), c18516a.m46836Dn(interfaceC3048a, i15), null, 0, 33554432, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSColorTheme;
    }

    @NotNull
    /* renamed from: v */
    public static final FormLinkSelected m192432v(@NotNull String prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        return new FormLinkSelected(new l01.Event(null, f245298a, null, null, "romie.destinationGuide.entryPrompt", null, 45, null), new l01.Experience("destinationGuide", prompt));
    }
}
