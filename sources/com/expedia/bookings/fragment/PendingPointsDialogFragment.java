package com.expedia.bookings.fragment;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.appcompat.app.DialogInterfaceC1561c;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.data.pos.PointOfSaleProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.legacy.utils.PackageUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PendingPointsDialogFragment.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000  2\u00020\u0001:\u0003!\" B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/fragment/PendingPointsDialogFragment;", "Landroidx/fragment/app/l;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "lobPluralId", "days", "", "createAccessibilityText", "(II)Ljava/lang/String;", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "createDaysText", "(I)Ljava/lang/String;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringProvider;", "stringProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringProvider;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Companion", "Dependencies", "Injector", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PendingPointsDialogFragment extends DialogInterfaceOnCancelListenerC4017l {
    public static final int ACTIVITY_DAYS = 30;
    public static final int BUNDLE_DAYS = 30;
    public static final int CAR_DAYS = 90;
    public static final int CRUISE_DAYS = 45;
    public static final int FLIGHT_DAYS = 30;
    public static final int HOTEL_DAYS = 35;
    private StringProvider stringProvider;
    public TnLEvaluator tnLEvaluator;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PendingPointsDialogFragment.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000b¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/fragment/PendingPointsDialogFragment$Companion;", "", "<init>", "()V", "", "title", "Landroidx/fragment/app/l;", "newInstance", "(Ljava/lang/String;)Landroidx/fragment/app/l;", "", "FLIGHT_DAYS", "I", "BUNDLE_DAYS", "ACTIVITY_DAYS", "HOTEL_DAYS", "CRUISE_DAYS", "CAR_DAYS", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DialogInterfaceOnCancelListenerC4017l newInstance(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            PendingPointsDialogFragment pendingPointsDialogFragment = new PendingPointsDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("title", title);
            pendingPointsDialogFragment.setArguments(bundle);
            return pendingPointsDialogFragment;
        }

        private Companion() {
        }
    }

    /* compiled from: PendingPointsDialogFragment.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/fragment/PendingPointsDialogFragment$Dependencies;", "", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Dependencies {
        public static final int $stable = 8;

        @NotNull
        private final TnLEvaluator tnLEvaluator;

        public Dependencies(@NotNull TnLEvaluator tnLEvaluator) {
            Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
            this.tnLEvaluator = tnLEvaluator;
        }

        @NotNull
        public final TnLEvaluator getTnLEvaluator() {
            return this.tnLEvaluator;
        }
    }

    /* compiled from: PendingPointsDialogFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/fragment/PendingPointsDialogFragment$Injector;", "Lcom/expedia/bookings/fragment/FragmentDependencyInjector;", "Lcom/expedia/bookings/fragment/PendingPointsDialogFragment;", "dependencies", "Lcom/expedia/bookings/fragment/PendingPointsDialogFragment$Dependencies;", "<init>", "(Lcom/expedia/bookings/fragment/PendingPointsDialogFragment$Dependencies;)V", "getDependencies", "()Lcom/expedia/bookings/fragment/PendingPointsDialogFragment$Dependencies;", "fragmentClass", "Ljava/lang/Class;", "getFragmentClass", "()Ljava/lang/Class;", "inject", "", "fragment", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Injector extends FragmentDependencyInjector<PendingPointsDialogFragment> {
        public static final int $stable = 8;

        @NotNull
        private final Dependencies dependencies;

        @NotNull
        private final Class<PendingPointsDialogFragment> fragmentClass;

        public Injector(@NotNull Dependencies dependencies) {
            Intrinsics.checkNotNullParameter(dependencies, "dependencies");
            this.dependencies = dependencies;
            this.fragmentClass = PendingPointsDialogFragment.class;
        }

        @NotNull
        public final Dependencies getDependencies() {
            return this.dependencies;
        }

        @Override // com.expedia.bookings.fragment.FragmentDependencyInjector
        @NotNull
        public Class<PendingPointsDialogFragment> getFragmentClass() {
            return this.fragmentClass;
        }

        @Override // com.expedia.bookings.fragment.FragmentDependencyInjector
        public void inject(@NotNull PendingPointsDialogFragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            fragment.setTnLEvaluator(this.dependencies.getTnLEvaluator());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$0(DialogInterface dialogInterface, int i14) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    @NotNull
    public final String createAccessibilityText(int lobPluralId, int days) {
        StringProvider stringProvider = this.stringProvider;
        if (stringProvider == null) {
            Intrinsics.m123828w("stringProvider");
            stringProvider = null;
        }
        return stringProvider.template(lobPluralId, days).put("number_of_days", String.valueOf(days)).format().toString();
    }

    @NotNull
    public final String createDaysText(int days) {
        StringProvider stringProvider = this.stringProvider;
        if (stringProvider == null) {
            Intrinsics.m123828w("stringProvider");
            stringProvider = null;
        }
        return stringProvider.template(C9869R.plurals.number_of_days_points_TEMPLATE, days).put("number_of_days", String.valueOf(days)).format().toString();
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("tnLEvaluator");
        return null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.stringProvider = new StringProvider(context);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
    @SuppressLint({"InflateParams"})
    @NotNull
    public Dialog onCreateDialog(Bundle savedInstanceState) throws Resources.NotFoundException {
        Bundle arguments = getArguments();
        String string = null;
        String string2 = arguments != null ? arguments.getString("title") : null;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(contextRequireContext);
        if (string2 != null) {
            uDSAlertDialogBuilder.setTitle((CharSequence) string2);
        }
        LayoutInflater layoutInflater = requireActivity().getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
        View viewInflate = layoutInflater.inflate(C9869R.layout.fragment_dialog_pending_points, (ViewGroup) null);
        uDSAlertDialogBuilder.setView(viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(C9869R.id.flights_days);
        ((TableRow) viewInflate.findViewById(C9869R.id.flight_points_row)).setContentDescription(createAccessibilityText(C9869R.plurals.pending_points_flights_accessibility_TEMPLATE, 30));
        textView.setText(createDaysText(30));
        TextView textView2 = (TextView) viewInflate.findViewById(C9869R.id.packages_days);
        TableRow tableRow = (TableRow) viewInflate.findViewById(C9869R.id.bundles_points_row);
        TextView textView3 = (TextView) viewInflate.findViewById(C9869R.id.packages_pp);
        if (getContext() != null) {
            Resources resources = getResources();
            PackageUtil packageUtil = PackageUtil.INSTANCE;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            string = resources.getString(packageUtil.packageTitle(new PointOfSaleProvider(contextRequireContext2), getTnLEvaluator()));
        }
        textView3.setText(string);
        tableRow.setContentDescription(createAccessibilityText(C9869R.plurals.pending_points_bundles_accessibility_TEMPLATE, 30));
        textView2.setText(createDaysText(30));
        TextView textView4 = (TextView) viewInflate.findViewById(C9869R.id.activities_days);
        ((TableRow) viewInflate.findViewById(C9869R.id.activities_points_row)).setContentDescription(createAccessibilityText(C9869R.plurals.pending_points_activities_accessibility_TEMPLATE, 30));
        textView4.setText(createDaysText(30));
        TextView textView5 = (TextView) viewInflate.findViewById(C9869R.id.hotels_days);
        ((TableRow) viewInflate.findViewById(C9869R.id.hotels_points_row)).setContentDescription(createAccessibilityText(C9869R.plurals.pending_points_hotels_accessibility_TEMPLATE, 35));
        textView5.setText(createDaysText(35));
        TextView textView6 = (TextView) viewInflate.findViewById(C9869R.id.cruises_days);
        ((TableRow) viewInflate.findViewById(C9869R.id.cruises_points_row)).setContentDescription(createAccessibilityText(C9869R.plurals.pending_points_cruises_accessibility_TEMPLATE, 45));
        textView6.setText(createDaysText(45));
        TextView textView7 = (TextView) viewInflate.findViewById(C9869R.id.cars_days);
        ((TableRow) viewInflate.findViewById(C9869R.id.cars_points_row)).setContentDescription(createAccessibilityText(C9869R.plurals.pending_points_cars_accessibility_TEMPLATE, 90));
        textView7.setText(createDaysText(90));
        uDSAlertDialogBuilder.setNegativeButton((CharSequence) getResources().getString(C10001R.string.button_text_ok), new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.fragment.j
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                PendingPointsDialogFragment.onCreateDialog$lambda$0(dialogInterface, i14);
            }
        });
        DialogInterfaceC1561c dialogInterfaceC1561cCreate = uDSAlertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC1561cCreate, "create(...)");
        return dialogInterfaceC1561cCreate;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }
}
