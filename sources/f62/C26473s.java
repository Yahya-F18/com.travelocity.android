package f62;

import android.content.res.Resources;
import android.view.View;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import e52.C24064h;
import e62.AbstractC24247a;
import e62.AbstractC24249c;
import e62.FlightListingResults;
import g62.C29046a;
import java.util.List;
import java.util.Map;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.ErrorMessaging;
import p584rr.FlightListingsLoadedQuery;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.ListingFlightsStandardOffer;
import tr.LoadedListingResultFragment;
import x52.C81642t;
import x52.EnumC81623a;
import xv3.InterfaceC84103o0;

/* compiled from: FlightListingsView.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\u001aw\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a±\u0001\u0010 \u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u001b\b\u0002\u0010\u001d\u001a\u0015\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0002\b\u001c2\u001b\b\u0002\u0010\u001e\u001a\u0015\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0002\b\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u0013H\u0001¢\u0006\u0004\b \u0010!\u001ag\u0010#\u001a\u00020\u000b*\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\b\b\u0002\u0010\u001f\u001a\u00020\u0013¢\u0006\u0004\b#\u0010$\u001a[\u0010&\u001a\u00020\u000b*\u00020\u001b2\u0006\u0010%\u001a\u00020\u00192\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\b\b\u0002\u0010\u001f\u001a\u00020\u0013¢\u0006\u0004\b&\u0010'\u001a-\u0010(\u001a\u00020\u000b2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b(\u0010)\u001a'\u0010+\u001a\u00020\u000b*\u00020\u001b2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010*\u001a\u00020\u0002H\u0002¢\u0006\u0004\b+\u0010,\u001aQ\u00100\u001a\u00020\u000b*\u00020\u001b2\u0006\u0010.\u001a\u00020-2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\b\b\u0002\u0010/\u001a\u00020\u000f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b0\u00101\u001aC\u00104\u001a\u00020\u000b2\u0006\u00103\u001a\u0002022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0003¢\u0006\u0004\b4\u00105¨\u00067²\u0006\u001c\u0010\u0018\u001a\u0012\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0012\u0004\u0012\u00020\u0017068\nX\u008a\u0084\u0002"}, m122960d2 = {"Lg62/a;", "viewModel", "", "Lcom/eg/shareduicomponents/flights/listing/search/shared/LegNumber;", FlightsConstants.LEG_NUMBER, "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyColumnListState", "Lkotlin/Function1;", "Le62/a;", "", "onListingAction", "Le52/h;", "actionHandler", "", "fullViewError", "Lf62/c;", "additionalViews", "Lx52/a;", "path", "o", "(Lg62/a;ILandroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Le52/h;ZLf62/c;Lx52/a;Landroidx/compose/runtime/a;II)V", "Le62/c;", "state", "Le62/c$a;", "customErrorView", "Landroidx/compose/foundation/lazy/x;", "Lkotlin/ExtensionFunctionType;", "leadingItems", "trailingItems", "paths", "n", "(Le62/c;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Le52/h;Lkotlin/jvm/functions/Function3;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lx52/a;Landroidx/compose/runtime/a;II)V", "onListingClick", "H", "(Landroidx/compose/foundation/lazy/x;Le62/c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Le52/h;Lkotlin/jvm/functions/Function3;Lx52/a;)V", "error", "G", "(Landroidx/compose/foundation/lazy/x;Le62/c$a;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lx52/a;)V", "w", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "countOfLoadingCards", "K", "(Landroidx/compose/foundation/lazy/x;Landroidx/compose/ui/Modifier;I)V", "Le62/b;", "listings", "isLoadingMoreListings", "I", "(Landroidx/compose/foundation/lazy/x;Le62/b;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;ZLe52/h;)V", "Ltr/d$c;", "listing", "A", "(Ltr/d$c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Le52/h;Landroidx/compose/runtime/a;II)V", "", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: f62.s */
/* loaded from: classes19.dex */
public final class C26473s {

    /* compiled from: FlightListingsView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.search.presentation.views.FlightListingsViewKt$FlightListingsView$5$1", m123675f = "FlightListingsView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: f62.s$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f96580d;

        /* renamed from: e */
        public final /* synthetic */ View f96581e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<String> f96582f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, InterfaceC53449i1<String> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f96581e = view;
            this.f96582f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f96581e, this.f96582f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f96580d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f96581e.announceForAccessibility(this.f96582f.getValue());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightListingsView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: f62.s$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f96583d;

        /* renamed from: e */
        public final /* synthetic */ ErrorMessaging f96584e;

        /* renamed from: f */
        public final /* synthetic */ boolean f96585f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC24247a, Unit> f96586g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, ErrorMessaging errorMessaging, boolean z14, Function1<? super AbstractC24247a, Unit> function1) {
            this.f96583d = modifier;
            this.f96584e = errorMessaging;
            this.f96585f = z14;
            this.f96586g = function1;
        }

        /* renamed from: a */
        public final void m78695a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(item) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1260767752, i14, -1, "com.eg.shareduicomponents.flights.listing.search.presentation.views.flightListingErrorView.<anonymous>.<anonymous> (FlightListingsView.kt:219)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(InterfaceC2082c.m7747e(item, this.f96583d, 0.0f, 1, null), "flights_listing_error_nff_view_test_tag");
            ErrorMessaging errorMessaging = this.f96584e;
            boolean z14 = this.f96585f;
            Function1<AbstractC24247a, Unit> function1 = this.f96586g;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C81642t.m258521s(errorMessaging, C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), z14, function1, interfaceC3048a, 48, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m78695a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightListingsView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f62.s$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<AbstractC24249c.a, InterfaceC3048a, Integer, Unit> f96587d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC24249c.a f96588e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC24247a, Unit> f96589f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f96590g;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function3<? super AbstractC24249c.a, ? super InterfaceC3048a, ? super Integer, Unit> function3, AbstractC24249c.a aVar, Function1<? super AbstractC24247a, Unit> function1, Modifier modifier) {
            this.f96587d = function3;
            this.f96588e = aVar;
            this.f96589f = function1;
            this.f96590g = modifier;
        }

        /* renamed from: a */
        public final void m78696a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Unit unit;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(item) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(553581370, i14, -1, "com.eg.shareduicomponents.flights.listing.search.presentation.views.flightListingErrorView.<anonymous> (FlightListingsView.kt:238)");
            }
            Function3<AbstractC24249c.a, InterfaceC3048a, Integer, Unit> function3 = this.f96587d;
            interfaceC3048a.mo12271u(823649640);
            if (function3 == null) {
                unit = null;
            } else {
                function3.invoke(this.f96588e, interfaceC3048a, 0);
                unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            if (unit == null) {
                C26473s.m78691w(this.f96589f, InterfaceC2082c.m7747e(item, this.f96590g, 0.0f, 1, null), interfaceC3048a, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m78696a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: f62.s$d */
    public static final class d extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function2 f96591d;

        /* renamed from: e */
        public final /* synthetic */ List f96592e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function2 function2, List list) {
            super(1);
            this.f96591d = function2;
            this.f96592e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        @NotNull
        public final Object invoke(int i14) {
            return this.f96591d.invoke(Integer.valueOf(i14), this.f96592e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: f62.s$e */
    public static final class e extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ List f96593d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List list) {
            super(1);
            this.f96593d = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            this.f96593d.get(i14);
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: f62.s$f */
    public static final class f extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f96594d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f96595e;

        /* renamed from: f */
        public final /* synthetic */ Function1 f96596f;

        /* renamed from: g */
        public final /* synthetic */ C24064h f96597g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(List list, Modifier modifier, Function1 function1, C24064h c24064h) {
            super(4);
            this.f96594d = list;
            this.f96595e = modifier;
            this.f96596f = function1;
            this.f96597g = c24064h;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1091073711, i16, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            LoadedListingResultFragment.Listing listing = (LoadedListingResultFragment.Listing) this.f96594d.get(i14);
            interfaceC3048a.mo12271u(938082570);
            Modifier modifierM7573h = C2043r1.m7573h(this.f96595e, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C26473s.m78657A(listing, null, this.f96596f, this.f96597g, interfaceC3048a, 0, 2);
            C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 7, null), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: FlightListingsView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: f62.s$g */
    public static final class g implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f96598d;

        public g(Modifier modifier) {
            this.f96598d = modifier;
        }

        /* renamed from: a */
        public final void m78697a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(446940944, i15, -1, "com.eg.shareduicomponents.flights.listing.search.presentation.views.loadingListings.<anonymous> (FlightListingsView.kt:296)");
            }
            Modifier modifier = this.f96598d;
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
            C26459e.m78655b(modifier, interfaceC3048a, 0);
            C2049t1.m7612a(C1998d1.m7352o(modifier, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 7, null), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m78697a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x016a  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m78657A(final tr.LoadedListingResultFragment.Listing r18, androidx.compose.p019ui.Modifier r19, kotlin.jvm.functions.Function1<? super e62.AbstractC24247a, kotlin.Unit> r20, e52.C24064h r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f62.C26473s.m78657A(tr.d$c, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, e52.h, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m78658B(AbstractC24247a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m78659C(Function1 function1, LoadedListingResultFragment.Listing listing) {
        String journeyContinuationId = listing.getListingFlightsStandardOffer().getJourneyContinuationId();
        if (journeyContinuationId == null) {
            journeyContinuationId = "";
        }
        function1.invoke(new AbstractC24247a.d(journeyContinuationId));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m78660D(LoadedListingResultFragment.Listing listing, Modifier modifier, Function1 function1, C24064h c24064h, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m78657A(listing, modifier, function1, c24064h, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m78663G(@NotNull InterfaceC2252x interfaceC2252x, @NotNull AbstractC24249c.a error, @NotNull Modifier modifier, @NotNull Function1<? super AbstractC24247a, Unit> onListingClick, Function3<? super AbstractC24249c.a, ? super InterfaceC3048a, ? super Integer, Unit> function3, @NotNull EnumC81623a paths) {
        ErrorMessaging errorMessaging;
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onListingClick, "onListingClick");
        Intrinsics.checkNotNullParameter(paths, "paths");
        if (!(error instanceof AbstractC24249c.a.NoFlightsFound)) {
            if (!(error instanceof AbstractC24249c.a.b) && !(error instanceof AbstractC24249c.a.C89653a)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(553581370, true, new c(function3, error, onListingClick, modifier)), 3, null);
            return;
        }
        boolean z14 = paths == EnumC81623a.f337447e;
        FlightListingsLoadedQuery.NoListingMessaging noListingMessaging = ((AbstractC24249c.a.NoFlightsFound) error).getNoListingMessaging();
        if (noListingMessaging == null || (errorMessaging = noListingMessaging.getErrorMessaging()) == null) {
            return;
        }
        InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(-1260767752, true, new b(modifier, errorMessaging, z14, onListingClick)), 3, null);
    }

    /* renamed from: H */
    public static final void m78664H(@NotNull InterfaceC2252x interfaceC2252x, @NotNull AbstractC24249c state, @NotNull Modifier modifier, @NotNull Function1<? super AbstractC24247a, Unit> onListingClick, C24064h c24064h, Function3<? super AbstractC24249c.a, ? super InterfaceC3048a, ? super Integer, Unit> function3, @NotNull EnumC81623a paths) {
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onListingClick, "onListingClick");
        Intrinsics.checkNotNullParameter(paths, "paths");
        if ((state instanceof AbstractC24249c.c) || (state instanceof AbstractC24249c.b.C89656b)) {
            m78668L(interfaceC2252x, modifier, 0, 2, null);
            return;
        }
        if (state instanceof AbstractC24249c.b.a) {
            m78665I(interfaceC2252x, ((AbstractC24249c.b.a) state).getResults(), modifier, onListingClick, !r7.getAllSlicesHandled(), c24064h);
        } else {
            if (!(state instanceof AbstractC24249c.a)) {
                throw new NoWhenBranchMatchedException();
            }
            m78663G(interfaceC2252x, (AbstractC24249c.a) state, modifier, onListingClick, function3, paths);
        }
    }

    /* renamed from: I */
    public static final void m78665I(InterfaceC2252x interfaceC2252x, FlightListingResults flightListingResults, Modifier modifier, Function1<? super AbstractC24247a, Unit> function1, boolean z14, C24064h c24064h) {
        if (flightListingResults.m71514b().isEmpty()) {
            m78668L(interfaceC2252x, null, 0, 3, null);
        }
        List<LoadedListingResultFragment.Listing> listM71514b = flightListingResults.m71514b();
        interfaceC2252x.mo7967j(listM71514b.size(), new d(new Function2() { // from class: f62.o
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C26473s.m78666J(((Integer) obj).intValue(), (LoadedListingResultFragment.Listing) obj2);
            }
        }, listM71514b), new e(listM71514b), C76975c.m241306c(-1091073711, true, new f(listM71514b, modifier, function1, c24064h)));
        if (z14) {
            InterfaceC2252x.m8447f(interfaceC2252x, null, null, C26456b.f96525a.m78649a(), 3, null);
        }
    }

    /* renamed from: J */
    public static final Object m78666J(int i14, LoadedListingResultFragment.Listing item) {
        String offerIdentifier;
        Intrinsics.checkNotNullParameter(item, "item");
        ListingFlightsStandardOffer listingFlightsStandardOffer = item.getListingFlightsStandardOffer();
        return (listingFlightsStandardOffer == null || (offerIdentifier = listingFlightsStandardOffer.getOfferIdentifier()) == null) ? Integer.valueOf(i14) : offerIdentifier;
    }

    /* renamed from: K */
    public static final void m78667K(InterfaceC2252x interfaceC2252x, Modifier modifier, int i14) {
        InterfaceC2252x.m8446e(interfaceC2252x, i14, null, null, C76975c.m241306c(446940944, true, new g(modifier)), 6, null);
    }

    /* renamed from: L */
    public static /* synthetic */ void m78668L(InterfaceC2252x interfaceC2252x, Modifier modifier, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            modifier = Modifier.INSTANCE;
        }
        if ((i15 & 2) != 0) {
            i14 = 5;
        }
        m78667K(interfaceC2252x, modifier, i14);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:204:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011d  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m78682n(@org.jetbrains.annotations.NotNull final e62.AbstractC24249c r26, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.lazy.LazyListState r27, androidx.compose.p019ui.Modifier r28, kotlin.jvm.functions.Function1<? super e62.AbstractC24247a, kotlin.Unit> r29, e52.C24064h r30, kotlin.jvm.functions.Function3<? super e62.AbstractC24249c.a, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r31, boolean r32, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.InterfaceC2252x, kotlin.Unit> r33, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.InterfaceC2252x, kotlin.Unit> r34, x52.EnumC81623a r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 781
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f62.C26473s.m78682n(e62.c, androidx.compose.foundation.lazy.LazyListState, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, e52.h, kotlin.jvm.functions.Function3, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, x52.a, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fa  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m78683o(@org.jetbrains.annotations.NotNull final g62.C29046a r25, final int r26, androidx.compose.p019ui.Modifier r27, androidx.compose.foundation.lazy.LazyListState r28, kotlin.jvm.functions.Function1<? super e62.AbstractC24247a, kotlin.Unit> r29, e52.C24064h r30, boolean r31, f62.FlightListingAdditionalViews r32, x52.EnumC81623a r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f62.C26473s.m78683o(g62.a, int, androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.LazyListState, kotlin.jvm.functions.Function1, e52.h, boolean, f62.c, x52.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m78684p(AbstractC24247a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m78685q(AbstractC24249c abstractC24249c, boolean z14, Function1 function1, Function3 function3, EnumC81623a enumC81623a, Function1 function12, C24064h c24064h, Function1 function13, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if ((abstractC24249c instanceof AbstractC24249c.a) && z14) {
            m78663G(LazyColumn, (AbstractC24249c.a) abstractC24249c, Modifier.INSTANCE, function1, function3, enumC81623a);
        } else {
            if (function12 != null) {
                function12.invoke(LazyColumn);
            }
            m78664H(LazyColumn, abstractC24249c, Modifier.INSTANCE, function1, c24064h, function3, enumC81623a);
            if (function13 != null) {
                function13.invoke(LazyColumn);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m78686r(AbstractC24249c abstractC24249c, LazyListState lazyListState, Modifier modifier, Function1 function1, C24064h c24064h, Function3 function3, boolean z14, Function1 function12, Function1 function13, EnumC81623a enumC81623a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m78682n(abstractC24249c, lazyListState, modifier, function1, c24064h, function3, z14, function12, function13, enumC81623a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Map<Integer, AbstractC24249c> m78687s(InterfaceC53426d3<? extends Map<Integer, ? extends AbstractC24249c>> interfaceC53426d3) {
        return (Map) interfaceC53426d3.getValue();
    }

    /* renamed from: t */
    public static final Unit m78688t(C29046a c29046a, int i14, Function1 function1, AbstractC24247a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof AbstractC24247a.a) || c29046a.canRetry(i14)) {
            function1.invoke(it);
        } else {
            function1.invoke(AbstractC24247a.b.f85745a);
        }
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m78689u(C29046a c29046a, int i14, Modifier modifier, LazyListState lazyListState, Function1 function1, C24064h c24064h, boolean z14, FlightListingAdditionalViews flightListingAdditionalViews, EnumC81623a enumC81623a, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m78683o(c29046a, i14, modifier, lazyListState, function1, c24064h, z14, flightListingAdditionalViews, enumC81623a, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m78690v(AbstractC24247a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m78691w(final kotlin.jvm.functions.Function1<? super e62.AbstractC24247a, kotlin.Unit> r28, androidx.compose.p019ui.Modifier r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f62.C26473s.m78691w(kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m78692x(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m78693y(Function1 function1) {
        function1.invoke(AbstractC24247a.a.f85744a);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m78694z(Function1 function1, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m78691w(function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
