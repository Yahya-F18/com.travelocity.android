package le2;

import ae2.C0709j1;
import ae2.InterfaceC0701h;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import br2.InterfaceC6925j;
import cd2.AbstractC7918j1;
import cd2.C7876b;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18518c;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import du3.C23268a;
import kotlin.AbstractC32855r0;
import kotlin.AbstractC32877w0;
import kotlin.C32820k0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.EnumC32850q0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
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
import le2.AbstractC43726o;
import ma.AbstractC46506w0;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import md0.xx1;
import p325iv.PropertySearchUniversalFiltersQuery;
import rz2.C66903q;
import tz2.AbstractC74583o;
import uz2.AbstractC76863d;
import w12.EnumC78671a;
import xv3.InterfaceC84103o0;

/* compiled from: PropertiesQuickFilter.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aY\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a«\u0001\u0010\u001d\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u0017\u001a\u00020\u00162#\b\u0002\u0010\u0019\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\f0\n2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a¡\u0001\u0010)\u001a\u00020\f2\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u001f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010#\u001a\u00020\"2\u001a\u0010(\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0018\u00010%0$2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0001¢\u0006\u0004\b)\u0010*\u001a\u000f\u0010+\u001a\u00020\fH\u0007¢\u0006\u0004\b+\u0010,\u001a\u0013\u0010.\u001a\u00020-*\u00020\"H\u0002¢\u0006\u0004\b.\u0010/¨\u00061²\u0006\f\u00100\u001a\u00020\u001a8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lle2/n;", "quickFiltersConfig", "Lmd0/w23;", "propertySearchCriteriaInput", "Lmd0/ty2;", "productShoppingCriteriaInput", "Lhr2/k0;", "propertyQuickFilterViewModel", "Lbr2/j;", "sortAndFilterFooterProvider", "Lkotlin/Function1;", "Lle2/o;", "", "onQuickFilterEvent", "A", "(Lle2/n;Lmd0/w23;Lmd0/ty2;Lhr2/k0;Lbr2/j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lmd0/ge3;", "searchCriteriaInput", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "Lae2/j1;", "mapListViewModel", "Lae2/h;", "mapInteraction", "", "isFromMap", "shouldShowAllFilterButtonOnly", "o", "(Lmd0/ge3;Lbr2/j;Lkotlin/jvm/functions/Function1;Lae2/j1;Lkotlin/jvm/functions/Function1;ZZLhr2/k0;Lmd0/w23;Lmd0/ty2;Landroidx/compose/runtime/a;II)V", "Luz2/d;", "Liv/c$e;", "sortAndFiltersState", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lkotlin/Function0;", "Lkotlin/Pair;", "Lcom/expedia/android/maps/api/EGLatLng;", "Lcom/expedia/android/maps/api/Bounds;", "mapCameraState", "t", "(Luz2/d;Lbr2/j;Lmd0/ge3;Lmd0/xx1;Lkotlin/jvm/functions/Function0;ZZLhr2/k0;Lmd0/w23;Lmd0/ty2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "m", "(Landroidx/compose/runtime/a;I)V", "Lhr2/q0;", "D", "(Lmd0/xx1;)Lhr2/q0;", "useSUIAllFiltersModal", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: le2.m */
/* loaded from: classes19.dex */
public final class C43724m {

    /* compiled from: PropertiesQuickFilter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.quickfilter.PropertiesQuickFilterKt$PropertyQuickFiltersSuccess$1$1", m123675f = "PropertiesQuickFilter.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: le2.m$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f175061d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC32855r0 f175062e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC43726o, Unit> f175063f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC32855r0 abstractC32855r0, Function1<? super AbstractC43726o, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f175062e = abstractC32855r0;
            this.f175063f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f175062e, this.f175063f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f175061d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f175062e != null) {
                this.f175063f.invoke(AbstractC43726o.a.f175075a);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertiesQuickFilter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.quickfilter.PropertiesQuickFilterKt$PropertyQuickFiltersSuccess$2$1", m123675f = "PropertiesQuickFilter.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: le2.m$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f175064d;

        /* renamed from: e */
        public final /* synthetic */ C32820k0 f175065e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC76863d<PropertySearchUniversalFiltersQuery.PropertySearch> f175066f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C32820k0 c32820k0, AbstractC76863d<PropertySearchUniversalFiltersQuery.PropertySearch> abstractC76863d, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f175065e = c32820k0;
            this.f175066f = abstractC76863d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f175065e, this.f175066f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PropertySearchUniversalFiltersQuery.UniversalSortAndFilter universalSortAndFilter;
            C23268a.m68194g();
            if (this.f175064d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C32820k0 c32820k0 = this.f175065e;
            PropertySearchUniversalFiltersQuery.PropertySearch propertySearchMo240752a = this.f175066f.mo240752a();
            c32820k0.m97305u3((propertySearchMo240752a == null || (universalSortAndFilter = propertySearchMo240752a.getUniversalSortAndFilter()) == null) ? null : universalSortAndFilter.getShoppingSortAndFilterContentFragment());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertiesQuickFilter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.quickfilter.PropertiesQuickFilterKt$SearchResultsQuickFiltersWrapper$1$1", m123675f = "PropertiesQuickFilter.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: le2.m$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f175067d;

        /* renamed from: e */
        public final /* synthetic */ ShoppingSearchCriteriaInput f175068e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC43726o, Unit> f175069f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, Function1<? super AbstractC43726o, Unit> function1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f175068e = shoppingSearchCriteriaInput;
            this.f175069f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f175068e, this.f175069f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f175067d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.f175068e;
            if (shoppingSearchCriteriaInput != null) {
                this.f175069f.invoke(new AbstractC43726o.FilterCriteriaUpdated(shoppingSearchCriteriaInput));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertiesQuickFilter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: le2.m$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f175070a;

        static {
            int[] iArr = new int[xx1.values().length];
            try {
                iArr[xx1.f206408l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[xx1.f206404h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f175070a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0149  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m137231A(@org.jetbrains.annotations.NotNull final le2.SearchResultsQuickFiltersConfig r19, md0.PropertySearchCriteriaInput r20, md0.ProductShoppingCriteriaInput r21, kotlin.C32820k0 r22, br2.InterfaceC6925j r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super le2.AbstractC43726o, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: le2.C43724m.m137231A(le2.n, md0.w23, md0.ty2, hr2.k0, br2.j, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Pair m137232B(C0709j1 c0709j1) {
        return c0709j1.m2247R3();
    }

    /* renamed from: C */
    public static final Unit m137233C(SearchResultsQuickFiltersConfig searchResultsQuickFiltersConfig, PropertySearchCriteriaInput propertySearchCriteriaInput, ProductShoppingCriteriaInput productShoppingCriteriaInput, C32820k0 c32820k0, InterfaceC6925j interfaceC6925j, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m137231A(searchResultsQuickFiltersConfig, propertySearchCriteriaInput, productShoppingCriteriaInput, c32820k0, interfaceC6925j, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final EnumC32850q0 m137234D(xx1 xx1Var) {
        int i14 = d.f175070a[xx1Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? EnumC32850q0.f123736g : EnumC32850q0.f123735f : EnumC32850q0.f123733d;
    }

    /* renamed from: m */
    public static final void m137247m(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC2006f1 interfaceC2006f1M7338a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(104273292);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(104273292, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.quickfilter.FilterBarLoadingSkeleton (PropertiesQuickFilter.kt:348)");
            }
            if (((Boolean) interfaceC3048aMo12172C.mo12231e(C66903q.m209716O())).booleanValue()) {
                interfaceC3048aMo12172C.mo12271u(1927805926);
                interfaceC2006f1M7338a = C1998d1.m7339b(C7876b.f40408a.m32354a(interfaceC3048aMo12172C, 6), C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1927809067);
                interfaceC2006f1M7338a = C1998d1.m7338a(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
                interfaceC3048aMo12172C.mo12262r();
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i15));
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7347j(C1882e.m6778d(C2043r1.m7574i(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), c18518c.m48493w5(interfaceC3048aMo12172C, i15)), Color.INSTANCE.m13137g(), null, 2, null), interfaceC2006f1M7338a), "QuickAccessSkeleton");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048aMo12172C, 48);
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
            interfaceC3048aMo12172C.mo12271u(-969817270);
            for (int i16 = 0; i16 < 5; i16++) {
                C18449p0.m46231a(EnumC21643f.f74847e, EnumC21639b.f74831e, null, interfaceC3048aMo12172C, 54, 4);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: le2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43724m.m137248n(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m137248n(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m137247m(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011c  */
    @kotlin.Deprecated
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m137249o(final md0.ShoppingSearchCriteriaInput r28, br2.InterfaceC6925j r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r30, @org.jetbrains.annotations.NotNull final ae2.C0709j1 r31, kotlin.jvm.functions.Function1<? super ae2.InterfaceC0701h, kotlin.Unit> r32, boolean r33, boolean r34, kotlin.C32820k0 r35, md0.PropertySearchCriteriaInput r36, md0.ProductShoppingCriteriaInput r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: le2.C43724m.m137249o(md0.ge3, br2.j, kotlin.jvm.functions.Function1, ae2.j1, kotlin.jvm.functions.Function1, boolean, boolean, hr2.k0, md0.w23, md0.ty2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m137250p(InterfaceC0701h it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Pair m137251q(C0709j1 c0709j1) {
        return c0709j1.m2247R3();
    }

    /* renamed from: r */
    public static final Unit m137252r(Function1 function1, Function1 function12, Function0 function0, AbstractC43726o event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof AbstractC43726o.QuickFiltersApplied) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC43726o.QuickFiltersApplied quickFiltersApplied = (AbstractC43726o.QuickFiltersApplied) event;
            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(quickFiltersApplied.getNewSearchCriteriaInput());
            Pair<EGLatLng, Bounds> pairM137265a = quickFiltersApplied.m137265a();
            EGLatLng eGLatLngM122970e = pairM137265a != null ? pairM137265a.m122970e() : null;
            Pair<EGLatLng, Bounds> pairM137265a2 = quickFiltersApplied.m137265a();
            function1.invoke(new InterfaceC0701h.QuickFilterApplied(abstractC46506w0M146519c, eGLatLngM122970e, pairM137265a2 != null ? pairM137265a2.m122971f() : null));
            function12.invoke(new AbstractC7918j1.f0(companion.m146519c(quickFiltersApplied.getNewSearchCriteriaInput())));
        } else if (event instanceof AbstractC43726o.AllFiltersClicked) {
            Pair pair = (Pair) function0.invoke();
            EGLatLng eGLatLng = pair != null ? (EGLatLng) pair.m122970e() : null;
            Pair pair2 = (Pair) function0.invoke();
            function1.invoke(new InterfaceC0701h.AllFiltersClicked(eGLatLng, pair2 != null ? (Bounds) pair2.m122971f() : null));
            function12.invoke(AbstractC7918j1.p0.f40627c);
        } else if (Intrinsics.m123810e(event, AbstractC43726o.a.f175075a)) {
            function12.invoke(AbstractC7918j1.b.f40575c);
            function1.invoke(InterfaceC0701h.a.f3355a);
        } else if (!(event instanceof AbstractC43726o.FilterCriteriaUpdated)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m137253s(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, InterfaceC6925j interfaceC6925j, Function1 function1, C0709j1 c0709j1, Function1 function12, boolean z14, boolean z15, C32820k0 c32820k0, PropertySearchCriteriaInput propertySearchCriteriaInput, ProductShoppingCriteriaInput productShoppingCriteriaInput, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m137249o(shoppingSearchCriteriaInput, interfaceC6925j, function1, c0709j1, function12, z14, z15, c32820k0, propertySearchCriteriaInput, productShoppingCriteriaInput, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:314:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0114  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m137254t(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p325iv.PropertySearchUniversalFiltersQuery.PropertySearch> r35, final br2.InterfaceC6925j r36, final md0.ShoppingSearchCriteriaInput r37, @org.jetbrains.annotations.NotNull final md0.xx1 r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Pair<com.expedia.android.maps.api.EGLatLng, com.expedia.android.maps.api.Bounds>> r39, boolean r40, boolean r41, kotlin.C32820k0 r42, md0.PropertySearchCriteriaInput r43, md0.ProductShoppingCriteriaInput r44, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super le2.AbstractC43726o, kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 1493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: le2.C43724m.m137254t(uz2.d, br2.j, md0.ge3, md0.xx1, kotlin.jvm.functions.Function0, boolean, boolean, hr2.k0, md0.w23, md0.ty2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: u */
    public static final boolean m137255u(AbstractC74583o abstractC74583o) {
        return abstractC74583o.resolveExperiment(EnumC78671a.f322394G2.getId()).isVariant1();
    }

    /* renamed from: v */
    public static final boolean m137256v(Lazy<Boolean> lazy) {
        return lazy.getValue().booleanValue();
    }

    /* renamed from: w */
    public static final Unit m137257w(AbstractC76863d abstractC76863d, InterfaceC6925j interfaceC6925j, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, xx1 xx1Var, Function0 function0, boolean z14, boolean z15, C32820k0 c32820k0, PropertySearchCriteriaInput propertySearchCriteriaInput, ProductShoppingCriteriaInput productShoppingCriteriaInput, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m137254t(abstractC76863d, interfaceC6925j, shoppingSearchCriteriaInput, xx1Var, function0, z14, z15, c32820k0, propertySearchCriteriaInput, productShoppingCriteriaInput, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m137258x(InterfaceC53449i1 interfaceC53449i1, Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m137259y(Function1 function1, Function0 function0, AbstractC32877w0 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.m123810e(event, AbstractC32877w0.a.f123915a)) {
            function1.invoke(new AbstractC43726o.AllFiltersClicked((Pair) function0.invoke()));
        } else {
            if (!(event instanceof AbstractC32877w0.b)) {
                throw new NoWhenBranchMatchedException();
            }
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = ((AbstractC32877w0.b) event).m97593a().m146515a();
            if (shoppingSearchCriteriaInputM146515a != null) {
                function1.invoke(new AbstractC43726o.QuickFiltersApplied(shoppingSearchCriteriaInputM146515a, (Pair) function0.invoke()));
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m137260z(AbstractC76863d abstractC76863d, InterfaceC6925j interfaceC6925j, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, xx1 xx1Var, Function0 function0, boolean z14, boolean z15, C32820k0 c32820k0, PropertySearchCriteriaInput propertySearchCriteriaInput, ProductShoppingCriteriaInput productShoppingCriteriaInput, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m137254t(abstractC76863d, interfaceC6925j, shoppingSearchCriteriaInput, xx1Var, function0, z14, z15, c32820k0, propertySearchCriteriaInput, productShoppingCriteriaInput, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
