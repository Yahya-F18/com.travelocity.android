package com.onetrust.otpublishers.headless.Internal.syncnotif;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.google.android.material.snackbar.Snackbar;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.syncnotif.d */
/* loaded from: classes11.dex */
public class C19608d {

    /* renamed from: a */
    public boolean f64964a;

    /* renamed from: d */
    public static void m55505d(View view, Drawable drawable, String str, boolean z14) {
        if (drawable != null && !C19598b.m55455u(str)) {
            drawable.setTint(Color.parseColor(str));
        }
        view.setVisibility(z14 ? 0 : 8);
    }

    /* renamed from: e */
    public static void m55506e(@NonNull CardView cardView, @NonNull CardView cardView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Button button, @NonNull ImageView imageView, @NonNull ImageView imageView2, JSONObject jSONObject, OTConfiguration oTConfiguration) {
        int iM55593b = C19638j.m55593b(textView.getContext(), oTConfiguration);
        String str = iM55593b == 22 ? OTUXParamsKeys.OT_UX_TEXT_COLOR : "textColorDark";
        JSONObject jSONObjectM55426a = C19596a.m55426a(jSONObject, "title");
        if (jSONObjectM55426a != null) {
            textView.setText(jSONObjectM55426a.optString(TextNodeElement.JSON_PROPERTY_TEXT));
            String strOptString = jSONObjectM55426a.optString(str);
            if (!C19598b.m55455u(strOptString)) {
                textView.setTextColor(Color.parseColor(strOptString));
            }
        }
        JSONObject jSONObjectM55426a2 = C19596a.m55426a(jSONObject, "description");
        if (jSONObjectM55426a2 != null) {
            textView2.setText(jSONObjectM55426a2.optString(TextNodeElement.JSON_PROPERTY_TEXT));
            String strOptString2 = jSONObjectM55426a2.optString(str);
            if (!C19598b.m55455u(strOptString2)) {
                textView2.setTextColor(Color.parseColor(strOptString2));
            }
        }
        JSONObject jSONObjectM55426a3 = C19596a.m55426a(jSONObject, OTVendorListMode.GENERAL);
        String str2 = iM55593b == 22 ? OTUXParamsKeys.OT_UX_BORDER_COLOR : "borderColorDark";
        if (!C19596a.m55428d(jSONObjectM55426a3)) {
            m55505d(imageView, imageView.getDrawable(), jSONObjectM55426a != null ? jSONObjectM55426a.optString(str) : null, jSONObjectM55426a3.optBoolean("showClose"));
            m55505d(imageView2, imageView2.getBackground(), jSONObjectM55426a3.optString(iM55593b == 22 ? "iconBackgroundColor" : "iconBackgroundColorDark"), jSONObjectM55426a3.optBoolean("showIcon"));
            String strOptString3 = jSONObjectM55426a3.optString(iM55593b == 22 ? "backgroundColor" : "backgroundColorDark");
            String strOptString4 = jSONObjectM55426a3.optString(str2);
            if (!C19598b.m55455u(strOptString3)) {
                cardView2.setBackgroundColor(Color.parseColor(strOptString3));
            }
            if (!C19598b.m55455u(strOptString4)) {
                cardView.setBackgroundColor(Color.parseColor(strOptString4));
            }
        }
        JSONObject jSONObjectM55426a4 = C19596a.m55426a(jSONObject, "button");
        if (C19596a.m55428d(jSONObjectM55426a4) || !jSONObjectM55426a4.optBoolean("show")) {
            return;
        }
        button.setVisibility(0);
        button.setText(jSONObjectM55426a4.optString(TextNodeElement.JSON_PROPERTY_TEXT));
        button.setTextColor(Color.parseColor(jSONObjectM55426a4.optString(str)));
        if (jSONObjectM55426a4.optBoolean("showAsLink")) {
            button.setBackgroundColor(Color.parseColor("#00000000"));
            button.setPaintFlags(button.getPaintFlags() | 8);
            return;
        }
        String strOptString5 = jSONObjectM55426a4.optString(str2);
        String strOptString6 = jSONObjectM55426a4.optString(iM55593b == 22 ? "color" : "colorDark");
        String strOptString7 = jSONObjectM55426a4.optString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
        Context context = button.getContext();
        if (C19598b.m55455u(strOptString6)) {
            OTLogger.m55341a(3, "UIUtils", "Button set background color called with empty buttonBackGroundColor.");
            return;
        }
        if (new C19598b().m55460E(context)) {
            button.setBackgroundColor(Color.parseColor(strOptString6));
            return;
        }
        if (C19598b.m55455u("2") && C19598b.m55455u(strOptString7)) {
            C19638j.m55598r(button, strOptString6, strOptString5, C19617R.id.cookies_setting_button);
            return;
        }
        String str3 = C19598b.m55455u("2") ? "4" : "2";
        if (C19598b.m55455u(strOptString5)) {
            strOptString5 = strOptString6;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(Integer.parseInt(str3), Color.parseColor(strOptString5));
        gradientDrawable.setColor(Color.parseColor(strOptString6));
        if (!C19598b.m55455u(strOptString7)) {
            gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, Integer.parseInt(strOptString7), context.getResources().getDisplayMetrics()));
        }
        button.setBackground(gradientDrawable);
    }

    /* renamed from: h */
    public static /* synthetic */ void m55507h(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, FragmentActivity fragmentActivity, OTConfiguration oTConfiguration, Snackbar snackbar, View view) {
        oTPublishersHeadlessSDK.showPreferenceCenterUI(fragmentActivity, oTConfiguration);
        snackbar.mo51518A();
    }

    /* renamed from: c */
    public Snackbar m55508c(@NonNull final FragmentActivity fragmentActivity, final OTConfiguration oTConfiguration, @NonNull final OTPublishersHeadlessSDK oTPublishersHeadlessSDK, final C19615k c19615k) {
        View viewFindViewById = fragmentActivity.findViewById(R.id.content);
        if (viewFindViewById == null) {
            OTLogger.m55341a(5, "SyncNotification", "could not find view from activity");
            if (oTConfiguration != null && oTConfiguration.getView() != null) {
                OTLogger.m55341a(4, "SyncNotification", "checking for view passed by app");
                viewFindViewById = oTConfiguration.getView();
            }
        }
        if (viewFindViewById == null) {
            OTLogger.m55341a(6, "SyncNotification", "expected valid view but found null, not showing sync notification");
            return null;
        }
        final Snackbar snackbarM51575o0 = Snackbar.m51575o0(viewFindViewById, "", 0);
        Snackbar.SnackbarLayout snackbarLayout = (Snackbar.SnackbarLayout) snackbarM51575o0.m51527J();
        snackbarLayout.setBackgroundColor(Color.parseColor("#00000000"));
        ((TextView) snackbarLayout.findViewById(C19617R.id.snackbar_text)).setVisibility(4);
        View viewInflate = fragmentActivity.getLayoutInflater().inflate(C19617R.layout.ot_sync_notification, (ViewGroup) null);
        final ImageView imageView = (ImageView) viewInflate.findViewById(C19617R.id.ot_notif_progress_image);
        final TextView textView = (TextView) viewInflate.findViewById(C19617R.id.ot_notif_title);
        final TextView textView2 = (TextView) viewInflate.findViewById(C19617R.id.ot_notif_desc);
        final Button button = (Button) viewInflate.findViewById(C19617R.id.ot_notif_button);
        final ImageView imageView2 = (ImageView) viewInflate.findViewById(C19617R.id.ot_notif_close);
        final CardView cardView = (CardView) viewInflate.findViewById(C19617R.id.ot_notif_secondary_layout);
        final CardView cardView2 = (CardView) viewInflate.findViewById(C19617R.id.ot_notif_main_layout);
        m55506e(cardView2, cardView, textView, textView2, button, imageView2, imageView, c19615k.f64988a, oTConfiguration);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f64947d.m55509f(snackbarM51575o0, view);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C19608d.m55507h(oTPublishersHeadlessSDK, fragmentActivity, oTConfiguration, snackbarM51575o0, view);
            }
        });
        snackbarLayout.setPadding(6, 6, 6, 6);
        snackbarLayout.addView(viewInflate, 0);
        snackbarM51575o0.m51540W(c19615k.f64991d);
        viewInflate.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f64953d.m55510g(c19615k, snackbarM51575o0, cardView2, cardView, textView, textView2, button, imageView2, imageView, oTConfiguration);
            }
        }, Constants.REVIEWS_SCREEN_LOADING_ANIMATION_DURATION);
        return snackbarM51575o0;
    }

    /* renamed from: f */
    public final void m55509f(Snackbar snackbar, View view) {
        snackbar.mo51518A();
        if (this.f64964a) {
            return;
        }
        this.f64964a = true;
    }

    /* renamed from: g */
    public final void m55510g(C19615k c19615k, Snackbar snackbar, CardView cardView, CardView cardView2, TextView textView, TextView textView2, Button button, ImageView imageView, ImageView imageView2, OTConfiguration oTConfiguration) {
        if (c19615k.f64992e < 12) {
            snackbar.mo51518A();
            return;
        }
        if (this.f64964a) {
            snackbar.mo51544a0();
        }
        m55506e(cardView, cardView2, textView, textView2, button, imageView, imageView2, c19615k.f64989b, oTConfiguration);
        imageView2.setImageResource(C19617R.drawable.ot_notif_tick);
    }
}
