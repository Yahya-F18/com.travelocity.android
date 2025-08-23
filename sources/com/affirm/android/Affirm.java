package com.affirm.android;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.affirm.android.AffirmTrackView;
import com.affirm.android.AffirmTracker;
import com.affirm.android.ModalFragment;
import com.affirm.android.exception.AffirmException;
import com.affirm.android.model.AffirmTrack;
import com.affirm.android.model.CardDetails;
import com.affirm.android.model.Checkout;
import com.affirm.android.model.Item;
import com.affirm.android.model.PromoPageType;
import com.affirm.android.model.VcnReason;
import com.expedia.p125lx.common.MapConstants;
import com.google.gson.C19435m;
import java.math.BigDecimal;
import java.util.List;
import org.joda.money.Money;

/* loaded from: classes12.dex */
public final class Affirm {
    private static final int DEFAULT_CHECKOUT_REQUEST = 8076;
    private static final int DEFAULT_PREQUAL_REQUEST = 8078;
    private static final String DEFAULT_RECEIVE_REASON_CODES = "false";
    private static final int DEFAULT_VCN_CHECKOUT_REQUEST = 8077;
    private static final String LIFE_FRAGMENT_TAG = "LifeFragmentTag";
    public static final int LOG_LEVEL_DEBUG = 3;
    public static final int LOG_LEVEL_ERROR = 6;
    public static final int LOG_LEVEL_INFO = 4;
    public static final int LOG_LEVEL_NONE = Integer.MAX_VALUE;
    public static final int LOG_LEVEL_VERBOSE = 2;
    public static final int LOG_LEVEL_WARNING = 5;
    static final int RESULT_CHECKOUT_CANCEL = -8576;
    static final int RESULT_ERROR = -8575;
    private static int checkoutRequest = 8076;
    private static int prequalRequest = 8078;
    private static String receiveReasonCodes = "false";
    private static int vcnCheckoutRequest = 8077;

    /* renamed from: com.affirm.android.Affirm$9 */
    public static /* synthetic */ class C85449 {
        static final /* synthetic */ int[] $SwitchMap$com$affirm$android$Affirm$Environment;

        static {
            int[] iArr = new int[Environment.values().length];
            $SwitchMap$com$affirm$android$Affirm$Environment = iArr;
            try {
                iArr[Environment.SANDBOX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public interface CheckoutCallbacks {
        void onAffirmCheckoutCancelled();

        void onAffirmCheckoutError(String str);

        void onAffirmCheckoutSuccess(@NonNull String str);
    }

    public enum Environment {
        SANDBOX,
        PRODUCTION;

        public String checkoutUrl() {
            return C85449.$SwitchMap$com$affirm$android$Affirm$Environment[ordinal()] != 1 ? "api.global.affirm.com" : "api.global-sandbox.affirm.com";
        }

        public String invalidCheckoutRedirectUrl() {
            return C85449.$SwitchMap$com$affirm$android$Affirm$Environment[ordinal()] != 1 ? "api.affirm.com/u/" : "sandbox.affirm.com/u/";
        }

        public String jsUrl() {
            return C85449.$SwitchMap$com$affirm$android$Affirm$Environment[ordinal()] != 1 ? "cdn1.affirm.com" : "cdn1-sandbox.affirm.com";
        }

        public String promoUrl(String str) {
            str.getClass();
            return !str.equals("CAN") ? !str.equals("GBR") ? C85449.$SwitchMap$com$affirm$android$Affirm$Environment[ordinal()] != 1 ? "www.affirm.com" : "sandbox.affirm.com" : C85449.$SwitchMap$com$affirm$android$Affirm$Environment[ordinal()] != 1 ? "api.uk.affirm.com" : "sandbox.uk.affirm.com" : C85449.$SwitchMap$com$affirm$android$Affirm$Environment[ordinal()] != 1 ? "www.affirm.ca" : "sandbox.affirm.ca";
        }

        public String trackerUrl(String str) {
            str.getClass();
            return !str.equals("CAN") ? !str.equals("GBR") ? "tracker.affirm.com" : "tracker.uk.affirm.com" : "tracker.affirm.ca";
        }
    }

    public interface PrequalCallbacks {
        void onAffirmPrequalError(String str);
    }

    public static final class PromoRequestData {

        @NonNull
        private AffirmColor affirmColor;

        @NonNull
        private AffirmLogoType affirmLogoType;
        private BigDecimal amount;
        private List<Item> items;
        private PromoPageType pageType;
        private String promoId;
        private boolean showCta;

        public static final class Builder {
            private AffirmColor affirmColor;
            private AffirmLogoType affirmLogoType;
            private BigDecimal amount;
            private List<Item> items;
            private PromoPageType pageType;
            private String promoId;
            private boolean showCta;

            public Builder(BigDecimal bigDecimal, boolean z14) {
                this.amount = bigDecimal;
                this.showCta = z14;
            }

            public PromoRequestData build() {
                if (this.affirmLogoType == null) {
                    this.affirmLogoType = AffirmLogoType.AFFIRM_DISPLAY_TYPE_LOGO;
                }
                if (this.affirmColor == null) {
                    this.affirmColor = AffirmColor.AFFIRM_COLOR_TYPE_BLUE;
                }
                return new PromoRequestData(this.promoId, this.pageType, this.amount, this.showCta, this.affirmColor, this.affirmLogoType, this.items);
            }

            public Builder setAffirmColor(@NonNull AffirmColor affirmColor) {
                this.affirmColor = affirmColor;
                return this;
            }

            public Builder setAffirmLogoType(@NonNull AffirmLogoType affirmLogoType) {
                this.affirmLogoType = affirmLogoType;
                return this;
            }

            public Builder setItems(List<Item> list) {
                this.items = list;
                return this;
            }

            public Builder setPageType(PromoPageType promoPageType) {
                this.pageType = promoPageType;
                return this;
            }

            public Builder setPromoId(String str) {
                this.promoId = str;
                return this;
            }
        }

        @NonNull
        public AffirmColor getAffirmColor() {
            return this.affirmColor;
        }

        @NonNull
        public AffirmLogoType getAffirmLogoType() {
            return this.affirmLogoType;
        }

        public BigDecimal getAmount() {
            return this.amount;
        }

        public List<Item> getItems() {
            return this.items;
        }

        public PromoPageType getPageType() {
            return this.pageType;
        }

        public String getPromoId() {
            return this.promoId;
        }

        public boolean showCta() {
            return this.showCta;
        }

        private PromoRequestData(String str, PromoPageType promoPageType, BigDecimal bigDecimal, boolean z14, @NonNull AffirmColor affirmColor, @NonNull AffirmLogoType affirmLogoType, List<Item> list) {
            this.promoId = str;
            this.pageType = promoPageType;
            this.amount = bigDecimal;
            this.showCta = z14;
            this.affirmColor = affirmColor;
            this.affirmLogoType = affirmLogoType;
            this.items = list;
        }
    }

    public interface VcnCheckoutCallbacks {
        void onAffirmVcnCheckoutCancelled();

        void onAffirmVcnCheckoutCancelledReason(@NonNull VcnReason vcnReason);

        void onAffirmVcnCheckoutError(String str);

        void onAffirmVcnCheckoutSuccess(@NonNull CardDetails cardDetails);
    }

    private Affirm() {
    }

    /* renamed from: a */
    public static /* synthetic */ void m34685a(AffirmPromotionButton affirmPromotionButton, PromoPageType promoPageType, Fragment fragment, int i14, BigDecimal bigDecimal, String str, View view) {
        if (affirmPromotionButton.isEmpty()) {
            return;
        }
        boolean zBooleanValue = ((Boolean) view.getTag()).booleanValue();
        String type = promoPageType != null ? promoPageType.getType() : null;
        if (zBooleanValue) {
            PrequalFragment.newInstance(fragment, i14, bigDecimal, str, type);
        } else {
            ModalFragment.newInstance(fragment, i14, bigDecimal, ModalFragment.ModalType.PRODUCT, (String) null, type, str);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m34686b(AffirmPromotionButton affirmPromotionButton, PromoPageType promoPageType, AppCompatActivity appCompatActivity, int i14, BigDecimal bigDecimal, String str, View view) {
        if (affirmPromotionButton.isEmpty()) {
            return;
        }
        boolean zBooleanValue = ((Boolean) view.getTag()).booleanValue();
        String type = promoPageType != null ? promoPageType.getType() : null;
        if (zBooleanValue) {
            PrequalFragment.newInstance(appCompatActivity, i14, bigDecimal, str, type);
        } else {
            ModalFragment.newInstance(appCompatActivity, i14, bigDecimal, ModalFragment.ModalType.PRODUCT, (String) null, type, str);
        }
    }

    private static PromoRequest buildPromoRequest(@NonNull PromoRequestData promoRequestData, SpannablePromoCallback spannablePromoCallback, Boolean bool) {
        return new PromoRequest(promoRequestData.getPromoId(), promoRequestData.getPageType(), promoRequestData.getAmount(), promoRequestData.showCta(), promoRequestData.getAffirmColor(), promoRequestData.getAffirmLogoType(), bool.booleanValue(), promoRequestData.getItems(), spannablePromoCallback);
    }

    /* renamed from: c */
    public static /* synthetic */ void m34687c(AffirmPromotionButton affirmPromotionButton, PromoPageType promoPageType, BigDecimal bigDecimal, String str, View view) {
        Activity activityFromView = AffirmUtils.getActivityFromView(view);
        if (activityFromView == null || affirmPromotionButton.isEmpty()) {
            return;
        }
        boolean zBooleanValue = ((Boolean) view.getTag()).booleanValue();
        String type = promoPageType != null ? promoPageType.getType() : null;
        if (zBooleanValue) {
            PrequalActivity.startActivity(activityFromView, prequalRequest, bigDecimal, str, type);
        } else {
            ModalActivity.startActivity(activityFromView, prequalRequest, bigDecimal, ModalFragment.ModalType.PRODUCT, (String) null, type, str);
        }
    }

    public static void configureWithAmount(@NonNull AffirmPromotionButton affirmPromotionButton, BigDecimal bigDecimal, boolean z14) {
        configureWithAmount(affirmPromotionButton, (String) null, (PromoPageType) null, bigDecimal, z14);
    }

    public static boolean existCachedCard() {
        return AffirmPlugins.get().getCachedCardDetails() != null;
    }

    public static AffirmRequest fetchHtmlPromotion(@NonNull PromoRequestData promoRequestData, @NonNull final HtmlPromotionCallbackV2 htmlPromotionCallbackV2) {
        return buildPromoRequest(promoRequestData, new SpannablePromoCallback() { // from class: com.affirm.android.Affirm.7
            @Override // com.affirm.android.SpannablePromoCallback
            public void onFailure(@NonNull AffirmException affirmException) {
                htmlPromotionCallbackV2.onFailure(affirmException);
            }

            @Override // com.affirm.android.SpannablePromoCallback
            public void onPromoWritten(@NonNull String str, @NonNull String str2, boolean z14) {
                htmlPromotionCallbackV2.onSuccess(new HtmlPromotion(str, str2, z14));
            }
        }, Boolean.TRUE);
    }

    public static AffirmRequest fetchPromotion(@NonNull final PromoRequestData promoRequestData, final float f14, @NonNull final Context context, @NonNull final PromotionCallbackV2 promotionCallbackV2) {
        return buildPromoRequest(promoRequestData, new SpannablePromoCallback() { // from class: com.affirm.android.Affirm.5
            @Override // com.affirm.android.SpannablePromoCallback
            public void onFailure(@NonNull AffirmException affirmException) {
                promotionCallbackV2.onFailure(affirmException);
            }

            @Override // com.affirm.android.SpannablePromoCallback
            public void onPromoWritten(@NonNull String str, @NonNull String str2, boolean z14) {
                promotionCallbackV2.onSuccess(new Promotion(AffirmUtils.createSpannableForText(str, f14, promoRequestData.getAffirmLogoType(), promoRequestData.getAffirmColor(), context), str2, z14));
            }
        }, Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static LifeListenerFragment getLifeListenerFragment(Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        LifeListenerFragment lifeListenerFragment = (LifeListenerFragment) fragmentManager.findFragmentByTag(LIFE_FRAGMENT_TAG);
        if (lifeListenerFragment != null) {
            return lifeListenerFragment;
        }
        LifeListenerFragment lifeListenerFragment2 = new LifeListenerFragment();
        fragmentManager.beginTransaction().add(lifeListenerFragment2, LIFE_FRAGMENT_TAG).commitAllowingStateLoss();
        fragmentManager.executePendingTransactions();
        return lifeListenerFragment2;
    }

    public static int getLogLevel() {
        return AffirmLog.getLogLevel();
    }

    public static boolean handleCheckoutData(@NonNull CheckoutCallbacks checkoutCallbacks, int i14, int i15, Intent intent) {
        AffirmUtils.requireNonNull(checkoutCallbacks, "CheckoutCallbacks cannot be null");
        if (i14 != checkoutRequest) {
            return false;
        }
        if (i15 == RESULT_ERROR) {
            AffirmUtils.requireNonNull(intent);
            checkoutCallbacks.onAffirmCheckoutError(intent.getStringExtra("checkout_error"));
            return true;
        }
        if (i15 == -1) {
            AffirmUtils.requireNonNull(intent);
            checkoutCallbacks.onAffirmCheckoutSuccess(intent.getStringExtra("checkout_token"));
            return true;
        }
        if (i15 != 0) {
            return true;
        }
        checkoutCallbacks.onAffirmCheckoutCancelled();
        return true;
    }

    public static boolean handlePrequalData(@NonNull PrequalCallbacks prequalCallbacks, int i14, int i15, Intent intent) {
        AffirmUtils.requireNonNull(prequalCallbacks, "PrequalCallbacks cannot be null");
        if (i14 != prequalRequest) {
            return false;
        }
        if (i15 != RESULT_ERROR) {
            return true;
        }
        AffirmUtils.requireNonNull(intent);
        prequalCallbacks.onAffirmPrequalError(intent.getStringExtra("checkout_error"));
        return true;
    }

    public static boolean handleVcnCheckoutData(@NonNull VcnCheckoutCallbacks vcnCheckoutCallbacks, int i14, int i15, Intent intent) {
        AffirmUtils.requireNonNull(vcnCheckoutCallbacks, "VcnCheckoutCallbacks cannot be null");
        if (i14 != vcnCheckoutRequest) {
            return false;
        }
        if (i15 == RESULT_CHECKOUT_CANCEL) {
            vcnCheckoutCallbacks.onAffirmVcnCheckoutCancelledReason(VcnReason.builder().setReason("Checkout canceled").build());
            return true;
        }
        if (i15 == RESULT_ERROR) {
            AffirmUtils.requireNonNull(intent);
            vcnCheckoutCallbacks.onAffirmVcnCheckoutError(intent.getStringExtra("checkout_error"));
            return true;
        }
        if (i15 == -1) {
            AffirmUtils.requireNonNull(intent);
            vcnCheckoutCallbacks.onAffirmVcnCheckoutSuccess((CardDetails) intent.getParcelableExtra("credit_details"));
            return true;
        }
        if (i15 != 0) {
            return true;
        }
        if (receiveReasonCodes.equals(DEFAULT_RECEIVE_REASON_CODES)) {
            vcnCheckoutCallbacks.onAffirmVcnCheckoutCancelled();
            return true;
        }
        if (intent == null) {
            intent = new Intent();
            intent.putExtra("vcn_reason", VcnReason.builder().setReason("canceled").build());
        }
        vcnCheckoutCallbacks.onAffirmVcnCheckoutCancelledReason((VcnReason) intent.getParcelableExtra("vcn_reason"));
        return true;
    }

    public static void initialize(@NonNull Configuration configuration) {
        AffirmUtils.requireNonNull(configuration, "configuration cannot be null");
        if (isInitialized()) {
            AffirmLog.m34698w("Affirm is already initialized");
        } else {
            AffirmPlugins.initialize(configuration);
        }
    }

    private static boolean isInitialized() {
        return AffirmPlugins.get() != null;
    }

    public static void onPromotionClick(@NonNull Activity activity, @NonNull PromoRequestData promoRequestData, boolean z14) {
        PromoPageType pageType = promoRequestData.getPageType();
        String type = pageType != null ? pageType.getType() : null;
        if (z14) {
            PrequalActivity.startActivity(activity, prequalRequest, promoRequestData.getAmount(), promoRequestData.getPromoId(), type);
        } else {
            ModalActivity.startActivity(activity, prequalRequest, promoRequestData.getAmount(), ModalFragment.ModalType.PRODUCT, (String) null, type, promoRequestData.getPromoId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setCheckoutRequest(int i14) {
        if (i14 == 0) {
            i14 = DEFAULT_CHECKOUT_REQUEST;
        }
        checkoutRequest = i14;
    }

    public static void setCountryCode(@NonNull String str) {
        if (!isInitialized()) {
            AffirmLog.m34698w("Affirm has not been initialized");
        } else if (str.isEmpty()) {
            AffirmLog.m34698w("Country code is empty. Please provide a valid country code.");
        } else {
            AffirmPlugins.get().setConfiguration(new Configuration.Builder(AffirmPlugins.get().getConfiguration()).setCountryCode(str).build());
        }
    }

    public static void setLocale(@NonNull String str) {
        if (!isInitialized()) {
            AffirmLog.m34698w("Affirm has not been initialized");
        } else if (str.isEmpty()) {
            AffirmLog.m34698w("Locale is empty. Please provide a valid locale string.");
        } else {
            AffirmPlugins.get().setConfiguration(new Configuration.Builder(AffirmPlugins.get().getConfiguration()).setLocale(str).build());
        }
    }

    public static void setMerchantName(String str) {
        if (isInitialized()) {
            AffirmPlugins.get().setConfiguration(new Configuration.Builder(AffirmPlugins.get().getConfiguration()).setMerchantName(str).build());
        } else {
            AffirmLog.m34698w("Affirm has not been initialized");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setPrequalRequest(int i14) {
        if (i14 == 0) {
            i14 = DEFAULT_PREQUAL_REQUEST;
        }
        prequalRequest = i14;
    }

    public static void setPublicKey(@NonNull String str) {
        if (isInitialized()) {
            AffirmPlugins.get().setConfiguration(new Configuration.Builder(AffirmPlugins.get().getConfiguration()).setPublicKey(str).build());
        } else {
            AffirmLog.m34698w("Affirm has not been initialized");
        }
    }

    public static void setPublicKeyAndMerchantName(@NonNull String str, String str2) {
        if (isInitialized()) {
            AffirmPlugins.get().setConfiguration(new Configuration.Builder(AffirmPlugins.get().getConfiguration()).setPublicKey(str).setMerchantName(str2).build());
        } else {
            AffirmLog.m34698w("Affirm has not been initialized");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setReceiveReasonCodes(String str) {
        if (str == null) {
            str = DEFAULT_RECEIVE_REASON_CODES;
        }
        receiveReasonCodes = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setVcnCheckoutRequest(int i14) {
        if (i14 == 0) {
            i14 = DEFAULT_VCN_CHECKOUT_REQUEST;
        }
        vcnCheckoutRequest = i14;
    }

    public static void showProductModal(@NonNull Activity activity, BigDecimal bigDecimal, String str) {
        showProductModal(activity, bigDecimal, str, (PromoPageType) null, (String) null);
    }

    public static void showSiteModal(@NonNull Activity activity, String str) {
        showSiteModal(activity, str, (PromoPageType) null, (String) null);
    }

    public static void startCheckout(@NonNull Activity activity, @NonNull Checkout checkout, boolean z14) {
        startCheckout(activity, checkout, (String) null, z14);
    }

    public static void startLoanAmount(@NonNull Activity activity, @NonNull Checkout checkout, String str, int i14) {
        LoanAmountActivity.startActivity(activity, vcnCheckoutRequest, checkout, str, i14);
    }

    public static void startNewVcnCheckoutFlow(@NonNull Activity activity, @NonNull Checkout checkout) {
        startNewVcnCheckoutFlow(activity, checkout, (String) null);
    }

    public static void startVcnCheckout(@NonNull Activity activity, @NonNull Checkout checkout, String str, Money money, boolean z14, int i14) {
        VcnCheckoutActivity.startActivity(activity, vcnCheckoutRequest, checkout, str, money, i14, z14);
    }

    public static void startVcnDisplay(@NonNull Activity activity, @NonNull Checkout checkout) {
        startVcnDisplay(activity, checkout, (String) null);
    }

    public static void trackOrderConfirmed(@NonNull Activity activity, @NonNull AffirmTrack affirmTrack) {
        final ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView().findViewById(android.R.id.content);
        viewGroup.addView(new AffirmTrackView(activity, affirmTrack, new AffirmTrackView.AffirmTrackCallback() { // from class: com.affirm.android.Affirm.1
            @Override // com.affirm.android.AffirmTrackView.AffirmTrackCallback
            public void onFailed(AffirmTrackView affirmTrackView, String str) {
                AffirmLog.m34692e("Track Failed: " + str);
                viewGroup.removeView(affirmTrackView);
            }

            @Override // com.affirm.android.AffirmTrackView.AffirmTrackCallback
            public void onSuccess(AffirmTrackView affirmTrackView) {
                AffirmLog.m34690d("Track successfully");
                viewGroup.removeView(affirmTrackView);
            }
        }));
    }

    public static void configureWithAmount(@NonNull AffirmPromotionButton affirmPromotionButton, BigDecimal bigDecimal, boolean z14, List<Item> list) {
        configureWithAmount(affirmPromotionButton, null, null, bigDecimal, z14, list);
    }

    public static void showProductModal(@NonNull Fragment fragment, BigDecimal bigDecimal, String str) {
        showProductModal(fragment, bigDecimal, str, (PromoPageType) null, (String) null);
    }

    public static void showSiteModal(@NonNull Fragment fragment, String str) {
        showSiteModal(fragment, str, (PromoPageType) null, (String) null);
    }

    public static void startCheckout(@NonNull Fragment fragment, @NonNull Checkout checkout, boolean z14) {
        startCheckout(fragment, checkout, (String) null, z14);
    }

    public static void startLoanAmount(@NonNull Fragment fragment, @NonNull Checkout checkout, String str, int i14) {
        LoanAmountActivity.startActivity(fragment, vcnCheckoutRequest, checkout, str, i14);
    }

    public static void startNewVcnCheckoutFlow(@NonNull Activity activity, @NonNull Checkout checkout, String str) {
        startNewVcnCheckoutFlow(activity, checkout, str, -1);
    }

    public static void startVcnDisplay(@NonNull Activity activity, @NonNull Checkout checkout, String str) {
        if (AffirmPlugins.get().getCachedCardDetails() == null) {
            throw new IllegalStateException("No cached checkout or checkout have expired");
        }
        VcnDisplayActivity.startActivity(activity, vcnCheckoutRequest, checkout, str);
    }

    public static void configureWithAmount(@NonNull AffirmPromotionButton affirmPromotionButton, String str, BigDecimal bigDecimal, boolean z14) {
        configureWithAmount(affirmPromotionButton, str, (PromoPageType) null, bigDecimal, z14);
    }

    @Deprecated
    public static AffirmRequest fetchHtmlPromotion(@NonNull PromoRequestData promoRequestData, @NonNull final HtmlPromotionCallback htmlPromotionCallback) {
        return buildPromoRequest(promoRequestData, new SpannablePromoCallback() { // from class: com.affirm.android.Affirm.8
            @Override // com.affirm.android.SpannablePromoCallback
            public void onFailure(@NonNull AffirmException affirmException) {
                htmlPromotionCallback.onFailure(affirmException);
            }

            @Override // com.affirm.android.SpannablePromoCallback
            public void onPromoWritten(@NonNull String str, @NonNull String str2, boolean z14) {
                htmlPromotionCallback.onSuccess(str, z14);
            }
        }, Boolean.TRUE);
    }

    @Deprecated
    public static AffirmRequest fetchPromotion(@NonNull final PromoRequestData promoRequestData, final float f14, @NonNull final Context context, @NonNull final PromotionCallback promotionCallback) {
        return buildPromoRequest(promoRequestData, new SpannablePromoCallback() { // from class: com.affirm.android.Affirm.6
            @Override // com.affirm.android.SpannablePromoCallback
            public void onFailure(@NonNull AffirmException affirmException) {
                promotionCallback.onFailure(affirmException);
            }

            @Override // com.affirm.android.SpannablePromoCallback
            public void onPromoWritten(@NonNull String str, @NonNull String str2, boolean z14) {
                promotionCallback.onSuccess(AffirmUtils.createSpannableForText(str, f14, promoRequestData.getAffirmLogoType(), promoRequestData.getAffirmColor(), context), z14);
            }
        }, Boolean.FALSE);
    }

    public static void showProductModal(@NonNull Activity activity, BigDecimal bigDecimal, String str, PromoPageType promoPageType, String str2) {
        AffirmUtils.requireNonNull(activity);
        ModalActivity.startActivity(activity, 0, bigDecimal, ModalFragment.ModalType.PRODUCT, str, promoPageType != null ? promoPageType.getType() : null, str2);
    }

    public static void showSiteModal(@NonNull Activity activity, String str, PromoPageType promoPageType, String str2) {
        AffirmUtils.requireNonNull(activity);
        ModalActivity.startActivity(activity, 0, BigDecimal.valueOf(MapConstants.DEFAULT_COORDINATE), ModalFragment.ModalType.SITE, str, promoPageType != null ? promoPageType.getType() : null, str2);
    }

    public static void startCheckout(@NonNull Activity activity, @NonNull Checkout checkout, int i14, boolean z14) {
        startCheckout(activity, checkout, (String) null, i14, z14);
    }

    public static void startNewVcnCheckoutFlow(@NonNull Fragment fragment, @NonNull Checkout checkout, String str) {
        startNewVcnCheckoutFlow(fragment, checkout, str, -1);
    }

    public static void configureWithAmount(@NonNull AffirmPromotionButton affirmPromotionButton, String str, BigDecimal bigDecimal, boolean z14, List<Item> list) {
        configureWithAmount(affirmPromotionButton, str, null, bigDecimal, z14, list);
    }

    public static void startCheckout(@NonNull Fragment fragment, @NonNull Checkout checkout, int i14, boolean z14) {
        startCheckout(fragment, checkout, (String) null, i14, z14);
    }

    public static void startNewVcnCheckoutFlow(@NonNull Activity activity, @NonNull Checkout checkout, String str, int i14) {
        AffirmUtils.requireNonNull(activity);
        AffirmUtils.requireNonNull(checkout);
        startLoanAmount(activity, checkout, str, i14);
    }

    public static void trackOrderConfirmed(@NonNull Fragment fragment, @NonNull AffirmTrack affirmTrack) {
        trackOrderConfirmed(fragment.requireActivity(), affirmTrack);
    }

    public static void configureWithAmount(@NonNull AffirmPromotionButton affirmPromotionButton, PromoPageType promoPageType, BigDecimal bigDecimal, boolean z14) {
        configureWithAmount(affirmPromotionButton, (String) null, promoPageType, bigDecimal, z14);
    }

    public static void startCheckout(@NonNull Activity activity, @NonNull Checkout checkout, String str, boolean z14) {
        startCheckout(activity, checkout, str, -1, z14);
    }

    public static void startVcnDisplay(@NonNull Fragment fragment, @NonNull Checkout checkout, String str) {
        if (AffirmPlugins.get().getCachedCardDetails() != null) {
            VcnDisplayActivity.startActivity(fragment, vcnCheckoutRequest, checkout, str);
            return;
        }
        throw new IllegalStateException("No cached checkout or checkout have expired");
    }

    public static void configureWithAmount(@NonNull AffirmPromotionButton affirmPromotionButton, PromoPageType promoPageType, BigDecimal bigDecimal, boolean z14, List<Item> list) {
        configureWithAmount(affirmPromotionButton, null, promoPageType, bigDecimal, z14, list);
    }

    public static void startCheckout(@NonNull Fragment fragment, @NonNull Checkout checkout, String str, boolean z14) {
        startCheckout(fragment, checkout, str, -1, z14);
    }

    public static void configureWithAmount(@NonNull AffirmPromotionButton affirmPromotionButton, String str, PromoPageType promoPageType, BigDecimal bigDecimal, boolean z14) {
        configureWithAmount(affirmPromotionButton, str, promoPageType, bigDecimal, z14, null);
    }

    public static void showProductModal(@NonNull Fragment fragment, BigDecimal bigDecimal, String str, PromoPageType promoPageType, String str2) {
        AffirmUtils.requireNonNull(fragment, "fragment cannot be null");
        ModalActivity.startActivity(fragment, 0, bigDecimal, ModalFragment.ModalType.PRODUCT, str, promoPageType != null ? promoPageType.getType() : null, str2);
    }

    public static void showSiteModal(@NonNull Fragment fragment, String str, PromoPageType promoPageType, String str2) {
        AffirmUtils.requireNonNull(fragment, "fragment cannot be null");
        ModalActivity.startActivity(fragment, 0, BigDecimal.valueOf(MapConstants.DEFAULT_COORDINATE), ModalFragment.ModalType.SITE, str, promoPageType != null ? promoPageType.getType() : null, str2);
    }

    public static void startCheckout(@NonNull Activity activity, @NonNull Checkout checkout, String str, int i14, boolean z14) {
        AffirmUtils.requireNonNull(activity, "activity cannot be null");
        AffirmUtils.requireNonNull(checkout, "checkout cannot be null");
        C19435m c19435mCreateTrackingCheckout = AffirmTracker.createTrackingCheckout(checkout, str, i14, z14);
        if (z14) {
            AffirmTracker.track(AffirmTracker.TrackingEvent.VCN_CHECKOUT_CREATION_CLICK, AffirmTracker.TrackingLevel.INFO, c19435mCreateTrackingCheckout);
            startVcnCheckout(activity, checkout, str, null, false, i14);
        } else {
            AffirmTracker.track(AffirmTracker.TrackingEvent.CHECKOUT_WEBVIEW_CLICK, AffirmTracker.TrackingLevel.INFO, c19435mCreateTrackingCheckout);
            CheckoutActivity.startActivity(activity, checkoutRequest, checkout, str, i14);
        }
    }

    public static void startNewVcnCheckoutFlow(@NonNull Fragment fragment, @NonNull Checkout checkout, String str, int i14) {
        AffirmUtils.requireNonNull(fragment);
        AffirmUtils.requireNonNull(checkout);
        startLoanAmount(fragment, checkout, str, i14);
    }

    public static final class Configuration {
        final String cardTip;
        final String countryCode;
        final Environment environment;
        final String locale;
        final String merchantName;
        final String publicKey;

        public Configuration(Builder builder) {
            this.publicKey = builder.publicKey;
            this.merchantName = builder.merchantName;
            this.cardTip = builder.cardTip;
            this.locale = builder.locale;
            this.countryCode = builder.countryCode;
            if (builder.environment != null) {
                this.environment = builder.environment;
            } else {
                this.environment = Environment.PRODUCTION;
            }
        }

        public static final class Builder {
            private String cardTip;
            private String countryCode;
            private Environment environment;
            private String locale;
            private String merchantName;
            private String publicKey;

            public Builder(@NonNull Configuration configuration) {
                this.locale = "en_US";
                this.countryCode = "USA";
                this.publicKey = configuration.publicKey;
                this.environment = configuration.environment;
                this.merchantName = configuration.merchantName;
                this.cardTip = configuration.cardTip;
                this.locale = configuration.locale;
                this.countryCode = configuration.countryCode;
            }

            public Configuration build() {
                AffirmUtils.requireNonNull(this.publicKey, "public key cannot be null");
                AffirmUtils.requireNonNull(this.environment, "environment cannot be null");
                return new Configuration(this);
            }

            public Builder setCardTip(String str) {
                this.cardTip = str;
                return this;
            }

            public Builder setCheckoutRequestCode(int i14) {
                Affirm.setCheckoutRequest(i14);
                return this;
            }

            public Builder setCountryCode(String str) {
                this.countryCode = str;
                return this;
            }

            public Builder setEnvironment(@NonNull Environment environment) {
                this.environment = environment;
                return this;
            }

            public Builder setLocale(String str) {
                this.locale = str;
                return this;
            }

            public Builder setLogLevel(int i14) {
                AffirmLog.setLogLevel(i14);
                return this;
            }

            public Builder setMerchantName(String str) {
                this.merchantName = str;
                return this;
            }

            public Builder setPrequalRequestCode(int i14) {
                Affirm.setPrequalRequest(i14);
                return this;
            }

            public Builder setPublicKey(@NonNull String str) {
                this.publicKey = str;
                return this;
            }

            public Builder setReceiveReasonCodes(String str) {
                Affirm.setReceiveReasonCodes(str);
                return this;
            }

            public Builder setVcnCheckoutRequestCode(int i14) {
                Affirm.setVcnCheckoutRequest(i14);
                return this;
            }

            public Builder(@NonNull String str) {
                this.locale = "en_US";
                this.countryCode = "USA";
                this.publicKey = str;
            }

            public Builder(@NonNull String str, Environment environment) {
                this.locale = "en_US";
                this.countryCode = "USA";
                this.publicKey = str;
                this.environment = environment;
            }
        }
    }

    public static void configureWithAmount(@NonNull final AffirmPromotionButton affirmPromotionButton, final String str, final PromoPageType promoPageType, final BigDecimal bigDecimal, boolean z14, List<Item> list) {
        AffirmUtils.requireNonNull(affirmPromotionButton, "AffirmPromotionButton cannot be null");
        configureWithAmount(affirmPromotionButton, str, promoPageType, bigDecimal, z14, list, new View.OnClickListener() { // from class: com.affirm.android.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Affirm.m34687c(affirmPromotionButton, promoPageType, bigDecimal, str, view);
            }
        });
    }

    public static void configureWithAmount(@NonNull final AppCompatActivity appCompatActivity, final int i14, @NonNull final AffirmPromotionButton affirmPromotionButton, final String str, final PromoPageType promoPageType, final BigDecimal bigDecimal, boolean z14, List<Item> list) {
        configureWithAmount(affirmPromotionButton, str, promoPageType, bigDecimal, z14, list, new View.OnClickListener() { // from class: com.affirm.android.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Affirm.m34686b(affirmPromotionButton, promoPageType, appCompatActivity, i14, bigDecimal, str, view);
            }
        });
    }

    public static void onPromotionClick(@NonNull Fragment fragment, @NonNull PromoRequestData promoRequestData, boolean z14) {
        PromoPageType pageType = promoRequestData.getPageType();
        String type = pageType != null ? pageType.getType() : null;
        if (z14) {
            PrequalActivity.startActivity(fragment, prequalRequest, promoRequestData.getAmount(), promoRequestData.getPromoId(), type);
        } else {
            ModalActivity.startActivity(fragment, prequalRequest, promoRequestData.getAmount(), ModalFragment.ModalType.PRODUCT, (String) null, type, promoRequestData.getPromoId());
        }
    }

    public static AffirmFragment showProductModal(@NonNull AppCompatActivity appCompatActivity, int i14, BigDecimal bigDecimal, String str, PromoPageType promoPageType, String str2) {
        return ModalFragment.newInstance(appCompatActivity, i14, bigDecimal, ModalFragment.ModalType.PRODUCT, str, promoPageType != null ? promoPageType.getType() : null, str2);
    }

    public static AffirmFragment showSiteModal(@NonNull AppCompatActivity appCompatActivity, int i14, PromoPageType promoPageType, String str) {
        return ModalFragment.newInstance(appCompatActivity, i14, BigDecimal.valueOf(MapConstants.DEFAULT_COORDINATE), ModalFragment.ModalType.SITE, str, promoPageType != null ? promoPageType.getType() : null, (String) null);
    }

    public static void configureWithAmount(@NonNull final Fragment fragment, final int i14, @NonNull final AffirmPromotionButton affirmPromotionButton, final String str, final PromoPageType promoPageType, final BigDecimal bigDecimal, boolean z14, List<Item> list) {
        configureWithAmount(affirmPromotionButton, str, promoPageType, bigDecimal, z14, list, new View.OnClickListener() { // from class: com.affirm.android.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Affirm.m34685a(affirmPromotionButton, promoPageType, fragment, i14, bigDecimal, str, view);
            }
        });
    }

    public static AffirmFragment showProductModal(@NonNull Fragment fragment, int i14, BigDecimal bigDecimal, String str, PromoPageType promoPageType, String str2) {
        return ModalFragment.newInstance(fragment, i14, bigDecimal, ModalFragment.ModalType.PRODUCT, str, promoPageType != null ? promoPageType.getType() : null, str2);
    }

    public static AffirmFragment showSiteModal(@NonNull Fragment fragment, int i14, PromoPageType promoPageType, String str) {
        return ModalFragment.newInstance(fragment, i14, BigDecimal.valueOf(MapConstants.DEFAULT_COORDINATE), ModalFragment.ModalType.SITE, str, promoPageType != null ? promoPageType.getType() : null, (String) null);
    }

    public static void startCheckout(@NonNull Fragment fragment, @NonNull Checkout checkout, String str, int i14, boolean z14) {
        AffirmUtils.requireNonNull(fragment, "fragment cannot be null");
        AffirmUtils.requireNonNull(checkout, "checkout cannot be null");
        C19435m c19435mCreateTrackingCheckout = AffirmTracker.createTrackingCheckout(checkout, str, i14, z14);
        if (z14) {
            AffirmTracker.track(AffirmTracker.TrackingEvent.VCN_CHECKOUT_CREATION_CLICK, AffirmTracker.TrackingLevel.INFO, c19435mCreateTrackingCheckout);
            VcnCheckoutActivity.startActivity(fragment, vcnCheckoutRequest, checkout, str, (Money) null, i14, false);
        } else {
            AffirmTracker.track(AffirmTracker.TrackingEvent.CHECKOUT_WEBVIEW_CLICK, AffirmTracker.TrackingLevel.INFO, c19435mCreateTrackingCheckout);
            CheckoutActivity.startActivity(fragment, checkoutRequest, checkout, str, i14);
        }
    }

    private static void configureWithAmount(@NonNull final AffirmPromotionButton affirmPromotionButton, String str, PromoPageType promoPageType, BigDecimal bigDecimal, boolean z14, List<Item> list, View.OnClickListener onClickListener) {
        AffirmUtils.requireNonNull(affirmPromotionButton, "AffirmPromotionButton cannot be null");
        final PromoRequest promoRequest = new PromoRequest(str, promoPageType, bigDecimal, z14, affirmPromotionButton.getAffirmColor(), affirmPromotionButton.getAffirmLogoType(), affirmPromotionButton.isHtmlStyle(), list, new SpannablePromoCallback() { // from class: com.affirm.android.Affirm.2
            @Override // com.affirm.android.SpannablePromoCallback
            public void onFailure(@NonNull AffirmException affirmException) {
                AffirmLog.m34692e(affirmException.toString());
                affirmPromotionButton.setVisibility(8);
            }

            @Override // com.affirm.android.SpannablePromoCallback
            public void onPromoWritten(@NonNull String str2, @NonNull String str3, boolean z15) {
                affirmPromotionButton.setTag(Boolean.valueOf(z15));
                affirmPromotionButton.setLabel(str2, str3);
            }
        });
        final LifecycleListener lifecycleListener = new LifecycleListener() { // from class: com.affirm.android.Affirm.3
            @Override // com.affirm.android.LifecycleListener
            public void onDestroy() {
                promoRequest.cancel();
            }

            @Override // com.affirm.android.LifecycleListener
            public void onStart() {
            }

            @Override // com.affirm.android.LifecycleListener
            public void onStop() {
            }
        };
        affirmPromotionButton.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.affirm.android.Affirm.4
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                Activity activityFromView = AffirmUtils.getActivityFromView(view);
                if (activityFromView == null || activityFromView.isFinishing() || activityFromView.isDestroyed()) {
                    return;
                }
                Affirm.getLifeListenerFragment(activityFromView).addLifeListener(lifecycleListener);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                affirmPromotionButton.removeOnAttachStateChangeListener(this);
                Activity activityFromView = AffirmUtils.getActivityFromView(view);
                if (activityFromView == null || activityFromView.isFinishing() || activityFromView.isDestroyed()) {
                    return;
                }
                Affirm.getLifeListenerFragment(activityFromView).removeLifeListener(lifecycleListener);
            }
        });
        promoRequest.create();
        affirmPromotionButton.setOnClickListener(onClickListener);
    }

    public static AffirmFragment startCheckout(@NonNull AppCompatActivity appCompatActivity, int i14, @NonNull Checkout checkout, String str, int i15, boolean z14) {
        if (z14) {
            return VcnCheckoutFragment.newInstance(appCompatActivity, i14, checkout, receiveReasonCodes, str, (Money) null, i15, false);
        }
        return CheckoutFragment.newInstance(appCompatActivity, i14, checkout, str, i15);
    }

    public static AffirmFragment startCheckout(@NonNull Fragment fragment, int i14, @NonNull Checkout checkout, String str, int i15, boolean z14) {
        if (z14) {
            return VcnCheckoutFragment.newInstance(fragment, i14, checkout, receiveReasonCodes, str, (Money) null, i15, false);
        }
        return CheckoutFragment.newInstance(fragment, i14, checkout, str, i15);
    }

    public static AffirmFragment startCheckout(@NonNull AppCompatActivity appCompatActivity, int i14, @NonNull Checkout checkout, String str, Money money, int i15, boolean z14, boolean z15) {
        if (z15) {
            return VcnCheckoutFragment.newInstance(appCompatActivity, i14, checkout, receiveReasonCodes, str, money, i15, z14);
        }
        return CheckoutFragment.newInstance(appCompatActivity, i14, checkout, str, i15);
    }

    public static AffirmFragment startCheckout(@NonNull Fragment fragment, int i14, @NonNull Checkout checkout, String str, Money money, int i15, boolean z14, boolean z15) {
        if (z15) {
            return VcnCheckoutFragment.newInstance(fragment, i14, checkout, receiveReasonCodes, str, money, i15, z14);
        }
        return CheckoutFragment.newInstance(fragment, i14, checkout, str, i15);
    }
}
