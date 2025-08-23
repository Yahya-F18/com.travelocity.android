package dx1;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.C2774l3;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ax1.AbstractC5659h;
import ax1.C5662k;
import ax1.DealGroupButtonData;
import ax1.DealGroupHeaderData;
import ax1.DealGroupNavigationButtonData;
import ax1.DealGroupSectionSpacer;
import ax1.DealListingFiltersData;
import ax1.DealSearchFormLinkData;
import ax1.DealsFlightOfferCardData;
import ax1.DealsHeaderData;
import ax1.DealsTrackingCarouselContainerData;
import ax1.DealsTrackingToggleContainerData;
import ax1.DealsUnavailableCardData;
import ax1.InterfaceC5661j;
import ax1.InterfaceC5663l;
import ax1.InterfaceC5666o;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import dx1.AbstractC23619c0;
import dx1.AbstractC23620d;
import dx1.C23644s;
import ex1.C25893e0;
import ex1.C25894e1;
import ex1.C25909j1;
import ex1.C25915l1;
import ex1.C25928q;
import ex1.C25929q0;
import ex1.C25933r1;
import ex1.C25946y;
import ex1.C25949z0;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC32877w0;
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
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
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
import ma.AbstractC46506w0;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p662v4.C77246a;
import sb3.AbstractC68185j;
import xv3.InterfaceC84103o0;

/* compiled from: DealDiscoveryListing.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aC\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a3\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a?\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a=\u0010\u001a\u001a\u00020\u0006*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u001a\u0010\u001b\u001a+\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u001c2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001aU\u0010'\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00060\u00042\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b'\u0010(\u001a-\u0010)\u001a\u00020\u0006*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b)\u0010*¨\u0006+²\u0006\f\u0010\u0019\u001a\u00020\u00188\nX\u008a\u0084\u0002"}, m122960d2 = {"Ldx1/b0;", "uiModel", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Ldx1/d;", "", "onAction", "Lkotlin/Function0;", "onError", "u", "(Ldx1/b0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "it", "J", "(Ldx1/d;Ldx1/b0;Lkotlin/jvm/functions/Function1;)V", "Ldx1/a0;", "data", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "o", "(Ldx1/a0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/lazy/x;", "Lax1/o;", "item", "", "isFilterSticky", "L", "(Landroidx/compose/foundation/lazy/x;Lax1/o;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Lax1/i;", "E", "(Lax1/i;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lax1/h;", "filterItem", "Lhr2/w0;", "onQuickFilterEvent", "", "onNavigate", "Lmd0/ge3;", "persistFilter", "z", "(Lax1/h;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "K", "(Landroidx/compose/foundation/lazy/x;Lax1/o;Lkotlin/jvm/functions/Function1;)V", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dx1.s */
/* loaded from: classes18.dex */
public final class C23644s {

    /* compiled from: DealDiscoveryListing.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDiscoveryListingKt$HorizontalFilterItem$3$1", m123675f = "DealDiscoveryListing.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dx1.s$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f82792d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC5659h f82793e;

        /* renamed from: f */
        public final /* synthetic */ Function1<ShoppingSearchCriteriaInput, Unit> f82794f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC5659h abstractC5659h, Function1<? super ShoppingSearchCriteriaInput, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f82793e = abstractC5659h;
            this.f82794f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f82793e, this.f82794f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f82792d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (((C5662k) this.f82793e).getShouldPersistFilter()) {
                this.f82794f.invoke(((C5662k) this.f82793e).getSearchCriteriaInput());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealDiscoveryListing.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dx1.s$b */
    public static final class b implements Function1<AbstractC32877w0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<AbstractC23620d, Unit> f82795d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super AbstractC23620d, Unit> function1) {
            this.f82795d = function1;
        }

        /* renamed from: a */
        public final void m69536a(AbstractC32877w0 event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (event instanceof AbstractC32877w0.b) {
                this.f82795d.invoke(new AbstractC23620d.ApplyDealFilters(((AbstractC32877w0.b) event).m97593a()));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC32877w0 abstractC32877w0) {
            m69536a(abstractC32877w0);
            return Unit.f159932a;
        }
    }

    /* compiled from: DealDiscoveryListing.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dx1.s$c */
    public static final class c implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<AbstractC23620d, Unit> f82796d;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super AbstractC23620d, Unit> function1) {
            this.f82796d = function1;
        }

        /* renamed from: a */
        public final void m69537a(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f82796d.invoke(new AbstractC23620d.NavigateToDealDestination(it));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m69537a(str);
            return Unit.f159932a;
        }
    }

    /* compiled from: DealDiscoveryListing.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dx1.s$d */
    public static final class d implements Function1<ShoppingSearchCriteriaInput, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<AbstractC23620d, Unit> f82797d;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super AbstractC23620d, Unit> function1) {
            this.f82797d = function1;
        }

        /* renamed from: a */
        public final void m69538a(ShoppingSearchCriteriaInput it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f82797d.invoke(new AbstractC23620d.PersistFilters(AbstractC46506w0.INSTANCE.m146519c(it)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
            m69538a(shoppingSearchCriteriaInput);
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: dx1.s$e */
    public static final class e extends Lambda implements Function1 {

        /* renamed from: d */
        public static final e f82798d = new e();

        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((AbstractC5659h) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(AbstractC5659h abstractC5659h) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: dx1.s$f */
    public static final class f extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f82799d;

        /* renamed from: e */
        public final /* synthetic */ List f82800e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function1 function1, List list) {
            super(1);
            this.f82799d = function1;
            this.f82800e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f82799d.invoke(this.f82800e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: dx1.s$g */
    public static final class g extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f82801d;

        /* renamed from: e */
        public final /* synthetic */ Function1 f82802e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(List list, Function1 function1) {
            super(4);
            this.f82801d = list;
            this.f82802e = function1;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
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
                C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
            }
            AbstractC5659h abstractC5659h = (AbstractC5659h) this.f82801d.get(i14);
            interfaceC3048a.mo12271u(1641580088);
            interfaceC3048a.mo12271u(-1332512351);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f82802e);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(this.f82802e);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1332517249);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f82802e);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new c(this.f82802e);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function1 function12 = (Function1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1332499857);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(this.f82802e);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new d(this.f82802e);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C23644s.m69535z(abstractC5659h, function1, function12, (Function1) objMo12199O3, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: DealDiscoveryListing.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dx1.s$h */
    public static final class h implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5666o f82803d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC23620d, Unit> f82804e;

        /* JADX WARN: Multi-variable type inference failed */
        public h(InterfaceC5666o interfaceC5666o, Function1<? super AbstractC23620d, Unit> function1) {
            this.f82803d = interfaceC5666o;
            this.f82804e = function1;
        }

        /* renamed from: C */
        public static final Unit m69539C(Function1 function1, AbstractC23620d it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(it);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: r */
        public static final Unit m69546r(Function1 function1, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(new AbstractC23620d.NavigateToFlightSearchResult(it));
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m69547v(Function1 function1, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(new AbstractC23620d.NavigateToDealDestination(it));
            return Unit.f159932a;
        }

        /* renamed from: w */
        public static final Unit m69548w(Function1 function1, ShoppingSearchCriteriaInput it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(new AbstractC23620d.ApplyDealFilters(AbstractC46506w0.INSTANCE.m146519c(it)));
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m69549x(Function1 function1, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(new AbstractC23620d.NavigateToDealDestination(it));
            return Unit.f159932a;
        }

        /* renamed from: y */
        public static final Unit m69550y(Function1 function1) {
            function1.invoke(AbstractC23620d.f.f82734a);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m69551n(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: n */
        public final void m69551n(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1400307872, i14, -1, "com.eg.shareduicomponents.dealdiscovery.listings.presentation.scrollingItem.<anonymous> (DealDiscoveryListing.kt:274)");
            }
            InterfaceC5666o interfaceC5666o = this.f82803d;
            if (interfaceC5666o instanceof DealsFlightOfferCardData) {
                interfaceC3048a.mo12271u(842592355);
                DealsFlightOfferCardData dealsFlightOfferCardData = (DealsFlightOfferCardData) this.f82803d;
                Modifier modifierM69481g = C23623e0.m69481g(Modifier.INSTANCE, interfaceC3048a, 6);
                interfaceC3048a.mo12271u(581375089);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f82804e);
                final Function1<AbstractC23620d, Unit> function1 = this.f82804e;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: dx1.t
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C23644s.h.m69546r(function1, (String) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C25929q0.m76803r(dealsFlightOfferCardData, modifierM69481g, (Function1) objMo12199O, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else if (interfaceC5666o instanceof DealsUnavailableCardData) {
                interfaceC3048a.mo12271u(842910508);
                C25915l1.m76763b((DealsUnavailableCardData) this.f82803d, C23623e0.m69481g(Modifier.INSTANCE, interfaceC3048a, 6), interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else if (interfaceC5666o instanceof DealsHeaderData) {
                interfaceC3048a.mo12271u(581386715);
                C25949z0.m76856o((DealsHeaderData) this.f82803d, C3519q2.m15206a(C23623e0.m69478d(Modifier.INSTANCE, interfaceC3048a, 6), "DealHeaderItem"), null, interfaceC3048a, 0, 4);
                interfaceC3048a.mo12262r();
            } else if (interfaceC5666o instanceof DealGroupHeaderData) {
                interfaceC3048a.mo12271u(581393664);
                C25946y.m76840p((DealGroupHeaderData) this.f82803d, C23623e0.m69476b(Modifier.INSTANCE, interfaceC3048a, 6), interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else if (interfaceC5666o instanceof DealGroupButtonData) {
                interfaceC3048a.mo12271u(581398982);
                DealGroupButtonData dealGroupButtonData = (DealGroupButtonData) this.f82803d;
                Modifier modifierM69475a = C23623e0.m69475a(Modifier.INSTANCE, interfaceC3048a, 6);
                interfaceC3048a.mo12271u(581403122);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f82804e);
                final Function1<AbstractC23620d, Unit> function12 = this.f82804e;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: dx1.u
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C23644s.h.m69548w(function12, (ShoppingSearchCriteriaInput) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C25946y.m76832h(dealGroupButtonData, modifierM69475a, (Function1) objMo12199O2, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else if (interfaceC5666o instanceof DealGroupNavigationButtonData) {
                interfaceC3048a.mo12271u(581410659);
                DealGroupNavigationButtonData dealGroupNavigationButtonData = (DealGroupNavigationButtonData) this.f82803d;
                Modifier modifierM69475a2 = C23623e0.m69475a(Modifier.INSTANCE, interfaceC3048a, 6);
                interfaceC3048a.mo12271u(581414410);
                boolean zMo12268t3 = interfaceC3048a.mo12268t(this.f82804e);
                final Function1<AbstractC23620d, Unit> function13 = this.f82804e;
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: dx1.v
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C23644s.h.m69549x(function13, (String) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C25946y.m76833i(dealGroupNavigationButtonData, modifierM69475a2, (Function1) objMo12199O3, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else if (interfaceC5666o instanceof DealSearchFormLinkData) {
                interfaceC3048a.mo12271u(581419044);
                DealSearchFormLinkData dealSearchFormLinkData = (DealSearchFormLinkData) this.f82803d;
                Modifier modifierM69479e = C23623e0.m69479e(Modifier.INSTANCE, interfaceC3048a, 6);
                interfaceC3048a.mo12271u(581422981);
                boolean zMo12268t4 = interfaceC3048a.mo12268t(this.f82804e);
                final Function1<AbstractC23620d, Unit> function14 = this.f82804e;
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12268t4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: dx1.w
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C23644s.h.m69550y(function14);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                C25893e0.m76714f(dealSearchFormLinkData, modifierM69479e, (Function0) objMo12199O4, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else if (interfaceC5666o instanceof DealGroupSectionSpacer) {
                interfaceC3048a.mo12271u(581427323);
                C2049t1.m7612a(C23623e0.m69477c(Modifier.INSTANCE, interfaceC3048a, 6), interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else if (interfaceC5666o instanceof DealsTrackingToggleContainerData) {
                interfaceC3048a.mo12271u(581431747);
                DealsTrackingToggleContainerData dealsTrackingToggleContainerData = (DealsTrackingToggleContainerData) this.f82803d;
                Modifier modifierM69481g2 = C23623e0.m69481g(Modifier.INSTANCE, interfaceC3048a, 6);
                interfaceC3048a.mo12271u(581436056);
                boolean zMo12268t5 = interfaceC3048a.mo12268t(this.f82804e);
                final Function1<AbstractC23620d, Unit> function15 = this.f82804e;
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12268t5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: dx1.x
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C23644s.h.m69539C(function15, (AbstractC23620d) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O5);
                }
                interfaceC3048a.mo12262r();
                C25909j1.m76728e(dealsTrackingToggleContainerData, modifierM69481g2, (Function1) objMo12199O5, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else if (interfaceC5666o instanceof DealsTrackingCarouselContainerData) {
                interfaceC3048a.mo12271u(581438516);
                DealsTrackingCarouselContainerData dealsTrackingCarouselContainerData = (DealsTrackingCarouselContainerData) this.f82803d;
                Modifier modifierM69480f = C23623e0.m69480f(Modifier.INSTANCE, interfaceC3048a, 6);
                interfaceC3048a.mo12271u(581442670);
                boolean zMo12268t6 = interfaceC3048a.mo12268t(this.f82804e);
                final Function1<AbstractC23620d, Unit> function16 = this.f82804e;
                Object objMo12199O6 = interfaceC3048a.mo12199O();
                if (zMo12268t6 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O6 = new Function1() { // from class: dx1.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C23644s.h.m69547v(function16, (String) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O6);
                }
                interfaceC3048a.mo12262r();
                C25894e1.m76722b(dealsTrackingCarouselContainerData, modifierM69480f, (Function1) objMo12199O6, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(844930778);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: DealDiscoveryListing.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dx1.s$i */
    public static final class i implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5666o f82805d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC23620d, Unit> f82806e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Boolean> f82807f;

        /* compiled from: DealDiscoveryListing.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: dx1.s$i$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5666o f82808d;

            /* renamed from: e */
            public final /* synthetic */ Function1<AbstractC23620d, Unit> f82809e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Boolean> f82810f;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC5666o interfaceC5666o, Function1<? super AbstractC23620d, Unit> function1, Function0<Boolean> function0) {
                this.f82808d = interfaceC5666o;
                this.f82809e = function1;
                this.f82810f = function0;
            }

            /* renamed from: a */
            public final void m69553a(InterfaceC3048a interfaceC3048a, int i14) {
                InterfaceC3048a interfaceC3048a2;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-160368603, i14, -1, "com.eg.shareduicomponents.dealdiscovery.listings.presentation.stickyItem.<anonymous>.<anonymous> (DealDiscoveryListing.kt:181)");
                }
                InterfaceC5666o interfaceC5666o = this.f82808d;
                Function1<AbstractC23620d, Unit> function1 = this.f82809e;
                Function0<Boolean> function0 = this.f82810f;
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
                interfaceC3048a.mo12271u(-1640301147);
                if (interfaceC5666o instanceof DealListingFiltersData) {
                    C23644s.m69502E((DealListingFiltersData) interfaceC5666o, function1, interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-1640297093);
                if (function0.invoke().booleanValue()) {
                    interfaceC3048a2 = interfaceC3048a;
                    C2809s0.m11172a(C3519q2.m15206a(companion, "DealsQuickAccessFilterDivider"), 0L, 0.0f, 0.0f, interfaceC3048a2, 6, 14);
                } else {
                    interfaceC3048a2 = interfaceC3048a;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m69553a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public i(InterfaceC5666o interfaceC5666o, Function1<? super AbstractC23620d, Unit> function1, Function0<Boolean> function0) {
            this.f82805d = interfaceC5666o;
            this.f82806e = function1;
            this.f82807f = function0;
        }

        /* renamed from: a */
        public final void m69552a(InterfaceC2082c stickyHeader, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(stickyHeader, "$this$stickyHeader");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1169589481, i14, -1, "com.eg.shareduicomponents.dealdiscovery.listings.presentation.stickyItem.<anonymous> (DealDiscoveryListing.kt:176)");
            }
            C2774l3.m10993a(C3519q2.m15206a(Modifier.INSTANCE, "DealsFilterContainer"), null, C18516a.f60310a.m47149Po(interfaceC3048a, C18516a.f60311b), 0L, null, 0.0f, C76975c.m241308e(-160368603, true, new a(this.f82805d, this.f82806e, this.f82807f), interfaceC3048a, 54), interfaceC3048a, 1572870, 58);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m69552a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m69498A(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        Intrinsics.checkNotNullParameter(shoppingSearchCriteriaInput, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m69499B(Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m69500C(Function1 function1, AbstractC5659h abstractC5659h, Function1 function12, AbstractC32877w0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(action);
        C5662k c5662k = (C5662k) abstractC5659h;
        if (c5662k.getShouldPersistFilter()) {
            function12.invoke(c5662k.getSearchCriteriaInput());
        }
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m69501D(AbstractC5659h abstractC5659h, Function1 function1, Function1 function12, Function1 function13, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m69535z(abstractC5659h, function1, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m69502E(final DealListingFiltersData dealListingFiltersData, final Function1<? super AbstractC23620d, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1059996258);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(dealListingFiltersData) ? 4 : 2) | i14;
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
                C3049b.m12472S(1059996258, i15, -1, "com.eg.shareduicomponents.dealdiscovery.listings.presentation.HorizontalFilters (DealDiscoveryListing.kt:197)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C23623e0.m69483i(Modifier.INSTANCE, interfaceC3048aMo12172C, 6), 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16));
            InterfaceC2006f1 interfaceC2006f1M7342e = C1998d1.m7342e(c18518c.m48216N5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48216N5(interfaceC3048aMo12172C, i16), 0.0f, 10, null);
            interfaceC3048aMo12172C.mo12271u(1959010651);
            boolean z14 = ((i15 & 14) == 4) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: dx1.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C23644s.m69503F(dealListingFiltersData, function1, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7740b(modifierM7573h, null, interfaceC2006f1M7342e, false, fVarM7434o, null, null, false, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, 234);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dx1.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23644s.m69504G(dealListingFiltersData, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m69503F(DealListingFiltersData dealListingFiltersData, Function1 function1, InterfaceC2252x LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        List<AbstractC5659h> listM25861b = dealListingFiltersData.m25861b();
        LazyRow.mo7967j(listM25861b.size(), null, new f(e.f82798d, listM25861b), C76975c.m241306c(-632812321, true, new g(listM25861b, function1)));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m69504G(DealListingFiltersData dealListingFiltersData, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m69502E(dealListingFiltersData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m69507J(@NotNull AbstractC23620d it, @NotNull AbstractC23617b0 uiModel, @NotNull Function1<? super AbstractC23620d, Unit> onAction) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        if (!(it instanceof AbstractC23620d.ApplyDealFilters)) {
            onAction.invoke(it);
        } else {
            uiModel.mo69441a(((AbstractC23620d.ApplyDealFilters) it).m69470a());
            onAction.invoke(it);
        }
    }

    /* renamed from: K */
    public static final void m69508K(@NotNull InterfaceC2252x interfaceC2252x, @NotNull InterfaceC5666o item, @NotNull Function1<? super AbstractC23620d, Unit> onAction) {
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(1400307872, true, new h(item, onAction)), 3, null);
    }

    /* renamed from: L */
    public static final void m69509L(@NotNull InterfaceC2252x interfaceC2252x, @NotNull InterfaceC5666o item, @NotNull Function0<Boolean> isFilterSticky, @NotNull Function1<? super AbstractC23620d, Unit> onAction) {
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(isFilterSticky, "isFilterSticky");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC2252x.m8445d(interfaceC2252x, "stickyFilter", null, C76975c.m241306c(1169589481, true, new i(item, onAction, isFilterSticky)), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m69524o(@org.jetbrains.annotations.NotNull final dx1.DealDiscoveryResult r22, androidx.compose.p019ui.Modifier r23, androidx.compose.foundation.layout.InterfaceC2006f1 r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super dx1.AbstractC23620d, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dx1.C23644s.m69524o(dx1.a0, androidx.compose.ui.Modifier, androidx.compose.foundation.layout.f1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final boolean m69525p(LazyListState lazyListState) {
        List<InterfaceC2135l> listMo7673h = lazyListState.m7718t().mo7673h();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo7673h) {
            if (Intrinsics.m123810e(((InterfaceC2135l) obj).getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String(), "stickyFilter")) {
                arrayList.add(obj);
            }
        }
        InterfaceC2135l interfaceC2135l = (InterfaceC2135l) CollectionsKt.m123365x0(arrayList, 0);
        return interfaceC2135l != null && listMo7673h.size() >= 4 && interfaceC2135l.getOffset() == 0;
    }

    /* renamed from: q */
    public static final boolean m69526q(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: r */
    public static final Unit m69527r(DealDiscoveryResult dealDiscoveryResult, Function1 function1, final InterfaceC53426d3 interfaceC53426d3, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        List<InterfaceC5666o> listM69434d = dealDiscoveryResult.m69434d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM69434d, 10));
        for (InterfaceC5666o interfaceC5666o : listM69434d) {
            if (interfaceC5666o instanceof InterfaceC5663l) {
                m69509L(LazyColumn, interfaceC5666o, new Function0() { // from class: dx1.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C23644s.m69528s(interfaceC53426d3));
                    }
                }, function1);
            } else if (interfaceC5666o instanceof InterfaceC5661j) {
                m69508K(LazyColumn, interfaceC5666o, function1);
            }
            arrayList.add(Unit.f159932a);
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final boolean m69528s(InterfaceC53426d3 interfaceC53426d3) {
        return m69526q(interfaceC53426d3);
    }

    /* renamed from: t */
    public static final Unit m69529t(DealDiscoveryResult dealDiscoveryResult, Modifier modifier, InterfaceC2006f1 interfaceC2006f1, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m69524o(dealDiscoveryResult, modifier, interfaceC2006f1, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m69530u(@NotNull final AbstractC23617b0 uiModel, Modifier modifier, @NotNull final Function1<? super AbstractC23620d, Unit> onAction, @NotNull final Function0<Unit> onError, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(onError, "onError");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1744869129);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(uiModel) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onError) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            modifier2 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1744869129, i16, -1, "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDiscoveryResults (DealDiscoveryListing.kt:69)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            AbstractC23619c0 abstractC23619c0 = (AbstractC23619c0) C77246a.m242495c(uiModel.mo69442c(), null, null, null, interfaceC3048a2, 0, 7).getValue();
            if (abstractC23619c0 instanceof AbstractC23619c0.b) {
                interfaceC3048a2.mo12271u(-2132627572);
                Modifier modifierM7571f = C2043r1.m7571f(modifier2, 0.0f, 1, null);
                InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7571f);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C18422e0.m45866b(AbstractC68185j.c.f272777i, C3519q2.m15206a(C2024l.f10204a.mo7508d(Modifier.INSTANCE, companion.m12802e()), "DealDiscoveryLoadingState"), null, interfaceC3048a2, AbstractC68185j.c.f272778j, 4);
                interfaceC3048a2 = interfaceC3048a2;
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12262r();
            } else if (abstractC23619c0 instanceof AbstractC23619c0.Success) {
                interfaceC3048a2.mo12271u(-1686550381);
                DealDiscoveryResult listingResult = ((AbstractC23619c0.Success) abstractC23619c0).getListingResult();
                Modifier modifierM7571f2 = C2043r1.m7571f(C3519q2.m15206a(modifier2, "DealDiscoveryListing"), 0.0f, 1, null);
                interfaceC3048a2.mo12271u(-2132611076);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(uiModel) | ((i16 & 896) == 256);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: dx1.e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C23644s.m69531v(uiModel, onAction, (AbstractC23620d) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                m69524o(listingResult, modifierM7571f2, null, (Function1) objMo12199O, interfaceC3048a2, 0, 4);
                interfaceC3048a2.mo12262r();
            } else if (abstractC23619c0 instanceof AbstractC23619c0.NoDealResult) {
                interfaceC3048a2.mo12271u(-1686152434);
                AbstractC23619c0.NoDealResult noDealResult = (AbstractC23619c0.NoDealResult) abstractC23619c0;
                interfaceC3048a2.mo12271u(-2132598380);
                boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(uiModel) | ((i16 & 896) == 256);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: dx1.j
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C23644s.m69532w(uiModel, onAction, (AbstractC23620d) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                C25933r1.m76817e(noDealResult, modifier2, (Function1) objMo12199O2, interfaceC3048a2, i16 & 112, 0);
                interfaceC3048a2 = interfaceC3048a2;
                interfaceC3048a2.mo12262r();
            } else {
                if (!(abstractC23619c0 instanceof AbstractC23619c0.Error)) {
                    interfaceC3048a2.mo12271u(-2132630209);
                    interfaceC3048a2.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a2.mo12271u(-1685906697);
                Modifier modifierM7571f3 = C2043r1.m7571f(modifier2, 0.0f, 1, null);
                InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion3.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7571f3);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                Modifier modifierMo7508d = C2024l.f10204a.mo7508d(Modifier.INSTANCE, companion3.m12802e());
                interfaceC3048a2.mo12271u(291823843);
                boolean zMo12203Q3 = interfaceC3048a2.mo12203Q(uiModel);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: dx1.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C23644s.m69533x(uiModel);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12262r();
                C25928q.m76776d(modifierMo7508d, (Function0) objMo12199O3, interfaceC3048a2, 0, 0);
                interfaceC3048a2.mo12244l();
                onError.invoke();
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dx1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23644s.m69534y(uiModel, modifier2, onAction, onError, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m69531v(AbstractC23617b0 abstractC23617b0, Function1 function1, AbstractC23620d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m69507J(it, abstractC23617b0, function1);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m69532w(AbstractC23617b0 abstractC23617b0, Function1 function1, AbstractC23620d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m69507J(it, abstractC23617b0, function1);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m69533x(AbstractC23617b0 abstractC23617b0) {
        abstractC23617b0.mo69443d();
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m69534y(AbstractC23617b0 abstractC23617b0, Modifier modifier, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m69530u(abstractC23617b0, modifier, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fe  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m69535z(final ax1.AbstractC5659h r17, final kotlin.jvm.functions.Function1<? super kotlin.AbstractC32877w0, kotlin.Unit> r18, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r19, kotlin.jvm.functions.Function1<? super md0.ShoppingSearchCriteriaInput, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dx1.C23644s.m69535z(ax1.h, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }
}
