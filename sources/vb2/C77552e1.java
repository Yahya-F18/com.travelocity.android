package vb2;

import a03.InterfaceC0087n;
import android.content.res.Resources;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2738f2;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.lodging.C9324R;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly.LodgingPriceInsightTrackingView;
import md0.ContextInput;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import p307i2.C33519j;
import p363jy.PriceTrackingHeaderQuery;
import p396l2.C42759h;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import s72.C68042r;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vb2.C77552e1;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LodgingPriceAlertsIntroBottomSheet.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aQ\u0010\t\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001aC\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000eH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0015\u001a\u00020\u00052\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u0018\u001a\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001c\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001c\u0010\u001b\u001a\u000f\u0010\u001d\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001d\u0010\u001b¨\u0006\"²\u0006\u0012\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\nX\u008a\u0084\u0002²\u0006\f\u0010!\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, m122960d2 = {"", "propertyId", "", "freshInstall", "Lkotlin/Function0;", "", "onSheetShown", "onSheetHidden", "otherContent", "E", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "isSheetVisible", "N", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function1;", "Lke/l;", "handleHideBottomSheet", "Lcd3/d;", "X", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lcd3/d;", "onBottomButtonClick", "x", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "onClick", Defaults.ABLY_VERSION_PARAM, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "A", "(Landroidx/compose/runtime/a;I)V", "C", "s", "Luz2/d;", "Ljy/c$b;", "headerState", "shouldShowSheet", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vb2.e1 */
/* loaded from: classes19.dex */
public final class C77552e1 {

    /* compiled from: LodgingPriceAlertsIntroBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vb2.e1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f316226d;

        public a(Function0<Unit> function0) {
            this.f316226d = function0;
        }

        /* renamed from: h */
        public static final Unit m243358h(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m243359g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1417882004, i14, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.LodgingPriceAlertsBottomSheetContent.<anonymous> (LodgingPriceAlertsIntroBottomSheet.kt:192)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7561E(C2043r1.m7573h(C3519q2.m15206a(companion, "PRICE_ALERT_INTRO_CONTAINER"), 0.0f, 1, null), null, false, 3, null), C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion2.m12804g();
            Function0<Unit> function0 = this.f316226d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, bVarM12804g, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C77552e1.m243349s(interfaceC3048a, 0);
            interfaceC3048a.mo12271u(-1184763319);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: vb2.d1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C77552e1.a.m243358h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(companion, true, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM241497e);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C77552e1.m243308C(interfaceC3048a, 0);
            C77552e1.m243306A(interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            C77552e1.m243352v(function0, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m243359g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPriceAlertsIntroBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.LodgingPriceAlertsIntroBottomSheetKt$LodgingPriceAlertsIntroBottomSheet$4$1", m123675f = "LodgingPriceAlertsIntroBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vb2.e1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f316227d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PriceTrackingHeaderQuery.Data> f316228e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f316229f;

        /* renamed from: g */
        public final /* synthetic */ String f316230g;

        /* renamed from: h */
        public final /* synthetic */ ViewMetadata f316231h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0087n<PriceTrackingHeaderQuery.Data> interfaceC0087n, ContextInput contextInput, String str, ViewMetadata viewMetadata, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f316228e = interfaceC0087n;
            this.f316229f = contextInput;
            this.f316230g = str;
            this.f316231h = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f316228e, this.f316229f, this.f316230g, this.f316231h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f316227d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m244b(this.f316228e, new PriceTrackingHeaderQuery(this.f316229f, true, this.f316230g, null, 8, null), null, null, false, this.f316231h, 14, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPriceAlertsIntroBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.LodgingPriceAlertsIntroBottomSheetKt$LodgingPriceAlertsIntroBottomSheetInternal$2$1", m123675f = "LodgingPriceAlertsIntroBottomSheet.kt", m123676l = {142, 146}, m123677m = "invokeSuspend")
    /* renamed from: vb2.e1$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f316232d;

        /* renamed from: e */
        public final /* synthetic */ boolean f316233e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f316234f;

        /* renamed from: g */
        public final /* synthetic */ C2738f2 f316235g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f316236h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f316237i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f316238j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, InterfaceC53449i1<Boolean> interfaceC53449i1, C2738f2 c2738f2, InterfaceC74590v interfaceC74590v, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f316233e = z14;
            this.f316234f = interfaceC53449i1;
            this.f316235g = c2738f2;
            this.f316236h = interfaceC74590v;
            this.f316237i = function0;
            this.f316238j = function02;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f316233e, this.f316234f, this.f316235g, this.f316236h, this.f316237i, this.f316238j, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
        
            if (r5.m10814n(r4) == r0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
        
            if (r5.m10810j(r4) == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f316232d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r5)
                goto L63
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.m122984b(r5)
                goto L47
            L1e:
                kotlin.ResultKt.m122984b(r5)
                boolean r5 = r4.f316233e
                if (r5 == 0) goto L58
                n0.i1<java.lang.Boolean> r5 = r4.f316234f
                java.lang.Object r5 = r5.getValue()
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 != 0) goto L58
                n0.i1<java.lang.Boolean> r5 = r4.f316234f
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r3)
                r5.setValue(r1)
                androidx.compose.material.f2 r5 = r4.f316235g
                r4.f316232d = r3
                java.lang.Object r5 = r5.m10814n(r4)
                if (r5 != r0) goto L47
                goto L62
            L47:
                tz2.v r5 = r4.f316236h
                vb2.c r0 = vb2.C77544c.f316196a
                ke.n r0 = r0.m243291c()
                s72.C68042r.m213551n(r5, r0)
                kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r4.f316237i
                r4.invoke()
                goto L68
            L58:
                androidx.compose.material.f2 r5 = r4.f316235g
                r4.f316232d = r2
                java.lang.Object r5 = r5.m10810j(r4)
                if (r5 != r0) goto L63
            L62:
                return r0
            L63:
                kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r4.f316238j
                r4.invoke()
            L68:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: vb2.C77552e1.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPriceAlertsIntroBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.LodgingPriceAlertsIntroBottomSheetKt$LodgingPriceAlertsIntroBottomSheetInternal$handleHideBottomSheet$1$1$1", m123675f = "LodgingPriceAlertsIntroBottomSheet.kt", m123676l = {153}, m123677m = "invokeSuspend")
    /* renamed from: vb2.e1$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f316239d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f316240e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C2738f2 c2738f2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f316240e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f316240e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f316239d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f316240e;
                this.f316239d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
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

    /* compiled from: LodgingPriceAlertsIntroBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vb2.e1$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<ClientSideAnalytics, Unit> f316241d;

        /* JADX WARN: Multi-variable type inference failed */
        public e(Function1<? super ClientSideAnalytics, Unit> function1) {
            this.f316241d = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m243361h(Function1 function1) {
            function1.invoke(C77544c.f316196a.m243289a());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m243362g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-735799753, i14, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.getLodgingPriceAlertBottomSheetStyleAndContent.<anonymous> (LodgingPriceAlertsIntroBottomSheet.kt:182)");
            }
            interfaceC3048a.mo12271u(2106458332);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f316241d);
            final Function1<ClientSideAnalytics, Unit> function1 = this.f316241d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: vb2.f1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77552e1.e.m243361h(function1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C77552e1.m243354x((Function0) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m243362g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m243306A(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(305068097);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(305068097, i14, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.LodgingPriceAlertsBottomSheetMessageText (LodgingPriceAlertsIntroBottomSheet.kt:227)");
            }
            C18465v0.m46468a(C71330i.m223057b(C9324R.string.price_alert_intro_message, interfaceC3048aMo12172C, 0), new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99525a(), null, 11, null), C3519q2.m15206a(C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), "PRICE_ALERT_INTRO_MESSAGE"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vb2.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77552e1.m243307B(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m243307B(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m243306A(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m243308C(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(387101778);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(387101778, i14, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.LodgingPriceAlertsBottomSheetTitleText (LodgingPriceAlertsIntroBottomSheet.kt:241)");
            }
            C18465v0.m46468a(C71330i.m223057b(C9324R.string.price_alert_intro_title, interfaceC3048aMo12172C, 0), new AbstractC52073a.e(EnumC52076d.f208150g, null, C33519j.INSTANCE.m99525a(), null, 10, null), C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "PRICE_ALERT_INTRO_TITLE"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vb2.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77552e1.m243309D(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m243309D(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m243308C(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013f  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243310E(final java.lang.String r17, final boolean r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vb2.C77552e1.m243310E(java.lang.String, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: F */
    public static final Unit m243311F() {
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m243312G(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m243313H(String str, boolean z14, Function0 function0, Function0 function02, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m243310E(str, z14, function0, function02, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m243314I() {
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m243315J(String str, boolean z14, Function0 function0, Function0 function02, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m243310E(str, z14, function0, function02, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final AbstractC76863d<PriceTrackingHeaderQuery.Data> m243316K(InterfaceC53426d3<? extends AbstractC76863d<PriceTrackingHeaderQuery.Data>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: L */
    public static final boolean m243317L(InterfaceC53426d3 interfaceC53426d3) {
        PriceTrackingHeaderQuery.PriceTrackingHeaderQuery priceTrackingHeaderQuery;
        LodgingPriceInsightTrackingView lodgingPriceInsightTrackingView;
        Boolean showBottomSheet;
        PriceTrackingHeaderQuery.Data dataMo240752a = m243316K(interfaceC53426d3).mo240752a();
        if (dataMo240752a == null || (priceTrackingHeaderQuery = dataMo240752a.getPriceTrackingHeaderQuery()) == null || (lodgingPriceInsightTrackingView = priceTrackingHeaderQuery.getLodgingPriceInsightTrackingView()) == null || (showBottomSheet = lodgingPriceInsightTrackingView.getShowBottomSheet()) == null) {
            return false;
        }
        return showBottomSheet.booleanValue();
    }

    /* renamed from: M */
    public static final boolean m243318M(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f2  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243319N(final boolean r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r19, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vb2.C77552e1.m243319N(boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: O */
    public static final Unit m243320O(boolean z14, Function0 function0, Function0 function02, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m243319N(z14, function0, function02, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m243321P(InterfaceC84103o0 interfaceC84103o0, Function0 function0, C2738f2 c2738f2) {
        C84086k.m264625d(interfaceC84103o0, null, null, new d(c2738f2, null), 3, null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m243322Q(InterfaceC74590v interfaceC74590v, Function0 function0, ClientSideAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        C68042r.m213549l(interfaceC74590v, analytics);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m243323R(boolean z14, Function0 function0, Function0 function02, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m243319N(z14, function0, function02, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final AbstractC7990d m243329X(final Function1<? super ClientSideAnalytics, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(2109316223);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2109316223, i14, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.getLodgingPriceAlertBottomSheetStyleAndContent (LodgingPriceAlertsIntroBottomSheet.kt:173)");
        }
        String strM223057b = C71330i.m223057b(C9324R.string.price_alert_intro_close_desc, interfaceC3048a, 0);
        String strM223057b2 = C71330i.m223057b(C9324R.string.price_alert_intro_close_desc, interfaceC3048a, 0);
        interfaceC3048a.mo12271u(-1777332803);
        boolean z14 = (((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(function1)) || (i14 & 6) == 4;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: vb2.m0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C77552e1.m243330Y(function1);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        AbstractC7990d.f fVar = new AbstractC7990d.f("", null, null, null, strM223057b, false, strM223057b2, false, 0.0f, null, null, (Function0) objMo12199O, null, false, C76975c.m241308e(-735799753, true, new e(function1), interfaceC3048a, 54), 6062, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fVar;
    }

    /* renamed from: Y */
    public static final Unit m243330Y(Function1 function1) {
        function1.invoke(C77544c.f316196a.m243290b());
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m243349s(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-96190089);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-96190089, i14, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.LodgingPriceAlertBottomSheetImage (LodgingPriceAlertsIntroBottomSheet.kt:256)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM134762p = C42759h.m134762p(c18518c.m48508y4(interfaceC3048aMo12172C, i15) + c18518c.m48143E4(interfaceC3048aMo12172C, i15));
            AbstractC62206h.Local local = new AbstractC62206h.Local(C2654u.m10476a(interfaceC3048aMo12172C, 0) ? C9324R.drawable.dark_icon_price_alerts : C9324R.drawable.icon_price_alerts, false);
            AbstractC62205g.SizeValue sizeValue = new AbstractC62205g.SizeValue(fM134762p, fM134762p, null);
            EnumC62199a enumC62199a = EnumC62199a.f247572i;
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1540695028);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: vb2.r0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C77552e1.m243350t((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18399a0.m45666b(local, C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "PRICE_ALERT_INTRO_IMAGE"), null, sizeValue, enumC62199a, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 24576, 0, 8164);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vb2.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77552e1.m243351u(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m243350t(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m243351u(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m243349s(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m243352v(final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2001171731);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2001171731, i15, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.LodgingPriceAlertsBottomSheetButton (LodgingPriceAlertsIntroBottomSheet.kt:212)");
            }
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, C71330i.m223057b(C9324R.string.price_alert_intro_button, interfaceC3048aMo12172C, 0), false, false, false, null, 122, null), function0, C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "PRICE_ALERT_INTRO_BUTTON"), null, interfaceC3048aMo12172C, (i15 << 3) & 112, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vb2.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77552e1.m243353w(function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m243353w(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m243352v(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m243354x(Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Function0<Unit> function02;
        int i16;
        final Function0<Unit> function03;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1304921392);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            function02 = function0;
        } else if ((i14 & 6) == 0) {
            function02 = function0;
            i16 = (interfaceC3048aMo12172C.mo12203Q(function02) ? 4 : 2) | i14;
        } else {
            function02 = function0;
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function03 = function02;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1136710934);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: vb2.n0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C77552e1.m243355y();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                function03 = (Function0) objMo12199O;
            } else {
                function03 = function02;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1304921392, i16, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.LodgingPriceAlertsBottomSheetContent (LodgingPriceAlertsIntroBottomSheet.kt:190)");
            }
            C2774l3.m10993a(null, null, C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), 0L, null, 0.0f, C76975c.m241308e(-1417882004, true, new a(function03), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 59);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vb2.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77552e1.m243356z(function03, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m243355y() {
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m243356z(Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m243354x(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
