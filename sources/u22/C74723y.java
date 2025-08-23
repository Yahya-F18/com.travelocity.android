package u22;

import a03.InterfaceC0078e;
import a03.InterfaceC0087n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18422e0;
import cr.BaggageAncillaryDetailsFooterQuery;
import cr.BaggageAncillaryDetailsLoadedQuery;
import cr.FlightsAncillaryBagUpdateMutation;
import du3.C23268a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import l22.C42805r;
import l22.FlightAncillaryToolbarData;
import md0.ContextInput;
import md0.EnumC51946zk;
import md0.FlightsDetailComponentsCriteriaInput;
import okhttp3.internal.p482ws.WebSocketProtocol;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import sb3.AbstractC68185j;
import u22.C74723y;
import uz2.AbstractC76863d;
import v22.BaggageDetailsData;
import v22.FlightsBaggageAncillaryDetailsLoadedData;
import xv3.InterfaceC84103o0;

/* compiled from: BaggageAncillaryDetailsLoaded.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\t\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001aE\u0010\u0013\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lcr/b$e;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lu22/b;", "loadingData", "", "e", "(Ln0/d3;Landroidx/compose/ui/Modifier;Lu22/b;Landroidx/compose/runtime/a;II)V", "g", "(Landroidx/compose/runtime/a;I)V", "data", "Lu22/o0;", "viewModel", "La03/e;", "Lcr/c$b;", "bookingViewModel", "i", "(Lcr/b$e;Lu22/b;Landroidx/compose/ui/Modifier;Lu22/o0;La03/e;Landroidx/compose/runtime/a;II)V", "Lv22/h;", "baggageDetails", "k", "(Lv22/h;Landroidx/compose/ui/Modifier;Lu22/o0;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u22.y */
/* loaded from: classes19.dex */
public final class C74723y {

    /* compiled from: BaggageAncillaryDetailsLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: u22.y$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AncillaryBaggageSelectionDataModel f302144d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data>> f302145e;

        /* renamed from: f */
        public final /* synthetic */ C74708o0 f302146f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f302147g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(AncillaryBaggageSelectionDataModel ancillaryBaggageSelectionDataModel, InterfaceC53426d3<? extends AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data>> interfaceC53426d3, C74708o0 c74708o0, Modifier modifier) {
            this.f302144d = ancillaryBaggageSelectionDataModel;
            this.f302145e = interfaceC53426d3;
            this.f302146f = c74708o0;
            this.f302147g = modifier;
        }

        /* renamed from: h */
        public static final Unit m235002h(InterfaceC53426d3 interfaceC53426d3, AncillaryBaggageSelectionDataModel ancillaryBaggageSelectionDataModel, C74708o0 c74708o0) {
            AbstractC76863d abstractC76863d = (AbstractC76863d) interfaceC53426d3.getValue();
            if (abstractC76863d instanceof AbstractC76863d.Loading) {
                ancillaryBaggageSelectionDataModel.m234866g().invoke();
            } else if (abstractC76863d instanceof AbstractC76863d.Success) {
                c74708o0.m234914M3();
            } else {
                if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                ancillaryBaggageSelectionDataModel.m234866g().invoke();
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m235003g(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1607886485, i14, -1, "com.eg.shareduicomponents.flights.ancillary.paidbags.BaggageAncillaryDetailsLoaded.<anonymous> (BaggageAncillaryDetailsLoaded.kt:47)");
            }
            final AncillaryBaggageSelectionDataModel ancillaryBaggageSelectionDataModel = this.f302144d;
            final InterfaceC53426d3<AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data>> interfaceC53426d3 = this.f302145e;
            final C74708o0 c74708o0 = this.f302146f;
            Modifier modifier = this.f302147g;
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
            String headerTitle = ancillaryBaggageSelectionDataModel.getToolbarData().getHeaderTitle();
            Icon icon = ancillaryBaggageSelectionDataModel.getToolbarData().getIcon();
            interfaceC3048a.mo12271u(-1746937856);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53426d3) | interfaceC3048a.mo12203Q(ancillaryBaggageSelectionDataModel) | interfaceC3048a.mo12203Q(c74708o0);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: u22.x
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C74723y.a.m235002h(interfaceC53426d3, ancillaryBaggageSelectionDataModel, c74708o0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C42805r.m135018b(new FlightAncillaryToolbarData(headerTitle, icon, (Function0) objMo12199O), interfaceC3048a, 0);
            AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data> value = interfaceC53426d3.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048a.mo12271u(1679899664);
                C74723y.m234994g(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                interfaceC3048a2 = interfaceC3048a;
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048a.mo12271u(1679994121);
                interfaceC3048a2 = interfaceC3048a;
                C74723y.m234996i(interfaceC53426d3.getValue().mo240752a(), ancillaryBaggageSelectionDataModel, modifier, null, null, interfaceC3048a2, 0, 24);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2 = interfaceC3048a;
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048a2.mo12271u(-1746926584);
                    interfaceC3048a2.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a2.mo12271u(1680124197);
                C74680a0.m234858b(ancillaryBaggageSelectionDataModel.getErrorCard(), interfaceC3048a2, 0);
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m235003g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BaggageAncillaryDetailsLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.paidbags.BaggageAncillaryDetailsLoadedKt$ShowSuccess$1$1", m123675f = "BaggageAncillaryDetailsLoaded.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: u22.y$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f302148d;

        /* renamed from: e */
        public final /* synthetic */ C74708o0 f302149e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0087n<BaggageAncillaryDetailsFooterQuery.Data> f302150f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0078e<FlightsAncillaryBagUpdateMutation.Data> f302151g;

        /* renamed from: h */
        public final /* synthetic */ AncillaryBaggageSelectionDataModel f302152h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C74708o0 c74708o0, InterfaceC0087n<BaggageAncillaryDetailsFooterQuery.Data> interfaceC0087n, InterfaceC0078e<FlightsAncillaryBagUpdateMutation.Data> interfaceC0078e, AncillaryBaggageSelectionDataModel ancillaryBaggageSelectionDataModel, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f302149e = c74708o0;
            this.f302150f = interfaceC0087n;
            this.f302151g = interfaceC0078e;
            this.f302152h = ancillaryBaggageSelectionDataModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f302149e, this.f302150f, this.f302151g, this.f302152h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f302148d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f302149e.m234912K3(this.f302150f, this.f302151g);
            this.f302149e.m234917P3(this.f302152h);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BaggageAncillaryDetailsLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.paidbags.BaggageAncillaryDetailsLoadedKt$ShowSuccess$2$1", m123675f = "BaggageAncillaryDetailsLoaded.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: u22.y$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f302153d;

        /* renamed from: e */
        public final /* synthetic */ AncillaryBaggageSelectionDataModel f302154e;

        /* renamed from: f */
        public final /* synthetic */ C74708o0 f302155f;

        /* renamed from: g */
        public final /* synthetic */ BaggageAncillaryDetailsLoadedQuery.FlightsAncillary f302156g;

        /* renamed from: h */
        public final /* synthetic */ ContextInput f302157h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AncillaryBaggageSelectionDataModel ancillaryBaggageSelectionDataModel, C74708o0 c74708o0, BaggageAncillaryDetailsLoadedQuery.FlightsAncillary flightsAncillary, ContextInput contextInput, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f302154e = ancillaryBaggageSelectionDataModel;
            this.f302155f = c74708o0;
            this.f302156g = flightsAncillary;
            this.f302157h = contextInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f302154e, this.f302155f, this.f302156g, this.f302157h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f302153d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            EnumC51946zk ancillaryShoppingPath = this.f302154e.getAncillaryShoppingPath();
            FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput = this.f302154e.getFlightsDetailComponentsCriteriaInput();
            String journeyContinuationId = this.f302154e.getJourneyContinuationId();
            if (journeyContinuationId == null) {
                journeyContinuationId = "";
            }
            this.f302155f.m234909H3(ancillaryShoppingPath, flightsDetailComponentsCriteriaInput, this.f302156g, journeyContinuationId, this.f302157h, this.f302154e.getShoppingContextInput());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m234992e(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<cr.BaggageAncillaryDetailsLoadedQuery.Data>> r17, androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final u22.AncillaryBaggageSelectionDataModel r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u22.C74723y.m234992e(n0.d3, androidx.compose.ui.Modifier, u22.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m234993f(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, AncillaryBaggageSelectionDataModel ancillaryBaggageSelectionDataModel, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m234992e(interfaceC53426d3, modifier, ancillaryBaggageSelectionDataModel, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m234994g(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1976136644);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1976136644, i14, -1, "com.eg.shareduicomponents.flights.ancillary.paidbags.ShowLoading (BaggageAncillaryDetailsLoaded.kt:78)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(C3519q2.m15206a(companion, "Baggage Ancillary Loading"), 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C18422e0.m45865a(C2024l.f10204a.mo7508d(C2043r1.m7571f(companion, 0.0f, 1, null), companion2.m12802e()), AbstractC68185j.c.f272777i, true, null, interfaceC3048aMo12172C, (AbstractC68185j.c.f272778j << 3) | 384, 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u22.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74723y.m234995h(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m234995h(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234994g(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x014d  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m234996i(final cr.BaggageAncillaryDetailsLoadedQuery.Data r34, @org.jetbrains.annotations.NotNull final u22.AncillaryBaggageSelectionDataModel r35, androidx.compose.p019ui.Modifier r36, u22.C74708o0 r37, a03.InterfaceC0078e<cr.FlightsAncillaryBagUpdateMutation.Data> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u22.C74723y.m234996i(cr.b$e, u22.b, androidx.compose.ui.Modifier, u22.o0, a03.e, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m234997j(BaggageAncillaryDetailsLoadedQuery.Data data, AncillaryBaggageSelectionDataModel ancillaryBaggageSelectionDataModel, Modifier modifier, C74708o0 c74708o0, InterfaceC0078e interfaceC0078e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m234996i(data, ancillaryBaggageSelectionDataModel, modifier, c74708o0, interfaceC0078e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m234998k(final BaggageDetailsData baggageDetailsData, Modifier modifier, C74708o0 c74708o0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final C74708o0 c74708o02;
        Modifier modifier2;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1355506987);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(baggageDetailsData) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= ((i15 & 4) == 0 && interfaceC3048aMo12172C.mo12203Q(c74708o0)) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier;
            c74708o02 = c74708o0;
        } else {
            interfaceC3048aMo12172C.mo12207S();
            if ((i14 & 1) == 0 || interfaceC3048aMo12172C.mo12259q()) {
                Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier;
                if ((i15 & 4) != 0) {
                    interfaceC3048aMo12172C.mo12197N(1729797275);
                    InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
                    if (interfaceC4101i1M258235a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C74708o0.class), interfaceC4101i1M258235a, null, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C.mo12221Z();
                    c74708o02 = (C74708o0) abstractC4086d1M258242e;
                    i16 &= -897;
                } else {
                    c74708o02 = c74708o0;
                }
                modifier2 = modifier4;
            } else {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 4) != 0) {
                    i16 &= -897;
                }
                modifier2 = modifier;
                c74708o02 = c74708o0;
            }
            interfaceC3048aMo12172C.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1355506987, i16, -1, "com.eg.shareduicomponents.flights.ancillary.paidbags.ShowSuccessContent (BaggageAncillaryDetailsLoaded.kt:150)");
            }
            Modifier modifierM7569d = C2043r1.m7569d(C3519q2.m15206a(modifier2, "Baggage Ancillary Details"), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7569d);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C74715s.m234974q(baggageDetailsData, modifier2, null, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT, 4);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            FlightsBaggageAncillaryDetailsLoadedData ancillaryDetailsLoadedData = baggageDetailsData.getAncillaryDetailsLoadedData();
            interfaceC3048aMo12172C.mo12271u(-1219118847);
            if (ancillaryDetailsLoadedData != null) {
                c74708o02.m234918Q3(ancillaryDetailsLoadedData.getSection().getFlightsAncillaryDialogs());
                C74715s.m234982y(ancillaryDetailsLoadedData.getSection().getFlightsAncillaryDialogs(), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u22.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74723y.m234999l(baggageDetailsData, modifier3, c74708o02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m234999l(BaggageDetailsData baggageDetailsData, Modifier modifier, C74708o0 c74708o0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m234998k(baggageDetailsData, modifier, c74708o0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
