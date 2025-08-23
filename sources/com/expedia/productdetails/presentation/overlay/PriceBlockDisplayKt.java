package com.expedia.productdetails.presentation.overlay;

import al2.C1343v;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.productdetails.C17195R;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.presentation.components.PriceSummaryComponent;
import com.expedia.productdetails.presentation.overlay.PriceBlockDisplayKt;
import ig2.PropertyUnitCategorizationFeatureConfig;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertyDateRangeInput;
import md0.PropertySearchCriteriaInput;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import rz2.C66892f0;
import vj0.InterfaceC77835d;
import zg2.AbstractC87321w;
import zg2.C87286m2;
import zg2.C87294o2;
import zg2.PriceSummaryBottomSheetState;

/* compiled from: PriceBlockDisplay.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a]\u0010\u000f\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00002\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "Lkotlin/Function0;", "onDismissSheet", "Lzg2/r;", "showPriceBlockDisplay", "Lvj0/d;", "signalProvider", "PriceBlockDisplay", "(Ln0/d3;Ln0/d3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lzg2/r;Lvj0/d;Landroidx/compose/runtime/a;I)V", "product-details_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PriceBlockDisplayKt {

    /* compiled from: PriceBlockDisplay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.productdetails.presentation.overlay.PriceBlockDisplayKt$PriceBlockDisplay$5 */
    public static final class C173435 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ InterfaceC53426d3<UniversalDetailsInputState> $detailsParamState;
        final /* synthetic */ InterfaceC53426d3<UniversalDetailsState> $detailsState;
        final /* synthetic */ Function1<ProductDetailsAction, Unit> $onAction;
        final /* synthetic */ String $propertyId;
        final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> $propertySearchCriteria;
        final /* synthetic */ InterfaceC77835d $signalProvider;

        /* JADX WARN: Multi-variable type inference failed */
        public C173435(InterfaceC53426d3<UniversalDetailsInputState> interfaceC53426d3, InterfaceC53426d3<UniversalDetailsState> interfaceC53426d32, Function1<? super ProductDetailsAction, Unit> function1, Context context, InterfaceC77835d interfaceC77835d, String str, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0) {
            this.$detailsParamState = interfaceC53426d3;
            this.$detailsState = interfaceC53426d32;
            this.$onAction = function1;
            this.$context = context;
            this.$signalProvider = interfaceC77835d;
            this.$propertyId = str;
            this.$propertySearchCriteria = abstractC46506w0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, Context context, InterfaceC77835d interfaceC77835d, String str, AbstractC46506w0 abstractC46506w0, AbstractC87321w priceSummaryAction) {
            PrimaryPropertyCriteriaInput primary;
            AbstractC46506w0<PropertyDateRangeInput> abstractC46506w0M153515c;
            Intrinsics.checkNotNullParameter(priceSummaryAction, "priceSummaryAction");
            PriceSummaryComponent.Companion companion = PriceSummaryComponent.INSTANCE;
            PropertySearchCriteriaInput propertySearchCriteriaInput = (PropertySearchCriteriaInput) abstractC46506w0.m146515a();
            companion.onPropertyPriceSummaryAction$product_details_release(priceSummaryAction, function1, new PriceSummaryComponent.Companion.ActionConfig(context, interfaceC77835d, str, (propertySearchCriteriaInput == null || (primary = propertySearchCriteriaInput.getPrimary()) == null || (abstractC46506w0M153515c = primary.m153515c()) == null) ? null : abstractC46506w0M153515c.m146515a()));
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
                C3049b.m12472S(-995826413, i14, -1, "com.expedia.productdetails.presentation.overlay.PriceBlockDisplay.<anonymous> (PriceBlockDisplay.kt:60)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            String id4 = this.$detailsParamState.getValue().getDetailParams().getId();
            AbstractC46506w0<PropertySearchCriteriaInput> propertySearchCriteriaInput = UniversalDetailsInputStateKt.getPropertySearchCriteriaInput(this.$detailsParamState.getValue());
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0.Present presentM146518b = companion.m146518b(Boolean.FALSE);
            Boolean bool = Boolean.TRUE;
            AbstractC46506w0.Present presentM146518b2 = companion.m146518b(bool);
            AbstractC46506w0.Present presentM146518b3 = companion.m146518b(bool);
            AbstractC46506w0.Present presentM146518b4 = companion.m146518b(bool);
            PropertyUnitCategorizationFeatureConfig unitCategorizationFeatureConfig = this.$detailsState.getValue().getUnitCategorizationFeatureConfig();
            boolean zOrFalse = BoolExtensionsKt.orFalse(unitCategorizationFeatureConfig != null ? Boolean.valueOf(unitCategorizationFeatureConfig.getIsLoyaltyActive()) : null);
            interfaceC3048a.mo12271u(1478969613);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction) | interfaceC3048a.mo12203Q(this.$context) | interfaceC3048a.mo12203Q(this.$signalProvider) | interfaceC3048a.mo12268t(this.$propertyId) | interfaceC3048a.mo12203Q(this.$propertySearchCriteria);
            final Function1<ProductDetailsAction, Unit> function1 = this.$onAction;
            final Context context = this.$context;
            final InterfaceC77835d interfaceC77835d = this.$signalProvider;
            final String str = this.$propertyId;
            final AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0 = this.$propertySearchCriteria;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.productdetails.presentation.overlay.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PriceBlockDisplayKt.C173435.invoke$lambda$1$lambda$0(function1, context, interfaceC77835d, str, abstractC46506w0, (AbstractC87321w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            final String str2 = this.$propertyId;
            final AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w02 = this.$propertySearchCriteria;
            C87294o2.m274180b(null, id4, propertySearchCriteriaInput, presentM146518b, presentM146518b2, presentM146518b3, presentM146518b4, null, null, null, false, null, null, null, null, modifierM7573h, zOrFalse, true, (Function1) objMo12199O, C76975c.m241308e(1652692020, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.overlay.PriceBlockDisplayKt.PriceBlockDisplay.5.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                    if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1652692020, i15, -1, "com.expedia.productdetails.presentation.overlay.PriceBlockDisplay.<anonymous>.<anonymous> (PriceBlockDisplay.kt:83)");
                    }
                    C1343v.m4313b(C66892f0.m209675E(interfaceC3048a2, 0), str2, abstractC46506w02, null, null, null, false, null, null, null, false, interfaceC3048a2, 0, 6, 1016);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), interfaceC3048a, 0, 818085888, 32641);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void PriceBlockDisplay(@NotNull final InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull final InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull final Function1<? super ProductDetailsAction, Unit> onAction, @NotNull final Function0<Unit> onDismissSheet, @NotNull final PriceSummaryBottomSheetState showPriceBlockDisplay, @NotNull final InterfaceC77835d signalProvider, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(onDismissSheet, "onDismissSheet");
        Intrinsics.checkNotNullParameter(showPriceBlockDisplay, "showPriceBlockDisplay");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1577606322);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(detailsState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(detailsParamState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismissSheet) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (32768 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(showPriceBlockDisplay) : interfaceC3048aMo12172C.mo12203Q(showPriceBlockDisplay) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(signalProvider) ? 131072 : 65536;
        }
        int i16 = i15;
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1577606322, i16, -1, "com.expedia.productdetails.presentation.overlay.PriceBlockDisplay (PriceBlockDisplay.kt:36)");
            }
            interfaceC3048aMo12172C.mo12271u(-1226695358);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            String id4 = detailsParamState.getValue().getDetailParams().getId();
            AbstractC46506w0<PropertySearchCriteriaInput> propertySearchCriteriaInput = UniversalDetailsInputStateKt.getPropertySearchCriteriaInput(detailsParamState.getValue());
            interfaceC3048aMo12172C.mo12271u(-1226686543);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(showPriceBlockDisplay, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            String strM223057b = C71330i.m223057b(C17195R.string.availability_snack_bar_error_message, interfaceC3048aMo12172C, 0);
            String strM223057b2 = C71330i.m223057b(C17195R.string.availability_snack_bar_error_action, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1226674405);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.productdetails.presentation.overlay.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PriceBlockDisplayKt.PriceBlockDisplay$lambda$3$lambda$2(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function0 function0 = (Function0) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1226671525);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: com.expedia.productdetails.presentation.overlay.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PriceBlockDisplayKt.PriceBlockDisplay$lambda$5$lambda$4(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            Function0 function02 = (Function0) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1226667116);
            boolean z14 = (i16 & 896) == 256;
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: com.expedia.productdetails.presentation.overlay.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PriceBlockDisplayKt.PriceBlockDisplay$lambda$7$lambda$6(onAction, (AbstractC87321w.DatesChanged) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87286m2.m274140h(interfaceC53449i12, id4, propertySearchCriteriaInput, interfaceC53449i1, strM223057b, strM223057b2, function0, onDismissSheet, function02, (Function1) objMo12199O5, C76975c.m241308e(-995826413, true, new C173435(detailsParamState, detailsState, onAction, context, signalProvider, id4, propertySearchCriteriaInput), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 << 12) & 29360128) | 102239238, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productdetails.presentation.overlay.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceBlockDisplayKt.PriceBlockDisplay$lambda$8(detailsState, detailsParamState, onAction, onDismissSheet, showPriceBlockDisplay, signalProvider, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceBlockDisplay$lambda$3$lambda$2(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceBlockDisplay$lambda$5$lambda$4(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceBlockDisplay$lambda$7$lambda$6(Function1 function1, AbstractC87321w.DatesChanged it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new ProductDetailsAction.UpdateDates(it.getInput()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceBlockDisplay$lambda$8(InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, Function1 function1, Function0 function0, PriceSummaryBottomSheetState priceSummaryBottomSheetState, InterfaceC77835d interfaceC77835d, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        PriceBlockDisplay(interfaceC53426d3, interfaceC53426d32, function1, function0, priceSummaryBottomSheetState, interfaceC77835d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
