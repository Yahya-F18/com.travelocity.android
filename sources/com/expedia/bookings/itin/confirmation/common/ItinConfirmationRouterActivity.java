package com.expedia.bookings.itin.confirmation.common;

import android.os.Bundle;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.itin.utils.navigation.ItinActivity;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinConfirmationRouterActivity.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRouterActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "Lcom/expedia/bookings/itin/utils/navigation/ItinActivity;", "<init>", "()V", "value", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRouterActivityViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRouterActivityViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRouterActivityViewModel;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinConfirmationRouterActivity extends AbstractAppCompatActivity implements ItinActivity {
    public static final int $stable = 8;
    public ItinConfirmationRouterActivityViewModel viewModel;

    @NotNull
    public final ItinConfirmationRouterActivityViewModel getViewModel() {
        ItinConfirmationRouterActivityViewModel itinConfirmationRouterActivityViewModel = this.viewModel;
        if (itinConfirmationRouterActivityViewModel != null) {
            return itinConfirmationRouterActivityViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String stringExtra = getIntent().getStringExtra("tripId");
        if (stringExtra == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String stringExtra2 = getIntent().getStringExtra("ITIN_ERROR_ID");
        Serializable serializableExtra = getIntent().getSerializableExtra("ITIN_CONFIRMATION_TYPE");
        Intrinsics.m123813h(serializableExtra, "null cannot be cast to non-null type com.expedia.bookings.platformfeatures.utils.ItinConfirmationType");
        getViewModel().routeToCheckout(this, stringExtra, stringExtra2, (ItinConfirmationType) serializableExtra);
    }

    public final void setViewModel(@NotNull ItinConfirmationRouterActivityViewModel itinConfirmationRouterActivityViewModel) {
        Intrinsics.checkNotNullParameter(itinConfirmationRouterActivityViewModel, "<set-?>");
        this.viewModel = itinConfirmationRouterActivityViewModel;
    }
}
