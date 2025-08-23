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
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import org.json.JSONObject;
import zq3.C88409a;
import zq3.C88410b;

/* renamed from: com.onetrust.otpublishers.headless.Internal.syncnotif.j */
/* loaded from: classes11.dex */
public class C19614j {

    /* renamed from: a */
    public boolean f64987a;

    /* renamed from: d */
    public static void m55513d(View view, Drawable drawable, String str, boolean z14) {
        if (drawable != null && !C19598b.m55455u(str)) {
            drawable.setTint(Color.parseColor(str));
        }
        view.setVisibility(z14 ? 0 : 8);
    }

    /* renamed from: e */
    public static void m55514e(Button button, C19648f c19648f, C19615k c19615k, View view, boolean z14) {
        if (!z14) {
            OTLogger.m55341a(3, "SyncNotification", "focus: " + z14);
            m55515f(button, c19615k.f64989b, 22, OTUXParamsKeys.OT_UX_TEXT_COLOR, OTUXParamsKeys.OT_UX_BORDER_COLOR);
            return;
        }
        OTLogger.m55341a(3, "SyncNotification", "focus: " + z14);
        button.getBackground().setTint(Color.parseColor(c19648f.f65306i));
        button.setTextColor(Color.parseColor(c19648f.f65307j));
    }

    /* renamed from: f */
    public static void m55515f(@NonNull Button button, JSONObject jSONObject, int i14, String str, String str2) {
        JSONObject jSONObjectM55426a = C19596a.m55426a(jSONObject, "button");
        if (C19596a.m55428d(jSONObjectM55426a) || !jSONObjectM55426a.optBoolean("show")) {
            return;
        }
        button.setVisibility(0);
        button.setText(jSONObjectM55426a.optString(TextNodeElement.JSON_PROPERTY_TEXT));
        button.setTextColor(Color.parseColor(jSONObjectM55426a.optString(str)));
        if (jSONObjectM55426a.optBoolean("showAsLink")) {
            button.setBackgroundColor(Color.parseColor("#00000000"));
            button.setPaintFlags(button.getPaintFlags() | 8);
            return;
        }
        String strOptString = jSONObjectM55426a.optString(str2);
        String strOptString2 = jSONObjectM55426a.optString(i14 == 22 ? "color" : "colorDark");
        String strOptString3 = jSONObjectM55426a.optString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
        Context context = button.getContext();
        if (C19598b.m55455u(strOptString2)) {
            OTLogger.m55341a(3, "UIUtils", "Button set background color called with empty buttonBackGroundColor.");
            return;
        }
        if (new C19598b().m55460E(context)) {
            button.setBackgroundColor(Color.parseColor(strOptString2));
            return;
        }
        if (C19598b.m55455u("2") && C19598b.m55455u(strOptString3)) {
            C19638j.m55598r(button, strOptString2, strOptString, C19617R.id.cookies_setting_button);
            return;
        }
        String str3 = C19598b.m55455u("2") ? "4" : "2";
        if (C19598b.m55455u(strOptString)) {
            strOptString = strOptString2;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(Integer.parseInt(str3), Color.parseColor(strOptString));
        gradientDrawable.setColor(Color.parseColor(strOptString2));
        if (!C19598b.m55455u(strOptString3)) {
            gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, Integer.parseInt(strOptString3), context.getResources().getDisplayMetrics()));
        }
        button.setBackground(gradientDrawable);
    }

    /* renamed from: g */
    public static void m55516g(ImageView imageView, C19648f c19648f, C19615k c19615k, View view, boolean z14) {
        if (!z14) {
            m55518j(c19615k, imageView);
        } else {
            imageView.getBackground().setTint(Color.parseColor(c19648f.f65306i));
            imageView.getDrawable().setTint(Color.parseColor(c19648f.f65307j));
        }
    }

    /* renamed from: h */
    public static void m55517h(@NonNull CardView cardView, @NonNull CardView cardView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Button button, @NonNull ImageView imageView, @NonNull ImageView imageView2, JSONObject jSONObject) {
        JSONObject jSONObjectM55426a = C19596a.m55426a(jSONObject, "title");
        if (jSONObjectM55426a != null) {
            textView.setText(jSONObjectM55426a.optString(TextNodeElement.JSON_PROPERTY_TEXT));
            String strOptString = jSONObjectM55426a.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            if (!C19598b.m55455u(strOptString)) {
                textView.setTextColor(Color.parseColor(strOptString));
            }
        }
        JSONObject jSONObjectM55426a2 = C19596a.m55426a(jSONObject, "description");
        if (jSONObjectM55426a2 != null) {
            textView2.setText(jSONObjectM55426a2.optString(TextNodeElement.JSON_PROPERTY_TEXT));
            String strOptString2 = jSONObjectM55426a2.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            if (!C19598b.m55455u(strOptString2)) {
                textView2.setTextColor(Color.parseColor(strOptString2));
            }
        }
        JSONObject jSONObjectM55426a3 = C19596a.m55426a(jSONObject, OTVendorListMode.GENERAL);
        if (!C19596a.m55428d(jSONObjectM55426a3)) {
            m55513d(imageView, imageView.getDrawable(), jSONObjectM55426a != null ? jSONObjectM55426a.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR) : null, jSONObjectM55426a3.optBoolean("showClose"));
            m55513d(imageView2, imageView2.getBackground(), jSONObjectM55426a3.optString("iconBackgroundColor"), jSONObjectM55426a3.optBoolean("showIcon"));
            String strOptString3 = jSONObjectM55426a3.optString("backgroundColor");
            String strOptString4 = jSONObjectM55426a3.optString(OTUXParamsKeys.OT_UX_BORDER_COLOR);
            if (!C19598b.m55455u(strOptString3)) {
                cardView2.setBackgroundColor(Color.parseColor(strOptString3));
            }
            if (!C19598b.m55455u(strOptString4)) {
                cardView.setBackgroundColor(Color.parseColor(strOptString4));
            }
        }
        m55515f(button, jSONObject, 22, OTUXParamsKeys.OT_UX_TEXT_COLOR, OTUXParamsKeys.OT_UX_BORDER_COLOR);
    }

    /* renamed from: j */
    public static void m55518j(C19615k c19615k, ImageView imageView) {
        JSONObject jSONObjectM55426a = C19596a.m55426a(c19615k.f64989b, "button");
        if (jSONObjectM55426a != null) {
            String strOptString = jSONObjectM55426a.optString("color");
            String strOptString2 = jSONObjectM55426a.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            imageView.getBackground().setTint(Color.parseColor(strOptString));
            imageView.getDrawable().setTint(Color.parseColor(strOptString2));
        }
    }

    /* renamed from: l */
    public static /* synthetic */ void m55519l(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, FragmentActivity fragmentActivity, OTConfiguration oTConfiguration, Snackbar snackbar, View view) {
        oTPublishersHeadlessSDK.showPreferenceCenterUI(fragmentActivity, oTConfiguration);
        snackbar.mo51518A();
    }

    /* renamed from: c */
    public Snackbar m55520c(@NonNull final FragmentActivity fragmentActivity, final OTConfiguration oTConfiguration, @NonNull final OTPublishersHeadlessSDK oTPublishersHeadlessSDK, final C19615k c19615k) {
        Snackbar snackbar;
        try {
            C88410b.m278130b().m278131c(fragmentActivity);
            C88409a c88409aM278123h = C88409a.m278123h();
            c88409aM278123h.m278125b(fragmentActivity);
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
            View viewInflate = fragmentActivity.getLayoutInflater().inflate(C19617R.layout.ot_tv_sync_notification, (ViewGroup) null);
            final ImageView imageView = (ImageView) viewInflate.findViewById(C19617R.id.ot_notif_progress_image);
            final TextView textView = (TextView) viewInflate.findViewById(C19617R.id.ot_notif_title);
            final TextView textView2 = (TextView) viewInflate.findViewById(C19617R.id.ot_notif_desc);
            final Button button = (Button) viewInflate.findViewById(C19617R.id.ot_notif_button);
            final ImageView imageView2 = (ImageView) viewInflate.findViewById(C19617R.id.ot_tv_notif_close);
            final CardView cardView = (CardView) viewInflate.findViewById(C19617R.id.ot_notif_secondary_layout);
            final CardView cardView2 = (CardView) viewInflate.findViewById(C19617R.id.ot_notif_main_layout);
            m55517h(cardView2, cardView, textView, textView2, button, imageView2, imageView, c19615k.f64988a);
            m55518j(c19615k, imageView2);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f64965d.m55521i(snackbarM51575o0, view);
                }
            });
            snackbar = null;
            try {
                button.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C19614j.m55519l(oTPublishersHeadlessSDK, fragmentActivity, oTConfiguration, snackbarM51575o0, view);
                    }
                });
                final C19648f c19648f = c88409aM278123h.f365930f.f65363i;
                button.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.g
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z14) {
                        C19614j.m55514e(button, c19648f, c19615k, view, z14);
                    }
                });
                imageView2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.h
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z14) {
                        C19614j.m55516g(imageView2, c19648f, c19615k, view, z14);
                    }
                });
                snackbarLayout.setPadding(6, 6, 6, 6);
                snackbarLayout.addView(viewInflate, 0);
                snackbarM51575o0.m51540W(c19615k.f64991d);
                viewInflate.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.Internal.syncnotif.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f64977d.m55522k(c19615k, snackbarM51575o0, cardView2, cardView, textView, textView2, button, imageView2, imageView);
                    }
                }, Constants.REVIEWS_SCREEN_LOADING_ANIMATION_DURATION);
                return snackbarM51575o0;
            } catch (Exception e14) {
                e = e14;
                OTLogger.m55341a(6, "SyncNotification", e.toString());
                return snackbar;
            }
        } catch (Exception e15) {
            e = e15;
            snackbar = null;
        }
    }

    /* renamed from: i */
    public final void m55521i(Snackbar snackbar, View view) {
        snackbar.mo51518A();
        if (this.f64987a) {
            return;
        }
        this.f64987a = true;
    }

    /* renamed from: k */
    public final void m55522k(C19615k c19615k, Snackbar snackbar, CardView cardView, CardView cardView2, TextView textView, TextView textView2, Button button, ImageView imageView, ImageView imageView2) {
        if (c19615k.f64992e < 12) {
            snackbar.mo51518A();
            return;
        }
        if (this.f64987a) {
            snackbar.mo51544a0();
        }
        m55517h(cardView, cardView2, textView, textView2, button, imageView, imageView2, c19615k.f64989b);
        imageView2.setImageResource(C19617R.drawable.ot_notif_tick);
        m55518j(c19615k, imageView);
    }
}
