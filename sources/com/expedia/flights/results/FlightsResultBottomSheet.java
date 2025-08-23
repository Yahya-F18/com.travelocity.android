package com.expedia.flights.results;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.flights.results.FlightsResultBottomSheetState;
import com.expedia.flights.results.tracking.FlightsResultsTracking;
import es.FlightsSheetActionContentFragment;
import es.FlightsSheetInfoContentFragment;
import es.FlightsSheetTypeFragment;
import ge.EgdsHeading;
import ge.EgdsParagraph;
import hz2.C33416e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Illustration;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAnalytics;
import p658v0.C76975c;
import r62.C63732h;
import r62.C63742r;

/* compiled from: FlightsResultBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/flights/results/FlightsResultBottomSheet;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/compose/ui/platform/ComposeView;", "createCompose", "()Landroidx/compose/ui/platform/ComposeView;", "Les/l$b;", "Llq/q2;", "toFlightsAnalytics", "(Les/l$b;)Llq/q2;", "Lcom/expedia/flights/results/FlightsResultBottomSheetState;", "state", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "tracker", "Lkotlin/Function0;", "", "onClose", "setContent", "(Lcom/expedia/flights/results/FlightsResultBottomSheetState;Lcom/expedia/flights/results/tracking/FlightsResultsTracking;Lkotlin/jvm/functions/Function0;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsResultBottomSheet extends FrameLayout {
    public static final int $stable = 0;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FlightsResultBottomSheet(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final ComposeView createCompose() {
        removeAllViews();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        addView(composeView);
        return composeView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setContent$default(FlightsResultBottomSheet flightsResultBottomSheet, FlightsResultBottomSheetState flightsResultBottomSheetState, FlightsResultsTracking flightsResultsTracking, Function0 function0, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            function0 = new Function0() { // from class: com.expedia.flights.results.k0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
        }
        flightsResultBottomSheet.setContent(flightsResultBottomSheetState, flightsResultsTracking, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FlightsAnalytics toFlightsAnalytics(FlightsSheetTypeFragment.DisplayAnalytic displayAnalytic) {
        return new FlightsAnalytics(displayAnalytic.getClientSideAnalytics().getReferrerId(), displayAnalytic.getClientSideAnalytics().getLinkName());
    }

    public final void setContent(@NotNull final FlightsResultBottomSheetState state, @NotNull final FlightsResultsTracking tracker, @NotNull final Function0<Unit> onClose) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        if (state instanceof FlightsResultBottomSheetState.ShowSheet) {
            setVisibility(0);
            createCompose().setContent(C76975c.m241306c(-1948523426, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightsResultBottomSheet.setContent.2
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
                        C3049b.m12472S(-1948523426, i14, -1, "com.expedia.flights.results.FlightsResultBottomSheet.setContent.<anonymous> (FlightsResultBottomSheet.kt:35)");
                    }
                    List<FlightsSheetTypeFragment.DisplayAnalytic> listM76085b = ((FlightsResultBottomSheetState.ShowSheet) state).getData().m76085b();
                    if (listM76085b != null) {
                        List<FlightsSheetTypeFragment.DisplayAnalytic> list = listM76085b;
                        FlightsResultsTracking flightsResultsTracking = tracker;
                        FlightsResultBottomSheet flightsResultBottomSheet = this;
                        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            flightsResultsTracking.trackImpression(flightsResultBottomSheet.toFlightsAnalytics((FlightsSheetTypeFragment.DisplayAnalytic) it.next()));
                            arrayList.add(Unit.f159932a);
                        }
                    }
                    final FlightsSheetActionContentFragment flightsSheetActionContentFragment = ((FlightsResultBottomSheetState.ShowSheet) state).getData().getContent().getFlightsSheetActionContentFragment();
                    interfaceC3048a.mo12271u(-760491253);
                    if (flightsSheetActionContentFragment != null) {
                        final Function0<Unit> function0 = onClose;
                        kotlin.Function0.m31514c(C76975c.m241308e(-1689044608, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightsResultBottomSheet$setContent$2$2$1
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
                                    C3049b.m12472S(-1689044608, i15, -1, "com.expedia.flights.results.FlightsResultBottomSheet.setContent.<anonymous>.<anonymous>.<anonymous> (FlightsResultBottomSheet.kt:40)");
                                }
                                C33416e c33416e = C33416e.f126056a;
                                final FlightsSheetActionContentFragment flightsSheetActionContentFragment2 = flightsSheetActionContentFragment;
                                final Function0<Unit> function02 = function0;
                                c33416e.m99020b(C76975c.m241308e(-528143576, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightsResultBottomSheet$setContent$2$2$1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                        invoke(interfaceC3048a3, num.intValue());
                                        return Unit.f159932a;
                                    }

                                    public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                        FlightsSheetActionContentFragment.OnFlightsExperienceActionButton onFlightsExperienceActionButton;
                                        EgdsHeading egdsHeading;
                                        if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                            interfaceC3048a3.mo12256p();
                                            return;
                                        }
                                        if (C3049b.m12463J()) {
                                            C3049b.m12472S(-528143576, i16, -1, "com.expedia.flights.results.FlightsResultBottomSheet.setContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsResultBottomSheet.kt:41)");
                                        }
                                        FlightsSheetActionContentFragment.Heading heading = flightsSheetActionContentFragment2.getHeading();
                                        String primary = null;
                                        String text = (heading == null || (egdsHeading = heading.getEgdsHeading()) == null) ? null : egdsHeading.getText();
                                        List<FlightsSheetActionContentFragment.Message> listM76048c = flightsSheetActionContentFragment2.m76048c();
                                        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM76048c, 10));
                                        Iterator<T> it4 = listM76048c.iterator();
                                        while (it4.hasNext()) {
                                            arrayList2.add(((FlightsSheetActionContentFragment.Message) it4.next()).getEgdsParagraph());
                                        }
                                        FlightsSheetActionContentFragment.Graphic graphic = flightsSheetActionContentFragment2.getGraphic();
                                        Illustration illustration = graphic != null ? graphic.getIllustration() : null;
                                        FlightsSheetActionContentFragment.PrimaryButton primaryButton = flightsSheetActionContentFragment2.getPrimaryButton();
                                        if (primaryButton != null && (onFlightsExperienceActionButton = primaryButton.getOnFlightsExperienceActionButton()) != null) {
                                            primary = onFlightsExperienceActionButton.getPrimary();
                                        }
                                        C63732h.m198339j(text, arrayList2, illustration, primary, null, true, function02, interfaceC3048a3, 196608, 16);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a, 54), interfaceC3048a, 6);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048a.mo12262r();
                    final FlightsSheetInfoContentFragment flightsSheetInfoContentFragment = ((FlightsResultBottomSheetState.ShowSheet) state).getData().getContent().getFlightsSheetInfoContentFragment();
                    if (flightsSheetInfoContentFragment != null) {
                        final Function0<Unit> function02 = onClose;
                        List<FlightsSheetInfoContentFragment.Message> listM76073b = flightsSheetInfoContentFragment.m76073b();
                        final ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM76073b, 10));
                        Iterator<T> it4 = listM76073b.iterator();
                        while (it4.hasNext()) {
                            arrayList2.add(((FlightsSheetInfoContentFragment.Message) it4.next()).getEgdsParagraph());
                        }
                        kotlin.Function0.m31514c(C76975c.m241308e(-573928489, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightsResultBottomSheet$setContent$2$3$1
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
                                    C3049b.m12472S(-573928489, i15, -1, "com.expedia.flights.results.FlightsResultBottomSheet.setContent.<anonymous>.<anonymous>.<anonymous> (FlightsResultBottomSheet.kt:58)");
                                }
                                C33416e c33416e = C33416e.f126056a;
                                final FlightsSheetInfoContentFragment flightsSheetInfoContentFragment2 = flightsSheetInfoContentFragment;
                                final List<EgdsParagraph> list2 = arrayList2;
                                final Function0<Unit> function03 = function02;
                                c33416e.m99020b(C76975c.m241308e(245155711, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightsResultBottomSheet$setContent$2$3$1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                        invoke(interfaceC3048a3, num.intValue());
                                        return Unit.f159932a;
                                    }

                                    public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                        EgdsHeading egdsHeading;
                                        if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                            interfaceC3048a3.mo12256p();
                                            return;
                                        }
                                        if (C3049b.m12463J()) {
                                            C3049b.m12472S(245155711, i16, -1, "com.expedia.flights.results.FlightsResultBottomSheet.setContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsResultBottomSheet.kt:59)");
                                        }
                                        FlightsSheetInfoContentFragment.Heading heading = flightsSheetInfoContentFragment2.getHeading();
                                        C63742r.m198365d((heading == null || (egdsHeading = heading.getEgdsHeading()) == null) ? null : egdsHeading.getText(), list2, true, null, function03, interfaceC3048a3, 384, 8);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a, 54), interfaceC3048a, 6);
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        } else {
            if (!(state instanceof FlightsResultBottomSheetState.HideSheet)) {
                throw new NoWhenBranchMatchedException();
            }
            setVisibility(8);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FlightsResultBottomSheet(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ FlightsResultBottomSheet(Context context, AttributeSet attributeSet, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i15 & 2) != 0 ? null : attributeSet, (i15 & 4) != 0 ? 0 : i14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FlightsResultBottomSheet(@NotNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
