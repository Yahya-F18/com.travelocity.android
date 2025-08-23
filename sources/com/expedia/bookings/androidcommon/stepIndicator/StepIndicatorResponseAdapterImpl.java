package com.expedia.bookings.androidcommon.stepIndicator;

import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.androidcommon.commerce.action.analytics.Analytics;
import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import e30.AndroidMultiItemStepIndicatorQuery;
import g30.FlightStepIndicatorChangeSelection;
import g30.FlightStepIndicatorLabel;
import g30.StepIndicatorChangeSelection;
import java.util.Map;
import java.util.Set;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41080w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p43.EnumC59477f;
import p43.StepIndicatorData;
import p813zj.ShoppingContext;

/* compiled from: StepIndicatorResponseAdapterImpl.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ5\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J;\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapterImpl;", "Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "drawableFinder", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;)V", "Lg30/f$c;", "action", "", "getSessionId", "(Lg30/f$c;)Ljava/lang/String;", "Lke/l;", "analytics", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "Lcom/expedia/bookings/androidcommon/commerce/action/analytics/Analytics$Click;", "getAnalytics", "(Lke/l;Ljava/util/Map;)Ljava/util/Set;", "journeyContinuationId", "Lp43/f;", "getScreen", "(Ljava/lang/String;)Lp43/f;", "", FlightsConstants.LEG_NUMBER, "Le30/a$c;", "changeSelection", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;", "mapAction", "(ILe30/a$c;Ljava/util/Map;)Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;", "Le30/a$h;", PillElement.JSON_PROPERTY_LABEL, "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getIconDrawable", "(Le30/a$h;)Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class StepIndicatorResponseAdapterImpl implements StepIndicatorResponseAdapter {
    public static final int $stable = 8;

    @NotNull
    private final NamedDrawableFinder drawableFinder;

    public StepIndicatorResponseAdapterImpl(@NotNull NamedDrawableFinder drawableFinder) {
        Intrinsics.checkNotNullParameter(drawableFinder, "drawableFinder");
        this.drawableFinder = drawableFinder;
    }

    private final Set<Analytics.Click> getAnalytics(ClientSideAnalytics analytics, Map<String, ? extends Object> extensions) {
        return C41080w.m123628d(new Analytics.Click(analytics.getLinkName(), analytics.getReferrerId(), extensions, null, 8, null));
    }

    private final EnumC59477f getScreen(String journeyContinuationId) {
        return (journeyContinuationId == null || StringsKt.m130339n0(journeyContinuationId)) ? EnumC59477f.f236302d : EnumC59477f.f236303e;
    }

    private final String getSessionId(StepIndicatorChangeSelection.MultiItemShoppingAction action) {
        ShoppingContext.MultiItem multiItem;
        if (action == null || (multiItem = action.getShoppingContext().getShoppingContext().getMultiItem()) == null) {
            return null;
        }
        return multiItem.getId();
    }

    @Override // com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter
    public DrawableResource.ResIdHolder getIconDrawable(@NotNull AndroidMultiItemStepIndicatorQuery.Label label) {
        FlightStepIndicatorLabel.Icon icon;
        Intrinsics.checkNotNullParameter(label, "label");
        NamedDrawableFinder namedDrawableFinder = this.drawableFinder;
        FlightStepIndicatorLabel flightStepIndicatorLabel = label.getFlightStepIndicatorLabel();
        Integer iconDrawableIdFromName = namedDrawableFinder.getIconDrawableIdFromName((flightStepIndicatorLabel == null || (icon = flightStepIndicatorLabel.getIcon()) == null) ? null : icon.getId());
        if (iconDrawableIdFromName != null) {
            return new DrawableResource.ResIdHolder(iconDrawableIdFromName.intValue(), null, false, 6, null);
        }
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter
    public ResultsTemplateActions mapAction(int legNumber, AndroidMultiItemStepIndicatorQuery.ChangeSelection changeSelection, Map<String, ? extends Object> extensions) {
        if (changeSelection == null) {
            return null;
        }
        StepIndicatorChangeSelection.MultiItemShoppingAction multiItemShoppingAction = changeSelection.getStepIndicatorChangeSelection().getMultiItemShoppingAction();
        FlightStepIndicatorChangeSelection flightStepIndicatorChangeSelection = changeSelection.getFlightStepIndicatorChangeSelection();
        String journeyContinuationId = flightStepIndicatorChangeSelection != null ? flightStepIndicatorChangeSelection.getJourneyContinuationId() : null;
        return new ResultsTemplateActions.PackagesStepIndicatorItemAction(legNumber - 1, journeyContinuationId, getSessionId(multiItemShoppingAction), null, getScreen(journeyContinuationId), getAnalytics(changeSelection.getStepIndicatorChangeSelection().getAction().getAnalytics().getClientSideAnalytics(), extensions), 8, null);
    }

    @Override // com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter
    public StepIndicatorData toMapped(@NotNull C46469e<? extends AndroidMultiItemStepIndicatorQuery.Data> c46469e, Map<String, ? extends Object> map, boolean z14) {
        return StepIndicatorResponseAdapter.DefaultImpls.toMapped(this, c46469e, map, z14);
    }
}
