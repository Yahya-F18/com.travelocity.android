package com.expedia.search.p140ui.blockcomposer;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.NavigateToLodgingSRPAction;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractLazyBlockComposer;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.search.p140ui.blockcomposer.SearchFormBlockComposer;
import com.expedia.search.p141vo.SearchFormBlock;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormLogHelper;
import com.expedia.search.utils.SearchFormParamsManager;
import com.expedia.search.utils.SearchFormParamsManagerKt;
import com.expedia.search.utils.SearchToolsLogger;
import hq2.InterfaceC32732k;
import hq2.LodgingSupportFallbackConfig;
import hz2.C33416e;
import iq2.C35367n1;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: SearchFormBlockComposer.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ9\u0010\f\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00100\u000fH\u0014¢\u0006\u0004\b\f\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015¨\u0006\u0018²\u0006\u000e\u0010\u0017\u001a\u0004\u0018\u00010\u00168\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/search/ui/blockcomposer/SearchFormBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractLazyBlockComposer;", "Lcom/expedia/search/vo/SearchFormBlock;", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormLogHelper;", "searchFormLogHelper", "Lcom/expedia/search/utils/SearchFormParamsManager;", "searchFormParamsManager", "<init>", "(Lcom/expedia/search/utils/SearchFormHelper;Lcom/expedia/search/utils/SearchFormLogHelper;Lcom/expedia/search/utils/SearchFormParamsManager;)V", "Landroidx/compose/foundation/lazy/x;", "block", "", "screenContext", "Lkotlin/Function1;", "", "onAction", "(Landroidx/compose/foundation/lazy/x;Lcom/expedia/search/vo/SearchFormBlock;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "Lcom/expedia/search/utils/SearchFormHelper;", "Lcom/expedia/search/utils/SearchFormLogHelper;", "Lcom/expedia/search/utils/SearchFormParamsManager;", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "searchCriteriaInput", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SearchFormBlockComposer extends AbstractLazyBlockComposer<SearchFormBlock> {
    public static final int $stable = 8;

    @NotNull
    private final SearchFormHelper searchFormHelper;

    @NotNull
    private final SearchFormLogHelper searchFormLogHelper;

    @NotNull
    private final SearchFormParamsManager searchFormParamsManager;

    public SearchFormBlockComposer(@NotNull SearchFormHelper searchFormHelper, @NotNull SearchFormLogHelper searchFormLogHelper, @NotNull SearchFormParamsManager searchFormParamsManager) {
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        Intrinsics.checkNotNullParameter(searchFormLogHelper, "searchFormLogHelper");
        Intrinsics.checkNotNullParameter(searchFormParamsManager, "searchFormParamsManager");
        this.searchFormHelper = searchFormHelper;
        this.searchFormLogHelper = searchFormLogHelper;
        this.searchFormParamsManager = searchFormParamsManager;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractLazyBlockComposer
    public /* bridge */ /* synthetic */ void block(InterfaceC2252x interfaceC2252x, Block block, Object obj, Function1 function1) {
        block(interfaceC2252x, (SearchFormBlock) block, obj, (Function1<Object, Unit>) function1);
    }

    public void block(@NotNull InterfaceC2252x interfaceC2252x, @NotNull SearchFormBlock block, Object obj, @NotNull final Function1<Object, Unit> onAction) {
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC2252x.m8447f(interfaceC2252x, block.getId(), null, C76975c.m241306c(402428522, true, new Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.search.ui.blockcomposer.SearchFormBlockComposer.block.1

            /* compiled from: SearchFormBlockComposer.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.search.ui.blockcomposer.SearchFormBlockComposer$block$1$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ Function1<Object, Unit> $onAction;
                final /* synthetic */ InterfaceC53426d3<HotelSearchParams> $searchCriteriaInput$delegate;
                final /* synthetic */ SearchFormBlockComposer this$0;

                /* JADX WARN: Multi-variable type inference failed */
                public AnonymousClass1(SearchFormBlockComposer searchFormBlockComposer, Function1<Object, Unit> function1, InterfaceC53426d3<? extends HotelSearchParams> interfaceC53426d3) {
                    this.this$0 = searchFormBlockComposer;
                    this.$onAction = function1;
                    this.$searchCriteriaInput$delegate = interfaceC53426d3;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(Function1 function1, InterfaceC32732k it) {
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
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-533881326, i14, -1, "com.expedia.search.ui.blockcomposer.SearchFormBlockComposer.block.<anonymous>.<anonymous> (SearchFormBlockComposer.kt:34)");
                    }
                    PropertySearchCriteriaInput propertyCriteriaInput = SearchFormParamsManagerKt.toPropertyCriteriaInput(C178471.invoke$lambda$0(this.$searchCriteriaInput$delegate));
                    boolean z14 = true;
                    Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                    LodgingSupportFallbackConfig lodgingSupportFallbackConfig = new LodgingSupportFallbackConfig(false, false, false, 7, null);
                    SearchToolsLogger logger = this.this$0.searchFormLogHelper.getLogger();
                    boolean zShouldUseAutoCompletion = this.this$0.searchFormHelper.shouldUseAutoCompletion();
                    boolean zIsRecentSearchesWithNightsEnabled = this.this$0.searchFormHelper.isRecentSearchesWithNightsEnabled();
                    if (!this.this$0.searchFormHelper.isHcom() && !this.this$0.searchFormHelper.isVrbo()) {
                        z14 = false;
                    }
                    boolean z15 = z14;
                    interfaceC3048a.mo12271u(-1833861365);
                    boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction);
                    final Function1<Object, Unit> function1 = this.$onAction;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: com.expedia.search.ui.blockcomposer.s
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SearchFormBlockComposer.C178471.AnonymousClass1.invoke$lambda$1$lambda$0(function1, (InterfaceC32732k) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C35367n1.m105659t(modifierM7573h, propertyCriteriaInput, null, null, false, false, null, false, true, lodgingSupportFallbackConfig, false, logger, null, zShouldUseAutoCompletion, z15, zIsRecentSearchesWithNightsEnabled, null, (Function1) objMo12199O, 0, null, null, interfaceC3048a, (LodgingSupportFallbackConfig.f123196d << 27) | 113467398, 0, 0, 1905740);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final HotelSearchParams invoke$lambda$0(InterfaceC53426d3<? extends HotelSearchParams> interfaceC53426d3) {
                return interfaceC53426d3.getValue();
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC2082c, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(402428522, i14, -1, "com.expedia.search.ui.blockcomposer.SearchFormBlockComposer.block.<anonymous> (SearchFormBlockComposer.kt:32)");
                }
                C33416e.f126056a.m99020b(C76975c.m241308e(-533881326, true, new AnonymousClass1(SearchFormBlockComposer.this, onAction, C53493s2.m167615b(SearchFormBlockComposer.this.searchFormParamsManager.getHotelSearchParamsWithDelay(), null, interfaceC3048a, 0, 1)), interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 2, null);
    }
}
