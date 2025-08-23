package pn1;

import ad3.EGDSRadioButtonAttributes;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.androidcommon.checkout.CheckoutTrackingEventKt;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.location.GeofenceStatusCodes;
import com.p063eg.shareduicomponents.checkout.C9031R;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import com.p063eg.shareduicomponents.checkout.common.composable.C9054q;
import db3.EGDSColorTheme;
import ge.EgdsHeading;
import ge.EgdsRadioButton;
import ge.EgdsRadioGroup;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.List;
import jm1.C37236i;
import jm1.C37256n;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.af2;
import md0.lp0;
import md0.sf2;
import md0.um0;
import md0.wq0;
import md0.xx1;
import md3.AbstractC52073a;
import nn1.C55625w1;
import nn1.LoyaltySYWError;
import nn1.LoyaltySaveYourWayUIState;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import on1.EnumC57967a;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p539qh.LoyaltyEarnCalculationDetailsQuery;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import p740xh.MessageModuleData;
import p813zj.LoyaltyDialogWithTrigger;
import pc3.EnumC59867a;
import pn1.C60626r;
import qq1.C62931l;
import qr1.C62963h;
import s72.C68039o;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import sh.LoyaltySaveYourWayBannerCard;
import tz2.InterfaceC74589u;
import vn1.C78091h0;
import vq1.C78233p;
import yp1.LoyaltyDialogWithTriggerTrackingInfo;
import zp1.C88137h0;

/* compiled from: LoyaltySaveYourWayComposable.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\u001ae\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a1\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a]\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001aa\u0010%\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0019\u001a\u00020\u000bH\u0007¢\u0006\u0004\b%\u0010&\u001a+\u0010'\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010!H\u0003¢\u0006\u0004\b'\u0010(\u001aU\u0010+\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0019\u001a\u00020\u000bH\u0003¢\u0006\u0004\b+\u0010,\u001aM\u0010-\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0019\u001a\u00020\u000bH\u0003¢\u0006\u0004\b-\u0010.\u001ai\u00105\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010)2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\b0/2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0019\u001a\u00020\u000bH\u0003¢\u0006\u0004\b5\u00106\u001a\u0017\u00107\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b7\u00108\u001a+\u0010;\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u00109\u001a\u0004\u0018\u00010\b2\b\u0010:\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b;\u0010<¨\u0006?²\u0006\u000e\u0010\u0018\u001a\u0004\u0018\u00010\u00178\nX\u008a\u0084\u0002²\u0006\u000e\u0010>\u001a\u00020=8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lqh/a$i;", "loyaltyEarnCalculationDetails", "Landroidx/compose/ui/Modifier;", "modifier", "Lnn1/w1;", "loyaltySYWViewModel", "Lmd0/u40;", "context", "", "checkoutSessionId", "Lma/w0;", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lkotlin/Function1;", "Lon1/a;", "", "saveYourWayTracking", "Ltz2/u;", "telemetryProvider", Defaults.ABLY_VERSION_PARAM, "(Lqh/a$i;Landroidx/compose/ui/Modifier;Lnn1/w1;Lmd0/u40;Ljava/lang/String;Lma/w0;Lkotlin/jvm/functions/Function1;Ltz2/u;Landroidx/compose/runtime/a;I)V", "z", "(Lqh/a$i;Landroidx/compose/runtime/a;I)V", "Lnn1/k1;", "oneKeyLoyaltySaveYourWayStateResponse", "lineOfBusinessDomain", "q", "(Lnn1/k1;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmd0/xx1;Landroidx/compose/runtime/a;I)V", "loyaltyEarnCalculationDetail", "P", "(Landroidx/compose/ui/Modifier;Lqh/a$i;Lnn1/w1;Lmd0/u40;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lmd0/xx1;Ltz2/u;Landroidx/compose/runtime/a;I)V", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "sywIcon", "Lsh/u;", "loyaltySaveYourWayBannerCard", "Lzj/e2;", "loyaltyDialogWithTrigger", "u", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Lsh/u;Lzj/e2;Lnn1/w1;Lmd0/u40;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lmd0/xx1;Landroidx/compose/runtime/a;I)V", "N", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/ui/Modifier;Lsh/u;Landroidx/compose/runtime/a;I)V", "Lsh/u$c;", "egdsRadioGroup", "L", "(Lsh/u$c;Landroidx/compose/ui/Modifier;Lnn1/w1;Lmd0/u40;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lmd0/xx1;Landroidx/compose/runtime/a;I)V", "I", "(Lsh/u$c;Lnn1/w1;Lmd0/u40;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lmd0/xx1;Landroidx/compose/runtime/a;I)V", "", "Lad3/a;", "optionList", "valuesList", "", "saveYourWayRadioButtonTracking", "B", "(Lsh/u$c;Ljava/util/List;Lnn1/w1;Lmd0/u40;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lmd0/xx1;Landroidx/compose/runtime/a;I)V", "S", "(Lnn1/w1;Landroidx/compose/runtime/a;I)V", "iconResource", MJExtensionShareKt.SHARE_TRIP_ICON_DESCRIPTION, "s", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pn1.r */
/* loaded from: classes18.dex */
public final class C60626r {

    /* compiled from: LoyaltySaveYourWayComposable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pn1.r$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f241007d;

        /* renamed from: e */
        public final /* synthetic */ String f241008e;

        /* renamed from: f */
        public final /* synthetic */ Integer f241009f;

        public a(String str, String str2, Integer num) {
            this.f241007d = str;
            this.f241008e = str2;
            this.f241009f = num;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m189305h(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241448d());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m189306g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1494644008, i14, -1, "com.eg.shareduicomponents.checkout.loyalty.composables.LoyaltySYWIcon.<anonymous>.<anonymous> (LoyaltySaveYourWayComposable.kt:500)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), this.f241007d);
            interfaceC3048a.mo12271u(-658348221);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pn1.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60626r.a.m189305h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            EnumC59867a enumC59867a = EnumC59867a.f237976g;
            String str = this.f241008e;
            if (str == null) {
                str = "";
            }
            C18470y.m46500a(this.f241009f.intValue(), enumC59867a, modifierM241498f, str, null, interfaceC3048a, 48, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m189306g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltySaveYourWayComposable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pn1.r$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails f241010d;

        public b(LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails) {
            this.f241010d = loyaltyEarnCalculationDetails;
        }

        /* renamed from: i */
        public static final Unit m189309i(EnumC57967a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m189310k(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m189311h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1381483981, i14, -1, "com.eg.shareduicomponents.checkout.loyalty.composables.LoyaltySaveYourWayEarnBanner.<anonymous> (LoyaltySaveYourWayComposable.kt:126)");
            }
            LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails = this.f241010d;
            interfaceC3048a.mo12271u(847124310);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: pn1.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60626r.b.m189309i((EnumC57967a) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(847124438);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: pn1.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60626r.b.m189310k((String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C9054q.m35764j(loyaltyEarnCalculationDetails, function1, (Function1) objMo12199O2, false, interfaceC3048a, 432, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m189311h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltySaveYourWayComposable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pn1.r$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails f241011d;

        /* renamed from: e */
        public final /* synthetic */ Icon f241012e;

        /* renamed from: f */
        public final /* synthetic */ LoyaltyDialogWithTrigger f241013f;

        /* renamed from: g */
        public final /* synthetic */ C55625w1 f241014g;

        /* renamed from: h */
        public final /* synthetic */ ContextInput f241015h;

        /* renamed from: i */
        public final /* synthetic */ String f241016i;

        /* renamed from: j */
        public final /* synthetic */ Function1<EnumC57967a, Unit> f241017j;

        /* renamed from: k */
        public final /* synthetic */ xx1 f241018k;

        /* JADX WARN: Multi-variable type inference failed */
        public c(LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails, Icon icon, LoyaltyDialogWithTrigger loyaltyDialogWithTrigger, C55625w1 c55625w1, ContextInput contextInput, String str, Function1<? super EnumC57967a, Unit> function1, xx1 xx1Var) {
            this.f241011d = loyaltyEarnCalculationDetails;
            this.f241012e = icon;
            this.f241013f = loyaltyDialogWithTrigger;
            this.f241014g = c55625w1;
            this.f241015h = contextInput;
            this.f241016i = str;
            this.f241017j = function1;
            this.f241018k = xx1Var;
        }

        /* renamed from: a */
        public final void m189312a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            LoyaltyEarnCalculationDetailsQuery.SaveYourWayBannerCard saveYourWayBannerCard;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1923434390, i14, -1, "com.eg.shareduicomponents.checkout.loyalty.composables.SaveYourWayModule.<anonymous> (LoyaltySaveYourWayComposable.kt:208)");
            }
            LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails = this.f241011d;
            Icon icon = this.f241012e;
            LoyaltyDialogWithTrigger loyaltyDialogWithTrigger = this.f241013f;
            C55625w1 c55625w1 = this.f241014g;
            ContextInput contextInput = this.f241015h;
            String str = this.f241016i;
            Function1<EnumC57967a, Unit> function1 = this.f241017j;
            xx1 xx1Var = this.f241018k;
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
            interfaceC3048a.mo12271u(-382010915);
            if (loyaltyEarnCalculationDetails != null) {
                C60626r.m189303z(loyaltyEarnCalculationDetails, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            LoyaltySaveYourWayBannerCard loyaltySaveYourWayBannerCard = (loyaltyEarnCalculationDetails == null || (saveYourWayBannerCard = loyaltyEarnCalculationDetails.getSaveYourWayBannerCard()) == null) ? null : saveYourWayBannerCard.getLoyaltySaveYourWayBannerCard();
            interfaceC3048a.mo12271u(-382004942);
            if (loyaltySaveYourWayBannerCard != null) {
                C60626r.m189298u(icon, loyaltySaveYourWayBannerCard, loyaltyDialogWithTrigger, c55625w1, contextInput, str, function1, xx1Var, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m189312a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m189257A(LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189303z(loyaltyEarnCalculationDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02ec  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m189258B(final sh.LoyaltySaveYourWayBannerCard.EgdsRadioGroup r32, final java.util.List<ad3.EGDSRadioButtonAttributes> r33, final nn1.C55625w1 r34, final md0.ContextInput r35, final java.lang.String r36, final java.util.List<java.lang.String> r37, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r38, final md0.xx1 r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41) {
        /*
            Method dump skipped, instructions count: 782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pn1.C60626r.m189258B(sh.u$c, java.util.List, nn1.w1, md0.u40, java.lang.String, java.util.List, kotlin.jvm.functions.Function1, md0.xx1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: C */
    public static final int m189259C(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: D */
    public static final void m189260D(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: E */
    public static final Unit m189261E(Ref.IntRef intRef, InterfaceC53449i1 interfaceC53449i1) {
        m189260D(interfaceC53449i1, intRef.f160326d);
        intRef.f160326d = m189259C(interfaceC53449i1);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m189262F(int i14, Ref.IntRef intRef, C55625w1 c55625w1, InterfaceC53449i1 interfaceC53449i1) {
        m189260D(interfaceC53449i1, i14);
        intRef.f160326d = i14;
        c55625w1.m173522u3(null);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m189263G(C55625w1 c55625w1, int i14) {
        c55625w1.m173519C3(new LoyaltySaveYourWayUIState(Boolean.TRUE, Integer.valueOf(i14)));
        c55625w1.m173522u3(null);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m189264H(LoyaltySaveYourWayBannerCard.EgdsRadioGroup egdsRadioGroup, List list, C55625w1 c55625w1, ContextInput contextInput, String str, List list2, Function1 function1, xx1 xx1Var, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189258B(egdsRadioGroup, list, c55625w1, contextInput, str, list2, function1, xx1Var, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m189265I(final LoyaltySaveYourWayBannerCard.EgdsRadioGroup egdsRadioGroup, final C55625w1 c55625w1, final ContextInput contextInput, final String str, final Function1<? super EnumC57967a, Unit> function1, final xx1 xx1Var, InterfaceC3048a interfaceC3048a, final int i14) {
        C55625w1 c55625w12;
        ContextInput contextInput2;
        String str2;
        xx1 xx1Var2;
        EgdsRadioGroup egdsRadioGroup2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1372030996);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(egdsRadioGroup) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            c55625w12 = c55625w1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(c55625w12) ? 32 : 16;
        } else {
            c55625w12 = c55625w1;
        }
        if ((i14 & 384) == 0) {
            contextInput2 = contextInput;
            i15 |= interfaceC3048aMo12172C.mo12203Q(contextInput2) ? 256 : 128;
        } else {
            contextInput2 = contextInput;
        }
        if ((i14 & 3072) == 0) {
            str2 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        } else {
            str2 = str;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            xx1Var2 = xx1Var;
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var2) ? 131072 : 65536;
        } else {
            xx1Var2 = xx1Var;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1372030996, i15, -1, "com.eg.shareduicomponents.checkout.loyalty.composables.RadioButtonSection (LoyaltySaveYourWayComposable.kt:358)");
            }
            interfaceC3048aMo12172C.mo12271u(-897202230);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: pn1.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60626r.m189266J(function1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-897190600);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(egdsRadioGroup);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                List<EgdsRadioGroup.Option> listM88369e = (egdsRadioGroup == null || (egdsRadioGroup2 = egdsRadioGroup.getEgdsRadioGroup()) == null) ? null : egdsRadioGroup2.m88369e();
                if (listM88369e != null) {
                    for (EgdsRadioGroup.Option option : listM88369e) {
                        EgdsRadioButton egdsRadioButton = option.getEgdsRadioButton();
                        arrayList.add(new EGDSRadioButtonAttributes(egdsRadioButton.getLabel(), (String) null, egdsRadioButton.getDescription(), !egdsRadioButton.getDisabled(), 2, (DefaultConstructorMarker) null));
                        arrayList2.add(option.getEgdsRadioButton().getValue());
                    }
                }
                objMo12199O2 = new Pair(arrayList, arrayList2);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Pair pair = (Pair) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            int i16 = i15 << 3;
            m189258B(egdsRadioGroup, (List) pair.m122967a(), c55625w12, contextInput2, str2, (List) pair.m122968b(), function12, xx1Var2, interfaceC3048aMo12172C, ((i15 << 6) & 29360128) | (i15 & 14) | 1572864 | (i16 & 896) | (i16 & 7168) | (i16 & 57344));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pn1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60626r.m189267K(egdsRadioGroup, c55625w1, contextInput, str, function1, xx1Var, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m189266J(Function1 function1, boolean z14) {
        if (z14) {
            function1.invoke(EnumC57967a.f230525p);
        } else {
            function1.invoke(EnumC57967a.f230526q);
        }
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m189267K(LoyaltySaveYourWayBannerCard.EgdsRadioGroup egdsRadioGroup, C55625w1 c55625w1, ContextInput contextInput, String str, Function1 function1, xx1 xx1Var, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189265I(egdsRadioGroup, c55625w1, contextInput, str, function1, xx1Var, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m189268L(final LoyaltySaveYourWayBannerCard.EgdsRadioGroup egdsRadioGroup, final Modifier modifier, final C55625w1 c55625w1, final ContextInput contextInput, final String str, final Function1<? super EnumC57967a, Unit> function1, final xx1 xx1Var, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(663342436);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsRadioGroup) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            modifier2 = modifier;
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c55625w1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(contextInput) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(663342436, i15, -1, "com.eg.shareduicomponents.checkout.loyalty.composables.RadioGroupWrapper (LoyaltySaveYourWayComposable.kt:331)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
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
            int i16 = i15;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            Modifier modifierM15206a = C3519q2.m15206a(InterfaceC2035o1.m7538e(C2038p1.f10238a, modifier2, 1.0f, false, 2, null), "LoyaltySaveYourWayRadioGroupWrapper");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            int i17 = i16 >> 3;
            m189265I(egdsRadioGroup, c55625w1, contextInput, str, function1, xx1Var, interfaceC3048aMo12172C, (i16 & 14) | (i17 & 112) | (i17 & 896) | (i17 & 7168) | (57344 & i17) | (i17 & 458752));
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pn1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60626r.m189269M(egdsRadioGroup, modifier, c55625w1, contextInput, str, function1, xx1Var, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m189269M(LoyaltySaveYourWayBannerCard.EgdsRadioGroup egdsRadioGroup, Modifier modifier, C55625w1 c55625w1, ContextInput contextInput, String str, Function1 function1, xx1 xx1Var, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189268L(egdsRadioGroup, modifier, c55625w1, contextInput, str, function1, xx1Var, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m189270N(final Icon icon, final Modifier modifier, final LoyaltySaveYourWayBannerCard loyaltySaveYourWayBannerCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String heading;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-282451384);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(icon) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(loyaltySaveYourWayBannerCard) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-282451384, i15, -1, "com.eg.shareduicomponents.checkout.loyalty.composables.SaveYourWayHeading (LoyaltySaveYourWayComposable.kt:304)");
            }
            m189296s(modifier, icon != null ? icon.getToken() : null, icon != null ? icon.getDescription() : null, interfaceC3048aMo12172C, (i15 >> 3) & 14);
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifier, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "LoyaltySaveYourWayHeading");
            if (loyaltySaveYourWayBannerCard == null || (heading = loyaltySaveYourWayBannerCard.getHeading()) == null) {
                heading = "";
            }
            C62931l.m195906b(modifierM15206a, new EgdsHeading(heading, um0.f202304k), null, null, 0, interfaceC3048aMo12172C, 0, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pn1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60626r.m189271O(icon, modifier, loyaltySaveYourWayBannerCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m189271O(Icon icon, Modifier modifier, LoyaltySaveYourWayBannerCard loyaltySaveYourWayBannerCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189270N(icon, modifier, loyaltySaveYourWayBannerCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m189272P(final Modifier modifier, final LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails, final C55625w1 c55625w1, final ContextInput contextInput, final String str, final Function1<? super EnumC57967a, Unit> function1, final xx1 xx1Var, final InterfaceC74589u interfaceC74589u, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ContextInput contextInput2;
        InterfaceC3048a interfaceC3048a2;
        LoyaltyEarnCalculationDetailsQuery.SaveYourWayBannerCard saveYourWayBannerCard;
        LoyaltySaveYourWayBannerCard loyaltySaveYourWayBannerCard;
        LoyaltySaveYourWayBannerCard.Graphic graphic;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnIcon onIcon;
        LoyaltySaveYourWayBannerCard.DialogAction dialogAction;
        LoyaltyEarnCalculationDetailsQuery.SaveYourWayBannerCard saveYourWayBannerCard2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-752289940);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(loyaltyEarnCalculationDetails) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c55625w1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            contextInput2 = contextInput;
            i15 |= interfaceC3048aMo12172C.mo12203Q(contextInput2) ? 2048 : 1024;
        } else {
            contextInput2 = contextInput;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-752289940, i15, -1, "com.eg.shareduicomponents.checkout.loyalty.composables.SaveYourWayModule (LoyaltySaveYourWayComposable.kt:178)");
            }
            Icon icon = null;
            LoyaltySaveYourWayBannerCard loyaltySaveYourWayBannerCard2 = (loyaltyEarnCalculationDetails == null || (saveYourWayBannerCard2 = loyaltyEarnCalculationDetails.getSaveYourWayBannerCard()) == null) ? null : saveYourWayBannerCard2.getLoyaltySaveYourWayBannerCard();
            c55625w1.m173518B3(loyaltySaveYourWayBannerCard2 != null ? loyaltySaveYourWayBannerCard2.getFinancialAdjustmentId() : null);
            LoyaltyDialogWithTrigger loyaltyDialogWithTrigger = (loyaltySaveYourWayBannerCard2 == null || (dialogAction = loyaltySaveYourWayBannerCard2.getDialogAction()) == null) ? null : dialogAction.getLoyaltyDialogWithTrigger();
            if (loyaltyEarnCalculationDetails != null && (saveYourWayBannerCard = loyaltyEarnCalculationDetails.getSaveYourWayBannerCard()) != null && (loyaltySaveYourWayBannerCard = saveYourWayBannerCard.getLoyaltySaveYourWayBannerCard()) != null && (graphic = loyaltySaveYourWayBannerCard.getGraphic()) != null && (uIGraphicFragment = graphic.getUIGraphicFragment()) != null && (onIcon = uIGraphicFragment.getOnIcon()) != null) {
                icon = onIcon.getIcon();
            }
            interfaceC3048aMo12172C.mo12271u(-819524127);
            boolean zMo12203Q = ((57344 & i15) == 16384) | ((458752 & i15) == 131072) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | ((i15 & 3670016) == 1048576);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: pn1.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C60626r.m189274R(function1, interfaceC74589u, str, xx1Var);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46020j(false, C3519q2.m15206a(C78233p.m245735z(modifier, "LoyaltySaveYourWayModule", null, false, false, false, null, (Function0) objMo12199O, 62, null), "LoyaltySaveYourWayModuleCard"), null, null, EnumC68178c.f272728e, false, false, false, null, null, C76975c.m241308e(-1923434390, true, new c(loyaltyEarnCalculationDetails, icon, loyaltyDialogWithTrigger, c55625w1, contextInput2, str, function1, xx1Var), interfaceC3048aMo12172C, 54), interfaceC3048a2, 24582, 6, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pn1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60626r.m189273Q(modifier, loyaltyEarnCalculationDetails, c55625w1, contextInput, str, function1, xx1Var, interfaceC74589u, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m189273Q(Modifier modifier, LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails, C55625w1 c55625w1, ContextInput contextInput, String str, Function1 function1, xx1 xx1Var, InterfaceC74589u interfaceC74589u, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189272P(modifier, loyaltyEarnCalculationDetails, c55625w1, contextInput, str, function1, xx1Var, interfaceC74589u, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m189274R(Function1 function1, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var) {
        function1.invoke(EnumC57967a.f230524o);
        C37256n.f143137a.m111428d(interfaceC74589u, new ModulePresentedEvent("LOYALTY_SAVE_YOUR_WAY_MODULE", null, null, str, null, xx1Var, 22, null));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m189275S(final C55625w1 c55625w1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(390953090);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c55625w1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(390953090, i15, -1, "com.eg.shareduicomponents.checkout.loyalty.composables.ShowErrorUI (LoyaltySaveYourWayComposable.kt:471)");
            }
            c55625w1.m173519C3(new LoyaltySaveYourWayUIState(Boolean.FALSE, null, 2, null));
            c55625w1.m173522u3(new LoyaltySYWError(C71330i.m223057b(C9031R.string.syw_error_text, interfaceC3048aMo12172C, 0), C71330i.m223057b(C9031R.string.please_try_again, interfaceC3048aMo12172C, 0)));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pn1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60626r.m189276T(c55625w1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m189276T(C55625w1 c55625w1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189275S(c55625w1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m189294q(final LoyaltySYWError loyaltySYWError, final Modifier modifier, final String str, final xx1 xx1Var, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1752502829);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(loyaltySYWError) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1752502829, i15, -1, "com.eg.shareduicomponents.checkout.loyalty.composables.ErrorComponent (LoyaltySaveYourWayComposable.kt:138)");
            }
            if (loyaltySYWError == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                sf2 sf2Var = sf2.f200757q;
                String title = loyaltySYWError.getTitle();
                MessageModuleData.Title title2 = title != null ? new MessageModuleData.Title(C41062e.m123518e(new MessageModuleData.Item(title))) : null;
                String message = loyaltySYWError.getMessage();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C78091h0.m245352g(new MessageModuleData(sf2Var, title2, message != null ? C41062e.m123518e(new MessageModuleData.Body(C41062e.m123518e(new MessageModuleData.Item1(message)))) : null, null, null, null), C3519q2.m15206a(modifier, "genericError"), str, null, xx1Var, af2.f187801n, null, null, null, null, interfaceC3048a2, (i15 & 896) | 196608 | ((i15 << 3) & 57344), 968);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pn1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60626r.m189295r(loyaltySYWError, modifier, str, xx1Var, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m189295r(LoyaltySYWError loyaltySYWError, Modifier modifier, String str, xx1 xx1Var, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189294q(loyaltySYWError, modifier, str, xx1Var, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m189296s(final Modifier modifier, final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Integer numM195972m;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-312046871);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-312046871, i15, -1, "com.eg.shareduicomponents.checkout.loyalty.composables.LoyaltySYWIcon (LoyaltySaveYourWayComposable.kt:489)");
            }
            if (str != null && (numM195972m = C62963h.m195972m(str, null, interfaceC3048aMo12172C, (i15 >> 3) & 14, 1)) != null) {
                EGDSColorTheme eGDSColorThemeM213528h = C68039o.m213528h(wq0.f205608w, interfaceC3048aMo12172C, 6);
                C2774l3.m10993a(C3519q2.m15206a(modifier, "EGDSIconSpotlight"), C2329e.m8720d(C18518c.f60317a.m48322b2(interfaceC3048aMo12172C, C18518c.f60318b)), eGDSColorThemeM213528h != null ? eGDSColorThemeM213528h.getSurfaceLowElevation() : Color.INSTANCE.m13137g(), 0L, null, 0.0f, C76975c.m241308e(1494644008, true, new a(str, str2, numM195972m), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pn1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60626r.m189297t(modifier, str, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m189297t(Modifier modifier, String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189296s(modifier, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m189298u(final Icon icon, final LoyaltySaveYourWayBannerCard loyaltySaveYourWayBannerCard, final LoyaltyDialogWithTrigger loyaltyDialogWithTrigger, @NotNull final C55625w1 loyaltySYWViewModel, @NotNull final ContextInput context, @NotNull final String checkoutSessionId, @NotNull final Function1<? super EnumC57967a, Unit> saveYourWayTracking, @NotNull final xx1 lineOfBusinessDomain, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier modifier;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        InterfaceC3048a interfaceC3048a3;
        Intrinsics.checkNotNullParameter(loyaltySYWViewModel, "loyaltySYWViewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(saveYourWayTracking, "saveYourWayTracking");
        Intrinsics.checkNotNullParameter(lineOfBusinessDomain, "lineOfBusinessDomain");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(591998105);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(icon) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(loyaltySaveYourWayBannerCard) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(loyaltyDialogWithTrigger) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(loyaltySYWViewModel) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(checkoutSessionId) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(saveYourWayTracking) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(lineOfBusinessDomain) ? 8388608 : 4194304;
        }
        int i17 = i15;
        if ((4793491 & i17) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(591998105, i17, -1, "com.eg.shareduicomponents.checkout.loyalty.composables.LoyaltySaveYourWayComposable (LoyaltySaveYourWayComposable.kt:238)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i18), 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i18), c18518c.m48112A5(interfaceC3048aMo12172C, i18), 2, null);
            Modifier modifierM15206a = C3519q2.m15206a(modifierM7352o, "LoyaltySaveYourWayComponent");
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i18));
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48469t5(interfaceC3048aMo12172C, i18)), companion2.m12806i(), interfaceC3048aMo12172C, 48);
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
            m189270N(icon, modifierM7352o, loyaltySaveYourWayBannerCard, interfaceC3048aMo12172C, (i17 & 14) | ((i17 << 3) & 896));
            interfaceC3048aMo12172C.mo12244l();
            String label = loyaltySaveYourWayBannerCard != null ? loyaltySaveYourWayBannerCard.getLabel() : null;
            interfaceC3048aMo12172C.mo12271u(-961525313);
            if (label == null) {
                modifier = modifierM7352o;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                modifier = modifierM7352o;
                C18465v0.m46468a(label, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(C1998d1.m7352o(modifierM7352o, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), "LoyaltySaveYourWayLabel"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-961512522);
            if (loyaltyDialogWithTrigger == null) {
                i16 = i17;
                interfaceC3048a3 = interfaceC3048a2;
            } else {
                lp0 lp0Var = lp0.f195142i;
                Modifier modifierM15206a2 = C3519q2.m15206a(modifier, "LoyaltySaveYourWayLink");
                xx1 xx1Var = xx1.f206408l;
                InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
                i16 = i17;
                C88137h0.m277380m0(loyaltyDialogWithTrigger, modifierM15206a2, null, lp0Var, new LoyaltyDialogWithTriggerTrackingInfo(checkoutSessionId, xx1Var, "onekey", CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, "Booking Form", C37236i.m111387a(xx1Var)), true, interfaceC3048a4, (LoyaltyDialogWithTriggerTrackingInfo.f354154g << 12) | 199680, 4);
                interfaceC3048a3 = interfaceC3048a4;
            }
            interfaceC3048a3.mo12262r();
            m189268L(loyaltySaveYourWayBannerCard != null ? loyaltySaveYourWayBannerCard.getEgdsRadioGroup() : null, modifier, loyaltySYWViewModel, context, checkoutSessionId, saveYourWayTracking, lineOfBusinessDomain, interfaceC3048a3, (i16 >> 3) & 4194176);
            interfaceC3048a3.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pn1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60626r.m189301x(icon, loyaltySaveYourWayBannerCard, loyaltyDialogWithTrigger, loyaltySYWViewModel, context, checkoutSessionId, saveYourWayTracking, lineOfBusinessDomain, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final void m189299v(final LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails, @NotNull final Modifier modifier, @NotNull final C55625w1 loyaltySYWViewModel, @NotNull final ContextInput context, @NotNull final String checkoutSessionId, @NotNull final AbstractC46506w0<? extends xx1> lineOfBusiness, @NotNull final Function1<? super EnumC57967a, Unit> saveYourWayTracking, @NotNull final InterfaceC74589u telemetryProvider, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(loyaltySYWViewModel, "loyaltySYWViewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(saveYourWayTracking, "saveYourWayTracking");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(309365620);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyEarnCalculationDetails) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(loyaltySYWViewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(checkoutSessionId) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(lineOfBusiness) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(saveYourWayTracking) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(telemetryProvider) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(309365620, i15, -1, "com.eg.shareduicomponents.checkout.loyalty.composables.LoyaltySaveYourWayComposable (LoyaltySaveYourWayComposable.kt:90)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(loyaltySYWViewModel.m173525x3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            LoyaltySYWError loyaltySYWErrorM189300w = m189300w(interfaceC53426d3M242495c);
            xx1 xx1VarM146515a = lineOfBusiness.m146515a();
            if (xx1VarM146515a == null) {
                xx1VarM146515a = xx1.f206408l;
            }
            int i16 = i15;
            m189294q(loyaltySYWErrorM189300w, modifier, checkoutSessionId, xx1VarM146515a, interfaceC3048aMo12172C, (i15 & 112) | ((i15 >> 6) & 896));
            xx1 xx1VarM146515a2 = lineOfBusiness.m146515a();
            if (xx1VarM146515a2 == null) {
                xx1VarM146515a2 = xx1.f206408l;
            }
            int i17 = i16 >> 3;
            m189272P(modifier, loyaltyEarnCalculationDetails, loyaltySYWViewModel, context, checkoutSessionId, saveYourWayTracking, xx1VarM146515a2, telemetryProvider, interfaceC3048aMo12172C, (i17 & 458752) | (i17 & 14) | ((i16 << 3) & 112) | (i16 & 896) | (i16 & 7168) | (57344 & i16) | (29360128 & i16));
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pn1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60626r.m189302y(loyaltyEarnCalculationDetails, modifier, loyaltySYWViewModel, context, checkoutSessionId, lineOfBusiness, saveYourWayTracking, telemetryProvider, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final LoyaltySYWError m189300w(InterfaceC53426d3<LoyaltySYWError> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: x */
    public static final Unit m189301x(Icon icon, LoyaltySaveYourWayBannerCard loyaltySaveYourWayBannerCard, LoyaltyDialogWithTrigger loyaltyDialogWithTrigger, C55625w1 c55625w1, ContextInput contextInput, String str, Function1 function1, xx1 xx1Var, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189298u(icon, loyaltySaveYourWayBannerCard, loyaltyDialogWithTrigger, c55625w1, contextInput, str, function1, xx1Var, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m189302y(LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails, Modifier modifier, C55625w1 c55625w1, ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, Function1 function1, InterfaceC74589u interfaceC74589u, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189299v(loyaltyEarnCalculationDetails, modifier, c55625w1, contextInput, str, abstractC46506w0, function1, interfaceC74589u, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m189303z(final LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails loyaltyEarnCalculationDetails, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1421821572);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyEarnCalculationDetails) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1421821572, i15, -1, "com.eg.shareduicomponents.checkout.loyalty.composables.LoyaltySaveYourWayEarnBanner (LoyaltySaveYourWayComposable.kt:116)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(1381483981, true, new b(loyaltyEarnCalculationDetails), interfaceC3048aMo12172C, 54), 2, null), C68039o.m213527g(String.valueOf(loyaltyEarnCalculationDetails != null ? loyaltyEarnCalculationDetails.getBackgroundTheme() : null)), null, null, EnumC68178c.f272728e, false, false, 108, null), C3519q2.m15206a(Modifier.INSTANCE, "LoyaltyModuleCard"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pn1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60626r.m189257A(loyaltyEarnCalculationDetails, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
