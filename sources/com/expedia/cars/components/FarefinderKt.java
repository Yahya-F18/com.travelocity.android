package com.expedia.cars.components;

import android.content.res.Resources;
import androidx.compose.animation.C1802b;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1827n;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1804c;
import androidx.compose.animation.InterfaceC1809e;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.cars.C13193R;
import com.expedia.cars.analytics.LinkName;
import com.expedia.cars.analytics.RefererId;
import com.expedia.cars.components.FarefinderKt;
import com.expedia.cars.data.CarSearchParamsData;
import com.expedia.cars.navigation.Screen;
import com.expedia.cars.search.CarSearchInputParamsKt;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expedia.cars.search.FareFinderErrorType;
import com.expedia.cars.search.FieldErrors;
import com.expedia.cars.utils.FareFinderIcons;
import com.expedia.cars.utils.FareFinderTestTags;
import com.expedia.cars.utils.ResourceExtensionsKt;
import com.expedia.cars.utils.TimeFormattersKt;
import com.expediagroup.egds.components.core.composables.C18448p;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.ArrayList;
import java.util.List;
import jc3.C36494c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75354a;
import kotlin.C75356c;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.StringsKt;
import nq2.EnumC55896a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77022g;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p689w1.EnumC78664a;
import sb3.EnumC68191p;
import sb3.IconData;
import sb3.Option;
import tl.CarAnalytics;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: Farefinder.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a®\u0001\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aD\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\b2!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a«\u0001\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0010\u001a\u00020\b2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00060\u00042!\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a]\u0010(\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050!2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$2\b\u0010&\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b(\u0010)\u001aQ\u0010-\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u00052\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b-\u0010.\u001a9\u00101\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b1\u00102¨\u00063"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/cars/data/CarSearchParamsData;", "carSearchParamsData", "Lkotlin/Function1;", "", "", "onNavigate", "", "isExpanded", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "action", "openCalendarDialog", "Lcom/expedia/cars/search/FieldErrors;", "error", "isLoading", "isDropOffSame", "Lnq2/a;", "searchEditClickType", "Lkotlin/ParameterName;", "name", "isChecked", "onDropOffCheckboxClicked", "AnimateFareFinder", "(Landroidx/compose/ui/Modifier;Lcom/expedia/cars/data/CarSearchParamsData;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/expedia/cars/search/FieldErrors;ZZLnq2/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "visible", "isFarefinder", "content", "AnimateFarefinderContent", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "onClick", "FareFinder", "(Lcom/expedia/cars/data/CarSearchParamsData;Lcom/expedia/cars/search/FieldErrors;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", UrlParamsAndKeys.optionsParam, PillElement.JSON_PROPERTY_LABEL, "Lsb3/s;", "leadingIconData", "value", "Lsb3/t;", "FareFinderTimeInput", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Ljava/lang/String;Lsb3/s;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "location", "isDropOffLocationSame", "isDropOff", "FareFinderLocationInput", "(Ljava/lang/String;ZZLandroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "paramsData", GrowthMobileProviderImpl.MESSAGE, "validate", "(Lcom/expedia/cars/data/CarSearchParamsData;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)Z", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FarefinderKt {

    /* compiled from: Farefinder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.components.FarefinderKt$AnimateFareFinder$2 */
    public static final class C132262 implements Function3<Boolean, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<CarSearchResultsEvent, Unit> $action;
        final /* synthetic */ CarSearchParamsData $carSearchParamsData;
        final /* synthetic */ FieldErrors $error;
        final /* synthetic */ boolean $isDropOffSame;
        final /* synthetic */ boolean $isLoading;
        final /* synthetic */ Function1<Boolean, Unit> $onDropOffCheckboxClicked;
        final /* synthetic */ Function1<String, Unit> $onNavigate;
        final /* synthetic */ Function1<Boolean, Unit> $openCalendarDialog;
        final /* synthetic */ EnumC55896a $searchEditClickType;

        /* JADX WARN: Multi-variable type inference failed */
        public C132262(CarSearchParamsData carSearchParamsData, FieldErrors fieldErrors, Function1<? super Boolean, Unit> function1, Function1<? super CarSearchResultsEvent, Unit> function12, Function1<? super String, Unit> function13, boolean z14, Function1<? super Boolean, Unit> function14, EnumC55896a enumC55896a, boolean z15) {
            this.$carSearchParamsData = carSearchParamsData;
            this.$error = fieldErrors;
            this.$openCalendarDialog = function1;
            this.$action = function12;
            this.$onNavigate = function13;
            this.$isDropOffSame = z14;
            this.$onDropOffCheckboxClicked = function14;
            this.$searchEditClickType = enumC55896a;
            this.$isLoading = z15;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CarSearchParamsData carSearchParamsData, String str, Function1 function1, boolean z14) {
            if (FarefinderKt.validate(carSearchParamsData, str, z14, function1)) {
                function1.invoke(new CarSearchResultsEvent.FetchResults(CarSearchInputParamsKt.getPrimarySearchCriteria(carSearchParamsData), null, null, true, 6, null));
                function1.invoke(new CarSearchResultsEvent.SendAnalytics(new CarAnalytics("", LinkName.CHANGE_SEARCH_BUTTON, RefererId.CHANGE_SEARCH_BUTTON)));
                function1.invoke(new CarSearchResultsEvent.UpdateFareFinderState(false, false, false, 2, null));
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(boolean z14, Function1 function1) {
            if (!z14) {
                function1.invoke(new CarSearchResultsEvent.UpdateFareFinderState(true, false, false, 6, null));
                function1.invoke(new CarSearchResultsEvent.SendAnalytics(new CarAnalytics("", LinkName.SEARCH_PLAYBACK_CLICKED, RefererId.SEARCH_PLAYBACK_CLICKED)));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(bool.booleanValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12274v(z14) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1894656300, i14, -1, "com.expedia.cars.components.AnimateFareFinder.<anonymous> (Farefinder.kt:109)");
            }
            if (z14) {
                interfaceC3048a.mo12271u(-408743245);
                final String strM223057b = C71330i.m223057b(C13193R.string.car_farefinder_drop_off_error, interfaceC3048a, 0);
                CarSearchParamsData carSearchParamsData = this.$carSearchParamsData;
                FieldErrors fieldErrors = this.$error;
                Function1<Boolean, Unit> function1 = this.$openCalendarDialog;
                Function1<CarSearchResultsEvent, Unit> function12 = this.$action;
                Function1<String, Unit> function13 = this.$onNavigate;
                boolean z15 = this.$isDropOffSame;
                Function1<Boolean, Unit> function14 = this.$onDropOffCheckboxClicked;
                interfaceC3048a.mo12271u(1095207920);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$carSearchParamsData) | interfaceC3048a.mo12268t(strM223057b) | interfaceC3048a.mo12268t(this.$action);
                final CarSearchParamsData carSearchParamsData2 = this.$carSearchParamsData;
                final Function1<CarSearchResultsEvent, Unit> function15 = this.$action;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.cars.components.o8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FarefinderKt.C132262.invoke$lambda$1$lambda$0(carSearchParamsData2, strM223057b, function15, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                FarefinderKt.FareFinder(carSearchParamsData, fieldErrors, function1, function12, function13, z15, function14, (Function1) objMo12199O, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1095244704);
                CarSearchParamsData carSearchParamsData3 = this.$carSearchParamsData;
                EnumC55896a enumC55896a = this.$searchEditClickType;
                interfaceC3048a.mo12271u(1095249526);
                boolean zMo12274v = interfaceC3048a.mo12274v(this.$isLoading) | interfaceC3048a.mo12268t(this.$action);
                final boolean z16 = this.$isLoading;
                final Function1<CarSearchResultsEvent, Unit> function16 = this.$action;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12274v || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.cars.components.p8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FarefinderKt.C132262.invoke$lambda$3$lambda$2(z16, function16);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                SearchPlaybackComponentKt.SearchPlaybackComponent(carSearchParamsData3, enumC55896a, (Function0) objMo12199O2, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: Farefinder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.components.FarefinderKt$FareFinderTimeInput$1 */
    public static final class C132281 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ String $error;
        final /* synthetic */ String $label;
        final /* synthetic */ IconData $leadingIconData;
        final /* synthetic */ LazyListState $listState;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ Function1<Option, Unit> $onClick;
        final /* synthetic */ List<String> $options;
        final /* synthetic */ InterfaceC53449i1<Option> $selection;
        final /* synthetic */ String $value;

        /* JADX WARN: Multi-variable type inference failed */
        public C132281(List<String> list, InterfaceC53449i1<Option> interfaceC53449i1, Function1<? super Option, Unit> function1, Modifier modifier, String str, String str2, IconData iconData, String str3, LazyListState lazyListState) {
            this.$options = list;
            this.$selection = interfaceC53449i1;
            this.$onClick = function1;
            this.$modifier = modifier;
            this.$label = str;
            this.$value = str2;
            this.$leadingIconData = iconData;
            this.$error = str3;
            this.$listState = lazyListState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(InterfaceC53449i1 interfaceC53449i1, Function1 function1, Option option) {
            Intrinsics.checkNotNullParameter(option, "option");
            interfaceC53449i1.setValue(option);
            function1.invoke(option);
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
                C3049b.m12472S(-1105705600, i14, -1, "com.expedia.cars.components.FareFinderTimeInput.<anonymous> (Farefinder.kt:362)");
            }
            List<String> list = this.$options;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (String str : list) {
                arrayList.add(new Option(str, str));
            }
            Option value = this.$selection.getValue();
            interfaceC3048a.mo12271u(-1672453894);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1672459238);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$selection) | interfaceC3048a.mo12268t(this.$onClick);
            final InterfaceC53449i1<Option> interfaceC53449i12 = this.$selection;
            final Function1<Option, Unit> function1 = this.$onClick;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.q8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FarefinderKt.C132281.invoke$lambda$3$lambda$2(interfaceC53449i12, function1, (Option) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C75354a.m236218b(arrayList, value, (Function1) objMo12199O2, interfaceC53449i1, this.$modifier, null, this.$label, this.$value, this.$leadingIconData, false, this.$error, false, false, this.$listState, interfaceC3048a, (IconData.f272847d << 24) | 3072, 0, 6688);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AnimateFareFinder(androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull final com.expedia.cars.data.CarSearchParamsData r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r26, final boolean r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.search.CarSearchResultsEvent, kotlin.Unit> r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r29, final com.expedia.cars.search.FieldErrors r30, boolean r31, boolean r32, @org.jetbrains.annotations.NotNull final nq2.EnumC55896a r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 703
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.FarefinderKt.AnimateFareFinder(androidx.compose.ui.Modifier, com.expedia.cars.data.CarSearchParamsData, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, com.expedia.cars.search.FieldErrors, boolean, boolean, nq2.a, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimateFareFinder$lambda$4$lambda$3$lambda$2(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        C77035t.m241644j0(semantics, C77022g.INSTANCE.m241425b());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimateFareFinder$lambda$5(Modifier modifier, CarSearchParamsData carSearchParamsData, Function1 function1, boolean z14, Function1 function12, Function1 function13, FieldErrors fieldErrors, boolean z15, boolean z16, EnumC55896a enumC55896a, Function1 function14, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        AnimateFareFinder(modifier, carSearchParamsData, function1, z14, function12, function13, fieldErrors, z15, z16, enumC55896a, function14, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    public static final void AnimateFarefinderContent(Modifier modifier, boolean z14, @NotNull final Function3<? super Boolean, ? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        boolean z15;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2092101169);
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
            z15 = z14;
        } else {
            z15 = z14;
            if ((i14 & 48) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
            }
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(content) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2092101169, i16, -1, "com.expedia.cars.components.AnimateFarefinderContent (Farefinder.kt:172)");
            }
            final InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            int i18 = i16;
            Boolean boolValueOf = Boolean.valueOf(z15);
            interfaceC3048aMo12172C.mo12271u(-2143170304);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC42755d);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.i8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FarefinderKt.AnimateFarefinderContent$lambda$9$lambda$8(interfaceC42755d, (InterfaceC1809e) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C1802b.m6341a(boolValueOf, modifier4, (Function1) objMo12199O, null, "FareFinder Animation", null, C76975c.m241308e(974939922, true, new Function4<InterfaceC1804c, Boolean, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.FarefinderKt.AnimateFarefinderContent.2
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1804c interfaceC1804c, Boolean bool, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC1804c, bool.booleanValue(), interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC1804c AnimatedContent, boolean z16, InterfaceC3048a interfaceC3048a2, int i19) {
                    Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(974939922, i19, -1, "com.expedia.cars.components.AnimateFarefinderContent.<anonymous> (Farefinder.kt:185)");
                    }
                    content.invoke(Boolean.valueOf(z16), interfaceC3048a2, Integer.valueOf((i19 >> 3) & 14));
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i18 >> 3) & 14) | 1597440 | ((i18 << 3) & 112), 40);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final boolean z16 = z15;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.j8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FarefinderKt.AnimateFarefinderContent$lambda$10(modifier3, z16, content, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimateFarefinderContent$lambda$10(Modifier modifier, boolean z14, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        AnimateFarefinderContent(modifier, z14, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1827n AnimateFarefinderContent$lambda$9$lambda$8(final InterfaceC42755d interfaceC42755d, InterfaceC1809e AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return AnimatedContent.mo6315c(C1802b.m6345e(C1836s.m6493G(null, new Function1() { // from class: com.expedia.cars.components.h8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(FarefinderKt.AnimateFarefinderContent$lambda$9$lambda$8$lambda$7(interfaceC42755d, ((Integer) obj).intValue()));
            }
        }, 1, null).m6605c(C1836s.m6520m(null, InterfaceC3070c.INSTANCE.m12809l(), false, null, 13, null)).m6605c(C1836s.m6522o(null, 0.3f, 1, null)), C1836s.m6499M(null, null, 3, null).m6615c(C1836s.m6487A(null, null, false, null, 15, null)).m6615c(C1836s.m6524q(null, 0.0f, 3, null))), C1802b.m6344d(false, null, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AnimateFarefinderContent$lambda$9$lambda$8$lambda$7(InterfaceC42755d interfaceC42755d, int i14) {
        return -interfaceC42755d.mo6757S0(C42759h.m134762p(10));
    }

    public static final void FareFinder(@NotNull final CarSearchParamsData carSearchParamsData, final FieldErrors fieldErrors, @NotNull final Function1<? super Boolean, Unit> openCalendarDialog, @NotNull Function1<? super CarSearchResultsEvent, Unit> function1, @NotNull Function1<? super String, Unit> onNavigate, final boolean z14, @NotNull Function1<? super Boolean, Unit> function12, @NotNull Function1<? super Boolean, Unit> function13, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        int i16;
        final Function1<? super String, Unit> function14;
        final Function1<? super Boolean, Unit> function15;
        final boolean z15;
        InterfaceC3048a interfaceC3048a2;
        final Function1<? super CarSearchResultsEvent, Unit> action = function1;
        final Function1<? super Boolean, Unit> onDropOffCheckboxClicked = function12;
        final Function1<? super Boolean, Unit> onClick = function13;
        Intrinsics.checkNotNullParameter(carSearchParamsData, "carSearchParamsData");
        Intrinsics.checkNotNullParameter(openCalendarDialog, "openCalendarDialog");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
        Intrinsics.checkNotNullParameter(onDropOffCheckboxClicked, "onDropOffCheckboxClicked");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1280161438);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(carSearchParamsData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(fieldErrors) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(openCalendarDialog) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onNavigate) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 131072 : 65536;
        }
        int i17 = i15;
        if ((1572864 & i14) == 0) {
            i16 = i17 | (interfaceC3048aMo12172C.mo12203Q(onDropOffCheckboxClicked) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288);
        } else {
            i16 = i17;
        }
        if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 8388608 : 4194304;
        }
        if ((i16 & 4793491) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function15 = openCalendarDialog;
            function14 = onNavigate;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1280161438, i16, -1, "com.expedia.cars.components.FareFinder (Farefinder.kt:200)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7561E(C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i18), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i18), 5, null), null, false, 3, null), FareFinderTestTags.Container);
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i18));
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String pickUpLocation = carSearchParamsData.getPickUpLocation();
            if (pickUpLocation == null) {
                pickUpLocation = "";
            }
            int i19 = i16;
            FareFinderLocationInput(pickUpLocation, carSearchParamsData.isDropOffLocationSame(), false, C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), FareFinderTestTags.PickupTextArea), fieldErrors != null ? fieldErrors.getPickupLocationError() : null, onNavigate, interfaceC3048aMo12172C, ((i16 << 3) & 458752) | 3456, 0);
            function14 = onNavigate;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i18)), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String strLocalDateToEEEMMMd = LocaleBasedDateFormatUtils.localDateToEEEMMMd(carSearchParamsData.getPickUpDate());
            String strLocalDateToEEEMMMd2 = LocaleBasedDateFormatUtils.localDateToEEEMMMd(carSearchParamsData.getDropOffDate());
            EnumC68191p enumC68191p = EnumC68191p.f272825m;
            Modifier modifierM15206a2 = C3519q2.m15206a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), FareFinderTestTags.PickupDateTextArea);
            String strM223057b = C71330i.m223057b(C13193R.string.pick_up_date_label, interfaceC3048aMo12172C, 0);
            IconData iconData = new IconData(ResourceExtensionsKt.toLocalResId(FareFinderIcons.ICON_DATE, null, C18515R.drawable.icon__info, interfaceC3048aMo12172C, 6, 1), C71330i.m223057b(C13193R.string.select_pick_up_travel_dates_cont_desc, interfaceC3048aMo12172C, 0), null, 4, null);
            String pickupDateError = fieldErrors != null ? fieldErrors.getPickupDateError() : null;
            String str = pickupDateError == null ? "" : pickupDateError;
            interfaceC3048aMo12172C.mo12271u(-642083997);
            int i24 = i19 & 896;
            boolean z16 = i24 == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.components.n8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FarefinderKt.FareFinder$lambda$25$lambda$15$lambda$12$lambda$11(openCalendarDialog);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i25 = IconData.f272847d;
            C75356c.m236281d(strM223057b, modifierM15206a2, enumC68191p, strLocalDateToEEEMMMd, null, str, null, iconData, null, false, false, false, 0, null, null, null, (Function0) objMo12199O, null, interfaceC3048aMo12172C, (i25 << 21) | 384, 0, 196432);
            Modifier modifierM15206a3 = C3519q2.m15206a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), FareFinderTestTags.DropOffDateTextArea);
            String strM223057b2 = C71330i.m223057b(C13193R.string.drop_off_date_label, interfaceC3048aMo12172C, 0);
            function15 = openCalendarDialog;
            IconData iconData2 = new IconData(ResourceExtensionsKt.toLocalResId(FareFinderIcons.ICON_DATE, null, C18515R.drawable.icon__info, interfaceC3048aMo12172C, 6, 1), C71330i.m223057b(C13193R.string.select_drop_off_travel_dates_cont_desc, interfaceC3048aMo12172C, 0), null, 4, null);
            String dropOffDateError = fieldErrors != null ? fieldErrors.getDropOffDateError() : null;
            String str2 = dropOffDateError == null ? "" : dropOffDateError;
            interfaceC3048aMo12172C.mo12271u(-642057726);
            boolean z17 = i24 == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z17 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.cars.components.z7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FarefinderKt.FareFinder$lambda$25$lambda$15$lambda$14$lambda$13(function15);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C75356c.m236281d(strM223057b2, modifierM15206a3, enumC68191p, strLocalDateToEEEMMMd2, null, str2, null, iconData2, null, false, false, false, 0, null, null, null, (Function0) objMo12199O2, null, interfaceC3048aMo12172C, (i25 << 21) | 384, 0, 196432);
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM7573h2 = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i18)), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h2);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            Modifier modifierM15206a4 = C3519q2.m15206a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), FareFinderTestTags.PickupTimeTextArea);
            ArrayList<String> carTimeList = TimeFormattersKt.getCarTimeList(carSearchParamsData.getTimeFormat(), carSearchParamsData.getLocalIdentifier());
            String strM223057b3 = C71330i.m223057b(C13193R.string.pick_up_time_label, interfaceC3048aMo12172C, 0);
            IconData iconData3 = new IconData(ResourceExtensionsKt.toLocalResId(FareFinderIcons.ICON_TIME, null, C18515R.drawable.icon__info, interfaceC3048aMo12172C, 6, 1), C71330i.m223057b(C13193R.string.car_pick_up_time_cont_desc, interfaceC3048aMo12172C, 0), null, 4, null);
            String pickUpTime = carSearchParamsData.getPickUpTime();
            String pickupTimeError = fieldErrors != null ? fieldErrors.getPickupTimeError() : null;
            String str3 = pickupTimeError == null ? "" : pickupTimeError;
            interfaceC3048aMo12172C.mo12271u(-642022309);
            int i26 = i19 & 7168;
            boolean z18 = i26 == 2048;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z18 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                action = function1;
                objMo12199O3 = new Function1() { // from class: com.expedia.cars.components.a8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FarefinderKt.FareFinder$lambda$25$lambda$20$lambda$17$lambda$16(action, (Option) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            } else {
                action = function1;
            }
            interfaceC3048aMo12172C.mo12262r();
            FareFinderTimeInput(modifierM15206a4, carTimeList, strM223057b3, iconData3, pickUpTime, str3, (Function1) objMo12199O3, interfaceC3048aMo12172C, i25 << 9, 0);
            Modifier modifierM15206a5 = C3519q2.m15206a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), FareFinderTestTags.DropOffTimeTextArea);
            ArrayList<String> carTimeList2 = TimeFormattersKt.getCarTimeList(carSearchParamsData.getTimeFormat(), carSearchParamsData.getLocalIdentifier());
            String strM223057b4 = C71330i.m223057b(C13193R.string.drop_off_time_label, interfaceC3048aMo12172C, 0);
            IconData iconData4 = new IconData(ResourceExtensionsKt.toLocalResId(FareFinderIcons.ICON_TIME, null, C18515R.drawable.icon__info, interfaceC3048aMo12172C, 6, 1), C71330i.m223057b(C13193R.string.car_drop_off_time_cont_desc, interfaceC3048aMo12172C, 0), null, 4, null);
            String dropOffTime = carSearchParamsData.getDropOffTime();
            String dropOffTimeError = fieldErrors != null ? fieldErrors.getDropOffTimeError() : null;
            String str4 = dropOffTimeError == null ? "" : dropOffTimeError;
            interfaceC3048aMo12172C.mo12271u(-641988644);
            boolean z19 = i26 == 2048;
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z19 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function1() { // from class: com.expedia.cars.components.b8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FarefinderKt.FareFinder$lambda$25$lambda$20$lambda$19$lambda$18(action, (Option) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            FareFinderTimeInput(modifierM15206a5, carTimeList2, strM223057b4, iconData4, dropOffTime, str4, (Function1) objMo12199O4, interfaceC3048aMo12172C, i25 << 9, 0);
            interfaceC3048aMo12172C.mo12244l();
            String strM223057b5 = C71330i.m223057b(C13193R.string.car_search_add_diff_drop_off, interfaceC3048aMo12172C, 0);
            InterfaceC53449i1<EnumC78664a> interfaceC53449i1M109051b = z14 ? C36494c.m109051b() : C36494c.m109052c();
            Modifier modifierM15206a6 = C3519q2.m15206a(companion, FareFinderTestTags.AddDropCheckBox);
            interfaceC3048aMo12172C.mo12271u(374482222);
            int i27 = i19 & 458752;
            boolean z24 = (i27 == 131072) | ((3670016 & i19) == 1048576) | (i26 == 2048);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (z24 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                z15 = z14;
                onDropOffCheckboxClicked = function12;
                objMo12199O5 = new Function1() { // from class: com.expedia.cars.components.c8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FarefinderKt.FareFinder$lambda$25$lambda$22$lambda$21(onDropOffCheckboxClicked, z15, action, (EnumC78664a) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            } else {
                z15 = z14;
                onDropOffCheckboxClicked = function12;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18448p.m46205g(strM223057b5, modifierM15206a6, interfaceC53449i1M109051b, false, false, null, null, null, (Function1) objMo12199O5, null, interfaceC3048aMo12172C, 48, 760);
            C1811f.m6364d(c2044s, !z15, null, null, null, null, C76975c.m241308e(-1702888620, true, new Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.FarefinderKt$FareFinder$1$4
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a3, Integer num) throws Resources.NotFoundException {
                    invoke(interfaceC1813g, interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a3, int i28) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1702888620, i28, -1, "com.expedia.cars.components.FareFinder.<anonymous>.<anonymous> (Farefinder.kt:326)");
                    }
                    String dropOffLocation = carSearchParamsData.getDropOffLocation();
                    if (dropOffLocation == null) {
                        dropOffLocation = "";
                    }
                    String str5 = dropOffLocation;
                    boolean zIsDropOffLocationSame = carSearchParamsData.isDropOffLocationSame();
                    Modifier modifierM15206a7 = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), FareFinderTestTags.DropOffTextArea);
                    FieldErrors fieldErrors2 = fieldErrors;
                    FarefinderKt.FareFinderLocationInput(str5, zIsDropOffLocationSame, true, modifierM15206a7, fieldErrors2 != null ? fieldErrors2.getDropOffLocationError() : null, function14, interfaceC3048a3, 3456, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 30);
            Modifier modifierM15206a7 = C3519q2.m15206a(c2044s.mo7548c(companion, companion2.m12804g()), FareFinderTestTags.ChangeSearch);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), null, C71330i.m223057b(C13193R.string.car_fare_finder_change_search_button, interfaceC3048aMo12172C, 0), false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(374519966);
            boolean z25 = (i27 == 131072) | ((29360128 & i19) == 8388608);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (z25 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                onClick = function13;
                objMo12199O6 = new Function0() { // from class: com.expedia.cars.components.d8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FarefinderKt.FareFinder$lambda$25$lambda$24$lambda$23(onClick, z15);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            } else {
                onClick = function13;
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O6, modifierM15206a7, null, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Function1<? super Boolean, Unit> function16 = function15;
            final Function1<? super Boolean, Unit> function17 = onDropOffCheckboxClicked;
            final Function1<? super Boolean, Unit> function18 = onClick;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.e8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FarefinderKt.FareFinder$lambda$26(carSearchParamsData, fieldErrors, function16, action, function14, z14, function17, function18, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FareFinder$lambda$25$lambda$15$lambda$12$lambda$11(Function1 function1) {
        function1.invoke(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FareFinder$lambda$25$lambda$15$lambda$14$lambda$13(Function1 function1) {
        function1.invoke(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FareFinder$lambda$25$lambda$20$lambda$17$lambda$16(Function1 function1, Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new CarSearchResultsEvent.UpdateSearchTime(it.getLabel(), null, 2, null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FareFinder$lambda$25$lambda$20$lambda$19$lambda$18(Function1 function1, Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new CarSearchResultsEvent.UpdateSearchTime(null, it.getLabel(), 1, null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FareFinder$lambda$25$lambda$22$lambda$21(Function1 function1, boolean z14, Function1 function12, EnumC78664a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(Boolean.valueOf(!z14));
        function12.invoke(CarSearchResultsEvent.ResetDropOffLocation.INSTANCE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FareFinder$lambda$25$lambda$24$lambda$23(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(!z14));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FareFinder$lambda$26(CarSearchParamsData carSearchParamsData, FieldErrors fieldErrors, Function1 function1, Function1 function12, Function1 function13, boolean z14, Function1 function14, Function1 function15, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        FareFinder(carSearchParamsData, fieldErrors, function1, function12, function13, z14, function14, function15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FareFinderLocationInput(final java.lang.String r30, final boolean r31, final boolean r32, androidx.compose.p019ui.Modifier r33, final java.lang.String r34, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.FarefinderKt.FareFinderLocationInput(java.lang.String, boolean, boolean, androidx.compose.ui.Modifier, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FareFinderLocationInput$lambda$33$lambda$32(String str, InterfaceC53449i1 interfaceC53449i1, int i14, C42759h c42759h, C42759h c42759h2) {
        if (i14 == 0) {
            return Unit.f159932a;
        }
        int iM134769v = (int) (c42759h2.m134769v() / C42759h.m134762p(c42759h.m134769v() / i14));
        int iM123969g = C41123b.m123969g(iM134769v - 4, 0);
        if (str == null) {
            str = "";
        }
        if (iM134769v < 4 || str.length() <= iM123969g) {
            interfaceC53449i1.setValue(str);
        } else {
            String strSubstring = str.substring(0, iM123969g);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            interfaceC53449i1.setValue(strSubstring + "...");
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FareFinderLocationInput$lambda$35$lambda$34(Function1 function1, boolean z14) {
        function1.invoke(Screen.Suggestions.INSTANCE.createRoute(z14));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FareFinderLocationInput$lambda$36(String str, boolean z14, boolean z15, Modifier modifier, String str2, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        FareFinderLocationInput(str, z14, z15, modifier, str2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void FareFinderTimeInput(Modifier modifier, @NotNull final List<String> options, @NotNull final String label, @NotNull final IconData leadingIconData, final String str, @NotNull final String error, @NotNull final Function1<? super Option, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(leadingIconData, "leadingIconData");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1186577803);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(options) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(label) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(leadingIconData) : interfaceC3048aMo12172C.mo12203Q(leadingIconData) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(error) ? 131072 : 65536;
        }
        if ((i15 & 64) != 0) {
            i16 |= 1572864;
        } else if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i16) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1186577803, i16, -1, "com.expedia.cars.components.FareFinderTimeInput (Farefinder.kt:358)");
            }
            interfaceC3048aMo12172C.mo12271u(1314519770);
            boolean z14 = (57344 & i16) == 16384;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(str != null ? new Option(str, str) : null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            AppThemeKt.AppTheme(C76975c.m241308e(-1105705600, true, new C132281(options, (InterfaceC53449i1) objMo12199O, onClick, modifier4, label, str, leadingIconData, error, C2079a0.m7737c(CollectionsKt.m123369z0(options, str), 0, interfaceC3048aMo12172C, 0, 2)), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.k8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FarefinderKt.FareFinderTimeInput$lambda$29(modifier3, options, label, leadingIconData, str, error, onClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FareFinderTimeInput$lambda$29(Modifier modifier, List list, String str, IconData iconData, String str2, String str3, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        FareFinderTimeInput(modifier, list, str, iconData, str2, str3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final boolean validate(@NotNull CarSearchParamsData paramsData, @NotNull String message, boolean z14, @NotNull Function1<? super CarSearchResultsEvent, Unit> action) {
        String dropOffLocation;
        Intrinsics.checkNotNullParameter(paramsData, "paramsData");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(action, "action");
        String dropOffLocationId = paramsData.getDropOffLocationId();
        boolean z15 = (z14 && ((dropOffLocationId == null || StringsKt.m130339n0(dropOffLocationId)) && ((dropOffLocation = paramsData.getDropOffLocation()) == null || StringsKt.m130339n0(dropOffLocation)))) ? false : true;
        if (!z15) {
            action.invoke(new CarSearchResultsEvent.UpdateFieldErrors(FareFinderErrorType.DROP_OFF_LOC_NOT_FOUND.getType(), message));
        }
        return z15;
    }
}
