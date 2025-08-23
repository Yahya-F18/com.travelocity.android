package bf2;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import cd2.AbstractC7918j1;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.utils.Constants;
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
import p325iv.ThematicSearchQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_LodgingHeaderThematicSearchCategoryTabs.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aå\u0002\u0010.\u001a\u00020'2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00042\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00042\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00042\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00042\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00042\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00042\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00042\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00042\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00042\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00042\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\u001c2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010+\u001a\u00020)2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020'0%H\u0007¢\u0006\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/af0;", "destination", "Lma/w0;", "", "Lmd0/y63;", ShareLogConstants.ROOMS, "Lmd0/k03;", "dateRange", "Lmd0/i33;", Constants.HOTEL_FILTER_SORT_KEY, "Lmd0/x23;", "filters", "Lmd0/q13;", "marketing", "Lmd0/h33;", "propertyShopOptions", "Lmd0/fm2;", "searchPagination", "Lmd0/v73;", "searchIntent", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/w23;", "criteria", "Lmd0/ty2;", "productShoppingCriteriaInput", "", "returnPropertyType", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "Lcd2/j1;", "interaction", "b", "(Lmd0/u40;Lmd0/af0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;IIII)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bf2.f */
/* loaded from: classes19.dex */
public final class C6458f {

    /* compiled from: QueryComponents_LodgingHeaderThematicSearchCategoryTabs.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.thematiccategorycarousel.QueryComponents_LodgingHeaderThematicSearchCategoryTabsKt$LodgingHeaderThematicSearchCategoryTabs$1$1", m123675f = "QueryComponents_LodgingHeaderThematicSearchCategoryTabs.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: bf2.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f33622d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<ThematicSearchQuery.Data> f33623e;

        /* renamed from: f */
        public final /* synthetic */ ThematicSearchQuery f33624f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f33625g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f33626h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f33627i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<ThematicSearchQuery.Data> interfaceC0087n, ThematicSearchQuery thematicSearchQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f33623e = interfaceC0087n;
            this.f33624f = thematicSearchQuery;
            this.f33625g = enumC81214a;
            this.f33626h = enumC76865f;
            this.f33627i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f33623e, this.f33624f, this.f33625g, this.f33626h, this.f33627i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f33622d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f33623e.mo242w(this.f33624f, this.f33625g, this.f33626h, false, this.f33627i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_LodgingHeaderThematicSearchCategoryTabs.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bf2.f$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ThematicSearchQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<ThematicSearchQuery.Data>> f33628d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f33629e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<ThematicSearchQuery.Data>> interfaceC53426d3, Function1<? super AbstractC7918j1, Unit> function1) {
            this.f33628d = interfaceC53426d3;
            this.f33629e = function1;
        }

        /* renamed from: a */
        public final void m28047a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<ThematicSearchQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(208125305, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.thematiccategorycarousel.LodgingHeaderThematicSearchCategoryTabs.<anonymous> (QueryComponents_LodgingHeaderThematicSearchCategoryTabs.kt:114)");
            }
            C6456d.m28040c(this.f33628d, this.f33629e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ThematicSearchQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m28047a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:409:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m28045b(md0.ContextInput r34, @org.jetbrains.annotations.NotNull final md0.DestinationInput r35, ma.AbstractC46506w0<? extends java.util.List<md0.RoomInput>> r36, ma.AbstractC46506w0<md0.PropertyDateRangeInput> r37, ma.AbstractC46506w0<? extends md0.i33> r38, ma.AbstractC46506w0<md0.PropertySearchFiltersInput> r39, ma.AbstractC46506w0<md0.PropertyMarketingInfoInput> r40, ma.AbstractC46506w0<md0.PropertyShopOptionsInput> r41, ma.AbstractC46506w0<md0.PaginationInput> r42, ma.AbstractC46506w0<md0.SearchIntentInput> r43, ma.AbstractC46506w0<md0.ShoppingContextInput> r44, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r45, ma.AbstractC46506w0<md0.ProductShoppingCriteriaInput> r46, ma.AbstractC46506w0<java.lang.Boolean> r47, wz2.EnumC81214a r48, uz2.EnumC76865f r49, vz2.AbstractC78634e r50, boolean r51, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r52, java.lang.String r53, java.lang.String r54, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r55, androidx.compose.runtime.InterfaceC3048a r56, final int r57, final int r58, final int r59, final int r60) {
        /*
            Method dump skipped, instructions count: 1744
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bf2.C6458f.m28045b(md0.u40, md0.af0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m28046c(ContextInput contextInput, DestinationInput destinationInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, AbstractC46506w0 abstractC46506w011, AbstractC46506w0 abstractC46506w012, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, Function1 function1, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m28045b(contextInput, destinationInput, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, abstractC46506w05, abstractC46506w06, abstractC46506w07, abstractC46506w08, abstractC46506w09, abstractC46506w010, abstractC46506w011, abstractC46506w012, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }
}
