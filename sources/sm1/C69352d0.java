package sm1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import be.CouponRedemptionQuery;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.p063eg.shareduicomponents.checkout.common.composable.C9039d;
import de.AppliedCouponCard;
import de.CouponRedemption;
import de.CouponRedemptionView;
import du3.C23268a;
import ge.EgdsStandardMessagingCard;
import iz2.InterfaceC35841c;
import jm1.C37276t1;
import jm1.EnumC37216d;
import jm1.InterfaceC37222e1;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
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
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.CouponIdentifierInput;
import md0.xx1;
import nm1.C55429b;
import nm1.CouponTrackingData;
import nm1.EnumC55431d;
import rm1.CouponViewState;
import rz2.C66903q;
import sm1.C69352d0;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import um1.C76076d;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import vq1.C78226i;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: CouponModule.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a¡\u0001\u0010\u0016\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\n2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001ac\u0010\"\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\f0\nH\u0003¢\u0006\u0004\b\"\u0010#\u001ac\u0010$\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\f0\nH\u0003¢\u0006\u0004\b$\u0010#\u001aA\u0010&\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020%2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\f0\n2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u001bH\u0003¢\u0006\u0004\b&\u0010'\u001a!\u0010(\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020%2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b(\u0010)\u001a/\u0010,\u001a\u00020\f2\u0006\u0010*\u001a\u00020%2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0\u001b2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b,\u0010-\u001a\u0017\u0010.\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b.\u0010/¨\u00060²\u0006\f\u0010\u001a\u001a\u00020\u00198\nX\u008a\u0084\u0002"}, m122960d2 = {"Luz2/d;", "Lbe/b$c;", "result", "Landroidx/compose/ui/Modifier;", "modifier", "", "sessionId", "sessionToken", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lkotlin/Function1;", "", "", "toggleLoadingSpinnerState", "Lum1/d;", "couponViewModel", "onShowToast", "Liz2/c;", "refreshDataAction", "onSignInLinkClick", "isUserLoggedIn", "isNewInModuleErrorEnabled", "N", "(Luz2/d;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function1;Lum1/d;Lkotlin/jvm/functions/Function1;Liz2/c;Lkotlin/jvm/functions/Function1;ZZLandroidx/compose/runtime/a;III)V", "isCouponApplied", "Lrm1/b;", "viewState", "Lkotlin/Function0;", "onCtaClick", "onRemoveCouponClick", "Lde/f;", "data", "Lnm1/c;", "trackCouponModuleEvent", "g0", "(Landroidx/compose/ui/Modifier;ZLrm1/b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lde/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "F", "Lge/b8;", "J", "(Landroidx/compose/ui/Modifier;Lge/b8;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "D", "(Lge/b8;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "content", "onRemoveCoupon", "B", "(Lge/b8;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "i0", "(Liz2/c;Landroidx/compose/runtime/a;I)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sm1.d0 */
/* loaded from: classes18.dex */
public final class C69352d0 {

    /* compiled from: CouponModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sm1.d0$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f277911d;

        /* renamed from: e */
        public final /* synthetic */ CouponViewState f277912e;

        /* renamed from: f */
        public final /* synthetic */ CouponRedemption f277913f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f277914g;

        public a(boolean z14, CouponViewState couponViewState, CouponRedemption couponRedemption, Function0<Unit> function0) {
            this.f277911d = z14;
            this.f277912e = couponViewState;
            this.f277913f = couponRedemption;
            this.f277914g = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m216649h(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m216650g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            CouponRedemption.CallToAction callToAction;
            InterfaceC3048a interfaceC3048a2;
            AppliedCouponCard.DisplayInfo displayInfo;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1305326978, i14, -1, "com.eg.shareduicomponents.checkout.coupon.presentation.ui.CouponCardView.<anonymous> (CouponModule.kt:366)");
            }
            EgdsStandardMessagingCard egdsStandardMessagingCard = null;
            if (this.f277911d) {
                interfaceC3048a.mo12271u(-1720594757);
                AppliedCouponCard appliedCouponCardState = this.f277912e.getAppliedCouponCardState();
                if (appliedCouponCardState != null && (displayInfo = appliedCouponCardState.getDisplayInfo()) != null) {
                    egdsStandardMessagingCard = displayInfo.getEgdsStandardMessagingCard();
                }
                EgdsStandardMessagingCard egdsStandardMessagingCard2 = egdsStandardMessagingCard;
                if (egdsStandardMessagingCard2 == null) {
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    final Function0<Unit> function0 = this.f277914g;
                    interfaceC3048a.mo12271u(944825976);
                    boolean zMo12268t = interfaceC3048a.mo12268t(function0);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: sm1.c0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C69352d0.a.m216649h(function0);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    interfaceC3048a2 = interfaceC3048a;
                    C69352d0.m216585B(egdsStandardMessagingCard2, (Function0) objMo12199O, null, interfaceC3048a2, 0, 4);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1720270187);
                CouponRedemption couponRedemption = this.f277913f;
                EgdsStandardMessagingCard egdsStandardMessagingCard3 = (couponRedemption == null || (callToAction = couponRedemption.getCallToAction()) == null) ? null : callToAction.getEgdsStandardMessagingCard();
                if (egdsStandardMessagingCard3 != null) {
                    C69352d0.m216587D(egdsStandardMessagingCard3, null, interfaceC3048a, 0, 2);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m216650g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CouponModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.coupon.presentation.ui.CouponModuleKt$CouponModule$2$1", m123675f = "CouponModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sm1.d0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f277915d;

        /* renamed from: e */
        public final /* synthetic */ C76076d f277916e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC76863d<CouponRedemptionQuery.Data> f277917f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C76076d c76076d, AbstractC76863d<CouponRedemptionQuery.Data> abstractC76863d, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f277916e = c76076d;
            this.f277917f = abstractC76863d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f277916e, this.f277917f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f277915d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f277916e.m238168N3(this.f277917f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CouponModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.coupon.presentation.ui.CouponModuleKt$CouponModule$4$1", m123675f = "CouponModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sm1.d0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f277918d;

        /* renamed from: e */
        public final /* synthetic */ C76076d f277919e;

        /* renamed from: f */
        public final /* synthetic */ boolean f277920f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C76076d c76076d, boolean z14, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f277919e = c76076d;
            this.f277920f = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f277919e, this.f277920f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f277918d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f277919e.m238160E3().invoke(Boxing.m123669a(this.f277920f));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"sm1/d0$d", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sm1.d0$d */
    public static final class d implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC4126q f277921a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4139u f277922b;

        public d(AbstractC4126q abstractC4126q, InterfaceC4139u interfaceC4139u) {
            this.f277921a = abstractC4126q;
            this.f277922b = interfaceC4139u;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f277921a.mo18746d(this.f277922b);
        }
    }

    /* compiled from: CouponModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.coupon.presentation.ui.CouponModuleKt$SignalSubscriptions$1$1", m123675f = "CouponModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: sm1.d0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f277923d;

        /* renamed from: e */
        public /* synthetic */ Object f277924e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f277925f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC35841c f277926g;

        /* compiled from: CouponModule.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sm1.d0$e$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f277927a;

            static {
                int[] iArr = new int[EnumC37216d.values().length];
                try {
                    iArr[EnumC37216d.f143024j.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC37216d.f143028n.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f277927a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC77835d interfaceC77835d, InterfaceC35841c interfaceC35841c, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f277925f = interfaceC77835d;
            this.f277926g = interfaceC35841c;
        }

        /* renamed from: n */
        public static final Unit m216652n(InterfaceC35841c interfaceC35841c, C37276t1 c37276t1) {
            int i14 = a.f277927a[c37276t1.getPayload().getSignal().ordinal()];
            if (i14 == 1 || i14 == 2) {
                interfaceC35841c.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f277925f, this.f277926g, continuation);
            eVar.f277924e = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f277923d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f277924e;
            InterfaceC77835d interfaceC77835d = this.f277925f;
            final InterfaceC35841c interfaceC35841c = this.f277926g;
            Function1 function1 = new Function1() { // from class: sm1.e0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C69352d0.e.m216652n(interfaceC35841c, (C37276t1) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C37276t1.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216585B(ge.EgdsStandardMessagingCard r28, final kotlin.jvm.functions.Function0<kotlin.Unit> r29, androidx.compose.p019ui.Modifier r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sm1.C69352d0.m216585B(ge.b8, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m216586C(EgdsStandardMessagingCard egdsStandardMessagingCard, Function0 function0, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216585B(egdsStandardMessagingCard, function0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216587D(final ge.EgdsStandardMessagingCard r26, androidx.compose.p019ui.Modifier r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sm1.C69352d0.m216587D(ge.b8, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: E */
    public static final Unit m216588E(EgdsStandardMessagingCard egdsStandardMessagingCard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216587D(egdsStandardMessagingCard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0117  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216589F(final androidx.compose.p019ui.Modifier r24, final boolean r25, final rm1.CouponViewState r26, final kotlin.jvm.functions.Function0<kotlin.Unit> r27, final kotlin.jvm.functions.Function0<kotlin.Unit> r28, de.CouponRedemption r29, final kotlin.jvm.functions.Function1<? super nm1.CouponTrackingData, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sm1.C69352d0.m216589F(androidx.compose.ui.Modifier, boolean, rm1.b, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, de.f, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: G */
    public static final Unit m216590G(boolean z14, Function1 function1) {
        if (z14) {
            function1.invoke(new CouponTrackingData(EnumC55431d.f219515j, null, 2, null));
        } else {
            function1.invoke(new CouponTrackingData(EnumC55431d.f219509d, null, 2, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m216591H(boolean z14, Function1 function1, Function0 function0) {
        if (!z14) {
            function1.invoke(new CouponTrackingData(EnumC55431d.f219511f, null, 2, null));
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m216592I(Modifier modifier, boolean z14, CouponViewState couponViewState, Function0 function0, Function0 function02, CouponRedemption couponRedemption, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216589F(modifier, z14, couponViewState, function0, function02, couponRedemption, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m216593J(final Modifier modifier, final EgdsStandardMessagingCard egdsStandardMessagingCard, final Function1<? super CouponTrackingData, Unit> function1, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String string;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1897329181);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(egdsStandardMessagingCard) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1897329181, i15, -1, "com.eg.shareduicomponents.checkout.coupon.presentation.ui.CouponLinkView (CouponModule.kt:388)");
            }
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "CouponLinkView");
            interfaceC3048aMo12172C.mo12271u(214564721);
            int i16 = i15 & 896;
            boolean z14 = i16 == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: sm1.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69352d0.m216594K(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(modifierM15206a, "coupon_module", false, true, (Function0) objMo12199O, 2, null);
            String heading = egdsStandardMessagingCard.getHeading();
            if (heading == null || (string = heading.toString()) == null) {
                string = "";
            }
            AbstractC72106j.c cVar = new AbstractC72106j.c(string, EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
            interfaceC3048aMo12172C.mo12271u(214575453);
            boolean z15 = (i16 == 256) | ((i15 & 7168) == 2048);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: sm1.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69352d0.m216595L(function1, function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifierM245677h, (Function0) objMo12199O2, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sm1.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69352d0.m216596M(modifier, egdsStandardMessagingCard, function1, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m216594K(Function1 function1) {
        function1.invoke(new CouponTrackingData(EnumC55431d.f219509d, null, 2, null));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m216595L(Function1 function1, Function0 function0) {
        function1.invoke(new CouponTrackingData(EnumC55431d.f219511f, null, 2, null));
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m216596M(Modifier modifier, EgdsStandardMessagingCard egdsStandardMessagingCard, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m216593J(modifier, egdsStandardMessagingCard, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:310:? A[RETURN, SYNTHETIC] */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216597N(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<be.CouponRedemptionQuery.Data> r42, androidx.compose.p019ui.Modifier r43, @org.jetbrains.annotations.NotNull final java.lang.String r44, @org.jetbrains.annotations.NotNull final java.lang.String r45, @org.jetbrains.annotations.NotNull final md0.xx1 r46, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r47, um1.C76076d r48, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r49, iz2.InterfaceC35841c r50, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r51, final boolean r52, final boolean r53, androidx.compose.runtime.InterfaceC3048a r54, final int r55, final int r56, final int r57) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1797
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sm1.C69352d0.m216597N(uz2.d, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, md0.xx1, kotlin.jvm.functions.Function1, um1.d, kotlin.jvm.functions.Function1, iz2.c, kotlin.jvm.functions.Function1, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: O */
    public static final Unit m216598O(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m216599P(C76076d c76076d) {
        c76076d.m238183z3();
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final CouponViewState m216600Q(InterfaceC53426d3<CouponViewState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: R */
    public static final InterfaceC53418c0 m216601R(InterfaceC4149x interfaceC4149x, final C76076d c76076d, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        AbstractC4126q lifecycle = interfaceC4149x.getLifecycle();
        InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: sm1.x
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x2, AbstractC4126q.a aVar) {
                C69352d0.m216602S(c76076d, interfaceC4149x2, aVar);
            }
        };
        lifecycle.mo18743a(interfaceC4139u);
        return new d(lifecycle, interfaceC4139u);
    }

    /* renamed from: S */
    public static final void m216602S(C76076d c76076d, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == AbstractC4126q.a.ON_RESUME) {
            c76076d.m238167M3();
        }
    }

    /* renamed from: T */
    public static final Unit m216603T(xx1 xx1Var, String str, InterfaceC74590v interfaceC74590v, CouponTrackingData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC74590v.a.m234671e(interfaceC74590v, C55429b.m172629a(it, str, xx1Var), xx1Var.name(), null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m216604U(Function1 function1, C76076d c76076d, CouponRedemptionView.Coupon it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new CouponTrackingData(EnumC55431d.f219514i, null, 2, null));
        c76076d.m238181c4(it);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m216605V(Function1 function1, C76076d c76076d, String str) {
        function1.invoke(new CouponTrackingData(EnumC55431d.f219512g, null, 2, null));
        c76076d.m238172R3(str);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m216606W(final String str, InterfaceC77835d interfaceC77835d, InterfaceC37222e1 interfaceC37222e1, final InterfaceC74589u interfaceC74589u, final Function1 function1, final C76076d c76076d, final String str2, final Function1 function12, final xx1 xx1Var, final CouponIdentifierInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C9039d.m35723c("ApplyCoupon", "coupon_module", str, interfaceC77835d, interfaceC37222e1, interfaceC74589u, new Function0() { // from class: sm1.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C69352d0.m216607X(function1, c76076d, it, str, str2, function12, interfaceC74589u, xx1Var);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m216607X(Function1 function1, C76076d c76076d, CouponIdentifierInput couponIdentifierInput, String str, String str2, Function1 function12, InterfaceC74589u interfaceC74589u, xx1 xx1Var) {
        function1.invoke(new CouponTrackingData(EnumC55431d.f219513h, null, 2, null));
        c76076d.m238171Q3(couponIdentifierInput, str, str2, function12, interfaceC74589u, xx1Var);
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m216608Y(String str, InterfaceC77835d interfaceC77835d, InterfaceC37222e1 interfaceC37222e1, InterfaceC74589u interfaceC74589u, final C76076d c76076d, final Function1 function1, final String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C9039d.m35723c("CouponSignIn", "coupon_module", str, interfaceC77835d, interfaceC37222e1, interfaceC74589u, new Function0() { // from class: sm1.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C69352d0.m216609Z(c76076d, function1, it);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m216609Z(C76076d c76076d, Function1 function1, String str) {
        c76076d.m238180Z3();
        function1.invoke(str);
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m216611a0(final String str, InterfaceC77835d interfaceC77835d, InterfaceC37222e1 interfaceC37222e1, final InterfaceC74589u interfaceC74589u, final Function1 function1, final Function1 function12, final C76076d c76076d, final String str2, final xx1 xx1Var, final Function1 function13) {
        C9039d.m35723c("RemoveCoupon", "coupon_module", str, interfaceC77835d, interfaceC37222e1, interfaceC74589u, new Function0() { // from class: sm1.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C69352d0.m216613b0(function1, function12, c76076d, str, str2, interfaceC74589u, xx1Var, function13);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m216613b0(Function1 function1, Function1 function12, C76076d c76076d, String str, String str2, InterfaceC74589u interfaceC74589u, xx1 xx1Var, Function1 function13) {
        function1.invoke(new CouponTrackingData(EnumC55431d.f219516k, null, 2, null));
        function12.invoke(Boolean.TRUE);
        c76076d.m238175U3(str, str2, function12, interfaceC74589u, xx1Var, function13);
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m216615c0(AbstractC76863d abstractC76863d, Modifier modifier, String str, String str2, xx1 xx1Var, Function1 function1, C76076d c76076d, Function1 function12, InterfaceC35841c interfaceC35841c, Function1 function13, boolean z14, boolean z15, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m216597N(abstractC76863d, modifier, str, str2, xx1Var, function1, c76076d, function12, interfaceC35841c, function13, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m216617d0(C76076d c76076d) {
        c76076d.m238166L3();
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m216619e0(C76076d c76076d) {
        c76076d.m238179Y3();
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m216621f0(C76076d c76076d) {
        c76076d.m238157A3();
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e3  */
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216623g0(final androidx.compose.p019ui.Modifier r14, final boolean r15, final rm1.CouponViewState r16, final kotlin.jvm.functions.Function0<kotlin.Unit> r17, final kotlin.jvm.functions.Function0<kotlin.Unit> r18, de.CouponRedemption r19, final kotlin.jvm.functions.Function1<? super nm1.CouponTrackingData, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sm1.C69352d0.m216623g0(androidx.compose.ui.Modifier, boolean, rm1.b, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, de.f, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h0 */
    public static final Unit m216625h0(Modifier modifier, boolean z14, CouponViewState couponViewState, Function0 function0, Function0 function02, CouponRedemption couponRedemption, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216623g0(modifier, z14, couponViewState, function0, function02, couponRedemption, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final void m216627i0(final InterfaceC35841c interfaceC35841c, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1800394673);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interfaceC35841c) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1800394673, i15, -1, "com.eg.shareduicomponents.checkout.coupon.presentation.ui.SignalSubscriptions (CouponModule.kt:503)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1830373079);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(interfaceC35841c);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new e(interfaceC77835d, interfaceC35841c, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sm1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69352d0.m216629j0(interfaceC35841c, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j0 */
    public static final Unit m216629j0(InterfaceC35841c interfaceC35841c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m216627i0(interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
