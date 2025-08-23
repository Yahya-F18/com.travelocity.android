package com.affirm.android;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.affirm.android.AffirmClient;
import com.affirm.android.AffirmHttpRequest;
import com.affirm.android.exception.APIException;
import com.affirm.android.exception.AffirmException;
import com.affirm.android.model.Item;
import com.affirm.android.model.PromoPageType;
import com.affirm.android.model.PromoResponse;
import com.google.gson.C19435m;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes12.dex */
class PromoRequest implements AffirmRequest {

    @NonNull
    private final AffirmColor affirmColor;

    @NonNull
    private final AffirmLogoType affirmLogoType;

    @NonNull
    private final SpannablePromoCallback callback;
    private final BigDecimal dollarAmount;
    private final boolean isHtmlStyle;
    private final List<Item> items;
    private final OkHttpClient okHttpClient;
    private final PromoPageType pageType;
    private Call promoCall;
    private final String promoId;
    private final boolean showCta;

    public class AffirmPromoRequest implements AffirmClient.AffirmApiRequest {
        public AffirmPromoRequest() {
        }

        @Override // com.affirm.android.AffirmClient.AffirmApiRequest
        public C19435m body() {
            return null;
        }

        @Override // com.affirm.android.AffirmClient.AffirmApiRequest
        public Map<String, String> headers() {
            return null;
        }

        @Override // com.affirm.android.AffirmClient.AffirmApiRequest
        @NotNull
        public AffirmHttpRequest.Method method() {
            return AffirmHttpRequest.Method.GET;
        }

        @Override // com.affirm.android.AffirmClient.AffirmApiRequest
        @NotNull
        public String url() {
            int iDecimalDollarsToIntegerCents = AffirmUtils.decimalDollarsToIntegerCents(PromoRequest.this.dollarAmount);
            Uri.Builder builderBuildUpon = Uri.parse(String.format(AffirmHttpClient.getProtocol() + AffirmPlugins.get().promoUrl() + "/api/promos/v2/%s", AffirmPlugins.get().publicKey())).buildUpon();
            builderBuildUpon.appendQueryParameter("is_sdk", String.valueOf(true));
            builderBuildUpon.appendQueryParameter("field", "ala");
            builderBuildUpon.appendQueryParameter("amount", String.valueOf(iDecimalDollarsToIntegerCents));
            builderBuildUpon.appendQueryParameter("show_cta", String.valueOf(PromoRequest.this.showCta));
            if (PromoRequest.this.promoId != null) {
                builderBuildUpon.appendQueryParameter("promo_external_id", PromoRequest.this.promoId);
            }
            if (PromoRequest.this.pageType != null) {
                builderBuildUpon.appendQueryParameter("page_type", PromoRequest.this.pageType.getType());
            }
            builderBuildUpon.appendQueryParameter("logo_color", PromoRequest.this.affirmColor.getColor());
            builderBuildUpon.appendQueryParameter("logo_type", PromoRequest.this.affirmLogoType.getType());
            if (PromoRequest.this.items != null) {
                builderBuildUpon.appendQueryParameter("items", AffirmPlugins.get().gson().m53917x(PromoRequest.this.items));
            }
            builderBuildUpon.appendQueryParameter(C20314k.a.f69542n, AffirmPlugins.get().locale());
            return builderBuildUpon.build().toString();
        }
    }

    public PromoRequest(String str, PromoPageType promoPageType, BigDecimal bigDecimal, boolean z14, @NonNull AffirmColor affirmColor, @NonNull AffirmLogoType affirmLogoType, boolean z15, List<Item> list, @NonNull SpannablePromoCallback spannablePromoCallback) {
        this(null, str, promoPageType, bigDecimal, z14, affirmColor, affirmLogoType, z15, list, spannablePromoCallback);
    }

    private void handleErrorResponse(Exception exc) {
        this.callback.onFailure(new APIException(exc.getMessage(), exc));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSuccessResponse(PromoResponse promoResponse) {
        boolean z14 = !promoResponse.promo().promoConfig().promoStyle().equals("fast");
        String strAla = promoResponse.promo().ala();
        String strHtmlAla = promoResponse.promo().htmlAla();
        if (!this.isHtmlStyle) {
            strHtmlAla = strAla;
        }
        String strReplace = strAla.replace("{affirm_logo}", "affirm");
        if (TextUtils.isEmpty(strHtmlAla)) {
            handleErrorResponse(new Exception("Promo message is null or empty!"));
        } else {
            this.callback.onPromoWritten(strHtmlAla, strReplace, z14);
        }
    }

    @Override // com.affirm.android.AffirmRequest
    public void cancel() {
        Call call = this.promoCall;
        if (call != null) {
            call.cancel();
            this.promoCall = null;
        }
    }

    @Override // com.affirm.android.AffirmRequest
    public void create() {
        Call call = this.promoCall;
        if (call != null) {
            call.cancel();
        }
        this.promoCall = AffirmClient.send(this.okHttpClient, new AffirmPromoRequest(), new AffirmClient.AffirmListener<PromoResponse>() { // from class: com.affirm.android.PromoRequest.1
            @Override // com.affirm.android.AffirmClient.AffirmListener
            public void onFailure(AffirmException affirmException) {
                PromoRequest.this.callback.onFailure(affirmException);
            }

            @Override // com.affirm.android.AffirmClient.AffirmListener
            public void onSuccess(PromoResponse promoResponse) {
                PromoRequest.this.handleSuccessResponse(promoResponse);
            }
        });
    }

    public PromoRequest(OkHttpClient okHttpClient, String str, PromoPageType promoPageType, BigDecimal bigDecimal, boolean z14, @NonNull AffirmColor affirmColor, @NonNull AffirmLogoType affirmLogoType, boolean z15, List<Item> list, @NonNull SpannablePromoCallback spannablePromoCallback) {
        this.okHttpClient = okHttpClient;
        this.promoId = str;
        this.pageType = promoPageType;
        this.dollarAmount = bigDecimal;
        this.showCta = z14;
        this.affirmColor = affirmColor;
        this.affirmLogoType = affirmLogoType;
        this.isHtmlStyle = z15;
        this.items = list;
        this.callback = spannablePromoCallback;
    }
}
