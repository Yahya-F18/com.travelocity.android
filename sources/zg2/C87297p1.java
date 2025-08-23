package zg2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.pricesummary.AbstractC9428u1;
import com.p063eg.shareduicomponents.pricesummary.C9373h3;
import com.p063eg.shareduicomponents.pricesummary.EnumC9432v1;
import com.p063eg.shareduicomponents.pricesummary.EnumC9444y1;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryV2Config;
import dd3.EnumC21643f;
import du3.C23268a;
import ge.EgdsHeading;
import il2.C34897n;
import iz2.InterfaceC35841c;
import java.util.Iterator;
import java.util.List;
import jc2.C36490a;
import kotlin.C20502s;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lf2.C43751a;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DateRangeInput;
import md0.PropertyDateRangeInput;
import md0.PropertySearchCriteriaInput;
import md0.lr2;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import mr1.C53095d;
import ni2.C55186f;
import ni2.C55212s;
import ni2.LodgingEnrichedMessageData;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p497oy.LodgingEnrichedMessage;
import p587rx.DisplayPrice;
import p587rx.PriceDisplayMessage;
import p685vy.PropertyPriceSummaryQuery;
import pq1.C60875j;
import q10.EgdsSearchFormTravelersField;
import qq1.C62931l;
import rz2.C66903q;
import sy.Offer;
import sy.PropertyPrice;
import sy.RatePlan;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vb3.AbstractC77610d;
import vb3.EnumC77614h;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;
import zg2.AbstractC87321w;

/* compiled from: PropertyPriceSummary.kt */
@Metadata(m122959d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0098\u0001\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a~\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u001c\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00152!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001ai\u0010'\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u000526\u0010&\u001a2\u0012\u0013\u0012\u00110#¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00140\"H\u0003¢\u0006\u0004\b'\u0010(\u001aO\u0010/\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010-H\u0003¢\u0006\u0004\b/\u00100\u001a\u0017\u00101\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b1\u00102\u001a\u0017\u00103\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b3\u00102\u001a\u0017\u00104\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\bH\u0001¢\u0006\u0004\b4\u00105\u001a\u0017\u00106\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\bH\u0003¢\u0006\u0004\b6\u00105\u001a\u001d\u00109\u001a\u00020\u00142\f\u00108\u001a\b\u0012\u0004\u0012\u0002070\u001fH\u0003¢\u0006\u0004\b9\u0010:\u001a\u001d\u0010=\u001a\u00020\u00142\f\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u001fH\u0003¢\u0006\u0004\b=\u0010:\u001a7\u0010@\u001a\u00020\u00142\b\u0010?\u001a\u0004\u0018\u00010>2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140\u000fH\u0003¢\u0006\u0004\b@\u0010A\u001a#\u0010C\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010)2\b\u0010B\u001a\u0004\u0018\u00010+H\u0001¢\u0006\u0004\bC\u0010D\u001aQ\u0010M\u001a\u00020\u00142\b\u0010F\u001a\u0004\u0018\u00010E2\b\u0010H\u001a\u0004\u0018\u00010G2\b\u0010J\u001a\u0004\u0018\u00010I2\u0006\u0010K\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020\u00140\u000fH\u0003¢\u0006\u0004\bM\u0010N\u001a\u0017\u0010O\u001a\u0004\u0018\u00010)*\u0004\u0018\u00010IH\u0002¢\u0006\u0004\bO\u0010P\u001a\u0015\u0010R\u001a\u0004\u0018\u00010Q*\u00020\u0005H\u0000¢\u0006\u0004\bR\u0010S¨\u0006U²\u0006\u000e\u0010T\u001a\u00020#8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/u40;", "context", "", "propertyId", "Lma/w0;", "Lmd0/w23;", "propertySearchCriteriaInput", "Luz2/d;", "Lvy/b$c;", "result", "Landroidx/compose/ui/Modifier;", "modifier", "", "isLoyaltyActive", "showPriceSummarySelectors", "Lkotlin/Function1;", "Lzg2/w;", "Lkotlin/ParameterName;", "name", "action", "", "Lkotlin/Function0;", "affirmComponent", "Liz2/c;", "forceRefresh", "R", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Luz2/d;Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Liz2/c;Landroidx/compose/runtime/a;II)V", "data", "shouldShowPropertyPriceSummary", "Q", "(Landroidx/compose/ui/Modifier;Lvy/b$c;Lmd0/u40;Ljava/lang/String;ZLmd0/w23;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "", "Lvy/b$u;", "tnlFields", "Lkotlin/Function2;", "", "daysToAdd", "toastMessage", "onUpsellLinkClicked", "n0", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lmd0/w23;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lsy/nm;", "pricePerNightData", "Lsy/qt$s;", "discountBadgeData", "Lvy/b$o;", "ratePlanFragments", "O", "(Lvy/b$c;Ljava/lang/String;Lmd0/w23;Lmd0/u40;Lsy/nm;Lsy/qt$s;Lvy/b$o;Landroidx/compose/runtime/a;I)V", "i0", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "G", "f0", "(Lvy/b$c;Landroidx/compose/runtime/a;I)V", "A", "Lvy/b$d;", "displayMessages", "C", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lrx/ha$a;", "lineItems", "E", "Lq10/k1;", "travelersFieldData", "k0", "(Lq10/k1;Lmd0/w23;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "badgeData", "K", "(Lsy/nm;Lsy/qt$s;Landroidx/compose/runtime/a;I)V", "Lvy/b$p;", "singleUnitOffer", "Lvy/b$q;", "singleUnitOfferDialog", "Lsy/qt;", "ratePlan", "isDateless", "reserveButtonHandler", "I", "(Lvy/b$p;Lvy/b$q;Lsy/qt;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "r0", "(Lsy/qt;)Lsy/nm;", "Lmd0/lc0;", "q0", "(Lmd0/w23;)Lmd0/lc0;", "bottomBarHeight", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zg2.p1 */
/* loaded from: classes19.dex */
public final class C87297p1 {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zg2.p1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f361412d;

        /* renamed from: e */
        public /* synthetic */ Object f361413e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f361414f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f361415g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f361416h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f361417i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f361414f = interfaceC77835d;
            this.f361415g = coroutineContext;
            this.f361416h = function1;
            this.f361417i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f361414f, this.f361415g, this.f361416h, this.f361417i, continuation);
            aVar.f361413e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f361412d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f361413e;
            this.f361414f.subscribe(Reflection.m123839c(C53095d.class), interfaceC84103o0, this.f361415g, this.f361416h, this.f361417i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyPriceSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zg2.p1$b */
    public static final class b implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Integer> f361418d;

        public b(InterfaceC53449i1<Integer> interfaceC53449i1) {
            this.f361418d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final Modifier m274255a(Modifier composedConditional, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composedConditional, "$this$composedConditional");
            interfaceC3048a.mo12271u(1495594590);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1495594590, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.PropertyPriceSummary.<anonymous>.<anonymous> (PropertyPriceSummary.kt:174)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(composedConditional, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), C20502s.m59796c(C87297p1.m274218d0(this.f361418d), null, interfaceC3048a, 0, 1));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM7351n;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m274255a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: PropertyPriceSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zg2.p1$c */
    public static final class c implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Integer> f361419d;

        public c(InterfaceC53449i1<Integer> interfaceC53449i1) {
            this.f361419d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final Modifier m274256a(Modifier composedConditional, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composedConditional, "$this$composedConditional");
            interfaceC3048a.mo12271u(575816637);
            if (C3049b.m12463J()) {
                C3049b.m12472S(575816637, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.PropertyPriceSummary.<anonymous>.<anonymous> (PropertyPriceSummary.kt:182)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(composedConditional, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, C20502s.m59796c(C87297p1.m274218d0(this.f361419d), null, interfaceC3048a, 0, 1), 5, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM7352o;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m274256a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: PropertyPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.PropertyPriceSummaryKt$UpsellBannerContent$1$1", m123675f = "PropertyPriceSummary.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zg2.p1$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f361420d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f361421e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC74590v interfaceC74590v, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f361421e = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f361421e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f361420d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v.a.m234668b(this.f361421e, C87292o0.INSTANCE.m274178a(), null, 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final void m274185A(final PropertyPriceSummaryQuery.Data data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        PropertyPriceSummaryQuery.StickyBar stickyBar;
        PropertyPriceSummaryQuery.PropertyPrice propertyPrice;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(853392506);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(853392506, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.DatelessMuvrPriceBreakdown (PropertyPriceSummary.kt:495)");
            }
            PropertyPriceSummaryQuery.PropertyOffers propertyOffers = data.getPropertyOffers();
            List<PropertyPriceSummaryQuery.DisplayMessage> listM246688a = (propertyOffers == null || (stickyBar = propertyOffers.getStickyBar()) == null || (propertyPrice = stickyBar.getPropertyPrice()) == null) ? null : propertyPrice.m246688a();
            if (listM246688a != null) {
                m274187C(listM246688a, interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.e1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87297p1.m274186B(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m274186B(PropertyPriceSummaryQuery.Data data, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274185A(data, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m274187C(final List<PropertyPriceSummaryQuery.DisplayMessage> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2008925330);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2008925330, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.DatelessMuvrPriceBreakdownDisplayMessages (PropertyPriceSummary.kt:504)");
            }
            List<PropertyPriceSummaryQuery.DisplayMessage> list2 = !list.isEmpty() ? list : null;
            if (list2 != null) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    m274189E(((PropertyPriceSummaryQuery.DisplayMessage) it.next()).getPriceDisplayMessage().m208341b(), interfaceC3048aMo12172C, 0);
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.f1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87297p1.m274188D(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m274188D(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274187C(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m274189E(final List<PriceDisplayMessage.LineItem> list, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1218201741);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1218201741, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.DatelessMuvrPriceBreakdownLineItem (PropertyPriceSummary.kt:513)");
            }
            for (PriceDisplayMessage.LineItem lineItem : list) {
                DisplayPrice displayPrice = lineItem.getDisplayPrice();
                interfaceC3048aMo12172C.mo12271u(2008786949);
                if (displayPrice != null) {
                    C18465v0.m46468a(displayPrice.getPrice().getFormatted(), Intrinsics.m123810e(displayPrice.getRole(), "LEAD") ? new AbstractC52073a.f(EnumC52076d.f208150g, null, 0, null, 14, null) : new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3, 60);
                }
                interfaceC3048aMo12172C.mo12262r();
                LodgingEnrichedMessage lodgingEnrichedMessage = lineItem.getLodgingEnrichedMessage();
                interfaceC3048aMo12172C.mo12271u(2008799859);
                if (lodgingEnrichedMessage != null) {
                    C55212s.m171806o(C55186f.m171760d(lodgingEnrichedMessage, null, null, 0, null, 15, null), null, null, 0.0f, null, false, interfaceC3048aMo12172C, LodgingEnrichedMessageData.f218456h, 62);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.g1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87297p1.m274190F(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m274190F(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274189E(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m274191G(@NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1402342710);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1402342710, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.Loading (PropertyPriceSummary.kt:420)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "Property price summary loading");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18452r.m46347a(C2043r1.m7573h(companion3, 0.0f, 1, null), interfaceC3048aMo12172C, 6);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            C60875j.m190242r(null, null, null, null, null, 0.0f, null, interfaceC3048aMo12172C, 384, 123);
            C2809s0.m11172a(C1998d1.m7350m(companion3, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 1, null), 0L, 0.0f, 0.0f, interfaceC3048aMo12172C, 0, 14);
            EnumC21643f enumC21643f = EnumC21643f.f74846d;
            C60875j.m190242r(null, null, enumC21643f, null, null, c18518c.m48112A5(interfaceC3048aMo12172C, i16), null, interfaceC3048aMo12172C, 384, 91);
            C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48152F5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            C60875j.m190242r(null, null, null, null, null, 0.0f, null, interfaceC3048aMo12172C, 384, 123);
            C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C60875j.m190233i(InterfaceC2035o1.m7538e(c2038p1, companion3, 0.5f, false, 2, null), null, 0.0f, 0.0f, 0.0f, null, true, null, interfaceC3048aMo12172C, 1572864, 190);
            C2049t1.m7612a(C2043r1.m7557A(companion3, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            C60875j.m190233i(InterfaceC2035o1.m7538e(c2038p1, companion3, 0.5f, false, 2, null), null, 0.0f, 0.0f, 0.0f, null, true, null, interfaceC3048aMo12172C, 1572864, 190);
            interfaceC3048aMo12172C.mo12244l();
            C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            C60875j.m190233i(null, null, 0.0f, 0.0f, 0.0f, null, true, null, interfaceC3048aMo12172C, 1572864, 191);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48152F5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            Modifier modifierM7573h = C2043r1.m7573h(companion3, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7424e(), companion.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            Function0<InterfaceC3377c> function0M14357a3 = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion2.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion2.m14362f());
            C60875j.m190242r(null, EnumC21643f.f74847e, enumC21643f, null, null, c18518c.m48112A5(interfaceC3048aMo12172C, i16), null, interfaceC3048aMo12172C, 432, 89);
            C60875j.m190242r(null, null, null, null, null, c18518c.m48112A5(interfaceC3048aMo12172C, i16), companion.m12807j(), interfaceC3048aMo12172C, 1572864, 31);
            interfaceC3048aMo12172C.mo12244l();
            C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48152F5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87297p1.m274192H(modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m274192H(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274191G(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m274193I(final PropertyPriceSummaryQuery.SingleUnitOffer singleUnitOffer, final PropertyPriceSummaryQuery.SingleUnitOfferDialog singleUnitOfferDialog, final RatePlan ratePlan, final boolean z14, final boolean z15, final Function1<? super RatePlan, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        PropertyPriceSummaryQuery.Trigger trigger;
        PropertyPriceSummaryQuery.Trigger trigger2;
        PropertyPriceSummaryQuery.TotalPrice totalPrice;
        PropertyPriceSummaryQuery.Amount amount;
        PropertyPriceSummaryQuery.TotalPrice totalPrice2;
        PropertyPriceSummaryQuery.Label label;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(604315539);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(singleUnitOffer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(singleUnitOfferDialog) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(ratePlan) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(604315539, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.OffersPriceDetails (PropertyPriceSummary.kt:586)");
            }
            String value = null;
            String value2 = (singleUnitOffer == null || (totalPrice2 = singleUnitOffer.getTotalPrice()) == null || (label = totalPrice2.getLabel()) == null) ? null : label.getValue();
            String value3 = (singleUnitOffer == null || (totalPrice = singleUnitOffer.getTotalPrice()) == null || (amount = totalPrice.getAmount()) == null) ? null : amount.getValue();
            String secondaryValue = (singleUnitOfferDialog == null || (trigger2 = singleUnitOfferDialog.getTrigger()) == null) ? null : trigger2.getSecondaryValue();
            if (singleUnitOfferDialog != null && (trigger = singleUnitOfferDialog.getTrigger()) != null) {
                value = trigger.getValue();
            }
            if (value == null) {
                value = "";
            }
            String str = value;
            int i16 = i15 << 9;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C34897n.m104383v(null, value2, value3, secondaryValue, str, ratePlan, z15, z14, function1, interfaceC3048a2, ((i15 << 12) & 29360128) | (458752 & i16) | ((i15 << 6) & 3670016) | (i16 & 234881024), 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87297p1.m274194J(singleUnitOffer, singleUnitOfferDialog, ratePlan, z14, z15, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m274194J(PropertyPriceSummaryQuery.SingleUnitOffer singleUnitOffer, PropertyPriceSummaryQuery.SingleUnitOfferDialog singleUnitOfferDialog, RatePlan ratePlan, boolean z14, boolean z15, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274193I(singleUnitOffer, singleUnitOfferDialog, ratePlan, z14, z15, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m274195K(final PropertyPrice propertyPrice, final RatePlan.StandardBadge standardBadge, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1518748150);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(propertyPrice) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(standardBadge) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1518748150, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.OffersPricePerNight (PropertyPriceSummary.kt:550)");
            }
            if (propertyPrice == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.b1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C87297p1.m274196L(propertyPrice, standardBadge, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12271u(2125455946);
            if (standardBadge != null) {
                AbstractC77610d.Program program = new AbstractC77610d.Program(EnumC77614h.f316536e);
                Modifier.Companion companion = Modifier.INSTANCE;
                C7810a.m32195a(program, FocusableKt.m6657c(C3519q2.m15206a(companion, "monthly discounts"), false, null, 3, null), standardBadge.getStandardBadge().getText(), null, null, interfaceC3048aMo12172C, AbstractC77610d.Program.f316507d | 48, 24);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            PriceSummaryV2Config priceSummaryV2Config = new PriceSummaryV2Config(EnumC9432v1.f46060e, EnumC9444y1.f46094d, false, null, null, C87310s2.m274286j(interfaceC3048aMo12172C, 0));
            interfaceC3048aMo12172C.mo12271u(2125481158);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: zg2.c1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C87297p1.m274197M((AbstractC9428u1) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C9373h3.m36877t0(propertyPrice, priceSummaryV2Config, null, (Function1) objMo12199O, interfaceC3048aMo12172C, (i15 & 14) | 3072 | (PriceSummaryV2Config.f46072g << 3), 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: zg2.d1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87297p1.m274198N(propertyPrice, standardBadge, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m274196L(PropertyPrice propertyPrice, RatePlan.StandardBadge standardBadge, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274195K(propertyPrice, standardBadge, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m274197M(AbstractC9428u1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m274198N(PropertyPrice propertyPrice, RatePlan.StandardBadge standardBadge, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274195K(propertyPrice, standardBadge, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f8  */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m274199O(final p685vy.PropertyPriceSummaryQuery.Data r18, final java.lang.String r19, final md0.PropertySearchCriteriaInput r20, final md0.ContextInput r21, final sy.PropertyPrice r22, final sy.RatePlan.StandardBadge r23, final p685vy.PropertyPriceSummaryQuery.RatePlan r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zg2.C87297p1.m274199O(vy.b$c, java.lang.String, md0.w23, md0.u40, sy.nm, sy.qt$s, vy.b$o, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: P */
    public static final Unit m274200P(PropertyPriceSummaryQuery.Data data, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, ContextInput contextInput, PropertyPrice propertyPrice, RatePlan.StandardBadge standardBadge, PropertyPriceSummaryQuery.RatePlan ratePlan, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274199O(data, str, propertySearchCriteriaInput, contextInput, propertyPrice, standardBadge, ratePlan, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x073d  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x07c8  */
    /* JADX WARN: Removed duplicated region for block: B:355:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0121  */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14, types: [int] */
    /* JADX WARN: Type inference failed for: r11v48 */
    /* JADX WARN: Type inference failed for: r11v49 */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m274201Q(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r38, @org.jetbrains.annotations.NotNull final p685vy.PropertyPriceSummaryQuery.Data r39, @org.jetbrains.annotations.NotNull final md0.ContextInput r40, @org.jetbrains.annotations.NotNull java.lang.String r41, boolean r42, md0.PropertySearchCriteriaInput r43, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r44, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super zg2.AbstractC87321w, kotlin.Unit> r45, final boolean r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 2017
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zg2.C87297p1.m274201Q(androidx.compose.ui.Modifier, vy.b$c, md0.u40, java.lang.String, boolean, md0.w23, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010d  */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m274202R(@org.jetbrains.annotations.NotNull final md0.ContextInput r22, @org.jetbrains.annotations.NotNull final java.lang.String r23, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r24, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p685vy.PropertyPriceSummaryQuery.Data> r25, androidx.compose.p019ui.Modifier r26, boolean r27, boolean r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super zg2.AbstractC87321w, kotlin.Unit> r29, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r30, iz2.InterfaceC35841c r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 751
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zg2.C87297p1.m274202R(md0.u40, java.lang.String, ma.w0, uz2.d, androidx.compose.ui.Modifier, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: S */
    public static final Unit m274203S(InterfaceC35841c interfaceC35841c, C53095d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m274204T(ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, AbstractC76863d abstractC76863d, Modifier modifier, boolean z14, boolean z15, Function1 function1, Function2 function2, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m274202R(contextInput, str, abstractC46506w0, abstractC76863d, modifier, z14, z15, function1, function2, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m274205U(Function1 function1, int i14, String toastMessage) {
        Intrinsics.checkNotNullParameter(toastMessage, "toastMessage");
        function1.invoke(new AbstractC87321w.UpsellBannerNewEndDate(i14, toastMessage));
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m274206V(Function1 function1) {
        function1.invoke(AbstractC87321w.c.f361490a);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m274207W(Function1 function1, DateRangeInput dateRangeInput) {
        function1.invoke(new AbstractC87321w.DatesChanged(dateRangeInput));
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m274208X(Function1 function1, AbstractC87321w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m274209Y(Function1 function1, RatePlan it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC87321w.ReserveButtonPressed(it));
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m274210Z(Function1 function1, boolean z14) {
        lr2 lr2Var = lr2.f195198h;
        if (!z14) {
            lr2Var = null;
        }
        if (lr2Var == null) {
            lr2Var = lr2.f195197g;
        }
        function1.invoke(new AbstractC87321w.LoyaltyPointsSwitchChanged(lr2Var));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m274212a0(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        m274220e0(interfaceC53449i1, C42769r.m134845f(coordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m274214b0(InterfaceC77835d interfaceC77835d, String str, RatePlan it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC77835d.publish(new C43751a(new C43751a.BottomBarButtonTopic(str), null, 2, null));
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m274216c0(Modifier modifier, PropertyPriceSummaryQuery.Data data, ContextInput contextInput, String str, boolean z14, PropertySearchCriteriaInput propertySearchCriteriaInput, Function2 function2, Function1 function1, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m274201Q(modifier, data, contextInput, str, z14, propertySearchCriteriaInput, function2, function1, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final int m274218d0(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: e0 */
    public static final void m274220e0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: f0 */
    public static final void m274222f0(@NotNull final PropertyPriceSummaryQuery.Data data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        PropertyPriceSummaryQuery.ListingsHeader listingsHeader;
        String text;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(847211062);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(847211062, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.PropertyPriceSummaryHeader (PropertyPriceSummary.kt:476)");
            }
            PropertyPriceSummaryQuery.PropertyOffers propertyOffers = data.getPropertyOffers();
            if (propertyOffers == null || (listingsHeader = propertyOffers.getListingsHeader()) == null || (text = listingsHeader.getText()) == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.u0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C87297p1.m274224g0(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C62931l.m195906b(C3519q2.m15206a(companion, "Price Summary Header showing"), new EgdsHeading(text, um0.f202304k), null, null, 0, interfaceC3048aMo12172C, 6, 28);
            if (!C36490a.m109007d((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()))) {
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: zg2.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87297p1.m274226h0(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g0 */
    public static final Unit m274224g0(PropertyPriceSummaryQuery.Data data, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274222f0(data, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m274226h0(PropertyPriceSummaryQuery.Data data, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274222f0(data, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final void m274228i0(@NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1737329240);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1737329240, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.PropertyPriceSummaryLoading (PropertyPriceSummary.kt:411)");
            }
            if (C87310s2.m274286j(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(-1581080178);
                C87310s2.m274284h(modifier, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1581024192);
                m274191G(modifier, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.h1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87297p1.m274230j0(modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j0 */
    public static final Unit m274230j0(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274228i0(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final void m274232k0(EgdsSearchFormTravelersField egdsSearchFormTravelersField, PropertySearchCriteriaInput propertySearchCriteriaInput, final Function1<? super AbstractC87321w, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final EgdsSearchFormTravelersField egdsSearchFormTravelersField2;
        final PropertySearchCriteriaInput propertySearchCriteriaInput2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(745512077);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsSearchFormTravelersField) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(propertySearchCriteriaInput) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            egdsSearchFormTravelersField2 = egdsSearchFormTravelersField;
            propertySearchCriteriaInput2 = propertySearchCriteriaInput;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(745512077, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.TravelerSelector (PropertyPriceSummary.kt:537)");
            }
            interfaceC3048aMo12172C.mo12271u(-1730603702);
            boolean z14 = (i15 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function3() { // from class: zg2.y0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return C87297p1.m274234l0(function1, ((Integer) obj).intValue(), (List) obj2, ((Boolean) obj3).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            egdsSearchFormTravelersField2 = egdsSearchFormTravelersField;
            propertySearchCriteriaInput2 = propertySearchCriteriaInput;
            C87246c2.m274087l(egdsSearchFormTravelersField2, propertySearchCriteriaInput2, null, (Function3) objMo12199O, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87297p1.m274236m0(egdsSearchFormTravelersField2, propertySearchCriteriaInput2, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l0 */
    public static final Unit m274234l0(Function1 function1, int i14, List list, boolean z14) {
        function1.invoke(new AbstractC87321w.TravelersSelected(i14, list, z14));
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m274236m0(EgdsSearchFormTravelersField egdsSearchFormTravelersField, PropertySearchCriteriaInput propertySearchCriteriaInput, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274232k0(egdsSearchFormTravelersField, propertySearchCriteriaInput, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final void m274238n0(final Modifier modifier, final List<PropertyPriceSummaryQuery.TnlField> list, final PropertySearchCriteriaInput propertySearchCriteriaInput, final Function2<? super Integer, ? super String, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2111542926);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(propertySearchCriteriaInput) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2111542926, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.UpsellBannerContent (PropertyPriceSummary.kt:346)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(-2060170334);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new d(tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            C87275k.m274117i(list, propertySearchCriteriaInput, function2, modifier, interfaceC3048aMo12172C, ((i16 >> 3) & 1022) | ((i16 << 9) & 7168), 0);
            C87299q.m274263g(modifier, list, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87297p1.m274240o0(modifier, list, propertySearchCriteriaInput, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o0 */
    public static final Unit m274240o0(Modifier modifier, List list, PropertySearchCriteriaInput propertySearchCriteriaInput, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274238n0(modifier, list, propertySearchCriteriaInput, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final DateRangeInput m274244q0(@NotNull PropertySearchCriteriaInput propertySearchCriteriaInput) {
        Intrinsics.checkNotNullParameter(propertySearchCriteriaInput, "<this>");
        PropertyDateRangeInput propertyDateRangeInputM146515a = propertySearchCriteriaInput.getPrimary().m153515c().m146515a();
        if (propertyDateRangeInputM146515a == null) {
            return null;
        }
        return new DateRangeInput(propertyDateRangeInputM146515a.getCheckOutDate(), propertyDateRangeInputM146515a.getCheckInDate());
    }

    /* renamed from: r0 */
    public static final PropertyPrice m274246r0(RatePlan ratePlan) {
        List<RatePlan.PriceDetail> listM221648q;
        RatePlan.PriceDetail priceDetail;
        Offer offer;
        Offer.Price price;
        if (ratePlan == null || (listM221648q = ratePlan.m221648q()) == null || (priceDetail = (RatePlan.PriceDetail) CollectionsKt.firstOrNull(listM221648q)) == null || (offer = priceDetail.getOffer()) == null || (price = offer.getPrice()) == null) {
            return null;
        }
        return price.getPropertyPrice();
    }
}
