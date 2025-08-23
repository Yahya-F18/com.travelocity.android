package com.expedia.bookings.androidcommon.stepIndicator;

import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.androidcommon.commerce.uimodels.cells.stepindicator.ResultTemplateStepIndicatorItemData;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import e30.AndroidMultiItemStepIndicatorQuery;
import g30.FlightStepIndicatorLabel;
import g30.StepIndicatorChangeSelection;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p43.InterfaceViewOnClickListenerC59475d;
import p43.PriceLockUp;
import p43.StepIndicatorData;
import p755xw.PackageUIDisclaimerDialog;
import p755xw.PackageUIPriceFragment;

/* compiled from: StepIndicatorResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J;\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010JE\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u000e\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u00112\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018JS\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0016\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;", "", "", FlightsConstants.LEG_NUMBER, "Le30/a$c;", "changeSelection", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;", "mapAction", "(ILe30/a$c;Ljava/util/Map;)Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;", "Le30/a$h;", PillElement.JSON_PROPERTY_LABEL, "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getIconDrawable", "(Le30/a$h;)Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "Lma/e;", "Le30/a$e;", ReqResponseLog.KEY_RESPONSE, "", "enableChangeLinks", "Lp43/c;", "toMapped", "(Lma/e;Ljava/util/Map;Z)Lp43/c;", "Le30/a$l;", "step", CarConstants.KEY_DRAWABLE, "extensionProvider", "Lp43/d;", "getStepIndicatorItemData", "(Le30/a$h;Le30/a$c;Le30/a$l;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;ILjava/util/Map;)Lp43/d;", "Le30/a$j;", "priceLockup", "Lp43/a;", "mapPriceLockUp", "(Le30/a$j;)Lp43/a;", "getDisclaimerText", "(Le30/a$j;)Ljava/lang/String;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface StepIndicatorResponseAdapter {

    /* compiled from: StepIndicatorResponseAdapter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class DefaultImpls {
        private static String getDisclaimerText(StepIndicatorResponseAdapter stepIndicatorResponseAdapter, AndroidMultiItemStepIndicatorQuery.PriceLockup priceLockup) {
            PackageUIPriceFragment.Disclaimer disclaimer;
            PackageUIDisclaimerDialog packageUIDisclaimerDialog;
            PackageUIPriceFragment.StrikethroughPrice strikethroughPrice = priceLockup.getPriceSummary().getPackageUIPriceFragment().getPriceDisplay().getStrikethroughPrice();
            if (strikethroughPrice == null || (disclaimer = strikethroughPrice.getDisclaimer()) == null || (packageUIDisclaimerDialog = disclaimer.getPackageUIDisclaimerDialog()) == null) {
                return null;
            }
            return packageUIDisclaimerDialog.getText();
        }

        private static InterfaceViewOnClickListenerC59475d getStepIndicatorItemData(StepIndicatorResponseAdapter stepIndicatorResponseAdapter, AndroidMultiItemStepIndicatorQuery.Label label, AndroidMultiItemStepIndicatorQuery.ChangeSelection changeSelection, AndroidMultiItemStepIndicatorQuery.Step step, DrawableResource.ResIdHolder resIdHolder, int i14, Map<String, ? extends Object> map) {
            FlightStepIndicatorLabel flightStepIndicatorLabel = label.getFlightStepIndicatorLabel();
            StepIndicatorChangeSelection stepIndicatorChangeSelection = changeSelection != null ? changeSelection.getStepIndicatorChangeSelection() : null;
            String text = label.getText();
            String origin = flightStepIndicatorLabel != null ? flightStepIndicatorLabel.getOrigin() : null;
            if (origin == null) {
                origin = "";
            }
            String destination = flightStepIndicatorLabel != null ? flightStepIndicatorLabel.getDestination() : null;
            String str = destination == null ? "" : destination;
            String a11yLabel = step.getA11yLabel();
            boolean currentStep = step.getCurrentStep();
            String label2 = stepIndicatorChangeSelection != null ? stepIndicatorChangeSelection.getLabel() : null;
            String str2 = label2 == null ? "" : label2;
            String a11yLabel2 = stepIndicatorChangeSelection != null ? stepIndicatorChangeSelection.getA11yLabel() : null;
            return new ResultTemplateStepIndicatorItemData(text, origin, str, a11yLabel, currentStep, str2, a11yLabel2 == null ? "" : a11yLabel2, resIdHolder, stepIndicatorResponseAdapter.mapAction(i14, changeSelection, map));
        }

        private static PriceLockUp mapPriceLockUp(StepIndicatorResponseAdapter stepIndicatorResponseAdapter, AndroidMultiItemStepIndicatorQuery.PriceLockup priceLockup) {
            return new PriceLockUp(priceLockup.getA11yPrice(), priceLockup.getLockupPrice(), priceLockup.m70294e(), getDisclaimerText(stepIndicatorResponseAdapter, priceLockup), priceLockup.getStrikeThroughPrice(), priceLockup.getBadge(), priceLockup.getInstallmentPlan());
        }

        public static StepIndicatorData toMapped(@NotNull StepIndicatorResponseAdapter stepIndicatorResponseAdapter, @NotNull C46469e<? extends AndroidMultiItemStepIndicatorQuery.Data> response, Map<String, ? extends Object> map, boolean z14) {
            Intrinsics.checkNotNullParameter(response, "response");
            AndroidMultiItemStepIndicatorQuery.Data data = (AndroidMultiItemStepIndicatorQuery.Data) response.data;
            if (data == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int i14 = 0;
            for (Object obj : data.getMultiItemStepIndicator().m70289b()) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                AndroidMultiItemStepIndicatorQuery.Step step = (AndroidMultiItemStepIndicatorQuery.Step) obj;
                arrayList.add(getStepIndicatorItemData(stepIndicatorResponseAdapter, step.getLabel(), z14 ? step.getChangeSelection() : null, step, stepIndicatorResponseAdapter.getIconDrawable(step.getLabel()), i14, map));
                i14 = i15;
            }
            AndroidMultiItemStepIndicatorQuery.PriceLockup priceLockup = data.getMultiItemStepIndicator().getPriceLockup();
            return new StepIndicatorData(arrayList, priceLockup != null ? mapPriceLockUp(stepIndicatorResponseAdapter, priceLockup) : null, response.extensions, null, 8, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StepIndicatorData toMapped$default(StepIndicatorResponseAdapter stepIndicatorResponseAdapter, C46469e c46469e, Map map, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toMapped");
            }
            if ((i14 & 2) != 0) {
                map = null;
            }
            if ((i14 & 4) != 0) {
                z14 = true;
            }
            return stepIndicatorResponseAdapter.toMapped(c46469e, map, z14);
        }
    }

    DrawableResource.ResIdHolder getIconDrawable(@NotNull AndroidMultiItemStepIndicatorQuery.Label label);

    ResultsTemplateActions mapAction(int legNumber, AndroidMultiItemStepIndicatorQuery.ChangeSelection changeSelection, Map<String, ? extends Object> extensions);

    StepIndicatorData toMapped(@NotNull C46469e<? extends AndroidMultiItemStepIndicatorQuery.Data> response, Map<String, ? extends Object> extensions, boolean enableChangeLinks);
}
