package wd2;

import a03.InterfaceC0087n;
import ae2.C0709j1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import br2.InterfaceC6925j;
import cd2.AbstractC7918j1;
import cd2.C7976x0;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.shared.FlightsConstants;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.OneKeyLoyaltyBannerInput;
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
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DestinationInput;
import md0.ak2;
import oe2.C57401h;
import p325iv.PropertySearchQuery;
import s72.UISPrimePageIdentity;
import td2.C72193c;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_PropertyListingViewContainer.kt */
@Metadata(m122959d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0099\u0004\u0010H\u001a\u00020'2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00042\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00042\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00042\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00042\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00042\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00042\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00042\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00042\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00042\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00042\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00042\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\u001a2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010+\u001a\u00020)2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020'0%2\b\u00103\u001a\u0004\u0018\u0001022\b\u00105\u001a\u0004\u0018\u0001042\u0006\u00106\u001a\u00020\u001a2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020'0%2\u0006\u00109\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020<2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020'0>2\u0014\u0010A\u001a\u0010\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020'\u0018\u00010%2\b\u0010C\u001a\u0004\u0018\u00010B2\b\u0010E\u001a\u0004\u0018\u00010D2\b\u0010G\u001a\u0004\u0018\u00010FH\u0007¢\u0006\u0004\bH\u0010I¨\u0006J"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/af0;", "destination", "Lma/w0;", "", "Lmd0/y63;", ShareLogConstants.ROOMS, "Lmd0/k03;", "dateRange", "Lmd0/i33;", Constants.HOTEL_FILTER_SORT_KEY, "Lmd0/x23;", "filters", "Lmd0/q13;", "marketing", "Lmd0/ty2;", "productShoppingCriteriaInput", "Lmd0/h33;", "propertyShopOptions", "Lmd0/fm2;", "searchPagination", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/w23;", "criteria", "", "includeMessagingModule", "includePackageProductCard", "includePackageLodgingHeader", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "Lcd2/x0;", "srpViewModel", "Lcd2/j1;", "interaction", "Ltp1/w0;", "oneKeyInput", "Lbr2/j;", "sortAndFilterFooterProvider", "isInstallmentPlanEnabled", "", "lastVisibleValue", "isOneKeyActive", "isPagination", "fromPackages", "Loe2/h;", "quickPreviewViewModel", "Lkotlin/Function0;", "finishPackageFirstLoad", "Lae2/j1;", "propertyQuickFilterBar", "Ls72/s;", CarConstants.KEY_PAGE_IDENTITY, "Lmd0/ak2;", "packageType", "Ltd2/c;", "splitViewSlimBanner", "b", "(Lmd0/u40;Lmd0/af0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lcd2/x0;Lkotlin/jvm/functions/Function1;Ltp1/w0;Lbr2/j;ZLkotlin/jvm/functions/Function1;ZZZLoe2/h;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Ls72/s;Lmd0/ak2;Ltd2/c;Landroidx/compose/runtime/a;IIIIII)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wd2.y4 */
/* loaded from: classes19.dex */
public final class C79326y4 {

    /* compiled from: QueryComponents_PropertyListingViewContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.QueryComponents_PropertyListingViewContainerKt$PropertyListingViewContainer$1$1", m123675f = "QueryComponents_PropertyListingViewContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: wd2.y4$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f327052d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PropertySearchQuery.Data> f327053e;

        /* renamed from: f */
        public final /* synthetic */ PropertySearchQuery f327054f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f327055g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f327056h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f327057i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<PropertySearchQuery.Data> interfaceC0087n, PropertySearchQuery propertySearchQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f327053e = interfaceC0087n;
            this.f327054f = propertySearchQuery;
            this.f327055g = enumC81214a;
            this.f327056h = enumC76865f;
            this.f327057i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f327053e, this.f327054f, this.f327055g, this.f327056h, this.f327057i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f327052d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f327053e.mo242w(this.f327054f, this.f327055g, this.f327056h, false, this.f327057i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_PropertyListingViewContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.y4$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertySearchQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ContextInput f327058d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<PropertySearchQuery.Data>> f327059e;

        /* renamed from: f */
        public final /* synthetic */ C7976x0 f327060f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f327061g;

        /* renamed from: h */
        public final /* synthetic */ OneKeyLoyaltyBannerInput f327062h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC6925j f327063i;

        /* renamed from: j */
        public final /* synthetic */ boolean f327064j;

        /* renamed from: k */
        public final /* synthetic */ Function1<Integer, Unit> f327065k;

        /* renamed from: l */
        public final /* synthetic */ boolean f327066l;

        /* renamed from: m */
        public final /* synthetic */ boolean f327067m;

        /* renamed from: n */
        public final /* synthetic */ boolean f327068n;

        /* renamed from: o */
        public final /* synthetic */ C57401h f327069o;

        /* renamed from: p */
        public final /* synthetic */ Function0<Unit> f327070p;

        /* renamed from: q */
        public final /* synthetic */ Function3<C0709j1, InterfaceC3048a, Integer, Unit> f327071q;

        /* renamed from: r */
        public final /* synthetic */ UISPrimePageIdentity f327072r;

        /* renamed from: s */
        public final /* synthetic */ ak2 f327073s;

        /* renamed from: t */
        public final /* synthetic */ C72193c f327074t;

        /* JADX WARN: Multi-variable type inference failed */
        public b(ContextInput contextInput, InterfaceC53426d3<? extends AbstractC76863d<PropertySearchQuery.Data>> interfaceC53426d3, C7976x0 c7976x0, Function1<? super AbstractC7918j1, Unit> function1, OneKeyLoyaltyBannerInput oneKeyLoyaltyBannerInput, InterfaceC6925j interfaceC6925j, boolean z14, Function1<? super Integer, Unit> function12, boolean z15, boolean z16, boolean z17, C57401h c57401h, Function0<Unit> function0, Function3<? super C0709j1, ? super InterfaceC3048a, ? super Integer, Unit> function3, UISPrimePageIdentity uISPrimePageIdentity, ak2 ak2Var, C72193c c72193c) {
            this.f327058d = contextInput;
            this.f327059e = interfaceC53426d3;
            this.f327060f = c7976x0;
            this.f327061g = function1;
            this.f327062h = oneKeyLoyaltyBannerInput;
            this.f327063i = interfaceC6925j;
            this.f327064j = z14;
            this.f327065k = function12;
            this.f327066l = z15;
            this.f327067m = z16;
            this.f327068n = z17;
            this.f327069o = c57401h;
            this.f327070p = function0;
            this.f327071q = function3;
            this.f327072r = uISPrimePageIdentity;
            this.f327073s = ak2Var;
            this.f327074t = c72193c;
        }

        /* renamed from: a */
        public final void m250069a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<PropertySearchQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            int i15;
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if ((i14 & 6) == 0) {
                interfaceC3048a2 = interfaceC3048a;
                i15 = i14 | (interfaceC3048a2.mo12268t(modifier) ? 4 : 2);
            } else {
                interfaceC3048a2 = interfaceC3048a;
                i15 = i14;
            }
            if ((i15 & 131) == 130 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-108978643, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PropertyListingViewContainer.<anonymous> (QueryComponents_PropertyListingViewContainer.kt:139)");
            }
            C79306v2.m249854d0(modifier, this.f327058d, this.f327059e, this.f327060f, this.f327061g, this.f327062h, this.f327063i, this.f327064j, this.f327065k, this.f327066l, this.f327067m, this.f327068n, this.f327069o, this.f327070p, this.f327071q, this.f327072r, this.f327073s, this.f327074t, interfaceC3048a, i15 & 14, UISPrimePageIdentity.f272094d << 15, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertySearchQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m250069a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x068c  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x06c7  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0724  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0837  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x0842  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x0844  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x0861  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x0889  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x08bf  */
    /* JADX WARN: Removed duplicated region for block: B:585:0x095d  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x0965  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x0992  */
    /* JADX WARN: Removed duplicated region for block: B:594:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m250067b(md0.ContextInput r47, @org.jetbrains.annotations.NotNull final md0.DestinationInput r48, ma.AbstractC46506w0<? extends java.util.List<md0.RoomInput>> r49, ma.AbstractC46506w0<md0.PropertyDateRangeInput> r50, ma.AbstractC46506w0<? extends md0.i33> r51, ma.AbstractC46506w0<md0.PropertySearchFiltersInput> r52, ma.AbstractC46506w0<md0.PropertyMarketingInfoInput> r53, ma.AbstractC46506w0<md0.ProductShoppingCriteriaInput> r54, ma.AbstractC46506w0<md0.PropertyShopOptionsInput> r55, ma.AbstractC46506w0<md0.PaginationInput> r56, ma.AbstractC46506w0<md0.ShoppingContextInput> r57, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r58, ma.AbstractC46506w0<java.lang.Boolean> r59, ma.AbstractC46506w0<java.lang.Boolean> r60, ma.AbstractC46506w0<java.lang.Boolean> r61, wz2.EnumC81214a r62, uz2.EnumC76865f r63, vz2.AbstractC78634e r64, boolean r65, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r66, java.lang.String r67, java.lang.String r68, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r69, @org.jetbrains.annotations.NotNull final cd2.C7976x0 r70, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r71, final kotlin.OneKeyLoyaltyBannerInput r72, final br2.InterfaceC6925j r73, final boolean r74, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r75, final boolean r76, final boolean r77, final boolean r78, @org.jetbrains.annotations.NotNull final oe2.C57401h r79, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r80, final kotlin.jvm.functions.Function3<? super ae2.C0709j1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r81, final s72.UISPrimePageIdentity r82, final md0.ak2 r83, final td2.C72193c r84, androidx.compose.runtime.InterfaceC3048a r85, final int r86, final int r87, final int r88, final int r89, final int r90, final int r91) {
        /*
            Method dump skipped, instructions count: 2510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79326y4.m250067b(md0.u40, md0.af0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, cd2.x0, kotlin.jvm.functions.Function1, tp1.w0, br2.j, boolean, kotlin.jvm.functions.Function1, boolean, boolean, boolean, oe2.h, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, s72.s, md0.ak2, td2.c, androidx.compose.runtime.a, int, int, int, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m250068c(ContextInput contextInput, DestinationInput destinationInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, AbstractC46506w0 abstractC46506w011, AbstractC46506w0 abstractC46506w012, AbstractC46506w0 abstractC46506w013, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, Modifier modifier, C7976x0 c7976x0, Function1 function1, OneKeyLoyaltyBannerInput oneKeyLoyaltyBannerInput, InterfaceC6925j interfaceC6925j, boolean z15, Function1 function12, boolean z16, boolean z17, boolean z18, C57401h c57401h, Function0 function0, Function3 function32, UISPrimePageIdentity uISPrimePageIdentity, ak2 ak2Var, C72193c c72193c, int i14, int i15, int i16, int i17, int i18, int i19, InterfaceC3048a interfaceC3048a, int i24) {
        m250067b(contextInput, destinationInput, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, abstractC46506w05, abstractC46506w06, abstractC46506w07, abstractC46506w08, abstractC46506w09, abstractC46506w010, abstractC46506w011, abstractC46506w012, abstractC46506w013, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, modifier, c7976x0, function1, oneKeyLoyaltyBannerInput, interfaceC6925j, z15, function12, z16, z17, z18, c57401h, function0, function32, uISPrimePageIdentity, ak2Var, c72193c, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), C53512x1.m167679a(i17), i18, i19);
        return Unit.f159932a;
    }
}
