package com.onetrust.otpublishers.headless.p157UI.Helper;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.util.DisplayMetrics;
import android.util.Size;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowMetrics;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import com.expedia.bookings.utils.Constants;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.DialogC18873a;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Event.C19541a;
import com.onetrust.otpublishers.headless.Internal.Event.C19542b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import java.util.Objects;
import java.util.regex.Pattern;
import org.joda.time.DateTimeConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xml.sax.XMLReader;
import p005a3.C0149a;
import p330j.C35847d;

/* renamed from: com.onetrust.otpublishers.headless.UI.Helper.j */
/* loaded from: classes11.dex */
public class C19638j {

    /* renamed from: com.onetrust.otpublishers.headless.UI.Helper.j$a */
    public static class a implements Html.TagHandler {

        /* renamed from: b */
        public String f65233b;

        /* renamed from: a */
        public boolean f65232a = true;

        /* renamed from: c */
        public int f65234c = 1;

        @Override // android.text.Html.TagHandler
        public void handleTag(boolean z14, @NonNull String str, @NonNull Editable editable, @NonNull XMLReader xMLReader) {
            if ("ul".equals(str)) {
                this.f65233b = "UL";
            } else if ("ol".equals(str)) {
                this.f65233b = "OL";
            }
            if ("li".equals(str)) {
                if ("UL".equals(this.f65233b)) {
                    if (this.f65232a) {
                        editable.append("\n\t•");
                        this.f65232a = false;
                        return;
                    }
                } else if (this.f65232a) {
                    editable.append("\n\t").append((CharSequence) String.valueOf(this.f65234c)).append(". ");
                    this.f65232a = false;
                    this.f65234c++;
                    return;
                }
                this.f65232a = true;
            }
        }
    }

    /* renamed from: A */
    public static boolean m55592A(JSONObject jSONObject, boolean z14) {
        if (jSONObject == null) {
            return false;
        }
        if (z14) {
            if (!jSONObject.has("BannerMPButtonColor")) {
                OTLogger.m55341a(6, "OneTrust", "Downloaded data does not contain the required fields to render the UI. \nPlease publish the application to a version that matches the SDK version from the admin UI.");
                return true;
            }
        } else if (!jSONObject.has("IsIabEnabled") || !jSONObject.has("PCGrpDescType") || !jSONObject.has("BConsentText")) {
            OTLogger.m55341a(6, "OneTrust", "Downloaded data does not contain the required fields to render the UI. \nPlease publish the application to a version that matches the SDK version from the admin UI.");
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public static int m55593b(@NonNull Context context, OTConfiguration oTConfiguration) {
        return (oTConfiguration == null || C19598b.m55455u(oTConfiguration.getDarkModeThemeValue())) ? 32 == (context.getResources().getConfiguration().uiMode & 48) ? 11 : 22 : C19573z.m55339y(oTConfiguration.getDarkModeThemeValue(), false) ? 11 : 22;
    }

    @NonNull
    /* renamed from: f */
    public static String m55594f(@NonNull String str) {
        int i14;
        if (C19598b.m55455u(str)) {
            return "";
        }
        if ("center".equalsIgnoreCase(str)) {
            i14 = 4;
        } else if ("left".equalsIgnoreCase(str)) {
            i14 = 2;
        } else {
            if (!"right".equalsIgnoreCase(str)) {
                return "";
            }
            i14 = 3;
        }
        return String.valueOf(i14);
    }

    @NonNull
    /* renamed from: i */
    public static String m55595i(@NonNull JSONObject jSONObject, @NonNull String str) {
        if (C19598b.m55455u(str) || !jSONObject.has(str)) {
            return "";
        }
        try {
            return jSONObject.getString(str);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "UIUtils", "Error on getting vendor count for category : " + e14.getMessage());
            return "";
        }
    }

    /* renamed from: k */
    public static void m55596k(@NonNull Context context, @NonNull Button button, C19648f c19648f, String str, String str2) {
        if (C19598b.m55455u(str)) {
            OTLogger.m55341a(3, "UIUtils", "Button set background color called with empty buttonBackGroundColor.");
            return;
        }
        if (new C19598b().m55460E(context)) {
            button.setBackgroundColor(Color.parseColor(str));
            return;
        }
        if (c19648f != null) {
            String str3 = c19648f.f65302e;
            String str4 = c19648f.f65303f;
            if (!C19598b.m55455u(str3) || !C19598b.m55455u(str4)) {
                String str5 = c19648f.f65302e;
                if (C19598b.m55455u(str5)) {
                    str5 = "4";
                }
                if (C19598b.m55455u(str2)) {
                    str2 = str;
                }
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setStroke(Integer.parseInt(str5), Color.parseColor(str2));
                gradientDrawable.setColor(Color.parseColor(str));
                if (!C19598b.m55455u(c19648f.f65303f)) {
                    gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, Integer.parseInt(c19648f.f65303f), context.getResources().getDisplayMetrics()));
                }
                button.setBackground(gradientDrawable);
                return;
            }
        }
        m55598r(button, str, str2, C19617R.id.cookies_setting_button);
    }

    /* renamed from: o */
    public static void m55597o(@NonNull View view, int i14) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i14;
        }
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: r */
    public static void m55598r(@NonNull Button button, String str, String str2, int i14) {
        if (button.getId() != i14) {
            button.setBackgroundColor(Color.parseColor(str));
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(Integer.parseInt(Constants.PROMOTION_ID), Color.parseColor(str2));
        gradientDrawable.setColor(Color.parseColor(str));
        gradientDrawable.setCornerRadius(Float.parseFloat("0"));
        button.setBackground(gradientDrawable);
    }

    /* renamed from: s */
    public static void m55599s(@NonNull ImageView imageView, @NonNull String str) {
        imageView.getDrawable().setTint(Color.parseColor(str));
    }

    /* renamed from: u */
    public static void m55600u(@NonNull TextView textView, String str) {
        if (C19573z.m55314G(textView.getContext())) {
            textView.setTextAlignment(5);
            return;
        }
        if (C19598b.m55455u(str)) {
            return;
        }
        int i14 = Integer.parseInt(str);
        int i15 = 8388613;
        int i16 = 8388611;
        if (textView.getContext().getResources().getConfiguration().getLayoutDirection() != 1) {
            i16 = 8388613;
            i15 = 8388611;
        }
        if (i14 == 2) {
            textView.setGravity(3);
            return;
        }
        if (i14 == 3) {
            textView.setGravity(5);
            return;
        }
        if (i14 == 4) {
            textView.setGravity(1);
        } else if (i14 == 5) {
            textView.setGravity(i15);
        } else {
            if (i14 != 6) {
                return;
            }
            textView.setGravity(i16);
        }
    }

    /* renamed from: w */
    public static void m55601w(JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("SubGroups")) {
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArray3 = jSONObject.getJSONArray("SubGroups");
            for (int i14 = 0; i14 < jSONArray3.length(); i14++) {
                if (!jSONArray3.getJSONObject(i14).getString("Type").contains("COOKIE")) {
                    jSONArray2.put(jSONArray3.getJSONObject(i14));
                }
            }
            for (int i15 = 0; i15 < jSONArray2.length(); i15++) {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = jSONArray2.getJSONObject(i15);
                m55602x(jSONArray, jSONObject2, jSONObject3, "IAB2_STACK".equals(jSONObject3.getString("Type")) || "IAB2V2_STACK".equals(jSONObject3.getString("Type")));
            }
        }
    }

    /* renamed from: x */
    public static void m55602x(JSONArray jSONArray, JSONObject jSONObject, JSONObject jSONObject2, boolean z14) throws JSONException {
        if (z14 || jSONObject2.getString("Type").contains("COOKIE") || jSONObject2.getString("Type").contains("BRANCH")) {
            return;
        }
        jSONObject.put("CustomGroupId", jSONObject2.optString("CustomGroupId", ""));
        jSONObject.put("GroupName", jSONObject2.optString("GroupName", ""));
        jSONObject.put("Type", jSONObject2.optString("Type", ""));
        jSONArray.put(jSONObject);
    }

    /* renamed from: z */
    public static boolean m55603z(@NonNull JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray;
        if (jSONObject.has("IabIllustrations")) {
            try {
                jSONArray = jSONObject.getJSONArray("IabIllustrations");
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "UIUtils", "Error on getting iab illustration array. Error = " + e14.getMessage());
            }
        } else {
            jSONArray = null;
        }
        return jSONArray != null && jSONArray.length() > 0;
    }

    /* renamed from: a */
    public int m55604a(Context context) {
        if (Build.VERSION.SDK_INT < 30) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Objects.requireNonNull(context);
            ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics.heightPixels;
        }
        Objects.requireNonNull(context);
        WindowMetrics currentWindowMetrics = ((Activity) context).getWindowManager().getCurrentWindowMetrics();
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
        int i14 = insetsIgnoringVisibility.right + insetsIgnoringVisibility.left;
        int i15 = insetsIgnoringVisibility.top + insetsIgnoringVisibility.bottom;
        Rect bounds = currentWindowMetrics.getBounds();
        return new Size(bounds.width() - i14, bounds.height() - i15).getHeight();
    }

    @NonNull
    /* renamed from: c */
    public View m55605c(@NonNull Context context, @NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, int i14) {
        return new C19598b().m55460E(context) ? layoutInflater.cloneInContext(new C35847d(context, C19617R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i14, viewGroup, false) : layoutInflater.inflate(i14, viewGroup, false);
    }

    @NonNull
    /* renamed from: d */
    public String m55606d(long j14, @NonNull JSONObject jSONObject) {
        String string;
        StringBuilder sb4;
        String strOptString;
        if (j14 <= 0) {
            return "0 " + jSONObject.optString("PCenterVendorListLifespanDays");
        }
        int i14 = (int) (j14 / 2629746);
        int i15 = ((int) (j14 % 2629746)) / DateTimeConstants.SECONDS_PER_DAY;
        String str = "";
        if (i14 != 0) {
            if (i14 != 1) {
                sb4 = new StringBuilder();
                sb4.append(i14);
                sb4.append(" ");
                strOptString = jSONObject.optString("PCenterVendorListLifespanMonths");
            } else {
                sb4 = new StringBuilder();
                sb4.append(i14);
                sb4.append(" ");
                strOptString = jSONObject.optString("PCenterVendorListLifespanMonth");
            }
            sb4.append(strOptString);
            string = sb4.toString();
        } else {
            string = "";
        }
        if (i15 == 0) {
            boolean z14 = i14 == 0;
            String str2 = "0 " + jSONObject.optString("PCenterVendorListLifespanDays");
            if (z14) {
                str = str2;
            }
        } else if (i15 != 1) {
            if (30 != i15) {
                str = i15 + " " + jSONObject.optString("PCenterVendorListLifespanDays");
            }
            if (30 == i15) {
                int i16 = i14 + 1;
                string = i16 + " " + (i16 == 1 ? jSONObject.optString("PCenterVendorListLifespanMonth") : jSONObject.optString("PCenterVendorListLifespanMonths"));
            }
        } else {
            str = i15 + " " + jSONObject.optString("PCenterVendorListLifespanDay");
        }
        return string + " " + str;
    }

    @NonNull
    /* renamed from: e */
    public String m55607e(@NonNull C19643c c19643c, @NonNull String str) {
        return !C19598b.m55455u(c19643c.f65262c) ? c19643c.f65262c : str;
    }

    @NonNull
    /* renamed from: g */
    public String m55608g(String str, @NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, String str2, boolean z14) {
        if (!C19598b.m55456w(str2) || str == null || C19598b.m55455u(str) || !m55618y(jSONObject2, z14)) {
            return "";
        }
        String strM55595i = m55595i(jSONObject, jSONObject2.optString("CustomGroupId"));
        return (C19598b.m55455u(strM55595i) || Integer.parseInt(strM55595i) <= 0) ? "" : str.replace("[VENDOR_NUMBER]", strM55595i);
    }

    @NonNull
    /* renamed from: h */
    public String m55609h(@NonNull JSONObject jSONObject) {
        String strOptString = jSONObject.optString("GroupNameMobile");
        return C19598b.m55455u(strOptString) ? jSONObject.optString("GroupName") : strOptString;
    }

    @NonNull
    /* renamed from: j */
    public JSONArray m55610j(@NonNull JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = jSONArray.getJSONObject(i14);
                OTLogger.m55341a(3, "UIUtils", "Individual Purpose List: " + jSONObject2.getString("Type") + "  " + jSONObject2.getString("GroupName"));
                m55602x(jSONArray2, jSONObject, jSONObject2, jSONObject2.getString("Type").contains("IAB2_STACK") || jSONObject2.getString("Type").contains("IAB2V2_STACK"));
                m55601w(jSONArray2, jSONObject2);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "UIUtils", "getPurposeList: " + e14.getMessage());
                return jSONArray2;
            }
        }
        return jSONArray2;
    }

    /* renamed from: l */
    public void m55611l(@NonNull Context context, @NonNull TextView textView, String str) {
        if (str == null || C19598b.m55455u(str)) {
            OTLogger.m55341a(3, "UIUtils", "renderHtmlText called with 'null' text content.");
            return;
        }
        if (!Pattern.compile(".*\\<[^>]+>.*", 32).matcher(str).matches()) {
            textView.setText(str);
            return;
        }
        OTLogger.m55341a(3, "UIUtils", "Rendering html content");
        Spanned spannedFromHtml = Html.fromHtml(str, 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
        for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannedFromHtml.length(), URLSpan.class)) {
            spannableStringBuilder.setSpan(new C19637i(this, context, uRLSpan), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
            spannableStringBuilder.removeSpan(uRLSpan);
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: m */
    public void m55612m(@NonNull Context context, @NonNull SwitchCompat switchCompat, String str, String str2) {
        Drawable trackDrawable;
        int color;
        Drawable thumbDrawable;
        int color2;
        if (C19598b.m55455u(str)) {
            trackDrawable = switchCompat.getTrackDrawable();
            color = C0149a.getColor(context, C19617R.color.light_greyOT);
        } else {
            trackDrawable = switchCompat.getTrackDrawable();
            color = Color.parseColor(str);
        }
        trackDrawable.setTint(color);
        if (C19598b.m55455u(str2)) {
            thumbDrawable = switchCompat.getThumbDrawable();
            color2 = C0149a.getColor(context, C19617R.color.contentTextColorOT);
        } else {
            thumbDrawable = switchCompat.getThumbDrawable();
            color2 = Color.parseColor(str2);
        }
        thumbDrawable.setTint(color2);
    }

    /* renamed from: n */
    public void m55613n(Context context, DialogC18873a dialogC18873a) {
        if (context != null && dialogC18873a == null) {
            OTLogger.m55341a(3, "UIUtils", "setupFullHeight: null instance found, recreating bottomSheetDialog");
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (!C19598b.m55455u(string)) {
                str = string;
            }
            dialogC18873a = str.equals(OTThemeConstants.OT_SDK_UI_THEME) ? new DialogC18873a(context, C19617R.style.OTSDKTheme) : new DialogC18873a(context);
        }
        FrameLayout frameLayout = (FrameLayout) dialogC18873a.findViewById(C19617R.id.design_bottom_sheet);
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorM50089G = BottomSheetBehavior.m50089G(frameLayout);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            int iM55604a = m55604a(context);
            if (layoutParams != null) {
                layoutParams.height = iM55604a;
            }
            frameLayout.setLayoutParams(layoutParams);
            bottomSheetBehaviorM50089G.m50145l0(3);
            bottomSheetBehaviorM50089G.m50140g0(m55604a(context));
        }
    }

    /* renamed from: p */
    public void m55614p(@NonNull View view, @NonNull Context context) {
        Objects.requireNonNull(context);
        View decorView = ((Activity) context).getWindow().getDecorView();
        if ((decorView.getRootWindowInsets() != null ? decorView.getRootWindowInsets().getDisplayCutout() : null) != null) {
            OTLogger.m55341a(5, "UIUtils", "Device is notch enabled");
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            layoutParams.setMargins(0, 0, 0, 50);
            view.setLayoutParams(layoutParams);
            return;
        }
        OTLogger.m55341a(5, "UIUtils", "Device is not notch enabled");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams2.setMargins(0, 0, 0, 70);
        view.setLayoutParams(layoutParams2);
    }

    /* renamed from: q */
    public void m55615q(@NonNull Button button, @NonNull C19655m c19655m, OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        String str = c19655m.f65323d;
        if (!C19598b.m55455u(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            button.setTypeface(otTypeFaceMap);
            return;
        }
        int style = c19655m.f65322c;
        if (style == -1 && (typeface = button.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        button.setTypeface(!C19598b.m55455u(c19655m.f65320a) ? Typeface.create(c19655m.f65320a, style) : Typeface.create(button.getTypeface(), style));
    }

    /* renamed from: t */
    public void m55616t(@NonNull TextView textView, @NonNull C19655m c19655m, OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        String str = c19655m.f65323d;
        if (!C19598b.m55455u(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int style = c19655m.f65322c;
        if (style == -1 && (typeface = textView.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        textView.setTypeface(!C19598b.m55455u(c19655m.f65320a) ? Typeface.create(c19655m.f65320a, style) : Typeface.create(textView.getTypeface(), style));
    }

    /* renamed from: v */
    public void m55617v(@NonNull C19542b c19542b, C19541a c19541a) {
        if (c19541a != null) {
            c19541a.m55080a(c19542b);
        } else {
            OTLogger.m55341a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    /* renamed from: y */
    public final boolean m55618y(@NonNull JSONObject jSONObject, boolean z14) throws JSONException {
        if (z14 && jSONObject.optString("Type").contains("IAB")) {
            return true;
        }
        JSONArray jSONArray = new JSONArray();
        if (jSONObject.has("SubGroups")) {
            jSONArray = jSONObject.getJSONArray("SubGroups");
        }
        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
            if (jSONArray.getJSONObject(i14).optString("Type").contains("IAB")) {
                return true;
            }
        }
        return false;
    }
}
