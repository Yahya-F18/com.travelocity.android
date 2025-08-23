package com.expedia.flights.results.recyclerView.viewHolders;

import android.view.View;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.egcomponents.C9494R;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.shared.FlightsConstants;
import hz2.C33416e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import ma.AbstractC46506w0;
import oi2.C57547s;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import pi2.GraphicsLayer;

/* compiled from: FlightsResultsKlarnaViewHolder.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0018\u0010\b\u001a\u00060\u0006j\u0002`\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsKlarnaViewHolder;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "Landroid/view/View;", "root", "Lcom/expedia/flights/search/FlightsSearchHandler;", "flightsSearchHandler", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "<init>", "(Landroid/view/View;Lcom/expedia/flights/search/FlightsSearchHandler;I)V", "Lpi2/a;", "getGraphicsLayer", "()Lpi2/a;", "", "data", "", "bind", "(Ljava/lang/Object;)V", "showKlarnaBanner", "Landroid/view/View;", "Lcom/expedia/flights/search/FlightsSearchHandler;", "I", "Landroidx/compose/ui/platform/ComposeView;", "klarnaBanner$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getKlarnaBanner", "()Landroidx/compose/ui/platform/ComposeView;", "klarnaBanner", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsResultsKlarnaViewHolder extends FlightsResultsViewHolder {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(FlightsResultsKlarnaViewHolder.class, "klarnaBanner", "getKlarnaBanner()Landroidx/compose/ui/platform/ComposeView;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final FlightsSearchHandler flightsSearchHandler;

    /* renamed from: klarnaBanner$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty klarnaBanner;
    private final int legNumber;

    @NotNull
    private final View root;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsResultsKlarnaViewHolder(@NotNull View root, @NotNull FlightsSearchHandler flightsSearchHandler, int i14) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(flightsSearchHandler, "flightsSearchHandler");
        this.root = root;
        this.flightsSearchHandler = flightsSearchHandler;
        this.legNumber = i14;
        this.klarnaBanner = KotterKnifeKt.bindView(this, C9494R.id.klarna_compose_view);
    }

    private final GraphicsLayer getGraphicsLayer() {
        return new GraphicsLayer(0.84f, 0.84f, 30.0f, -9.0f);
    }

    private final ComposeView getKlarnaBanner() {
        return (ComposeView) this.klarnaBanner.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder
    public void bind(@NotNull Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        showKlarnaBanner(data);
    }

    public final void showKlarnaBanner(@NotNull final Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (Intrinsics.m123810e(data, "") || !(data instanceof String)) {
            this.root.setVisibility(8);
            return;
        }
        this.root.setVisibility(0);
        final String sessionId = this.flightsSearchHandler.getSessionId(this.legNumber);
        final GraphicsLayer graphicsLayer = getGraphicsLayer();
        getKlarnaBanner().setContent(C76975c.m241306c(617078491, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsKlarnaViewHolder.showKlarnaBanner.1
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
                    C3049b.m12472S(617078491, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsKlarnaViewHolder.showKlarnaBanner.<anonymous> (FlightsResultsKlarnaViewHolder.kt:30)");
                }
                C33416e c33416e = C33416e.f126056a;
                final String str = sessionId;
                final Object obj = data;
                final GraphicsLayer graphicsLayer2 = graphicsLayer;
                c33416e.m99020b(C76975c.m241308e(280680067, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsKlarnaViewHolder.showKlarnaBanner.1.1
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
                            C3049b.m12472S(280680067, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsKlarnaViewHolder.showKlarnaBanner.<anonymous>.<anonymous> (FlightsResultsKlarnaViewHolder.kt:31)");
                        }
                        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                        C57547s.m179756b(null, companion.m146519c(str), companion.m146518b(obj), null, null, null, false, null, null, null, graphicsLayer2, InterfaceC3070c.INSTANCE.m12807j(), interfaceC3048a2, 0, GraphicsLayer.f239572e | 48, 1017);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }
}
