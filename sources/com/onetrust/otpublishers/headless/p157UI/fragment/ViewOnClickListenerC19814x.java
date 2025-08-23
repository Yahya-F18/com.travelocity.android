package com.onetrust.otpublishers.headless.p157UI.fragment;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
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
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.C18874b;
import com.google.android.material.bottomsheet.DialogC18873a;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19633e;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19642b0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19644c0;
import com.onetrust.otpublishers.headless.p157UI.adapter.C19672b;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19828d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p330j.C35847d;
import p423m3.C46023c1;

/* renamed from: com.onetrust.otpublishers.headless.UI.fragment.x */
/* loaded from: classes11.dex */
public class ViewOnClickListenerC19814x extends C18874b implements View.OnClickListener {

    /* renamed from: d */
    public TextView f66161d;

    /* renamed from: e */
    public TextView f66162e;

    /* renamed from: f */
    public RecyclerView f66163f;

    /* renamed from: g */
    public DialogC18873a f66164g;

    /* renamed from: h */
    public ImageView f66165h;

    /* renamed from: i */
    public Context f66166i;

    /* renamed from: j */
    public OTPublishersHeadlessSDK f66167j;

    /* renamed from: k */
    public RelativeLayout f66168k;

    /* renamed from: l */
    public RelativeLayout f66169l;

    /* renamed from: m */
    public LinearLayout f66170m;

    /* renamed from: n */
    public C19644c0 f66171n;

    /* renamed from: o */
    public OTConfiguration f66172o;

    /* renamed from: p */
    public C19638j f66173p;

    /* renamed from: q */
    public String f66174q;

    /* renamed from: r */
    public C19828d f66175r;

    /* renamed from: s */
    public JSONObject f66176s;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m55997e(DialogInterface dialogInterface) {
        this.f66164g = (DialogC18873a) dialogInterface;
        this.f66173p.m55613n(getActivity(), this.f66164g);
        this.f66164g.setCancelable(false);
        DialogC18873a dialogC18873a = this.f66164g;
        if (dialogC18873a != null) {
            dialogC18873a.setTitle(this.f66175r.f66267N);
            this.f66164g.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.w
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i14, KeyEvent keyEvent) {
                    return this.f66154d.m55998h(dialogInterface2, i14, keyEvent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public boolean m55998h(DialogInterface dialogInterface, int i14, KeyEvent keyEvent) {
        if (!C19827c.m56037h(i14, keyEvent)) {
            return false;
        }
        dismiss();
        return false;
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: f */
    public final void m55999f(C19633e c19633e, TextView textView) {
        textView.setTextColor(Color.parseColor(c19633e.mo55576c()));
        C19638j.m55600u(textView, c19633e.f65225n);
        if (!C19598b.m55455u(c19633e.f65226o)) {
            textView.setTextSize(Float.parseFloat(c19633e.f65226o));
        }
        this.f66173p.m55616t(textView, c19633e.f65298a, this.f66172o);
    }

    /* renamed from: g */
    public final void m56000g(@NonNull JSONObject jSONObject) {
        String strM55609h = this.f66173p.m55609h(jSONObject);
        this.f66161d.setText(this.f66175r.f66267N);
        C46023c1.m145023o0(this.f66161d, true);
        this.f66162e.setText(strM55609h);
        C46023c1.m145023o0(this.f66162e, true);
        JSONArray jSONArray = jSONObject.has("IabIllustrations") ? jSONObject.getJSONArray("IabIllustrations") : null;
        if (C19596a.m55427c(jSONArray) && C19598b.m55455u("") && !this.f66175r.f66289u.f65408i) {
            return;
        }
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        JSONArray jSONArray2 = jSONArray;
        this.f66163f.setLayoutManager(new LinearLayoutManager(this.f66166i));
        RecyclerView recyclerView = this.f66163f;
        Context context = this.f66166i;
        String str = this.f66174q;
        C19644c0 c19644c0 = this.f66171n;
        recyclerView.setAdapter(new C19672b(context, jSONArray2, str, c19644c0, this.f66172o, "", 0, c19644c0, "", this.f66175r));
    }

    /* renamed from: m */
    public final void m56001m(@NonNull JSONObject jSONObject) {
        try {
            int iM55593b = C19638j.m55593b(this.f66166i, this.f66172o);
            C19644c0 c19644c0M55626f = new C19642b0(this.f66166i, iM55593b).m55626f();
            this.f66171n = c19644c0M55626f;
            String str = c19644c0M55626f.f65272g.f65262c;
            String strOptString = jSONObject.optString("PcTextColor");
            String str2 = "#696969";
            if (C19598b.m55455u(str)) {
                str = !C19598b.m55455u(strOptString) ? strOptString : iM55593b == 11 ? "#FFFFFF" : "#696969";
            }
            this.f66174q = str;
            String str3 = this.f66171n.f65266a;
            String strOptString2 = jSONObject.optString("PcBackgroundColor");
            if (C19598b.m55455u(str3)) {
                str3 = !C19598b.m55455u(strOptString2) ? strOptString2 : iM55593b == 11 ? "#2F2F2F" : "#FFFFFF";
            }
            String str4 = this.f66171n.f65276k;
            String strOptString3 = jSONObject.optString("PcTextColor");
            if (!C19598b.m55455u(str4)) {
                str2 = str4;
            } else if (!C19598b.m55455u(strOptString3)) {
                str2 = strOptString3;
            } else if (iM55593b == 11) {
                str2 = "#FFFFFF";
            }
            this.f66169l.setBackgroundColor(Color.parseColor(str3));
            this.f66168k.setBackgroundColor(Color.parseColor(str3));
            this.f66170m.setBackgroundColor(Color.parseColor(str3));
            this.f66165h.setColorFilter(Color.parseColor(str2));
            C19828d c19828d = this.f66175r;
            C19633e c19633e = c19828d.f66269a;
            C19633e c19633e2 = c19828d.f66292x;
            m55999f(c19633e, this.f66161d);
            m55999f(c19633e2, this.f66162e);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "Error while applying styles to Vendor details, err : " + e14.getMessage());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C19617R.id.iab_illustration_detail_back) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f66173p.m55613n(getActivity(), this.f66164g);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        if (this.f66167j == null) {
            dismiss();
        }
        FragmentActivity activity = getActivity();
        if (C19827c.m56039j(activity, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG)) {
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.v
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f66150a.m55997e(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f66166i = getContext();
        this.f66175r = new C19828d();
        if (!this.f66175r.m56053m(this.f66167j, this.f66166i, C19638j.m55593b(this.f66166i, this.f66172o)) || this.f66176s == null) {
            dismiss();
            return null;
        }
        Context context = this.f66166i;
        int i14 = C19617R.layout.ot_iab_illustrations_details_fragment;
        if (new C19598b().m55460E(context)) {
            layoutInflater = layoutInflater.cloneInContext(new C35847d(context, C19617R.style.Theme_AppCompat_Light_NoActionBar));
        }
        View viewInflate = layoutInflater.inflate(i14, viewGroup, false);
        this.f66161d = (TextView) viewInflate.findViewById(C19617R.id.iab_illustration_title);
        this.f66162e = (TextView) viewInflate.findViewById(C19617R.id.iab_group_name);
        this.f66168k = (RelativeLayout) viewInflate.findViewById(C19617R.id.iab_illustration_detail_header);
        this.f66169l = (RelativeLayout) viewInflate.findViewById(C19617R.id.iab_illustration_detail_RL);
        this.f66165h = (ImageView) viewInflate.findViewById(C19617R.id.iab_illustration_detail_back);
        this.f66170m = (LinearLayout) viewInflate.findViewById(C19617R.id.iab_illustration_linearLyt);
        this.f66163f = (RecyclerView) viewInflate.findViewById(C19617R.id.iab_illustration_details_list);
        C19827c.m56036g("IabIllustrations", this.f66166i, viewInflate);
        this.f66173p = new C19638j();
        try {
            JSONObject preferenceCenterData = this.f66167j.getPreferenceCenterData();
            if (preferenceCenterData != null) {
                m56001m(preferenceCenterData);
                m56000g(this.f66176s);
                if (preferenceCenterData.has("PCenterBackText")) {
                    this.f66165h.setContentDescription(preferenceCenterData.optString("PCenterBackText"));
                }
            }
        } catch (Exception e14) {
            OTLogger.m55341a(6, "IabIllustrations", "error while populating Vendor Detail fields" + e14.getMessage());
        }
        this.f66165h.setOnClickListener(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }
}
