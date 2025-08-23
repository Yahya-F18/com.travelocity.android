package com.expedia.search.p140ui.blockcomposer;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.NavigateToLodgingSRPAction;
import com.expedia.bookings.androidcommon.action.StorefrontAction;
import com.expedia.bookings.androidcommon.globalnav.LoyaltyOneKeyCashConfigFactory;
import com.expedia.bookings.androidcommon.searchentry.AppGlobalNavItemFactory;
import com.expedia.bookings.androidcommon.searchentry.GlobalNavLobProvider;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.GlobalNavHeaderWithFocusedSearchEntryItem;
import com.expedia.bookings.androidcommon.uilistitem.LocationInfoItem;
import com.expedia.bookings.androidcommon.uilistitem.WarmStartNameItem;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.search.p140ui.blockcomposer.GlobalNavWithFocusedSearchEntryComposer;
import com.expedia.search.utils.PreSearchFormHelper;
import com.expedia.search.utils.SearchBottomNavigationBarVisibilityListener;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormParamsManager;
import com.expedia.search.utils.SearchFormParamsManagerKt;
import com.expediagroup.egds.tokens.C18518c;
import cq2.C20524c;
import defpackage.C26149f0;
import e72.C24299f;
import gq2.EnumC30575c;
import hq2.C32735n;
import hq2.InterfaceC32732k;
import hq2.InterfaceC32736o;
import hq2.LodgingSupportFallbackConfig;
import hz2.C33416e;
import iq2.C35367n1;
import iq2.EnumC35389v;
import iq2.EnumC35392w;
import java.util.List;
import java.util.Map;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53481p2;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53439g1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.PropertySearchCriteriaInput;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42769r;
import p658v0.C76975c;
import p709wm.GeoLocationQuery;
import tp2.C73920v;
import tz2.InterfaceC74589u;
import v62.EnumC77319b;
import v62.LoyaltyOneKeyCashConfig;

/* compiled from: GlobalNavWithFocusedSearchEntryComposer.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00022\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0003¢\u0006\u0004\b\u001c\u0010\u001dJG\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001e2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00170 2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0015¢\u0006\u0004\b\u001a\u0010#R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010$R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010&R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010'R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010(R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010)R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010*¨\u0006/²\u0006\u000e\u0010,\u001a\u0004\u0018\u00010+8\nX\u008a\u0084\u0002²\u0006\u0010\u0010.\u001a\u0004\u0018\u00010-8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/search/ui/blockcomposer/GlobalNavWithFocusedSearchEntryComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderWithFocusedSearchEntryItem;", "Landroid/app/Activity;", "activity", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormParamsManager;", "searchFormParamsManager", "Lcom/expedia/search/utils/PreSearchFormHelper;", "preSearchFormHelper", "Lcom/expedia/bookings/androidcommon/globalnav/LoyaltyOneKeyCashConfigFactory;", "loyaltyOneKeyCashConfigFactory", "Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItemFactory;", "navItemFactory", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavLobProvider;", "lobsProvider", "<init>", "(Landroid/app/Activity;Lcom/expedia/search/utils/SearchFormHelper;Lcom/expedia/search/utils/SearchFormParamsManager;Lcom/expedia/search/utils/PreSearchFormHelper;Lcom/expedia/bookings/androidcommon/globalnav/LoyaltyOneKeyCashConfigFactory;Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItemFactory;Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavLobProvider;)V", "block", "", "componentBottomLocation", "Lkotlin/Function1;", "", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderWithFocusedSearchEntryItem;JLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "SearchFormContent", "(Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderWithFocusedSearchEntryItem;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "additionalContextArgs", "(Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderWithFocusedSearchEntryItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroid/app/Activity;", "Lcom/expedia/search/utils/SearchFormHelper;", "Lcom/expedia/search/utils/SearchFormParamsManager;", "Lcom/expedia/search/utils/PreSearchFormHelper;", "Lcom/expedia/bookings/androidcommon/globalnav/LoyaltyOneKeyCashConfigFactory;", "Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItemFactory;", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavLobProvider;", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "searchCriteriaInput", "Lmd0/w23;", "preSearchCriteriaInput", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class GlobalNavWithFocusedSearchEntryComposer extends AbstractBlockComposer<GlobalNavHeaderWithFocusedSearchEntryItem> {
    public static final int $stable = 0;

    @NotNull
    private final Activity activity;

    @NotNull
    private final GlobalNavLobProvider lobsProvider;

    @NotNull
    private final LoyaltyOneKeyCashConfigFactory loyaltyOneKeyCashConfigFactory;

    @NotNull
    private final AppGlobalNavItemFactory navItemFactory;

    @NotNull
    private final PreSearchFormHelper preSearchFormHelper;

    @NotNull
    private final SearchFormHelper searchFormHelper;

    @NotNull
    private final SearchFormParamsManager searchFormParamsManager;

    /* compiled from: GlobalNavWithFocusedSearchEntryComposer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.search.ui.blockcomposer.GlobalNavWithFocusedSearchEntryComposer$Content$1 */
    public static final class C178401 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ GlobalNavHeaderWithFocusedSearchEntryItem $block;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ Function1<Object, Unit> $onAction;
        final /* synthetic */ GlobalNavWithFocusedSearchEntryComposer this$0;

        public C178401(GlobalNavHeaderWithFocusedSearchEntryItem globalNavHeaderWithFocusedSearchEntryItem, GlobalNavWithFocusedSearchEntryComposer globalNavWithFocusedSearchEntryComposer, Modifier modifier, Function1<Object, Unit> function1) {
            this.$block = globalNavHeaderWithFocusedSearchEntryItem;
            this.this$0 = globalNavWithFocusedSearchEntryComposer;
            this.$modifier = modifier;
            this.$onAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(InterfaceC53439g1 interfaceC53439g1, InterfaceC3348w coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            interfaceC53439g1.mo12783x((long) (C21061g.m61897n(C3350x.m14162g(coordinates)) + C42769r.m134845f(coordinates.mo14052b())));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(GlobalNavHeaderWithFocusedSearchEntryItem globalNavHeaderWithFocusedSearchEntryItem, Function1 function1) {
            StorefrontAction action;
            WarmStartNameItem warmStartNameItem = globalNavHeaderWithFocusedSearchEntryItem.getWarmStartNameItem();
            if (warmStartNameItem != null && (action = warmStartNameItem.getAction()) != null) {
                function1.invoke(action);
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7(GlobalNavHeaderWithFocusedSearchEntryItem globalNavHeaderWithFocusedSearchEntryItem, Function1 function1) {
            StorefrontAction signInAction;
            WarmStartNameItem warmStartNameItem = globalNavHeaderWithFocusedSearchEntryItem.getWarmStartNameItem();
            if (warmStartNameItem != null && (signInAction = warmStartNameItem.getSignInAction()) != null) {
                function1.invoke(signInAction);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(237329466, i14, -1, "com.expedia.search.ui.blockcomposer.GlobalNavWithFocusedSearchEntryComposer.Content.<anonymous> (GlobalNavWithFocusedSearchEntryComposer.kt:70)");
            }
            Integer background = this.$block.getBackground();
            EnumC52075c enumC52075c = EnumC52075c.f208134e;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48461s5 = c18518c.m48461s5(interfaceC3048a, i15);
            float fM48144E5 = c18518c.m48144E5(interfaceC3048a, i15);
            interfaceC3048a.mo12271u(-543312694);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53481p2.m167584a(0L);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53439g1 interfaceC53439g1 = (InterfaceC53439g1) objMo12199O;
            interfaceC3048a.mo12262r();
            Integer logo = this.this$0.searchFormHelper.isFocusedSearchEntryEnabled() ? null : this.$block.getLogo();
            WarmStartNameItem warmStartNameItem = this.$block.getWarmStartNameItem();
            String title = warmStartNameItem != null ? warmStartNameItem.getTitle() : null;
            interfaceC3048a.mo12271u(-543305857);
            if (this.this$0.searchFormHelper.isFocusedSearchEntryEnabled()) {
                background = Integer.valueOf(this.this$0.searchFormHelper.setBackgroundColorForFocusedSearchEntry(C2654u.m10476a(interfaceC3048a, 0)));
                enumC52075c = EnumC52075c.f208141l;
                fM48461s5 = c18518c.m48144E5(interfaceC3048a, i15);
                fM48144E5 = c18518c.m48461s5(interfaceC3048a, i15);
            }
            float f14 = fM48461s5;
            float f15 = fM48144E5;
            interfaceC3048a.mo12262r();
            Modifier modifier = this.$modifier;
            interfaceC3048a.mo12271u(-543291419);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.search.ui.blockcomposer.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GlobalNavWithFocusedSearchEntryComposer.C178401.invoke$lambda$2$lambda$1(interfaceC53439g1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifier, (Function1) objMo12199O2);
            String logoContentDescription = this.$block.getLogoContentDescription();
            LocationInfoItem locationInfoItem = this.$block.getLocationInfoItem();
            GeoLocationQuery.Data data = locationInfoItem != null ? locationInfoItem.getData() : null;
            EnumC77319b enabledExternalFeature = this.$block.getEnabledExternalFeature();
            Integer num = background;
            LoyaltyOneKeyCashConfig loyaltyOneKeyCashConfig = this.this$0.loyaltyOneKeyCashConfigFactory.getLoyaltyOneKeyCashConfig(this.$block.getEnabledExternalFeature(), this.$block.getWarmStartNameItem(), this.$onAction);
            WarmStartNameItem warmStartNameItem2 = this.$block.getWarmStartNameItem();
            String signInTitle = warmStartNameItem2 != null ? warmStartNameItem2.getSignInTitle() : null;
            InterfaceC2006f1 interfaceC2006f1M7340c = C1998d1.m7340c(0.0f, c18518c.m48120B5(interfaceC3048a, i15), 1, null);
            InterfaceC2006f1 interfaceC2006f1M7342e = C1998d1.m7342e(0.0f, f14, 0.0f, f15, 5, null);
            boolean zAreFocusedSearchEntryFeaturesEnabledForHcom = this.this$0.searchFormHelper.areFocusedSearchEntryFeaturesEnabledForHcom();
            interfaceC3048a.mo12271u(-543253308);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$block) | interfaceC3048a.mo12268t(this.$onAction);
            final GlobalNavHeaderWithFocusedSearchEntryItem globalNavHeaderWithFocusedSearchEntryItem = this.$block;
            final Function1<Object, Unit> function1 = this.$onAction;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.search.ui.blockcomposer.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GlobalNavWithFocusedSearchEntryComposer.C178401.invoke$lambda$5$lambda$4(globalNavHeaderWithFocusedSearchEntryItem, function1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            Function0 function0 = (Function0) objMo12199O3;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-543249238);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$block) | interfaceC3048a.mo12268t(this.$onAction);
            final GlobalNavHeaderWithFocusedSearchEntryItem globalNavHeaderWithFocusedSearchEntryItem2 = this.$block;
            final Function1<Object, Unit> function12 = this.$onAction;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: com.expedia.search.ui.blockcomposer.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GlobalNavWithFocusedSearchEntryComposer.C178401.invoke$lambda$8$lambda$7(globalNavHeaderWithFocusedSearchEntryItem2, function12);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            String str = title;
            String str2 = signInTitle;
            EnumC52075c enumC52075c2 = enumC52075c;
            Integer num2 = logo;
            C24299f.m71712f(modifierM14150a, num2, num, data, str, logoContentDescription, str2, function0, (Function0) objMo12199O4, null, enumC52075c2, enabledExternalFeature, loyaltyOneKeyCashConfig, interfaceC2006f1M7340c, interfaceC2006f1M7342e, zAreFocusedSearchEntryFeaturesEnabledForHcom, interfaceC3048a, 0, LoyaltyOneKeyCashConfig.f314159f << 6, 512);
            final GlobalNavWithFocusedSearchEntryComposer globalNavWithFocusedSearchEntryComposer = this.this$0;
            final GlobalNavHeaderWithFocusedSearchEntryItem globalNavHeaderWithFocusedSearchEntryItem3 = this.$block;
            final Function1<Object, Unit> function13 = this.$onAction;
            C20524c.m59852b(num2, num, str, C76975c.m241308e(485484240, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.search.ui.blockcomposer.GlobalNavWithFocusedSearchEntryComposer.Content.1.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num3) {
                    invoke(interfaceC3048a2, num3.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(485484240, i16, -1, "com.expedia.search.ui.blockcomposer.GlobalNavWithFocusedSearchEntryComposer.Content.<anonymous>.<anonymous> (GlobalNavWithFocusedSearchEntryComposer.kt:119)");
                    }
                    globalNavWithFocusedSearchEntryComposer.Content(globalNavHeaderWithFocusedSearchEntryItem3, interfaceC53439g1.mo12781b(), function13, interfaceC3048a2, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), interfaceC3048a, 3072, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: GlobalNavWithFocusedSearchEntryComposer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.search.ui.blockcomposer.GlobalNavWithFocusedSearchEntryComposer$Content$4 */
    public static final class C178414 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ GlobalNavHeaderWithFocusedSearchEntryItem $block;
        final /* synthetic */ InterfaceC53449i1<Boolean> $isSearchTriggerVisible;
        final /* synthetic */ Function1<Object, Unit> $onAction;

        public C178414(GlobalNavHeaderWithFocusedSearchEntryItem globalNavHeaderWithFocusedSearchEntryItem, Function1<Object, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.$block = globalNavHeaderWithFocusedSearchEntryItem;
            this.$onAction = function1;
            this.$isSearchTriggerVisible = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(InterfaceC53449i1 interfaceC53449i1, Function1 function1, Object it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof InterfaceC32732k.b) {
                interfaceC53449i1.setValue(Boolean.FALSE);
            } else {
                function1.invoke(it);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(604903566, i14, -1, "com.expedia.search.ui.blockcomposer.GlobalNavWithFocusedSearchEntryComposer.Content.<anonymous> (GlobalNavWithFocusedSearchEntryComposer.kt:171)");
            }
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), GlobalNavWithFocusedSearchEntryComposer.this.searchFormHelper.m280064setSearchEntrySearchFromContainerColorXeAY9LY(C2654u.m10476a(interfaceC3048a, 0), interfaceC3048a, 0), null, 2, null);
            GlobalNavWithFocusedSearchEntryComposer globalNavWithFocusedSearchEntryComposer = GlobalNavWithFocusedSearchEntryComposer.this;
            GlobalNavHeaderWithFocusedSearchEntryItem globalNavHeaderWithFocusedSearchEntryItem = this.$block;
            final Function1<Object, Unit> function1 = this.$onAction;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$isSearchTriggerVisible;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.mo12169B()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048a.mo12271u(-1087540083);
            boolean zMo12268t = interfaceC3048a.mo12268t(function1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.search.ui.blockcomposer.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GlobalNavWithFocusedSearchEntryComposer.C178414.invoke$lambda$2$lambda$1$lambda$0(interfaceC53449i1, function1, obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            globalNavWithFocusedSearchEntryComposer.SearchFormContent(globalNavHeaderWithFocusedSearchEntryItem, (Function1) objMo12199O, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public GlobalNavWithFocusedSearchEntryComposer(@NotNull Activity activity, @NotNull SearchFormHelper searchFormHelper, @NotNull SearchFormParamsManager searchFormParamsManager, @NotNull PreSearchFormHelper preSearchFormHelper, @NotNull LoyaltyOneKeyCashConfigFactory loyaltyOneKeyCashConfigFactory, @NotNull AppGlobalNavItemFactory navItemFactory, @NotNull GlobalNavLobProvider lobsProvider) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        Intrinsics.checkNotNullParameter(searchFormParamsManager, "searchFormParamsManager");
        Intrinsics.checkNotNullParameter(preSearchFormHelper, "preSearchFormHelper");
        Intrinsics.checkNotNullParameter(loyaltyOneKeyCashConfigFactory, "loyaltyOneKeyCashConfigFactory");
        Intrinsics.checkNotNullParameter(navItemFactory, "navItemFactory");
        Intrinsics.checkNotNullParameter(lobsProvider, "lobsProvider");
        this.activity = activity;
        this.searchFormHelper = searchFormHelper;
        this.searchFormParamsManager = searchFormParamsManager;
        this.preSearchFormHelper = preSearchFormHelper;
        this.loyaltyOneKeyCashConfigFactory = loyaltyOneKeyCashConfigFactory;
        this.navItemFactory = navItemFactory;
        this.lobsProvider = lobsProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$2$lambda$1(InterfaceC53449i1 interfaceC53449i1) {
        if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            C33416e.f126056a.m99023f().publish(new C32735n(new InterfaceC32736o.b(EnumC35392w.f135197e, EnumC35389v.f135191d), 1));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$4$lambda$3(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$5(GlobalNavWithFocusedSearchEntryComposer globalNavWithFocusedSearchEntryComposer, GlobalNavHeaderWithFocusedSearchEntryItem globalNavHeaderWithFocusedSearchEntryItem, long j14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        globalNavWithFocusedSearchEntryComposer.Content(globalNavHeaderWithFocusedSearchEntryItem, j14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void SearchFormContent(final GlobalNavHeaderWithFocusedSearchEntryItem globalNavHeaderWithFocusedSearchEntryItem, final Function1<Object, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1362419687);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(globalNavHeaderWithFocusedSearchEntryItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(this) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1362419687, i15, -1, "com.expedia.search.ui.blockcomposer.GlobalNavWithFocusedSearchEntryComposer.SearchFormContent (GlobalNavWithFocusedSearchEntryComposer.kt:196)");
            }
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(this.searchFormParamsManager.getHotelSearchParamsWithDelay(), null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12271u(433365885);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            PropertySearchCriteriaInput propertySearchCriteriaInputSearchFormContent$lambda$8 = SearchFormContent$lambda$8(interfaceC53449i1);
            interfaceC3048aMo12172C.mo12271u(433368003);
            if (propertySearchCriteriaInputSearchFormContent$lambda$8 != null) {
                C26149f0.m77503b(propertySearchCriteriaInputSearchFormContent$lambda$8, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Unit unit2 = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(433370237);
            int i16 = i15 & 896;
            boolean z14 = i16 == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new GlobalNavWithFocusedSearchEntryComposer$SearchFormContent$2$1(this, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit2, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            PropertySearchCriteriaInput propertyCriteriaInput = SearchFormParamsManagerKt.toPropertyCriteriaInput(SearchFormContent$lambda$6(interfaceC53426d3M167615b));
            List listM123518e = C41062e.m123518e("PREFILL_PROPERTY_NAME");
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            String toolbarTitleLodgingFocusedSearchEntry = this.searchFormHelper.getToolbarTitleLodgingFocusedSearchEntry(this.lobsProvider, this.navItemFactory);
            boolean zIsFocusedSearchEntryEnabled = this.searchFormHelper.isFocusedSearchEntryEnabled();
            boolean zIsFocusedSearchEntryEnabled2 = this.searchFormHelper.isFocusedSearchEntryEnabled();
            LodgingSupportFallbackConfig lodgingSupportFallbackConfig = new LodgingSupportFallbackConfig(false, false, false, 7, null);
            InterfaceC74589u telemetryProvider = globalNavHeaderWithFocusedSearchEntryItem.getTelemetryProvider();
            boolean zShouldUseAutoCompletion = this.searchFormHelper.shouldUseAutoCompletion();
            EnumC30575c enumC30575c = EnumC30575c.f114241d;
            boolean zIsRecentSearchesWithNightsEnabled = this.searchFormHelper.isRecentSearchesWithNightsEnabled();
            boolean z15 = this.searchFormHelper.isHcom() || this.searchFormHelper.isVrbo();
            interfaceC3048aMo12172C.mo12271u(433412333);
            boolean z16 = ((i15 & 112) == 32) | (i16 == 256);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.search.ui.blockcomposer.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GlobalNavWithFocusedSearchEntryComposer.SearchFormContent$lambda$13$lambda$12(function1, this, interfaceC53449i1, (InterfaceC32732k) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C35367n1.m105659t(modifierM7573h, propertyCriteriaInput, listM123518e, toolbarTitleLodgingFocusedSearchEntry, zIsFocusedSearchEntryEnabled, false, null, zIsFocusedSearchEntryEnabled2, true, lodgingSupportFallbackConfig, false, telemetryProvider, enumC30575c, zShouldUseAutoCompletion, z15, zIsRecentSearchesWithNightsEnabled, null, (Function1) objMo12199O3, 1, null, null, interfaceC3048a2, (LodgingSupportFallbackConfig.f123196d << 27) | 100860294, 100663686, 0, 1638464);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.search.ui.blockcomposer.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GlobalNavWithFocusedSearchEntryComposer.SearchFormContent$lambda$14(this.f54938d, globalNavHeaderWithFocusedSearchEntryItem, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchFormContent$lambda$13$lambda$12(Function1 function1, GlobalNavWithFocusedSearchEntryComposer globalNavWithFocusedSearchEntryComposer, InterfaceC53449i1 interfaceC53449i1, InterfaceC32732k action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof InterfaceC32732k.b) {
            function1.invoke(InterfaceC32732k.b.f123115a);
        } else if (action instanceof InterfaceC32732k.OnPreSearch) {
            interfaceC53449i1.setValue(globalNavWithFocusedSearchEntryComposer.preSearchFormHelper.onPreSearchParamsChanged(((InterfaceC32732k.OnPreSearch) action).getSearchParams()));
        } else if (action instanceof InterfaceC32732k.OnSearch) {
            function1.invoke(new NavigateToLodgingSRPAction(((InterfaceC32732k.OnSearch) action).getSearchParams()));
            globalNavWithFocusedSearchEntryComposer.preSearchFormHelper.clearPreSearchFlags();
        } else if (!(action instanceof InterfaceC32732k.a)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchFormContent$lambda$14(GlobalNavWithFocusedSearchEntryComposer globalNavWithFocusedSearchEntryComposer, GlobalNavHeaderWithFocusedSearchEntryItem globalNavHeaderWithFocusedSearchEntryItem, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        globalNavWithFocusedSearchEntryComposer.SearchFormContent(globalNavHeaderWithFocusedSearchEntryItem, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final HotelSearchParams SearchFormContent$lambda$6(InterfaceC53426d3<? extends HotelSearchParams> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    private static final PropertySearchCriteriaInput SearchFormContent$lambda$8(InterfaceC53449i1<PropertySearchCriteriaInput> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((GlobalNavHeaderWithFocusedSearchEntryItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull GlobalNavHeaderWithFocusedSearchEntryItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(754292128);
        if (C3049b.m12463J()) {
            C3049b.m12472S(754292128, i14, -1, "com.expedia.search.ui.blockcomposer.GlobalNavWithFocusedSearchEntryComposer.Content (GlobalNavWithFocusedSearchEntryComposer.kt:68)");
        }
        kotlin.Function0.m31516e(C76975c.m241308e(237329466, true, new C178401(block, this, modifier, onAction), interfaceC3048a, 54), interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Content(final GlobalNavHeaderWithFocusedSearchEntryItem globalNavHeaderWithFocusedSearchEntryItem, final long j14, final Function1<Object, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(915495723);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(globalNavHeaderWithFocusedSearchEntryItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 32 : 16;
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
                C3049b.m12472S(915495723, i15, -1, "com.expedia.search.ui.blockcomposer.GlobalNavWithFocusedSearchEntryComposer.Content (GlobalNavWithFocusedSearchEntryComposer.kt:131)");
            }
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(this.searchFormHelper.getPhoneLaunchFragmentOnPausedSignal(), null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12271u(1728446410);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            ComponentCallbacks2 componentCallbacks2 = this.activity;
            if (componentCallbacks2 instanceof SearchBottomNavigationBarVisibilityListener) {
                ((SearchBottomNavigationBarVisibilityListener) componentCallbacks2).showBottomNavigationBar(!((Boolean) interfaceC53449i1.getValue()).booleanValue());
            } else {
                interfaceC53449i1.setValue(Boolean.TRUE);
            }
            if (!((Boolean) interfaceC53426d3M167615b.getValue()).booleanValue()) {
                interfaceC3048aMo12172C.mo12271u(2042957118);
                this.searchFormHelper.trySetStatusBarColorForFocusedSearchEntry(this.activity, (((j14 > ((long) this.searchFormHelper.getStatusBarHeight(this.activity)) ? 1 : (j14 == ((long) this.searchFormHelper.getStatusBarHeight(this.activity)) ? 0 : -1)) < 0) || ((Boolean) interfaceC53449i1.getValue()).booleanValue()) ? false : true, C2654u.m10476a(interfaceC3048aMo12172C, 0));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(2043301280);
                this.searchFormHelper.trySetStatusBarColorForFocusedSearchEntry(this.activity, false, C2654u.m10476a(interfaceC3048aMo12172C, 0));
                interfaceC3048aMo12172C.mo12262r();
            }
            boolean zBooleanValue = ((Boolean) interfaceC53449i1.getValue()).booleanValue();
            boolean zIsVrbo = this.searchFormHelper.isVrbo();
            interfaceC3048aMo12172C.mo12271u(1728493360);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.search.ui.blockcomposer.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GlobalNavWithFocusedSearchEntryComposer.Content$lambda$2$lambda$1(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1728488805);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.search.ui.blockcomposer.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GlobalNavWithFocusedSearchEntryComposer.Content$lambda$4$lambda$3(interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C73920v.m233126d(false, false, zBooleanValue, zIsVrbo, function0, (Function1) objMo12199O3, null, C76975c.m241308e(604903566, true, new C178414(globalNavHeaderWithFocusedSearchEntryItem, function1, interfaceC53449i1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 12804096, 67);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.search.ui.blockcomposer.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GlobalNavWithFocusedSearchEntryComposer.Content$lambda$5(this.f54930d, globalNavHeaderWithFocusedSearchEntryItem, j14, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
