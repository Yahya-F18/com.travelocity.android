package kp1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2839y0;
import androidx.compose.material.C2844z0;
import androidx.compose.material.EnumC2708a1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import du3.C23268a;
import ge.EgdsHeading;
import ge.EgdsStandardMessagingCard;
import hp1.EnumC32697b;
import hp1.EnumC32698c;
import hp1.EnumC32703h;
import hp1.SmartFormTrackingData;
import java.util.List;
import java.util.Map;
import jm1.C37254m1;
import jm1.ValidationError;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C90423g0;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kp1.C41426f;
import md0.um0;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p268gk.SmartFormCard;
import p275h1.AbstractC31158c;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import pc3.EnumC59867a;
import qq1.C62931l;
import qr1.C62963h;
import rz2.C66903q;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.AbstractC74583o;
import uo1.C76115c;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: SmartFormCardSectionElement.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B³\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012$\u0010\t\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005\u0012\u0004\u0012\u00020\b0\u0004\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u00050\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\f\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0007H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010#R2\u0010\t\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005\u0012\u0004\u0012\u00020\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010$R,\u0010\u000b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u00050\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010$R\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010$R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00100R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00100R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, m122960d2 = {"Lkp1/f;", "Lkp1/c0;", "Lgk/c;", "data", "Lkotlin/Function1;", "", "", "", "", "onMultipleValuesChange", "Law3/s0;", "inputValueFlow", "Lkotlin/Function0;", "onUserInteraction", "Lhp1/g;", "trackFormEvent", "sessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "onShowToast", "", "isCollapsibleModule", "isPositiveValidationEnabled", "isMultiRoomBookingEnabled", "<init>", "(Lgk/c;Lkotlin/jvm/functions/Function1;Law3/s0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function1;ZZZ)V", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Ljm1/b2;", "validate", "()Ljava/util/List;", "b", "()V", "Lgk/c;", "Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Law3/s0;", "d", "Lkotlin/jvm/functions/Function0;", "e", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "g", "Lmd0/xx1;", "h", "i", "Z", "j", "k", "Lge/b8;", "l", "Lge/b8;", "card", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kp1.f */
/* loaded from: classes18.dex */
public final class C41426f implements InterfaceC41421c0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SmartFormCard data;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<Map<String, ? extends List<String>>, Unit> onMultipleValuesChange;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Map<String, List<String>>> inputValueFlow;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onUserInteraction;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<SmartFormTrackingData, Unit> trackFormEvent;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String sessionId;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final xx1 lineOfBusiness;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> onShowToast;

    /* renamed from: i, reason: from kotlin metadata */
    public final boolean isCollapsibleModule;

    /* renamed from: j, reason: from kotlin metadata */
    public final boolean isPositiveValidationEnabled;

    /* renamed from: k, reason: from kotlin metadata */
    public final boolean isMultiRoomBookingEnabled;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final EgdsStandardMessagingCard card;

    /* compiled from: SmartFormCardSectionElement.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormCardSectionElement$Content$1$1", m123675f = "SmartFormCardSectionElement.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: kp1.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f164635d;

        /* renamed from: e */
        public /* synthetic */ Object f164636e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f164637f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f164638g;

        /* renamed from: h */
        public final /* synthetic */ C41426f f164639h;

        /* renamed from: i */
        public final /* synthetic */ C2844z0 f164640i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, C41426f c41426f, C2844z0 c2844z0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f164637f = interfaceC77835d;
            this.f164638g = interfaceC84103o0;
            this.f164639h = c41426f;
            this.f164640i = c2844z0;
        }

        /* renamed from: n */
        public static final Unit m130603n(InterfaceC84103o0 interfaceC84103o0, C41426f c41426f, C2844z0 c2844z0, C37254m1 c37254m1) {
            C41426f.m130599k(interfaceC84103o0, c41426f, c2844z0);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f164637f, this.f164638g, this.f164639h, this.f164640i, continuation);
            aVar.f164636e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f164635d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f164636e;
            InterfaceC77835d interfaceC77835d = this.f164637f;
            final InterfaceC84103o0 interfaceC84103o02 = this.f164638g;
            final C41426f c41426f = this.f164639h;
            final C2844z0 c2844z0 = this.f164640i;
            Function1 function1 = new Function1() { // from class: kp1.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C41426f.a.m130603n(interfaceC84103o02, c41426f, c2844z0, (C37254m1) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C37254m1.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SmartFormCardSectionElement.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kp1.f$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f164641d;

        /* renamed from: e */
        public final /* synthetic */ C41426f f164642e;

        public b(Modifier modifier, C41426f c41426f) {
            this.f164641d = modifier;
            this.f164642e = c41426f;
        }

        /* renamed from: h */
        public static final Unit m130605h(InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m130606g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(it) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-392666059, i15, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormCardSectionElement.Content.<anonymous> (SmartFormCardSectionElement.kt:125)");
            }
            Modifier modifierM7347j = C1998d1.m7347j(C2043r1.m7573h(this.f164641d, 0.0f, 1, null), it);
            C2008g.f fVarM7424e = C2008g.f10113a.m7424e();
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier modifier = this.f164641d;
            C41426f c41426f = this.f164642e;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, cVarM12806i, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C62931l.m195906b(InterfaceC2035o1.m7538e(C2038p1.f10238a, C3519q2.m15206a(modifier, "SmartFormCardTitle"), 1.0f, false, 2, null), new EgdsHeading(c41426f.card.getMessage(), null), null, um0.f202306m, 0, interfaceC3048a, 3072, 20);
            EgdsStandardMessagingCard.RightIcon rightIcon = c41426f.card.getRightIcon();
            Icon icon = rightIcon != null ? rightIcon.getIcon() : null;
            interfaceC3048a.mo12271u(226850455);
            if (icon != null) {
                Integer numM195972m = C62963h.m195972m(icon.getId(), "icon__", interfaceC3048a, 48, 0);
                interfaceC3048a.mo12271u(226854732);
                AbstractC31158c abstractC31158cM223049c = numM195972m != null ? C71326e.m223049c(numM195972m.intValue(), interfaceC3048a, 0) : null;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(226852686);
                if (abstractC31158cM223049c == null) {
                    abstractC31158cM223049c = C18522g.f60324a.m48536E(interfaceC3048a, C18522g.f60325b);
                }
                AbstractC31158c abstractC31158c = abstractC31158cM223049c;
                interfaceC3048a.mo12262r();
                EnumC59867a enumC59867a = EnumC59867a.f237977h;
                Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(modifier, "SmartFormCardIcon"), C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
                interfaceC3048a.mo12271u(2047294177);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: kp1.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C41426f.b.m130605h((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C18470y.m46501b(abstractC31158c, enumC59867a, C77028m.m241495c(modifierM7352o, (Function1) objMo12199O), null, null, interfaceC3048a, 48, 24);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m130606g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SmartFormCardSectionElement.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormCardSectionElement$Content$onDismissClick$1$1$1", m123675f = "SmartFormCardSectionElement.kt", m123676l = {163}, m123677m = "invokeSuspend")
    /* renamed from: kp1.f$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f164643d;

        /* renamed from: e */
        public final /* synthetic */ C2844z0 f164644e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2844z0 c2844z0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f164644e = c2844z0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f164644e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f164643d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2844z0 c2844z0 = this.f164644e;
                this.f164643d = 1;
                if (c2844z0.m11371b(this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SmartFormCardSectionElement.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormCardSectionElement$Content$smartFormCardOnClickAction$1", m123675f = "SmartFormCardSectionElement.kt", m123676l = {86}, m123677m = "invokeSuspend")
    /* renamed from: kp1.f$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f164645d;

        /* renamed from: e */
        public final /* synthetic */ C2844z0 f164646e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C2844z0 c2844z0, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f164646e = c2844z0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f164646e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f164645d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2844z0 c2844z0 = this.f164646e;
                this.f164645d = 1;
                if (c2844z0.m11376g(this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C41426f(@NotNull SmartFormCard data, @NotNull Function1<? super Map<String, ? extends List<String>>, Unit> onMultipleValuesChange, @NotNull InterfaceC5625s0<? extends Map<String, ? extends List<String>>> inputValueFlow, @NotNull Function0<Unit> onUserInteraction, @NotNull Function1<? super SmartFormTrackingData, Unit> trackFormEvent, @NotNull String sessionId, @NotNull xx1 lineOfBusiness, @NotNull Function1<? super String, Unit> onShowToast, boolean z14, boolean z15, boolean z16) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onMultipleValuesChange, "onMultipleValuesChange");
        Intrinsics.checkNotNullParameter(inputValueFlow, "inputValueFlow");
        Intrinsics.checkNotNullParameter(onUserInteraction, "onUserInteraction");
        Intrinsics.checkNotNullParameter(trackFormEvent, "trackFormEvent");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(onShowToast, "onShowToast");
        this.data = data;
        this.onMultipleValuesChange = onMultipleValuesChange;
        this.inputValueFlow = inputValueFlow;
        this.onUserInteraction = onUserInteraction;
        this.trackFormEvent = trackFormEvent;
        this.sessionId = sessionId;
        this.lineOfBusiness = lineOfBusiness;
        this.onShowToast = onShowToast;
        this.isCollapsibleModule = z14;
        this.isPositiveValidationEnabled = z15;
        this.isMultiRoomBookingEnabled = z16;
        this.card = data.getCard().getEgdsStandardMessagingCard();
    }

    /* renamed from: g */
    public static final boolean m130595g(C41426f c41426f, EnumC2708a1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it != EnumC2708a1.Closed) {
            return true;
        }
        c41426f.trackFormEvent.invoke(new SmartFormTrackingData(EnumC32703h.f122977h, null, EnumC32697b.f122942g, null, EnumC32698c.f122948f.getValue(), null, null, null, null, null, 1002, null));
        return true;
    }

    /* renamed from: h */
    public static final Unit m130596h(InterfaceC84103o0 interfaceC84103o0, C41426f c41426f, C2844z0 c2844z0) {
        m130599k(interfaceC84103o0, c41426f, c2844z0);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m130597i(InterfaceC84103o0 interfaceC84103o0, C41426f c41426f, C2844z0 c2844z0) {
        m130599k(interfaceC84103o0, c41426f, c2844z0);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m130598j(InterfaceC84103o0 interfaceC84103o0, C41426f c41426f, C2844z0 c2844z0, boolean z14, EnumC32697b componentElementText) {
        Intrinsics.checkNotNullParameter(componentElementText, "componentElementText");
        if (!z14) {
            C84086k.m264625d(interfaceC84103o0, null, null, new c(c2844z0, null), 3, null);
        }
        if (componentElementText != EnumC32697b.f122943h) {
            c41426f.trackFormEvent.invoke(new SmartFormTrackingData(EnumC32703h.f122977h, null, componentElementText, null, EnumC32698c.f122948f.getValue(), null, null, null, null, null, 1002, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m130599k(InterfaceC84103o0 interfaceC84103o0, C41426f c41426f, C2844z0 c2844z0) {
        C84086k.m264625d(interfaceC84103o0, null, null, new d(c2844z0, null), 3, null);
        c41426f.onUserInteraction.invoke();
        c41426f.trackFormEvent.invoke(new SmartFormTrackingData(EnumC32703h.f122976g, null, null, null, EnumC32698c.f122949g.getValue(), null, null, null, null, null, 1006, null));
    }

    @Override // kp1.InterfaceC41421c0, ip1.InterfaceC35293a
    /* renamed from: a */
    public void mo105511a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        final InterfaceC84103o0 interfaceC84103o0;
        final C41426f c41426f;
        final C2844z0 c2844z0;
        C2844z0 c2844z02;
        Map map;
        final InterfaceC84103o0 interfaceC84103o02;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(818333423);
        if (C3049b.m12463J()) {
            C3049b.m12472S(818333423, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormCardSectionElement.Content (SmartFormCardSectionElement.kt:64)");
        }
        Map map2 = (Map) C77246a.m242495c(this.inputValueFlow, null, null, null, interfaceC3048a, 0, 7).getValue();
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
            interfaceC3048a.mo12187I(c53498u);
            objMo12199O = c53498u;
        }
        InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
        InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        boolean zM238280f = C76115c.m238280f((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M()));
        EnumC2708a1 enumC2708a1 = EnumC2708a1.Closed;
        interfaceC3048a.mo12271u(-1511516421);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function1() { // from class: kp1.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C41426f.m130595g(this.f164585d, (EnumC2708a1) obj));
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C2844z0 c2844z0M11348j = C2839y0.m11348j(enumC2708a1, (Function1) objMo12199O2, interfaceC3048a, 6, 0);
        Unit unit = Unit.f159932a;
        interfaceC3048a.mo12271u(-1511487207);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(interfaceC77835d) | interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12268t(c2844z0M11348j) | interfaceC3048a.mo12203Q(this);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
            Object aVar = new a(interfaceC77835d, coroutineScope, this, c2844z0M11348j, null);
            interfaceC84103o0 = coroutineScope;
            c41426f = this;
            c2844z0 = c2844z0M11348j;
            interfaceC3048a.mo12187I(aVar);
            objMo12199O3 = aVar;
        } else {
            interfaceC84103o0 = coroutineScope;
            c41426f = this;
            c2844z0 = c2844z0M11348j;
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048a, 6);
        if (c41426f.isCollapsibleModule) {
            interfaceC3048a.mo12271u(388759018);
            AbstractC72106j.c cVar = new AbstractC72106j.c(c41426f.card.getMessage(), EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "SmartFormSpecialRequestsLink");
            interfaceC3048a.mo12271u(-1511473786);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(interfaceC84103o0) | interfaceC3048a.mo12268t(c2844z0) | interfaceC3048a.mo12203Q(c41426f);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: kp1.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41426f.m130596h(interfaceC84103o0, c41426f, c2844z0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O4, false, interfaceC3048a, AbstractC72106j.c.f289105k | 48, 8);
            interfaceC3048a.mo12262r();
            c2844z02 = c2844z0;
            map = map2;
            interfaceC84103o02 = interfaceC84103o0;
        } else if (zM238280f) {
            c2844z02 = c2844z0;
            map = map2;
            interfaceC84103o02 = interfaceC84103o0;
            interfaceC3048a.mo12271u(390852448);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(389211060);
            Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "SmartFormCardSection");
            interfaceC3048a.mo12271u(-1511460090);
            boolean zMo12203Q4 = interfaceC3048a.mo12203Q(interfaceC84103o0) | interfaceC3048a.mo12268t(c2844z0) | interfaceC3048a.mo12203Q(c41426f);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12203Q4 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: kp1.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41426f.m130597i(interfaceC84103o0, c41426f, c2844z0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            map = map2;
            c2844z02 = c2844z0;
            interfaceC84103o02 = interfaceC84103o0;
            C18436j.m46020j(true, modifierM15206a2, (Function0) objMo12199O5, null, null, false, false, false, null, null, C76975c.m241308e(-392666059, true, new b(modifier, c41426f), interfaceC3048a, 54), interfaceC3048a, 54, 6, 1016);
            interfaceC3048a.mo12262r();
        }
        interfaceC3048a.mo12271u(-1511408511);
        final C2844z0 c2844z03 = c2844z02;
        boolean zMo12203Q5 = interfaceC3048a.mo12203Q(interfaceC84103o02) | interfaceC3048a.mo12268t(c2844z03) | interfaceC3048a.mo12203Q(this);
        Object objMo12199O6 = interfaceC3048a.mo12199O();
        if (zMo12203Q5 || objMo12199O6 == companion.m12453a()) {
            objMo12199O6 = new Function2() { // from class: kp1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41426f.m130598j(interfaceC84103o02, this, c2844z03, ((Boolean) obj).booleanValue(), (EnumC32697b) obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O6);
        }
        Function2 function2 = (Function2) objMo12199O6;
        interfaceC3048a.mo12262r();
        if (c2844z03.m11375f()) {
            Map map3 = map;
            C41465y0.m130691s(this.data.getClickAction().getClickAction().getSmartFormOpenSheetAction(), map3, this.onMultipleValuesChange, function2, this.onUserInteraction, this.trackFormEvent, null, this.sessionId, this.lineOfBusiness, c2844z03, this.onShowToast, this.isPositiveValidationEnabled, this.isMultiRoomBookingEnabled, interfaceC3048a, 0, 0, 64);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // kp1.InterfaceC41421c0
    @NotNull
    public List<ValidationError> validate() {
        return C41063f.m123527n();
    }

    @Override // kp1.InterfaceC41421c0
    /* renamed from: b */
    public void mo105515b() {
    }
}
