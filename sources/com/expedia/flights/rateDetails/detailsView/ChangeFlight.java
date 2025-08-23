package com.expedia.flights.rateDetails.detailsView;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.expedia.android.design.component.dialog.UDSDialog;
import com.expedia.android.design.component.dialog.helper.UDSDialogHelper;
import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChangeFlight.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\u0010\u000e\u001a\u00060\u000fj\u0002`\u0010J\u0014\u0010\u0011\u001a\u00020\r2\n\u0010\u000e\u001a\u00060\u000fj\u0002`\u0010H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/detailsView/ChangeFlight;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "changeFlightManager", "Lcom/expedia/flights/rateDetails/detailsView/ChangeFlightManager;", "udsDialogHelper", "Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;", "setup", "", FlightsConstants.LEG_NUMBER, "", "Lcom/expedia/flights/results/LegNumber;", "showDialog", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ChangeFlight extends View {
    public static final int $stable = 8;
    private ChangeFlightManager changeFlightManager;
    private UDSDialogHelper udsDialogHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangeFlight(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void showDialog(int legNumber) {
        ChangeFlightManager changeFlightManager = null;
        UDSDialog uDSDialog = new UDSDialog(null, 1, null);
        UDSDialogHelper uDSDialogHelper = this.udsDialogHelper;
        if (uDSDialogHelper == null) {
            Intrinsics.m123828w("udsDialogHelper");
            uDSDialogHelper = null;
        }
        uDSDialog.setDialogHelper(uDSDialogHelper);
        ChangeFlightManager changeFlightManager2 = this.changeFlightManager;
        if (changeFlightManager2 == null) {
            Intrinsics.m123828w("changeFlightManager");
            changeFlightManager2 = null;
        }
        uDSDialog.setViewModel(new ChangeFlightDialogViewModel(legNumber, changeFlightManager2));
        Context context = getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        uDSDialog.show(((FragmentActivity) context).getSupportFragmentManager(), "");
        ChangeFlightManager changeFlightManager3 = this.changeFlightManager;
        if (changeFlightManager3 == null) {
            Intrinsics.m123828w("changeFlightManager");
        } else {
            changeFlightManager = changeFlightManager3;
        }
        changeFlightManager.trackChangeFlightDisplay(legNumber);
    }

    public final void setup(@NotNull ChangeFlightManager changeFlightManager, @NotNull UDSDialogHelper udsDialogHelper, int legNumber) {
        Intrinsics.checkNotNullParameter(changeFlightManager, "changeFlightManager");
        Intrinsics.checkNotNullParameter(udsDialogHelper, "udsDialogHelper");
        this.changeFlightManager = changeFlightManager;
        this.udsDialogHelper = udsDialogHelper;
        showDialog(legNumber);
    }
}
