package com.expedia.bookings.interfaces.helpers;

import android.content.Context;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.car.tracking.CarTracking;
import com.expedia.bookings.interfaces.LOBWebViewConfigurator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarWebViewConfiguration.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u000f\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/interfaces/helpers/CarWebViewConfiguration;", "Lcom/expedia/bookings/interfaces/LOBWebViewConfigurator;", "<init>", "()V", "trackAppWebViewClose", "", "trackAppWebViewBack", "toolbarShouldHavBackButton", "", "context", "Landroid/content/Context;", "overrideToolbarBackNavContentDescription", "", "()Ljava/lang/Integer;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarWebViewConfiguration implements LOBWebViewConfigurator {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.interfaces.LOBWebViewConfigurator
    public Integer overrideToolbarBackNavContentDescription() {
        return Integer.valueOf(C9869R.string.toolbar_nav_icon_cont_desc);
    }

    @Override // com.expedia.bookings.interfaces.LOBWebViewConfigurator
    public boolean toolbarShouldHavBackButton(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // com.expedia.bookings.interfaces.LOBWebViewConfigurator
    public void trackAppWebViewBack() {
        new CarTracking().trackAppCarWebViewBack();
    }

    @Override // com.expedia.bookings.interfaces.LOBWebViewConfigurator
    public void trackAppWebViewClose() {
        new CarTracking().trackAppCarWebViewClose();
    }
}
