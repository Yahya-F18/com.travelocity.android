package com.expedia.flights.results.recyclerView.viewHolders;

import android.content.Context;
import android.text.method.MovementMethod;
import android.view.View;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.flights.shared.styling.FlightsStringStyleSource;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.android.p064ui.components.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ro.AndroidFlightsResultsFlightsSearchQuery;

/* compiled from: FlightsResultsSubTitleViewHolder.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsSubTitleViewHolder;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "root", "Landroid/view/View;", "flightsPhraseStyleSource", "Lcom/expedia/flights/shared/styling/FlightsStringStyleSource;", "chromeTabsHelper", "Lkotlin/Function1;", "", "Lcom/expedia/bookings/androidcommon/utils/chromestab/ChromeTabsHelper;", "linkMovementMethod", "Landroid/text/method/MovementMethod;", "simplifyNavigationTestEnabled", "", "<init>", "(Landroid/view/View;Lcom/expedia/flights/shared/styling/FlightsStringStyleSource;Lkotlin/jvm/functions/Function1;Landroid/text/method/MovementMethod;Z)V", "getRoot", "()Landroid/view/View;", "bind", "", "data", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsResultsSubTitleViewHolder extends FlightsResultsViewHolder {
    public static final int $stable = 8;

    @NotNull
    private final Function1<String, ChromeTabsHelper> chromeTabsHelper;

    @NotNull
    private final FlightsStringStyleSource flightsPhraseStyleSource;

    @NotNull
    private final MovementMethod linkMovementMethod;

    @NotNull
    private final View root;
    private final boolean simplifyNavigationTestEnabled;

    public /* synthetic */ FlightsResultsSubTitleViewHolder(View view, FlightsStringStyleSource flightsStringStyleSource, Function1 function1, MovementMethod movementMethod, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, flightsStringStyleSource, function1, movementMethod, (i14 & 16) != 0 ? false : z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$1(FlightsResultsSubTitleViewHolder flightsResultsSubTitleViewHolder, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ChromeTabsHelper chromeTabsHelperInvoke = flightsResultsSubTitleViewHolder.chromeTabsHelper.invoke(it);
        Context context = ((TextView) flightsResultsSubTitleViewHolder.root).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        chromeTabsHelperInvoke.showInfoInChromeTab(context);
        return Unit.f159932a;
    }

    @Override // com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder
    public void bind(@NotNull Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data instanceof List) {
            View view = this.root;
            if (view instanceof TextView) {
                if (this.simplifyNavigationTestEnabled) {
                    ((TextView) view).setTextSize(0, ((TextView) view).getResources().getDimension(C18515R.dimen.font__size__100));
                }
                ((TextView) this.root).setMovementMethod(this.linkMovementMethod);
                View view2 = this.root;
                TextView textView = (TextView) view2;
                FlightsStringStyleSource flightsStringStyleSource = this.flightsPhraseStyleSource;
                Context context = ((TextView) view2).getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                List list = (List) data;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AndroidFlightsResultsFlightsSearchQuery.Item) it.next()).getFlightsPhraseItems());
                }
                textView.setText(flightsStringStyleSource.style(context, arrayList, new Function1() { // from class: com.expedia.flights.results.recyclerView.viewHolders.a1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FlightsResultsSubTitleViewHolder.bind$lambda$1(this.f52217d, (String) obj);
                    }
                }));
                return;
            }
        }
        this.root.setVisibility(8);
    }

    @NotNull
    public final View getRoot() {
        return this.root;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlightsResultsSubTitleViewHolder(@NotNull View root, @NotNull FlightsStringStyleSource flightsPhraseStyleSource, @NotNull Function1<? super String, ChromeTabsHelper> chromeTabsHelper, @NotNull MovementMethod linkMovementMethod, boolean z14) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(flightsPhraseStyleSource, "flightsPhraseStyleSource");
        Intrinsics.checkNotNullParameter(chromeTabsHelper, "chromeTabsHelper");
        Intrinsics.checkNotNullParameter(linkMovementMethod, "linkMovementMethod");
        this.root = root;
        this.flightsPhraseStyleSource = flightsPhraseStyleSource;
        this.chromeTabsHelper = chromeTabsHelper;
        this.linkMovementMethod = linkMovementMethod;
        this.simplifyNavigationTestEnabled = z14;
    }
}
