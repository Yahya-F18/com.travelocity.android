package com.expedia.search.p140ui.blockcomposer;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.NavigateToLodgingSRPAction;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.SharedUILodgingSearchFormItem;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.search.p140ui.blockcomposer.LodgingSearchFormBlockComposer;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormParamsManager;
import com.expedia.search.utils.SearchFormParamsManagerKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import gq2.EnumC30575c;
import hq2.InterfaceC32732k;
import hq2.LodgingSupportFallbackConfig;
import hz2.C33416e;
import iq2.C35367n1;
import java.util.List;
import java.util.Map;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import tz2.InterfaceC74589u;

/* compiled from: LodgingSearchFormBlockComposer.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJG\u0010\u0013\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\u0010H\u0015¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016¨\u0006\u0019²\u0006\u000e\u0010\u0018\u001a\u0004\u0018\u00010\u00178\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/search/ui/blockcomposer/LodgingSearchFormBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/SharedUILodgingSearchFormItem;", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormParamsManager;", "searchFormParamsManager", "<init>", "(Lcom/expedia/search/utils/SearchFormHelper;Lcom/expedia/search/utils/SearchFormParamsManager;)V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/SharedUILodgingSearchFormItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/search/utils/SearchFormHelper;", "Lcom/expedia/search/utils/SearchFormParamsManager;", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "searchCriteriaInput", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LodgingSearchFormBlockComposer extends AbstractBlockComposer<SharedUILodgingSearchFormItem> {
    public static final int $stable = 0;

    @NotNull
    private final SearchFormHelper searchFormHelper;

    @NotNull
    private final SearchFormParamsManager searchFormParamsManager;

    /* compiled from: LodgingSearchFormBlockComposer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.search.ui.blockcomposer.LodgingSearchFormBlockComposer$Content$1 */
    public static final class C178431 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ SharedUILodgingSearchFormItem $block;
        final /* synthetic */ List<String> $features;
        final /* synthetic */ Function1<Object, Unit> $onAction;
        final /* synthetic */ InterfaceC53426d3<HotelSearchParams> $searchCriteriaInput$delegate;
        final /* synthetic */ LodgingSearchFormBlockComposer this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public C178431(SharedUILodgingSearchFormItem sharedUILodgingSearchFormItem, LodgingSearchFormBlockComposer lodgingSearchFormBlockComposer, List<String> list, Function1<Object, Unit> function1, InterfaceC53426d3<? extends HotelSearchParams> interfaceC53426d3) {
            this.$block = sharedUILodgingSearchFormItem;
            this.this$0 = lodgingSearchFormBlockComposer;
            this.$features = list;
            this.$onAction = function1;
            this.$searchCriteriaInput$delegate = interfaceC53426d3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, InterfaceC32732k it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof InterfaceC32732k.OnSearch) {
                function1.invoke(new NavigateToLodgingSRPAction(((InterfaceC32732k.OnSearch) it).getSearchParams()));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            Modifier modifierM6778d;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-428088977, i14, -1, "com.expedia.search.ui.blockcomposer.LodgingSearchFormBlockComposer.Content.<anonymous> (LodgingSearchFormBlockComposer.kt:45)");
            }
            interfaceC3048a.mo12271u(-1997842664);
            if (this.$block.isBackgroundNeeded()) {
                Modifier.Companion companion = Modifier.INSTANCE;
                float fM48386j2 = C18518c.f60317a.m48386j2(interfaceC3048a, C18518c.f60318b);
                C18516a c18516a = C18516a.f60310a;
                int i15 = C18516a.f60311b;
                modifierM6778d = C1882e.m6778d(BorderKt.m6646h(companion, fM48386j2, c18516a.m47245Tg(interfaceC3048a, i15), null, 4, null), c18516a.m47642ih(interfaceC3048a, i15), null, 2, null);
            } else {
                modifierM6778d = Modifier.INSTANCE;
            }
            interfaceC3048a.mo12262r();
            SharedUILodgingSearchFormItem sharedUILodgingSearchFormItem = this.$block;
            LodgingSearchFormBlockComposer lodgingSearchFormBlockComposer = this.this$0;
            List<String> list = this.$features;
            final Function1<Object, Unit> function1 = this.$onAction;
            InterfaceC53426d3<HotelSearchParams> interfaceC53426d3 = this.$searchCriteriaInput$delegate;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            PropertySearchCriteriaInput propertyCriteriaInput = SearchFormParamsManagerKt.toPropertyCriteriaInput(LodgingSearchFormBlockComposer.Content$lambda$0(interfaceC53426d3));
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            LodgingSupportFallbackConfig lodgingSupportFallbackConfig = new LodgingSupportFallbackConfig(sharedUILodgingSearchFormItem.getSupportFallbackDateLess(), sharedUILodgingSearchFormItem.getSupportFallbackMultiRooms(), lodgingSearchFormBlockComposer.searchFormHelper.isVrbo() || lodgingSearchFormBlockComposer.searchFormHelper.isHomeAway());
            InterfaceC74589u telemetryProvider = sharedUILodgingSearchFormItem.getTelemetryProvider();
            boolean zShouldUseAutoCompletion = lodgingSearchFormBlockComposer.searchFormHelper.shouldUseAutoCompletion();
            EnumC30575c enumC30575c = EnumC30575c.f114241d;
            boolean zIsRecentSearchesWithNightsEnabled = lodgingSearchFormBlockComposer.searchFormHelper.isRecentSearchesWithNightsEnabled();
            boolean z14 = lodgingSearchFormBlockComposer.searchFormHelper.isHcom() || lodgingSearchFormBlockComposer.searchFormHelper.isVrbo();
            interfaceC3048a.mo12271u(-1820766317);
            boolean zMo12268t = interfaceC3048a.mo12268t(function1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.search.ui.blockcomposer.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LodgingSearchFormBlockComposer.C178431.invoke$lambda$2$lambda$1$lambda$0(function1, (InterfaceC32732k) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C35367n1.m105659t(modifierM7352o, propertyCriteriaInput, list, null, false, false, null, false, true, lodgingSupportFallbackConfig, false, telemetryProvider, enumC30575c, zShouldUseAutoCompletion, z14, zIsRecentSearchesWithNightsEnabled, null, (Function1) objMo12199O, 0, null, null, interfaceC3048a, (LodgingSupportFallbackConfig.f123196d << 27) | 113467392, 390, 0, 1900616);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public LodgingSearchFormBlockComposer(@NotNull SearchFormHelper searchFormHelper, @NotNull SearchFormParamsManager searchFormParamsManager) {
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        Intrinsics.checkNotNullParameter(searchFormParamsManager, "searchFormParamsManager");
        this.searchFormHelper = searchFormHelper;
        this.searchFormParamsManager = searchFormParamsManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HotelSearchParams Content$lambda$0(InterfaceC53426d3<? extends HotelSearchParams> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((SharedUILodgingSearchFormItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull SharedUILodgingSearchFormItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(1501856791);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1501856791, i14, -1, "com.expedia.search.ui.blockcomposer.LodgingSearchFormBlockComposer.Content (LodgingSearchFormBlockComposer.kt:38)");
        }
        InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(this.searchFormParamsManager.getHotelSearchParamsWithDelay(), null, interfaceC3048a, 0, 1);
        List listM123533t = C41063f.m123533t("PREFILL_PROPERTY_NAME");
        if (this.searchFormHelper.isFlexDateWithOneMonthDurationEnabled()) {
            listM123533t.add("ADDITIONAL_FLEX_NIGHTS_OPTIONS");
        }
        C33416e.f126056a.m99020b(C76975c.m241308e(-428088977, true, new C178431(block, this, listM123533t, onAction, interfaceC53426d3M167615b), interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
