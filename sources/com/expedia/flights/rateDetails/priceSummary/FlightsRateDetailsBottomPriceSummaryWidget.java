package com.expedia.flights.rateDetails.priceSummary;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSLink;
import com.expedia.android.design.component.UDSPriceLockup;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.flights.C14424R;
import com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryWidget;
import com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking;
import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import com.expedia.flights.shared.accessibility.ViewType;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.android.p064ui.components.skeleton.EGDSSkeleton;
import hz2.C33416e;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsPriceSummary;
import p658v0.C76975c;
import p813zj.FlightsPriceDisplayFragment;
import u52.C74859i;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: FlightsRateDetailsBottomPriceSummaryWidget.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJW\u0010\u001a\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\b0\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b!\u0010\"R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010#R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010$R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010/R\u001b\u00103\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010(\u001a\u0004\b2\u0010/R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010(\u001a\u0004\b6\u00107R\u001b\u0010;\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010(\u001a\u0004\b:\u00107R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010(\u001a\u0004\b>\u0010?R\u001b\u0010E\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010(\u001a\u0004\bC\u0010D¨\u0006F"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/priceSummary/FlightsRateDetailsBottomPriceSummaryWidget;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "hideOldPriceLockup", "()V", "Lcom/expedia/flights/rateDetails/priceSummary/FlightsRateDetailsBottomPriceSummaryManager;", "flightsRateDetailsBottomPriceSummaryManager", "Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;", "rateDetailsTracking", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "accessibilityProvider", "Lxs3/b;", "compositeDisposable", "", "isPriceLockupEnabled", "Lkotlin/Function1;", "", "openDialog", "Lkotlin/Function0;", "openPriceSummaryDialog", "setUp", "(Lcom/expedia/flights/rateDetails/priceSummary/FlightsRateDetailsBottomPriceSummaryManager;Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;Lxs3/b;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "isPerceivedLatencyTnlEnabled", "showProgressState", "(ZZ)V", "Lzj/o0;", "priceDisplayFragment", "PriceDisplayComponent", "(Lzj/o0;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/flights/rateDetails/priceSummary/FlightsRateDetailsBottomPriceSummaryManager;", "Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "Lcom/expedia/android/design/component/UDSLink;", "viewPriceSummary$delegate", "Lkotlin/Lazy;", "getViewPriceSummary", "()Lcom/expedia/android/design/component/UDSLink;", "viewPriceSummary", "Lcom/expedia/android/design/component/UDSPriceLockup;", "tripTotal$delegate", "getTripTotal", "()Lcom/expedia/android/design/component/UDSPriceLockup;", "tripTotal", "tripTotalLabel$delegate", "getTripTotalLabel", "tripTotalLabel", "Lcom/eg/android/ui/components/skeleton/EGDSSkeleton;", "tripTotalSkeleton$delegate", "getTripTotalSkeleton", "()Lcom/eg/android/ui/components/skeleton/EGDSSkeleton;", "tripTotalSkeleton", "viewPriceSummarySkeleton$delegate", "getViewPriceSummarySkeleton", "viewPriceSummarySkeleton", "Lcom/expedia/android/design/component/UDSButton;", "checkOutButton$delegate", "getCheckOutButton", "()Lcom/expedia/android/design/component/UDSButton;", "checkOutButton", "Landroidx/compose/ui/platform/ComposeView;", "priceDisplay$delegate", "getPriceDisplay", "()Landroidx/compose/ui/platform/ComposeView;", "priceDisplay", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsRateDetailsBottomPriceSummaryWidget extends LinearLayout {
    public static final int $stable = 8;
    private AccessibilityProvider accessibilityProvider;

    /* renamed from: checkOutButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy checkOutButton;
    private FlightsRateDetailsBottomPriceSummaryManager flightsRateDetailsBottomPriceSummaryManager;

    /* renamed from: priceDisplay$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy priceDisplay;
    private FlightsRateDetailsTracking rateDetailsTracking;

    /* renamed from: tripTotal$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tripTotal;

    /* renamed from: tripTotalLabel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tripTotalLabel;

    /* renamed from: tripTotalSkeleton$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tripTotalSkeleton;

    /* renamed from: viewPriceSummary$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewPriceSummary;

    /* renamed from: viewPriceSummarySkeleton$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewPriceSummarySkeleton;

    /* compiled from: FlightsRateDetailsBottomPriceSummaryWidget.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryWidget$setUp$1 */
    public static final class C147821<T> implements InterfaceC88517g {
        final /* synthetic */ AccessibilityProvider $accessibilityProvider;
        final /* synthetic */ FlightsRateDetailsBottomPriceSummaryManager $flightsRateDetailsBottomPriceSummaryManager;
        final /* synthetic */ boolean $isPriceLockupEnabled;
        final /* synthetic */ Function1<String, Unit> $openDialog;
        final /* synthetic */ Function0<Unit> $openPriceSummaryDialog;
        final /* synthetic */ FlightsRateDetailsTracking $rateDetailsTracking;
        final /* synthetic */ UDSPriceLockup $tripTotalLabel;

        /* JADX WARN: Multi-variable type inference failed */
        public C147821(boolean z14, FlightsRateDetailsBottomPriceSummaryManager flightsRateDetailsBottomPriceSummaryManager, UDSPriceLockup uDSPriceLockup, AccessibilityProvider accessibilityProvider, FlightsRateDetailsTracking flightsRateDetailsTracking, Function0<Unit> function0, Function1<? super String, Unit> function1) {
            this.$isPriceLockupEnabled = z14;
            this.$flightsRateDetailsBottomPriceSummaryManager = flightsRateDetailsBottomPriceSummaryManager;
            this.$tripTotalLabel = uDSPriceLockup;
            this.$accessibilityProvider = accessibilityProvider;
            this.$rateDetailsTracking = flightsRateDetailsTracking;
            this.$openPriceSummaryDialog = function0;
            this.$openDialog = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void accept$lambda$1$lambda$0(AccessibilityProvider accessibilityProvider, FlightsRateDetailsTracking flightsRateDetailsTracking, Function0 function0, View view) {
            accessibilityProvider.setLastItemFocused(new ViewType.Widget(view.getId()));
            flightsRateDetailsTracking.trackViewPriceSummaryClick();
            function0.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void accept$lambda$4$lambda$3(FlightsRateDetailsTracking flightsRateDetailsTracking, Function1 function1, FlightsRateDetailsBottomPriceSummaryManager flightsRateDetailsBottomPriceSummaryManager, View view) {
            flightsRateDetailsTracking.trackCheckOutButtonClick();
            function1.invoke(flightsRateDetailsBottomPriceSummaryManager.getButtonActionUri());
        }

        @Override // zs3.InterfaceC88517g
        public final void accept(Unit unit) {
            final FlightsPriceDisplayFragment flightsPriceDisplayFragment;
            UDSLink viewPriceSummary = FlightsRateDetailsBottomPriceSummaryWidget.this.getViewPriceSummary();
            FlightsRateDetailsBottomPriceSummaryManager flightsRateDetailsBottomPriceSummaryManager = this.$flightsRateDetailsBottomPriceSummaryManager;
            final AccessibilityProvider accessibilityProvider = this.$accessibilityProvider;
            final FlightsRateDetailsTracking flightsRateDetailsTracking = this.$rateDetailsTracking;
            final Function0<Unit> function0 = this.$openPriceSummaryDialog;
            viewPriceSummary.setText(flightsRateDetailsBottomPriceSummaryManager.getPriceSummaryLabel());
            viewPriceSummary.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.flights.rateDetails.priceSummary.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FlightsRateDetailsBottomPriceSummaryWidget.C147821.accept$lambda$1$lambda$0(accessibilityProvider, flightsRateDetailsTracking, function0, view);
                }
            });
            if (this.$isPriceLockupEnabled) {
                FlightsPriceSummary.TripTotalPriceDisplay priceDisplayLabel = this.$flightsRateDetailsBottomPriceSummaryManager.getPriceDisplayLabel();
                if (priceDisplayLabel != null && (flightsPriceDisplayFragment = priceDisplayLabel.getFlightsPriceDisplayFragment()) != null) {
                    final FlightsRateDetailsBottomPriceSummaryWidget flightsRateDetailsBottomPriceSummaryWidget = FlightsRateDetailsBottomPriceSummaryWidget.this;
                    flightsRateDetailsBottomPriceSummaryWidget.getPriceDisplay().setVisibility(0);
                    flightsRateDetailsBottomPriceSummaryWidget.hideOldPriceLockup();
                    flightsRateDetailsBottomPriceSummaryWidget.getPriceDisplay().setContent(C76975c.m241306c(-2111632979, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryWidget$setUp$1$2$1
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
                                C3049b.m12472S(-2111632979, i14, -1, "com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryWidget.setUp.<anonymous>.<anonymous>.<anonymous> (FlightsRateDetailsBottomPriceSummaryWidget.kt:72)");
                            }
                            flightsRateDetailsBottomPriceSummaryWidget.PriceDisplayComponent(flightsPriceDisplayFragment, interfaceC3048a, 0);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }));
                }
            } else {
                this.$tripTotalLabel.setPrimarySubtext(this.$flightsRateDetailsBottomPriceSummaryManager.getTripTotalLabel());
                FlightsRateDetailsBottomPriceSummaryWidget.this.getTripTotal().setPriceTextSize(FlightsRateDetailsBottomPriceSummaryWidget.this.getResources().getDimension(C18515R.dimen.font__size__500));
                FlightsRateDetailsBottomPriceSummaryWidget.this.getTripTotal().setPrice(this.$flightsRateDetailsBottomPriceSummaryManager.getTotalPrice());
                FlightsRateDetailsBottomPriceSummaryWidget.this.getTripTotal().setVisibility(0);
                FlightsRateDetailsBottomPriceSummaryWidget.this.getTripTotalSkeleton().setVisibility(8);
                FlightsRateDetailsBottomPriceSummaryWidget.this.getViewPriceSummarySkeleton().setVisibility(8);
            }
            UDSButton checkOutButton = FlightsRateDetailsBottomPriceSummaryWidget.this.getCheckOutButton();
            final FlightsRateDetailsBottomPriceSummaryManager flightsRateDetailsBottomPriceSummaryManager2 = this.$flightsRateDetailsBottomPriceSummaryManager;
            final FlightsRateDetailsTracking flightsRateDetailsTracking2 = this.$rateDetailsTracking;
            final Function1<String, Unit> function1 = this.$openDialog;
            checkOutButton.setEnabled(true);
            checkOutButton.setText(flightsRateDetailsBottomPriceSummaryManager2.getCheckoutButtonText());
            checkOutButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.flights.rateDetails.priceSummary.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FlightsRateDetailsBottomPriceSummaryWidget.C147821.accept$lambda$4$lambda$3(flightsRateDetailsTracking2, function1, flightsRateDetailsBottomPriceSummaryManager2, view);
                }
            });
            FlightsRateDetailsBottomPriceSummaryWidget.this.getViewPriceSummary().setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsRateDetailsBottomPriceSummaryWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewPriceSummary = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.rateDetails.priceSummary.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsRateDetailsBottomPriceSummaryWidget.viewPriceSummary_delegate$lambda$0(this.f52110d);
            }
        });
        this.tripTotal = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.rateDetails.priceSummary.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsRateDetailsBottomPriceSummaryWidget.tripTotal_delegate$lambda$1(this.f52111d);
            }
        });
        this.tripTotalLabel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.rateDetails.priceSummary.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsRateDetailsBottomPriceSummaryWidget.tripTotalLabel_delegate$lambda$2(this.f52112d);
            }
        });
        this.tripTotalSkeleton = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.rateDetails.priceSummary.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsRateDetailsBottomPriceSummaryWidget.tripTotalSkeleton_delegate$lambda$3(this.f52113d);
            }
        });
        this.viewPriceSummarySkeleton = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.rateDetails.priceSummary.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsRateDetailsBottomPriceSummaryWidget.viewPriceSummarySkeleton_delegate$lambda$4(this.f52114d);
            }
        });
        this.checkOutButton = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.rateDetails.priceSummary.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsRateDetailsBottomPriceSummaryWidget.checkOutButton_delegate$lambda$5(this.f52115d);
            }
        });
        this.priceDisplay = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.rateDetails.priceSummary.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsRateDetailsBottomPriceSummaryWidget.priceDisplay_delegate$lambda$6(this.f52116d);
            }
        });
        View.inflate(context, C14424R.layout.rate_details_bottom_price_widget, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceDisplayComponent$lambda$7(FlightsRateDetailsBottomPriceSummaryWidget flightsRateDetailsBottomPriceSummaryWidget, FlightsPriceDisplayFragment flightsPriceDisplayFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsRateDetailsBottomPriceSummaryWidget.PriceDisplayComponent(flightsPriceDisplayFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UDSButton checkOutButton_delegate$lambda$5(FlightsRateDetailsBottomPriceSummaryWidget flightsRateDetailsBottomPriceSummaryWidget) {
        return (UDSButton) flightsRateDetailsBottomPriceSummaryWidget.findViewById(C14424R.id.check_out_button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSButton getCheckOutButton() {
        Object value = this.checkOutButton.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (UDSButton) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComposeView getPriceDisplay() {
        Object value = this.priceDisplay.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ComposeView) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSPriceLockup getTripTotal() {
        Object value = this.tripTotal.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (UDSPriceLockup) value;
    }

    private final UDSPriceLockup getTripTotalLabel() {
        Object value = this.tripTotalLabel.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (UDSPriceLockup) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EGDSSkeleton getTripTotalSkeleton() {
        Object value = this.tripTotalSkeleton.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (EGDSSkeleton) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSLink getViewPriceSummary() {
        Object value = this.viewPriceSummary.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (UDSLink) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EGDSSkeleton getViewPriceSummarySkeleton() {
        Object value = this.viewPriceSummarySkeleton.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (EGDSSkeleton) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideOldPriceLockup() {
        getTripTotal().setVisibility(8);
        getTripTotalLabel().setVisibility(8);
        getTripTotalSkeleton().setVisibility(8);
        getViewPriceSummarySkeleton().setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ComposeView priceDisplay_delegate$lambda$6(FlightsRateDetailsBottomPriceSummaryWidget flightsRateDetailsBottomPriceSummaryWidget) {
        return (ComposeView) flightsRateDetailsBottomPriceSummaryWidget.findViewById(C14424R.id.price_display);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UDSPriceLockup tripTotalLabel_delegate$lambda$2(FlightsRateDetailsBottomPriceSummaryWidget flightsRateDetailsBottomPriceSummaryWidget) {
        return (UDSPriceLockup) flightsRateDetailsBottomPriceSummaryWidget.findViewById(C14424R.id.trip_total_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EGDSSkeleton tripTotalSkeleton_delegate$lambda$3(FlightsRateDetailsBottomPriceSummaryWidget flightsRateDetailsBottomPriceSummaryWidget) {
        return (EGDSSkeleton) flightsRateDetailsBottomPriceSummaryWidget.findViewById(C14424R.id.trip_total_skeleton);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UDSPriceLockup tripTotal_delegate$lambda$1(FlightsRateDetailsBottomPriceSummaryWidget flightsRateDetailsBottomPriceSummaryWidget) {
        return (UDSPriceLockup) flightsRateDetailsBottomPriceSummaryWidget.findViewById(C14424R.id.trip_total);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EGDSSkeleton viewPriceSummarySkeleton_delegate$lambda$4(FlightsRateDetailsBottomPriceSummaryWidget flightsRateDetailsBottomPriceSummaryWidget) {
        return (EGDSSkeleton) flightsRateDetailsBottomPriceSummaryWidget.findViewById(C14424R.id.view_price_summary_skeleton);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UDSLink viewPriceSummary_delegate$lambda$0(FlightsRateDetailsBottomPriceSummaryWidget flightsRateDetailsBottomPriceSummaryWidget) {
        return (UDSLink) flightsRateDetailsBottomPriceSummaryWidget.findViewById(C14424R.id.view_price_summary);
    }

    public final void PriceDisplayComponent(@NotNull final FlightsPriceDisplayFragment priceDisplayFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(priceDisplayFragment, "priceDisplayFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1263489221);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(priceDisplayFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1263489221, i15, -1, "com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryWidget.PriceDisplayComponent (FlightsRateDetailsBottomPriceSummaryWidget.kt:127)");
            }
            kotlin.Function0.m31514c(C76975c.m241308e(1825136880, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryWidget.PriceDisplayComponent.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1825136880, i16, -1, "com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryWidget.PriceDisplayComponent.<anonymous> (FlightsRateDetailsBottomPriceSummaryWidget.kt:129)");
                    }
                    C33416e c33416e = C33416e.f126056a;
                    final FlightsPriceDisplayFragment flightsPriceDisplayFragment = priceDisplayFragment;
                    c33416e.m99020b(C76975c.m241308e(170524232, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryWidget.PriceDisplayComponent.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i17) {
                            if ((i17 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(170524232, i17, -1, "com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryWidget.PriceDisplayComponent.<anonymous>.<anonymous> (FlightsRateDetailsBottomPriceSummaryWidget.kt:130)");
                            }
                            C74859i.m235141r(flightsPriceDisplayFragment, null, interfaceC3048a3, 0, 2);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.rateDetails.priceSummary.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsRateDetailsBottomPriceSummaryWidget.PriceDisplayComponent$lambda$7(this.f52117d, priceDisplayFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void setUp(@NotNull FlightsRateDetailsBottomPriceSummaryManager flightsRateDetailsBottomPriceSummaryManager, @NotNull FlightsRateDetailsTracking rateDetailsTracking, @NotNull AccessibilityProvider accessibilityProvider, @NotNull C83961b compositeDisposable, boolean isPriceLockupEnabled, @NotNull Function1<? super String, Unit> openDialog, @NotNull Function0<Unit> openPriceSummaryDialog) {
        Intrinsics.checkNotNullParameter(flightsRateDetailsBottomPriceSummaryManager, "flightsRateDetailsBottomPriceSummaryManager");
        Intrinsics.checkNotNullParameter(rateDetailsTracking, "rateDetailsTracking");
        Intrinsics.checkNotNullParameter(accessibilityProvider, "accessibilityProvider");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        Intrinsics.checkNotNullParameter(openDialog, "openDialog");
        Intrinsics.checkNotNullParameter(openPriceSummaryDialog, "openPriceSummaryDialog");
        this.flightsRateDetailsBottomPriceSummaryManager = flightsRateDetailsBottomPriceSummaryManager;
        this.rateDetailsTracking = rateDetailsTracking;
        this.accessibilityProvider = accessibilityProvider;
        InterfaceC83962c interfaceC83962cSubscribe = flightsRateDetailsBottomPriceSummaryManager.getPriceSummaryAvailable().subscribe(new C147821(isPriceLockupEnabled, flightsRateDetailsBottomPriceSummaryManager, (UDSPriceLockup) findViewById(C14424R.id.trip_total_label), accessibilityProvider, rateDetailsTracking, openPriceSummaryDialog, openDialog));
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, compositeDisposable);
    }

    public final void showProgressState(boolean isPerceivedLatencyTnlEnabled, boolean isPriceLockupEnabled) {
        getCheckOutButton().setEnabled(false);
        getTripTotalSkeleton().setVisibility(0);
        getViewPriceSummarySkeleton().setVisibility(0);
        getTripTotal().setVisibility(8);
        getViewPriceSummary().setVisibility(8);
        if (isPerceivedLatencyTnlEnabled) {
            getTripTotalLabel().setVisibility(0);
            UDSPriceLockup tripTotalLabel = getTripTotalLabel();
            FlightsRateDetailsBottomPriceSummaryManager flightsRateDetailsBottomPriceSummaryManager = this.flightsRateDetailsBottomPriceSummaryManager;
            if (flightsRateDetailsBottomPriceSummaryManager == null) {
                Intrinsics.m123828w("flightsRateDetailsBottomPriceSummaryManager");
                flightsRateDetailsBottomPriceSummaryManager = null;
            }
            tripTotalLabel.setPrimarySubtext(flightsRateDetailsBottomPriceSummaryManager.getPreLoadedTripTotalLabel());
        }
        if (isPriceLockupEnabled) {
            getPriceDisplay().setVisibility(0);
            hideOldPriceLockup();
        }
    }
}
