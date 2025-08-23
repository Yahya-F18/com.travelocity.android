package nn1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import com.p063eg.shareduicomponents.checkout.common.composable.C9033a;
import com.p063eg.shareduicomponents.checkout.common.composable.C9039d;
import com.p063eg.shareduicomponents.checkout.common.composable.C9054q;
import du3.C23268a;
import ge.EgdsBulletedList;
import ge.EgdsHeading;
import ge.EgdsInlineLink;
import ge.EgdsStandardLink;
import iz2.InterfaceC35841c;
import jm1.C37256n;
import jm1.C37276t1;
import jm1.EnumC37216d;
import jm1.InterfaceC37222e1;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.EnumC49272mm;
import md0.IdentityInput;
import md0.hn0;
import md0.um0;
import md0.uq4;
import md0.vr0;
import md0.xx1;
import nn1.C55580h1;
import on1.C57968b;
import on1.EnumC57967a;
import oq1.C58214b;
import org.jetbrains.annotations.NotNull;
import p539qh.LoyaltyEarnCalculationDetailsQuery;
import p658v0.C76975c;
import qq1.C62931l;
import re.EgdsButtonFragment;
import s72.C68039o;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import sh.LoyaltyEarnCalculationWidgetCTA;
import sh.LoyaltyEarnCalculationWidgetCTAContent;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import vq1.C78226i;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: LoyaltyModule.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ai\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\u000b\u001a\u00020\b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001aQ\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a5\u0010 \u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t0\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0001¢\u0006\u0004\b \u0010!\u001a\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b%\u0010&\u001a\u0017\u0010(\u001a\u00020'2\u0006\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b(\u0010)\u001a;\u0010.\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t0\u0007H\u0003¢\u0006\u0004\b.\u0010/\u001a\u0017\u00102\u001a\u00020\t2\u0006\u00101\u001a\u000200H\u0001¢\u0006\u0004\b2\u00103¨\u00064"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/u40;", "context", "Luz2/d;", "Lqh/a$f;", "result", "Lkotlin/Function1;", "", "", "onRedirectLinkAction", "checkoutSessionId", "Lma/w0;", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Liz2/c;", "refreshDataAction", "o", "(Landroidx/compose/ui/Modifier;Lmd0/u40;Luz2/d;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lma/w0;Liz2/c;Landroidx/compose/runtime/a;II)V", "Lqh/a$i;", "loyaltyEarnCalculationDetails", "Lon1/a;", "trackLoyaltyModuleEvent", "onCardClick", "Lke/p4;", "url", "w", "(Lqh/a$i;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lke/p4;Landroidx/compose/runtime/a;I)V", "Lsh/g;", "loyaltyEarnCalculationWidgetCTA", "", "isThemeBased", "z", "(Lsh/g;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "Lre/os;", "inlineLink", "Lge/x7;", "E", "(Lre/os;Landroidx/compose/runtime/a;I)Lge/x7;", "Lge/y4;", "D", "(Lre/os;Landroidx/compose/runtime/a;I)Lge/y4;", "Landroidx/compose/material/f2;", "bottomSheetDialogState", "Lcq1/j;", "bottomSheetDialogHelper", "m", "(Lsh/g;Landroidx/compose/material/f2;Lcq1/j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lsh/h;", "loyaltyEarnCalculationWidgetCTAContent", "u", "(Lsh/h;Landroidx/compose/runtime/a;I)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nn1.h1 */
/* loaded from: classes18.dex */
public final class C55580h1 {

    /* compiled from: LoyaltyModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.loyalty.LoyaltyModuleKt$LoyaltyDetailsBottomSheet$1$1", m123675f = "LoyaltyModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: nn1.h1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f220094d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f220095e;

        /* renamed from: f */
        public final /* synthetic */ C20475j f220096f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f220097g;

        /* renamed from: h */
        public final /* synthetic */ Function1<EnumC57967a, Unit> f220098h;

        /* renamed from: i */
        public final /* synthetic */ LoyaltyEarnCalculationWidgetCTA f220099i;

        /* compiled from: LoyaltyModule.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: nn1.h1$a$a, reason: collision with other inner class name */
        public static final class C90005a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<EnumC57967a, Unit> f220100d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f220101e;

            /* renamed from: f */
            public final /* synthetic */ LoyaltyEarnCalculationWidgetCTA f220102f;

            /* compiled from: LoyaltyModule.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: nn1.h1$a$a$a, reason: collision with other inner class name */
            public static final class C90006a implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ LoyaltyEarnCalculationWidgetCTA f220103d;

                public C90006a(LoyaltyEarnCalculationWidgetCTA loyaltyEarnCalculationWidgetCTA) {
                    this.f220103d = loyaltyEarnCalculationWidgetCTA;
                }

                /* renamed from: a */
                public final void m173365a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(596464070, i14, -1, "com.eg.shareduicomponents.checkout.loyalty.LoyaltyDetailsBottomSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoyaltyModule.kt:420)");
                    }
                    C55580h1.m173354u(this.f220103d.getWidgetContent().getLoyaltyEarnCalculationWidgetCTAContent(), interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                    m173365a(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C90005a(Function1<? super EnumC57967a, Unit> function1, C2738f2 c2738f2, LoyaltyEarnCalculationWidgetCTA loyaltyEarnCalculationWidgetCTA) {
                this.f220100d = function1;
                this.f220101e = c2738f2;
                this.f220102f = loyaltyEarnCalculationWidgetCTA;
            }

            /* renamed from: h */
            public static final Unit m173363h(Function1 function1) {
                function1.invoke(EnumC57967a.f230517h);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m173364g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(792561295, i14, -1, "com.eg.shareduicomponents.checkout.loyalty.LoyaltyDetailsBottomSheet.<anonymous>.<anonymous>.<anonymous> (LoyaltyModule.kt:408)");
                }
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "LoyaltyModuleBottomSheet");
                interfaceC3048a.mo12271u(-55653890);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f220100d);
                final Function1<EnumC57967a, Unit> function1 = this.f220100d;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: nn1.g1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C55580h1.a.C90005a.m173363h(function1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C87004d.m273024e(new AbstractC7990d.b(null, null, false, C76975c.m241308e(596464070, true, new C90006a(this.f220102f), interfaceC3048a, 54), 3, null), C78226i.m245677h(modifierM15206a, "loyalty", false, true, (Function0) objMo12199O, 2, null), this.f220101e, true, false, false, null, interfaceC3048a, 224256 | AbstractC7990d.b.f41029f | (C2738f2.f14586e << 6), 64);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m173364g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C2738f2 c2738f2, C20475j c20475j, InterfaceC84103o0 interfaceC84103o0, Function1<? super EnumC57967a, Unit> function1, LoyaltyEarnCalculationWidgetCTA loyaltyEarnCalculationWidgetCTA, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f220095e = c2738f2;
            this.f220096f = c20475j;
            this.f220097g = interfaceC84103o0;
            this.f220098h = function1;
            this.f220099i = loyaltyEarnCalculationWidgetCTA;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final Unit m173361n(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
            C9033a.m35720a(interfaceC84103o0, c2738f2);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f220095e, this.f220096f, this.f220097g, this.f220098h, this.f220099i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f220094d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f220095e.m10812l()) {
                C20475j c20475j = this.f220096f;
                final InterfaceC84103o0 interfaceC84103o0 = this.f220097g;
                final C2738f2 c2738f2 = this.f220095e;
                C20475j.m59705i(c20475j, new BottomSheetDialogData(new Function0() { // from class: nn1.f1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55580h1.a.m173361n(interfaceC84103o0, c2738f2);
                    }
                }, C76975c.m241306c(792561295, true, new C90005a(this.f220098h, this.f220095e, this.f220099i)), 0, 4, null), false, false, 6, null);
            } else {
                this.f220096f.m59708g();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LoyaltyModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.loyalty.LoyaltyModuleKt$LoyaltyModule$1$1", m123675f = "LoyaltyModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: nn1.h1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f220104d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f220105e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f220106f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC35841c f220107g;

        /* compiled from: LoyaltyModule.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: nn1.h1$b$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f220108a;

            static {
                int[] iArr = new int[EnumC37216d.values().length];
                try {
                    iArr[EnumC37216d.f143029o.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC37216d.f143028n.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC37216d.f143032r.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC37216d.f143037w.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f220108a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, InterfaceC35841c interfaceC35841c, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f220105e = interfaceC77835d;
            this.f220106f = interfaceC84103o0;
            this.f220107g = interfaceC35841c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final Unit m173367n(InterfaceC35841c interfaceC35841c, C37276t1 c37276t1) {
            int i14 = a.f220108a[c37276t1.getPayload().getSignal().ordinal()];
            if (i14 == 1 || i14 == 2 || i14 == 3 || i14 == 4) {
                interfaceC35841c.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f220105e, this.f220106f, this.f220107g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f220104d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC77835d interfaceC77835d = this.f220105e;
            InterfaceC84103o0 interfaceC84103o0 = this.f220106f;
            final InterfaceC35841c interfaceC35841c = this.f220107g;
            Function1 function1 = new Function1() { // from class: nn1.i1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C55580h1.b.m173367n(interfaceC35841c, (C37276t1) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C37276t1.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LoyaltyModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.loyalty.LoyaltyModuleKt$LoyaltyModule$2$1", m123675f = "LoyaltyModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: nn1.h1$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f220109d;

        /* renamed from: e */
        public final /* synthetic */ ContextInput f220110e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EnumC57967a, Unit> f220111f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(ContextInput contextInput, Function1<? super EnumC57967a, Unit> function1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f220110e = contextInput;
            this.f220111f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f220110e, this.f220111f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f220109d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            IdentityInput identityInputM146515a = this.f220110e.m158964h().m146515a();
            this.f220111f.invoke(Intrinsics.m123810e(identityInputM146515a != null ? identityInputM146515a.m148362a() : null, AbstractC46506w0.INSTANCE.m146518b(EnumC49272mm.f195810h)) ? EnumC57967a.f230518i : EnumC57967a.f230519j);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LoyaltyModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nn1.h1$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f220112d;

        /* renamed from: e */
        public final /* synthetic */ LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails f220113e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68178c f220114f;

        /* renamed from: g */
        public final /* synthetic */ boolean f220115g;

        /* renamed from: h */
        public final /* synthetic */ Function1<EnumC57967a, Unit> f220116h;

        /* renamed from: i */
        public final /* synthetic */ Function1<String, Unit> f220117i;

        /* compiled from: LoyaltyModule.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: nn1.h1$d$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails f220118d;

            /* renamed from: e */
            public final /* synthetic */ Function1<EnumC57967a, Unit> f220119e;

            /* renamed from: f */
            public final /* synthetic */ Function1<String, Unit> f220120f;

            /* renamed from: g */
            public final /* synthetic */ boolean f220121g;

            /* JADX WARN: Multi-variable type inference failed */
            public a(LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails, Function1<? super EnumC57967a, Unit> function1, Function1<? super String, Unit> function12, boolean z14) {
                this.f220118d = loyaltyEarnCalculationDetails;
                this.f220119e = function1;
                this.f220120f = function12;
                this.f220121g = z14;
            }

            /* renamed from: a */
            public final void m173369a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1621573913, i14, -1, "com.eg.shareduicomponents.checkout.loyalty.LoyaltyModuleCard.<anonymous>.<anonymous> (LoyaltyModule.kt:271)");
                }
                C9054q.m35764j(this.f220118d, this.f220119e, this.f220120f, this.f220121g, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m173369a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(Modifier modifier, LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails, EnumC68178c enumC68178c, boolean z14, Function1<? super EnumC57967a, Unit> function1, Function1<? super String, Unit> function12) {
            this.f220112d = modifier;
            this.f220113e = loyaltyEarnCalculationDetails;
            this.f220114f = enumC68178c;
            this.f220115g = z14;
            this.f220116h = function1;
            this.f220117i = function12;
        }

        /* renamed from: a */
        public final void m173368a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-118223722, i14, -1, "com.eg.shareduicomponents.checkout.loyalty.LoyaltyModuleCard.<anonymous> (LoyaltyModule.kt:261)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-1621573913, true, new a(this.f220113e, this.f220116h, this.f220117i, this.f220115g), interfaceC3048a, 54), 2, null), C68039o.m213527g(String.valueOf(this.f220113e.getBackgroundTheme())), null, null, this.f220114f, this.f220115g, false, 76, null), C3519q2.m15206a(this.f220112d, "LoyaltyModuleCard"), null, interfaceC3048a, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m173368a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nn1.h1$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C20475j f220122d;

        public e(C20475j c20475j) {
            this.f220122d = c20475j;
        }

        /* renamed from: a */
        public final void m173370a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1889931880, i14, -1, "com.eg.shareduicomponents.checkout.loyalty.LoyaltyModuleWidgetLink.<anonymous>.<anonymous> (LoyaltyModule.kt:295)");
            }
            this.f220122d.m59707d(interfaceC3048a, C20475j.f70343e);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m173370a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m173329A(Function1 function1, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        function1.invoke(EnumC57967a.f230516g);
        C9033a.m35720a(interfaceC84103o0, c2738f2);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m173330B(Function1 function1, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        function1.invoke(EnumC57967a.f230516g);
        C9033a.m35720a(interfaceC84103o0, c2738f2);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m173331C(LoyaltyEarnCalculationWidgetCTA loyaltyEarnCalculationWidgetCTA, Function1 function1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m173359z(loyaltyEarnCalculationWidgetCTA, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final EgdsInlineLink m173332D(EgdsButtonFragment egdsButtonFragment, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(720905384);
        if (C3049b.m12463J()) {
            C3049b.m12472S(720905384, i14, -1, "com.eg.shareduicomponents.checkout.loyalty.loyaltyModuleWidgetInlineLink (LoyaltyModule.kt:360)");
        }
        String primary = egdsButtonFragment.getPrimary();
        Intrinsics.m123812g(primary);
        EgdsInlineLink egdsInlineLink = new EgdsInlineLink(primary, egdsButtonFragment.getDisabled(), hn0.f192392h, new EgdsInlineLink.LinkAction("", new UiLinkAction(egdsButtonFragment.getAccessibility(), new UiLinkAction.Resource("", new Uri("", "", null, null, null, null)), uq4.f202406g, new UiLinkAction.Analytics("", new ClientSideAnalytics("", "", vr0.f205000g)))));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return egdsInlineLink;
    }

    /* renamed from: E */
    public static final EgdsStandardLink m173333E(EgdsButtonFragment egdsButtonFragment, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(420952032);
        if (C3049b.m12463J()) {
            C3049b.m12472S(420952032, i14, -1, "com.eg.shareduicomponents.checkout.loyalty.loyaltyModuleWidgetStandardLink (LoyaltyModule.kt:326)");
        }
        String primary = egdsButtonFragment.getPrimary();
        Intrinsics.m123812g(primary);
        EgdsStandardLink egdsStandardLink = new EgdsStandardLink(primary, egdsButtonFragment.getDisabled(), hn0.f192392h, null, null, new EgdsStandardLink.LinkAction("", new UiLinkAction(egdsButtonFragment.getAccessibility(), new UiLinkAction.Resource("", new Uri("", "", null, null, null, null)), uq4.f202406g, new UiLinkAction.Analytics("", new ClientSideAnalytics("", "", vr0.f205000g)))));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return egdsStandardLink;
    }

    /* renamed from: m */
    public static final void m173346m(final LoyaltyEarnCalculationWidgetCTA loyaltyEarnCalculationWidgetCTA, final C2738f2 c2738f2, final C20475j c20475j, final Function1<? super EnumC57967a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function1<? super EnumC57967a, Unit> function12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-889148812);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyEarnCalculationWidgetCTA) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f2) : interfaceC3048aMo12172C.mo12203Q(c2738f2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(c20475j) : interfaceC3048aMo12172C.mo12203Q(c20475j) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 2048 : 1024;
        } else {
            function12 = function1;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-889148812, i15, -1, "com.eg.shareduicomponents.checkout.loyalty.LoyaltyDetailsBottomSheet (LoyaltyModule.kt:398)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            Boolean boolValueOf = Boolean.valueOf(c2738f2.m10812l());
            interfaceC3048aMo12172C.mo12271u(-1715931396);
            boolean zMo12203Q = ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(c2738f2))) | ((i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(c20475j))) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(loyaltyEarnCalculationWidgetCTA);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                a aVar = new a(c2738f2, c20475j, coroutineScope, function12, loyaltyEarnCalculationWidgetCTA, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O2 = aVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn1.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55580h1.m173347n(loyaltyEarnCalculationWidgetCTA, c2738f2, c20475j, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m173347n(LoyaltyEarnCalculationWidgetCTA loyaltyEarnCalculationWidgetCTA, C2738f2 c2738f2, C20475j c20475j, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m173346m(loyaltyEarnCalculationWidgetCTA, c2738f2, c20475j, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011f  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m173348o(androidx.compose.p019ui.Modifier r41, md0.ContextInput r42, @org.jetbrains.annotations.NotNull uz2.AbstractC76863d<p539qh.LoyaltyEarnCalculationDetailsQuery.Data> r43, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r44, @org.jetbrains.annotations.NotNull final java.lang.String r45, ma.AbstractC46506w0<? extends md0.xx1> r46, iz2.InterfaceC35841c r47, androidx.compose.runtime.InterfaceC3048a r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 1055
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nn1.C55580h1.m173348o(androidx.compose.ui.Modifier, md0.u40, uz2.d, kotlin.jvm.functions.Function1, java.lang.String, ma.w0, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m173349p(boolean z14, Uri uri, String str, InterfaceC77835d interfaceC77835d, InterfaceC37222e1 interfaceC37222e1, InterfaceC74589u interfaceC74589u, final Function1 function1, final Function1 function12, final String clickedUrl) {
        Intrinsics.checkNotNullParameter(clickedUrl, "clickedUrl");
        if (!z14) {
            clickedUrl = uri != null ? uri.getValue() : null;
        }
        if (clickedUrl != null) {
            C9039d.m35723c("OneKeySignIn", "loyalty", str, interfaceC77835d, interfaceC37222e1, interfaceC74589u, new Function0() { // from class: nn1.t0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C55580h1.m173350q(function1, function12, clickedUrl);
                }
            });
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m173350q(Function1 function1, Function1 function12, String str) {
        function1.invoke(EnumC57967a.f230514e);
        function12.invoke(str);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m173351r(InterfaceC74589u interfaceC74589u, String str, AbstractC46506w0 abstractC46506w0, Uri uri, Function1 function1) {
        C37256n c37256n = C37256n.f143137a;
        xx1 xx1Var = (xx1) abstractC46506w0.m146515a();
        if (xx1Var == null) {
            xx1Var = xx1.f206411o;
        }
        c37256n.m111428d(interfaceC74589u, new ModulePresentedEvent("loyalty", "earn", null, str, null, xx1Var, 20, null));
        if (uri != null) {
            function1.invoke(EnumC57967a.f230513d);
        } else {
            function1.invoke(EnumC57967a.f230515f);
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m173352s(Modifier modifier, ContextInput contextInput, AbstractC76863d abstractC76863d, Function1 function1, String str, AbstractC46506w0 abstractC46506w0, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m173348o(modifier, contextInput, abstractC76863d, function1, str, abstractC46506w0, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m173353t(AbstractC46506w0 abstractC46506w0, String str, InterfaceC74590v interfaceC74590v, EnumC57967a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        xx1 xx1Var = (xx1) abstractC46506w0.m146515a();
        String strName = xx1Var != null ? xx1Var.name() : null;
        xx1 xx1Var2 = (xx1) abstractC46506w0.m146515a();
        if (xx1Var2 == null) {
            xx1Var2 = xx1.f206411o;
        }
        InterfaceC74590v.a.m234671e(interfaceC74590v, C57968b.m181277b(event, null, str, xx1Var2, 2, null), strName, null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m173354u(@NotNull final LoyaltyEarnCalculationWidgetCTAContent loyaltyEarnCalculationWidgetCTAContent, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(loyaltyEarnCalculationWidgetCTAContent, "loyaltyEarnCalculationWidgetCTAContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-891188929);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyEarnCalculationWidgetCTAContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-891188929, i15, -1, "com.eg.shareduicomponents.checkout.loyalty.LoyaltyModuleBottomSheetContent (LoyaltyModule.kt:446)");
            }
            EgdsHeading egdsHeading = loyaltyEarnCalculationWidgetCTAContent.getTitle().getEgdsHeading();
            EgdsBulletedList egdsBulletedList = loyaltyEarnCalculationWidgetCTAContent.getList().getEgdsBulletedList();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48247R4(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48247R4(interfaceC3048aMo12172C, i16), c18518c.m48247R4(interfaceC3048aMo12172C, i16), 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C62931l.m195906b(C3519q2.m15206a(companion, "BottomSheetHeading"), egdsHeading, null, um0.f202306m, 0, interfaceC3048aMo12172C, 3078, 20);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            C58214b.m182112b(C3519q2.m15206a(companion, "BottomSheetList"), egdsBulletedList, interfaceC3048aMo12172C, 6, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn1.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55580h1.m173355v(loyaltyEarnCalculationWidgetCTAContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m173355v(LoyaltyEarnCalculationWidgetCTAContent loyaltyEarnCalculationWidgetCTAContent, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m173354u(loyaltyEarnCalculationWidgetCTAContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0149  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m173356w(final p539qh.LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails r17, final androidx.compose.p019ui.Modifier r18, final kotlin.jvm.functions.Function1<? super on1.EnumC57967a, kotlin.Unit> r19, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r20, final ke.Uri r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nn1.C55580h1.m173356w(qh.a$i, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, ke.p4, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: x */
    public static final Unit m173357x(Function1 function1, Uri uri) {
        function1.invoke(uri.getValue());
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m173358y(LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails, Modifier modifier, Function1 function1, Function1 function12, Uri uri, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m173356w(loyaltyEarnCalculationDetails, modifier, function1, function12, uri, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m173359z(@org.jetbrains.annotations.NotNull final sh.LoyaltyEarnCalculationWidgetCTA r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super on1.EnumC57967a, kotlin.Unit> r20, boolean r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nn1.C55580h1.m173359z(sh.g, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }
}
