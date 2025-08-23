package dr2;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import com.expedia.flights.shared.FlightsConstants;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DestinationInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import p325iv.PropertySearchUniversalFiltersQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_PropertySortAndFilter.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÉ\u0002\u0010*\u001a\u00020\u001d2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00042\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00042\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00042\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00042\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00042\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u000f2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000f2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u001d0\u001bH\u0007¢\u0006\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/af0;", "destination", "Lma/w0;", "Lmd0/q13;", "marketing", "Lmd0/ty2;", "productShoppingCriteriaInput", "Lmd0/h33;", "propertyShopOptions", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/w23;", "criteria", "", "returnPropertyType", "includeSortAndFilterSignals", "dynamicFooterEnabled", "includeCriteria", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/ge3;", "searchCriteria", "floatingPillEnabled", "quickFilterEnabled", "Ldr2/e;", "onPropertySortAndFilterAction", "b", "(Lmd0/u40;Lmd0/af0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lmd0/ge3;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;IIII)V", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dr2.o */
/* loaded from: classes2.dex */
public final class C23041o {

    /* compiled from: QueryComponents_PropertySortAndFilter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.filter.QueryComponents_PropertySortAndFilterKt$PropertySortAndFilter$1$1", m123675f = "QueryComponents_PropertySortAndFilter.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dr2.o$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f79826d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PropertySearchUniversalFiltersQuery.Data> f79827e;

        /* renamed from: f */
        public final /* synthetic */ PropertySearchUniversalFiltersQuery f79828f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f79829g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f79830h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f79831i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<PropertySearchUniversalFiltersQuery.Data> interfaceC0087n, PropertySearchUniversalFiltersQuery propertySearchUniversalFiltersQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f79827e = interfaceC0087n;
            this.f79828f = propertySearchUniversalFiltersQuery;
            this.f79829g = enumC81214a;
            this.f79830h = enumC76865f;
            this.f79831i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f79827e, this.f79828f, this.f79829g, this.f79830h, this.f79831i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f79826d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f79827e.mo242w(this.f79828f, this.f79829g, this.f79830h, false, this.f79831i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_PropertySortAndFilter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dr2.o$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertySearchUniversalFiltersQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<PropertySearchUniversalFiltersQuery.Data>> f79832d;

        /* renamed from: e */
        public final /* synthetic */ ShoppingSearchCriteriaInput f79833e;

        /* renamed from: f */
        public final /* synthetic */ boolean f79834f;

        /* renamed from: g */
        public final /* synthetic */ boolean f79835g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC23031e, Unit> f79836h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC46506w0<ProductShoppingCriteriaInput> f79837i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f79838j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<PropertySearchUniversalFiltersQuery.Data>> interfaceC53426d3, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, boolean z14, boolean z15, Function1<? super AbstractC23031e, Unit> function1, AbstractC46506w0<ProductShoppingCriteriaInput> abstractC46506w0, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w02) {
            this.f79832d = interfaceC53426d3;
            this.f79833e = shoppingSearchCriteriaInput;
            this.f79834f = z14;
            this.f79835g = z15;
            this.f79836h = function1;
            this.f79837i = abstractC46506w0;
            this.f79838j = abstractC46506w02;
        }

        /* renamed from: a */
        public final void m67464a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<PropertySearchUniversalFiltersQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048a.mo12268t(modifier) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 131) == 130 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1941170092, i15, -1, "com.eg.shareduicomponents.sortandfilter.filter.PropertySortAndFilter.<anonymous> (QueryComponents_PropertySortAndFilter.kt:109)");
            }
            C23039m.m67452h(modifier, this.f79832d, this.f79833e, this.f79834f, this.f79835g, this.f79836h, this.f79837i, this.f79838j, interfaceC3048a, i15 & 14, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertySearchUniversalFiltersQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m67464a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x069b  */
    /* JADX WARN: Removed duplicated region for block: B:402:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m67462b(md0.ContextInput r32, @org.jetbrains.annotations.NotNull final md0.DestinationInput r33, ma.AbstractC46506w0<md0.PropertyMarketingInfoInput> r34, ma.AbstractC46506w0<md0.ProductShoppingCriteriaInput> r35, ma.AbstractC46506w0<md0.PropertyShopOptionsInput> r36, ma.AbstractC46506w0<md0.ShoppingContextInput> r37, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r38, ma.AbstractC46506w0<java.lang.Boolean> r39, ma.AbstractC46506w0<java.lang.Boolean> r40, ma.AbstractC46506w0<java.lang.Boolean> r41, ma.AbstractC46506w0<java.lang.Boolean> r42, wz2.EnumC81214a r43, uz2.EnumC76865f r44, vz2.AbstractC78634e r45, boolean r46, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r47, java.lang.String r48, java.lang.String r49, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r50, @org.jetbrains.annotations.NotNull final md0.ShoppingSearchCriteriaInput r51, final boolean r52, final boolean r53, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super dr2.AbstractC23031e, kotlin.Unit> r54, androidx.compose.runtime.InterfaceC3048a r55, final int r56, final int r57, final int r58, final int r59) {
        /*
            Method dump skipped, instructions count: 1725
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dr2.C23041o.m67462b(md0.u40, md0.af0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, md0.ge3, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m67463c(ContextInput contextInput, DestinationInput destinationInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, Modifier modifier, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, boolean z15, boolean z16, Function1 function1, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m67462b(contextInput, destinationInput, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, abstractC46506w05, abstractC46506w06, abstractC46506w07, abstractC46506w08, abstractC46506w09, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, modifier, shoppingSearchCriteriaInput, z15, z16, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }
}
