package com.expedia.productdetails.presentation.components;

import ah1.ChoreographyConfig;
import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.featureconfig.SatelliteFeatureConfigManager;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.LocalDateGraphQLExtensionKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.data.SnackbarModel;
import com.expedia.data.UniversalSearchParamsKt;
import com.expedia.productdetails.C17195R;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.DevicePaddingModifiersKt;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expedia.productdetails.presentation.components.PriceSummaryComponent;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lf2.C43751a;
import ma.AbstractC46506w0;
import md0.DateInput;
import md0.DateRangeInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertyDateRangeInput;
import md0.PropertySearchCriteriaInput;
import md0.lr2;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import vj0.InterfaceC77835d;
import zg2.AbstractC87321w;
import zg2.C87307s;

/* compiled from: PriceSummaryComponent.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JM\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0003¢\u0006\u0004\b\u0015\u0010\u0016JO\u0010\u001c\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0017¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010#\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/PriceSummaryComponent;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", SatelliteFeatureConfigManager.PREFS_FILE_NAME, "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "<init>", "(Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Landroidx/compose/ui/Modifier;", "modifier", "", "propertyId", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", ProductDetailsIdentifiers.TEST_TAG_PROPERTY_PRICE_SUMMARY, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lma/w0;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "isEnabled", "()Z", "Companion", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PriceSummaryComponent extends ProductDetailsComponent {

    @NotNull
    private final ProductFlavourFeatureConfig featureConfig;

    @NotNull
    private final TnLEvaluator tnlEvaluator;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PriceSummaryComponent.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000e2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/PriceSummaryComponent$Companion;", "", "<init>", "()V", "Lzg2/w$f;", "propertyPriceSummaryAction", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onProductDetailsAction", "Lmd0/k03;", "currentDates", "upsellBannerNewEndDate", "(Lzg2/w$f;Lkotlin/jvm/functions/Function1;Lmd0/k03;)V", "Lzg2/w;", "Lcom/expedia/productdetails/presentation/components/PriceSummaryComponent$Companion$ActionConfig;", "config", "onPropertyPriceSummaryAction$product_details_release", "(Lzg2/w;Lkotlin/jvm/functions/Function1;Lcom/expedia/productdetails/presentation/components/PriceSummaryComponent$Companion$ActionConfig;)V", "onPropertyPriceSummaryAction", "ActionConfig", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {

        /* compiled from: PriceSummaryComponent.kt */
        @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\b\b\u0001\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J:\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010\u0017¨\u0006("}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/PriceSummaryComponent$Companion$ActionConfig;", "", "Landroid/content/Context;", "context", "Lvj0/d;", "signalProvider", "", "propertyId", "Lmd0/k03;", "currentDates", "<init>", "(Landroid/content/Context;Lvj0/d;Ljava/lang/String;Lmd0/k03;)V", "component1", "()Landroid/content/Context;", "", "resId", "getString", "(I)Ljava/lang/String;", "component2", "()Lvj0/d;", "component3", "()Ljava/lang/String;", "component4", "()Lmd0/k03;", "copy", "(Landroid/content/Context;Lvj0/d;Ljava/lang/String;Lmd0/k03;)Lcom/expedia/productdetails/presentation/components/PriceSummaryComponent$Companion$ActionConfig;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/content/Context;", "Lvj0/d;", "getSignalProvider", "Ljava/lang/String;", "getPropertyId", "Lmd0/k03;", "getCurrentDates", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class ActionConfig {
            public static final int $stable = 8;

            @NotNull
            private final Context context;
            private final PropertyDateRangeInput currentDates;

            @NotNull
            private final String propertyId;

            @NotNull
            private final InterfaceC77835d signalProvider;

            public ActionConfig(@NotNull Context context, @NotNull InterfaceC77835d signalProvider, @NotNull String propertyId, PropertyDateRangeInput propertyDateRangeInput) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
                Intrinsics.checkNotNullParameter(propertyId, "propertyId");
                this.context = context;
                this.signalProvider = signalProvider;
                this.propertyId = propertyId;
                this.currentDates = propertyDateRangeInput;
            }

            /* renamed from: component1, reason: from getter */
            private final Context getContext() {
                return this.context;
            }

            public static /* synthetic */ ActionConfig copy$default(ActionConfig actionConfig, Context context, InterfaceC77835d interfaceC77835d, String str, PropertyDateRangeInput propertyDateRangeInput, int i14, Object obj) {
                if ((i14 & 1) != 0) {
                    context = actionConfig.context;
                }
                if ((i14 & 2) != 0) {
                    interfaceC77835d = actionConfig.signalProvider;
                }
                if ((i14 & 4) != 0) {
                    str = actionConfig.propertyId;
                }
                if ((i14 & 8) != 0) {
                    propertyDateRangeInput = actionConfig.currentDates;
                }
                return actionConfig.copy(context, interfaceC77835d, str, propertyDateRangeInput);
            }

            @NotNull
            /* renamed from: component2, reason: from getter */
            public final InterfaceC77835d getSignalProvider() {
                return this.signalProvider;
            }

            @NotNull
            /* renamed from: component3, reason: from getter */
            public final String getPropertyId() {
                return this.propertyId;
            }

            /* renamed from: component4, reason: from getter */
            public final PropertyDateRangeInput getCurrentDates() {
                return this.currentDates;
            }

            @NotNull
            public final ActionConfig copy(@NotNull Context context, @NotNull InterfaceC77835d signalProvider, @NotNull String propertyId, PropertyDateRangeInput currentDates) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
                Intrinsics.checkNotNullParameter(propertyId, "propertyId");
                return new ActionConfig(context, signalProvider, propertyId, currentDates);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ActionConfig)) {
                    return false;
                }
                ActionConfig actionConfig = (ActionConfig) other;
                return Intrinsics.m123810e(this.context, actionConfig.context) && Intrinsics.m123810e(this.signalProvider, actionConfig.signalProvider) && Intrinsics.m123810e(this.propertyId, actionConfig.propertyId) && Intrinsics.m123810e(this.currentDates, actionConfig.currentDates);
            }

            public final PropertyDateRangeInput getCurrentDates() {
                return this.currentDates;
            }

            @NotNull
            public final String getPropertyId() {
                return this.propertyId;
            }

            @NotNull
            public final InterfaceC77835d getSignalProvider() {
                return this.signalProvider;
            }

            @NotNull
            public final String getString(int resId) {
                String string = this.context.getString(resId);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            public int hashCode() {
                int iHashCode = ((((this.context.hashCode() * 31) + this.signalProvider.hashCode()) * 31) + this.propertyId.hashCode()) * 31;
                PropertyDateRangeInput propertyDateRangeInput = this.currentDates;
                return iHashCode + (propertyDateRangeInput == null ? 0 : propertyDateRangeInput.hashCode());
            }

            @NotNull
            public String toString() {
                return "ActionConfig(context=" + this.context + ", signalProvider=" + this.signalProvider + ", propertyId=" + this.propertyId + ", currentDates=" + this.currentDates + ")";
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onPropertyPriceSummaryAction$lambda$0(ActionConfig actionConfig) {
            actionConfig.getSignalProvider().publish(new C87307s());
            return Unit.f159932a;
        }

        private final void upsellBannerNewEndDate(AbstractC87321w.UpsellBannerNewEndDate propertyPriceSummaryAction, Function1<? super ProductDetailsAction, Unit> onProductDetailsAction, PropertyDateRangeInput currentDates) {
            DateInput checkOutDate;
            LocalDate localDate;
            LocalDate localDatePlusDays;
            ProductDetailsAction.ShowSnackbar showSnackbar = null;
            DateInput checkInDate = currentDates != null ? currentDates.getCheckInDate() : null;
            DateInput dateInput = (currentDates == null || (checkOutDate = currentDates.getCheckOutDate()) == null || (localDate = UniversalSearchParamsKt.toLocalDate(checkOutDate)) == null || (localDatePlusDays = localDate.plusDays(propertyPriceSummaryAction.getDaysToAdd())) == null) ? null : LocalDateGraphQLExtensionKt.toDateInput(localDatePlusDays);
            if (checkInDate == null || dateInput == null) {
                return;
            }
            ProductDetailsAction.UpdateDates updateDates = new ProductDetailsAction.UpdateDates(new DateRangeInput(dateInput, checkInDate));
            String toastMessage = propertyPriceSummaryAction.getToastMessage();
            if (toastMessage != null && toastMessage.length() != 0) {
                String toastMessage2 = propertyPriceSummaryAction.getToastMessage();
                if (toastMessage2 == null) {
                    toastMessage2 = "";
                }
                showSnackbar = new ProductDetailsAction.ShowSnackbar(new SnackbarModel(toastMessage2, null, null, null, 2, null));
            }
            onProductDetailsAction.invoke(updateDates);
            if (showSnackbar != null) {
                onProductDetailsAction.invoke(showSnackbar);
            }
        }

        public final void onPropertyPriceSummaryAction$product_details_release(@NotNull AbstractC87321w propertyPriceSummaryAction, @NotNull Function1<? super ProductDetailsAction, Unit> onProductDetailsAction, @NotNull final ActionConfig config) {
            ProductDetailsAction loyaltyPointsSwitchChanged;
            Intrinsics.checkNotNullParameter(propertyPriceSummaryAction, "propertyPriceSummaryAction");
            Intrinsics.checkNotNullParameter(onProductDetailsAction, "onProductDetailsAction");
            Intrinsics.checkNotNullParameter(config, "config");
            if (propertyPriceSummaryAction instanceof AbstractC87321w.TravelersSelected) {
                AbstractC87321w.TravelersSelected travelersSelected = (AbstractC87321w.TravelersSelected) propertyPriceSummaryAction;
                loyaltyPointsSwitchChanged = new ProductDetailsAction.UpdateTravelers(travelersSelected.getAdults(), travelersSelected.m274300b(), travelersSelected.getPets());
            } else if (propertyPriceSummaryAction instanceof AbstractC87321w.DatesChanged) {
                loyaltyPointsSwitchChanged = new ProductDetailsAction.UpdateDates(((AbstractC87321w.DatesChanged) propertyPriceSummaryAction).getInput());
            } else {
                if (propertyPriceSummaryAction instanceof AbstractC87321w.ReserveButtonPressed) {
                    config.getSignalProvider().publish(new C43751a(new C43751a.BottomBarButtonTopic(config.getPropertyId()), null, 2, null));
                } else if (propertyPriceSummaryAction instanceof AbstractC87321w.c) {
                    loyaltyPointsSwitchChanged = new ProductDetailsAction.ShowSnackbar(new SnackbarModel(config.getString(C17195R.string.availability_snack_bar_error_message), null, config.getString(C17195R.string.availability_snack_bar_error_action), new Function0() { // from class: com.expedia.productdetails.presentation.components.u0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PriceSummaryComponent.Companion.onPropertyPriceSummaryAction$lambda$0(config);
                        }
                    }, 2, null));
                } else if (propertyPriceSummaryAction instanceof AbstractC87321w.LoyaltyPointsSwitchChanged) {
                    loyaltyPointsSwitchChanged = new ProductDetailsAction.LoyaltyPointsSwitchChanged(((AbstractC87321w.LoyaltyPointsSwitchChanged) propertyPriceSummaryAction).getPoints() == lr2.f195198h);
                } else if (propertyPriceSummaryAction instanceof AbstractC87321w.UpsellBannerNewEndDate) {
                    upsellBannerNewEndDate((AbstractC87321w.UpsellBannerNewEndDate) propertyPriceSummaryAction, onProductDetailsAction, config.getCurrentDates());
                }
                loyaltyPointsSwitchChanged = null;
            }
            if (loyaltyPointsSwitchChanged != null) {
                onProductDetailsAction.invoke(loyaltyPointsSwitchChanged);
                if ((loyaltyPointsSwitchChanged instanceof ProductDetailsAction.UpdateDates) || (loyaltyPointsSwitchChanged instanceof ProductDetailsAction.UpdateTravelers) || (loyaltyPointsSwitchChanged instanceof ProductDetailsAction.LoyaltyPointsSwitchChanged)) {
                    onProductDetailsAction.invoke(new ProductDetailsAction.UpdateLastVisibleComponentIdForScroll(ProductDetailsComponentId.PRICE_SUMMARY.getIdentifier()));
                }
            }
        }

        private Companion() {
        }
    }

    public PriceSummaryComponent(@NotNull ProductFlavourFeatureConfig featureConfig, @NotNull TnLEvaluator tnlEvaluator) {
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        this.featureConfig = featureConfig;
        this.tnlEvaluator = tnlEvaluator;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void PropertyPriceSummary(androidx.compose.p019ui.Modifier r27, final java.lang.String r28, final ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r29, final ah1.ChoreographyConfig r30, final kotlin.jvm.functions.Function1<? super com.expedia.productdetails.presentation.ProductDetailsAction, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.productdetails.presentation.components.PriceSummaryComponent.PropertyPriceSummary(androidx.compose.ui.Modifier, java.lang.String, ma.w0, ah1.d, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PropertyPriceSummary$lambda$2$lambda$1$lambda$0(Function1 function1, Context context, InterfaceC77835d interfaceC77835d, String str, AbstractC46506w0 abstractC46506w0, AbstractC87321w action) {
        PrimaryPropertyCriteriaInput primary;
        AbstractC46506w0<PropertyDateRangeInput> abstractC46506w0M153515c;
        Intrinsics.checkNotNullParameter(action, "action");
        Companion companion = INSTANCE;
        PropertySearchCriteriaInput propertySearchCriteriaInput = (PropertySearchCriteriaInput) abstractC46506w0.m146515a();
        companion.onPropertyPriceSummaryAction$product_details_release(action, function1, new Companion.ActionConfig(context, interfaceC77835d, str, (propertySearchCriteriaInput == null || (primary = propertySearchCriteriaInput.getPrimary()) == null || (abstractC46506w0M153515c = primary.m153515c()) == null) ? null : abstractC46506w0M153515c.m146515a()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PropertyPriceSummary$lambda$3(PriceSummaryComponent priceSummaryComponent, Modifier modifier, String str, AbstractC46506w0 abstractC46506w0, ChoreographyConfig choreographyConfig, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        priceSummaryComponent.PropertyPriceSummary(modifier, str, abstractC46506w0, choreographyConfig, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull ChoreographyConfig choreographyConfig, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(1719270841);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1719270841, i14, -1, "com.expedia.productdetails.presentation.components.PriceSummaryComponent.ComponentView (PriceSummaryComponent.kt:60)");
        }
        PropertyPriceSummary(DevicePaddingModifiersKt.m280044pdpContainerComponentHorizontalPadding3ABfNKs$default(modifier, 0.0f, 1, null), detailsParamState.getValue().getDetailParams().getId(), UniversalDetailsInputStateKt.getPropertySearchCriteriaInput(detailsParamState.getValue()), choreographyConfig, onAction, interfaceC3048a, (ChoreographyConfig.f4220e << 9) | (i14 & 7168) | (57344 & i14) | (458752 & i14), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return ProductDetailsComponentId.PRICE_SUMMARY;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return this.featureConfig.isVrBrand() || TnLEvaluator.DefaultImpls.isVariant$default(this.tnlEvaluator, TnLMVTValue.NATIVE_LOCAL_TEMPLATING, false, 2, null);
    }
}
