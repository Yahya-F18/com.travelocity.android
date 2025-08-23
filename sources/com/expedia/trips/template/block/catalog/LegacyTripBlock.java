package com.expedia.trips.template.block.catalog;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.AbstractC4020m0;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.template.Template;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expedia.trips.legacy.AbstractLegacyTripsFragment;
import com.expedia.trips.legacy.LegacyNonTemplateTripsFragment;
import com.expedia.trips.legacy.LegacyTripTemplateLoadingState;
import com.expedia.trips.legacy.LegacyTripsFabFragment;
import com.expedia.trips.legacy.LegacyTripsTIDFragment;
import com.expedia.trips.legacy.LegacyTripsViewKt;
import com.expedia.trips.legacy.TripTemplateBlockState;
import com.expedia.trips.legacy.TripTemplateBlockStateKt;
import com.expedia.trips.provider.TripsTemplateScrollStateProvider;
import com.expedia.trips.template.LegacyTripsListLoadingSkeletonKt;
import com.expedia.trips.template.TripsLoadingSkeletonKt;
import com.expedia.trips.template.TripsScreen;
import com.expedia.trips.template.block.TripsTemplateBlock;
import com.expedia.trips.template.block.catalog.LegacyTripBlock;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import pq1.C60875j;
import sw3.AbstractC70099b;
import uz2.AbstractC76863d;

/* compiled from: LegacyTripBlock.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b7\u0018\u00002\u00020\u0001:\u000201B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0005¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013H\u0007¢\u0006\u0004\b\u0018\u0010\u0019JÆ\u0001\u0010(\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u001e\u0010\u001d\u001a\u001a\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e0\u001c2!\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\u000e0\u001e26\u0010#\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0$2\u0018\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\"2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b(\u0010)JG\u0010+\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0018\u0010*\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\"H\u0007¢\u0006\u0004\b+\u0010,JK\u0010.\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b.\u0010/\u0082\u0001\u00072345678¨\u0006:²\u0006\u000e\u00109\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/LegacyTripBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "", "blockId", "<init>", "(Ljava/lang/String;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/trips/legacy/AbstractLegacyTripsFragment;", "fragment", "Lcom/expedia/trips/legacy/TripTemplateBlockState;", "blockState", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "", "ComposeLegacyView", "(Landroidx/compose/ui/Modifier;Lcom/expedia/trips/legacy/AbstractLegacyTripsFragment;Lcom/expedia/trips/legacy/TripTemplateBlockState;Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/trips/template/TripsScreen;", "screen", "Ln0/i1;", "", "isLoading", "Lcom/expedia/trips/template/block/catalog/LegacyTripBlock$LoaderType;", "loaderType", "LegacyLoadingBlock", "(Lcom/expedia/trips/template/TripsScreen;Lcom/expedia/trips/legacy/AbstractLegacyTripsFragment;Ln0/i1;Ln0/i1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/trips/template/block/catalog/LegacyTripBlock$LoadingState;", "loadingState", "Lkotlin/Function3;", "onError", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "onLoadingStart", "Lkotlin/Function2;", "onLoadingComplete", "Lkotlin/Function0;", "onPullToRefreshState", "onPageLoadState", "areTripListCardsLoading", "addFragmentWithLoadingStateChangeListener", "(Lcom/expedia/trips/template/block/catalog/LegacyTripBlock$LoadingState;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Ln0/i1;)V", "onPageLoadingState", "CheckAndHandlePageLoadingState", "(Lcom/expedia/trips/legacy/TripTemplateBlockState;Lcom/expedia/trips/template/TripsScreen;Ln0/i1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "loaderTypeState", "handlePageLoadingState", "(Lcom/expedia/trips/legacy/AbstractLegacyTripsFragment;Lcom/expedia/trips/template/TripsScreen;Ln0/i1;Ln0/i1;ZLcom/expedia/trips/template/block/catalog/LegacyTripBlock$LoaderType;)V", "LoadingState", "LoaderType", "Lcom/expedia/trips/template/block/catalog/LegacyNonTemplateTripDetailsBlock;", "Lcom/expedia/trips/template/block/catalog/LegacyTripItemDetailsSegmentsBlock;", "Lcom/expedia/trips/template/block/catalog/LegacyTripListSegmentsBlock;", "Lcom/expedia/trips/template/block/catalog/LegacyTripSegmentsBlock;", "Lcom/expedia/trips/template/block/catalog/LegacyTripsFabBlock;", "Lcom/expedia/trips/template/block/catalog/LegacyTripsNavBarBlock;", "Lcom/expedia/trips/template/block/catalog/TestLegacyTripBlock;", "hideToolbarTitle", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public abstract class LegacyTripBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    /* compiled from: LegacyTripBlock.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.trips.template.block.catalog.LegacyTripBlock$ComposeLegacyView$2 */
    public static final class C181322 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ InterfaceC53449i1<Boolean> $areTripListCardsLoading;
        final /* synthetic */ TripTemplateBlockState $blockState;
        final /* synthetic */ TemplateComponent $component;
        final /* synthetic */ int $containerId;
        final /* synthetic */ AbstractLegacyTripsFragment $fragment;
        final /* synthetic */ InterfaceC53449i1<Boolean> $hideToolbarTitle$delegate;
        final /* synthetic */ InterfaceC53449i1<Boolean> $isLoading;
        final /* synthetic */ InterfaceC53449i1<LoaderType> $loaderTypeState;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ Function3<Boolean, String, TemplateComponent, Unit> $onError;
        final /* synthetic */ Function2<String, TemplateComponent, Unit> $onLoadingComplete;
        final /* synthetic */ Function1<String, Unit> $onLoadingStart;
        final /* synthetic */ Function2<Boolean, LoaderType, Unit> $onPageLoadingState;
        final /* synthetic */ Function0<Unit> $onPullToRefreshState;
        final /* synthetic */ boolean $refreshing;
        final /* synthetic */ TripsScreen $screen;
        final /* synthetic */ TripsTemplateScrollStateProvider $scroll;
        final /* synthetic */ LegacyTripBlock this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public C181322(Modifier modifier, TripsTemplateScrollStateProvider tripsTemplateScrollStateProvider, LegacyTripBlock legacyTripBlock, boolean z14, int i14, TripTemplateBlockState tripTemplateBlockState, AbstractLegacyTripsFragment abstractLegacyTripsFragment, TemplateComponent templateComponent, TripsScreen tripsScreen, Function3<? super Boolean, ? super String, ? super TemplateComponent, Unit> function3, Function1<? super String, Unit> function1, Function2<? super String, ? super TemplateComponent, Unit> function2, Function0<Unit> function0, Function2<? super Boolean, ? super LoaderType, Unit> function22, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<LoaderType> interfaceC53449i12, InterfaceC53449i1<Boolean> interfaceC53449i13, InterfaceC53449i1<Boolean> interfaceC53449i14) {
            this.$modifier = modifier;
            this.$scroll = tripsTemplateScrollStateProvider;
            this.this$0 = legacyTripBlock;
            this.$refreshing = z14;
            this.$containerId = i14;
            this.$blockState = tripTemplateBlockState;
            this.$fragment = abstractLegacyTripsFragment;
            this.$component = templateComponent;
            this.$screen = tripsScreen;
            this.$onError = function3;
            this.$onLoadingStart = function1;
            this.$onLoadingComplete = function2;
            this.$onPullToRefreshState = function0;
            this.$onPageLoadingState = function22;
            this.$isLoading = interfaceC53449i1;
            this.$loaderTypeState = interfaceC53449i12;
            this.$hideToolbarTitle$delegate = interfaceC53449i13;
            this.$areTripListCardsLoading = interfaceC53449i14;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(TripsTemplateScrollStateProvider tripsTemplateScrollStateProvider, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w layoutCoordinates) {
            Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
            LegacyTripBlock.ComposeLegacyView$lambda$3(interfaceC53449i1, CommonBlockExtensionsKt.isVisible(layoutCoordinates, tripsTemplateScrollStateProvider.getScrollState()));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(LegacyTripBlock legacyTripBlock, AbstractLegacyTripsFragment abstractLegacyTripsFragment, TripTemplateBlockState tripTemplateBlockState, TemplateComponent templateComponent, TripsScreen tripsScreen, Function3 function3, Function1 function1, Function2 function2, Function0 function0, Function2 function22, InterfaceC53449i1 interfaceC53449i1, AbstractC4020m0 LegacyTripsView, int i14) {
            Intrinsics.checkNotNullParameter(LegacyTripsView, "$this$LegacyTripsView");
            legacyTripBlock.addFragmentWithLoadingStateChangeListener(new LoadingState(i14, abstractLegacyTripsFragment, tripTemplateBlockState, templateComponent, LegacyTripsView, tripsScreen), function3, function1, function2, function0, function22, interfaceC53449i1);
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
                C3049b.m12472S(978507604, i14, -1, "com.expedia.trips.template.block.catalog.LegacyTripBlock.ComposeLegacyView.<anonymous> (LegacyTripBlock.kt:119)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(this.$modifier, 0.0f, 1, null);
            interfaceC3048a.mo12271u(-1822436716);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$scroll);
            final TripsTemplateScrollStateProvider tripsTemplateScrollStateProvider = this.$scroll;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$hideToolbarTitle$delegate;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.trips.template.block.catalog.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LegacyTripBlock.C181322.invoke$lambda$1$lambda$0(tripsTemplateScrollStateProvider, interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C3343t0.m14150a(modifierM7573h, (Function1) objMo12199O), this.this$0.getBlockId());
            boolean z14 = this.$refreshing;
            int i15 = this.$containerId;
            TripsViewArgs tripsViewArgs = this.$blockState.getTripsViewArgs();
            interfaceC3048a.mo12271u(-1822425518);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.this$0) | interfaceC3048a.mo12203Q(this.$fragment) | interfaceC3048a.mo12203Q(this.$blockState) | interfaceC3048a.mo12203Q(this.$component) | interfaceC3048a.mo12268t(this.$screen) | interfaceC3048a.mo12268t(this.$onError) | interfaceC3048a.mo12268t(this.$onLoadingStart) | interfaceC3048a.mo12268t(this.$onLoadingComplete) | interfaceC3048a.mo12268t(this.$onPullToRefreshState) | interfaceC3048a.mo12268t(this.$onPageLoadingState);
            final LegacyTripBlock legacyTripBlock = this.this$0;
            final AbstractLegacyTripsFragment abstractLegacyTripsFragment = this.$fragment;
            final TripTemplateBlockState tripTemplateBlockState = this.$blockState;
            final TemplateComponent templateComponent = this.$component;
            final TripsScreen tripsScreen = this.$screen;
            final Function3<Boolean, String, TemplateComponent, Unit> function3 = this.$onError;
            final Function1<String, Unit> function1 = this.$onLoadingStart;
            final Function2<String, TemplateComponent, Unit> function2 = this.$onLoadingComplete;
            final Function0<Unit> function0 = this.$onPullToRefreshState;
            final Function2<Boolean, LoaderType, Unit> function22 = this.$onPageLoadingState;
            final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.$areTripListCardsLoading;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function2 function23 = new Function2() { // from class: com.expedia.trips.template.block.catalog.h
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LegacyTripBlock.C181322.invoke$lambda$3$lambda$2(legacyTripBlock, abstractLegacyTripsFragment, tripTemplateBlockState, templateComponent, tripsScreen, function3, function1, function2, function0, function22, interfaceC53449i12, (AbstractC4020m0) obj, ((Integer) obj2).intValue());
                    }
                };
                interfaceC3048a.mo12187I(function23);
                objMo12199O2 = function23;
            }
            interfaceC3048a.mo12262r();
            LegacyTripsViewKt.LegacyTripsView(modifierM15206a, z14, i15, tripsViewArgs, null, (Function2) objMo12199O2, interfaceC3048a, (TripsViewArgs.$stable << 9) | 384, 16);
            this.this$0.LegacyLoadingBlock(this.$screen, this.$fragment, this.$isLoading, this.$loaderTypeState, interfaceC3048a, 3456);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: LegacyTripBlock.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/LegacyTripBlock$LoaderType;", "", "<init>", "(Ljava/lang/String;I)V", "TID_HEADER", "TRIP_LIST_CARDS", OneKeyLoyaltyFragment.DEFAULT, "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class LoaderType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LoaderType[] $VALUES;
        public static final LoaderType TID_HEADER = new LoaderType("TID_HEADER", 0);
        public static final LoaderType TRIP_LIST_CARDS = new LoaderType("TRIP_LIST_CARDS", 1);
        public static final LoaderType DEFAULT = new LoaderType(OneKeyLoyaltyFragment.DEFAULT, 2);

        private static final /* synthetic */ LoaderType[] $values() {
            return new LoaderType[]{TID_HEADER, TRIP_LIST_CARDS, DEFAULT};
        }

        static {
            LoaderType[] loaderTypeArr$values = $values();
            $VALUES = loaderTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(loaderTypeArr$values);
        }

        private LoaderType(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<LoaderType> getEntries() {
            return $ENTRIES;
        }

        public static LoaderType valueOf(String str) {
            return (LoaderType) Enum.valueOf(LoaderType.class, str);
        }

        public static LoaderType[] values() {
            return (LoaderType[]) $VALUES.clone();
        }
    }

    /* compiled from: LegacyTripBlock.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJL\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0014J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b0\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b2\u0010\u001cR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00103\u001a\u0004\b4\u0010\u001eR\u0017\u00105\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010#¨\u00068"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/LegacyTripBlock$LoadingState;", "", "", "id", "Lcom/expedia/trips/legacy/AbstractLegacyTripsFragment;", "fragment", "Lcom/expedia/trips/legacy/TripTemplateBlockState;", "blockState", "Lcom/expedia/bookings/data/template/TemplateComponent;", "templateComponent", "Landroidx/fragment/app/m0;", "fragmentTransaction", "Lcom/expedia/trips/template/TripsScreen;", "screen", "<init>", "(ILcom/expedia/trips/legacy/AbstractLegacyTripsFragment;Lcom/expedia/trips/legacy/TripTemplateBlockState;Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/fragment/app/m0;Lcom/expedia/trips/template/TripsScreen;)V", "Lcom/expedia/trips/template/block/catalog/LegacyTripBlock$LoaderType;", "toLoaderType", "()Lcom/expedia/trips/template/block/catalog/LegacyTripBlock$LoaderType;", "component1", "()I", "component2", "()Lcom/expedia/trips/legacy/AbstractLegacyTripsFragment;", "component3", "()Lcom/expedia/trips/legacy/TripTemplateBlockState;", "component4", "()Lcom/expedia/bookings/data/template/TemplateComponent;", "component5", "()Landroidx/fragment/app/m0;", "component6", "()Lcom/expedia/trips/template/TripsScreen;", "copy", "(ILcom/expedia/trips/legacy/AbstractLegacyTripsFragment;Lcom/expedia/trips/legacy/TripTemplateBlockState;Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/fragment/app/m0;Lcom/expedia/trips/template/TripsScreen;)Lcom/expedia/trips/template/block/catalog/LegacyTripBlock$LoadingState;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getId", "Lcom/expedia/trips/legacy/AbstractLegacyTripsFragment;", "getFragment", "Lcom/expedia/trips/legacy/TripTemplateBlockState;", "getBlockState", "Lcom/expedia/bookings/data/template/TemplateComponent;", "getTemplateComponent", "Landroidx/fragment/app/m0;", "getFragmentTransaction", "Lcom/expedia/trips/template/TripsScreen;", "getScreen", "blockStateString", "Ljava/lang/String;", "getBlockStateString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final /* data */ class LoadingState {
        public static final int $stable = 8;

        @NotNull
        private final TripTemplateBlockState blockState;

        @NotNull
        private final String blockStateString;

        @NotNull
        private final AbstractLegacyTripsFragment fragment;

        @NotNull
        private final AbstractC4020m0 fragmentTransaction;
        private final int id;

        @NotNull
        private final TripsScreen screen;

        @NotNull
        private final TemplateComponent templateComponent;

        public LoadingState(int i14, @NotNull AbstractLegacyTripsFragment fragment, @NotNull TripTemplateBlockState blockState, @NotNull TemplateComponent templateComponent, @NotNull AbstractC4020m0 fragmentTransaction, @NotNull TripsScreen screen) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(blockState, "blockState");
            Intrinsics.checkNotNullParameter(templateComponent, "templateComponent");
            Intrinsics.checkNotNullParameter(fragmentTransaction, "fragmentTransaction");
            Intrinsics.checkNotNullParameter(screen, "screen");
            this.id = i14;
            this.fragment = fragment;
            this.blockState = blockState;
            this.templateComponent = templateComponent;
            this.fragmentTransaction = fragmentTransaction;
            this.screen = screen;
            AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
            companion.getSerializersModule();
            this.blockStateString = companion.mo175549c(TripTemplateBlockState.INSTANCE.serializer(), blockState);
        }

        public static /* synthetic */ LoadingState copy$default(LoadingState loadingState, int i14, AbstractLegacyTripsFragment abstractLegacyTripsFragment, TripTemplateBlockState tripTemplateBlockState, TemplateComponent templateComponent, AbstractC4020m0 abstractC4020m0, TripsScreen tripsScreen, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                i14 = loadingState.id;
            }
            if ((i15 & 2) != 0) {
                abstractLegacyTripsFragment = loadingState.fragment;
            }
            if ((i15 & 4) != 0) {
                tripTemplateBlockState = loadingState.blockState;
            }
            if ((i15 & 8) != 0) {
                templateComponent = loadingState.templateComponent;
            }
            if ((i15 & 16) != 0) {
                abstractC4020m0 = loadingState.fragmentTransaction;
            }
            if ((i15 & 32) != 0) {
                tripsScreen = loadingState.screen;
            }
            AbstractC4020m0 abstractC4020m02 = abstractC4020m0;
            TripsScreen tripsScreen2 = tripsScreen;
            return loadingState.copy(i14, abstractLegacyTripsFragment, tripTemplateBlockState, templateComponent, abstractC4020m02, tripsScreen2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final AbstractLegacyTripsFragment getFragment() {
            return this.fragment;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final TripTemplateBlockState getBlockState() {
            return this.blockState;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final TemplateComponent getTemplateComponent() {
            return this.templateComponent;
        }

        @NotNull
        /* renamed from: component5, reason: from getter */
        public final AbstractC4020m0 getFragmentTransaction() {
            return this.fragmentTransaction;
        }

        @NotNull
        /* renamed from: component6, reason: from getter */
        public final TripsScreen getScreen() {
            return this.screen;
        }

        @NotNull
        public final LoadingState copy(int id4, @NotNull AbstractLegacyTripsFragment fragment, @NotNull TripTemplateBlockState blockState, @NotNull TemplateComponent templateComponent, @NotNull AbstractC4020m0 fragmentTransaction, @NotNull TripsScreen screen) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(blockState, "blockState");
            Intrinsics.checkNotNullParameter(templateComponent, "templateComponent");
            Intrinsics.checkNotNullParameter(fragmentTransaction, "fragmentTransaction");
            Intrinsics.checkNotNullParameter(screen, "screen");
            return new LoadingState(id4, fragment, blockState, templateComponent, fragmentTransaction, screen);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoadingState)) {
                return false;
            }
            LoadingState loadingState = (LoadingState) other;
            return this.id == loadingState.id && Intrinsics.m123810e(this.fragment, loadingState.fragment) && Intrinsics.m123810e(this.blockState, loadingState.blockState) && Intrinsics.m123810e(this.templateComponent, loadingState.templateComponent) && Intrinsics.m123810e(this.fragmentTransaction, loadingState.fragmentTransaction) && this.screen == loadingState.screen;
        }

        @NotNull
        public final TripTemplateBlockState getBlockState() {
            return this.blockState;
        }

        @NotNull
        public final String getBlockStateString() {
            return this.blockStateString;
        }

        @NotNull
        public final AbstractLegacyTripsFragment getFragment() {
            return this.fragment;
        }

        @NotNull
        public final AbstractC4020m0 getFragmentTransaction() {
            return this.fragmentTransaction;
        }

        public final int getId() {
            return this.id;
        }

        @NotNull
        public final TripsScreen getScreen() {
            return this.screen;
        }

        @NotNull
        public final TemplateComponent getTemplateComponent() {
            return this.templateComponent;
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.id) * 31) + this.fragment.hashCode()) * 31) + this.blockState.hashCode()) * 31) + this.templateComponent.hashCode()) * 31) + this.fragmentTransaction.hashCode()) * 31) + this.screen.hashCode();
        }

        @NotNull
        public final LoaderType toLoaderType() {
            boolean zU = StringsKt.m130301U(this.blockStateString, "HEADER", false, 2, null);
            boolean zU2 = StringsKt.m130301U(this.blockStateString, "page-title", false, 2, null);
            TripsScreen tripsScreen = this.screen;
            return (tripsScreen == TripsScreen.TRIP_ITEM_DETAILS && zU) ? LoaderType.TID_HEADER : (tripsScreen == TripsScreen.TRIP_LIST && zU2) ? LoaderType.TRIP_LIST_CARDS : LoaderType.DEFAULT;
        }

        @NotNull
        public String toString() {
            return "LoadingState(id=" + this.id + ", fragment=" + this.fragment + ", blockState=" + this.blockState + ", templateComponent=" + this.templateComponent + ", fragmentTransaction=" + this.fragmentTransaction + ", screen=" + this.screen + ")";
        }
    }

    /* compiled from: LegacyTripBlock.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[LoaderType.values().length];
            try {
                iArr[LoaderType.TID_HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoaderType.TRIP_LIST_CARDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoaderType.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[LegacyTripTemplateLoadingState.values().length];
            try {
                iArr2[LegacyTripTemplateLoadingState.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[LegacyTripTemplateLoadingState.REFRESHING.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[LegacyTripTemplateLoadingState.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[LegacyTripTemplateLoadingState.LOADING.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[LegacyTripTemplateLoadingState.LOADED_AND_RENDERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public /* synthetic */ LegacyTripBlock(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckAndHandlePageLoadingState$lambda$18(LegacyTripBlock legacyTripBlock, TripTemplateBlockState tripTemplateBlockState, TripsScreen tripsScreen, InterfaceC53449i1 interfaceC53449i1, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        legacyTripBlock.CheckAndHandlePageLoadingState(tripTemplateBlockState, tripsScreen, interfaceC53449i1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposeLegacyView$lambda$11$lambda$10(LegacyTripBlock legacyTripBlock, AbstractLegacyTripsFragment abstractLegacyTripsFragment, TripsScreen tripsScreen, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, boolean z14, LoaderType loaderType) {
        Intrinsics.checkNotNullParameter(loaderType, "loaderType");
        legacyTripBlock.handlePageLoadingState(abstractLegacyTripsFragment, tripsScreen, interfaceC53449i1, interfaceC53449i12, z14, loaderType);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposeLegacyView$lambda$13(LegacyTripBlock legacyTripBlock, Modifier modifier, AbstractLegacyTripsFragment abstractLegacyTripsFragment, TripTemplateBlockState tripTemplateBlockState, TemplateComponent templateComponent, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        legacyTripBlock.ComposeLegacyView(modifier, abstractLegacyTripsFragment, tripTemplateBlockState, templateComponent, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ComposeLegacyView$lambda$2(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ComposeLegacyView$lambda$3(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposeLegacyView$lambda$9$lambda$8(AbstractC76863d abstractC76863d, AbstractLegacyTripsFragment abstractLegacyTripsFragment, Function1 function1) {
        Template template = (Template) abstractC76863d.mo240752a();
        if (template != null && (abstractLegacyTripsFragment instanceof LegacyNonTemplateTripsFragment)) {
            function1.invoke(template);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LegacyLoadingBlock$lambda$14(LegacyTripBlock legacyTripBlock, TripsScreen tripsScreen, AbstractLegacyTripsFragment abstractLegacyTripsFragment, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        legacyTripBlock.LegacyLoadingBlock(tripsScreen, abstractLegacyTripsFragment, interfaceC53449i1, interfaceC53449i12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addFragmentWithLoadingStateChangeListener$lambda$16(Function2 function2, LoaderType loaderType, Function3 function3, LegacyTripBlock legacyTripBlock, LoadingState loadingState, InterfaceC53449i1 interfaceC53449i1, Function1 function1, Function2 function22, Function0 function0, String str, LegacyTripTemplateLoadingState fragmentLoadingState, boolean z14) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(fragmentLoadingState, "fragmentLoadingState");
        int i14 = WhenMappings.$EnumSwitchMapping$1[fragmentLoadingState.ordinal()];
        if (i14 == 1) {
            Boolean bool = Boolean.FALSE;
            function2.invoke(bool, loaderType);
            function3.invoke(Boolean.valueOf(z14), legacyTripBlock.getBlockId(), loadingState.getTemplateComponent());
            interfaceC53449i1.setValue(bool);
        } else if (i14 == 2) {
            function2.invoke(Boolean.FALSE, loaderType);
            function1.invoke(legacyTripBlock.getBlockId());
        } else if (i14 == 3) {
            function2.invoke(Boolean.FALSE, loaderType);
            function22.invoke(legacyTripBlock.getBlockId(), loadingState.getTemplateComponent());
        } else if (i14 == 4) {
            function2.invoke(Boolean.TRUE, loaderType);
            function0.invoke();
        } else {
            if (i14 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            if (loaderType == LoaderType.TRIP_LIST_CARDS) {
                interfaceC53449i1.setValue(Boolean.FALSE);
            }
        }
        return Unit.f159932a;
    }

    public final void CheckAndHandlePageLoadingState(@NotNull final TripTemplateBlockState blockState, @NotNull final TripsScreen screen, @NotNull final InterfaceC53449i1<Boolean> areTripListCardsLoading, @NotNull final Function2<? super Boolean, ? super LoaderType, Unit> onPageLoadingState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(blockState, "blockState");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(areTripListCardsLoading, "areTripListCardsLoading");
        Intrinsics.checkNotNullParameter(onPageLoadingState, "onPageLoadingState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-599996414);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(blockState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(screen) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(areTripListCardsLoading) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onPageLoadingState) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-599996414, i15, -1, "com.expedia.trips.template.block.catalog.LegacyTripBlock.CheckAndHandlePageLoadingState (LegacyTripBlock.kt:239)");
            }
            interfaceC3048aMo12172C.mo12271u(1228854661);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(blockState);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
                companion.getSerializersModule();
                objMo12199O = companion.mo175549c(TripTemplateBlockState.INSTANCE.serializer(), blockState);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            boolean zU = StringsKt.m130301U((String) objMo12199O, "page-title", false, 2, null);
            if (screen == TripsScreen.TRIP_LIST && zU) {
                onPageLoadingState.invoke(areTripListCardsLoading.getValue(), LoaderType.TRIP_LIST_CARDS);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.catalog.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LegacyTripBlock.CheckAndHandlePageLoadingState$lambda$18(this.f55184d, blockState, screen, areTripListCardsLoading, onPageLoadingState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ComposeLegacyView(androidx.compose.p019ui.Modifier r27, @org.jetbrains.annotations.NotNull final com.expedia.trips.legacy.AbstractLegacyTripsFragment r28, @org.jetbrains.annotations.NotNull final com.expedia.trips.legacy.TripTemplateBlockState r29, @org.jetbrains.annotations.NotNull final com.expedia.bookings.data.template.TemplateComponent r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 835
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.template.block.catalog.LegacyTripBlock.ComposeLegacyView(androidx.compose.ui.Modifier, com.expedia.trips.legacy.AbstractLegacyTripsFragment, com.expedia.trips.legacy.TripTemplateBlockState, com.expedia.bookings.data.template.TemplateComponent, androidx.compose.runtime.a, int, int):void");
    }

    public final void LegacyLoadingBlock(@NotNull final TripsScreen screen, @NotNull final AbstractLegacyTripsFragment fragment, @NotNull final InterfaceC53449i1<Boolean> isLoading, @NotNull final InterfaceC53449i1<LoaderType> loaderType, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(isLoading, "isLoading");
        Intrinsics.checkNotNullParameter(loaderType, "loaderType");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(860647502);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(screen) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(fragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(isLoading) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(loaderType) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(860647502, i15, -1, "com.expedia.trips.template.block.catalog.LegacyTripBlock.LegacyLoadingBlock (LegacyTripBlock.kt:162)");
            }
            if ((isLoading.getValue().booleanValue() && (fragment instanceof LegacyTripsTIDFragment)) || (screen == TripsScreen.TRIP_LIST && isLoading.getValue().booleanValue())) {
                int i16 = WhenMappings.$EnumSwitchMapping$0[loaderType.getValue().ordinal()];
                if (i16 == 1) {
                    interfaceC3048aMo12172C.mo12271u(-618793520);
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TripLoadingSkeletonLines");
                    C18518c c18518c = C18518c.f60317a;
                    int i17 = C18518c.f60318b;
                    C60875j.m190242r(C1998d1.m7351n(modifierM15206a, c18518c.m48144E5(interfaceC3048aMo12172C, i17), c18518c.m48144E5(interfaceC3048aMo12172C, i17), c18518c.m48144E5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17)), null, null, null, null, 0.0f, null, interfaceC3048aMo12172C, 0, WebSocketProtocol.PAYLOAD_SHORT);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (i16 == 2) {
                    interfaceC3048aMo12172C.mo12271u(-618278734);
                    LegacyTripsListLoadingSkeletonKt.LegacyTripsListLoadingSkeleton(interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (i16 != 3) {
                        interfaceC3048aMo12172C.mo12271u(-712699657);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(-618204644);
                    TripsLoadingSkeletonKt.TripLoadingSkeleton(1, interfaceC3048aMo12172C, 6, 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.catalog.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LegacyTripBlock.LegacyLoadingBlock$lambda$14(this.f55210d, screen, fragment, isLoading, loaderType, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void addFragmentWithLoadingStateChangeListener(@NotNull final LoadingState loadingState, @NotNull final Function3<? super Boolean, ? super String, ? super TemplateComponent, Unit> onError, @NotNull final Function1<? super String, Unit> onLoadingStart, @NotNull final Function2<? super String, ? super TemplateComponent, Unit> onLoadingComplete, @NotNull final Function0<Unit> onPullToRefreshState, @NotNull final Function2<? super Boolean, ? super LoaderType, Unit> onPageLoadState, @NotNull final InterfaceC53449i1<Boolean> areTripListCardsLoading) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(onLoadingStart, "onLoadingStart");
        Intrinsics.checkNotNullParameter(onLoadingComplete, "onLoadingComplete");
        Intrinsics.checkNotNullParameter(onPullToRefreshState, "onPullToRefreshState");
        Intrinsics.checkNotNullParameter(onPageLoadState, "onPageLoadState");
        Intrinsics.checkNotNullParameter(areTripListCardsLoading, "areTripListCardsLoading");
        final LoaderType loaderType = loadingState.toLoaderType();
        AbstractLegacyTripsFragment fragment = loadingState.getFragment();
        fragment.setArguments(C33545c.m99648b(TuplesKt.m122991a("state", loadingState.getBlockStateString()), TuplesKt.m122991a("id", getBlockId() + CollectionsKt.m123302E0(TripTemplateBlockStateKt.getSegments(loadingState.getBlockState()), null, null, null, 0, null, null, 63, null))));
        fragment.addLoadingStateChangeListener(new Function3() { // from class: com.expedia.trips.template.block.catalog.b
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return LegacyTripBlock.addFragmentWithLoadingStateChangeListener$lambda$16(onPageLoadState, loaderType, onError, this, loadingState, areTripListCardsLoading, onLoadingStart, onLoadingComplete, onPullToRefreshState, (String) obj, (LegacyTripTemplateLoadingState) obj2, ((Boolean) obj3).booleanValue());
            }
        });
        loadingState.getFragmentTransaction().m18379b(loadingState.getId(), loadingState.getFragment());
    }

    public final void handlePageLoadingState(@NotNull AbstractLegacyTripsFragment fragment, @NotNull TripsScreen screen, @NotNull InterfaceC53449i1<Boolean> isLoading, @NotNull InterfaceC53449i1<LoaderType> loaderTypeState, boolean loadingState, @NotNull LoaderType loaderType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(isLoading, "isLoading");
        Intrinsics.checkNotNullParameter(loaderTypeState, "loaderTypeState");
        Intrinsics.checkNotNullParameter(loaderType, "loaderType");
        if ((fragment instanceof LegacyTripsTIDFragment) || (screen == TripsScreen.TRIP_LIST && !(fragment instanceof LegacyTripsFabFragment))) {
            isLoading.setValue(Boolean.valueOf(loadingState));
            loaderTypeState.setValue(loaderType);
            if (isLoading.getValue().booleanValue()) {
                return;
            }
            loaderTypeState.setValue(LoaderType.DEFAULT);
        }
    }

    private LegacyTripBlock(String str) {
        super(str);
    }
}
