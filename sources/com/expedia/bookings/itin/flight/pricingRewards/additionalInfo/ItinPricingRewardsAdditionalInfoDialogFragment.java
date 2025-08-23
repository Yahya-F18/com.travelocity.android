package com.expedia.bookings.itin.flight.pricingRewards.additionalInfo;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import androidx.fragment.app.FragmentActivity;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: ItinPricingRewardsAdditionalInfoDialogFragment.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001c\u001a\u00020\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0018R+\u0010%\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d8F@GX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoDialogFragment;", "Landroidx/fragment/app/l;", "<init>", "()V", "", "linkText", "url", "", "createAndAddAdditionalFeesLinkTextViewToContainer", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/widget/LinearLayout;", "additionalFeesLinksContainer$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getAdditionalFeesLinksContainer", "()Landroid/widget/LinearLayout;", "additionalFeesLinksContainer", "Lcom/eg/android/ui/components/TextView;", "bodyText$delegate", "getBodyText", "()Lcom/eg/android/ui/components/TextView;", "bodyText", "doneButton$delegate", "getDoneButton", "doneButton", "Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoDialogFragmentViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoDialogFragmentViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoDialogFragmentViewModel;)V", "viewModel", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SuppressLint({"InflateParams"})
@Deprecated
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinPricingRewardsAdditionalInfoDialogFragment extends DialogInterfaceOnCancelListenerC4017l {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(ItinPricingRewardsAdditionalInfoDialogFragment.class, "additionalFeesLinksContainer", "getAdditionalFeesLinksContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(ItinPricingRewardsAdditionalInfoDialogFragment.class, "bodyText", "getBodyText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ItinPricingRewardsAdditionalInfoDialogFragment.class, "doneButton", "getDoneButton()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(ItinPricingRewardsAdditionalInfoDialogFragment.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoDialogFragmentViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: additionalFeesLinksContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty additionalFeesLinksContainer = KotterKnifeKt.bindView((DialogInterfaceOnCancelListenerC4017l) this, C9867R.id.additional_fees_links_container);

    /* renamed from: bodyText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bodyText = KotterKnifeKt.bindView((DialogInterfaceOnCancelListenerC4017l) this, C9867R.id.body);

    /* renamed from: doneButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty doneButton = KotterKnifeKt.bindView((DialogInterfaceOnCancelListenerC4017l) this, C9867R.id.done_button);

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel = new NotNullObservableProperty<ItinPricingRewardsAdditionalInfoDialogFragmentViewModel>() { // from class: com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoDialogFragment$special$$inlined$notNullAndObservable$1
        @Override // com.expedia.util.NotNullObservableProperty
        public void afterChange(ItinPricingRewardsAdditionalInfoDialogFragmentViewModel newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            ItinPricingRewardsAdditionalInfoDialogFragmentViewModel itinPricingRewardsAdditionalInfoDialogFragmentViewModel = newValue;
            C78332b<Pair<String, String>> createAdditionalFeesLinkSubject = itinPricingRewardsAdditionalInfoDialogFragmentViewModel.getCreateAdditionalFeesLinkSubject();
            final ItinPricingRewardsAdditionalInfoDialogFragment itinPricingRewardsAdditionalInfoDialogFragment = this.this$0;
            createAdditionalFeesLinkSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoDialogFragment$viewModel$2$1
                @Override // zs3.InterfaceC88517g
                public final void accept(Pair<String, String> pair) {
                    itinPricingRewardsAdditionalInfoDialogFragment.createAndAddAdditionalFeesLinkTextViewToContainer(pair.m122967a(), pair.m122968b());
                }
            });
            C78332b<Unit> clearAdditionalFeesLinksSubject = itinPricingRewardsAdditionalInfoDialogFragmentViewModel.getClearAdditionalFeesLinksSubject();
            final ItinPricingRewardsAdditionalInfoDialogFragment itinPricingRewardsAdditionalInfoDialogFragment2 = this.this$0;
            clearAdditionalFeesLinksSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoDialogFragment$viewModel$2$2
                @Override // zs3.InterfaceC88517g
                public final void accept(Unit unit) {
                    itinPricingRewardsAdditionalInfoDialogFragment2.getAdditionalFeesLinksContainer().removeAllViews();
                }
            });
            ObservableViewExtensionsKt.subscribeText(itinPricingRewardsAdditionalInfoDialogFragmentViewModel.getBodyTextSubject(), this.this$0.getBodyText());
            ViewExtensionsKt.appendRoleContDesc(this.this$0.getDoneButton(), this.this$0.getDoneButton().getText().toString(), C10001R.string.accessibility_cont_desc_role_button);
            TextView doneButton = this.this$0.getDoneButton();
            final ItinPricingRewardsAdditionalInfoDialogFragment itinPricingRewardsAdditionalInfoDialogFragment3 = this.this$0;
            doneButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoDialogFragment$viewModel$2$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    itinPricingRewardsAdditionalInfoDialogFragment3.dismiss();
                }
            });
            C78332b<Unit> dismissDialogSubject = itinPricingRewardsAdditionalInfoDialogFragmentViewModel.getDismissDialogSubject();
            final ItinPricingRewardsAdditionalInfoDialogFragment itinPricingRewardsAdditionalInfoDialogFragment4 = this.this$0;
            dismissDialogSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoDialogFragment$viewModel$2$4
                @Override // zs3.InterfaceC88517g
                public final void accept(Unit unit) {
                    itinPricingRewardsAdditionalInfoDialogFragment4.dismiss();
                }
            });
            itinPricingRewardsAdditionalInfoDialogFragmentViewModel.setSubscriptions();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public final void createAndAddAdditionalFeesLinkTextViewToContainer(String linkText, final String url) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C9867R.layout.additional_fees_link_text_view, (ViewGroup) null);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.eg.android.ui.components.TextView");
        TextView textView = (TextView) viewInflate;
        textView.setText(linkText);
        ViewExtensionsKt.appendRoleContDesc(textView, textView.getText().toString(), C10001R.string.accessibility_cont_desc_role_button);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ItinPricingRewardsAdditionalInfoDialogFragment.createAndAddAdditionalFeesLinkTextViewToContainer$lambda$2(this.f48561d, url, view);
            }
        });
        getAdditionalFeesLinksContainer().addView(textView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createAndAddAdditionalFeesLinkTextViewToContainer$lambda$2(ItinPricingRewardsAdditionalInfoDialogFragment itinPricingRewardsAdditionalInfoDialogFragment, String str, View view) {
        itinPricingRewardsAdditionalInfoDialogFragment.getViewModel().getOpenAdditionalFeesLinkInBrowserSubject().onNext(str);
    }

    @NotNull
    public final LinearLayout getAdditionalFeesLinksContainer() {
        return (LinearLayout) this.additionalFeesLinksContainer.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final TextView getBodyText() {
        return (TextView) this.bodyText.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getDoneButton() {
        return (TextView) this.doneButton.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final ItinPricingRewardsAdditionalInfoDialogFragmentViewModel getViewModel() {
        return (ItinPricingRewardsAdditionalInfoDialogFragmentViewModel) this.viewModel.getValue(this, $$delegatedProperties[3]);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
    @NotNull
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setCancelable(true);
            builder.setView(activity.getLayoutInflater().inflate(C9867R.layout.itin_pricing_rewards_additional_info_dialog, (ViewGroup) null));
            AlertDialog alertDialogCreate = builder.create();
            if (alertDialogCreate != null) {
                return alertDialogCreate;
            }
        }
        throw new IllegalStateException("Activity cannot be null");
    }

    public final void setViewModel(@NotNull ItinPricingRewardsAdditionalInfoDialogFragmentViewModel itinPricingRewardsAdditionalInfoDialogFragmentViewModel) {
        Intrinsics.checkNotNullParameter(itinPricingRewardsAdditionalInfoDialogFragmentViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[3], itinPricingRewardsAdditionalInfoDialogFragmentViewModel);
    }
}
