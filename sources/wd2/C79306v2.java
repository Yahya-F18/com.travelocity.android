package wd2;

import ae2.C0709j1;
import ae2.C0712k1;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import bf2.C6458f;
import bq1.C6871q;
import bq1.EnumC6872r;
import bq1.FooterLoaderData;
import br2.InterfaceC6925j;
import cd2.AbstractC7893e1;
import cd2.AbstractC7918j1;
import cd2.AbstractC7937n1;
import cd2.C7876b;
import cd2.C7888d1;
import cd2.C7923k1;
import cd2.C7976x0;
import cd2.InterfaceC7898f1;
import cd2.InterfaceC7947q;
import cd2.LodgingPaginationData;
import cd2.PropertyResultsSummaryData;
import cd2.SponsoredContentLodgingData;
import cd2.WelcomeMessageData;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.utils.CarConstants;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.lodging.C9324R;
import dd2.C21628b;
import du3.C23268a;
import fc2.C26979a;
import gc2.C29339e;
import ge2.C29729c0;
import gs2.C30629i;
import hc2.C31830h;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import jc2.C36490a;
import ju3.C38171b;
import kb3.EnumC39133a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76886c;
import kotlin.C76914j;
import kotlin.C76969y1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.OneKeyLoyaltyBannerInput;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import le2.C43724m;
import m93.C46459b;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DestinationInput;
import md0.PrimaryProductShoppingCriteriaInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.ProductShoppingCriteriaInput;
import md0.ak2;
import md0.um0;
import md0.xx1;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import md3.EnumC52076d;
import mz0.Event;
import mz0.Experience;
import mz0.FeeInclusiveBannerPresented;
import oe2.C57401h;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p307i2.C33519j;
import p325iv.PropertySearchQuery;
import p396l2.C42759h;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p519pv.LodgingEgdsStandardMessagingCard;
import p607t1.C71330i;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77022g;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import p760y0.SnapshotStateList;
import pq1.C60875j;
import pz2.InterfaceC61717d;
import ql2.C62638s;
import rz2.C66903q;
import s72.C68042r;
import s72.UISPrimePageIdentity;
import td2.BannerState;
import td2.C72193c;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ua2.AbstractC75353l;
import ua2.C75351j;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import vq1.C78233p;
import w12.EnumC78671a;
import wd2.C79306v2;
import xd2.C82474f;
import xe2.C82614l;
import xe2.C82639x0;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import zb2.PricingCoachMarkTnlFields;
import ze2.C87175r;
import zz2.C89027h;

/* compiled from: LodgingPropertyListingViewContainer.kt */
@Metadata(m122959d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0080\u0002\u0010'\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\t\u001a\u00020\b2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000f0\n2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00142\b\b\u0002\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001d2\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%H\u0001¢\u0006\u0004\b'\u0010(\u001a'\u0010-\u001a\u00020\u00142\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)2\u0006\u0010,\u001a\u00020\u0014H\u0002¢\u0006\u0004\b-\u0010.\u001a\u001d\u00101\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u0010,\u001a\u00020\u0014H\u0002¢\u0006\u0004\b1\u00102\u001a\u0019\u00103\u001a\u0002002\b\u0010$\u001a\u0004\u0018\u00010#H\u0003¢\u0006\u0004\b3\u00104\u001ab\u0010:\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\u00142\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u0014082!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\n2\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b:\u0010;\u001a\u001f\u0010=\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020<H\u0003¢\u0006\u0004\b=\u0010>\u001a'\u0010C\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020<2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020\u0014H\u0003¢\u0006\u0004\bC\u0010D\u001aB\u0010E\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020<2\u0006\u0010\t\u001a\u00020\b2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\nH\u0003¢\u0006\u0004\bE\u0010F\u001a\u0019\u0010H\u001a\u00020\u000f2\b\u0010G\u001a\u0004\u0018\u000100H\u0001¢\u0006\u0004\bH\u0010I\u001a\u0017\u0010K\u001a\u00020\u000f2\u0006\u0010J\u001a\u000200H\u0001¢\u0006\u0004\bK\u0010I\u001aT\u0010O\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010M\u001a\b\u0012\u0004\u0012\u00020L0)2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\n2\b\b\u0002\u0010N\u001a\u00020\u0014H\u0001¢\u0006\u0004\bO\u0010P\u001a\u001f\u0010T\u001a\u00020\u000f2\u0006\u0010R\u001a\u00020Q2\u0006\u0010S\u001a\u000200H\u0003¢\u0006\u0004\bT\u0010U\u001a)\u0010W\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010R\u001a\u0002002\u0006\u0010V\u001a\u00020\u0014H\u0007¢\u0006\u0004\bW\u0010X\u001a\u000f\u0010Z\u001a\u00020YH\u0000¢\u0006\u0004\bZ\u0010[¨\u0006k²\u0006\u000e\u0010\\\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010]\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010_\u001a\u0004\u0018\u00010^8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010`\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010a\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010b\u001a\u0004\u0018\u00010^8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010c\u001a\u00020^8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010d\u001a\u0004\u0018\u00010^8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010e\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u0018\u0010g\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010h\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010i\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010j\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/u40;", "context", "Ln0/d3;", "Luz2/d;", "Liv/b$f;", "state", "Lcd2/x0;", "srpViewModel", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", "Ltp1/w0;", "oneKeyInput", "Lbr2/j;", "sortAndFilterFooterProvider", "", "isInstallmentPlanEnabled", "", "lastVisibleValue", "isOneKeyActive", "isPagination", "fromPackages", "Loe2/h;", "quickPreviewViewModel", "Lkotlin/Function0;", "finishPackageFirstLoad", "Lae2/j1;", "propertyQuickFilterBar", "Ls72/s;", CarConstants.KEY_PAGE_IDENTITY, "Lmd0/ak2;", "packageType", "Ltd2/c;", "splitViewSlimBanner", "d0", "(Landroidx/compose/ui/Modifier;Lmd0/u40;Ln0/d3;Lcd2/x0;Lkotlin/jvm/functions/Function1;Ltp1/w0;Lbr2/j;ZLkotlin/jvm/functions/Function1;ZZZLoe2/h;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Ls72/s;Lmd0/ak2;Ltd2/c;Landroidx/compose/runtime/a;III)V", "", "Liv/b$f0;", "propertySearchListings", "shouldForceConditionalBannersToServerDriven", "K1", "(Ljava/util/List;Z)Z", "", "", "I1", "(Z)Ljava/util/Set;", "J1", "(Lmd0/ak2;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "Lcd2/m1;", "summaryData", "shouldShowGridView", "Ln0/i1;", "isListSelected", "Y", "(Landroidx/compose/ui/Modifier;Lcd2/m1;ZLn0/i1;Lkotlin/jvm/functions/Function1;Lcd2/x0;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/lazy/LazyListState;", "b1", "(Lcd2/x0;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/runtime/a;I)V", "listState", "Lge2/c0;", "compareViewModel", "isSrpLoading", "l1", "(Landroidx/compose/foundation/lazy/LazyListState;Lge2/c0;ZLandroidx/compose/runtime/a;I)V", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "(Landroidx/compose/foundation/lazy/LazyListState;Lcd2/x0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "header", "O", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", TextNodeElement.JSON_PROPERTY_TEXT, "n1", "Lcd2/e1;", "headerMessages", "isClickable", "Q", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "Lcd2/e1$a;", GrowthMobileProviderImpl.MESSAGE, "lastPlainTextMessage", "a0", "(Lcd2/e1$a;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "visible", "h1", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZLandroidx/compose/runtime/a;II)V", "Lmz0/c;", "H1", "()Lmz0/c;", "stickyHeaderHeight", "isConditionalBannerEnabled", "", "priceAbsolutePosition", "priceHeight", "coachMarkHeight", "secondCardAbsolutePosition", "secondCardHeight", "priceToSecondCardGap", "coachMarkDismissed", "Lkotlin/Pair;", "stickyHeaderElevationState", "showDialog", "showExitFadeTransition", "webViewClosed", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wd2.v2 */
/* loaded from: classes19.dex */
public final class C79306v2 {

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LodgingPropertyListingViewContainerKt$HeaderMessagesView$1$1", m123675f = "LodgingPropertyListingViewContainer.kt", m123676l = {1293}, m123677m = "invokeSuspend")
    /* renamed from: wd2.v2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f326780d;

        /* renamed from: e */
        public final /* synthetic */ C3143y f326781e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f326782f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3143y c3143y, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f326781e = c3143y;
            this.f326782f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f326781e, this.f326782f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f326780d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (C79306v2.m249826R(this.f326782f)) {
                    this.f326780d = 1;
                    if (C84143y0.m264760b(100L, this) == objM68194g) {
                        return objM68194g;
                    }
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f326781e.m13095g();
            C79306v2.m249828S(this.f326782f, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.v2$b */
    public static final class b implements Function1<C21628b, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C62638s f326783d;

        public b(C62638s c62638s) {
            this.f326783d = c62638s;
        }

        /* renamed from: a */
        public final void m249922a(C21628b signal) {
            Intrinsics.checkNotNullParameter(signal, "signal");
            this.f326783d.m194942a(signal.getActionId());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21628b c21628b) {
            m249922a(c21628b);
            return Unit.f159932a;
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: wd2.v2$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f326784d;

        /* renamed from: e */
        public /* synthetic */ Object f326785e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f326786f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f326787g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f326788h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f326789i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f326786f = interfaceC77835d;
            this.f326787g = coroutineContext;
            this.f326788h = function1;
            this.f326789i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f326786f, this.f326787g, this.f326788h, this.f326789i, continuation);
            cVar.f326785e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f326784d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f326785e;
            this.f326786f.subscribe(Reflection.m123839c(C21628b.class), interfaceC84103o0, this.f326787g, this.f326788h, this.f326789i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LodgingPropertyListingViewContainerKt$PropertyListingViewContainer$2$1", m123675f = "LodgingPropertyListingViewContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: wd2.v2$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f326790d;

        /* renamed from: e */
        public final /* synthetic */ C87175r f326791e;

        /* renamed from: f */
        public final /* synthetic */ C7976x0 f326792f;

        /* renamed from: g */
        public final /* synthetic */ boolean f326793g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C87175r c87175r, C7976x0 c7976x0, boolean z14, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f326791e = c87175r;
            this.f326792f = c7976x0;
            this.f326793g = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f326791e, this.f326792f, this.f326793g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f326790d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f326791e.setLoading(this.f326792f.m32818G3() && !this.f326793g);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LodgingPropertyListingViewContainerKt$PropertyListingViewContainer$3$1", m123675f = "LodgingPropertyListingViewContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: wd2.v2$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f326794d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<PropertySearchQuery.Data>> f326795e;

        /* renamed from: f */
        public final /* synthetic */ C7976x0 f326796f;

        /* renamed from: g */
        public final /* synthetic */ boolean f326797g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326798h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(InterfaceC53426d3<? extends AbstractC76863d<PropertySearchQuery.Data>> interfaceC53426d3, C7976x0 c7976x0, boolean z14, Function1<? super AbstractC7918j1, Unit> function1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f326795e = interfaceC53426d3;
            this.f326796f = c7976x0;
            this.f326797g = z14;
            this.f326798h = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f326795e, this.f326796f, this.f326797g, this.f326798h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PropertySearchQuery.PropertySearch propertySearch;
            C23268a.m68194g();
            if (this.f326794d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f326795e.getValue() instanceof AbstractC76863d.Success) {
                String strM32862c4 = this.f326796f.m32862c4(this.f326795e.getValue().mo240753b());
                PropertySearchQuery.Data dataMo240752a = this.f326795e.getValue().mo240752a();
                if (dataMo240752a != null && (propertySearch = dataMo240752a.getPropertySearch()) != null) {
                    this.f326798h.invoke(new AbstractC7918j1.c0(propertySearch, strM32862c4));
                }
            }
            this.f326796f.m32868f4(this.f326795e.getValue(), this.f326797g);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.v2$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C7976x0 f326799d;

        public f(C7976x0 c7976x0) {
            this.f326799d = c7976x0;
        }

        /* renamed from: a */
        public final void m249923a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(52710745, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PropertyListingViewContainer.<anonymous>.<anonymous> (LodgingPropertyListingViewContainer.kt:460)");
            }
            C82474f.m260496f(this.f326799d.getLoadingMessage(), this.f326799d.m32895s4() || this.f326799d.getCom.expedia.cars.utils.CarConstants.KEY_LINE_OF_BUSINESS java.lang.String() != xx1.f206408l, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m249923a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wd2.v2$g */
    public static final class g implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f326800d;

        /* renamed from: e */
        public final /* synthetic */ long f326801e;

        /* renamed from: f */
        public final /* synthetic */ PropertyResultsSummaryData f326802f;

        /* renamed from: g */
        public final /* synthetic */ boolean f326803g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f326804h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326805i;

        /* renamed from: j */
        public final /* synthetic */ C7976x0 f326806j;

        /* JADX WARN: Multi-variable type inference failed */
        public g(boolean z14, long j14, PropertyResultsSummaryData propertyResultsSummaryData, boolean z15, InterfaceC53449i1<Boolean> interfaceC53449i1, Function1<? super AbstractC7918j1, Unit> function1, C7976x0 c7976x0) {
            this.f326800d = z14;
            this.f326801e = j14;
            this.f326802f = propertyResultsSummaryData;
            this.f326803g = z15;
            this.f326804h = interfaceC53449i1;
            this.f326805i = function1;
            this.f326806j = c7976x0;
        }

        /* renamed from: a */
        public final void m249924a(InterfaceC2082c stickyHeader, InterfaceC3048a interfaceC3048a, int i14) {
            float fM48461s5;
            Intrinsics.checkNotNullParameter(stickyHeader, "$this$stickyHeader");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1271349063, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PropertyListingViewContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LodgingPropertyListingViewContainer.kt:533)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(C3519q2.m15206a(C7888d1.m32387w(C2043r1.m7573h(companion, 0.0f, 1, null), this.f326800d, interfaceC3048a, 6), "StickyPropertiesCounter"), this.f326801e, null, 2, null);
            boolean z14 = this.f326800d;
            PropertyResultsSummaryData propertyResultsSummaryData = this.f326802f;
            boolean z15 = this.f326803g;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f326804h;
            Function1<AbstractC7918j1, Unit> function1 = this.f326805i;
            C7976x0 c7976x0 = this.f326806j;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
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
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2049t1.m7612a(C3519q2.m15206a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048a, i15)), "StickyPropertiesCounterTopSpacer"), interfaceC3048a, 0);
            if (z14) {
                interfaceC3048a.mo12271u(-2132846145);
                fM48461s5 = C7888d1.m32375k(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-2132843374);
                fM48461s5 = c18518c.m48461s5(interfaceC3048a, i15);
                interfaceC3048a.mo12262r();
            }
            C79306v2.m249840Y(C1998d1.m7350m(companion, fM48461s5, 0.0f, 2, null), propertyResultsSummaryData, z15, interfaceC53449i1, function1, c7976x0, interfaceC3048a, 3072, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048a, i15)), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m249924a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wd2.v2$h */
    public static final class h implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f326807d;

        /* renamed from: e */
        public final /* synthetic */ boolean f326808e;

        /* renamed from: f */
        public final /* synthetic */ boolean f326809f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f326810g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53434f1 f326811h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53426d3<Pair<Boolean, Boolean>> f326812i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74589u f326813j;

        /* renamed from: k */
        public final /* synthetic */ C7976x0 f326814k;

        /* renamed from: l */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326815l;

        /* renamed from: m */
        public final /* synthetic */ Function3<C0709j1, InterfaceC3048a, Integer, Unit> f326816m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC6925j f326817n;

        /* compiled from: LodgingPropertyListingViewContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: wd2.v2$h$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC74589u f326818d;

            /* renamed from: e */
            public final /* synthetic */ boolean f326819e;

            /* renamed from: f */
            public final /* synthetic */ C7976x0 f326820f;

            /* renamed from: g */
            public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326821g;

            /* renamed from: h */
            public final /* synthetic */ Function3<C0709j1, InterfaceC3048a, Integer, Unit> f326822h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC6925j f326823i;

            /* compiled from: LodgingPropertyListingViewContainer.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LodgingPropertyListingViewContainerKt$PropertyListingViewContainer$5$4$2$2$2$2$1$1", m123675f = "LodgingPropertyListingViewContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: wd2.v2$h$a$a, reason: collision with other inner class name */
            public static final class C90286a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f326824d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC74589u f326825e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90286a(InterfaceC74589u interfaceC74589u, Continuation<? super C90286a> continuation) {
                    super(2, continuation);
                    this.f326825e = interfaceC74589u;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C90286a(this.f326825e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.f326824d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    C89027h.m279703j(this.f326825e, "QuickAccessFilterSplunkEvent", C41076s.m123584f(TuplesKt.m122991a("QuickAccessFilterBar", "Inside Lazy Column")));
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C90286a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC74589u interfaceC74589u, boolean z14, C7976x0 c7976x0, Function1<? super AbstractC7918j1, Unit> function1, Function3<? super C0709j1, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC6925j interfaceC6925j) {
                this.f326818d = interfaceC74589u;
                this.f326819e = z14;
                this.f326820f = c7976x0;
                this.f326821g = function1;
                this.f326822h = function3;
                this.f326823i = interfaceC6925j;
            }

            /* renamed from: a */
            public final void m249928a(InterfaceC3048a interfaceC3048a, int i14) {
                DestinationInput destination;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-119731006, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PropertyListingViewContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LodgingPropertyListingViewContainer.kt:585)");
                }
                InterfaceC61717d interfaceC61717dResolveExperiment = ((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperiment(EnumC78671a.f322371C.getId());
                interfaceC3048a.mo12271u(-2120365319);
                if (interfaceC61717dResolveExperiment.isVariant1()) {
                    Unit unit = Unit.f159932a;
                    interfaceC3048a.mo12271u(-2120362350);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f326818d);
                    InterfaceC74589u interfaceC74589u = this.f326818d;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new C90286a(interfaceC74589u, null);
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a, 6);
                }
                interfaceC3048a.mo12262r();
                boolean z14 = this.f326819e;
                C7976x0 c7976x0 = this.f326820f;
                Function1<AbstractC7918j1, Unit> function1 = this.f326821g;
                Function3<C0709j1, InterfaceC3048a, Integer, Unit> function3 = this.f326822h;
                InterfaceC6925j interfaceC6925j = this.f326823i;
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
                if (z14) {
                    interfaceC3048a.mo12271u(-1690541042);
                    PrimaryPropertyCriteriaInput primaryPropertyCriteriaInputM32832N3 = c7976x0.m32832N3();
                    C6458f.m28045b(null, (primaryPropertyCriteriaInputM32832N3 == null || (destination = primaryPropertyCriteriaInputM32832N3.getDestination()) == null) ? new DestinationInput(null, null, null, null, null, null, null, 127, null) : destination, null, null, null, null, null, null, null, null, null, AbstractC46506w0.INSTANCE.m146518b(c7976x0.getPropertySearchCriteria()), null, null, null, null, null, false, null, null, null, function1, interfaceC3048a, 0, 0, 0, 2095101);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(-1689950678);
                    if (function3 != null) {
                        interfaceC3048a.mo12271u(-1689908456);
                        function3.invoke(C0712k1.m2290a(c7976x0.getCom.expedia.cars.utils.CarConstants.KEY_LINE_OF_BUSINESS java.lang.String(), null, null, null, interfaceC3048a, 0, 14), interfaceC3048a, 0);
                        interfaceC3048a.mo12262r();
                    } else {
                        interfaceC3048a.mo12271u(-1689497427);
                        C43724m.m137249o(c7976x0.getSecondaryShoppingSearchCriteria(), interfaceC6925j, function1, C0712k1.m2290a(c7976x0.getCom.expedia.cars.utils.CarConstants.KEY_LINE_OF_BUSINESS java.lang.String(), null, null, null, interfaceC3048a, 0, 14), null, false, false, null, c7976x0.getPropertySearchCriteria(), c7976x0.getProductShoppingCriteriaInput(), interfaceC3048a, 0, 240);
                        interfaceC3048a.mo12262r();
                    }
                    interfaceC3048a.mo12262r();
                }
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m249928a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public h(Modifier modifier, boolean z14, boolean z15, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, InterfaceC53426d3<Pair<Boolean, Boolean>> interfaceC53426d3, InterfaceC74589u interfaceC74589u, C7976x0 c7976x0, Function1<? super AbstractC7918j1, Unit> function1, Function3<? super C0709j1, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC6925j interfaceC6925j) {
            this.f326807d = modifier;
            this.f326808e = z14;
            this.f326809f = z15;
            this.f326810g = interfaceC53449i1;
            this.f326811h = interfaceC53434f1;
            this.f326812i = interfaceC53426d3;
            this.f326813j = interfaceC74589u;
            this.f326814k = c7976x0;
            this.f326815l = function1;
            this.f326816m = function3;
            this.f326817n = interfaceC6925j;
        }

        /* renamed from: h */
        public static final Unit m249926h(InterfaceC53434f1 interfaceC53434f1, InterfaceC3348w coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            C79306v2.m249917y0(interfaceC53434f1, C42769r.m134845f(coordinates.mo14052b()));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m249927g(InterfaceC2082c stickyHeader, InterfaceC3048a interfaceC3048a, int i14) {
            float fM48461s5;
            Intrinsics.checkNotNullParameter(stickyHeader, "$this$stickyHeader");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(371566982, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PropertyListingViewContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LodgingPropertyListingViewContainer.kt:566)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C7888d1.m32387w(this.f326807d, this.f326808e, interfaceC3048a, 0), 0.0f, 1, null);
            if (!this.f326809f || this.f326810g.getValue().booleanValue()) {
                interfaceC3048a.mo12271u(-1325579244);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1325583020);
                fM48461s5 = C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            Modifier modifierM15206a = C3519q2.m15206a(C3091s.m12877b(modifierM7573h, fM48461s5, null, false, 0L, 0L, 30, null), "StickyQuickFilter");
            interfaceC3048a.mo12271u(-1325573282);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f326811h);
            final InterfaceC53434f1 interfaceC53434f1 = this.f326811h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: wd2.w2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C79306v2.h.m249926h(interfaceC53434f1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C2774l3.m10993a(C3343t0.m14150a(modifierM15206a, (Function1) objMo12199O), null, C18516a.f60310a.m47149Po(interfaceC3048a, C18516a.f60311b), 0L, null, C42759h.m134762p(C79306v2.m249857e0(this.f326812i, interfaceC3048a, 0)), C76975c.m241308e(-119731006, true, new a(this.f326813j, this.f326809f, this.f326814k, this.f326815l, this.f326816m, this.f326817n), interfaceC3048a, 54), interfaceC3048a, 1572864, 26);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m249927g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wd2.v2$i */
    public static final class i implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f326826d;

        /* renamed from: e */
        public final /* synthetic */ C7976x0 f326827e;

        /* renamed from: f */
        public final /* synthetic */ boolean f326828f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326829g;

        /* renamed from: h */
        public final /* synthetic */ OneKeyLoyaltyBannerInput f326830h;

        /* renamed from: i */
        public final /* synthetic */ UISPrimePageIdentity f326831i;

        /* renamed from: j */
        public final /* synthetic */ boolean f326832j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f326833k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f326834l;

        /* renamed from: m */
        public final /* synthetic */ boolean f326835m;

        /* JADX WARN: Multi-variable type inference failed */
        public i(boolean z14, C7976x0 c7976x0, boolean z15, Function1<? super AbstractC7918j1, Unit> function1, OneKeyLoyaltyBannerInput oneKeyLoyaltyBannerInput, UISPrimePageIdentity uISPrimePageIdentity, boolean z16, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, boolean z17) {
            this.f326826d = z14;
            this.f326827e = c7976x0;
            this.f326828f = z15;
            this.f326829g = function1;
            this.f326830h = oneKeyLoyaltyBannerInput;
            this.f326831i = uISPrimePageIdentity;
            this.f326832j = z16;
            this.f326833k = interfaceC53449i1;
            this.f326834l = interfaceC53449i12;
            this.f326835m = z17;
        }

        /* renamed from: k */
        public static final Unit m249932k(C7976x0 c7976x0) {
            c7976x0.m32907x4("SignInManagedBanner");
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m249933m(C7976x0 c7976x0) {
            c7976x0.m32907x4("SignInLoyaltyBanner");
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m249934n(C7976x0 c7976x0) {
            c7976x0.m32907x4("ShowOneKeyLoyaltyBanner");
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m249935i(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            float fM48461s5;
            boolean z14;
            Function1<AbstractC7918j1, Unit> function1;
            InterfaceC3048a interfaceC3048a2;
            final C7976x0 c7976x0;
            InterfaceC53449i1<Boolean> interfaceC53449i1;
            float fM48461s52;
            float fM48461s53;
            Modifier.Companion companion;
            OneKeyLoyaltyBannerInput oneKeyLoyaltyBannerInput;
            UISPrimePageIdentity uISPrimePageIdentity;
            C7976x0 c7976x02;
            int i15;
            PropertyResultsSummaryData propertyResultsSummaryDataM32838Q3;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1225153167, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PropertyListingViewContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LodgingPropertyListingViewContainer.kt:633)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            if (this.f326826d) {
                interfaceC3048a.mo12271u(-1325450860);
                fM48461s5 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1325448876);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, fM48461s5, 0.0f, 0.0f, 13, null);
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048a, i16));
            C7976x0 c7976x03 = this.f326827e;
            boolean z15 = this.f326826d;
            boolean z16 = this.f326828f;
            Function1<AbstractC7918j1, Unit> function12 = this.f326829g;
            OneKeyLoyaltyBannerInput oneKeyLoyaltyBannerInput2 = this.f326830h;
            UISPrimePageIdentity uISPrimePageIdentity2 = this.f326831i;
            boolean z17 = this.f326832j;
            InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f326833k;
            InterfaceC53449i1<Boolean> interfaceC53449i13 = this.f326834l;
            boolean z18 = this.f326835m;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
            interfaceC3048a.mo12271u(-2120255444);
            if (c7976x03.m32898t4() || (propertyResultsSummaryDataM32838Q3 = c7976x03.m32838Q3()) == null) {
                z14 = z18;
                function1 = function12;
                interfaceC3048a2 = interfaceC3048a;
                c7976x0 = c7976x03;
                interfaceC53449i1 = interfaceC53449i13;
            } else {
                z14 = z18;
                interfaceC53449i1 = interfaceC53449i13;
                C79306v2.m249840Y(C1998d1.m7350m(companion2, C7888d1.m32375k(interfaceC3048a, 0), 0.0f, 2, null), propertyResultsSummaryDataM32838Q3, z17, interfaceC53449i12, function12, c7976x03, interfaceC3048a, 3072, 0);
                function1 = function12;
                c7976x0 = c7976x03;
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a2.mo12262r();
            if (z15) {
                interfaceC3048a2.mo12271u(-2120224515);
                fM48461s52 = C7876b.f40408a.m32354a(interfaceC3048a2, 6);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2.mo12271u(-2120222349);
                fM48461s52 = c18518c.m48461s5(interfaceC3048a2, i16);
                interfaceC3048a2.mo12262r();
            }
            float f14 = fM48461s52;
            if (z15) {
                interfaceC3048a2.mo12271u(-2120219245);
                fM48461s53 = c18518c.m48128C5(interfaceC3048a2, i16);
            } else {
                interfaceC3048a2.mo12271u(-2120218413);
                fM48461s53 = c18518c.m48461s5(interfaceC3048a2, i16);
            }
            interfaceC3048a2.mo12262r();
            if (!c7976x0.m32861b5() || z16) {
                final C7976x0 c7976x04 = c7976x0;
                float f15 = fM48461s53;
                interfaceC3048a2.mo12271u(-1300572884);
                interfaceC3048a2.mo12271u(-2120164183);
                if (c7976x04.m32859a5() && C79306v2.m249791D0(interfaceC53449i1) && oneKeyLoyaltyBannerInput2 != null) {
                    Modifier modifierM7352o2 = C1998d1.m7352o(companion2, f14, 0.0f, f14, f15, 2, null);
                    companion = companion2;
                    interfaceC3048a2.mo12271u(-2120131297);
                    boolean zMo12268t = interfaceC3048a2.mo12268t(c7976x04);
                    Object objMo12199O = interfaceC3048a2.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: wd2.y2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C79306v2.i.m249933m(c7976x04);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O);
                    }
                    interfaceC3048a2.mo12262r();
                    Function1<AbstractC7918j1, Unit> function13 = function1;
                    InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                    uISPrimePageIdentity = uISPrimePageIdentity2;
                    C79314w4.m249973P(C78233p.m245735z(modifierM7352o2, "SignInLoyaltyBanner", null, false, false, false, null, (Function0) objMo12199O, 62, null), function13, false, oneKeyLoyaltyBannerInput2, uISPrimePageIdentity, interfaceC3048a3, UISPrimePageIdentity.f272094d << 12, 4);
                    function1 = function13;
                    oneKeyLoyaltyBannerInput = oneKeyLoyaltyBannerInput2;
                    interfaceC3048a2 = interfaceC3048a3;
                } else {
                    companion = companion2;
                    oneKeyLoyaltyBannerInput = oneKeyLoyaltyBannerInput2;
                    uISPrimePageIdentity = uISPrimePageIdentity2;
                }
                interfaceC3048a2.mo12262r();
                if (c7976x04.m32838Q3() == null) {
                    c7976x02 = c7976x04;
                    i15 = 0;
                } else {
                    interfaceC3048a2.mo12271u(-2120113519);
                    if (c7976x04.m32867e5() && z14 && oneKeyLoyaltyBannerInput != null) {
                        PropertyResultsSummaryData propertyResultsSummaryDataM32838Q32 = c7976x04.m32838Q3();
                        interfaceC3048a2.mo12271u(-2132486654);
                        boolean zMo12268t2 = interfaceC3048a2.mo12268t(c7976x04);
                        Object objMo12199O2 = interfaceC3048a2.mo12199O();
                        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: wd2.z2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C79306v2.i.m249934n(c7976x04);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a2.mo12262r();
                        c7976x02 = c7976x04;
                        i15 = 0;
                        InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
                        C79314w4.m250008w(C78233p.m245735z(companion, "ShowOneKeyLoyaltyBanner", null, false, false, false, null, (Function0) objMo12199O2, 62, null), oneKeyLoyaltyBannerInput, function1, propertyResultsSummaryDataM32838Q32, uISPrimePageIdentity, interfaceC3048a4, UISPrimePageIdentity.f272094d << 12, 0);
                        interfaceC3048a2 = interfaceC3048a4;
                    } else {
                        c7976x02 = c7976x04;
                        i15 = 0;
                    }
                    interfaceC3048a2.mo12262r();
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2.mo12271u(-1302019685);
                String str = c7976x0.getCom.expedia.cars.utils.CarConstants.KEY_LINE_OF_BUSINESS java.lang.String() == xx1.f206404h ? "signin-banner_cars-srp" : "signin-banner_above-search-results";
                Modifier modifierM7352o3 = C1998d1.m7352o(companion2, f14, 0.0f, f14, fM48461s53, 2, null);
                interfaceC3048a2.mo12271u(-2120176201);
                boolean zMo12268t3 = interfaceC3048a2.mo12268t(c7976x0);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: wd2.x2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C79306v2.i.m249932k(c7976x0);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12262r();
                C79314w4.m249978U(C78233p.m245735z(modifierM7352o3, "SignInManagedBanner", null, false, false, false, null, (Function0) objMo12199O3, 62, null), str, function1, interfaceC3048a2, 0, 0);
                interfaceC3048a2.mo12262r();
                c7976x02 = c7976x0;
                i15 = 0;
            }
            WelcomeMessageData welcomeMessageDataM32864d4 = c7976x02.m32864d4();
            interfaceC3048a2.mo12271u(-2120071042);
            if (welcomeMessageDataM32864d4 != null) {
                String text = welcomeMessageDataM32864d4.getText();
                if (text == null) {
                    text = "";
                }
                C79306v2.m249885n1(text, interfaceC3048a2, i15);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m249935i(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.v2$j */
    public static final class j implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertySearchQuery.PackageProductCard f326836d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326837e;

        /* JADX WARN: Multi-variable type inference failed */
        public j(PropertySearchQuery.PackageProductCard packageProductCard, Function1<? super AbstractC7918j1, Unit> function1) {
            this.f326836d = packageProductCard;
            this.f326837e = function1;
        }

        /* renamed from: a */
        public final void m249936a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2067987385, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PropertyListingViewContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LodgingPropertyListingViewContainer.kt:734)");
            }
            C26979a c26979a = C26979a.f98896a;
            C31830h.m94462i(c26979a.m80083d(this.f326836d), null, interfaceC3048a, 0, 2);
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            C29339e.m87230c(c26979a.m80082c(this.f326836d), this.f326837e, null, interfaceC3048a, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m249936a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.v2$k */
    public static final class k implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyResultsSummaryData f326838d;

        public k(PropertyResultsSummaryData propertyResultsSummaryData) {
            this.f326838d = propertyResultsSummaryData;
        }

        /* renamed from: a */
        public final void m249937a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(648707554, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PropertyListingViewContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LodgingPropertyListingViewContainer.kt:750)");
            }
            C79306v2.m249820O(this.f326838d.getHeader(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m249937a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.v2$l */
    public static final class l implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C7976x0 f326839d;

        /* renamed from: e */
        public final /* synthetic */ SnapshotStateList<AbstractC7937n1> f326840e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326841f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f326842g;

        /* renamed from: h */
        public final /* synthetic */ boolean f326843h;

        /* renamed from: i */
        public final /* synthetic */ boolean f326844i;

        /* renamed from: j */
        public final /* synthetic */ OneKeyLoyaltyBannerInput f326845j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f326846k;

        /* JADX WARN: Multi-variable type inference failed */
        public l(C7976x0 c7976x0, SnapshotStateList<AbstractC7937n1> snapshotStateList, Function1<? super AbstractC7918j1, Unit> function1, Modifier modifier, boolean z14, boolean z15, OneKeyLoyaltyBannerInput oneKeyLoyaltyBannerInput, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f326839d = c7976x0;
            this.f326840e = snapshotStateList;
            this.f326841f = function1;
            this.f326842g = modifier;
            this.f326843h = z14;
            this.f326844i = z15;
            this.f326845j = oneKeyLoyaltyBannerInput;
            this.f326846k = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m249938a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            DestinationInput destination;
            AbstractC46506w0<String> abstractC46506w0M147220h;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(365883205, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PropertyListingViewContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LodgingPropertyListingViewContainer.kt:756)");
            }
            C7976x0 c7976x0 = this.f326839d;
            SnapshotStateList<AbstractC7937n1> snapshotStateList = this.f326840e;
            List<String> listMo32437H = c7976x0.mo32437H();
            PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput = this.f326839d.getPrimaryPropertyCriteriaInput();
            String strM146515a = (primaryPropertyCriteriaInput == null || (destination = primaryPropertyCriteriaInput.getDestination()) == null || (abstractC46506w0M147220h = destination.m147220h()) == null) ? null : abstractC46506w0M147220h.m146515a();
            PropertyResultsSummaryData propertyResultsSummaryDataM32838Q3 = this.f326839d.m32838Q3();
            C7976x0 c7976x02 = this.f326839d;
            C79319x3.m250029I(c7976x0, snapshotStateList, listMo32437H, strM146515a, propertyResultsSummaryDataM32838Q3, c7976x02, c7976x02.m32909z3(), this.f326839d.m32810C3(), this.f326841f, this.f326842g, this.f326843h, this.f326839d.getSecondaryShoppingSearchCriteria(), this.f326844i, this.f326845j, this.f326839d, this.f326846k.getValue().booleanValue(), null, interfaceC3048a, 0, 0, 65536);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m249938a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.v2$m */
    public static final class m implements Function1<Modifier, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ Ref.FloatRef f326847d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Float> f326848e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Float> f326849f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Float> f326850g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Float> f326851h;

        /* compiled from: LodgingPropertyListingViewContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: wd2.v2$m$a */
        public static final class a implements Function1<InterfaceC3348w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Ref.FloatRef f326852d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<Float> f326853e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Float> f326854f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53449i1<Float> f326855g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53449i1<Float> f326856h;

            public a(Ref.FloatRef floatRef, InterfaceC53449i1<Float> interfaceC53449i1, InterfaceC53449i1<Float> interfaceC53449i12, InterfaceC53449i1<Float> interfaceC53449i13, InterfaceC53449i1<Float> interfaceC53449i14) {
                this.f326852d = floatRef;
                this.f326853e = interfaceC53449i1;
                this.f326854f = interfaceC53449i12;
                this.f326855g = interfaceC53449i13;
                this.f326856h = interfaceC53449i14;
            }

            /* renamed from: a */
            public final void m249940a(InterfaceC3348w coordinates) {
                Intrinsics.checkNotNullParameter(coordinates, "coordinates");
                if (C79306v2.m249890p0(this.f326853e) == 0.0f) {
                    C79306v2.m249893q0(this.f326853e, C42769r.m134845f(coordinates.mo14052b()));
                }
                C79306v2.m249887o0(this.f326854f, Float.valueOf(C21061g.m61897n(C3350x.m14161f(coordinates)) - this.f326852d.f160325d));
                Float fM249866h0 = C79306v2.m249866h0(this.f326855g);
                if (fM249866h0 != null) {
                    Ref.FloatRef floatRef = this.f326852d;
                    InterfaceC53449i1<Float> interfaceC53449i1 = this.f326856h;
                    float fFloatValue = fM249866h0.floatValue();
                    if (C79306v2.m249896r0(interfaceC53449i1) == null) {
                        C79306v2.m249899s0(interfaceC53449i1, Float.valueOf((C21061g.m61897n(C3350x.m14161f(coordinates)) - floatRef.f160325d) - fFloatValue));
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
                m249940a(interfaceC3348w);
                return Unit.f159932a;
            }
        }

        public m(Ref.FloatRef floatRef, InterfaceC53449i1<Float> interfaceC53449i1, InterfaceC53449i1<Float> interfaceC53449i12, InterfaceC53449i1<Float> interfaceC53449i13, InterfaceC53449i1<Float> interfaceC53449i14) {
            this.f326847d = floatRef;
            this.f326848e = interfaceC53449i1;
            this.f326849f = interfaceC53449i12;
            this.f326850g = interfaceC53449i13;
            this.f326851h = interfaceC53449i14;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Modifier invoke(Modifier conditional) {
            Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
            return C3343t0.m14150a(conditional, new a(this.f326847d, this.f326848e, this.f326849f, this.f326850g, this.f326851h));
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.v2$n */
    public static final class n implements Function2<C21061g, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.FloatRef f326857d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Float> f326858e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Integer> f326859f;

        public n(Ref.FloatRef floatRef, InterfaceC53449i1<Float> interfaceC53449i1, InterfaceC53449i1<Integer> interfaceC53449i12) {
            this.f326857d = floatRef;
            this.f326858e = interfaceC53449i1;
            this.f326859f = interfaceC53449i12;
        }

        /* renamed from: a */
        public final void m249941a(long j14, int i14) {
            C79306v2.m249869i0(this.f326858e, Float.valueOf(C21061g.m61897n(j14) - this.f326857d.f160325d));
            C79306v2.m249875k0(this.f326859f, i14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g, Integer num) {
            m249941a(c21061g.getPackedValue(), num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.v2$o */
    public static final class o implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f326860d;

        public o(Modifier modifier) {
            this.f326860d = modifier;
        }

        /* renamed from: a */
        public final void m249942a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(353775686, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PropertyListingViewContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LodgingPropertyListingViewContainer.kt:838)");
            }
            C60875j.m190246v(this.f326860d, null, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m249942a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wd2.v2$p */
    public static final class p implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f326861d;

        /* renamed from: e */
        public final /* synthetic */ C7976x0 f326862e;

        public p(Modifier modifier, C7976x0 c7976x0) {
            this.f326861d = modifier;
            this.f326862e = c7976x0;
        }

        /* renamed from: a */
        public final void m249943a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(341668167, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PropertyListingViewContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LodgingPropertyListingViewContainer.kt:843)");
            }
            BoxKt.m7200a(C3519q2.m15206a(C2043r1.m7574i(C2043r1.m7573h(this.f326861d, 0.0f, 1, null), ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6764w(this.f326862e.m32909z3().m88647F3())), "CompareBox"), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m249943a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.v2$q */
    public static final class q implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C7976x0 f326863d;

        /* renamed from: e */
        public final /* synthetic */ ContextInput f326864e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326865f;

        /* JADX WARN: Multi-variable type inference failed */
        public q(C7976x0 c7976x0, ContextInput contextInput, Function1<? super AbstractC7918j1, Unit> function1) {
            this.f326863d = c7976x0;
            this.f326864e = contextInput;
            this.f326865f = function1;
        }

        /* renamed from: a */
        public final void m249944a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            if ((i15 & 6) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 4 : 2;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(486151209, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PropertyListingViewContainer.<anonymous>.<anonymous>.<anonymous> (LodgingPropertyListingViewContainer.kt:998)");
            }
            if (this.f326863d.getCom.expedia.cars.utils.CarConstants.KEY_LINE_OF_BUSINESS java.lang.String() == xx1.f206404h) {
                C82614l.m260931j(this.f326864e, this.f326863d, i14, interfaceC3048a, (i15 << 6) & 896);
            } else {
                InterfaceC7898f1.a.m32450a(this.f326863d, this.f326864e, i14, null, this.f326865f, 4, null);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m249944a(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wd2.v2$r */
    public static final class r implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f326866d;

        /* renamed from: e */
        public final /* synthetic */ C7976x0 f326867e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<PropertySearchQuery.Data>> f326868f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326869g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f326870h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f326871i;

        /* renamed from: j */
        public final /* synthetic */ boolean f326872j;

        /* renamed from: k */
        public final /* synthetic */ ak2 f326873k;

        /* renamed from: l */
        public final /* synthetic */ boolean f326874l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f326875m;

        /* compiled from: LodgingPropertyListingViewContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: wd2.v2$r$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f326876d;

            /* renamed from: e */
            public final /* synthetic */ C7976x0 f326877e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f326878f;

            public a(Function0<Unit> function0, C7976x0 c7976x0, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.f326876d = function0;
                this.f326877e = c7976x0;
                this.f326878f = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m249950a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-223952051, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PropertyListingViewContainer.<anonymous>.<anonymous>.<anonymous> (LodgingPropertyListingViewContainer.kt:1063)");
                }
                this.f326876d.invoke();
                C82474f.m260496f(this.f326877e.getLoadingMessage(), this.f326877e.m32895s4() || this.f326877e.getCom.expedia.cars.utils.CarConstants.KEY_LINE_OF_BUSINESS java.lang.String() != xx1.f206408l, interfaceC3048a, 0, 0);
                this.f326877e.m32845T4(false);
                this.f326878f.setValue(Boolean.FALSE);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m249950a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public r(boolean z14, C7976x0 c7976x0, InterfaceC53426d3<? extends AbstractC76863d<PropertySearchQuery.Data>> interfaceC53426d3, Function1<? super AbstractC7918j1, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<Unit> function0, boolean z15, ak2 ak2Var, boolean z16, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.f326866d = z14;
            this.f326867e = c7976x0;
            this.f326868f = interfaceC53426d3;
            this.f326869g = function1;
            this.f326870h = interfaceC53449i1;
            this.f326871i = function0;
            this.f326872j = z15;
            this.f326873k = ak2Var;
            this.f326874l = z16;
            this.f326875m = interfaceC53449i12;
        }

        /* renamed from: i */
        public static final Unit m249947i(C7976x0 c7976x0, InterfaceC53449i1 interfaceC53449i1, Function0 function0) {
            c7976x0.m32845T4(false);
            interfaceC53449i1.setValue(Boolean.FALSE);
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m249948k(InterfaceC53449i1 interfaceC53449i1, Function0 function0, boolean z14, InterfaceC53449i1 interfaceC53449i12) {
            interfaceC53449i1.setValue(Boolean.FALSE);
            function0.invoke();
            C79306v2.m249839X0(interfaceC53449i12, z14);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m249949h(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            String strM223057b;
            String strM223057b2;
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1877223860, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PropertyListingViewContainer.<anonymous>.<anonymous> (LodgingPropertyListingViewContainer.kt:1055)");
            }
            if (this.f326866d && this.f326867e.getShouldShowInterstitialAd()) {
                interfaceC3048a.mo12271u(-558077569);
                InterfaceC53426d3<AbstractC76863d<PropertySearchQuery.Data>> interfaceC53426d3 = this.f326868f;
                SponsoredContentLodgingData sponsoredContentLodgingDataM32826K3 = this.f326867e.m32826K3();
                ProductShoppingCriteriaInput productShoppingCriteriaInput = this.f326867e.getProductShoppingCriteriaInput();
                PrimaryProductShoppingCriteriaInput primarySearchCriteria = productShoppingCriteriaInput != null ? productShoppingCriteriaInput.getPrimarySearchCriteria() : null;
                Function1<AbstractC7918j1, Unit> function1 = this.f326869g;
                PrimaryProductShoppingCriteriaInput primaryProductShoppingCriteriaInput = primarySearchCriteria;
                C7976x0 c7976x0 = this.f326867e;
                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-223952051, true, new a(this.f326871i, c7976x0, this.f326870h), interfaceC3048a, 54);
                interfaceC3048a.mo12271u(1367494830);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f326867e) | interfaceC3048a.mo12268t(this.f326870h) | interfaceC3048a.mo12268t(this.f326871i);
                final C7976x0 c7976x02 = this.f326867e;
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f326870h;
                final Function0<Unit> function0 = this.f326871i;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: wd2.a3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C79306v2.r.m249947i(c7976x02, interfaceC53449i1, function0);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C82639x0.m261033m0(interfaceC53426d3, sponsoredContentLodgingDataM32826K3, primaryProductShoppingCriteriaInput, function1, c7976x0, interfaceC76973aM241308e, false, (Function0) objMo12199O, interfaceC3048a, 196608, 64);
                interfaceC3048a.mo12262r();
            } else if ((this.f326866d && this.f326870h.getValue().booleanValue()) || C79306v2.m249837W0(this.f326875m)) {
                interfaceC3048a.mo12271u(-557001528);
                boolean zIsVariant1 = ((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperiment(EnumC78671a.f322536k3.getId()).isVariant1();
                InterfaceC53426d3<AbstractC76863d<PropertySearchQuery.Data>> interfaceC53426d32 = this.f326868f;
                if (this.f326872j) {
                    interfaceC3048a.mo12271u(1367516952);
                    strM223057b = C71330i.m223057b(C9324R.string.packages_hsr_bundle_and_save_interstitial_content, interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(1367520134);
                    strM223057b = C71330i.m223057b(C9324R.string.package_new_lodging_header, interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                }
                um0 um0Var = um0.f202303j;
                if (this.f326872j && !zIsVariant1) {
                    interfaceC3048a.mo12271u(1367527419);
                    strM223057b2 = C71330i.m223057b(C9324R.string.packages_hsr_bundle_and_save_interstitial_sub_header, interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                } else if (zIsVariant1) {
                    interfaceC3048a.mo12271u(1367531872);
                    strM223057b2 = C79306v2.m249810J1(this.f326873k, interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(1367534312);
                    strM223057b2 = C71330i.m223057b(C9324R.string.package_new_lodging_subtitle, interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                }
                FooterLoaderData footerLoaderData = new FooterLoaderData(C71330i.m223057b(C9324R.string.package_new_lodging_footer, interfaceC3048a, 0), new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99525a(), null, 11, null));
                EnumC6872r enumC6872r = EnumC6872r.f35858d;
                interfaceC3048a.mo12271u(1367546219);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f326870h) | interfaceC3048a.mo12268t(this.f326871i) | interfaceC3048a.mo12274v(this.f326874l);
                final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f326870h;
                final Function0<Unit> function02 = this.f326871i;
                final boolean z14 = this.f326874l;
                final InterfaceC53449i1<Boolean> interfaceC53449i13 = this.f326875m;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: wd2.b3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C79306v2.r.m249948k(interfaceC53449i12, function02, z14, interfaceC53449i13);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C6871q.m29552f(interfaceC53426d32, strM223057b, um0Var, strM223057b2, null, footerLoaderData, enumC6872r, (Function0) objMo12199O2, interfaceC3048a, 1573248 | (FooterLoaderData.f35808c << 15), 16);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-555544652);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m249949h(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: wd2.v2$s */
    public static final class s extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ List f326879d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(List list) {
            super(1);
            this.f326879d = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            this.f326879d.get(i14);
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: wd2.v2$t */
    public static final class t extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f326880d;

        /* renamed from: e */
        public final /* synthetic */ C7976x0 f326881e;

        /* renamed from: f */
        public final /* synthetic */ SnapshotStateList f326882f;

        /* renamed from: g */
        public final /* synthetic */ Function1 f326883g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1 f326884h;

        /* renamed from: i */
        public final /* synthetic */ Ref.FloatRef f326885i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1 f326886j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1 f326887k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1 f326888l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53449i1 f326889m;

        /* renamed from: n */
        public final /* synthetic */ Modifier f326890n;

        /* renamed from: o */
        public final /* synthetic */ boolean f326891o;

        /* renamed from: p */
        public final /* synthetic */ boolean f326892p;

        /* renamed from: q */
        public final /* synthetic */ OneKeyLoyaltyBannerInput f326893q;

        /* renamed from: r */
        public final /* synthetic */ UISPrimePageIdentity f326894r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC53449i1 f326895s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(List list, C7976x0 c7976x0, SnapshotStateList snapshotStateList, Function1 function1, InterfaceC53449i1 interfaceC53449i1, Ref.FloatRef floatRef, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14, InterfaceC53449i1 interfaceC53449i15, Modifier modifier, boolean z14, boolean z15, OneKeyLoyaltyBannerInput oneKeyLoyaltyBannerInput, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC53449i1 interfaceC53449i16) {
            super(4);
            this.f326880d = list;
            this.f326881e = c7976x0;
            this.f326882f = snapshotStateList;
            this.f326883g = function1;
            this.f326884h = interfaceC53449i1;
            this.f326885i = floatRef;
            this.f326886j = interfaceC53449i12;
            this.f326887k = interfaceC53449i13;
            this.f326888l = interfaceC53449i14;
            this.f326889m = interfaceC53449i15;
            this.f326890n = modifier;
            this.f326891o = z14;
            this.f326892p = z15;
            this.f326893q = oneKeyLoyaltyBannerInput;
            this.f326894r = uISPrimePageIdentity;
            this.f326895s = interfaceC53449i16;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) throws Resources.NotFoundException {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void invoke(@org.jetbrains.annotations.NotNull androidx.compose.foundation.lazy.InterfaceC2082c r26, int r27, androidx.compose.runtime.InterfaceC3048a r28, int r29) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 463
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: wd2.C79306v2.t.invoke(androidx.compose.foundation.lazy.c, int, androidx.compose.runtime.a, int):void");
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LodgingPropertyListingViewContainerKt$ScrollPropertiesListToTop$1$1", m123675f = "LodgingPropertyListingViewContainer.kt", m123676l = {1192}, m123677m = "invokeSuspend")
    /* renamed from: wd2.v2$u */
    public static final class u extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f326896d;

        /* renamed from: e */
        public final /* synthetic */ C7976x0 f326897e;

        /* renamed from: f */
        public final /* synthetic */ LazyListState f326898f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(C7976x0 c7976x0, LazyListState lazyListState, Continuation<? super u> continuation) {
            super(2, continuation);
            this.f326897e = c7976x0;
            this.f326898f = lazyListState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new u(this.f326897e, this.f326898f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            u uVar;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f326896d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f326897e.m32835O4(true);
                LazyListState lazyListState = this.f326898f;
                this.f326896d = 1;
                uVar = this;
                if (LazyListState.m7687H(lazyListState, 0, 0, uVar, 2, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                uVar = this;
            }
            uVar.f326897e.m32835O4(false);
            uVar.f326897e.m32811C4(false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((u) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LodgingPropertyListingViewContainerKt$SlimCoachMarkBanner$1$1", m123675f = "LodgingPropertyListingViewContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: wd2.v2$v */
    public static final class v extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f326899d;

        /* renamed from: e */
        public final /* synthetic */ boolean f326900e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f326901f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(boolean z14, InterfaceC74590v interfaceC74590v, Continuation<? super v> continuation) {
            super(2, continuation);
            this.f326900e = z14;
            this.f326901f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new v(this.f326900e, this.f326901f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f326899d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f326900e) {
                InterfaceC74590v.a.m234668b(this.f326901f, C79306v2.m249804H1(), null, 2, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((v) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.v2$w */
    public static final class w implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f326902d;

        /* renamed from: e */
        public final /* synthetic */ String f326903e;

        /* compiled from: LodgingPropertyListingViewContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: wd2.v2$w$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f326904d;

            public a(String str) {
                this.f326904d = str;
            }

            /* renamed from: a */
            public final void m249952a(InterfaceC3048a interfaceC3048a, int i14) {
                long jM47776nh;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(438444372, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.SlimCoachMarkBanner.<anonymous>.<anonymous> (LodgingPropertyListingViewContainer.kt:1420)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                if (C2654u.m10476a(interfaceC3048a, 0)) {
                    interfaceC3048a.mo12271u(1970231117);
                    jM47776nh = C18516a.f60310a.m47711l5(interfaceC3048a, C18516a.f60311b);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(1970233326);
                    jM47776nh = C18516a.f60310a.m47776nh(interfaceC3048a, C18516a.f60311b);
                    interfaceC3048a.mo12262r();
                }
                Modifier modifierM6778d = C1882e.m6778d(modifierM7573h, jM47776nh, null, 2, null);
                InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
                String str = this.f326904d;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208149f, EnumC52075c.f208136g, 0, null, 12, null), C1998d1.m7348k(companion, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m249952a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public w(Modifier modifier, String str) {
            this.f326902d = modifier;
            this.f326903e = str;
        }

        /* renamed from: a */
        public final void m249951a(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1919155992, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.SlimCoachMarkBanner.<anonymous> (LodgingPropertyListingViewContainer.kt:1414)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(this.f326902d, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2774l3.m10993a(C3091s.m12877b(modifierM7573h, c18518c.m48517z5(interfaceC3048a, i15), null, false, 0L, 0L, 30, null), null, 0L, 0L, null, c18518c.m48262T3(interfaceC3048a, i15), C76975c.m241308e(438444372, true, new a(this.f326903e), interfaceC3048a, 54), interfaceC3048a, 1572864, 30);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m249951a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LodgingPropertyListingViewContainerKt$UpdateSRPScrollState$1$1", m123675f = "LodgingPropertyListingViewContainer.kt", m123676l = {1210}, m123677m = "invokeSuspend")
    /* renamed from: wd2.v2$x */
    public static final class x extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f326905d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f326906e;

        /* renamed from: f */
        public final /* synthetic */ C29729c0 f326907f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(LazyListState lazyListState, C29729c0 c29729c0, Continuation<? super x> continuation) {
            super(2, continuation);
            this.f326906e = lazyListState;
            this.f326907f = c29729c0;
        }

        /* renamed from: n */
        public static final boolean m249954n(LazyListState lazyListState) {
            return lazyListState.isScrollInProgress();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new x(this.f326906e, this.f326907f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f326905d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final LazyListState lazyListState = this.f326906e;
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: wd2.c3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C79306v2.x.m249954n(lazyListState));
                    }
                }));
                a aVar = new a(this.f326907f);
                this.f326905d = 1;
                if (interfaceC5604iM25707t.collect(aVar, this) == objM68194g) {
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
            return ((x) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* compiled from: LodgingPropertyListingViewContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: wd2.v2$x$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C29729c0 f326908d;

            public a(C29729c0 c29729c0) {
                this.f326908d = c29729c0;
            }

            /* renamed from: b */
            public final Object m249957b(final boolean z14, Continuation<? super Unit> continuation) {
                if (!this.f326908d.m88648G3().isEmpty()) {
                    this.f326908d.m88685t4(new Function0() { // from class: wd2.d3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(C79306v2.x.a.m249956c(z14));
                        }
                    });
                }
                this.f326908d.m88660S3();
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m249957b(((Boolean) obj).booleanValue(), continuation);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: c */
            public static final boolean m249956c(boolean z14) {
                return z14;
            }
        }
    }

    /* compiled from: LodgingPropertyListingViewContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.v2$y */
    public /* synthetic */ class y {

        /* renamed from: a */
        public static final /* synthetic */ int[] f326909a;

        static {
            int[] iArr = new int[ak2.values().length];
            try {
                iArr[ak2.f187879h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ak2.f187882k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ak2.f187880i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f326909a = iArr;
        }
    }

    /* renamed from: A0 */
    public static final Pair<Boolean, Boolean> m249782A0(InterfaceC53426d3<Pair<Boolean, Boolean>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: B0 */
    public static final Unit m249785B0(C7976x0 c7976x0, Ref.FloatRef floatRef, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        if (!c7976x0.m32898t4()) {
            floatRef.f160325d = C21061g.m61897n(C3350x.m14161f(coordinates));
        }
        return Unit.f159932a;
    }

    /* renamed from: C0 */
    public static final InterfaceC53449i1 m249788C0() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: D0 */
    public static final boolean m249791D0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: E0 */
    public static final Unit m249794E0(C7976x0 c7976x0) {
        c7976x0.m32845T4(false);
        return Unit.f159932a;
    }

    /* renamed from: F0 */
    public static final Unit m249797F0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: G0 */
    public static final Unit m249800G0(InterfaceC77835d interfaceC77835d) {
        C30629i.m91467b(interfaceC77835d);
        return Unit.f159932a;
    }

    /* renamed from: H0 */
    public static final Unit m249803H0(Function1 function1, SnapshotStateList snapshotStateList) {
        function1.invoke(new AbstractC7918j1.b0(snapshotStateList.size()));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: H1 */
    public static final FeeInclusiveBannerPresented m249804H1() {
        return new FeeInclusiveBannerPresented.a(new Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new Experience(ClickstreamConstants.SEARCH_RESULTS_PAGE, null, null, null, null, 30, null)).m167319a();
    }

    /* renamed from: I0 */
    public static final Unit m249806I0(C7976x0 c7976x0, boolean z14, boolean z15, SnapshotStateList snapshotStateList, boolean z16, boolean z17, long j14, InterfaceC53449i1 interfaceC53449i1, Function1 function1, Modifier modifier, boolean z18, InterfaceC53449i1 interfaceC53449i12, InterfaceC53434f1 interfaceC53434f1, InterfaceC53426d3 interfaceC53426d3, InterfaceC74589u interfaceC74589u, Function3 function3, InterfaceC6925j interfaceC6925j, boolean z19, OneKeyLoyaltyBannerInput oneKeyLoyaltyBannerInput, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC53449i1 interfaceC53449i13, boolean z24, Modifier modifier2, boolean z25, InterfaceC53449i1 interfaceC53449i14, Ref.FloatRef floatRef, InterfaceC53449i1 interfaceC53449i15, InterfaceC53449i1 interfaceC53449i16, InterfaceC53449i1 interfaceC53449i17, InterfaceC53449i1 interfaceC53449i18, InterfaceC53449i1 interfaceC53449i19, Modifier modifier3, InterfaceC2252x LazyColumn) {
        Function1 function12;
        InterfaceC2252x interfaceC2252x;
        PropertyResultsSummaryData propertyResultsSummaryDataM32838Q3;
        InterfaceC7947q config;
        PropertyResultsSummaryData propertyResultsSummaryDataM32838Q32;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (c7976x0.m32898t4() && (propertyResultsSummaryDataM32838Q32 = c7976x0.m32838Q3()) != null) {
            InterfaceC2252x.m8445d(LazyColumn, "LodgingStickyHeader", null, C76975c.m241306c(1271349063, true, new g(z17, j14, propertyResultsSummaryDataM32838Q32, z15, interfaceC53449i1, function1, c7976x0)), 2, null);
        }
        if (!c7976x0.m32898t4() && (config = c7976x0.getConfig()) != null && config.isQuickFilterEnabled()) {
            InterfaceC2252x.m8445d(LazyColumn, "LodgingStickyHeader", null, C76975c.m241306c(371566982, true, new h(modifier, z17, z18, interfaceC53449i12, interfaceC53434f1, interfaceC53426d3, interfaceC74589u, c7976x0, function1, function3, interfaceC6925j)), 2, null);
        }
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1225153167, true, new i(z17, c7976x0, z19, function1, oneKeyLoyaltyBannerInput, uISPrimePageIdentity, z15, interfaceC53449i1, interfaceC53449i13, z24)), 3, null);
        PropertySearchQuery.PackageProductCard packageProductCardM32824J3 = c7976x0.m32824J3();
        if (packageProductCardM32824J3 != null) {
            function12 = function1;
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(2067987385, true, new j(packageProductCardM32824J3, function12)), 3, null);
        } else {
            function12 = function1;
        }
        if (z14 && (propertyResultsSummaryDataM32838Q3 = c7976x0.m32838Q3()) != null) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(648707554, true, new k(propertyResultsSummaryDataM32838Q3)), 3, null);
        }
        if (z15) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(365883205, true, new l(c7976x0, snapshotStateList, function12, modifier2, z25, z24, oneKeyLoyaltyBannerInput, interfaceC53449i1)), 3, null);
            interfaceC2252x = LazyColumn;
        } else {
            interfaceC2252x = LazyColumn;
            interfaceC2252x.mo7967j(snapshotStateList.size(), null, new s(snapshotStateList), C76975c.m241306c(-1091073711, true, new t(snapshotStateList, c7976x0, snapshotStateList, function1, interfaceC53449i14, floatRef, interfaceC53449i15, interfaceC53449i16, interfaceC53449i17, interfaceC53449i18, modifier2, z25, z24, oneKeyLoyaltyBannerInput, uISPrimePageIdentity, interfaceC53449i19)));
        }
        if (z16 && c7976x0.m32818G3()) {
            InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(353775686, true, new o(modifier3)), 3, null);
        }
        if (!c7976x0.m32909z3().m88648G3().isEmpty()) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(341668167, true, new p(modifier2, c7976x0)), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: I1 */
    public static final Set<String> m249807I1(boolean z14) {
        return z14 ? C41080w.m123628d("LIMITED_TIME_OFFER_BANNER") : C41081x.m123634j("LIMITED_TIME_OFFER_BANNER", "AUDIENCE_TARGETED_PRICING_BANNER");
    }

    /* renamed from: J0 */
    public static final void m249809J0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: J1 */
    public static final String m249810J1(ak2 ak2Var, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String strM223057b;
        interfaceC3048a.mo12271u(676089803);
        if (C3049b.m12463J()) {
            C3049b.m12472S(676089803, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.getPackageLoadingInterstitialSubtitle (LodgingPropertyListingViewContainer.kt:1140)");
        }
        int i15 = ak2Var != null ? y.f326909a[ak2Var.ordinal()] : -1;
        if (i15 == 1) {
            interfaceC3048a.mo12271u(1562787303);
            strM223057b = C71330i.m223057b(C9324R.string.package_new_lodging_subtitle, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(1562790250);
            strM223057b = C71330i.m223057b(C9324R.string.package_new_lodging_subtitle_hc, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else if (i15 != 3) {
            interfaceC3048a.mo12271u(1202035217);
            interfaceC3048a.mo12262r();
            strM223057b = "";
        } else {
            interfaceC3048a.mo12271u(1562793515);
            strM223057b = C71330i.m223057b(C9324R.string.package_new_lodging_subtitle_fhc, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    /* renamed from: K0 */
    public static final long m249812K0(int i14, int i15) {
        return C42766o.m134819a(0, i15 - i14);
    }

    /* renamed from: K1 */
    public static final boolean m249813K1(List<PropertySearchQuery.PropertySearchListing> list, boolean z14) {
        LodgingEgdsStandardMessagingCard lodgingEgdsStandardMessagingCard;
        Set<String> setM249807I1 = m249807I1(z14);
        if (list != null) {
            List<PropertySearchQuery.PropertySearchListing> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                PropertySearchQuery.OnEGDSStandardMessagingCard onEGDSStandardMessagingCard = ((PropertySearchQuery.PropertySearchListing) it.next()).getOnEGDSStandardMessagingCard();
                if (CollectionsKt.m123339k0(setM249807I1, (onEGDSStandardMessagingCard == null || (lodgingEgdsStandardMessagingCard = onEGDSStandardMessagingCard.getLodgingEgdsStandardMessagingCard()) == null) ? null : lodgingEgdsStandardMessagingCard.getEgdsElementId())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: L0 */
    public static final int m249815L0(boolean z14, int i14, int i15, InterfaceC53449i1<Integer> interfaceC53449i1, InterfaceC53449i1<Integer> interfaceC53449i12, InterfaceC53434f1 interfaceC53434f1, AbstractC74583o abstractC74583o, C7976x0 c7976x0, C72193c c72193c, InterfaceC53449i1<Boolean> interfaceC53449i13, PricingCoachMarkTnlFields pricingCoachMarkTnlFields, int i16) {
        int iM249872j0 = z14 ? ((i16 - i14) - m249872j0(interfaceC53449i1)) - m249878l0(interfaceC53449i12) : i16 - i14;
        if (z14) {
            if (iM249872j0 < (m249902t0(interfaceC53434f1) - m249878l0(interfaceC53449i12)) + i15) {
                m249846a1(abstractC74583o, c7976x0, c72193c, interfaceC53449i13, pricingCoachMarkTnlFields, true);
            }
            if (iM249872j0 > (m249902t0(interfaceC53434f1) - m249878l0(interfaceC53449i12)) + m249872j0(interfaceC53449i1) + i15) {
                m249846a1(abstractC74583o, c7976x0, c72193c, interfaceC53449i13, pricingCoachMarkTnlFields, false);
                return iM249872j0;
            }
        } else {
            if (iM249872j0 < m249902t0(interfaceC53434f1) + i15) {
                m249846a1(abstractC74583o, c7976x0, c72193c, interfaceC53449i13, pricingCoachMarkTnlFields, true);
            }
            if (iM249872j0 > m249902t0(interfaceC53434f1) + m249872j0(interfaceC53449i1) + i15) {
                m249846a1(abstractC74583o, c7976x0, c72193c, interfaceC53449i13, pricingCoachMarkTnlFields, false);
            }
        }
        return iM249872j0;
    }

    /* renamed from: M0 */
    public static final boolean m249817M0(InterfaceC53449i1<Float> interfaceC53449i1, InterfaceC53449i1<Float> interfaceC53449i12, float f14) {
        Float fM249896r0 = m249896r0(interfaceC53449i1);
        Float fM249884n0 = m249884n0(interfaceC53449i12);
        return (fM249896r0 == null || fM249884n0 == null || f14 > fM249884n0.floatValue() - fM249896r0.floatValue()) ? false : true;
    }

    /* renamed from: N0 */
    public static final C42765n m249819N0(boolean z14, int i14, AbstractC74583o abstractC74583o, C7976x0 c7976x0, C72193c c72193c, InterfaceC53449i1 interfaceC53449i1, PricingCoachMarkTnlFields pricingCoachMarkTnlFields, int i15, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14, boolean z15, int i16, int i17, InterfaceC53449i1 interfaceC53449i15, InterfaceC53449i1 interfaceC53449i16, InterfaceC53434f1 interfaceC53434f1, InterfaceC42755d offset) {
        InterfaceC53449i1 interfaceC53449i17;
        InterfaceC53449i1 interfaceC53449i18;
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        if (!z14) {
            m249846a1(abstractC74583o, c7976x0, c72193c, interfaceC53449i1, pricingCoachMarkTnlFields, false);
            return C42765n.m134802b(m249812K0(i15, i14));
        }
        Float fM249866h0 = m249866h0(interfaceC53449i12);
        if (fM249866h0 != null) {
            interfaceC53449i17 = interfaceC53449i13;
            interfaceC53449i18 = interfaceC53449i14;
            if (!m249817M0(interfaceC53449i17, interfaceC53449i18, fM249866h0.floatValue())) {
                fM249866h0 = null;
            }
            if (fM249866h0 != null) {
                return C42765n.m134802b(m249812K0(i15, m249815L0(z15, i16, i17, interfaceC53449i15, interfaceC53449i16, interfaceC53434f1, abstractC74583o, c7976x0, c72193c, interfaceC53449i1, pricingCoachMarkTnlFields, C38171b.m114355d(fM249866h0.floatValue()))));
            }
        } else {
            interfaceC53449i17 = interfaceC53449i13;
            interfaceC53449i18 = interfaceC53449i14;
        }
        Float fM249884n0 = m249884n0(interfaceC53449i18);
        if (fM249884n0 != null) {
            float fFloatValue = fM249884n0.floatValue();
            Float fM249896r0 = m249896r0(interfaceC53449i17);
            if (fM249896r0 != null) {
                return C42765n.m134802b(m249812K0(i15, m249815L0(z15, i16, i17, interfaceC53449i15, interfaceC53449i16, interfaceC53434f1, abstractC74583o, c7976x0, c72193c, interfaceC53449i1, pricingCoachMarkTnlFields, C38171b.m114355d(fFloatValue) - C38171b.m114355d(fM249896r0.floatValue()))));
            }
        }
        return C42765n.m134802b(m249812K0(i15, i14));
    }

    /* renamed from: O */
    public static final void m249820O(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(99802559);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(99802559, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.DynamicLodgingHeader (LodgingPropertyListingViewContainer.kt:1253)");
            }
            if (str != null) {
                C18465v0.m46468a(str, new AbstractC52073a.d(EnumC52076d.f208150g, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.d.f208128f << 3), 60);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wd2.f2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79306v2.m249822P(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O0 */
    public static final Unit m249821O0(InterfaceC53449i1 interfaceC53449i1) {
        m249908v0(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m249822P(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m249820O(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P0 */
    public static final Unit m249823P0(InterfaceC53449i1 interfaceC53449i1, int i14) {
        m249881m0(interfaceC53449i1, i14);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f0  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249824Q(androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final java.util.List<? extends cd2.AbstractC7893e1> r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r25, boolean r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 976
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79306v2.m249824Q(androidx.compose.ui.Modifier, java.util.List, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Q0 */
    public static final Unit m249825Q0(InterfaceC53449i1 interfaceC53449i1) {
        m249908v0(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final boolean m249826R(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: R0 */
    public static final Unit m249827R0(InterfaceC53449i1 interfaceC53449i1, int i14) {
        m249881m0(interfaceC53449i1, i14);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m249828S(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: S0 */
    public static final Unit m249829S0() {
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m249830T(InterfaceC77835d interfaceC77835d, AbstractC7893e1 abstractC7893e1) {
        interfaceC77835d.publish(new C21628b(((AbstractC7893e1.b) abstractC7893e1).getStandardAction().getActionId()));
        return Unit.f159932a;
    }

    /* renamed from: T0 */
    public static final Unit m249831T0() {
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m249832U(AbstractC7893e1 abstractC7893e1, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, ((AbstractC7893e1.c) abstractC7893e1).getStandardLink().getLinkAction().getAccessibilityText());
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: U0 */
    public static final Unit m249833U0(InterfaceC53449i1 interfaceC53449i1) {
        m249809J0(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m249834V(boolean z14, InterfaceC74590v interfaceC74590v, AbstractC7893e1 abstractC7893e1, Function1 function1, final InterfaceC53449i1 interfaceC53449i1) {
        if (z14) {
            AbstractC7893e1.c cVar = (AbstractC7893e1.c) abstractC7893e1;
            C68042r.m213549l(interfaceC74590v, cVar.getStandardLink().getLinkAction().getAnalytics());
            function1.invoke(C7923k1.m32570a(cVar.getStandardLink().getLinkAction().getAnalytics().getLinkName(), cVar.getStandardLink().getLinkAction().getResource(), new Function0() { // from class: wd2.n2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C79306v2.m249836W(interfaceC53449i1);
                }
            }));
        }
        return Unit.f159932a;
    }

    /* renamed from: V0 */
    public static final Unit m249835V0(C7976x0 c7976x0, Context context) {
        c7976x0.m32909z3().getOnboardingController().m88811u(false);
        c7976x0.m32909z3().getOnboardingController().m88791a(context);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m249836W(InterfaceC53449i1 interfaceC53449i1) {
        m249828S(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: W0 */
    public static final boolean m249837W0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: X */
    public static final Unit m249838X(Modifier modifier, List list, Function1 function1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m249824Q(modifier, list, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: X0 */
    public static final void m249839X0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249840Y(androidx.compose.p019ui.Modifier r24, cd2.PropertyResultsSummaryData r25, final boolean r26, final kotlin.InterfaceC53449i1<java.lang.Boolean> r27, final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r28, cd2.C7976x0 r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79306v2.m249840Y(androidx.compose.ui.Modifier, cd2.m1, boolean, n0.i1, kotlin.jvm.functions.Function1, cd2.x0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Y0 */
    public static final Unit m249841Y0(C7976x0 c7976x0) {
        if (c7976x0.m32898t4()) {
            c7976x0.m32909z3().getOnboardingController().m88809s(false);
        }
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m249842Z(Modifier modifier, PropertyResultsSummaryData propertyResultsSummaryData, boolean z14, InterfaceC53449i1 interfaceC53449i1, Function1 function1, C7976x0 c7976x0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m249840Y(modifier, propertyResultsSummaryData, z14, interfaceC53449i1, function1, c7976x0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Z0 */
    public static final Unit m249843Z0(Modifier modifier, ContextInput contextInput, InterfaceC53426d3 interfaceC53426d3, C7976x0 c7976x0, Function1 function1, OneKeyLoyaltyBannerInput oneKeyLoyaltyBannerInput, InterfaceC6925j interfaceC6925j, boolean z14, Function1 function12, boolean z15, boolean z16, boolean z17, C57401h c57401h, Function0 function0, Function3 function3, UISPrimePageIdentity uISPrimePageIdentity, ak2 ak2Var, C72193c c72193c, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m249854d0(modifier, contextInput, interfaceC53426d3, c7976x0, function1, oneKeyLoyaltyBannerInput, interfaceC6925j, z14, function12, z15, z16, z17, c57401h, function0, function3, uISPrimePageIdentity, ak2Var, c72193c, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final void m249845a0(final AbstractC7893e1.a aVar, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1776897252);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(aVar) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1776897252, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PlainTextHeaderMessageContent (LodgingPropertyListingViewContainer.kt:1369)");
            }
            if (Intrinsics.m123810e(aVar.getText(), str)) {
                interfaceC3048aMo12172C.mo12271u(118143183);
                String text = aVar.getText();
                AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(696552378);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: wd2.l2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C79306v2.m249848b0((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(text, bVar, C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "PlainTextHeaderTestTag"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(118617111);
                C18465v0.m46468a(aVar.getText(), new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, "PlainTextHeaderTestTag"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wd2.m2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79306v2.m249851c0(aVar, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: a1 */
    public static final void m249846a1(AbstractC74583o abstractC74583o, C7976x0 c7976x0, C72193c c72193c, InterfaceC53449i1<Boolean> interfaceC53449i1, PricingCoachMarkTnlFields pricingCoachMarkTnlFields, boolean z14) {
        if (C36490a.m109012i(abstractC74583o, true)) {
            if (c7976x0.m32898t4() && c72193c != null) {
                InterfaceC53449i1<BannerState> interfaceC53449i1M225346a = c72193c.m225346a();
                String bannerText = pricingCoachMarkTnlFields.getBannerText();
                if (bannerText == null) {
                    bannerText = "";
                }
                interfaceC53449i1M225346a.setValue(new BannerState(bannerText, z14));
            }
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }
    }

    /* renamed from: b0 */
    public static final Unit m249848b0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241644j0(semantics, C77022g.INSTANCE.m241424a());
        return Unit.f159932a;
    }

    /* renamed from: b1 */
    public static final void m249849b1(final C7976x0 c7976x0, final LazyListState lazyListState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(419512478);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(c7976x0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(lazyListState) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(419512478, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.ScrollPropertiesListToTop (LodgingPropertyListingViewContainer.kt:1187)");
            }
            if (c7976x0.m32882n4()) {
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(-1283326510);
                boolean z14 = ((i15 & 14) == 4) | ((i15 & 112) == 32);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new u(c7976x0, lazyListState, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wd2.e2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79306v2.m249852c1(c7976x0, lazyListState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c0 */
    public static final Unit m249851c0(AbstractC7893e1.a aVar, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m249845a0(aVar, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: c1 */
    public static final Unit m249852c1(C7976x0 c7976x0, LazyListState lazyListState, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m249849b1(c7976x0, lazyListState, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0706  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:692:0x14f0  */
    /* JADX WARN: Removed duplicated region for block: B:694:0x1514  */
    /* JADX WARN: Removed duplicated region for block: B:696:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0155  */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v37 */
    /* renamed from: d0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249854d0(androidx.compose.p019ui.Modifier r88, @org.jetbrains.annotations.NotNull md0.ContextInput r89, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p325iv.PropertySearchQuery.Data>> r90, @org.jetbrains.annotations.NotNull final cd2.C7976x0 r91, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r92, final kotlin.OneKeyLoyaltyBannerInput r93, final br2.InterfaceC6925j r94, boolean r95, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r96, final boolean r97, final boolean r98, boolean r99, @org.jetbrains.annotations.NotNull final oe2.C57401h r100, kotlin.jvm.functions.Function0<kotlin.Unit> r101, kotlin.jvm.functions.Function3<? super ae2.C0709j1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r102, s72.UISPrimePageIdentity r103, md0.ak2 r104, td2.C72193c r105, androidx.compose.runtime.InterfaceC3048a r106, final int r107, final int r108, final int r109) {
        /*
            Method dump skipped, instructions count: 5404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79306v2.m249854d0(androidx.compose.ui.Modifier, md0.u40, n0.d3, cd2.x0, kotlin.jvm.functions.Function1, tp1.w0, br2.j, boolean, kotlin.jvm.functions.Function1, boolean, boolean, boolean, oe2.h, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, s72.s, md0.ak2, td2.c, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: d1 */
    public static final void m249855d1(LazyListState lazyListState, final C7976x0 c7976x0, final Function1<? super AbstractC7918j1, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final LazyListState lazyListState2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-412849701);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(lazyListState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c7976x0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            lazyListState2 = lazyListState;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-412849701, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.SearchResultStatePagination (LodgingPropertyListingViewContainer.kt:1224)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            final LodgingPaginationData lodgingPaginationDataM32828L3 = c7976x0.m32828L3();
            Integer triggerAfterPosition = lodgingPaginationDataM32828L3 != null ? lodgingPaginationDataM32828L3.getTriggerAfterPosition() : null;
            if (triggerAfterPosition == null) {
                lazyListState2 = lazyListState;
            } else {
                AbstractC75353l.a aVar = new AbstractC75353l.a(triggerAfterPosition.intValue());
                interfaceC3048aMo12172C.mo12271u(54241984);
                int i16 = i15 & 112;
                boolean z14 = i16 == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: wd2.z1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(C79306v2.m249858e1(c7976x0));
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(54243649);
                boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(lodgingPaginationDataM32828L3) | interfaceC3048aMo12172C.mo12203Q(tracking) | (i16 == 32);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: wd2.a2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C79306v2.m249861f1(function1, lodgingPaginationDataM32828L3, tracking, c7976x0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                lazyListState2 = lazyListState;
                C75351j.m236200i(lazyListState2, aVar, function0, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC75353l.a.f304388b << 3), 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wd2.b2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79306v2.m249864g1(lazyListState2, c7976x0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e0 */
    public static final float m249857e0(InterfaceC53426d3<Pair<Boolean, Boolean>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48246R3;
        interfaceC3048a.mo12271u(739580628);
        if (C3049b.m12463J()) {
            C3049b.m12472S(739580628, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PropertyListingViewContainer.getStickyHeaderElevation (LodgingPropertyListingViewContainer.kt:393)");
        }
        Pair<Boolean, Boolean> pairM249782A0 = m249782A0(interfaceC53426d3);
        boolean zBooleanValue = pairM249782A0.m122967a().booleanValue();
        boolean zBooleanValue2 = pairM249782A0.m122968b().booleanValue();
        if (zBooleanValue && zBooleanValue2) {
            interfaceC3048a.mo12271u(-493572714);
            fM48246R3 = C18518c.f60317a.m48262T3(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-493571050);
            fM48246R3 = C18518c.f60317a.m48246R3(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        float fM134769v = C76886c.m240889c(fM48246R3, C76914j.m240974n(300, 0, null, 6, null), null, null, interfaceC3048a, 48, 12).getValue().m134769v();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134769v;
    }

    /* renamed from: e1 */
    public static final boolean m249858e1(C7976x0 c7976x0) {
        return !c7976x0.m32818G3();
    }

    /* renamed from: f0 */
    public static final Unit m249860f0() {
        return Unit.f159932a;
    }

    /* renamed from: f1 */
    public static final Unit m249861f1(Function1 function1, LodgingPaginationData lodgingPaginationData, InterfaceC74590v interfaceC74590v, C7976x0 c7976x0) {
        function1.invoke(new AbstractC7918j1.s(true));
        function1.invoke(new AbstractC7918j1.x(lodgingPaginationData.getSize(), lodgingPaginationData.getStartingIndex()));
        C68042r.m213549l(interfaceC74590v, lodgingPaginationData.getAnalytics());
        c7976x0.m32819G4(null);
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final void m249863g0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: g1 */
    public static final Unit m249864g1(LazyListState lazyListState, C7976x0 c7976x0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m249855d1(lazyListState, c7976x0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Float m249866h0(InterfaceC53449i1<Float> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: h1 */
    public static final void m249867h1(Modifier modifier, @NotNull final String message, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2116348480);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(message) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(2116348480, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.SlimCoachMarkBanner (LodgingPropertyListingViewContainer.kt:1395)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Boolean boolValueOf = Boolean.valueOf(z14);
            interfaceC3048aMo12172C.mo12271u(-2041991);
            boolean zMo12203Q = ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new v(z14, interfaceC74590vM234673a, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i18 = (i16 >> 6) & 14;
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O, interfaceC3048aMo12172C, i18);
            C46459b c46459b = C46459b.f186405a;
            int i19 = C46459b.f186406b;
            C76969y1 c76969y1M240974n = C76914j.m240974n(0, 0, c46459b.m146332c(interfaceC3048aMo12172C, i19), 3, null);
            interfaceC3048aMo12172C.mo12271u(-2035078);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: wd2.h1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(C79306v2.m249870i1(((Integer) obj).intValue()));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC1840u abstractC1840uM6492F = C1836s.m6492F(c76969y1M240974n, (Function1) objMo12199O2);
            C76969y1 c76969y1M240974n2 = C76914j.m240974n(0, 0, c46459b.m146332c(interfaceC3048aMo12172C, i19), 3, null);
            interfaceC3048aMo12172C.mo12271u(-2029990);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: wd2.s1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(C79306v2.m249873j1(((Integer) obj).intValue()));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C1811f.m6367g(z14, null, abstractC1840uM6492F, C1836s.m6498L(c76969y1M240974n2, (Function1) objMo12199O3), null, C76975c.m241308e(1919155992, true, new w(modifier4, message), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, i18 | 196608, 18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wd2.d2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79306v2.m249876k1(modifier3, message, z14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i0 */
    public static final void m249869i0(InterfaceC53449i1<Float> interfaceC53449i1, Float f14) {
        interfaceC53449i1.setValue(f14);
    }

    /* renamed from: i1 */
    public static final int m249870i1(int i14) {
        return -i14;
    }

    /* renamed from: j0 */
    public static final int m249872j0(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: j1 */
    public static final int m249873j1(int i14) {
        return -i14;
    }

    /* renamed from: k0 */
    public static final void m249875k0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: k1 */
    public static final Unit m249876k1(Modifier modifier, String str, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m249867h1(modifier, str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final int m249878l0(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: l1 */
    public static final void m249879l1(final LazyListState lazyListState, final C29729c0 c29729c0, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(443531050);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(lazyListState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c29729c0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(443531050, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.UpdateSRPScrollState (LodgingPropertyListingViewContainer.kt:1203)");
            }
            if (!z14) {
                interfaceC3048aMo12172C.mo12271u(-1014270564);
                int i16 = i15 & 14;
                boolean z15 = (i16 == 4) | ((i15 & 112) == 32);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new x(lazyListState, c29729c0, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(lazyListState, (Function2) objMo12199O, interfaceC3048aMo12172C, i16);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wd2.c2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79306v2.m249882m1(lazyListState, c29729c0, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m0 */
    public static final void m249881m0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: m1 */
    public static final Unit m249882m1(LazyListState lazyListState, C29729c0 c29729c0, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m249879l1(lazyListState, c29729c0, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final Float m249884n0(InterfaceC53449i1<Float> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: n1 */
    public static final void m249885n1(@NotNull String text, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final String str;
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1894406172);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(text) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = text;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1894406172, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.WelcomeMessage (LodgingPropertyListingViewContainer.kt:1267)");
            }
            str = text;
            C18400a1.m45686b(str, AbstractC52077e.g.f208213b, C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "ListingWelcomeMessage"), 0.0f, 1, null), null, false, EnumC39133a.f151751i, null, 0, interfaceC3048aMo12172C, (i15 & 14) | 196992 | (AbstractC52077e.g.f208222k << 3), 216);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wd2.g2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79306v2.m249888o1(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o0 */
    public static final void m249887o0(InterfaceC53449i1<Float> interfaceC53449i1, Float f14) {
        interfaceC53449i1.setValue(f14);
    }

    /* renamed from: o1 */
    public static final Unit m249888o1(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m249885n1(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final float m249890p0(InterfaceC53449i1<Float> interfaceC53449i1) {
        return interfaceC53449i1.getValue().floatValue();
    }

    /* renamed from: q0 */
    public static final void m249893q0(InterfaceC53449i1<Float> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(Float.valueOf(f14));
    }

    /* renamed from: r0 */
    public static final Float m249896r0(InterfaceC53449i1<Float> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: s0 */
    public static final void m249899s0(InterfaceC53449i1<Float> interfaceC53449i1, Float f14) {
        interfaceC53449i1.setValue(f14);
    }

    /* renamed from: t0 */
    public static final int m249902t0(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: u0 */
    public static final boolean m249905u0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: v0 */
    public static final void m249908v0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: w0 */
    public static final String m249911w0() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: x0 */
    public static final InterfaceC53449i1 m249914x0(C7976x0 c7976x0) {
        return C53513x2.m167685f(Boolean.valueOf(c7976x0.m32863c5()), null, 2, null);
    }

    /* renamed from: y0 */
    public static final void m249917y0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: z0 */
    public static final Pair m249920z0(LazyListState lazyListState, InterfaceC53449i1 interfaceC53449i1) {
        InterfaceC2135l interfaceC2135l = (InterfaceC2135l) CollectionsKt.firstOrNull(lazyListState.m7718t().mo7673h());
        return new Pair(Boolean.valueOf(lazyListState.m7713o() > 10 && !((Boolean) interfaceC53449i1.getValue()).booleanValue()), Boolean.valueOf(Intrinsics.m123810e(interfaceC2135l != null ? interfaceC2135l.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String() : null, "LodgingStickyHeader")));
    }
}
