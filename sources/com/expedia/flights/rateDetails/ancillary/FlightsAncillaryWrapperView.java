package com.expedia.flights.rateDetails.ancillary;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking;
import hz2.C33416e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l22.C42811x;
import md0.FlightsAncillaryCriteriaInput;
import md0.d01;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import q22.AncillaryCardActions;
import q22.PreLoadAncillaryCardSection;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import rz2.C66903q;

/* compiled from: FlightsAncillaryWrapperView.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u007f\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00172\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00150\u00132\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010 \u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\fR\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010&\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryWrapperView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/compose/ui/platform/ComposeView;", "createCompose", "()Landroidx/compose/ui/platform/ComposeView;", "Lmd0/b01;", "ancillaryCriteriaInput", "Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;", "rateDetailsTracking", "", "inlineErrorMessage", "Lkotlin/Function1;", "Lro/b$e;", "", "flightsAncillarySelectionAction", "Lkotlin/Function0;", "fareUpgradeAction", "flightsAncillarySelectionData", "Lmd0/d01;", "onDisplayActionData", "Lq22/p;", "cachedAncillaryData", "setContent", "(Lmd0/b01;Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lq22/p;)V", "view", "Landroidx/compose/ui/platform/ComposeView;", "getView", "", "sendTrackerEvents", "Z", "cachedAncillaryCriteria", "Lmd0/b01;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsAncillaryWrapperView extends FrameLayout {
    public static final int $stable = 8;
    private FlightsAncillaryCriteriaInput cachedAncillaryCriteria;
    private boolean sendTrackerEvents;

    @NotNull
    private final ComposeView view;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FlightsAncillaryWrapperView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final ComposeView createCompose() {
        setVisibility(0);
        this.view.setVisibility(0);
        removeAllViews();
        addView(this.view);
        return this.view;
    }

    public static /* synthetic */ void setContent$default(FlightsAncillaryWrapperView flightsAncillaryWrapperView, FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, FlightsRateDetailsTracking flightsRateDetailsTracking, String str, Function1 function1, Function0 function0, Function1 function12, Function1 function13, PreLoadAncillaryCardSection preLoadAncillaryCardSection, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str = null;
        }
        if ((i14 & 128) != 0) {
            preLoadAncillaryCardSection = null;
        }
        flightsAncillaryWrapperView.setContent(flightsAncillaryCriteriaInput, flightsRateDetailsTracking, str, function1, function0, function12, function13, preLoadAncillaryCardSection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setContent$lambda$0(FlightsAncillaryWrapperView flightsAncillaryWrapperView) {
        flightsAncillaryWrapperView.setVisibility(8);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setContent$lambda$1(Function1 function1, FlightsAncillaryWrapperView flightsAncillaryWrapperView, AndroidFlightsAncillarySummaryLoadingQuery.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        flightsAncillaryWrapperView.sendTrackerEvents = false;
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setContent$lambda$2(Function1 function1, d01 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    @NotNull
    public final ComposeView getView() {
        return this.view;
    }

    public final void setContent(@NotNull final FlightsAncillaryCriteriaInput ancillaryCriteriaInput, @NotNull final FlightsRateDetailsTracking rateDetailsTracking, final String inlineErrorMessage, @NotNull Function1<? super AndroidFlightsAncillarySummaryLoadingQuery.Data, Unit> flightsAncillarySelectionAction, @NotNull Function0<Unit> fareUpgradeAction, @NotNull final Function1<? super AndroidFlightsAncillarySummaryLoadingQuery.Data, Unit> flightsAncillarySelectionData, @NotNull final Function1<? super d01, Unit> onDisplayActionData, final PreLoadAncillaryCardSection cachedAncillaryData) {
        Intrinsics.checkNotNullParameter(ancillaryCriteriaInput, "ancillaryCriteriaInput");
        Intrinsics.checkNotNullParameter(rateDetailsTracking, "rateDetailsTracking");
        Intrinsics.checkNotNullParameter(flightsAncillarySelectionAction, "flightsAncillarySelectionAction");
        Intrinsics.checkNotNullParameter(fareUpgradeAction, "fareUpgradeAction");
        Intrinsics.checkNotNullParameter(flightsAncillarySelectionData, "flightsAncillarySelectionData");
        Intrinsics.checkNotNullParameter(onDisplayActionData, "onDisplayActionData");
        if (!Intrinsics.m123810e(ancillaryCriteriaInput, this.cachedAncillaryCriteria)) {
            this.sendTrackerEvents = true;
        }
        this.cachedAncillaryCriteria = ancillaryCriteriaInput;
        final AncillaryCardActions ancillaryCardActions = new AncillaryCardActions(flightsAncillarySelectionAction, fareUpgradeAction, new Function0() { // from class: com.expedia.flights.rateDetails.ancillary.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsAncillaryWrapperView.setContent$lambda$0(this.f52029d);
            }
        }, new Function1() { // from class: com.expedia.flights.rateDetails.ancillary.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsAncillaryWrapperView.setContent$lambda$1(flightsAncillarySelectionData, this, (AndroidFlightsAncillarySummaryLoadingQuery.Data) obj);
            }
        }, new Function1() { // from class: com.expedia.flights.rateDetails.ancillary.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsAncillaryWrapperView.setContent$lambda$2(onDisplayActionData, (d01) obj);
            }
        });
        createCompose().setContent(C76975c.m241306c(1830730732, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.ancillary.FlightsAncillaryWrapperView.setContent.1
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
                    C3049b.m12472S(1830730732, i14, -1, "com.expedia.flights.rateDetails.ancillary.FlightsAncillaryWrapperView.setContent.<anonymous> (FlightsAncillaryWrapperView.kt:60)");
                }
                final FlightsRateDetailsTracking flightsRateDetailsTracking = rateDetailsTracking;
                final FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput = ancillaryCriteriaInput;
                final AncillaryCardActions ancillaryCardActions2 = ancillaryCardActions;
                final String str = inlineErrorMessage;
                final PreLoadAncillaryCardSection preLoadAncillaryCardSection = cachedAncillaryData;
                final FlightsAncillaryWrapperView flightsAncillaryWrapperView = this;
                AppThemeKt.AppTheme(C76975c.m241308e(-1278169951, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.ancillary.FlightsAncillaryWrapperView.setContent.1.1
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
                            C3049b.m12472S(-1278169951, i15, -1, "com.expedia.flights.rateDetails.ancillary.FlightsAncillaryWrapperView.setContent.<anonymous>.<anonymous> (FlightsAncillaryWrapperView.kt:61)");
                        }
                        FlightsRateDetailsTracking flightsRateDetailsTracking2 = flightsRateDetailsTracking;
                        final FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput2 = flightsAncillaryCriteriaInput;
                        final AncillaryCardActions ancillaryCardActions3 = ancillaryCardActions2;
                        final String str2 = str;
                        final PreLoadAncillaryCardSection preLoadAncillaryCardSection2 = preLoadAncillaryCardSection;
                        final FlightsAncillaryWrapperView flightsAncillaryWrapperView2 = flightsAncillaryWrapperView;
                        C66903q.m209707F(flightsRateDetailsTracking2, C76975c.m241308e(-1702107763, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.ancillary.FlightsAncillaryWrapperView.setContent.1.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                invoke(interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                    interfaceC3048a3.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(-1702107763, i16, -1, "com.expedia.flights.rateDetails.ancillary.FlightsAncillaryWrapperView.setContent.<anonymous>.<anonymous>.<anonymous> (FlightsAncillaryWrapperView.kt:62)");
                                }
                                C33416e c33416e = C33416e.f126056a;
                                final FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput3 = flightsAncillaryCriteriaInput2;
                                final AncillaryCardActions ancillaryCardActions4 = ancillaryCardActions3;
                                final String str3 = str2;
                                final PreLoadAncillaryCardSection preLoadAncillaryCardSection3 = preLoadAncillaryCardSection2;
                                final FlightsAncillaryWrapperView flightsAncillaryWrapperView3 = flightsAncillaryWrapperView2;
                                c33416e.m99020b(C76975c.m241308e(1792539445, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.ancillary.FlightsAncillaryWrapperView.setContent.1.1.1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                                        invoke(interfaceC3048a4, num.intValue());
                                        return Unit.f159932a;
                                    }

                                    public final void invoke(InterfaceC3048a interfaceC3048a4, int i17) {
                                        if ((i17 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                            interfaceC3048a4.mo12256p();
                                            return;
                                        }
                                        if (C3049b.m12463J()) {
                                            C3049b.m12472S(1792539445, i17, -1, "com.expedia.flights.rateDetails.ancillary.FlightsAncillaryWrapperView.setContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsAncillaryWrapperView.kt:63)");
                                        }
                                        C42811x.m135026b(null, flightsAncillaryCriteriaInput3, ancillaryCardActions4, str3, preLoadAncillaryCardSection3, flightsAncillaryWrapperView3.sendTrackerEvents, null, interfaceC3048a4, (AncillaryCardActions.f246013f << 6) | (PreLoadAncillaryCardSection.f246054c << 12), 65);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048a3, 54), interfaceC3048a3, (C33416e.f126058c << 3) | 6);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, 48);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FlightsAncillaryWrapperView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ FlightsAncillaryWrapperView(Context context, AttributeSet attributeSet, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i15 & 2) != 0 ? null : attributeSet, (i15 & 4) != 0 ? 0 : i14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FlightsAncillaryWrapperView(@NotNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        Intrinsics.checkNotNullParameter(context, "context");
        this.view = new ComposeView(context, attributeSet, i14);
        this.sendTrackerEvents = true;
    }
}
