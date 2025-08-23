package com.expedia.bookings.androidcommon.searchentry;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aq2.C5079d;
import aq2.C5088m;
import com.expedia.bookings.androidcommon.action.DeepLinkAction;
import com.expedia.bookings.androidcommon.action.NavigateToActivitiesSRPAction;
import com.expedia.bookings.androidcommon.action.NavigateToCarsSRPAction;
import com.expedia.bookings.androidcommon.action.NavigateToCruiseSearchFormAction;
import com.expedia.bookings.androidcommon.action.NavigateToFlightsSRPAction;
import com.expedia.bookings.androidcommon.action.NavigateToLodgingSRPAction;
import com.expedia.bookings.androidcommon.action.NavigateToPackagesSRPAction;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.searchentry.SearchEntryLobBlockComposer;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.SearchEntryLobItem;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.p063eg.shareduicomponents.searchtools.forms.flights.model.FullScreenMode;
import db3.C21585p;
import dq2.ProductSelectorGridItem;
import dq2.ProductSelectorGridList;
import gq2.EnumC30575c;
import hq2.InterfaceC32732k;
import hq2.LodgingSearchFormPaddings;
import iq2.C35367n1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kd3.AbstractC40124b;
import kotlin.AbstractC88164e;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.C90464g;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.GridContext;
import lq2.InterfaceC45078k;
import lq2.PackageSearchFormPaddings;
import md0.ak2;
import md0.r73;
import md0.s73;
import mo2.ActivitySearchFormPaddings;
import mo2.InterfaceC52671d;
import mq2.C53048g0;
import mr1.C53094c;
import no2.C55756b0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import oo2.AbstractC58143i;
import oo2.C58144i0;
import oo2.CarsSearchFormPaddings;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import qo2.AbstractC62778b;
import qo2.C62786d1;
import ro2.FlightSearchFormPaddings;
import rz2.C66903q;
import s10.ProductSelectorQuery;
import tz2.InterfaceC74589u;
import uz2.EnumC76865f;
import vj0.InterfaceC77835d;
import wz2.EnumC81214a;
import xv3.AbstractC84089k2;
import xv3.C84060e1;

/* compiled from: SearchEntryLobBlockComposer.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010JE\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ;\u0010$\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0003¢\u0006\u0004\b\"\u0010#J9\u0010(\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0003¢\u0006\u0004\b(\u0010)J;\u0010,\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010!\u001a\u00020 2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0003¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020 H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u001bH\u0003¢\u0006\u0004\b1\u00102JG\u00109\u001a\u00020\u001b2\u0006\u00103\u001a\u00020\u00022\u0006\u00105\u001a\u0002042\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u001a062\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0015¢\u0006\u0004\b9\u0010:J-\u0010=\u001a\u00020\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0001¢\u0006\u0004\b;\u0010<J#\u0010@\u001a\u00020\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0001¢\u0006\u0004\b>\u0010?J#\u0010B\u001a\u00020\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0001¢\u0006\u0004\bA\u0010?J-\u0010F\u001a\u00020\u001b2\b\b\u0002\u0010C\u001a\u00020\u00172\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0001¢\u0006\u0004\bD\u0010EJ#\u0010H\u001a\u00020\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0001¢\u0006\u0004\bG\u0010?R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010IR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010JR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010KR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010LR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010MR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010N¨\u0006Q²\u0006\u000e\u0010P\u001a\u00020O8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/searchentry/SearchEntryLobBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/SearchEntryLobItem;", "Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorMapper;", "productSelectorMapper", "Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorActionFactory;", "actionFactory", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavLobProvider;", "lobProvider", "Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorHelper;", "productSelectorHelper", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItemFactory;", "globalNavItemFactory", "<init>", "(Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorMapper;Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorActionFactory;Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavLobProvider;Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorHelper;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItemFactory;)V", "Lzp2/e;", "result", "Ltz2/u;", "telemetryProvider", "Ll2/h;", CarouselElement.JSON_PROPERTY_HORIZONTAL_PADDING, "", "isSearchLocationPackagesBFFEnabled", "Lkotlin/Function1;", "", "", "onAction", "CondensedProductSelectorWithTabs-942rkJo", "(Lzp2/e;Ltz2/u;FZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "CondensedProductSelectorWithTabs", "Ldq2/f;", "fallbackProductSelectorItems", "ProductSelectorWithPictograms-6a0pyJM", "(Lzp2/e;Ldq2/f;FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "ProductSelectorWithPictograms", "", "Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItem;", "fallbackCondensedItems", "CondensedProductSelectorWithPictograms", "(Lzp2/e;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "ProductSelectorGrid-uFdPcIQ", "(Lzp2/e;FLdq2/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "ProductSelectorGrid", "createCondensedFallbackItems", "()Ljava/util/List;", "createProductSelectorFallbackItems", "()Ldq2/f;", "addDivider", "(Landroidx/compose/runtime/a;I)V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "additionalContextArgs", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/SearchEntryLobItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "LodgingSearchEntryForm$AndroidCommon_release", "(Ltz2/u;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "LodgingSearchEntryForm", "FlightSearchEntryForm$AndroidCommon_release", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "FlightSearchEntryForm", "CarsSearchEntryForm$AndroidCommon_release", "CarsSearchEntryForm", "isSearchLocationBFFPackages", "PackagesSearchEntryForm$AndroidCommon_release", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "PackagesSearchEntryForm", "ActivitySearchEntryForm$AndroidCommon_release", "ActivitySearchEntryForm", "Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorMapper;", "Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorActionFactory;", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavLobProvider;", "Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorHelper;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItemFactory;", "Lmd0/ak2;", "packageType", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class SearchEntryLobBlockComposer extends AbstractBlockComposer<SearchEntryLobItem> {
    public static final int $stable = 0;

    @NotNull
    private final ProductSelectorActionFactory actionFactory;

    @NotNull
    private final AppGlobalNavItemFactory globalNavItemFactory;

    @NotNull
    private final GlobalNavLobProvider lobProvider;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final ProductSelectorHelper productSelectorHelper;

    @NotNull
    private final ProductSelectorMapper productSelectorMapper;

    /* compiled from: SearchEntryLobBlockComposer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.androidcommon.searchentry.SearchEntryLobBlockComposer$Content$1 */
    public static final class C105311 implements Function3<AbstractC88164e, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ SearchEntryLobItem $block;
        final /* synthetic */ float $defaultHorizontalPadding;
        final /* synthetic */ float $defaultTopPadding;
        final /* synthetic */ List<AppGlobalNavItem> $fallbackCondensedItems;
        final /* synthetic */ ProductSelectorGridList $fallbackProductSelectorItems;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ Function1<Object, Unit> $onAction;
        final /* synthetic */ SearchEntryLobBlockComposer this$0;

        /* compiled from: SearchEntryLobBlockComposer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.bookings.androidcommon.searchentry.SearchEntryLobBlockComposer$Content$1$WhenMappings */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[r73.values().length];
                try {
                    iArr[r73.f198968g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[r73.f198972k.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[r73.f198969h.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public C105311(Modifier modifier, float f14, SearchEntryLobBlockComposer searchEntryLobBlockComposer, SearchEntryLobItem searchEntryLobItem, List<AppGlobalNavItem> list, Function1<Object, Unit> function1, ProductSelectorGridList productSelectorGridList, float f15) {
            this.$modifier = modifier;
            this.$defaultTopPadding = f14;
            this.this$0 = searchEntryLobBlockComposer;
            this.$block = searchEntryLobItem;
            this.$fallbackCondensedItems = list;
            this.$onAction = function1;
            this.$fallbackProductSelectorItems = productSelectorGridList;
            this.$defaultHorizontalPadding = f15;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(s73 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC88164e abstractC88164e, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(abstractC88164e, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(AbstractC88164e result, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(result, "result");
            int iMo12223a = interfaceC3048a.mo12223a();
            if ((i14 & 6) == 0) {
                i15 = i14 | ((i14 & 8) == 0 ? interfaceC3048a.mo12268t(result) : interfaceC3048a.mo12203Q(result) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(612029265, i15, -1, "com.expedia.bookings.androidcommon.searchentry.SearchEntryLobBlockComposer.Content.<anonymous> (SearchEntryLobBlockComposer.kt:95)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(this.$modifier, 0.0f, this.$defaultTopPadding, 0.0f, 0.0f, 13, null);
            SearchEntryLobBlockComposer searchEntryLobBlockComposer = this.this$0;
            SearchEntryLobItem searchEntryLobItem = this.$block;
            int i16 = i15;
            List<AppGlobalNavItem> list = this.$fallbackCondensedItems;
            Function1<Object, Unit> function1 = this.$onAction;
            ProductSelectorGridList productSelectorGridList = this.$fallbackProductSelectorItems;
            float f14 = this.$defaultHorizontalPadding;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
            interfaceC3048a.mo12271u(1774354652);
            boolean z14 = (result instanceof AbstractC88164e.b) && searchEntryLobBlockComposer.productFlavourFeatureConfig.isExpediaBrand() && searchEntryLobItem.isLastActivitySignalWarm();
            interfaceC3048a.mo12271u(334335770);
            if (z14) {
                Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                interfaceC3048a.mo12271u(334343134);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.searchentry.r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SearchEntryLobBlockComposer.C105311.invoke$lambda$2$lambda$1$lambda$0((s73) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C5079d.m24002d(modifierM7573h, null, null, (Function1) objMo12199O, interfaceC3048a, 3078, 4);
                interfaceC3048a.mo12237h(iMo12223a);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                    return;
                }
                return;
            }
            interfaceC3048a.mo12262r();
            ProductSelectorQuery.ProductSelector data = result.getData();
            r73 type = data != null ? data.getType() : null;
            int i17 = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i17 == 1) {
                interfaceC3048a.mo12271u(1774914387);
                searchEntryLobBlockComposer.CondensedProductSelectorWithPictograms(result, list, function1, interfaceC3048a, (i16 & 14) | AbstractC88164e.f364773b);
                interfaceC3048a.mo12262r();
            } else if (i17 == 2) {
                interfaceC3048a.mo12271u(1775295842);
                searchEntryLobBlockComposer.m279869ProductSelectorWithPictograms6a0pyJM(result, productSelectorGridList, f14, function1, interfaceC3048a, (i16 & 14) | AbstractC88164e.f364773b);
                interfaceC3048a.mo12262r();
            } else if (i17 != 3) {
                interfaceC3048a.mo12271u(1776348044);
                searchEntryLobBlockComposer.m279868ProductSelectorGriduFdPcIQ(result, f14, productSelectorGridList, function1, interfaceC3048a, AbstractC88164e.f364773b | (i16 & 14));
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1775768096);
                searchEntryLobBlockComposer.m279867CondensedProductSelectorWithTabs942rkJo(result, searchEntryLobItem.getTelemetryProvider(), f14, searchEntryLobItem.isSearchLocationPackagesBFFEnabled(), function1, interfaceC3048a, (i16 & 14) | AbstractC88164e.f364773b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public SearchEntryLobBlockComposer(@NotNull ProductSelectorMapper productSelectorMapper, @NotNull ProductSelectorActionFactory actionFactory, @NotNull GlobalNavLobProvider lobProvider, @NotNull ProductSelectorHelper productSelectorHelper, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull AppGlobalNavItemFactory globalNavItemFactory) {
        Intrinsics.checkNotNullParameter(productSelectorMapper, "productSelectorMapper");
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        Intrinsics.checkNotNullParameter(lobProvider, "lobProvider");
        Intrinsics.checkNotNullParameter(productSelectorHelper, "productSelectorHelper");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(globalNavItemFactory, "globalNavItemFactory");
        this.productSelectorMapper = productSelectorMapper;
        this.actionFactory = actionFactory;
        this.lobProvider = lobProvider;
        this.productSelectorHelper = productSelectorHelper;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.globalNavItemFactory = globalNavItemFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActivitySearchEntryForm$lambda$29$lambda$28(Function1 function1, InterfaceC52671d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof InterfaceC52671d.OnNewSearchParams) {
            function1.invoke(new NavigateToActivitiesSRPAction(((InterfaceC52671d.OnNewSearchParams) it).getSearchParams()));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActivitySearchEntryForm$lambda$30(SearchEntryLobBlockComposer searchEntryLobBlockComposer, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        searchEntryLobBlockComposer.ActivitySearchEntryForm$AndroidCommon_release(function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarsSearchEntryForm$lambda$20$lambda$19(Function1 function1, AbstractC58143i it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC58143i.a) {
            function1.invoke(new NavigateToCarsSRPAction(((AbstractC58143i.a) it).getCarsSearchParams()));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarsSearchEntryForm$lambda$21(SearchEntryLobBlockComposer searchEntryLobBlockComposer, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        searchEntryLobBlockComposer.CarsSearchEntryForm$AndroidCommon_release(function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void CondensedProductSelectorWithPictograms(final AbstractC88164e abstractC88164e, final List<AppGlobalNavItem> list, final Function1<Object, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1900373861);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC88164e) : interfaceC3048aMo12172C.mo12203Q(abstractC88164e) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(this) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1900373861, i15, -1, "com.expedia.bookings.androidcommon.searchentry.SearchEntryLobBlockComposer.CondensedProductSelectorWithPictograms (SearchEntryLobBlockComposer.kt:254)");
            }
            ProductSelectorQuery.ProductSelector data = abstractC88164e.getData();
            List<AppGlobalNavItem> listMapToAppGlobalNavItems = data != null ? this.productSelectorMapper.mapToAppGlobalNavItems(data, true) : null;
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            List<AppGlobalNavItem> list2 = abstractC88164e instanceof AbstractC88164e.b ? null : listMapToAppGlobalNavItems == null ? list : listMapToAppGlobalNavItems;
            interfaceC3048aMo12172C.mo12271u(533389224);
            boolean z14 = ((i15 & 896) == 256) | ((i15 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.searchentry.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SearchEntryLobBlockComposer.CondensedProductSelectorWithPictograms$lambda$9$lambda$8(function1, this, (s73) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C5079d.m24002d(modifierM7573h, list2, null, (Function1) objMo12199O, interfaceC3048aMo12172C, 6, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.searchentry.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchEntryLobBlockComposer.CondensedProductSelectorWithPictograms$lambda$10(this.f47928d, abstractC88164e, list, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CondensedProductSelectorWithPictograms$lambda$10(SearchEntryLobBlockComposer searchEntryLobBlockComposer, AbstractC88164e abstractC88164e, List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        searchEntryLobBlockComposer.CondensedProductSelectorWithPictograms(abstractC88164e, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CondensedProductSelectorWithPictograms$lambda$9$lambda$8(Function1 function1, SearchEntryLobBlockComposer searchEntryLobBlockComposer, s73 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(searchEntryLobBlockComposer.actionFactory.lobAction(it));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: CondensedProductSelectorWithTabs-942rkJo, reason: not valid java name */
    public final void m279867CondensedProductSelectorWithTabs942rkJo(final AbstractC88164e abstractC88164e, final InterfaceC74589u interfaceC74589u, final float f14, final boolean z14, final Function1<Object, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC74589u interfaceC74589u2;
        InterfaceC3048a interfaceC3048a2;
        final SearchEntryLobBlockComposer searchEntryLobBlockComposer = this;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-221092192);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC88164e) : interfaceC3048aMo12172C.mo12203Q(abstractC88164e) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            interfaceC74589u2 = interfaceC74589u;
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u2) ? 32 : 16;
        } else {
            interfaceC74589u2 = interfaceC74589u;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(searchEntryLobBlockComposer) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-221092192, i15, -1, "com.expedia.bookings.androidcommon.searchentry.SearchEntryLobBlockComposer.CondensedProductSelectorWithTabs (SearchEntryLobBlockComposer.kt:159)");
            }
            List<AppGlobalNavItem> listCreateCondensedFallbackItems = searchEntryLobBlockComposer.createCondensedFallbackItems();
            interfaceC3048aMo12172C.mo12271u(-1695280032);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(s73.f199654l, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            interfaceC3048aMo12172C.mo12271u(-1695275412);
            boolean z15 = (57344 & i15) == 16384;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.bookings.androidcommon.searchentry.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SearchEntryLobBlockComposer.CondensedProductSelectorWithTabs_942rkJo$lambda$2$lambda$1(interfaceC53449i1, function1, (C53094c) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function1 function12 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12197N(-780939221);
            Unit unit = Unit.f159932a;
            AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
            interfaceC3048aMo12172C.mo12197N(-1623276805);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(abstractC84089k2M264496c) | interfaceC3048aMo12172C.mo12268t(null) | interfaceC3048aMo12172C.mo12268t(function12);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new C10530xf26446cc(interfaceC77835d, abstractC84089k2M264496c, null, function12, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12221Z();
            ProductSelectorQuery.ProductSelector data = abstractC88164e.getData();
            List<AppGlobalNavItem> listMapToAppGlobalNavItems = data != null ? searchEntryLobBlockComposer.productSelectorMapper.mapToAppGlobalNavItems(data, true) : null;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            InterfaceC2006f1 interfaceC2006f1M7342e = C1998d1.m7342e(c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 10, null);
            List<AppGlobalNavItem> list = listMapToAppGlobalNavItems;
            InterfaceC2006f1 interfaceC2006f1M7340c = C1998d1.m7340c(c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 2, null);
            InterfaceC2006f1 interfaceC2006f1M7342e2 = C1998d1.m7342e(c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 10, null);
            InterfaceC2006f1 interfaceC2006f1M7339b = C1998d1.m7339b(c18518c.m48215N4(interfaceC3048aMo12172C, i16), c18518c.m48143E4(interfaceC3048aMo12172C, i16));
            InterfaceC2006f1 interfaceC2006f1M7342e3 = C1998d1.m7342e(c18518c.m48143E4(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48143E4(interfaceC3048aMo12172C, i16), c18518c.m48183J4(interfaceC3048aMo12172C, i16), 2, null);
            AbstractC40124b.e eVar = AbstractC40124b.e.f156120f;
            C5088m.m24034d(null, abstractC88164e instanceof AbstractC88164e.b ? null : list == null ? listCreateCondensedFallbackItems : list, null, interfaceC2006f1M7339b, interfaceC2006f1M7342e3, interfaceC2006f1M7340c, interfaceC2006f1M7342e, interfaceC2006f1M7342e2, (s73) interfaceC53449i1.getValue(), eVar, null, interfaceC3048aMo12172C, AbstractC40124b.e.f156121g << 27, 0, 1029);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            final InterfaceC74589u interfaceC74589u3 = interfaceC74589u2;
            Function2<InterfaceC3048a, Integer, Unit> function2 = new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.searchentry.SearchEntryLobBlockComposer$CondensedProductSelectorWithTabs$2

                /* compiled from: SearchEntryLobBlockComposer.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[s73.values().length];
                        try {
                            iArr[s73.f199654l.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[s73.f199653k.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[s73.f199650h.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        try {
                            iArr[s73.f199655m.ordinal()] = 4;
                        } catch (NoSuchFieldError unused4) {
                        }
                        try {
                            iArr[s73.f199649g.ordinal()] = 5;
                        } catch (NoSuchFieldError unused5) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a3, int i17) {
                    InterfaceC3048a interfaceC3048a4;
                    if ((i17 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1409741626, i17, -1, "com.expedia.bookings.androidcommon.searchentry.SearchEntryLobBlockComposer.CondensedProductSelectorWithTabs.<anonymous> (SearchEntryLobBlockComposer.kt:197)");
                    }
                    Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, f14, 0.0f, 2, null);
                    InterfaceC53449i1<s73> interfaceC53449i12 = interfaceC53449i1;
                    SearchEntryLobBlockComposer searchEntryLobBlockComposer2 = searchEntryLobBlockComposer;
                    InterfaceC74589u interfaceC74589u4 = interfaceC74589u3;
                    Function1<Object, Unit> function13 = function1;
                    boolean z16 = z14;
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a3, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048a3, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a3.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a3, modifierM7350m);
                    InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                    if (interfaceC3048a3.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a3.mo12250n();
                    if (interfaceC3048a3.getInserting()) {
                        interfaceC3048a3.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048a3.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a3);
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    int i18 = WhenMappings.$EnumSwitchMapping$0[interfaceC53449i12.getValue().ordinal()];
                    if (i18 == 1) {
                        interfaceC3048a4 = interfaceC3048a3;
                        interfaceC3048a4.mo12271u(396862378);
                        searchEntryLobBlockComposer2.LodgingSearchEntryForm$AndroidCommon_release(interfaceC74589u4, function13, interfaceC3048a4, 0);
                        interfaceC3048a4.mo12262r();
                    } else if (i18 == 2) {
                        interfaceC3048a4 = interfaceC3048a3;
                        interfaceC3048a4.mo12271u(397120763);
                        searchEntryLobBlockComposer2.FlightSearchEntryForm$AndroidCommon_release(function13, interfaceC3048a4, 0);
                        interfaceC3048a4.mo12262r();
                    } else if (i18 == 3) {
                        interfaceC3048a4 = interfaceC3048a3;
                        interfaceC3048a4.mo12271u(397206013);
                        searchEntryLobBlockComposer2.CarsSearchEntryForm$AndroidCommon_release(function13, interfaceC3048a4, 0);
                        interfaceC3048a4.mo12262r();
                    } else if (i18 != 4) {
                        if (i18 != 5) {
                            interfaceC3048a3.mo12271u(397652444);
                            interfaceC3048a3.mo12262r();
                        } else {
                            interfaceC3048a3.mo12271u(397588057);
                            searchEntryLobBlockComposer2.ActivitySearchEntryForm$AndroidCommon_release(function13, interfaceC3048a3, 0);
                            interfaceC3048a3.mo12262r();
                        }
                        interfaceC3048a4 = interfaceC3048a3;
                    } else {
                        interfaceC3048a3.mo12271u(397299726);
                        interfaceC3048a4 = interfaceC3048a3;
                        searchEntryLobBlockComposer2.PackagesSearchEntryForm$AndroidCommon_release(z16, function13, interfaceC3048a4, 0, 0);
                        interfaceC3048a4.mo12262r();
                    }
                    interfaceC3048a4.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            };
            searchEntryLobBlockComposer = searchEntryLobBlockComposer;
            kotlin.Function0.m31516e(C76975c.m241308e(1409741626, true, function2, interfaceC3048a2, 54), interfaceC3048a2, 6);
            searchEntryLobBlockComposer.addDivider(interfaceC3048a2, (i15 >> 15) & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.searchentry.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchEntryLobBlockComposer.CondensedProductSelectorWithTabs_942rkJo$lambda$4(this.f47913d, abstractC88164e, interfaceC74589u, f14, z14, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CondensedProductSelectorWithTabs_942rkJo$lambda$2$lambda$1(InterfaceC53449i1 interfaceC53449i1, Function1 function1, C53094c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it.getTopic());
        if (interfaceC53449i1.getValue() == s73.f199651i) {
            function1.invoke(NavigateToCruiseSearchFormAction.INSTANCE);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CondensedProductSelectorWithTabs_942rkJo$lambda$4(SearchEntryLobBlockComposer searchEntryLobBlockComposer, AbstractC88164e abstractC88164e, InterfaceC74589u interfaceC74589u, float f14, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        searchEntryLobBlockComposer.m279867CondensedProductSelectorWithTabs942rkJo(abstractC88164e, interfaceC74589u, f14, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightSearchEntryForm$lambda$17$lambda$16(Function1 function1, AbstractC62778b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC62778b.f) {
            function1.invoke(new NavigateToFlightsSRPAction(((AbstractC62778b.f) it).getFlightSRPParams()));
        }
        if (it instanceof AbstractC62778b.g) {
            function1.invoke(new DeepLinkAction(((AbstractC62778b.g) it).getSuggestionLink().getValue(), new SDUIAnalytics("", "", (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null)));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightSearchEntryForm$lambda$18(SearchEntryLobBlockComposer searchEntryLobBlockComposer, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        searchEntryLobBlockComposer.FlightSearchEntryForm$AndroidCommon_release(function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LodgingSearchEntryForm$lambda$14$lambda$13(Function1 function1, InterfaceC32732k it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof InterfaceC32732k.OnSearch) {
            function1.invoke(new NavigateToLodgingSRPAction(((InterfaceC32732k.OnSearch) it).getSearchParams()));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LodgingSearchEntryForm$lambda$15(SearchEntryLobBlockComposer searchEntryLobBlockComposer, InterfaceC74589u interfaceC74589u, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        searchEntryLobBlockComposer.LodgingSearchEntryForm$AndroidCommon_release(interfaceC74589u, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final ak2 PackagesSearchEntryForm$lambda$23(InterfaceC53449i1<ak2> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesSearchEntryForm$lambda$26$lambda$25(Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC45078k it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof InterfaceC45078k.OnPackageTypeChanged) {
            ak2 packageType = ((InterfaceC45078k.OnPackageTypeChanged) it).getPackageType();
            if (packageType == null) {
                packageType = ak2.f187879h;
            }
            interfaceC53449i1.setValue(packageType);
        } else if (it instanceof InterfaceC45078k.c) {
            function1.invoke(new NavigateToPackagesSRPAction(((InterfaceC45078k.c) it).getSearchParams()));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesSearchEntryForm$lambda$27(SearchEntryLobBlockComposer searchEntryLobBlockComposer, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        searchEntryLobBlockComposer.PackagesSearchEntryForm$AndroidCommon_release(z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ProductSelectorGrid-uFdPcIQ, reason: not valid java name */
    public final void m279868ProductSelectorGriduFdPcIQ(final AbstractC88164e abstractC88164e, final float f14, final ProductSelectorGridList productSelectorGridList, final Function1<Object, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float f15;
        ProductSelectorGridList productSelectorGridList2;
        Function1<Object, Unit> function12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-992950277);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC88164e) : interfaceC3048aMo12172C.mo12203Q(abstractC88164e) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            f15 = f14;
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? 32 : 16;
        } else {
            f15 = f14;
        }
        if ((i14 & 384) == 0) {
            productSelectorGridList2 = productSelectorGridList;
            i15 |= interfaceC3048aMo12172C.mo12268t(productSelectorGridList2) ? 256 : 128;
        } else {
            productSelectorGridList2 = productSelectorGridList;
        }
        if ((i14 & 3072) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 2048 : 1024;
        } else {
            function12 = function1;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(this) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-992950277, i15, -1, "com.expedia.bookings.androidcommon.searchentry.SearchEntryLobBlockComposer.ProductSelectorGrid (SearchEntryLobBlockComposer.kt:273)");
            }
            ProductSelectorQuery.ProductSelector data = abstractC88164e.getData();
            C53482q.m167585a(C21585p.m63428i().m167645d(new GridContext(3, 0, 0.0f, C18518c.f60317a.m48231P4(interfaceC3048aMo12172C, C18518c.f60318b), 6, null)), C76975c.m241308e(-406947013, true, new SearchEntryLobBlockComposer$ProductSelectorGrid$1(f15, abstractC88164e, data != null ? this.productSelectorMapper.mapToGridList(data, false) : null, productSelectorGridList2, function12, this), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.searchentry.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchEntryLobBlockComposer.ProductSelectorGrid_uFdPcIQ$lambda$12(this.f47950d, abstractC88164e, f14, productSelectorGridList, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductSelectorGrid_uFdPcIQ$lambda$12(SearchEntryLobBlockComposer searchEntryLobBlockComposer, AbstractC88164e abstractC88164e, float f14, ProductSelectorGridList productSelectorGridList, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        searchEntryLobBlockComposer.m279868ProductSelectorGriduFdPcIQ(abstractC88164e, f14, productSelectorGridList, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ProductSelectorWithPictograms-6a0pyJM, reason: not valid java name */
    public final void m279869ProductSelectorWithPictograms6a0pyJM(final AbstractC88164e abstractC88164e, final ProductSelectorGridList productSelectorGridList, final float f14, final Function1<Object, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ProductSelectorGridList productSelectorGridList2;
        float f15;
        Function1<Object, Unit> function12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(799319768);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC88164e) : interfaceC3048aMo12172C.mo12203Q(abstractC88164e) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            productSelectorGridList2 = productSelectorGridList;
            i15 |= interfaceC3048aMo12172C.mo12268t(productSelectorGridList2) ? 32 : 16;
        } else {
            productSelectorGridList2 = productSelectorGridList;
        }
        if ((i14 & 384) == 0) {
            f15 = f14;
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? 256 : 128;
        } else {
            f15 = f14;
        }
        if ((i14 & 3072) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 2048 : 1024;
        } else {
            function12 = function1;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(this) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(799319768, i15, -1, "com.expedia.bookings.androidcommon.searchentry.SearchEntryLobBlockComposer.ProductSelectorWithPictograms (SearchEntryLobBlockComposer.kt:228)");
            }
            ProductSelectorQuery.ProductSelector data = abstractC88164e.getData();
            C53482q.m167585a(C21585p.m63428i().m167645d(new GridContext(3, 0, 0.0f, C18518c.f60317a.m48231P4(interfaceC3048aMo12172C, C18518c.f60318b), 6, null)), C76975c.m241308e(1887128088, true, new SearchEntryLobBlockComposer$ProductSelectorWithPictograms$1(f15, abstractC88164e, data != null ? this.productSelectorMapper.mapToGridList(data, true) : null, productSelectorGridList2, function12, this), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.searchentry.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchEntryLobBlockComposer.ProductSelectorWithPictograms_6a0pyJM$lambda$6(this.f47944d, abstractC88164e, productSelectorGridList, f14, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductSelectorWithPictograms_6a0pyJM$lambda$6(SearchEntryLobBlockComposer searchEntryLobBlockComposer, AbstractC88164e abstractC88164e, ProductSelectorGridList productSelectorGridList, float f14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        searchEntryLobBlockComposer.m279869ProductSelectorWithPictograms6a0pyJM(abstractC88164e, productSelectorGridList, f14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void addDivider(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1450516379);
        if ((i14 & 1) == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1450516379, i14, -1, "com.expedia.bookings.androidcommon.searchentry.SearchEntryLobBlockComposer.addDivider (SearchEntryLobBlockComposer.kt:417)");
            }
            C18452r.m46347a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.searchentry.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchEntryLobBlockComposer.addDivider$lambda$34(this.f47942d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addDivider$lambda$34(SearchEntryLobBlockComposer searchEntryLobBlockComposer, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        searchEntryLobBlockComposer.addDivider(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final List<AppGlobalNavItem> createCondensedFallbackItems() {
        List<LineOfBusiness> listLobs = this.lobProvider.lobs();
        AppGlobalNavItemFactory appGlobalNavItemFactory = this.globalNavItemFactory;
        ArrayList<AppGlobalNavItem> arrayList = new ArrayList(C41064g.m123540y(listLobs, 10));
        Iterator<T> it = listLobs.iterator();
        while (it.hasNext()) {
            arrayList.add(appGlobalNavItemFactory.globalNavItem((LineOfBusiness) it.next()));
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (AppGlobalNavItem appGlobalNavItem : arrayList) {
            arrayList2.add(AppGlobalNavItem.copy$default(appGlobalNavItem, this.productSelectorHelper.overrideIntIconToken(appGlobalNavItem.getType()), null, null, null, 14, null));
        }
        return arrayList2;
    }

    private final ProductSelectorGridList createProductSelectorFallbackItems() {
        List<LineOfBusiness> listLobs = this.lobProvider.lobs();
        AppGlobalNavItemFactory appGlobalNavItemFactory = this.globalNavItemFactory;
        ArrayList<ProductSelectorGridItem> arrayList = new ArrayList(C41064g.m123540y(listLobs, 10));
        Iterator<T> it = listLobs.iterator();
        while (it.hasNext()) {
            arrayList.add(appGlobalNavItemFactory.productSelector((LineOfBusiness) it.next()));
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (ProductSelectorGridItem productSelectorGridItem : arrayList) {
            arrayList2.add(ProductSelectorGridItem.m67303b(productSelectorGridItem, this.productSelectorHelper.overrideIconTokenIfShould(productSelectorGridItem.getIconToken(), productSelectorGridItem.getType()), null, null, null, this.productFlavourFeatureConfig.isExpediaBrand(), null, 46, null));
        }
        return new ProductSelectorGridList(arrayList2);
    }

    public final void ActivitySearchEntryForm$AndroidCommon_release(@NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(706527195);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(706527195, i15, -1, "com.expedia.bookings.androidcommon.searchentry.SearchEntryLobBlockComposer.ActivitySearchEntryForm (SearchEntryLobBlockComposer.kt:382)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            ActivitySearchFormPaddings activitySearchFormPaddings = new ActivitySearchFormPaddings(C1998d1.m7342e(0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), C1998d1.m7340c(0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 1, null), C1998d1.m7342e(0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null));
            interfaceC3048aMo12172C.mo12271u(-822564454);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.searchentry.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SearchEntryLobBlockComposer.ActivitySearchEntryForm$lambda$29$lambda$28(onAction, (InterfaceC52671d) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C55756b0.m173951g(null, null, false, null, false, null, activitySearchFormPaddings, (Function1) objMo12199O, interfaceC3048aMo12172C, (ActivitySearchFormPaddings.f210823e << 18) | 24576, 47);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.searchentry.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchEntryLobBlockComposer.ActivitySearchEntryForm$lambda$30(this.f47925d, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void CarsSearchEntryForm$AndroidCommon_release(@NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1623178955);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1623178955, i15, -1, "com.expedia.bookings.androidcommon.searchentry.SearchEntryLobBlockComposer.CarsSearchEntryForm (SearchEntryLobBlockComposer.kt:339)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            CarsSearchFormPaddings carsSearchFormPaddings = new CarsSearchFormPaddings(C1998d1.m7342e(0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), C1998d1.m7340c(0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 1, null));
            interfaceC3048aMo12172C.mo12271u(1754054216);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.searchentry.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SearchEntryLobBlockComposer.CarsSearchEntryForm$lambda$20$lambda$19(onAction, (AbstractC58143i) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C58144i0.m181940z(null, null, null, null, false, false, null, null, carsSearchFormPaddings, null, (Function1) objMo12199O, interfaceC3048aMo12172C, (CarsSearchFormPaddings.f231278d << 24) | 24576, 0, 751);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.searchentry.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchEntryLobBlockComposer.CarsSearchEntryForm$lambda$21(this.f47939d, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((SearchEntryLobItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public final void FlightSearchEntryForm$AndroidCommon_release(@NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(233569754);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(233569754, i15, -1, "com.expedia.bookings.androidcommon.searchentry.SearchEntryLobBlockComposer.FlightSearchEntryForm (SearchEntryLobBlockComposer.kt:318)");
            }
            int i16 = i15;
            FullScreenMode.Off off = FullScreenMode.Off.f46121d;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            FlightSearchFormPaddings flightSearchFormPaddings = new FlightSearchFormPaddings(C1998d1.m7342e(0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), C1998d1.m7340c(0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 1, null));
            interfaceC3048aMo12172C.mo12271u(-1314346886);
            boolean z14 = (i16 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.searchentry.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SearchEntryLobBlockComposer.FlightSearchEntryForm$lambda$17$lambda$16(onAction, (AbstractC62778b) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C62786d1.m195643j0(null, off, null, false, false, false, null, false, null, flightSearchFormPaddings, null, null, true, (Function1) objMo12199O, interfaceC3048a2, (FullScreenMode.Off.f46122e << 3) | 12582912 | (FlightSearchFormPaddings.f264206d << 27), 384, 3453);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.searchentry.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchEntryLobBlockComposer.FlightSearchEntryForm$lambda$18(this.f47921d, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void LodgingSearchEntryForm$AndroidCommon_release(final InterfaceC74589u interfaceC74589u, @NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1131937528);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1131937528, i15, -1, "com.expedia.bookings.androidcommon.searchentry.SearchEntryLobBlockComposer.LodgingSearchEntryForm (SearchEntryLobBlockComposer.kt:298)");
            }
            List listM123518e = C41062e.m123518e("PREFILL_PROPERTY_NAME");
            EnumC30575c enumC30575c = EnumC30575c.f114241d;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            LodgingSearchFormPaddings lodgingSearchFormPaddings = new LodgingSearchFormPaddings(C1998d1.m7342e(0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), C1998d1.m7340c(0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 1, null));
            interfaceC3048aMo12172C.mo12271u(-1613504714);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.searchentry.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SearchEntryLobBlockComposer.LodgingSearchEntryForm$lambda$14$lambda$13(onAction, (InterfaceC32732k) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C35367n1.m105659t(null, null, listM123518e, null, false, false, null, false, false, null, false, interfaceC74589u, enumC30575c, false, false, false, null, (Function1) objMo12199O, 0, null, lodgingSearchFormPaddings, interfaceC3048a2, 24960, ((i15 << 3) & 112) | 196992, LodgingSearchFormPaddings.f123155d, 878571);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.searchentry.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchEntryLobBlockComposer.LodgingSearchEntryForm$lambda$15(this.f47934d, interfaceC74589u, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void PackagesSearchEntryForm$AndroidCommon_release(boolean z14, @NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        boolean z15;
        int i16;
        final boolean z16;
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1145437081);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            z15 = z14;
        } else if ((i14 & 6) == 0) {
            z15 = z14;
            i16 = i14 | (interfaceC3048aMo12172C.mo12274v(z15) ? 4 : 2);
        } else {
            z15 = z14;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z16 = z15;
        } else {
            boolean z17 = i17 != 0 ? false : z15;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1145437081, i16, -1, "com.expedia.bookings.androidcommon.searchentry.SearchEntryLobBlockComposer.PackagesSearchEntryForm (SearchEntryLobBlockComposer.kt:359)");
            }
            interfaceC3048aMo12172C.mo12271u(894619291);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(ak2.f187879h, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            ak2 ak2VarPackagesSearchEntryForm$lambda$23 = PackagesSearchEntryForm$lambda$23(interfaceC53449i1);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            PackageSearchFormPaddings packageSearchFormPaddings = new PackageSearchFormPaddings(C1998d1.m7342e(0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), C1998d1.m7340c(0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i18), 1, null), C1998d1.m7342e(0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), C1998d1.m7342e(0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), 0.0f, 16, null);
            interfaceC3048aMo12172C.mo12271u(894638777);
            boolean z18 = (i16 & 112) == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z18 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.bookings.androidcommon.searchentry.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SearchEntryLobBlockComposer.PackagesSearchEntryForm$lambda$26$lambda$25(onAction, interfaceC53449i1, (InterfaceC45078k) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C53048g0.m166591i(null, null, ak2VarPackagesSearchEntryForm$lambda$23, false, false, null, false, z17, null, packageSearchFormPaddings, (Function1) objMo12199O2, interfaceC3048aMo12172C, ((i16 << 21) & 29360128) | 1572864 | (PackageSearchFormPaddings.f181041g << 27), 0, 315);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            z16 = z17;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.searchentry.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchEntryLobBlockComposer.PackagesSearchEntryForm$lambda$27(this.f47906d, z16, onAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public void Content(@NotNull SearchEntryLobItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(1971080532);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1971080532, i14, -1, "com.expedia.bookings.androidcommon.searchentry.SearchEntryLobBlockComposer.Content (SearchEntryLobBlockComposer.kt:85)");
        }
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        float fM48128C5 = c18518c.m48128C5(interfaceC3048a, i15);
        float fM48144E5 = c18518c.m48144E5(interfaceC3048a, i15);
        List<AppGlobalNavItem> listCreateCondensedFallbackItems = createCondensedFallbackItems();
        ProductSelectorGridList productSelectorGridListCreateProductSelectorFallbackItems = createProductSelectorFallbackItems();
        C90464g.m277437b(C76975c.m241308e(612029265, true, new C105311(modifier, fM48128C5, this, block, listCreateCondensedFallbackItems, onAction, productSelectorGridListCreateProductSelectorFallbackItems, fM48144E5), interfaceC3048a, 54), EnumC81214a.f335354d, EnumC76865f.f311915g, interfaceC3048a, 438, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
