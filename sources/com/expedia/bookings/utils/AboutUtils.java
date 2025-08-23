package com.expedia.bookings.utils;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.activity.AboutWebViewActivity;
import com.expedia.bookings.activity.OpenSourceLicenseWebViewActivity;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogDisplayState;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.SettingUtils;
import com.expedia.bookings.androidcommon.utils.SocialUtils;
import com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageActivity;
import com.expedia.bookings.data.pos.PointOfSale;
import com.expedia.bookings.dialog.ClearPrivateDataDialog;
import com.expedia.bookings.platformfeatures.pos.PointOfSaleId;
import com.expedia.bookings.platformfeatures.user.IUser;
import com.expedia.bookings.profile.ProfileIdentifier;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.AboutUtils;
import com.expedia.bookings.widget.DomainAdapter;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.creditcard.CreditCardWebViewActivity;
import com.expedia.profile.activity.ProfileActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import jr3.C37921a;

/* loaded from: classes5.dex */
public class AboutUtils {
    private Context context;
    private EndpointProviderInterface endpointProvider;
    private ProductFlavourFeatureConfig featureConfiguration;
    private PointOfSaleSource pointOfSaleSource;

    public static class CountrySelectDialog extends DialogInterfaceOnCancelListenerC4017l {
        static final String IS_USER_SIGNED_IN_KEY = "isUserSignedIn";
        private static final String VRBO_DOMAIN = "www.vrbo.com";

        private int getIndexOfValue(int[] iArr, int i14) {
            for (int i15 = 0; i15 < iArr.length; i15++) {
                if (iArr[i15] == i14) {
                    return i15;
                }
            }
            return -1;
        }

        public static CountrySelectDialog newInstance(boolean z14) {
            CountrySelectDialog countrySelectDialog = new CountrySelectDialog();
            Bundle bundle = new Bundle();
            bundle.putBoolean(IS_USER_SIGNED_IN_KEY, z14);
            countrySelectDialog.setArguments(bundle);
            return countrySelectDialog;
        }

        @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
        @NonNull
        public Dialog onCreateDialog(Bundle bundle) {
            Bundle arguments = getArguments();
            final boolean z14 = arguments != null ? arguments.getBoolean(IS_USER_SIGNED_IN_KEY) : false;
            UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(getActivity());
            List<IPointOfSale> allPointsOfSale = PointOfSale.getAllPointsOfSale(getActivity());
            allPointsOfSale.removeIf(new Predicate() { // from class: com.expedia.bookings.utils.g
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return Integer.valueOf(((IPointOfSale) obj).getSiteId()).equals(Integer.valueOf(PointOfSaleId.HCOM_UNITED_ARAB_EMIRATES.getId()));
                }
            });
            int size = allPointsOfSale.size();
            CharSequence[] charSequenceArr = new CharSequence[size];
            CharSequence[] charSequenceArr2 = new CharSequence[size];
            Integer[] numArr = new Integer[size];
            final int[] iArr = new int[size];
            for (int i14 = 0; i14 < size; i14++) {
                IPointOfSale iPointOfSale = allPointsOfSale.get(i14);
                charSequenceArr[i14] = getActivity().getString(iPointOfSale.getCountryNameResId());
                if (Objects.equals(iPointOfSale.getUrl(), VRBO_DOMAIN)) {
                    charSequenceArr2[i14] = null;
                } else {
                    charSequenceArr2[i14] = iPointOfSale.getUrl();
                }
                iArr[i14] = iPointOfSale.getPointOfSaleId().getId();
                numArr[i14] = Integer.valueOf(iPointOfSale.getCountryFlagResId());
            }
            final int indexOfValue = getIndexOfValue(iArr, SettingUtils.get((Context) getActivity(), C9869R.string.PointOfSaleKey, -1));
            DomainAdapter domainAdapter = new DomainAdapter(getActivity());
            domainAdapter.setDomains(charSequenceArr, charSequenceArr2, numArr);
            domainAdapter.setSelected(indexOfValue);
            uDSAlertDialogBuilder.setAdapter((ListAdapter) domainAdapter, new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.utils.AboutUtils.CountrySelectDialog.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i15) {
                    if (i15 != indexOfValue) {
                        ClearPrivateDataDialog.newInstance(z14, iArr[i15]).show(CountrySelectDialog.this.getActivity().getSupportFragmentManager(), "dialog_from_about_utils");
                    }
                }
            });
            uDSAlertDialogBuilder.setPositiveButton(C10001R.string.button_text_ok, new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.utils.AboutUtils.CountrySelectDialog.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i15) {
                }
            });
            uDSAlertDialogBuilder.setNegativeButton(C10001R.string.cancel_button_text, new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.utils.AboutUtils.CountrySelectDialog.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i15) {
                }
            });
            return uDSAlertDialogBuilder.create();
        }
    }

    public interface CountrySelectDialogListener {
        void onNewCountrySelected(int i14);
    }

    public AboutUtils(Context context, PointOfSaleSource pointOfSaleSource, ProductFlavourFeatureConfig productFlavourFeatureConfig, EndpointProviderInterface endpointProviderInterface) {
        this.context = context;
        this.pointOfSaleSource = pointOfSaleSource;
        this.featureConfiguration = productFlavourFeatureConfig;
        this.endpointProvider = endpointProviderInterface;
    }

    public static void openWebsite(Context context, String str, boolean z14) {
        openWebsite(context, str, z14, null);
    }

    public DialogInterfaceOnCancelListenerC4017l createContactExpediaDialog() {
        return new ContactExpediaDialog();
    }

    public void openAccessibilityPolicy(Context context, String str) {
        openWebsite(context, this.pointOfSaleSource.getPointOfSale().getAccessibilityPolicyUrl(), str);
    }

    public void openAccountPage(String str) {
        OmnitureTracking.trackClickEditAccountWebView();
        openWebsite(this.context, this.pointOfSaleSource.getPointOfSale().getAccountPageUrl(), str);
    }

    public void openAccountSettingsPage(String str) {
        OmnitureTracking.trackClickEditAccountWebView();
        openWebsite(this.context, this.endpointProvider.getAccountSettingsUrl(), str);
    }

    public void openCouponPage(String str) {
        OmnitureTracking.trackClickAccountCouponWebView();
        StringBuilder sb4 = new StringBuilder();
        String accountPageUrl = this.pointOfSaleSource.getPointOfSale().getAccountPageUrl();
        sb4.append(accountPageUrl);
        if (accountPageUrl.contains("?")) {
            sb4.append("&");
        } else {
            sb4.append("?");
        }
        sb4.append("selc=coupons#coupons");
        openWebsite(this.context, sb4.toString(), str);
    }

    public void openCouponsAndCreditsPage(String str) {
        OmnitureTracking.trackClickCouponsAndCreditsWebView();
        openWebsite(this.context, this.endpointProvider.getCouponsAndCreditsUrl(), str);
    }

    public void openCreditCardPillarPage() {
        this.context.startActivity(CreditCardPillarPageActivity.createIntent(this.context, null));
    }

    public void openDoNotSellMyPersonalInformation() {
        OmnitureTracking.trackClickDoNotSellMyPersonalInformation();
        openWebsite(this.context, this.pointOfSaleSource.getPointOfSale().getDoNotSellMyPersonalInformationUrl(), false);
    }

    public void openExpediaLogoWebsite() {
        if (this.featureConfiguration.getCopyrightLogoUrl() != null) {
            openWebsite(this.context, this.featureConfiguration.getCopyrightLogoUrl(), false);
        }
    }

    public void openExpediaWebsite() {
        OmnitureTracking.trackClickSupportWebsite();
        openWebsite(this.context, this.pointOfSaleSource.getPointOfSale().getWebsiteUrl(), false);
    }

    public void openHcomCreditCardMenu(String str) {
        String str2 = this.endpointProvider.getE3EndpointUrl() + this.pointOfSaleSource.getPointOfSale().getCreditCardUrl();
        CreditCardWebViewActivity.IntentBuilder intentBuilder = new CreditCardWebViewActivity.IntentBuilder(this.context);
        intentBuilder.setUrl(str2);
        if (str != null && !str.isEmpty()) {
            intentBuilder.setTitle(str);
        }
        this.context.startActivity(intentBuilder.getIntent());
    }

    public void openLegalInformation(Context context, String str) {
        openWebsite(context, this.pointOfSaleSource.getPointOfSale().getLegalInformationUrl(), str);
    }

    public void openOpenSourceLicenses() {
        OmnitureTracking.trackClickOpenSourceLicenses();
        Context context = this.context;
        context.startActivity(OpenSourceLicenseWebViewActivity.createIntent(context));
    }

    public void openPaymentCardsPage(String str) {
        OmnitureTracking.trackClickPaymentsPageWebView();
        openWebsite(this.context, this.endpointProvider.getPaymentCardsUrl(), str);
    }

    public void openPersonalInfoPage() {
        Intent intent = new Intent(this.context, (Class<?>) ProfileActivity.class);
        intent.putExtra("COMPONENT_EXTRA", ProfileIdentifier.PERSONAL_DETAILS.getId());
        intent.putExtra(UDSFullScreenDialogActivity.DISPLAY_STATE, UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR);
        intent.setFlags(67108864);
        this.context.startActivity(intent);
    }

    public void openPrivacyPolicy() {
        OmnitureTracking.trackClickPrivacyPolicy();
        openWebsite(this.context, this.pointOfSaleSource.getPointOfSale().getPrivacyPolicyUrl(), false);
    }

    public void openReviewsPage(String str) {
        OmnitureTracking.trackClickReviewsPageWebView();
        openWebsite(this.context, this.endpointProvider.getReviewsUrl(), str);
    }

    public void openSortOrderDisclosure() {
        openWebsite(this.context, this.pointOfSaleSource.getPointOfSale().getHotelsResultsSortFaqUrl(), false);
    }

    public void openTSAInfoNativePage() {
        Intent intent = new Intent(this.context, (Class<?>) ProfileActivity.class);
        intent.putExtra("COMPONENT_EXTRA", ProfileIdentifier.TSA.getId());
        intent.putExtra(UDSFullScreenDialogActivity.DISPLAY_STATE, UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR);
        intent.setFlags(67108864);
        this.context.startActivity(intent);
    }

    public void openTermsAndConditions() {
        OmnitureTracking.trackClickTermsAndConditions();
        openWebsite(this.context, this.pointOfSaleSource.getPointOfSale().getTermsAndConditionsUrl(), false);
    }

    public void openVrboTermsAndCondition() {
        OmnitureTracking.trackClickTermsAndConditions();
        openWebsite(this.context, this.pointOfSaleSource.getPointOfSale().getVrboTermsAndConditionsURL(), false);
    }

    public void rateApp() {
        OmnitureTracking.trackClickRateApp();
        Context context = this.context;
        PlayStoreUtil.openPlayStore(context, context.getPackageName());
    }

    private static void openWebsite(Context context, String str, String str2) {
        openWebsite(context, str, false, str2);
    }

    public static void openWebsite(Context context, String str, boolean z14, String str2) {
        if (z14) {
            SocialUtils.openSite(context, str);
            return;
        }
        AboutWebViewActivity.IntentBuilder intentBuilder = new AboutWebViewActivity.IntentBuilder(context);
        intentBuilder.setUrl(str);
        if (str2 != null && !str2.isEmpty()) {
            intentBuilder.setTitle(str2);
        }
        context.startActivity(intentBuilder.getIntent());
    }

    public static class ContactExpediaDialog extends DialogInterfaceOnCancelListenerC4017l {
        ProductFlavourFeatureConfig featureConfiguration;
        PointOfSaleSource pointOfSaleSource;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onCreateDialog$0() {
            AboutUtils.openWebsite((Context) getActivity(), this.pointOfSaleSource.getPointOfSale().getBookingSupportUrl(), false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onCreateDialog$1() {
            AboutUtils.openWebsite((Context) getActivity(), this.pointOfSaleSource.getPointOfSale().getContactUsSupportArticleUrl(), false);
        }

        public void contactViaPhone() {
            trackCallSupport();
            IUser user = C12889Ui.getApplication(getContext()).appComponent().userStateManager().getUserSource().getUser();
            if (user == null || user.getSupportPhoneNumberBestForUser() == null) {
                SocialUtils.call(getActivity(), this.pointOfSaleSource.getPointOfSale().getSupportPhoneNumber());
            } else {
                SocialUtils.call(getActivity(), user.getSupportPhoneNumberBestForUser());
            }
        }

        @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
        @NonNull
        public Dialog onCreateDialog(Bundle bundle) {
            UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(getActivity(), C9869R.style.AlertDialogTheme_BookingSupport);
            uDSAlertDialogBuilder.setTitle(C9869R.string.contact_booking_support);
            boolean z14 = this.pointOfSaleSource.getPointOfSale().getContactUsSupportArticleUrl() != null;
            ArrayList arrayList = new ArrayList();
            final ArrayList arrayList2 = new ArrayList();
            if (!this.featureConfiguration.isVrBrand()) {
                arrayList.add(C37921a.m113651c(getActivity(), C9869R.string.call_brand_TEMPLATE).m113662l("brand", getActivity().getString(C9869R.string.brand_name)).m113657b().toString());
                arrayList2.add(new Runnable() { // from class: com.expedia.bookings.utils.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f49438d.contactViaPhone();
                    }
                });
            }
            arrayList.add(getActivity().getString(C9869R.string.contact_expedia_website));
            arrayList2.add(new Runnable() { // from class: com.expedia.bookings.utils.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f49440d.lambda$onCreateDialog$0();
                }
            });
            if (z14) {
                arrayList.add(getActivity().getString(C9869R.string.contact_us_article_website));
                arrayList2.add(new Runnable() { // from class: com.expedia.bookings.utils.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f49442d.lambda$onCreateDialog$1();
                    }
                });
            }
            uDSAlertDialogBuilder.setItems((CharSequence[]) arrayList.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.utils.d
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i14) {
                    ((Runnable) arrayList2.get(i14)).run();
                }
            });
            uDSAlertDialogBuilder.setNegativeButton(C10001R.string.cancel_button_text, new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.utils.e
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i14) {
                    AboutUtils.ContactExpediaDialog.m41852d(dialogInterface, i14);
                }
            });
            uDSAlertDialogBuilder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.expedia.bookings.utils.f
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    AboutUtils.ContactExpediaDialog.m41851c(dialogInterface);
                }
            });
            return uDSAlertDialogBuilder.create();
        }

        public void trackCallSupport() {
            Log.m40551d("Tracking \"call support\" onClick");
            OmnitureTracking.trackSimpleEvent(null, "event35", "App.Info.CallSupport", null);
        }

        /* renamed from: c */
        public static /* synthetic */ void m41851c(DialogInterface dialogInterface) {
        }

        /* renamed from: d */
        public static /* synthetic */ void m41852d(DialogInterface dialogInterface, int i14) {
        }
    }
}
