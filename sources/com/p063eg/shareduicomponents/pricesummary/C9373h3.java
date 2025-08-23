package com.p063eg.shareduicomponents.pricesummary;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.pricesummary.AbstractC9428u1;
import com.p063eg.shareduicomponents.pricesummary.C9373h3;
import du3.C23268a;
import hl2.C32364b;
import hl2.C32368f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.BottomSheetDialogData;
import kotlin.C20457d;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.ExtendedEGDSTextStyle;
import kotlin.FontWeight;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import ni2.C55186f;
import ni2.C55212s;
import ni2.LodgingEnrichedMessageData;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p307i2.C33520k;
import p307i2.C33529t;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.C42773v;
import p396l2.C42774w;
import p497oy.LodgingEnrichedMessage;
import p497oy.LodgingEnrichedMessageActionTrigger;
import p497oy.LodgingPriceSection;
import p497oy.PropertyPriceOption;
import p587rx.DisplayPrice;
import p587rx.PriceDisplayMessage;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import sy.Offer;
import sy.PropertyPrice;
import t71.Event;
import t71.Experience;
import t71.PriceSummaryPresented;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78228k;
import xv3.InterfaceC84103o0;

/* compiled from: PriceSummaryV2.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aA\u0010\n\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aA\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aA\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a?\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001aK\u0010\u001f\u001a\u00020\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0018H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a3\u0010!\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b!\u0010\"\u001a9\u0010&\u001a\u00020\b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b&\u0010'\u001a3\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b*\u0010+\u001a3\u0010,\u001a\u00020\b2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b,\u0010+\u001a3\u0010-\u001a\u00020\b2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b-\u0010+\u001a+\u0010.\u001a\u00020\b2\u0006\u0010)\u001a\u00020(2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b.\u0010/\u001a+\u00100\u001a\u00020\b2\u0006\u0010)\u001a\u00020(2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b0\u0010/\u001a\u0017\u00101\u001a\u00020\b2\u0006\u0010)\u001a\u00020(H\u0003¢\u0006\u0004\b1\u00102\u001a+\u00105\u001a\u00020\b2\u0006\u00104\u001a\u0002032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b5\u00106\u001a\u001f\u00108\u001a\u00020\b2\u0006\u00104\u001a\u0002032\u0006\u00107\u001a\u00020\u0019H\u0003¢\u0006\u0004\b8\u00109\u001a\u0019\u0010;\u001a\u00020\b2\b\u0010:\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\b;\u0010<\u001a9\u0010=\u001a\u00020\b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b=\u0010'\u001a=\u0010?\u001a\u00020\b2\u0006\u0010)\u001a\u00020(2\b\u0010>\u001a\u0004\u0018\u00010(2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b?\u0010@\u001a\u0013\u0010A\u001a\u00020\u0019*\u00020\u0014H\u0002¢\u0006\u0004\bA\u0010B\u001a\u0019\u0010D\u001a\b\u0012\u0004\u0012\u00020C0#*\u00020\fH\u0002¢\u0006\u0004\bD\u0010E\u001a\u0019\u0010F\u001a\b\u0012\u0004\u0012\u00020C0#*\u00020\u0010H\u0002¢\u0006\u0004\bF\u0010G\u001a5\u0010K\u001a\b\u0012\u0004\u0012\u00020C0#2\u000e\u0010I\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010#2\u000e\u0010J\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010#H\u0002¢\u0006\u0004\bK\u0010L¨\u0006M"}, m122960d2 = {"Lsy/ca;", "offer", "Lcom/eg/shareduicomponents/pricesummary/w1;", "config", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lcom/eg/shareduicomponents/pricesummary/u1;", "", "action", "s0", "(Lsy/ca;Lcom/eg/shareduicomponents/pricesummary/w1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lsy/nm;", "propertyPrice", "t0", "(Lsy/nm;Lcom/eg/shareduicomponents/pricesummary/w1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Loy/v8$q;", "priceSummary", "r0", "(Loy/v8$q;Lcom/eg/shareduicomponents/pricesummary/w1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/eg/shareduicomponents/pricesummary/x1;", "data", "p0", "(Landroidx/compose/ui/Modifier;Lcom/eg/shareduicomponents/pricesummary/x1;Lcom/eg/shareduicomponents/pricesummary/w1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ln0/i1;", "", "showCenterDialog", "", "showCenterDisclaimer", "showBottomSheet", "showBottomSheetDisclaimer", "I", "(Ln0/i1;Ln0/i1;Ln0/i1;Ln0/i1;Landroidx/compose/runtime/a;I)V", "q0", "(Lcom/eg/shareduicomponents/pricesummary/x1;Lcom/eg/shareduicomponents/pricesummary/w1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "Lrx/ha$a;", "lineItems", "L", "(Ljava/util/List;Lcom/eg/shareduicomponents/pricesummary/w1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lrx/b8;", "displayPrice", "g0", "(Lrx/b8;Lcom/eg/shareduicomponents/pricesummary/w1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "c0", "J0", "G0", "(Lrx/b8;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Y", "m0", "(Lrx/b8;Landroidx/compose/runtime/a;I)V", "Loy/n7;", GrowthMobileProviderImpl.MESSAGE, "i0", "(Loy/n7;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "isEndAligned", "E0", "(Loy/n7;ZLandroidx/compose/runtime/a;I)V", "callout", "W", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "N", "strikeoutDisplayHack", "Q", "(Lrx/b8;Lrx/b8;Lcom/eg/shareduicomponents/pricesummary/w1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "S", "(Lcom/eg/shareduicomponents/pricesummary/x1;)Z", "Lrx/ha;", "V", "(Lsy/nm;)Ljava/util/List;", "U", "(Loy/v8$q;)Ljava/util/List;", "Loy/ad;", "packagesOptions", "packagesMessaging", "T", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.pricesummary.h3 */
/* loaded from: classes2.dex */
public final class C9373h3 {

    /* compiled from: PriceSummaryV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.pricesummary.h3$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f45842d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f45843e;

        public a(InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.f45842d = interfaceC53449i1;
            this.f45843e = interfaceC53449i12;
        }

        /* renamed from: a */
        public final void m36890a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1593035585, i14, -1, "com.eg.shareduicomponents.pricesummary.DisclaimerDialogs.<anonymous> (PriceSummaryV2.kt:303)");
            }
            if (this.f45842d.getValue() != null) {
                InterfaceC53449i1<String> interfaceC53449i1 = this.f45842d;
                C32364b.m95817b(interfaceC53449i1.getValue(), this.f45843e, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m36890a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PriceSummaryV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.pricesummary.h3$b */
    public static final class b implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ Function1<AbstractC9428u1, Unit> f45844d;

        /* renamed from: e */
        public final /* synthetic */ String f45845e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super AbstractC9428u1, Unit> function1, String str) {
            this.f45844d = function1;
            this.f45845e = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m36892h(Function1 function1, String str) {
            function1.invoke(new AbstractC9428u1.InternalShowDisclaimer(str, false, 2, null));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final Modifier m36893g(Modifier composedConditional, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composedConditional, "$this$composedConditional");
            interfaceC3048a.mo12271u(2065842511);
            if (C3049b.m12463J()) {
                C3049b.m12472S(2065842511, i14, -1, "com.eg.shareduicomponents.pricesummary.LeadMessage.<anonymous> (PriceSummaryV2.kt:461)");
            }
            interfaceC3048a.mo12271u(-930434527);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f45844d) | interfaceC3048a.mo12268t(this.f45845e);
            final Function1<AbstractC9428u1, Unit> function1 = this.f45844d;
            final String str = this.f45845e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.pricesummary.i3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9373h3.b.m36892h(function1, str);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(composedConditional, false, null, null, (Function0) objMo12199O, 7, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM8471d;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m36893g(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: PriceSummaryV2.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.pricesummary.PriceSummaryV2Kt$PriceSummaryV2$10$1", m123675f = "PriceSummaryV2.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.pricesummary.h3$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f45846d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f45847e;

        /* renamed from: f */
        public final /* synthetic */ PriceSummaryV2Config f45848f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC74590v interfaceC74590v, PriceSummaryV2Config priceSummaryV2Config, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f45847e = interfaceC74590v;
            this.f45848f = priceSummaryV2Config;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f45847e, this.f45848f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f45846d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v.a.m234668b(this.f45847e, PriceSummaryPresented.INSTANCE.m224251a(Event.INSTANCE.m224249a().m224248a(), new Experience(this.f45848f.getPageName().m36915b(), null, 2, null)).m224250a(), null, 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PriceSummaryV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.pricesummary.h3$d */
    public static final class d implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ Function1<AbstractC9428u1, Unit> f45849d;

        /* renamed from: e */
        public final /* synthetic */ String f45850e;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super AbstractC9428u1, Unit> function1, String str) {
            this.f45849d = function1;
            this.f45850e = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m36895h(Function1 function1, String str) {
            function1.invoke(new AbstractC9428u1.InternalShowDisclaimer(str, false, 2, null));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final Modifier m36896g(Modifier composedConditional, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composedConditional, "$this$composedConditional");
            interfaceC3048a.mo12271u(1406125023);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1406125023, i14, -1, "com.eg.shareduicomponents.pricesummary.SecondStrikeoutMessage.<anonymous> (PriceSummaryV2.kt:559)");
            }
            interfaceC3048a.mo12271u(-1118899081);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f45849d) | interfaceC3048a.mo12268t(this.f45850e);
            final Function1<AbstractC9428u1, Unit> function1 = this.f45849d;
            final String str = this.f45850e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.pricesummary.j3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9373h3.d.m36895h(function1, str);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(composedConditional, false, null, null, (Function0) objMo12199O, 7, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM8471d;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m36896g(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: PriceSummaryV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.pricesummary.h3$e */
    public static final class e implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ Function1<AbstractC9428u1, Unit> f45851d;

        /* renamed from: e */
        public final /* synthetic */ String f45852e;

        /* JADX WARN: Multi-variable type inference failed */
        public e(Function1<? super AbstractC9428u1, Unit> function1, String str) {
            this.f45851d = function1;
            this.f45852e = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m36898h(Function1 function1, String str) {
            function1.invoke(new AbstractC9428u1.InternalShowDisclaimer(str, false, 2, null));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final Modifier m36899g(Modifier composedConditional, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composedConditional, "$this$composedConditional");
            interfaceC3048a.mo12271u(-1043906164);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1043906164, i14, -1, "com.eg.shareduicomponents.pricesummary.StrikeoutMessage.<anonymous> (PriceSummaryV2.kt:520)");
            }
            interfaceC3048a.mo12271u(362909603);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f45851d) | interfaceC3048a.mo12268t(this.f45852e);
            final Function1<AbstractC9428u1, Unit> function1 = this.f45851d;
            final String str = this.f45852e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.pricesummary.k3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9373h3.e.m36898h(function1, str);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(composedConditional, false, null, null, (Function0) objMo12199O, 7, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM8471d;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m36899g(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: A0 */
    public static final Unit m36801A0(PriceSummaryV2GraphqlFragments priceSummaryV2GraphqlFragments, PriceSummaryV2Config priceSummaryV2Config, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36871q0(priceSummaryV2GraphqlFragments, priceSummaryV2Config, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B0 */
    public static final Unit m36803B0(AbstractC9428u1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: C0 */
    public static final Unit m36805C0(Offer offer, PriceSummaryV2Config priceSummaryV2Config, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36875s0(offer, priceSummaryV2Config, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D0 */
    public static final Unit m36807D0(AbstractC9428u1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: E0 */
    public static final void m36809E0(final LodgingEnrichedMessage lodgingEnrichedMessage, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1600800820);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lodgingEnrichedMessage) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1600800820, i15, -1, "com.eg.shareduicomponents.pricesummary.ReassuranceMessage (PriceSummaryV2.kt:664)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Reassurance Message");
            C33519j.Companion companion = C33519j.INSTANCE;
            C55212s.m171806o(C55186f.m171760d(lodgingEnrichedMessage, null, null, z14 ? companion.m99526b() : companion.m99530f(), null, 11, null), modifierM15206a, null, 0.0f, InterfaceC3070c.INSTANCE.m12808k(), false, interfaceC3048aMo12172C, LodgingEnrichedMessageData.f218456h | 24624, 44);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.b3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9373h3.m36811F0(lodgingEnrichedMessage, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F0 */
    public static final Unit m36811F0(LodgingEnrichedMessage lodgingEnrichedMessage, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36809E0(lodgingEnrichedMessage, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G0 */
    public static final void m36813G0(final DisplayPrice displayPrice, final Function1<? super AbstractC9428u1, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C33520k c33520kM99539b;
        List<String> listM207980a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-908621331);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(displayPrice) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-908621331, i15, -1, "com.eg.shareduicomponents.pricesummary.SecondStrikeoutMessage (PriceSummaryV2.kt:534)");
            }
            DisplayPrice.Disclaimer disclaimer = displayPrice.getDisclaimer();
            String str = (disclaimer == null || (listM207980a = disclaimer.m207980a()) == null) ? null : (String) CollectionsKt.firstOrNull(listM207980a);
            if (str == null || str.length() == 0) {
                c33520kM99539b = C33520k.INSTANCE.m99539b();
            } else {
                C33520k.Companion companion = C33520k.INSTANCE;
                c33520kM99539b = companion.m99539b().m99537f(companion.m99541d());
            }
            AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, c33520kM99539b, 7, null);
            String formatted = displayPrice.getPrice().getFormatted();
            int iM99605c = C33529t.INSTANCE.m99605c();
            Modifier modifierM15206a = C3519q2.m15206a(FocusableKt.m6657c(Modifier.INSTANCE, false, null, 3, null), "Strikeout Price formatted");
            interfaceC3048aMo12172C.mo12271u(-699596514);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(displayPrice);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.pricesummary.b2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9373h3.m36815H0(displayPrice, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(formatted, bVar, C78228k.m245700c(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), !(str == null || str.length() == 0), new d(function1, str), null, 4, null), iM99605c, 2, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 27648, 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.c2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9373h3.m36817I0(displayPrice, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H0 */
    public static final Unit m36815H0(DisplayPrice displayPrice, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityLabel = displayPrice.getPrice().getAccessibilityLabel();
        if (accessibilityLabel == null) {
            accessibilityLabel = displayPrice.getPrice().getFormatted();
        }
        C77035t.m241632d0(semantics, accessibilityLabel);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m36816I(final InterfaceC53449i1<Boolean> interfaceC53449i1, final InterfaceC53449i1<String> interfaceC53449i12, final InterfaceC53449i1<Boolean> interfaceC53449i13, final InterfaceC53449i1<String> interfaceC53449i14, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC53449i1<Boolean> interfaceC53449i15;
        int i15;
        String value;
        String value2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1400751862);
        if ((i14 & 6) == 0) {
            interfaceC53449i15 = interfaceC53449i1;
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i15) ? 4 : 2) | i14;
        } else {
            interfaceC53449i15 = interfaceC53449i1;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i13) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i14) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1400751862, i16, -1, "com.eg.shareduicomponents.pricesummary.DisclaimerDialogs (PriceSummaryV2.kt:288)");
            }
            interfaceC3048aMo12172C.mo12271u(1450232017);
            C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1450233049);
            if (!interfaceC53449i15.getValue().booleanValue() || (value2 = interfaceC53449i12.getValue()) == null || value2.length() == 0) {
                interfaceC53449i12.setValue(null);
            } else {
                C32368f.m95822c(interfaceC53449i12.getValue(), interfaceC53449i15, false, interfaceC3048aMo12172C, (i16 << 3) & 112, 4);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (!interfaceC53449i13.getValue().booleanValue() || (value = interfaceC53449i14.getValue()) == null || value.length() == 0) {
                interfaceC53449i14.setValue(null);
            } else {
                interfaceC3048aMo12172C.mo12271u(1450259364);
                boolean z14 = (i16 & 896) == 256;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.pricesummary.x2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C9373h3.m36818J(interfaceC53449i13);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C20475j.m59705i(c20475j, new BottomSheetDialogData((Function0) objMo12199O, C76975c.m241308e(-1593035585, true, new a(interfaceC53449i14, interfaceC53449i13), interfaceC3048aMo12172C, 54), 0, 4, null), false, false, 6, null);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.y2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9373h3.m36820K(interfaceC53449i1, interfaceC53449i12, interfaceC53449i13, interfaceC53449i14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I0 */
    public static final Unit m36817I0(DisplayPrice displayPrice, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36813G0(displayPrice, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m36818J(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: J0 */
    public static final void m36819J0(final DisplayPrice displayPrice, final PriceSummaryV2Config priceSummaryV2Config, final Function1<? super AbstractC9428u1, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C33520k c33520kM99539b;
        List<String> listM207980a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-998974018);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(displayPrice) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(priceSummaryV2Config) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-998974018, i15, -1, "com.eg.shareduicomponents.pricesummary.StrikeoutMessage (PriceSummaryV2.kt:490)");
            }
            DisplayPrice.Disclaimer disclaimer = displayPrice.getDisclaimer();
            String str = (disclaimer == null || (listM207980a = disclaimer.m207980a()) == null) ? null : (String) CollectionsKt.firstOrNull(listM207980a);
            if (str == null || str.length() == 0) {
                c33520kM99539b = C33520k.INSTANCE.m99539b();
            } else {
                C33520k.Companion companion = C33520k.INSTANCE;
                c33520kM99539b = companion.m99539b().m99537f(companion.m99541d());
            }
            C33520k c33520k = c33520kM99539b;
            AbstractC52073a bVar = priceSummaryV2Config.getHACKuseReassuranceTextSizes() ? new AbstractC52073a.b(null, null, 0, c33520k, 7, null) : new AbstractC52073a.c(null, null, 0, c33520k, 7, null);
            String formatted = displayPrice.getPrice().getFormatted();
            int iM99605c = C33529t.INSTANCE.m99605c();
            Modifier modifierM15206a = C3519q2.m15206a(FocusableKt.m6657c(Modifier.INSTANCE, false, null, 3, null), "Strikeout Price formatted");
            interfaceC3048aMo12172C.mo12271u(-962724278);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(displayPrice);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.pricesummary.j2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9373h3.m36821K0(displayPrice, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(formatted, bVar, C78228k.m245700c(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), !(str == null || str.length() == 0), new e(function1, str), null, 4, null), iM99605c, 2, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 27648, 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.l2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9373h3.m36823L0(displayPrice, priceSummaryV2Config, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m36820K(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36816I(interfaceC53449i1, interfaceC53449i12, interfaceC53449i13, interfaceC53449i14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K0 */
    public static final Unit m36821K0(DisplayPrice displayPrice, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityLabel = displayPrice.getPrice().getAccessibilityLabel();
        if (accessibilityLabel == null) {
            accessibilityLabel = displayPrice.getPrice().getFormatted();
        }
        C77035t.m241632d0(semantics, accessibilityLabel);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m36822L(final List<PriceDisplayMessage.LineItem> list, final PriceSummaryV2Config priceSummaryV2Config, final Function1<? super AbstractC9428u1, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1925132018);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(priceSummaryV2Config) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1925132018, i15, -1, "com.eg.shareduicomponents.pricesummary.DisplayMessages (PriceSummaryV2.kt:368)");
            }
            interfaceC3048aMo12172C.mo12271u(-706336790);
            if (priceSummaryV2Config.getHACKPriceBlockReassuranceMsgPadding()) {
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C2008g.f fVarM7424e = C2008g.f10113a.m7424e();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, cVarM12806i, interfaceC3048aMo12172C, 54);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(592864614);
            for (PriceDisplayMessage.LineItem lineItem : list) {
                DisplayPrice displayPrice = lineItem.getDisplayPrice();
                interfaceC3048aMo12172C.mo12271u(592866147);
                if (displayPrice != null) {
                    m36851g0(displayPrice, priceSummaryV2Config, function1, interfaceC3048aMo12172C, i15 & 1008);
                }
                interfaceC3048aMo12172C.mo12262r();
                C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                LodgingEnrichedMessage lodgingEnrichedMessage = lineItem.getLodgingEnrichedMessage();
                if (lodgingEnrichedMessage == null || StringsKt.m130339n0(lodgingEnrichedMessage.getValue())) {
                    lodgingEnrichedMessage = null;
                }
                interfaceC3048aMo12172C.mo12271u(592876787);
                if (lodgingEnrichedMessage != null) {
                    m36855i0(lodgingEnrichedMessage, function1, interfaceC3048aMo12172C, (i15 >> 3) & 112);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.c3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9373h3.m36824M(list, priceSummaryV2Config, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L0 */
    public static final Unit m36823L0(DisplayPrice displayPrice, PriceSummaryV2Config priceSummaryV2Config, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36819J0(displayPrice, priceSummaryV2Config, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m36824M(List list, PriceSummaryV2Config priceSummaryV2Config, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36822L(list, priceSummaryV2Config, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m36825N(final List<PriceDisplayMessage.LineItem> list, final PriceSummaryV2Config priceSummaryV2Config, final Function1<? super AbstractC9428u1, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        Object next;
        final PriceSummaryV2Config priceSummaryV2Config2;
        final Function1<? super AbstractC9428u1, Unit> function12;
        PriceSummaryV2Config priceSummaryV2Config3;
        Function1<? super AbstractC9428u1, Unit> function13;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1882877423);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(priceSummaryV2Config) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            priceSummaryV2Config2 = priceSummaryV2Config;
            function12 = function1;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1882877423, i15, -1, "com.eg.shareduicomponents.pricesummary.HACKDisplayMessages (PriceSummaryV2.kt:694)");
            }
            List<PriceDisplayMessage.LineItem> list2 = list;
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                DisplayPrice displayPrice = ((PriceDisplayMessage.LineItem) next).getDisplayPrice();
                if (Intrinsics.m123810e(displayPrice != null ? displayPrice.getRole() : null, "STRIKEOUT")) {
                    break;
                }
            }
            PriceDisplayMessage.LineItem lineItem = (PriceDisplayMessage.LineItem) next;
            interfaceC3048aMo12172C.mo12271u(370344960);
            if (lineItem == null) {
                m36822L(list, priceSummaryV2Config, function1, interfaceC3048aMo12172C, i15 & 1022);
                interfaceC3048aMo12172C.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.v2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C9373h3.m36826O(list, priceSummaryV2Config, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12262r();
            for (PriceDisplayMessage.LineItem lineItem2 : list2) {
                DisplayPrice displayPrice2 = lineItem2.getDisplayPrice();
                interfaceC3048aMo12172C.mo12271u(370351087);
                if (displayPrice2 == null) {
                    priceSummaryV2Config3 = priceSummaryV2Config;
                    function13 = function1;
                } else if (Intrinsics.m123810e(displayPrice2.getRole(), "LEAD")) {
                    interfaceC3048aMo12172C.mo12271u(-1064643933);
                    priceSummaryV2Config3 = priceSummaryV2Config;
                    function13 = function1;
                    m36828Q(displayPrice2, lineItem.getDisplayPrice(), priceSummaryV2Config3, function13, interfaceC3048aMo12172C, (i15 << 3) & 8064);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    priceSummaryV2Config3 = priceSummaryV2Config;
                    function13 = function1;
                    if (Intrinsics.m123810e(displayPrice2.getRole(), "STRIKEOUT")) {
                        interfaceC3048aMo12172C.mo12271u(-1063992344);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-1064171090);
                        m36851g0(displayPrice2, priceSummaryV2Config3, function13, interfaceC3048aMo12172C, i15 & 1008);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                }
                interfaceC3048aMo12172C.mo12262r();
                LodgingEnrichedMessage lodgingEnrichedMessage = lineItem2.getLodgingEnrichedMessage();
                if (lodgingEnrichedMessage == null || StringsKt.m130339n0(lodgingEnrichedMessage.getValue())) {
                    lodgingEnrichedMessage = null;
                }
                interfaceC3048aMo12172C.mo12271u(370381483);
                if (lodgingEnrichedMessage != null) {
                    m36855i0(lodgingEnrichedMessage, function13, interfaceC3048aMo12172C, (i15 >> 3) & 112);
                }
                interfaceC3048aMo12172C.mo12262r();
                priceSummaryV2Config = priceSummaryV2Config3;
                function1 = function13;
            }
            priceSummaryV2Config2 = priceSummaryV2Config;
            function12 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.a3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9373h3.m36827P(list, priceSummaryV2Config2, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m36826O(List list, PriceSummaryV2Config priceSummaryV2Config, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36825N(list, priceSummaryV2Config, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m36827P(List list, PriceSummaryV2Config priceSummaryV2Config, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36825N(list, priceSummaryV2Config, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m36828Q(final DisplayPrice displayPrice, final DisplayPrice displayPrice2, final PriceSummaryV2Config priceSummaryV2Config, final Function1<? super AbstractC9428u1, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(628298282);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(displayPrice) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(displayPrice2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(priceSummaryV2Config) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(628298282, i15, -1, "com.eg.shareduicomponents.pricesummary.HACKStrikeoutLeadMessage (PriceSummaryV2.kt:740)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "Hack lead strike row");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7435p(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), priceSummaryV2Config.getHorizontalAlignment().m36928b()), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            interfaceC3048aMo12172C.mo12271u(-1963655906);
            if (priceSummaryV2Config.m36923h()) {
                int i16 = i15 >> 3;
                m36843c0(displayPrice, priceSummaryV2Config, function1, interfaceC3048aMo12172C, (i15 & 14) | (i16 & 112) | (i16 & 896));
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1963651841);
            if (displayPrice2 != null) {
                m36819J0(displayPrice2, priceSummaryV2Config, function1, interfaceC3048aMo12172C, (i15 >> 3) & 1008);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1963646532);
            if (priceSummaryV2Config.m36922g()) {
                int i17 = i15 & 14;
                int i18 = i15 >> 3;
                m36843c0(displayPrice, priceSummaryV2Config, function1, interfaceC3048aMo12172C, i17 | (i18 & 112) | (i18 & 896));
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.d3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9373h3.m36829R(displayPrice, displayPrice2, priceSummaryV2Config, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m36829R(DisplayPrice displayPrice, DisplayPrice displayPrice2, PriceSummaryV2Config priceSummaryV2Config, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36828Q(displayPrice, displayPrice2, priceSummaryV2Config, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final boolean m36830S(PriceSummaryV2GraphqlFragments priceSummaryV2GraphqlFragments) {
        Object next;
        if (priceSummaryV2GraphqlFragments.getReassuranceMessage() != null) {
            return true;
        }
        List<PriceDisplayMessage> listM36925a = priceSummaryV2GraphqlFragments.m36925a();
        Object obj = null;
        if (listM36925a != null) {
            Iterator<T> it = listM36925a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next2 = it.next();
                Iterator<T> it4 = ((PriceDisplayMessage) next2).m208341b().iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                    LodgingEnrichedMessage lodgingEnrichedMessage = ((PriceDisplayMessage.LineItem) next).getLodgingEnrichedMessage();
                    if (Intrinsics.m123810e(lodgingEnrichedMessage != null ? lodgingEnrichedMessage.getState() : null, "REASSURANCE_DISPLAY_QUALIFIER")) {
                        break;
                    }
                }
                if (next != null) {
                    obj = next2;
                    break;
                }
            }
            obj = (PriceDisplayMessage) obj;
        }
        return obj != null;
    }

    /* renamed from: T */
    public static final List<PriceDisplayMessage> m36831T(List<PropertyPriceOption> list, List<LodgingEnrichedMessage> list2) {
        String formatted;
        List<PropertyPriceOption> list3 = list;
        if (list3 == null || list3.isEmpty()) {
            return C41063f.m123527n();
        }
        ArrayList arrayList = new ArrayList();
        PropertyPriceOption propertyPriceOption = (PropertyPriceOption) CollectionsKt.firstOrNull(list);
        if (propertyPriceOption != null) {
            PropertyPriceOption.PriceDisclaimer priceDisclaimer = propertyPriceOption.getPriceDisclaimer();
            List<String> listM182923a = priceDisclaimer != null ? priceDisclaimer.m182923a() : null;
            if (listM182923a == null) {
                listM182923a = C41063f.m123527n();
            }
            DisplayPrice.Disclaimer disclaimer = new DisplayPrice.Disclaimer(listM182923a, null, null);
            PropertyPriceOption.PriceDisclaimer priceDisclaimer2 = propertyPriceOption.getPriceDisclaimer();
            List<String> listM182923a2 = priceDisclaimer2 != null ? priceDisclaimer2.m182923a() : null;
            if (listM182923a2 == null || listM182923a2.isEmpty()) {
                disclaimer = null;
            }
            PropertyPriceOption.StrikeOut strikeOut = propertyPriceOption.getStrikeOut();
            if (strikeOut == null || (formatted = strikeOut.getFormatted()) == null) {
                formatted = "";
            }
            PriceDisplayMessage.LineItem lineItem = new PriceDisplayMessage.LineItem("LineItem", new DisplayPrice(disclaimer, new DisplayPrice.Price(formatted, propertyPriceOption.getAccessibilityLabel()), "STRIKEOUT"), null);
            if (propertyPriceOption.getStrikeOut() == null) {
                lineItem = null;
            }
            String formattedDisplayPrice = propertyPriceOption.getFormattedDisplayPrice();
            arrayList.add(new PriceDisplayMessage(C41063f.m123532s(lineItem, new PriceDisplayMessage.LineItem("LineItem", new DisplayPrice(null, new DisplayPrice.Price(formattedDisplayPrice != null ? formattedDisplayPrice : "", propertyPriceOption.getAccessibilityLabel()), "LEAD"), null))));
            if (list2 != null) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(new PriceDisplayMessage(C41062e.m123518e(new PriceDisplayMessage.LineItem("LineItem", null, (LodgingEnrichedMessage) it.next()))));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: U */
    public static final List<PriceDisplayMessage> m36832U(LodgingPriceSection.PriceSummary priceSummary) {
        ArrayList arrayList;
        List<LodgingPriceSection.DisplayMessagesV2> listM184295b = priceSummary.m184295b();
        if (listM184295b != null && !listM184295b.isEmpty()) {
            return C41063f.m123527n();
        }
        List<LodgingPriceSection.OptionsV2> listM184297d = priceSummary.m184297d();
        ArrayList arrayList2 = null;
        if (listM184297d != null) {
            List<LodgingPriceSection.OptionsV2> list = listM184297d;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((LodgingPriceSection.OptionsV2) it.next()).getPropertyPriceOption());
            }
        } else {
            arrayList = null;
        }
        List<LodgingPriceSection.PriceMessagingV2> listM184299f = priceSummary.m184299f();
        if (listM184299f != null) {
            List<LodgingPriceSection.PriceMessagingV2> list2 = listM184299f;
            arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList2.add(((LodgingPriceSection.PriceMessagingV2) it4.next()).getLodgingEnrichedMessage());
            }
        }
        return m36831T(arrayList, arrayList2);
    }

    /* renamed from: V */
    public static final List<PriceDisplayMessage> m36833V(PropertyPrice propertyPrice) {
        ArrayList arrayList;
        List<PropertyPrice.DisplayMessage> listM221057c = propertyPrice.m221057c();
        if (listM221057c != null && !listM221057c.isEmpty()) {
            return C41063f.m123527n();
        }
        List<PropertyPrice.Option> listM221060f = propertyPrice.m221060f();
        ArrayList arrayList2 = null;
        if (listM221060f != null) {
            List<PropertyPrice.Option> list = listM221060f;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((PropertyPrice.Option) it.next()).getPropertyPriceOption());
            }
        } else {
            arrayList = null;
        }
        List<PropertyPrice.PriceMessaging> listM221061g = propertyPrice.m221061g();
        if (listM221061g != null) {
            List<PropertyPrice.PriceMessaging> list2 = listM221061g;
            arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList2.add(((PropertyPrice.PriceMessaging) it4.next()).getLodgingEnrichedMessage());
            }
        }
        return m36831T(arrayList, arrayList2);
    }

    /* renamed from: W */
    public static final void m36834W(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1444814609);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1444814609, i15, -1, "com.eg.shareduicomponents.pricesummary.HACKsrpCallout (PriceSummaryV2.kt:677)");
            }
            String str2 = (str == null || str.length() <= 0) ? null : str;
            if (str2 != null) {
                C18465v0.m46468a(str2, new AbstractC52073a.a(null, EnumC52075c.f208137h, 0, null, 13, null), C3519q2.m15206a(Modifier.INSTANCE, "SRP Callout"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.a.f208125f << 3) | 384, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.z2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9373h3.m36835X(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m36835X(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36834W(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final void m36836Y(final DisplayPrice displayPrice, final Function1<? super AbstractC9428u1, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<String> listM207980a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1812558777);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(displayPrice) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1812558777, i15, -1, "com.eg.shareduicomponents.pricesummary.InformativeMessage (PriceSummaryV2.kt:573)");
            }
            DisplayPrice.Disclaimer disclaimer = displayPrice.getDisclaimer();
            final String str = (disclaimer == null || (listM207980a = disclaimer.m207980a()) == null) ? null : (String) CollectionsKt.firstOrNull(listM207980a);
            C33520k.Companion companion = C33520k.INSTANCE;
            AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, str != null ? companion.m99541d() : companion.m99540c(), 7, null);
            String formatted = displayPrice.getPrice().getFormatted();
            interfaceC3048aMo12172C.mo12271u(-1794006902);
            Modifier modifierM15206a = C3519q2.m15206a(FocusableKt.m6657c(Modifier.INSTANCE, false, null, 3, null), "Informative Price formatted");
            interfaceC3048aMo12172C.mo12271u(-1794009391);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(displayPrice);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.pricesummary.d2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9373h3.m36837Z(displayPrice, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            if (str != null) {
                C77024i c77024iM241438h = C77024i.m241438h(C77024i.INSTANCE.m241445a());
                interfaceC3048aMo12172C.mo12271u(-330436943);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(str) | ((i15 & 112) == 32);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.eg.shareduicomponents.pricesummary.e2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C9373h3.m36839a0(function1, str);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifierM241498f = C2258n.m8471d(modifierM241498f, false, null, c77024iM241438h, (Function0) objMo12199O2, 3, null);
            }
            Modifier modifier = modifierM241498f;
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(formatted, bVar, modifier, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.f2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9373h3.m36841b0(displayPrice, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z */
    public static final Unit m36837Z(DisplayPrice displayPrice, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, displayPrice.getPrice().getFormatted());
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m36839a0(Function1 function1, String str) {
        function1.invoke(new AbstractC9428u1.InternalShowDisclaimer(str, false, 2, null));
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m36841b0(DisplayPrice displayPrice, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36836Y(displayPrice, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final void m36843c0(final DisplayPrice displayPrice, final PriceSummaryV2Config priceSummaryV2Config, final Function1<? super AbstractC9428u1, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<String> listM207980a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1763600986);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(displayPrice) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(priceSummaryV2Config) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1763600986, i15, -1, "com.eg.shareduicomponents.pricesummary.LeadMessage (PriceSummaryV2.kt:417)");
            }
            DisplayPrice.Disclaimer disclaimer = displayPrice.getDisclaimer();
            String str = (disclaimer == null || (listM207980a = disclaimer.m207980a()) == null) ? null : (String) CollectionsKt.firstOrNull(listM207980a);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            float fM48236Q1 = c18518c.m48236Q1(interfaceC3048aMo12172C, i16);
            float fM48252S1 = c18518c.m48252S1(interfaceC3048aMo12172C, i16);
            FontWeight.Companion companion = FontWeight.INSTANCE;
            FontWeight fontWeightM31075a = companion.m31075a();
            C33520k.Companion companion2 = C33520k.INSTANCE;
            C33520k c33520kM99541d = companion2.m99541d();
            if (str == null || str.length() == 0) {
                c33520kM99541d = null;
            }
            interfaceC3048aMo12172C.mo12271u(667403773);
            if (priceSummaryV2Config.getHACKuseReassuranceTextSizes()) {
                fM48252S1 = c18518c.m48244R1(interfaceC3048aMo12172C, i16);
                fontWeightM31075a = companion.m31077c();
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC52073a hACKcustomLeadPriceTextStyle = priceSummaryV2Config.getHACKcustomLeadPriceTextStyle();
            interfaceC3048aMo12172C.mo12271u(667411932);
            if (hACKcustomLeadPriceTextStyle != null) {
                fM48236Q1 = C42759h.m134762p(C42773v.m134866h(hACKcustomLeadPriceTextStyle.mo163777b(interfaceC3048aMo12172C, AbstractC52073a.f208120e)));
                fontWeightM31075a = hACKcustomLeadPriceTextStyle.getTextWeight().getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String();
                Unit unit = Unit.f159932a;
                fM48252S1 = fM48236Q1;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(FocusableKt.m6657c(Modifier.INSTANCE, false, null, 3, null), "Lead Price formatted");
            interfaceC3048aMo12172C.mo12271u(667421192);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(displayPrice);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.pricesummary.g2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9373h3.m36845d0(displayPrice, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            float f14 = fM48236Q1;
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            interfaceC3048aMo12172C.mo12271u(667426965);
            boolean z14 = (i15 & 896) == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.eg.shareduicomponents.pricesummary.h2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9373h3.m36847e0(function1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245700c = C78228k.m245700c(C3343t0.m14150a(modifierM241498f, (Function1) objMo12199O2), !(str == null || str.length() == 0), new b(function1, str), null, 4, null);
            String formatted = displayPrice.getPrice().getFormatted();
            long jM134875e = C42774w.m134875e(fM48252S1);
            long jM134875e2 = C42774w.m134875e(f14);
            EnumC52076d enumC52076d = Intrinsics.m123810e(fontWeightM31075a, companion.m31075a()) ? EnumC52076d.f208150g : EnumC52076d.f208149f;
            if (c33520kM99541d == null) {
                c33520kM99541d = companion2.m99540c();
            }
            C20457d.m59668d(formatted, modifierM245700c, new ExtendedEGDSTextStyle(1, 0.0f, jM134875e, jM134875e2, new AbstractC52073a.d(enumC52076d, null, 0, c33520kM99541d, 6, null), 2, null), null, interfaceC3048aMo12172C, ExtendedEGDSTextStyle.f70439f << 6, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.i2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9373h3.m36849f0(displayPrice, priceSummaryV2Config, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d0 */
    public static final Unit m36845d0(DisplayPrice displayPrice, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityLabel = displayPrice.getPrice().getAccessibilityLabel();
        if (accessibilityLabel == null) {
            accessibilityLabel = displayPrice.getPrice().getFormatted();
        }
        C77035t.m241632d0(semantics, accessibilityLabel);
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m36847e0(Function1 function1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC9428u1.LeadPriceGloballyPositioned(C3350x.m14161f(it), C42769r.m134845f(it.mo14052b()), null));
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m36849f0(DisplayPrice displayPrice, PriceSummaryV2Config priceSummaryV2Config, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36843c0(displayPrice, priceSummaryV2Config, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d4  */
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36851g0(final p587rx.DisplayPrice r4, final com.p063eg.shareduicomponents.pricesummary.PriceSummaryV2Config r5, final kotlin.jvm.functions.Function1<? super com.p063eg.shareduicomponents.pricesummary.AbstractC9428u1, kotlin.Unit> r6, androidx.compose.runtime.InterfaceC3048a r7, final int r8) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.pricesummary.C9373h3.m36851g0(rx.b8, com.eg.shareduicomponents.pricesummary.w1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: h0 */
    public static final Unit m36853h0(DisplayPrice displayPrice, PriceSummaryV2Config priceSummaryV2Config, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36851g0(displayPrice, priceSummaryV2Config, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018d  */
    /* renamed from: i0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36855i0(final p497oy.LodgingEnrichedMessage r24, final kotlin.jvm.functions.Function1<? super com.p063eg.shareduicomponents.pricesummary.AbstractC9428u1, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.pricesummary.C9373h3.m36855i0(oy.n7, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: j0 */
    public static final Unit m36857j0(LodgingEnrichedMessage lodgingEnrichedMessage, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, lodgingEnrichedMessage.getValue());
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m36859k0(Function1 function1, LodgingEnrichedMessageActionTrigger lodgingEnrichedMessageActionTrigger) {
        function1.invoke(new AbstractC9428u1.HandleActionId(lodgingEnrichedMessageActionTrigger.getActionId()));
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m36861l0(LodgingEnrichedMessage lodgingEnrichedMessage, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36855i0(lodgingEnrichedMessage, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final void m36863m0(final DisplayPrice displayPrice, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1243516638);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(displayPrice) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1243516638, i15, -1, "com.eg.shareduicomponents.pricesummary.MessagingMessage (PriceSummaryV2.kt:602)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Messaging Price formatted");
            interfaceC3048aMo12172C.mo12271u(932900066);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(displayPrice);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.pricesummary.m2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9373h3.m36865n0(displayPrice, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(displayPrice.getPrice().getFormatted(), new AbstractC52073a.b(EnumC52076d.f208149f, EnumC52075c.f208137h, 0, null, 12, null), C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.n2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9373h3.m36867o0(displayPrice, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n0 */
    public static final Unit m36865n0(DisplayPrice displayPrice, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityLabel = displayPrice.getPrice().getAccessibilityLabel();
        if (accessibilityLabel == null) {
            accessibilityLabel = displayPrice.getPrice().getFormatted();
        }
        C77035t.m241632d0(semantics, accessibilityLabel);
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final Unit m36867o0(DisplayPrice displayPrice, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36863m0(displayPrice, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0215  */
    /* renamed from: p0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36869p0(androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final com.p063eg.shareduicomponents.pricesummary.PriceSummaryV2GraphqlFragments r21, @org.jetbrains.annotations.NotNull final com.p063eg.shareduicomponents.pricesummary.PriceSummaryV2Config r22, kotlin.jvm.functions.Function1<? super com.p063eg.shareduicomponents.pricesummary.AbstractC9428u1, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.pricesummary.C9373h3.m36869p0(androidx.compose.ui.Modifier, com.eg.shareduicomponents.pricesummary.x1, com.eg.shareduicomponents.pricesummary.w1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q0 */
    public static final void m36871q0(final PriceSummaryV2GraphqlFragments priceSummaryV2GraphqlFragments, final PriceSummaryV2Config priceSummaryV2Config, final Function1<? super AbstractC9428u1, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-625108740);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(priceSummaryV2GraphqlFragments) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(priceSummaryV2Config) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-625108740, i15, -1, "com.eg.shareduicomponents.pricesummary.PriceSummaryV2 (PriceSummaryV2.kt:325)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            interfaceC3048aMo12172C.mo12271u(1817079205);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(priceSummaryV2Config);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(interfaceC74590vM234673a, priceSummaryV2Config, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167426f(priceSummaryV2GraphqlFragments, priceSummaryV2Config, (Function2) objMo12199O, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048aMo12172C.mo12271u(1817094201);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(priceSummaryV2GraphqlFragments);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = Boolean.valueOf(m36830S(priceSummaryV2GraphqlFragments));
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            boolean zBooleanValue = ((Boolean) objMo12199O2).booleanValue();
            interfaceC3048aMo12172C.mo12262r();
            priceSummaryV2Config.m36924i(zBooleanValue);
            List<PriceDisplayMessage> listM36925a = priceSummaryV2GraphqlFragments.m36925a();
            interfaceC3048aMo12172C.mo12271u(1817097859);
            if (listM36925a != null) {
                for (PriceDisplayMessage priceDisplayMessage : listM36925a) {
                    interfaceC3048aMo12172C.mo12271u(2086187599);
                    m36825N(priceDisplayMessage.m208341b(), priceSummaryV2Config, function1, interfaceC3048aMo12172C, i15 & 1008);
                    interfaceC3048aMo12172C.mo12262r();
                }
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            LodgingEnrichedMessage reassuranceMessage = priceSummaryV2GraphqlFragments.getReassuranceMessage();
            if (reassuranceMessage != null) {
                m36809E0(reassuranceMessage, priceSummaryV2Config.m36922g(), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.w2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9373h3.m36801A0(priceSummaryV2GraphqlFragments, priceSummaryV2Config, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r0 */
    public static final void m36873r0(final LodgingPriceSection.PriceSummary priceSummary, @NotNull PriceSummaryV2Config config, Modifier modifier, Function1<? super AbstractC9428u1, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        List<PriceDisplayMessage> arrayList;
        final PriceSummaryV2Config priceSummaryV2Config;
        final Modifier modifier2;
        final Function1<? super AbstractC9428u1, Unit> function12;
        LodgingPriceSection.ReassuranceMessage reassuranceMessage;
        List<LodgingPriceSection.DisplayMessagesV2> listM184295b;
        Intrinsics.checkNotNullParameter(config, "config");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(134410485);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(priceSummary) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(config) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        int i18 = i15 & 8;
        if (i18 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function12 = function1;
            modifier2 = modifier;
            priceSummaryV2Config = config;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(1816945932);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.pricesummary.q2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C9373h3.m36881v0((AbstractC9428u1) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super AbstractC9428u1, Unit> function13 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(134410485, i16, -1, "com.eg.shareduicomponents.pricesummary.PriceSummaryV2 (PriceSummaryV2.kt:210)");
            }
            if (priceSummary == null || (listM184295b = priceSummary.m184295b()) == null) {
                arrayList = null;
            } else {
                List<LodgingPriceSection.DisplayMessagesV2> list = listM184295b;
                arrayList = new ArrayList<>(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((LodgingPriceSection.DisplayMessagesV2) it.next()).getPriceDisplayMessage());
                }
            }
            LodgingEnrichedMessage lodgingEnrichedMessage = (priceSummary == null || (reassuranceMessage = priceSummary.getReassuranceMessage()) == null) ? null : reassuranceMessage.getLodgingEnrichedMessage();
            List<PriceDisplayMessage> listM36832U = priceSummary != null ? m36832U(priceSummary) : null;
            if (arrayList == null) {
                arrayList = listM36832U;
            }
            m36869p0(modifier3, new PriceSummaryV2GraphqlFragments(arrayList, lodgingEnrichedMessage), config, function13, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | ((i16 << 3) & 896) | (i16 & 7168), 0);
            priceSummaryV2Config = config;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
            function12 = function13;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.r2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9373h3.m36883w0(priceSummary, priceSummaryV2Config, modifier2, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s0 */
    public static final void m36875s0(final Offer offer, @NotNull PriceSummaryV2Config config, Modifier modifier, Function1<? super AbstractC9428u1, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final PriceSummaryV2Config priceSummaryV2Config;
        final Modifier modifier2;
        final Function1<? super AbstractC9428u1, Unit> function12;
        Offer.Price price;
        Intrinsics.checkNotNullParameter(config, "config");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(245381112);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(offer) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(config) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        int i18 = i15 & 8;
        if (i18 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function12 = function1;
            modifier2 = modifier;
            priceSummaryV2Config = config;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(1816881836);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.pricesummary.z1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C9373h3.m36803B0((AbstractC9428u1) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super AbstractC9428u1, Unit> function13 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(245381112, i16, -1, "com.eg.shareduicomponents.pricesummary.PriceSummaryV2 (PriceSummaryV2.kt:151)");
            }
            m36877t0((offer == null || (price = offer.getPrice()) == null) ? null : price.getPropertyPrice(), config, modifier3, function13, interfaceC3048aMo12172C, i16 & 8176, 0);
            priceSummaryV2Config = config;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
            function12 = function13;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.k2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9373h3.m36805C0(offer, priceSummaryV2Config, modifier2, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t0 */
    public static final void m36877t0(final PropertyPrice propertyPrice, @NotNull PriceSummaryV2Config config, Modifier modifier, Function1<? super AbstractC9428u1, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        List<PriceDisplayMessage> arrayList;
        final PriceSummaryV2Config priceSummaryV2Config;
        final Modifier modifier2;
        final Function1<? super AbstractC9428u1, Unit> function12;
        PropertyPrice.ReassuranceMessage reassuranceMessage;
        List<PropertyPrice.DisplayMessage> listM221057c;
        Intrinsics.checkNotNullParameter(config, "config");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1753198048);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(propertyPrice) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(config) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        int i18 = i15 & 8;
        if (i18 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function12 = function1;
            modifier2 = modifier;
            priceSummaryV2Config = config;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(1816909356);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.pricesummary.o2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C9373h3.m36807D0((AbstractC9428u1) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super AbstractC9428u1, Unit> function13 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1753198048, i16, -1, "com.eg.shareduicomponents.pricesummary.PriceSummaryV2 (PriceSummaryV2.kt:177)");
            }
            if (propertyPrice == null || (listM221057c = propertyPrice.m221057c()) == null) {
                arrayList = null;
            } else {
                List<PropertyPrice.DisplayMessage> list = listM221057c;
                arrayList = new ArrayList<>(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((PropertyPrice.DisplayMessage) it.next()).getPriceDisplayMessage());
                }
            }
            LodgingEnrichedMessage lodgingEnrichedMessage = (propertyPrice == null || (reassuranceMessage = propertyPrice.getReassuranceMessage()) == null) ? null : reassuranceMessage.getLodgingEnrichedMessage();
            List<PriceDisplayMessage> listM36833V = propertyPrice != null ? m36833V(propertyPrice) : null;
            if (arrayList == null) {
                arrayList = listM36833V;
            }
            m36869p0(modifier3, new PriceSummaryV2GraphqlFragments(arrayList, lodgingEnrichedMessage), config, function13, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | ((i16 << 3) & 896) | (i16 & 7168), 0);
            priceSummaryV2Config = config;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
            function12 = function13;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.p2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9373h3.m36879u0(propertyPrice, priceSummaryV2Config, modifier2, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u0 */
    public static final Unit m36879u0(PropertyPrice propertyPrice, PriceSummaryV2Config priceSummaryV2Config, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36877t0(propertyPrice, priceSummaryV2Config, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final Unit m36881v0(AbstractC9428u1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final Unit m36883w0(LodgingPriceSection.PriceSummary priceSummary, PriceSummaryV2Config priceSummaryV2Config, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36873r0(priceSummary, priceSummaryV2Config, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final Unit m36885x0(AbstractC9428u1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: y0 */
    public static final Unit m36887y0(Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14, AbstractC9428u1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC9428u1.InternalShowDisclaimer) {
            AbstractC9428u1.InternalShowDisclaimer internalShowDisclaimer = (AbstractC9428u1.InternalShowDisclaimer) it;
            if (internalShowDisclaimer.getIsCenter()) {
                function1.invoke(AbstractC9428u1.a.f46046a);
                interfaceC53449i1.setValue(internalShowDisclaimer.getDisclaimerText());
                interfaceC53449i12.setValue(Boolean.TRUE);
            } else {
                interfaceC53449i13.setValue(internalShowDisclaimer.getDisclaimerText());
                interfaceC53449i14.setValue(Boolean.TRUE);
            }
        } else {
            function1.invoke(it);
        }
        return Unit.f159932a;
    }

    /* renamed from: z0 */
    public static final Unit m36889z0(Modifier modifier, PriceSummaryV2GraphqlFragments priceSummaryV2GraphqlFragments, PriceSummaryV2Config priceSummaryV2Config, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36869p0(modifier, priceSummaryV2GraphqlFragments, priceSummaryV2Config, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
