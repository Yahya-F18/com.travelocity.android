package com.expedia.trips.common.navigation;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.utils.DebugUtils;
import com.expedia.bookings.data.sdui.SDUIUri;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expediagroup.p150ui.platform.mojo.protocol.model.BottomSheetElement;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pt2.TripsUINavigationAction;
import wt2.C80866a;
import wt2.InterfaceC80868c;

/* compiled from: TripsNavigationActionExtensions.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aA\u0010\u000f\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0011\u0010\u0012\u001a\u00020\u0011*\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lwt2/c;", "Landroid/content/Context;", "context", "Landroid/view/View;", "view", "", BottomSheetElement.JSON_PROPERTY_IS_MODAL, "Lwt2/a;", "intentLauncher", "", "performNavigation", "(Lwt2/c;Landroid/content/Context;Landroid/view/View;ZLwt2/a;)V", "Lpt2/e;", "action", "navAction", "handleNavigateToViewAction", "(Lpt2/e;Lwt2/c;Lwt2/a;Landroid/view/View;Landroid/content/Context;)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "toTripAction", "(Lwt2/c;)Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsNavigationActionExtensionsKt {
    @Deprecated
    public static final void handleNavigateToViewAction(TripsUINavigationAction tripsUINavigationAction, InterfaceC80868c interfaceC80868c, @NotNull C80866a intentLauncher, @NotNull View view, @NotNull Context context) {
        boolean zIsLegacyBrand;
        boolean z14;
        Intrinsics.checkNotNullParameter(intentLauncher, "intentLauncher");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        if (tripsUINavigationAction == null) {
            if (interfaceC80868c != null) {
                performNavigation$default(interfaceC80868c, context, view, false, null, 12, null);
                return;
            }
            return;
        }
        Object applicationContext = context.getApplicationContext();
        BuildConfigProvider buildConfigProvider = applicationContext instanceof BuildConfigProvider ? (BuildConfigProvider) applicationContext : null;
        if (buildConfigProvider != null) {
            zIsLegacyBrand = DebugUtils.isLegacyBrand(buildConfigProvider);
            z14 = false;
        } else {
            zIsLegacyBrand = false;
            z14 = false;
        }
        String resource = tripsUINavigationAction.getResource();
        boolean z15 = z14;
        boolean openExternally = tripsUINavigationAction.getOpenExternally();
        if (tripsUINavigationAction.getIsModal() && !zIsLegacyBrand) {
            z15 = true;
        }
        C80866a.m255859d(intentLauncher, context, resource, openExternally, z15, false, false, 32, null);
    }

    public static /* synthetic */ void handleNavigateToViewAction$default(TripsUINavigationAction tripsUINavigationAction, InterfaceC80868c interfaceC80868c, C80866a c80866a, View view, Context context, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            tripsUINavigationAction = null;
        }
        if ((i14 & 2) != 0) {
            interfaceC80868c = null;
        }
        if ((i14 & 4) != 0) {
            c80866a = C80866a.f334067a;
        }
        handleNavigateToViewAction(tripsUINavigationAction, interfaceC80868c, c80866a, view, context);
    }

    @Deprecated
    public static final void performNavigation(@NotNull InterfaceC80868c interfaceC80868c, @NotNull Context context, View view, boolean z14, @NotNull C80866a intentLauncher) {
        FragmentActivity parentActivity;
        Intrinsics.checkNotNullParameter(interfaceC80868c, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intentLauncher, "intentLauncher");
        if (interfaceC80868c instanceof InterfaceC80868c.e) {
            InterfaceC80868c.e eVar = (InterfaceC80868c.e) interfaceC80868c;
            C80866a.m255859d(intentLauncher, context, eVar.getResource(), eVar.getOpenExternally(), z14, false, false, 32, null);
        } else {
            if (!(interfaceC80868c instanceof InterfaceC80868c.a) || view == null || (parentActivity = ViewExtensionsKt.getParentActivity(view)) == null) {
                return;
            }
            parentActivity.onBackPressed();
        }
    }

    public static /* synthetic */ void performNavigation$default(InterfaceC80868c interfaceC80868c, Context context, View view, boolean z14, C80866a c80866a, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        if ((i14 & 8) != 0) {
            c80866a = C80866a.f334067a;
        }
        performNavigation(interfaceC80868c, context, view, z14, c80866a);
    }

    @NotNull
    public static final TripsAction toTripAction(@NotNull InterfaceC80868c interfaceC80868c) {
        Intrinsics.checkNotNullParameter(interfaceC80868c, "<this>");
        if (!(interfaceC80868c instanceof InterfaceC80868c.e)) {
            return TripsAction.NoAction.INSTANCE;
        }
        InterfaceC80868c.e eVar = (InterfaceC80868c.e) interfaceC80868c;
        return new TripsAction.UILink(new SDUIUri.Http(eVar.getResource(), ""), eVar.getOpenExternally());
    }
}
