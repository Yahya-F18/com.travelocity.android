package com.onetrust.otpublishers.headless.p157UI.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.C18874b;
import com.google.android.material.bottomsheet.DialogC18873a;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Event.C19541a;
import com.onetrust.otpublishers.headless.Internal.Event.C19542b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19562o;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19642b0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19644c0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19664v;
import com.onetrust.otpublishers.headless.p157UI.adapter.C19670a;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19828d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p005a3.C0149a;
import p330j.C35847d;
import p423m3.C46023c1;

/* renamed from: com.onetrust.otpublishers.headless.UI.fragment.u */
/* loaded from: classes11.dex */
public class ViewOnClickListenerC19802u extends C18874b implements View.OnClickListener {

    /* renamed from: A */
    public C19664v f66118A;

    /* renamed from: B */
    public C19638j f66119B;

    /* renamed from: C */
    public String f66120C;

    /* renamed from: D */
    public String f66121D;

    /* renamed from: E */
    public C19541a f66122E;

    /* renamed from: F */
    public C19828d f66123F;

    /* renamed from: d */
    public String f66124d;

    /* renamed from: e */
    public TextView f66125e;

    /* renamed from: f */
    public TextView f66126f;

    /* renamed from: g */
    public TextView f66127g;

    /* renamed from: h */
    public RecyclerView f66128h;

    /* renamed from: i */
    public DialogC18873a f66129i;

    /* renamed from: j */
    public ImageView f66130j;

    /* renamed from: k */
    public Context f66131k;

    /* renamed from: l */
    public OTPublishersHeadlessSDK f66132l;

    /* renamed from: m */
    public JSONObject f66133m;

    /* renamed from: n */
    public SwitchCompat f66134n;

    /* renamed from: o */
    public RelativeLayout f66135o;

    /* renamed from: p */
    public RelativeLayout f66136p;

    /* renamed from: q */
    public LinearLayout f66137q;

    /* renamed from: r */
    public String f66138r;

    /* renamed from: s */
    public a f66139s;

    /* renamed from: t */
    public View f66140t;

    /* renamed from: u */
    public String f66141u;

    /* renamed from: v */
    public String f66142v;

    /* renamed from: w */
    public String f66143w;

    /* renamed from: x */
    public String f66144x;

    /* renamed from: y */
    public C19644c0 f66145y;

    /* renamed from: z */
    public OTConfiguration f66146z;

    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.u$a */
    public interface a {
        /* renamed from: a */
        void mo55957a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m55984f(DialogInterface dialogInterface) {
        JSONObject jSONObject;
        this.f66129i = (DialogC18873a) dialogInterface;
        this.f66119B.m55613n(getActivity(), this.f66129i);
        this.f66129i.setCancelable(false);
        DialogC18873a dialogC18873a = this.f66129i;
        if (dialogC18873a != null && (jSONObject = this.f66133m) != null) {
            dialogC18873a.setTitle(jSONObject.optString("Name"));
        }
        this.f66129i.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.t
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i14, KeyEvent keyEvent) {
                return this.f66113d.m55986n(dialogInterface2, i14, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m55985g(View view) {
        this.f66132l.updateVendorConsent(OTVendorListMode.GENERAL, this.f66138r, this.f66134n.isChecked());
        if (this.f66134n.isChecked()) {
            m55991p(this.f66134n);
        } else {
            m55988h(this.f66134n);
        }
        String strOptString = this.f66133m.optString("VendorCustomId");
        C19542b c19542b = new C19542b(15);
        c19542b.f64777b = strOptString;
        c19542b.f64778c = this.f66134n.isChecked() ? 1 : 0;
        c19542b.f64780e = OTVendorListMode.GENERAL;
        C19541a c19541a = this.f66122E;
        if (c19541a != null) {
            c19541a.m55080a(c19542b);
        } else {
            OTLogger.m55341a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public boolean m55986n(DialogInterface dialogInterface, int i14, KeyEvent keyEvent) {
        if (!C19827c.m56037h(i14, keyEvent)) {
            return false;
        }
        dismiss();
        this.f66139s.mo55957a();
        return false;
    }

    /* renamed from: a */
    public final void m55987a() throws NumberFormatException {
        if (!C19598b.m55455u(this.f66145y.f65270e.f65260a.f65321b)) {
            this.f66125e.setTextSize(Float.parseFloat(this.f66145y.f65270e.f65260a.f65321b));
        }
        if (!C19598b.m55455u(this.f66145y.f65273h.f65260a.f65321b)) {
            this.f66127g.setTextSize(Float.parseFloat(this.f66145y.f65273h.f65260a.f65321b));
        }
        String str = this.f66145y.f65275j.f65325a.f65260a.f65321b;
        if (C19598b.m55455u(str)) {
            return;
        }
        this.f66126f.setTextSize(Float.parseFloat(str));
    }

    /* renamed from: h */
    public final void m55988h(SwitchCompat switchCompat) {
        Drawable trackDrawable;
        int color;
        if (this.f66144x != null) {
            trackDrawable = switchCompat.getTrackDrawable();
            color = Color.parseColor(this.f66144x);
        } else {
            trackDrawable = switchCompat.getTrackDrawable();
            color = C0149a.getColor(this.f66131k, C19617R.color.light_greyOT);
        }
        trackDrawable.setTint(color);
        switchCompat.getThumbDrawable().setTint(this.f66143w != null ? Color.parseColor(this.f66143w) : C0149a.getColor(this.f66131k, C19617R.color.contentTextColorOT));
    }

    /* renamed from: m */
    public final void m55989m(@NonNull JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = this.f66133m;
        if (jSONObject2 != null) {
            this.f66125e.setText(jSONObject2.getString("Name"));
            C46023c1.m145023o0(this.f66125e, true);
            this.f66125e.setLabelFor(C19617R.id.general_consent_switch);
            this.f66124d = this.f66133m.getString("PrivacyPolicyUrl");
            String string = this.f66133m.getString("Description");
            JSONArray jSONArray = this.f66133m.getJSONArray("Sdks");
            if (C19596a.m55427c(jSONArray) && C19598b.m55455u(string) && !this.f66123F.f66289u.f65408i) {
                return;
            }
            String strOptString = jSONObject.optString("PCenterCookiesListText");
            if (C19596a.m55427c(jSONArray)) {
                jSONArray = new JSONArray();
                strOptString = "";
            }
            this.f66128h.setLayoutManager(new LinearLayoutManager(this.f66131k));
            RecyclerView recyclerView = this.f66128h;
            Context context = this.f66131k;
            String str = this.f66120C;
            C19644c0 c19644c0 = this.f66145y;
            OTConfiguration oTConfiguration = this.f66146z;
            recyclerView.setAdapter(new C19670a(context, jSONArray, str, c19644c0, oTConfiguration, OTVendorListMode.GENERAL, strOptString, oTConfiguration, Color.parseColor(this.f66121D), this.f66145y, string, this.f66123F));
        }
    }

    /* renamed from: o */
    public final void m55990o() {
        this.f66126f.setOnClickListener(this);
        this.f66130j.setOnClickListener(this);
        this.f66134n.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f66105d.m55985g(view);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id4 = view.getId();
        if (id4 == C19617R.id.general_vendor_detail_back) {
            dismiss();
            this.f66139s.mo55957a();
        } else if (id4 == C19617R.id.general_vendors_privacy_notice) {
            C19598b.m55451q(this.f66131k, this.f66124d);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f66119B.m55613n(getActivity(), this.f66129i);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        if (this.f66132l == null) {
            dismiss();
        }
        FragmentActivity activity = getActivity();
        if (C19827c.m56039j(activity, OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG)) {
            SharedPreferences sharedPreferences = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (C19598b.m55455u(string)) {
                string = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            }
            if (!string.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                String string2 = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
                if (!C19598b.m55455u(string2)) {
                    str = string2;
                }
                if (!str.equals(OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN)) {
                    return;
                }
            }
            OTLogger.m55341a(3, "OneTrust", "set theme to OT defined theme ");
            setStyle(0, C19617R.style.OTSDKTheme);
        }
    }

    @Override // com.google.android.material.bottomsheet.C18874b, androidx.appcompat.app.C1575q, androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.s
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f66109a.m55984f(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f66131k = getContext();
        this.f66123F = new C19828d();
        if (!this.f66123F.m56053m(this.f66132l, this.f66131k, C19638j.m55593b(this.f66131k, this.f66146z))) {
            dismiss();
            return null;
        }
        Context context = this.f66131k;
        int i14 = C19617R.layout.ot_general_vendors_details_fragment;
        if (new C19598b().m55460E(context)) {
            layoutInflater = layoutInflater.cloneInContext(new C35847d(context, C19617R.style.Theme_AppCompat_Light_NoActionBar));
        }
        View viewInflate = layoutInflater.inflate(i14, viewGroup, false);
        this.f66125e = (TextView) viewInflate.findViewById(C19617R.id.general_vendor_name);
        this.f66126f = (TextView) viewInflate.findViewById(C19617R.id.general_vendors_privacy_notice);
        this.f66135o = (RelativeLayout) viewInflate.findViewById(C19617R.id.general_vendor_detail_header);
        this.f66136p = (RelativeLayout) viewInflate.findViewById(C19617R.id.general_vendor_detail_RL);
        this.f66130j = (ImageView) viewInflate.findViewById(C19617R.id.general_vendor_detail_back);
        this.f66134n = (SwitchCompat) viewInflate.findViewById(C19617R.id.general_consent_switch);
        this.f66137q = (LinearLayout) viewInflate.findViewById(C19617R.id.gvd_linearLyt);
        this.f66127g = (TextView) viewInflate.findViewById(C19617R.id.general_consent_title);
        this.f66140t = viewInflate.findViewById(C19617R.id.general_vendor_name_view);
        this.f66128h = (RecyclerView) viewInflate.findViewById(C19617R.id.general_vendor_sdk_list);
        C19827c.m56036g("VendorDetail", this.f66131k, viewInflate);
        this.f66119B = new C19638j();
        try {
            JSONObject preferenceCenterData = this.f66132l.getPreferenceCenterData();
            if (preferenceCenterData != null) {
                m55992q(preferenceCenterData);
                String strOptString = preferenceCenterData.optString("BConsentText");
                this.f66127g.setText(strOptString);
                this.f66134n.setContentDescription(strOptString);
                C19562o c19562oM55248b = new C19562o(this.f66131k).m55248b();
                if (getArguments() != null) {
                    String string = getArguments().getString("vendorId");
                    this.f66138r = string;
                    this.f66133m = this.f66132l.getVendorDetails(OTVendorListMode.GENERAL, string);
                    m55989m(preferenceCenterData);
                    if (C19598b.m55455u(c19562oM55248b.f64833c) || C19598b.m55455u(this.f66124d)) {
                        this.f66126f.setVisibility(8);
                    } else {
                        this.f66126f.setText(c19562oM55248b.f64833c);
                    }
                    if (preferenceCenterData.has("PCPrivacyLinkActionAriaLabel")) {
                        C19827c.m56034e(this.f66126f, preferenceCenterData.optString("PCPrivacyLinkActionAriaLabel"));
                    }
                    if (preferenceCenterData.has("PCenterBackText")) {
                        this.f66130j.setContentDescription(preferenceCenterData.optString("PCenterBackText"));
                    }
                }
            }
        } catch (Exception e14) {
            OTLogger.m55341a(6, "VendorDetail", "error while populating Vendor Detail fields" + e14.getMessage());
        }
        m55990o();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws JSONException, Resources.NotFoundException {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z14;
        View view;
        super.onResume();
        try {
            Context context = this.f66131k;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z14 = true;
            } else {
                sharedPreferencesC19595f = null;
                z14 = false;
            }
            if (z14) {
                sharedPreferences = sharedPreferencesC19595f;
            }
            if (sharedPreferences.getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false)) {
                int i14 = this.f66133m.getInt(OTVendorUtils.CONSENT_TYPE);
                if (i14 == 0) {
                    this.f66134n.setChecked(false);
                    m55988h(this.f66134n);
                    return;
                }
                if (i14 == 1) {
                    this.f66134n.setChecked(true);
                    m55991p(this.f66134n);
                    return;
                } else {
                    if (i14 == 2) {
                        this.f66134n.setChecked(true);
                        m55991p(this.f66134n);
                        this.f66134n.setEnabled(false);
                        this.f66134n.setAlpha(0.5f);
                        return;
                    }
                    this.f66134n.setVisibility(8);
                    this.f66127g.setVisibility(8);
                    view = this.f66140t;
                }
            } else {
                this.f66134n.setVisibility(8);
                this.f66127g.setVisibility(8);
                view = this.f66140t;
            }
            view.setVisibility(8);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "VendorDetail", "error while setting toggle values" + e14.getMessage());
        }
    }

    /* renamed from: p */
    public final void m55991p(SwitchCompat switchCompat) {
        Drawable trackDrawable;
        int color;
        if (this.f66144x != null) {
            trackDrawable = switchCompat.getTrackDrawable();
            color = Color.parseColor(this.f66144x);
        } else {
            trackDrawable = switchCompat.getTrackDrawable();
            color = C0149a.getColor(this.f66131k, C19617R.color.light_greyOT);
        }
        trackDrawable.setTint(color);
        switchCompat.getThumbDrawable().setTint(this.f66142v != null ? Color.parseColor(this.f66142v) : C0149a.getColor(this.f66131k, C19617R.color.colorPrimaryOT));
    }

    /* renamed from: q */
    public final void m55992q(@NonNull JSONObject jSONObject) throws NumberFormatException {
        try {
            int iM55593b = C19638j.m55593b(this.f66131k, this.f66146z);
            C19642b0 c19642b0 = new C19642b0(this.f66131k, iM55593b);
            this.f66145y = c19642b0.m55626f();
            this.f66118A = c19642b0.f65254a.m55636d();
            C19643c c19643c = this.f66145y.f65270e;
            this.f66141u = !C19598b.m55455u(c19643c.f65262c) ? c19643c.f65262c : jSONObject.optString("PcTextColor");
            String str = this.f66145y.f65272g.f65262c;
            String strOptString = jSONObject.optString("PcTextColor");
            String str2 = "#696969";
            if (C19598b.m55455u(str)) {
                str = !C19598b.m55455u(strOptString) ? strOptString : iM55593b == 11 ? "#FFFFFF" : "#696969";
            }
            this.f66120C = str;
            String str3 = this.f66145y.f65271f.f65262c;
            String strOptString2 = jSONObject.optString("PcTextColor");
            if (C19598b.m55455u(str3)) {
                str3 = !C19598b.m55455u(strOptString2) ? strOptString2 : iM55593b == 11 ? "#FFFFFF" : "#696969";
            }
            this.f66121D = str3;
            String str4 = this.f66145y.f65273h.f65262c;
            String strOptString3 = jSONObject.optString("PcTextColor");
            if (C19598b.m55455u(str4)) {
                str4 = !C19598b.m55455u(strOptString3) ? strOptString3 : iM55593b == 11 ? "#FFFFFF" : "#696969";
            }
            String str5 = this.f66145y.f65266a;
            String strOptString4 = jSONObject.optString("PcBackgroundColor");
            if (C19598b.m55455u(str5)) {
                str5 = !C19598b.m55455u(strOptString4) ? strOptString4 : iM55593b == 11 ? "#2F2F2F" : "#FFFFFF";
            }
            String str6 = this.f66145y.f65276k;
            String strOptString5 = jSONObject.optString("PcTextColor");
            if (!C19598b.m55455u(str6)) {
                str2 = str6;
            } else if (!C19598b.m55455u(strOptString5)) {
                str2 = strOptString5;
            } else if (iM55593b == 11) {
                str2 = "#FFFFFF";
            }
            m55993r();
            String strM55607e = this.f66119B.m55607e(this.f66145y.f65275j.f65325a, jSONObject.optString("PcLinksTextColor"));
            C19664v c19664v = this.f66118A;
            if (c19664v == null || c19664v.f65370a) {
                TextView textView = this.f66126f;
                textView.setPaintFlags(textView.getPaintFlags() | 8);
            }
            m55987a();
            C19638j.m55600u(this.f66125e, this.f66145y.f65270e.f65261b);
            C19638j.m55600u(this.f66127g, this.f66145y.f65273h.f65261b);
            this.f66119B.m55616t(this.f66125e, this.f66145y.f65270e.f65260a, this.f66146z);
            this.f66119B.m55616t(this.f66126f, this.f66145y.f65275j.f65325a.f65260a, this.f66146z);
            this.f66119B.m55616t(this.f66127g, this.f66145y.f65273h.f65260a, this.f66146z);
            this.f66125e.setTextColor(Color.parseColor(this.f66141u));
            this.f66127g.setTextColor(Color.parseColor(str4));
            this.f66136p.setBackgroundColor(Color.parseColor(str5));
            this.f66135o.setBackgroundColor(Color.parseColor(str5));
            this.f66137q.setBackgroundColor(Color.parseColor(str5));
            this.f66130j.setColorFilter(Color.parseColor(str2));
            this.f66126f.setTextColor(Color.parseColor(strM55607e));
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "Error while applying styles to Vendor details, err : " + e14.getMessage());
        }
    }

    /* renamed from: r */
    public final void m55993r() {
        String str = this.f66145y.f65268c;
        if (str != null && !C19598b.m55455u(str)) {
            this.f66143w = this.f66145y.f65268c;
        }
        String str2 = this.f66145y.f65267b;
        if (str2 != null && !C19598b.m55455u(str2)) {
            this.f66142v = this.f66145y.f65267b;
        }
        String str3 = this.f66145y.f65269d;
        if (str3 == null || C19598b.m55455u(str3)) {
            return;
        }
        this.f66144x = this.f66145y.f65269d;
    }
}
