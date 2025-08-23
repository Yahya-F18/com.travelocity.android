package com.expedia.bookings.utils;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.appcompat.app.DialogInterfaceC1561c;
import androidx.appcompat.widget.C1712u;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.utils.navigation.NavUtils;
import com.expedia.bookings.widget.DeprecatedProgressDialog;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AirportDropDownUtils.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/utils/AirportDropDownUtils;", "", "<init>", "()V", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AirportDropDownUtils {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: AirportDropDownUtils.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/utils/AirportDropDownUtils$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "anchorView", "Landroidx/appcompat/widget/u;", "createAirportListPopupWindow", "(Landroid/content/Context;Landroid/view/View;)Landroidx/appcompat/widget/u;", "Lcom/expedia/bookings/widget/DeprecatedProgressDialog;", "fetchingRoutesProgressDialog", "(Landroid/content/Context;)Lcom/expedia/bookings/widget/DeprecatedProgressDialog;", "Landroidx/appcompat/app/c;", "failedFetchingRoutesAlertDialog", "(Landroid/content/Context;)Landroidx/appcompat/app/c;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final C1712u createAirportListPopupWindow(@NotNull Context context, @NotNull View anchorView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(anchorView, "anchorView");
            C1712u c1712u = new C1712u(context);
            c1712u.m5840D(anchorView);
            c1712u.m5857f(-anchorView.getHeight());
            c1712u.m5845I(1);
            return c1712u;
        }

        @JvmStatic
        @NotNull
        public final DialogInterfaceC1561c failedFetchingRoutesAlertDialog(@NotNull final Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
            uDSAlertDialogBuilder.setMessage((CharSequence) context.getResources().getString(C9869R.string.error_could_not_load_air_asia));
            uDSAlertDialogBuilder.setNeutralButton((CharSequence) context.getResources().getString(C10001R.string.button_text_ok), new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.utils.h
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i14) {
                    NavUtils.goToLaunchScreen(context);
                }
            });
            uDSAlertDialogBuilder.setCancelable(false);
            DialogInterfaceC1561c dialogInterfaceC1561cCreate = uDSAlertDialogBuilder.create();
            Intrinsics.checkNotNullExpressionValue(dialogInterfaceC1561cCreate, "create(...)");
            return dialogInterfaceC1561cCreate;
        }

        @JvmStatic
        @NotNull
        public final DeprecatedProgressDialog fetchingRoutesProgressDialog(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            DeprecatedProgressDialog deprecatedProgressDialog = new DeprecatedProgressDialog(context);
            deprecatedProgressDialog.setMessage(context.getResources().getString(C9869R.string.loading_air_asia_routes));
            deprecatedProgressDialog.setIndeterminate(true);
            deprecatedProgressDialog.setCancelable(false);
            return deprecatedProgressDialog;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final C1712u createAirportListPopupWindow(@NotNull Context context, @NotNull View view) {
        return INSTANCE.createAirportListPopupWindow(context, view);
    }

    @JvmStatic
    @NotNull
    public static final DialogInterfaceC1561c failedFetchingRoutesAlertDialog(@NotNull Context context) {
        return INSTANCE.failedFetchingRoutesAlertDialog(context);
    }

    @JvmStatic
    @NotNull
    public static final DeprecatedProgressDialog fetchingRoutesProgressDialog(@NotNull Context context) {
        return INSTANCE.fetchingRoutesProgressDialog(context);
    }
}
