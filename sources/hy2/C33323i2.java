package hy2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import hy2.C33323i2;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42769r;
import p658v0.C76975c;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: RomieCarousel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u001aE\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\"\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0019²\u0006\u000e\u0010\u0017\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0018\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lhy2/k2;", "buttonKind", "", "Lhy2/r2;", "suggestions", "Ln0/i1;", "", "selectedSuggestionState", "Lkotlin/Function0;", "", "onClick", "j", "(Lhy2/k2;Ljava/util/List;Ln0/i1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "item", "g", "(Lhy2/r2;Ln0/i1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "t", "()Ljava/util/List;", "romieListSuggestions", "", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hy2.i2 */
/* loaded from: classes2.dex */
public final class C33323i2 {

    /* renamed from: a */
    @NotNull
    public static final List<RomieTextSuggestion> f125547a = C41063f.m123533t(new RomieTextSuggestion("Create a family", "friendly trip plan", "Family friendly trips"), new RomieTextSuggestion("Where should I go", "for my next trip?", "Where should I go?"), new RomieTextSuggestion("Show me places", "with amazing views", "Places with amazing views"), new RomieTextSuggestion("What are some cities", "with great culture?", "Cities with culture"), new RomieTextSuggestion("Start chatting", "with Romie", "Chat with Romie"));

    /* compiled from: RomieCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hy2.i2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RomieTextSuggestion f125548d;

        public a(RomieTextSuggestion romieTextSuggestion) {
            this.f125548d = romieTextSuggestion;
        }

        /* renamed from: a */
        public final void m98663a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1396972379, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.CardContent.<anonymous> (RomieCarousel.kt:127)");
            }
            RomieTextSuggestion romieTextSuggestion = this.f125548d;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String primary = romieTextSuggestion.getPrimary();
            EnumC52076d enumC52076d = EnumC52076d.f208148e;
            AbstractC52073a.c cVar = new AbstractC52073a.c(enumC52076d, null, 0, null, 14, null);
            int i15 = AbstractC52073a.c.f208127f;
            C18465v0.m46468a(primary, cVar, null, 0, 0, null, interfaceC3048a, i15 << 3, 60);
            C18465v0.m46468a(romieTextSuggestion.getSecondary(), new AbstractC52073a.c(enumC52076d, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a, i15 << 3, 60);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m98663a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RomieCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.romie.RomieCarouselKt$CardContent$2$1$1", m123675f = "RomieCarousel.kt", m123676l = {146}, m123677m = "invokeSuspend")
    /* renamed from: hy2.i2$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f125549d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<EnumC68178c> f125550e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<EnumC68178c> interfaceC53449i1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f125550e = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f125550e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f125549d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f125549d = 1;
                if (C84143y0.m264760b(300L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f125550e.setValue(EnumC68178c.f272727d);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RomieCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hy2.i2$c */
    public static final class c implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<RomieTextSuggestion> f125551d;

        /* renamed from: e */
        public final /* synthetic */ EnumC33331k2 f125552e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<String> f125553f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f125554g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f125555h;

        /* compiled from: RomieCarousel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: hy2.i2$c$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f125556a;

            static {
                int[] iArr = new int[EnumC33331k2.values().length];
                try {
                    iArr[EnumC33331k2.f125575e.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC33331k2.f125576f.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f125556a = iArr;
            }
        }

        public c(List<RomieTextSuggestion> list, EnumC33331k2 enumC33331k2, InterfaceC53449i1<String> interfaceC53449i1, Function0<Unit> function0, InterfaceC74590v interfaceC74590v) {
            this.f125551d = list;
            this.f125552e = enumC33331k2;
            this.f125553f = interfaceC53449i1;
            this.f125554g = function0;
            this.f125555h = interfaceC74590v;
        }

        /* renamed from: h */
        public static final Unit m98665h(InterfaceC53449i1 interfaceC53449i1, RomieTextSuggestion romieTextSuggestion, InterfaceC74590v interfaceC74590v, Function0 function0) {
            interfaceC53449i1.setValue(romieTextSuggestion.getPayload());
            InterfaceC74590v.a.m234668b(interfaceC74590v, C33379w2.m98854f(romieTextSuggestion.getPayload(), "pills"), null, 2, null);
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m98666g(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 32 : 16);
            } else {
                i16 = i15;
            }
            if ((i16 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(906388306, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.RomieCarouselSuggestions.<anonymous>.<anonymous> (RomieCarousel.kt:80)");
            }
            final RomieTextSuggestion romieTextSuggestion = this.f125551d.get(i14);
            int i17 = a.f125556a[this.f125552e.ordinal()];
            if (i17 == 1) {
                interfaceC3048a.mo12271u(-1366726391);
                C33323i2.m98649g(romieTextSuggestion, this.f125553f, this.f125554g, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else if (i17 != 2) {
                interfaceC3048a.mo12271u(-1365644150);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1366548482);
                if (romieTextSuggestion.getPayload() != null) {
                    Modifier modifierM7559C = C2043r1.m7559C(Modifier.INSTANCE, 0.0f, C42759h.m134762p(190), 1, null);
                    EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340252f), null, romieTextSuggestion.getPayload(), false, false, false, null, 122, null);
                    interfaceC3048a.mo12271u(1202858395);
                    boolean zMo12268t = interfaceC3048a.mo12268t(this.f125553f) | interfaceC3048a.mo12268t(romieTextSuggestion) | interfaceC3048a.mo12203Q(this.f125555h) | interfaceC3048a.mo12268t(this.f125554g);
                    final InterfaceC53449i1<String> interfaceC53449i1 = this.f125553f;
                    final InterfaceC74590v interfaceC74590v = this.f125555h;
                    final Function0<Unit> function0 = this.f125554g;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: hy2.j2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C33323i2.c.m98665h(interfaceC53449i1, romieTextSuggestion, interfaceC74590v, function0);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM7559C, null, interfaceC3048a, 384, 8);
                }
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m98666g(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m98649g(final RomieTextSuggestion romieTextSuggestion, final InterfaceC53449i1<String> interfaceC53449i1, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final RomieTextSuggestion romieTextSuggestion2;
        final InterfaceC53449i1<String> interfaceC53449i12;
        final Function0<Unit> function02;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-278016580);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(romieTextSuggestion) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            romieTextSuggestion2 = romieTextSuggestion;
            interfaceC53449i12 = interfaceC53449i1;
            function02 = function0;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-278016580, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.CardContent (RomieCarousel.kt:117)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            if (romieTextSuggestion.getPrimary() == null || romieTextSuggestion.getSecondary() == null) {
                romieTextSuggestion2 = romieTextSuggestion;
                interfaceC53449i12 = interfaceC53449i1;
                function02 = function0;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048aMo12172C.mo12271u(-1721600508);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(EnumC68178c.f272727d, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                    interfaceC3048aMo12172C.mo12187I(c53498u);
                    objMo12199O2 = c53498u;
                }
                final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
                EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(-1396972379, true, new a(romieTextSuggestion), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272713e, null, null, (EnumC68178c) interfaceC53449i13.getValue(), false, false, 108, null);
                interfaceC3048aMo12172C.mo12271u(-1721569372);
                boolean zMo12203Q = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 896) == 256);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    Function0 function03 = new Function0() { // from class: hy2.g2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33323i2.m98650h(interfaceC53449i13, coroutineScope, romieTextSuggestion, interfaceC53449i1, tracking, function0);
                        }
                    };
                    romieTextSuggestion2 = romieTextSuggestion;
                    interfaceC53449i12 = interfaceC53449i1;
                    function02 = function0;
                    interfaceC3048aMo12172C.mo12187I(function03);
                    objMo12199O3 = function03;
                } else {
                    romieTextSuggestion2 = romieTextSuggestion;
                    interfaceC53449i12 = interfaceC53449i1;
                    function02 = function0;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18436j.m46018h(eGDSCardAttributes, null, (Function0) objMo12199O3, interfaceC3048a2, EGDSCardAttributes.f272704i, 2);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hy2.h2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33323i2.m98651i(romieTextSuggestion2, interfaceC53449i12, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m98650h(InterfaceC53449i1 interfaceC53449i1, InterfaceC84103o0 interfaceC84103o0, RomieTextSuggestion romieTextSuggestion, InterfaceC53449i1 interfaceC53449i12, InterfaceC74590v interfaceC74590v, Function0 function0) {
        interfaceC53449i1.setValue(EnumC68178c.f272730g);
        C84086k.m264625d(interfaceC84103o0, null, null, new b(interfaceC53449i1, null), 3, null);
        String str = romieTextSuggestion.getPrimary() + " " + romieTextSuggestion.getSecondary();
        interfaceC53449i12.setValue(romieTextSuggestion.getPrimary() + " " + romieTextSuggestion.getSecondary());
        InterfaceC74590v.a.m234668b(interfaceC74590v, C33379w2.m98854f(str, "cards"), null, 2, null);
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m98651i(RomieTextSuggestion romieTextSuggestion, InterfaceC53449i1 interfaceC53449i1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98649g(romieTextSuggestion, interfaceC53449i1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01cd  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98652j(@org.jetbrains.annotations.NotNull final hy2.EnumC33331k2 r30, @org.jetbrains.annotations.NotNull final java.util.List<hy2.RomieTextSuggestion> r31, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.String> r32, kotlin.jvm.functions.Function0<kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 709
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hy2.C33323i2.m98652j(hy2.k2, java.util.List, n0.i1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final int m98653k(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: l */
    public static final Unit m98654l(Function0 function0, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        InterfaceC74590v.a.m234668b(interfaceC74590v, C33379w2.m98854f(null, "disabledInput"), null, 2, null);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m98655m(EnumC33331k2 enumC33331k2, List list, InterfaceC53449i1 interfaceC53449i1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98652j(enumC33331k2, list, interfaceC53449i1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m98656n(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: o */
    public static final int m98657o(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: p */
    public static final void m98658p(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: q */
    public static final Unit m98659q(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m98656n(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m98658p(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m98660r(InterfaceC74590v interfaceC74590v, EnumC33331k2 enumC33331k2) {
        InterfaceC74590v.a.m234668b(interfaceC74590v, C33379w2.m98851c(enumC33331k2.getNameType()), null, 2, null);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: t */
    public static final List<RomieTextSuggestion> m98662t() {
        return f125547a;
    }
}
