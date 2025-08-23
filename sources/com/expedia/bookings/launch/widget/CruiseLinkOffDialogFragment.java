package com.expedia.bookings.launch.widget;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.app.DialogInterfaceC1561c;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.extensions.StringExtensionsKt;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import java.util.Locale;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CruiseLinkOffDialogFragment.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/launch/widget/CruiseLinkOffDialogFragment;", "Landroidx/fragment/app/l;", "<init>", "()V", "Landroid/view/View;", "getViewForDialog", "()Landroid/view/View;", "view", "", "setupButtons", "(Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "navUtilsWrapper", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "getNavUtilsWrapper", "()Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "setNavUtilsWrapper", "(Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;)V", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CruiseLinkOffDialogFragment extends DialogInterfaceOnCancelListenerC4017l {
    public NavUtilsWrapper navUtilsWrapper;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: CruiseLinkOffDialogFragment.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/launch/widget/CruiseLinkOffDialogFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/expedia/bookings/launch/widget/CruiseLinkOffDialogFragment;", "pos", "Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @SuppressLint({"DefaultLocale"})
        @NotNull
        public final CruiseLinkOffDialogFragment newInstance(@NotNull IPointOfSale pos, @NotNull EndpointProviderInterface endpointProvider) {
            Intrinsics.checkNotNullParameter(pos, "pos");
            Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
            CruiseLinkOffDialogFragment cruiseLinkOffDialogFragment = new CruiseLinkOffDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("pos_url", pos.getUrl());
            bundle.putString("pos_domain", endpointProvider.getDomainUrl());
            cruiseLinkOffDialogFragment.setArguments(bundle);
            return cruiseLinkOffDialogFragment;
        }

        private Companion() {
        }
    }

    @SuppressLint({"InflateParams"})
    private final View getViewForDialog() {
        View viewInflate = requireActivity().getLayoutInflater().inflate(C9869R.layout.fragment_dialog_cruise_linkoff, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @JvmStatic
    @SuppressLint({"DefaultLocale"})
    @NotNull
    public static final CruiseLinkOffDialogFragment newInstance(@NotNull IPointOfSale iPointOfSale, @NotNull EndpointProviderInterface endpointProviderInterface) {
        return INSTANCE.newInstance(iPointOfSale, endpointProviderInterface);
    }

    private final void setupButtons(final View view) {
        UDSButton uDSButton = (UDSButton) view.findViewById(C9869R.id.cruise_expedia_button);
        Bundle arguments = getArguments();
        String strCapitalizeString = null;
        final String string = arguments != null ? arguments.getString("pos_url") : null;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("pos_domain") : null;
        C37921a c37921aM113651c = C37921a.m113651c(getContext(), C9869R.string.cruise_dialog_buton_website_TEMPLATE);
        if (string2 != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            strCapitalizeString = StringExtensionsKt.capitalizeString(string2, locale);
        }
        uDSButton.setText(c37921aM113651c.m113662l("pos_url", strCapitalizeString).m113657b().toString());
        uDSButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.launch.widget.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CruiseLinkOffDialogFragment.setupButtons$lambda$2(this.f48810d, view, string, view2);
            }
        });
        ((Button) view.findViewById(C9869R.id.cruise_dismiss_text)).setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.launch.widget.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CruiseLinkOffDialogFragment.setupButtons$lambda$3(this.f48813d, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupButtons$lambda$2(CruiseLinkOffDialogFragment cruiseLinkOffDialogFragment, View view, String str, View view2) {
        if (cruiseLinkOffDialogFragment.getActivity() != null) {
            NavUtilsWrapper navUtilsWrapper = cruiseLinkOffDialogFragment.getNavUtilsWrapper();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            navUtilsWrapper.sendDeeplinkBackToBrowser(context, Constants.HTTPS_PREFIX + str + "/Cruises?mcicid=App.LS.Cruise.LinkOff");
        }
        OmnitureTracking.trackCruiseInterstitialLinkOff();
        cruiseLinkOffDialogFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupButtons$lambda$3(CruiseLinkOffDialogFragment cruiseLinkOffDialogFragment, View view) {
        OmnitureTracking.trackCruiseInterstitialGoBack();
        cruiseLinkOffDialogFragment.dismiss();
    }

    @NotNull
    public final NavUtilsWrapper getNavUtilsWrapper() {
        NavUtilsWrapper navUtilsWrapper = this.navUtilsWrapper;
        if (navUtilsWrapper != null) {
            return navUtilsWrapper;
        }
        Intrinsics.m123828w("navUtilsWrapper");
        return null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
    @NotNull
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View viewForDialog = getViewForDialog();
        setupButtons(viewForDialog);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(contextRequireContext);
        uDSAlertDialogBuilder.setView(viewForDialog);
        DialogInterfaceC1561c dialogInterfaceC1561cCreate = uDSAlertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC1561cCreate, "with(...)");
        return dialogInterfaceC1561cCreate;
    }

    public final void setNavUtilsWrapper(@NotNull NavUtilsWrapper navUtilsWrapper) {
        Intrinsics.checkNotNullParameter(navUtilsWrapper, "<set-?>");
        this.navUtilsWrapper = navUtilsWrapper;
    }
}
