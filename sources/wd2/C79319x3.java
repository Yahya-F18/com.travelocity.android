package wd2;

import android.content.res.Resources;
import androidx.compose.foundation.lazy.grid.C2099c;
import androidx.compose.foundation.lazy.grid.C2108g0;
import androidx.compose.foundation.lazy.grid.InterfaceC2100c0;
import androidx.compose.foundation.lazy.grid.InterfaceC2119o;
import androidx.compose.foundation.lazy.grid.InterfaceC2121q;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import cd2.AbstractC7918j1;
import cd2.AbstractC7937n1;
import cd2.C7976x0;
import cd2.InterfaceC7898f1;
import cd2.InterfaceC7928l1;
import cd2.LodgingCardData;
import cd2.PropertyResultsSummaryData;
import com.expedia.cars.utils.CarConstants;
import du3.C23268a;
import ge2.C29729c0;
import iz2.InterfaceC35840b;
import java.util.List;
import jo.DiscoveryClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.OneKeyLoyaltyBannerInput;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ShoppingSearchCriteriaInput;
import md0.vr0;
import md2.C52041b;
import md2.C52056j;
import p165d1.C21061g;
import p254fz.PropertyExploreDestinationQuery;
import p396l2.C42753b;
import p497oy.LodgingCard;
import p658v0.C76975c;
import pz2.InterfaceC61717d;
import rz2.C66903q;
import s72.UISPrimePageIdentity;
import tz2.AbstractC74583o;
import vr2.SponsoredContentAdData;
import w12.EnumC78671a;
import xv3.InterfaceC84103o0;

/* compiled from: PropertyListingCard.kt */
@Metadata(m122959d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÒ\u0001\u0010$\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u00182\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010!\u001a\u00020\u00182\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"H\u0001¢\u0006\u0004\b$\u0010%\u001a\u0086\u0002\u0010/\u001a\u0004\u0018\u00010\u00152\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u00032\u0006\u0010(\u001a\u00020'2!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u00182\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\u001a\b\u0002\u0010+\u001a\u0014\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00150)2\b\b\u0002\u0010,\u001a\u00020'2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-H\u0001¢\u0006\u0004\b/\u00100\u001a;\u00104\u001a\u00020\u00152\b\u00102\u001a\u0004\u0018\u0001012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150\u0010H\u0002¢\u0006\u0004\b4\u00105\u001a+\u00109\u001a\u0002012\u0006\u00106\u001a\u0002012\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b9\u0010:\u001a<\u0010=\u001a\u00020\u00152#\b\u0002\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u00102\u0006\u0010<\u001a\u00020;H\u0003¢\u0006\u0004\b=\u0010>¨\u0006?"}, m122960d2 = {"Lcd2/x0;", "srpViewModel", "", "Lcd2/n1;", "propertiesList", "", "impressionURLs", "regionId", "Lcd2/m1;", "propertyResultsSummary", "Lcd2/f1;", "sponsoredViewModel", "Lge2/c0;", "compareViewModel", "Lmd2/b;", "exploreViewModel", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", "Landroidx/compose/ui/Modifier;", "modifier", "", "isInstallmentPlanEnabled", "Lmd0/ge3;", "searchCriteriaInput", "isOneKeyActive", "Ltp1/w0;", "oneKeyInput", "Lcd2/l1;", "propertyRemovable", "isListSelected", "Ls72/s;", CarConstants.KEY_PAGE_IDENTITY, "I", "(Lcd2/x0;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcd2/m1;Lcd2/f1;Lge2/c0;Lmd2/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLmd0/ge3;ZLtp1/w0;Lcd2/l1;ZLs72/s;Landroidx/compose/runtime/a;III)V", "item", "", "idx", "Lkotlin/Function2;", "Ld1/g;", "onGlobalPosition", "targetIndex", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "t", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcd2/m1;Lcd2/f1;Lge2/c0;Lmd2/b;Lcd2/n1;ILkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLmd0/ge3;ZLtp1/w0;Lcd2/l1;Lkotlin/jvm/functions/Function2;ILs72/s;Lmd0/xx1;Landroidx/compose/runtime/a;III)Lkotlin/Unit;", "Lcd2/k;", "cardData", "cardInteraction", "Q", "(Lcd2/k;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "data", "Ltz2/o;", "experimentProvider", "P", "(Lcd2/k;Lmd0/xx1;Ltz2/o;)Lcd2/k;", "Lfz/a$e;", "exploreDestination", "M", "(Lkotlin/jvm/functions/Function1;Lfz/a$e;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wd2.x3 */
/* loaded from: classes19.dex */
public final class C79319x3 {

    /* compiled from: PropertyListingCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PropertyListingCardKt$ListingCard$2$1", m123675f = "PropertyListingCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: wd2.x3$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f326944d;

        /* renamed from: e */
        public final /* synthetic */ List<String> f326945e;

        /* renamed from: f */
        public final /* synthetic */ List<String> f326946f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326947g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<String> list, List<String> list2, Function1<? super AbstractC7918j1, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f326945e = list;
            this.f326946f = list2;
            this.f326947g = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f326945e, this.f326946f, this.f326947g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f326944d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<String> list = this.f326945e;
            List<String> list2 = this.f326946f;
            Function1<AbstractC7918j1, Unit> function1 = this.f326947g;
            for (String str : list) {
                if (!list2.contains(str)) {
                    list2.add(str);
                    function1.invoke(new AbstractC7918j1.r0(str));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyListingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.x3$b */
    public static final class b implements Function3<InterfaceC2119o, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC7937n1> f326948d;

        /* renamed from: e */
        public final /* synthetic */ List<String> f326949e;

        /* renamed from: f */
        public final /* synthetic */ String f326950f;

        /* renamed from: g */
        public final /* synthetic */ PropertyResultsSummaryData f326951g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC7898f1 f326952h;

        /* renamed from: i */
        public final /* synthetic */ C29729c0 f326953i;

        /* renamed from: j */
        public final /* synthetic */ C52041b f326954j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC7937n1 f326955k;

        /* renamed from: l */
        public final /* synthetic */ int f326956l;

        /* renamed from: m */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326957m;

        /* renamed from: n */
        public final /* synthetic */ Modifier f326958n;

        /* renamed from: o */
        public final /* synthetic */ boolean f326959o;

        /* renamed from: p */
        public final /* synthetic */ ShoppingSearchCriteriaInput f326960p;

        /* renamed from: q */
        public final /* synthetic */ boolean f326961q;

        /* renamed from: r */
        public final /* synthetic */ OneKeyLoyaltyBannerInput f326962r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC7928l1 f326963s;

        /* renamed from: t */
        public final /* synthetic */ UISPrimePageIdentity f326964t;

        /* renamed from: u */
        public final /* synthetic */ C7976x0 f326965u;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<AbstractC7937n1> list, List<String> list2, String str, PropertyResultsSummaryData propertyResultsSummaryData, InterfaceC7898f1 interfaceC7898f1, C29729c0 c29729c0, C52041b c52041b, AbstractC7937n1 abstractC7937n1, int i14, Function1<? super AbstractC7918j1, Unit> function1, Modifier modifier, boolean z14, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, boolean z15, OneKeyLoyaltyBannerInput oneKeyLoyaltyBannerInput, InterfaceC7928l1 interfaceC7928l1, UISPrimePageIdentity uISPrimePageIdentity, C7976x0 c7976x0) {
            this.f326948d = list;
            this.f326949e = list2;
            this.f326950f = str;
            this.f326951g = propertyResultsSummaryData;
            this.f326952h = interfaceC7898f1;
            this.f326953i = c29729c0;
            this.f326954j = c52041b;
            this.f326955k = abstractC7937n1;
            this.f326956l = i14;
            this.f326957m = function1;
            this.f326958n = modifier;
            this.f326959o = z14;
            this.f326960p = shoppingSearchCriteriaInput;
            this.f326961q = z15;
            this.f326962r = oneKeyLoyaltyBannerInput;
            this.f326963s = interfaceC7928l1;
            this.f326964t = uISPrimePageIdentity;
            this.f326965u = c7976x0;
        }

        /* renamed from: a */
        public final void m250064a(InterfaceC2119o item, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2031224289, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LodgingPropertyGridListing.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PropertyListingCard.kt:120)");
            }
            C79319x3.m250057t(this.f326948d, this.f326949e, this.f326950f, this.f326951g, this.f326952h, this.f326953i, this.f326954j, this.f326955k, this.f326956l, this.f326957m, this.f326958n, this.f326959o, this.f326960p, this.f326961q, this.f326962r, this.f326963s, null, 0, this.f326964t, this.f326965u.getCom.expedia.cars.utils.CarConstants.KEY_LINE_OF_BUSINESS java.lang.String(), interfaceC3048a, 0, UISPrimePageIdentity.f272094d << 24, 196608);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m250064a(interfaceC2119o, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyListingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.x3$c */
    public static final class c implements Function3<InterfaceC2119o, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC7937n1> f326966d;

        /* renamed from: e */
        public final /* synthetic */ List<String> f326967e;

        /* renamed from: f */
        public final /* synthetic */ String f326968f;

        /* renamed from: g */
        public final /* synthetic */ PropertyResultsSummaryData f326969g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC7898f1 f326970h;

        /* renamed from: i */
        public final /* synthetic */ C29729c0 f326971i;

        /* renamed from: j */
        public final /* synthetic */ C52041b f326972j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC7937n1 f326973k;

        /* renamed from: l */
        public final /* synthetic */ int f326974l;

        /* renamed from: m */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326975m;

        /* renamed from: n */
        public final /* synthetic */ Modifier f326976n;

        /* renamed from: o */
        public final /* synthetic */ boolean f326977o;

        /* renamed from: p */
        public final /* synthetic */ ShoppingSearchCriteriaInput f326978p;

        /* renamed from: q */
        public final /* synthetic */ boolean f326979q;

        /* renamed from: r */
        public final /* synthetic */ OneKeyLoyaltyBannerInput f326980r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC7928l1 f326981s;

        /* renamed from: t */
        public final /* synthetic */ UISPrimePageIdentity f326982t;

        /* renamed from: u */
        public final /* synthetic */ C7976x0 f326983u;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<AbstractC7937n1> list, List<String> list2, String str, PropertyResultsSummaryData propertyResultsSummaryData, InterfaceC7898f1 interfaceC7898f1, C29729c0 c29729c0, C52041b c52041b, AbstractC7937n1 abstractC7937n1, int i14, Function1<? super AbstractC7918j1, Unit> function1, Modifier modifier, boolean z14, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, boolean z15, OneKeyLoyaltyBannerInput oneKeyLoyaltyBannerInput, InterfaceC7928l1 interfaceC7928l1, UISPrimePageIdentity uISPrimePageIdentity, C7976x0 c7976x0) {
            this.f326966d = list;
            this.f326967e = list2;
            this.f326968f = str;
            this.f326969g = propertyResultsSummaryData;
            this.f326970h = interfaceC7898f1;
            this.f326971i = c29729c0;
            this.f326972j = c52041b;
            this.f326973k = abstractC7937n1;
            this.f326974l = i14;
            this.f326975m = function1;
            this.f326976n = modifier;
            this.f326977o = z14;
            this.f326978p = shoppingSearchCriteriaInput;
            this.f326979q = z15;
            this.f326980r = oneKeyLoyaltyBannerInput;
            this.f326981s = interfaceC7928l1;
            this.f326982t = uISPrimePageIdentity;
            this.f326983u = c7976x0;
        }

        /* renamed from: a */
        public final void m250065a(InterfaceC2119o item, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(858921000, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LodgingPropertyGridListing.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PropertyListingCard.kt:133)");
            }
            C79319x3.m250057t(this.f326966d, this.f326967e, this.f326968f, this.f326969g, this.f326970h, this.f326971i, this.f326972j, this.f326973k, this.f326974l, this.f326975m, this.f326976n, this.f326977o, this.f326978p, this.f326979q, this.f326980r, this.f326981s, null, 0, this.f326982t, this.f326983u.getCom.expedia.cars.utils.CarConstants.KEY_LINE_OF_BUSINESS java.lang.String(), interfaceC3048a, 0, UISPrimePageIdentity.f272094d << 24, 196608);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m250065a(interfaceC2119o, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m250021A(Function1 function1, String str, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        function1.invoke(new AbstractC7918j1.p(new SponsoredContentAdData(null, str, url, null, null, null, null, 121, null)));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m250022B(Function1 function1, AbstractC7918j1 propertyListInteraction) {
        Intrinsics.checkNotNullParameter(propertyListInteraction, "propertyListInteraction");
        function1.invoke(propertyListInteraction);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final InterfaceC3324l0 m250023C(float f14, InterfaceC3327m0 layout, InterfaceC3318j0 measurable, C42753b c42753b) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        final AbstractC3298c1 abstractC3298c1Mo14089Y0 = measurable.mo14089Y0(C42753b.m134719d(c42753b.getValue(), 0, C42753b.m134727l(c42753b.getValue()) + layout.mo6757S0(f14), 0, 0, 13, null));
        return InterfaceC3327m0.m14130T0(layout, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new Function1() { // from class: wd2.k3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C79319x3.m250024D(abstractC3298c1Mo14089Y0, (AbstractC3298c1.a) obj);
            }
        }, 4, null);
    }

    /* renamed from: D */
    public static final Unit m250024D(AbstractC3298c1 abstractC3298c1, AbstractC3298c1.a layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        AbstractC3298c1.a.m14004i(layout, abstractC3298c1, 0, 0, 0.0f, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m250025E(Function1 function1, AbstractC7318s discoveryInteraction) {
        Intrinsics.checkNotNullParameter(discoveryInteraction, "discoveryInteraction");
        if (discoveryInteraction instanceof AbstractC7318s.j) {
            function1.invoke(new AbstractC7918j1.c(((AbstractC7318s.j) discoveryInteraction).getData()));
        }
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m250026F(Function1 function1, InterfaceC7898f1 interfaceC7898f1, AbstractC7318s discoveryInteraction) {
        Intrinsics.checkNotNullParameter(discoveryInteraction, "discoveryInteraction");
        AbstractC7918j1.w0 w0Var = null;
        if (discoveryInteraction instanceof AbstractC7318s.p) {
            DiscoveryClientSideAnalytics data = ((AbstractC7318s.p) discoveryInteraction).getData();
            if (data != null) {
                String referrerId = data.getReferrerId();
                String linkName = data.getLinkName();
                vr0 eventType = data.getEventType();
                String rawValue = eventType != null ? eventType.getRawValue() : null;
                interfaceC7898f1.mo32442f2(referrerId, linkName, rawValue != null ? rawValue : "");
                w0Var = new AbstractC7918j1.w0(data);
            }
            if (w0Var != null) {
                function1.invoke(w0Var);
            }
        } else if (discoveryInteraction instanceof AbstractC7318s.j) {
            function1.invoke(new AbstractC7918j1.u0(((AbstractC7318s.j) discoveryInteraction).getData()));
        } else if (discoveryInteraction instanceof AbstractC7318s.k) {
            List<String> listM111748e = ((AbstractC7318s.k) discoveryInteraction).getData().m111748e();
            if (listM111748e == null) {
                listM111748e = C41063f.m123527n();
            }
            for (String str : listM111748e) {
                if (!interfaceC7898f1.mo32437H().contains(str)) {
                    interfaceC7898f1.mo32437H().add(str);
                    function1.invoke(new AbstractC7918j1.r0(str));
                }
            }
        } else if (discoveryInteraction instanceof AbstractC7318s.l) {
            AbstractC7318s.l lVar = (AbstractC7318s.l) discoveryInteraction;
            List<String> listM111748e2 = lVar.getData().m111748e();
            if (listM111748e2 == null) {
                listM111748e2 = C41063f.m123527n();
            }
            List<String> list = listM111748e2;
            if (!list.isEmpty() && !interfaceC7898f1.mo32437H().containsAll(list)) {
                DiscoveryClientSideAnalytics data2 = lVar.getData();
                String referrerId2 = data2.getReferrerId();
                String linkName2 = data2.getLinkName();
                vr0 eventType2 = data2.getEventType();
                String rawValue2 = eventType2 != null ? eventType2.getRawValue() : null;
                interfaceC7898f1.mo32442f2(referrerId2, linkName2, rawValue2 != null ? rawValue2 : "");
                function1.invoke(new AbstractC7918j1.v0(lVar.getData()));
                interfaceC7898f1.mo32437H().addAll(list);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m250027G(InterfaceC35840b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m250028H(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:302:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013f  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m250029I(@org.jetbrains.annotations.NotNull final cd2.C7976x0 r39, @org.jetbrains.annotations.NotNull final java.util.List<cd2.AbstractC7937n1> r40, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r41, final java.lang.String r42, final cd2.PropertyResultsSummaryData r43, @org.jetbrains.annotations.NotNull final cd2.InterfaceC7898f1 r44, @org.jetbrains.annotations.NotNull final ge2.C29729c0 r45, @org.jetbrains.annotations.NotNull final md2.C52041b r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r47, androidx.compose.p019ui.Modifier r48, final boolean r49, final md0.ShoppingSearchCriteriaInput r50, boolean r51, final kotlin.OneKeyLoyaltyBannerInput r52, cd2.InterfaceC7928l1 r53, final boolean r54, s72.UISPrimePageIdentity r55, androidx.compose.runtime.InterfaceC3048a r56, final int r57, final int r58, final int r59) {
        /*
            Method dump skipped, instructions count: 1191
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79319x3.m250029I(cd2.x0, java.util.List, java.util.List, java.lang.String, cd2.m1, cd2.f1, ge2.c0, md2.b, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, md0.ge3, boolean, tp1.w0, cd2.l1, boolean, s72.s, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: J */
    public static final Unit m250030J(List list, C7976x0 c7976x0, Function1 function1, List list2, String str, PropertyResultsSummaryData propertyResultsSummaryData, InterfaceC7898f1 interfaceC7898f1, C29729c0 c29729c0, C52041b c52041b, Modifier modifier, boolean z14, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, boolean z15, OneKeyLoyaltyBannerInput oneKeyLoyaltyBannerInput, InterfaceC7928l1 interfaceC7928l1, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC2100c0 interfaceC2100c0) {
        InterfaceC2100c0 LazyVerticalGrid = interfaceC2100c0;
        Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            AbstractC7937n1 abstractC7937n1 = (AbstractC7937n1) obj;
            if (abstractC7937n1 instanceof AbstractC7937n1.a) {
                InterfaceC2100c0.m7824c(LazyVerticalGrid, null, null, null, C76975c.m241306c(-2031224289, true, new b(list, list2, str, propertyResultsSummaryData, interfaceC7898f1, c29729c0, c52041b, abstractC7937n1, i14, function1, modifier, z14, shoppingSearchCriteriaInput, z15, oneKeyLoyaltyBannerInput, interfaceC7928l1, uISPrimePageIdentity, c7976x0)), 7, null);
            } else {
                InterfaceC2100c0.m7824c(interfaceC2100c0, null, new Function1() { // from class: wd2.n3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C79319x3.m250031K((InterfaceC2121q) obj2);
                    }
                }, null, C76975c.m241306c(858921000, true, new c(list, list2, str, propertyResultsSummaryData, interfaceC7898f1, c29729c0, c52041b, abstractC7937n1, i14, function1, modifier, z14, shoppingSearchCriteriaInput, z15, oneKeyLoyaltyBannerInput, interfaceC7928l1, uISPrimePageIdentity, c7976x0)), 5, null);
            }
            if (i14 > c7976x0.getLastVisibleItem()) {
                c7976x0.m32815E4(i14);
            }
            C7976x0.m32802i5(c7976x0, i14, c7976x0.getCom.expedia.cars.utils.CarConstants.KEY_LINE_OF_BUSINESS java.lang.String(), null, function1, 4, null);
            LazyVerticalGrid = interfaceC2100c0;
            i14 = i15;
        }
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final C2099c m250031K(InterfaceC2121q item) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        return C2099c.m7817a(C2108g0.m7849a(item.mo7866a()));
    }

    /* renamed from: L */
    public static final Unit m250032L(C7976x0 c7976x0, List list, List list2, String str, PropertyResultsSummaryData propertyResultsSummaryData, InterfaceC7898f1 interfaceC7898f1, C29729c0 c29729c0, C52041b c52041b, Function1 function1, Modifier modifier, boolean z14, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, boolean z15, OneKeyLoyaltyBannerInput oneKeyLoyaltyBannerInput, InterfaceC7928l1 interfaceC7928l1, boolean z16, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m250029I(c7976x0, list, list2, str, propertyResultsSummaryData, interfaceC7898f1, c29729c0, c52041b, function1, modifier, z14, shoppingSearchCriteriaInput, z15, oneKeyLoyaltyBannerInput, interfaceC7928l1, z16, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m250033M(final Function1<? super AbstractC7918j1, Unit> function1, PropertyExploreDestinationQuery.ExploreDestination exploreDestination, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final PropertyExploreDestinationQuery.ExploreDestination exploreDestination2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(681313790);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(function1) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(exploreDestination) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            exploreDestination2 = exploreDestination;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-628601970);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: wd2.l3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C79319x3.m250034N((AbstractC7918j1) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super AbstractC7918j1, Unit> function12 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(681313790, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PropertyExploreCard (PropertyListingCard.kt:582)");
            }
            AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            interfaceC3048aMo12172C.mo12271u(-628595930);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322561r.getId());
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i18 = ((i16 >> 3) & 14) | ((i16 << 3) & 112);
            exploreDestination2 = exploreDestination;
            C52056j.m163757e(exploreDestination2, function12, (InterfaceC61717d) objMo12199O2, interfaceC3048aMo12172C, i18, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function1 = function12;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wd2.m3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79319x3.m250035O(function1, exploreDestination2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m250034N(AbstractC7918j1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m250035O(Function1 function1, PropertyExploreDestinationQuery.ExploreDestination exploreDestination, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m250033M(function1, exploreDestination, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final cd2.LodgingCardData m250036P(cd2.LodgingCardData r41, md0.xx1 r42, tz2.AbstractC74583o r43) {
        /*
            r0 = r43
            if (r0 == 0) goto L20
            w12.a r1 = w12.EnumC78671a.f322592x3
            java.lang.String r1 = r1.getId()
            pz2.d r0 = r0.resolveExperiment(r1)
            if (r0 == 0) goto L20
            boolean r0 = r0.isVariant1()
            r1 = 1
            if (r0 != r1) goto L20
            md0.xx1 r0 = md0.xx1.f206404h
            r2 = r42
            if (r2 != r0) goto L20
        L1d:
            r22 = r1
            goto L22
        L20:
            r1 = 0
            goto L1d
        L22:
            fe2.a r0 = r41.getPriceSectionData()
            r1 = 0
            if (r0 == 0) goto L60
            fe2.a r2 = r41.getPriceSectionData()
            com.eg.shareduicomponents.pricesummary.c r2 = r2.getPriceSummary()
            if (r2 == 0) goto L55
            r23 = 524287(0x7ffff, float:7.34683E-40)
            r24 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            com.eg.shareduicomponents.pricesummary.c r1 = com.p063eg.shareduicomponents.pricesummary.PriceSummaryData.m36759c(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
        L55:
            r3 = r1
            r5 = 11
            r6 = 0
            r1 = 0
            r2 = 0
            r4 = 0
            fe2.a r1 = fe2.LodgingPriceSectionData.m80302b(r0, r1, r2, r3, r4, r5, r6)
        L60:
            r13 = r1
            r39 = 7
            r40 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = -1025(0xfffffffffffffbff, float:NaN)
            r2 = r41
            cd2.k r0 = cd2.LodgingCardData.m32534c(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79319x3.m250036P(cd2.k, md0.xx1, tz2.o):cd2.k");
    }

    /* renamed from: Q */
    public static final void m250037Q(LodgingCardData lodgingCardData, List<String> list, Function1<? super AbstractC7918j1, Unit> function1) {
        LodgingCard.ImpressionAnalytics impressionAnalytics;
        String url;
        if (lodgingCardData == null || (impressionAnalytics = lodgingCardData.getImpressionAnalytics()) == null || (url = impressionAnalytics.getUrl()) == null || list.contains(url)) {
            return;
        }
        list.add(url);
        function1.invoke(new AbstractC7918j1.r0(url));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x08a5  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x092b  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x09db  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0a16  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0a18  */
    @kotlin.Deprecated
    @android.annotation.SuppressLint({"UnrememberedMutableState"})
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit m250057t(@org.jetbrains.annotations.NotNull java.util.List<cd2.AbstractC7937n1> r31, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r32, java.lang.String r33, cd2.PropertyResultsSummaryData r34, @org.jetbrains.annotations.NotNull final cd2.InterfaceC7898f1 r35, @org.jetbrains.annotations.NotNull ge2.C29729c0 r36, @org.jetbrains.annotations.NotNull md2.C52041b r37, @org.jetbrains.annotations.NotNull cd2.AbstractC7937n1 r38, int r39, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r40, androidx.compose.p019ui.Modifier r41, boolean r42, md0.ShoppingSearchCriteriaInput r43, boolean r44, kotlin.OneKeyLoyaltyBannerInput r45, cd2.InterfaceC7928l1 r46, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r47, int r48, s72.UISPrimePageIdentity r49, md0.xx1 r50, androidx.compose.runtime.InterfaceC3048a r51, int r52, int r53, int r54) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79319x3.m250057t(java.util.List, java.util.List, java.lang.String, cd2.m1, cd2.f1, ge2.c0, md2.b, cd2.n1, int, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, md0.ge3, boolean, tp1.w0, cd2.l1, kotlin.jvm.functions.Function2, int, s72.s, md0.xx1, androidx.compose.runtime.a, int, int, int):kotlin.Unit");
    }

    /* renamed from: u */
    public static final Unit m250058u(Function1 function1, LodgingCardData lodgingCardData, AbstractC7918j1 wrappedInteraction) {
        Intrinsics.checkNotNullParameter(wrappedInteraction, "wrappedInteraction");
        if (wrappedInteraction instanceof AbstractC7918j1.l0) {
            function1.invoke(new AbstractC7918j1.m0(lodgingCardData));
        }
        function1.invoke(wrappedInteraction);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m250059v(LodgingCardData lodgingCardData, List list, Function1 function1) {
        m250037Q(lodgingCardData, list, function1);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m250060w(Function1 function1, AbstractC7918j1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m250061x(Function1 function1, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        function1.invoke(new AbstractC7918j1.p(new SponsoredContentAdData(null, null, url, null, null, null, null, 123, null)));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m250062y(Function1 function1, AbstractC7918j1 propertyListInteraction) {
        Intrinsics.checkNotNullParameter(propertyListInteraction, "propertyListInteraction");
        function1.invoke(propertyListInteraction);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m250063z(Function1 function1, AbstractC7918j1 propertyListInteraction) {
        Intrinsics.checkNotNullParameter(propertyListInteraction, "propertyListInteraction");
        function1.invoke(propertyListInteraction);
        return Unit.f159932a;
    }
}
