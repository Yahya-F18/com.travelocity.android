package kotlin;

import android.content.res.Resources;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryData;
import du3.C23268a;
import ig2.AbstractC34493x6;
import ig2.C34337j7;
import ig2.C34504y6;
import ig2.EnumC34258d0;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C60035i;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ng2.C55066a;
import ng2.C55084r;
import nq1.ImageCarouselData;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p497oy.LodgingDialogToolbar;
import p497oy.LodgingHeader;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import qg2.C62334j;
import qg2.C62336l;
import rf2.AbstractC65360e0;
import s72.C68042r;
import sy.LodgingCategorizedUnit;
import sy.Offer;
import sy.PropertyUnit;
import sy.PropertyUnitDetailsDialog;
import sy.RatePlan;
import tz2.InterfaceC74590v;
import vc2.C77628d;
import vc2.PropertyGalleryData;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: OptimizedRoomDetailsScreen.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u009b\u0001\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00022\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000b0\nH\u0001¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018²\u0006\u000e\u0010\u0016\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0017\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, m122960d2 = {"Lig2/j7;", "viewModel", "", "isLoyaltyActive", "isTabletMode", "", "buttonLabel", "propertyId", "", "cardIndex", "Lkotlin/Function1;", "", "onGalleryImageChange", "Lig2/x6;", "reserveButtonHandler", "Lkotlin/Function0;", "dismiss", "extendOverStatusBar", "Lrf2/e0;", "interaction", "e", "(Lig2/j7;ZZLjava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "currentIndex", "stickyBarVisible", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pg2.i */
/* loaded from: classes19.dex */
public final class C60035i {

    /* compiled from: OptimizedRoomDetailsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pg2.i$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C34337j7 f238690d;

        /* renamed from: e */
        public final /* synthetic */ C62336l f238691e;

        /* renamed from: f */
        public final /* synthetic */ boolean f238692f;

        /* renamed from: g */
        public final /* synthetic */ ScrollState f238693g;

        /* compiled from: OptimizedRoomDetailsScreen.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offerdetails.optimizedroom.modalsheet.OptimizedRoomDetailsScreenKt$OptimizedRoomDetailsScreen$bottomBar$1$1$1$1$1", m123675f = "OptimizedRoomDetailsScreen.kt", m123676l = {148}, m123677m = "invokeSuspend")
        /* renamed from: pg2.i$a$a, reason: collision with other inner class name */
        public static final class C90043a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f238694d;

            /* renamed from: e */
            public final /* synthetic */ ScrollState f238695e;

            /* renamed from: f */
            public final /* synthetic */ int f238696f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90043a(ScrollState scrollState, int i14, Continuation<? super C90043a> continuation) {
                super(2, continuation);
                this.f238695e = scrollState;
                this.f238696f = i14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90043a(this.f238695e, this.f238696f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f238694d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    ScrollState scrollState = this.f238695e;
                    int i15 = this.f238696f;
                    this.f238694d = 1;
                    if (ScrollState.m6674g(scrollState, i15, null, this, 2, null) == objM68194g) {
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
                return ((C90043a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(C34337j7 c34337j7, C62336l c62336l, boolean z14, ScrollState scrollState) {
            this.f238690d = c34337j7;
            this.f238691e = c62336l;
            this.f238692f = z14;
            this.f238693g = scrollState;
        }

        /* renamed from: h */
        public static final Unit m187508h(boolean z14, C62336l c62336l, InterfaceC84103o0 interfaceC84103o0, ScrollState scrollState) {
            C84086k.m264625d(interfaceC84103o0, null, null, new C90043a(scrollState, z14 ? 0 : c62336l.getScrollToOptions(), null), 3, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m187509g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            RatePlan ratePlan;
            List<RatePlan.PriceDetail> listM221648q;
            RatePlan.PriceDetail priceDetail;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1570048178, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offerdetails.optimizedroom.modalsheet.OptimizedRoomDetailsScreen.<anonymous> (OptimizedRoomDetailsScreen.kt:138)");
            }
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                interfaceC3048a.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            PropertyUnit.RatePlan ratePlanM102219n = this.f238690d.m102219n();
            Offer offer = (ratePlanM102219n == null || (ratePlan = ratePlanM102219n.getRatePlan()) == null || (listM221648q = ratePlan.m221648q()) == null || (priceDetail = (RatePlan.PriceDetail) CollectionsKt.firstOrNull(listM221648q)) == null) ? null : priceDetail.getOffer();
            final C62336l c62336l = this.f238691e;
            final boolean z14 = this.f238692f;
            final ScrollState scrollState = this.f238693g;
            PriceSummaryData priceSummaryDataM36790d = offer != null ? PriceSummaryData.Companion.m36790d(PriceSummaryData.INSTANCE, offer, false, null, 3, null) : null;
            interfaceC3048a.mo12271u(-806133439);
            boolean zMo12274v = interfaceC3048a.mo12274v(z14) | interfaceC3048a.mo12203Q(c62336l) | interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12268t(scrollState);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12274v || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: pg2.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C60035i.a.m187508h(z14, c62336l, coroutineScope, scrollState);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C62334j.m194234r(priceSummaryDataM36790d, offer, (Function0) objMo12199O2, c62336l, null, interfaceC3048a, PriceSummaryData.f45741v, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m187509g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OptimizedRoomDetailsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pg2.i$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C62336l f238697d;

        /* renamed from: e */
        public final /* synthetic */ C34337j7 f238698e;

        /* renamed from: f */
        public final /* synthetic */ boolean f238699f;

        /* renamed from: g */
        public final /* synthetic */ ScrollState f238700g;

        /* renamed from: h */
        public final /* synthetic */ boolean f238701h;

        /* renamed from: i */
        public final /* synthetic */ boolean f238702i;

        /* renamed from: j */
        public final /* synthetic */ String f238703j;

        /* renamed from: k */
        public final /* synthetic */ String f238704k;

        /* renamed from: l */
        public final /* synthetic */ int f238705l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53434f1 f238706m;

        /* renamed from: n */
        public final /* synthetic */ Function1<Integer, Unit> f238707n;

        /* renamed from: o */
        public final /* synthetic */ Function1<AbstractC65360e0, Unit> f238708o;

        /* renamed from: p */
        public final /* synthetic */ Function1<AbstractC34493x6, Unit> f238709p;

        /* renamed from: q */
        public final /* synthetic */ Function0<Unit> f238710q;

        /* renamed from: r */
        public final /* synthetic */ Function0<Unit> f238711r;

        /* JADX WARN: Multi-variable type inference failed */
        public b(C62336l c62336l, C34337j7 c34337j7, boolean z14, ScrollState scrollState, boolean z15, boolean z16, String str, String str2, int i14, InterfaceC53434f1 interfaceC53434f1, Function1<? super Integer, Unit> function1, Function1<? super AbstractC65360e0, Unit> function12, Function1<? super AbstractC34493x6, Unit> function13, Function0<Unit> function0, Function0<Unit> function02) {
            this.f238697d = c62336l;
            this.f238698e = c34337j7;
            this.f238699f = z14;
            this.f238700g = scrollState;
            this.f238701h = z15;
            this.f238702i = z16;
            this.f238703j = str;
            this.f238704k = str2;
            this.f238705l = i14;
            this.f238706m = interfaceC53434f1;
            this.f238707n = function1;
            this.f238708o = function12;
            this.f238709p = function13;
            this.f238710q = function0;
            this.f238711r = function02;
        }

        /* renamed from: h */
        public static final boolean m187511h(InterfaceC53426d3<Boolean> interfaceC53426d3) {
            return interfaceC53426d3.getValue().booleanValue();
        }

        /* renamed from: i */
        public static final Unit m187512i(Function1 function1, InterfaceC53434f1 interfaceC53434f1, int i14) {
            C60035i.m187503i(interfaceC53434f1, i14);
            function1.invoke(Integer.valueOf(i14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m187513g(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            LodgingHeader lodgingHeader;
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(paddingValues) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1947306704, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offerdetails.optimizedroom.modalsheet.OptimizedRoomDetailsScreen.<anonymous> (OptimizedRoomDetailsScreen.kt:87)");
            }
            float bottom = m187511h(this.f238697d.m194248q3()) ? paddingValues.getBottom() : C42759h.m134762p(0);
            C55066a c55066a = C55066a.f217882a;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7569d(C1998d1.m7351n(companion, C1998d1.m7346i(paddingValues, (EnumC42771t) interfaceC3048a.mo12231e(C3448c1.m14932m())), paddingValues.getTop(), C1998d1.m7346i(paddingValues, (EnumC42771t) interfaceC3048a.mo12231e(C3448c1.m14932m())), bottom), 0.0f, 1, null), 0.0f, 1, null), "PropertyOffersDetailsScreen");
            C34337j7 c34337j7 = this.f238698e;
            boolean z14 = this.f238699f;
            C62336l c62336l = this.f238697d;
            ScrollState scrollState = this.f238700g;
            boolean z15 = this.f238701h;
            boolean z16 = this.f238702i;
            String str = this.f238703j;
            String str2 = this.f238704k;
            int i16 = this.f238705l;
            final InterfaceC53434f1 interfaceC53434f1 = this.f238706m;
            final Function1<Integer, Unit> function1 = this.f238707n;
            Function1<AbstractC65360e0, Unit> function12 = this.f238708o;
            Function1<AbstractC34493x6, Unit> function13 = this.f238709p;
            Function0<Unit> function0 = this.f238710q;
            Function0<Unit> function02 = this.f238711r;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            EnumC34258d0 enumC34258d0 = EnumC34258d0.f130227e;
            interfaceC3048a.mo12271u(-806163535);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53434f1) | interfaceC3048a.mo12268t(function1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pg2.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60035i.b.m187512i(function1, interfaceC53434f1, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C55084r.m171365p(c34337j7, z14, c62336l, scrollState, enumC34258d0, z15, true, z16, true, str, c55066a, str2, i16, (Function1) objMo12199O, function12, function13, function0, interfaceC3048a, 102260736, 0, 0);
            Modifier modifierMo7508d = c2024l.mo7508d(companion, companion2.m12812o());
            LodgingCategorizedUnit.Header header = c34337j7.getData().getHeader();
            String text = (header == null || (lodgingHeader = header.getLodgingHeader()) == null) ? null : lodgingHeader.getText();
            if (text == null) {
                text = "";
            }
            C55084r.m171338J(modifierMo7508d, z16, text, scrollState, c55066a, function02, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m187513g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OptimizedRoomDetailsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pg2.i$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f238712d;

        /* renamed from: e */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f238713e;

        /* compiled from: OptimizedRoomDetailsScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pg2.i$c$a */
        public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f238714d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                this.f238714d = function3;
            }

            /* renamed from: a */
            public final void m187515a(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                if ((i14 & 6) == 0) {
                    i14 |= interfaceC3048a.mo12268t(paddingValues) ? 4 : 2;
                }
                if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1949489368, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offerdetails.optimizedroom.modalsheet.OptimizedRoomDetailsScreen.<anonymous>.<anonymous> (OptimizedRoomDetailsScreen.kt:159)");
                }
                this.f238714d.invoke(paddingValues, interfaceC3048a, Integer.valueOf((i14 & 14) | 48));
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
                m187515a(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f238712d = function2;
            this.f238713e = function3;
        }

        /* renamed from: a */
        public final void m187514a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1392980138, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offerdetails.optimizedroom.modalsheet.OptimizedRoomDetailsScreen.<anonymous> (OptimizedRoomDetailsScreen.kt:158)");
            }
            C2821u2.m11207a(null, null, null, this.f238712d, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(1949489368, true, new a(this.f238713e), interfaceC3048a, 54), interfaceC3048a, 3072, 12582912, 131063);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m187514a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0127  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m187499e(@org.jetbrains.annotations.NotNull final ig2.C34337j7 r25, final boolean r26, boolean r27, final java.lang.String r28, @org.jetbrains.annotations.NotNull final java.lang.String r29, int r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r33, boolean r34, kotlin.jvm.functions.Function1<? super rf2.AbstractC65360e0, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 911
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C60035i.m187499e(ig2.j7, boolean, boolean, java.lang.String, java.lang.String, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m187500f(AbstractC65360e0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final C62336l m187501g(InterfaceC74590v interfaceC74590v, AbstractC78835a viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new C62336l(interfaceC74590v);
    }

    /* renamed from: h */
    public static final int m187502h(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: i */
    public static final void m187503i(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: j */
    public static final Unit m187504j(C34337j7 c34337j7, InterfaceC74590v interfaceC74590v, String str, int i14, Function0 function0, InterfaceC53434f1 interfaceC53434f1) {
        PropertyUnit.DetailsDialog detailsDialog;
        PropertyUnitDetailsDialog propertyUnitDetailsDialog;
        PropertyUnitDetailsDialog.Toolbar toolbar;
        LodgingDialogToolbar lodgingDialogToolbar;
        LodgingDialogToolbar.ClientSideAnalytics clientSideAnalytics;
        ImageCarouselData imageCarouselData;
        String id4;
        ClientSideAnalytics clientSideAnalytics2 = null;
        PropertyGalleryData propertyGalleryDataM243530c = C77628d.m243530c(c34337j7, 0, 1, null);
        List<ImageCarouselData> listM243525g = propertyGalleryDataM243530c.m243525g();
        int size = listM243525g != null ? listM243525g.size() : 0;
        PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
        Integer intOrNull = (propertyUnitM102221p == null || (id4 = propertyUnitM102221p.getId()) == null) ? null : StringsKt.toIntOrNull(id4);
        int iM187502h = m187502h(interfaceC53434f1);
        List<ImageCarouselData> listM243525g2 = propertyGalleryDataM243530c.m243525g();
        String imageId = (listM243525g2 == null || (imageCarouselData = (ImageCarouselData) CollectionsKt.m123365x0(listM243525g2, m187502h(interfaceC53434f1))) == null) ? null : imageCarouselData.getImageId();
        if (imageId == null) {
            imageId = "";
        }
        C34504y6.m102784z(interfaceC74590v, size, "PDP_ROOM_INFO", iM187502h, imageId, null, str, intOrNull, i14, 16, null);
        PropertyUnit propertyUnitM102221p2 = c34337j7.m102221p();
        if (propertyUnitM102221p2 != null && (detailsDialog = propertyUnitM102221p2.getDetailsDialog()) != null && (propertyUnitDetailsDialog = detailsDialog.getPropertyUnitDetailsDialog()) != null && (toolbar = propertyUnitDetailsDialog.getToolbar()) != null && (lodgingDialogToolbar = toolbar.getLodgingDialogToolbar()) != null && (clientSideAnalytics = lodgingDialogToolbar.getClientSideAnalytics()) != null) {
            clientSideAnalytics2 = clientSideAnalytics.getClientSideAnalytics();
        }
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics2);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m187505k(C34337j7 c34337j7, boolean z14, boolean z15, String str, String str2, int i14, Function1 function1, Function1 function12, Function0 function0, boolean z16, Function1 function13, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m187499e(c34337j7, z14, z15, str, str2, i14, function1, function12, function0, z16, function13, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }
}
