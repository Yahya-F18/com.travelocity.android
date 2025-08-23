package com.onetrust.otpublishers.headless.p157UI.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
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
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Network.C19584g;
import com.onetrust.otpublishers.headless.Internal.Network.C19587j;
import com.onetrust.otpublishers.headless.Internal.Network.InterfaceC19578a;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19642b0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19644c0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19664v;
import com.onetrust.otpublishers.headless.p157UI.adapter.C19689j0;
import com.onetrust.otpublishers.headless.p157UI.adapter.C19693l0;
import com.onetrust.otpublishers.headless.p157UI.adapter.C19695m0;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19828d;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p330j.C35847d;
import p423m3.C46023c1;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;
import zq3.C88413e;

/* renamed from: com.onetrust.otpublishers.headless.UI.fragment.y2 */
/* loaded from: classes11.dex */
public class ViewOnClickListenerC19821y2 extends C18874b implements View.OnClickListener {

    /* renamed from: A */
    public DialogC18873a f66186A;

    /* renamed from: A0 */
    public TextView f66187A0;

    /* renamed from: B */
    public ImageView f66188B;

    /* renamed from: B0 */
    public C19828d f66189B0;

    /* renamed from: C */
    public Context f66190C;

    /* renamed from: D */
    public OTPublishersHeadlessSDK f66191D;

    /* renamed from: E */
    public JSONObject f66192E;

    /* renamed from: F */
    public SwitchCompat f66193F;

    /* renamed from: G */
    public SwitchCompat f66194G;

    /* renamed from: H */
    public RecyclerView f66195H;

    /* renamed from: I */
    public RecyclerView f66196I;

    /* renamed from: J */
    public RecyclerView f66197J;

    /* renamed from: K */
    public RecyclerView f66198K;

    /* renamed from: L */
    public RecyclerView f66199L;

    /* renamed from: M */
    public RecyclerView f66200M;

    /* renamed from: N */
    public RecyclerView f66201N;

    /* renamed from: O */
    public RelativeLayout f66202O;

    /* renamed from: P */
    public RelativeLayout f66203P;

    /* renamed from: Q */
    public LinearLayout f66204Q;

    /* renamed from: R */
    public LinearLayout f66205R;

    /* renamed from: S */
    public String f66206S;

    /* renamed from: T */
    public b f66207T;

    /* renamed from: U */
    public View f66208U;

    /* renamed from: V */
    public View f66209V;

    /* renamed from: W */
    public String f66210W;

    /* renamed from: X */
    public String f66211X;

    /* renamed from: Y */
    public String f66212Y;

    /* renamed from: Z */
    public String f66213Z;

    /* renamed from: d */
    public String f66214d;

    /* renamed from: e */
    public String f66215e;

    /* renamed from: f */
    public TextView f66216f;

    /* renamed from: g */
    public TextView f66217g;

    /* renamed from: h */
    public TextView f66218h;

    /* renamed from: i */
    public TextView f66219i;

    /* renamed from: j */
    public TextView f66220j;

    /* renamed from: k */
    public TextView f66221k;

    /* renamed from: l */
    public TextView f66222l;

    /* renamed from: m */
    public TextView f66223m;

    /* renamed from: n */
    public TextView f66224n;

    /* renamed from: o */
    public TextView f66225o;

    /* renamed from: p */
    public TextView f66226p;

    /* renamed from: q */
    public TextView f66227q;

    /* renamed from: r */
    public TextView f66228r;

    /* renamed from: s */
    public TextView f66229s;

    /* renamed from: t */
    public TextView f66230t;

    /* renamed from: u */
    public TextView f66231u;

    /* renamed from: u0 */
    public String f66232u0;

    /* renamed from: v */
    public TextView f66233v;

    /* renamed from: v0 */
    public C19644c0 f66234v0;

    /* renamed from: w */
    public TextView f66235w;

    /* renamed from: w0 */
    public OTConfiguration f66236w0;

    /* renamed from: x */
    public TextView f66237x;

    /* renamed from: x0 */
    public C19664v f66238x0;

    /* renamed from: y */
    public RecyclerView f66239y;

    /* renamed from: y0 */
    public C19638j f66240y0;

    /* renamed from: z */
    public RelativeLayout f66241z;

    /* renamed from: z0 */
    public C19541a f66242z0;

    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.y2$a */
    public interface a {
        /* renamed from: a */
        void mo55994a(JSONObject jSONObject);
    }

    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.y2$b */
    public interface b {
        /* renamed from: a */
        void mo55901a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public /* synthetic */ void m56009n(DialogInterface dialogInterface) {
        JSONObject jSONObject;
        this.f66186A = (DialogC18873a) dialogInterface;
        this.f66240y0.m55613n(getActivity(), this.f66186A);
        this.f66186A.setCancelable(false);
        DialogC18873a dialogC18873a = this.f66186A;
        if (dialogC18873a != null && (jSONObject = this.f66192E) != null) {
            dialogC18873a.setTitle(jSONObject.optString("name"));
        }
        this.f66186A.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.x2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i14, KeyEvent keyEvent) {
                return this.f66179d.m56011v(dialogInterface2, i14, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m56010o(View view) {
        C19542b c19542b = new C19542b(15);
        c19542b.f64777b = this.f66206S;
        c19542b.f64778c = this.f66193F.isChecked() ? 1 : 0;
        C19541a c19541a = this.f66242z0;
        if (c19541a != null) {
            c19541a.m55080a(c19542b);
        } else {
            OTLogger.m55341a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        c19542b.f64780e = OTVendorListMode.IAB;
        C19541a c19541a2 = this.f66242z0;
        if (c19541a2 != null) {
            c19541a2.m55080a(c19542b);
        } else {
            OTLogger.m55341a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public boolean m56011v(DialogInterface dialogInterface, int i14, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i14 != 4) {
            return false;
        }
        dismiss();
        b bVar = this.f66207T;
        if (bVar == null) {
            return false;
        }
        bVar.mo55901a();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public void m56012y(View view) {
        C19542b c19542b = new C19542b(16);
        c19542b.f64777b = this.f66206S;
        c19542b.f64778c = this.f66194G.isChecked() ? 1 : 0;
        C19541a c19541a = this.f66242z0;
        if (c19541a != null) {
            c19541a.m55080a(c19542b);
        } else {
            OTLogger.m55341a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    /* renamed from: B */
    public final /* synthetic */ void m56013B(CompoundButton compoundButton, boolean z14) {
        Context context;
        SwitchCompat switchCompat;
        String str;
        String str2;
        this.f66191D.updateVendorLegitInterest(OTVendorListMode.IAB, this.f66206S, z14);
        C19638j c19638j = this.f66240y0;
        if (z14) {
            context = this.f66190C;
            switchCompat = this.f66194G;
            str = this.f66232u0;
            str2 = this.f66212Y;
        } else {
            context = this.f66190C;
            switchCompat = this.f66194G;
            str = this.f66232u0;
            str2 = this.f66213Z;
        }
        c19638j.m55612m(context, switchCompat, str, str2);
    }

    /* renamed from: F */
    public final void m56014F(@NonNull JSONObject jSONObject) throws NumberFormatException {
        try {
            int iM55593b = C19638j.m55593b(this.f66190C, this.f66236w0);
            C19642b0 c19642b0 = new C19642b0(this.f66190C, iM55593b);
            this.f66234v0 = c19642b0.m55626f();
            this.f66238x0 = c19642b0.f65254a.m55636d();
            m56023r(jSONObject);
            String str = this.f66234v0.f65271f.f65262c;
            String strOptString = jSONObject.optString("PcTextColor");
            String str2 = "#696969";
            if (C19598b.m55455u(str)) {
                str = !C19598b.m55455u(strOptString) ? strOptString : iM55593b == 11 ? "#FFFFFF" : "#696969";
            }
            String str3 = this.f66234v0.f65273h.f65262c;
            String strOptString2 = jSONObject.optString("PcTextColor");
            if (C19598b.m55455u(str3)) {
                str3 = !C19598b.m55455u(strOptString2) ? strOptString2 : iM55593b == 11 ? "#FFFFFF" : "#696969";
            }
            String str4 = this.f66234v0.f65274i.f65262c;
            String strOptString3 = jSONObject.optString("PcTextColor");
            if (C19598b.m55455u(str4)) {
                str4 = !C19598b.m55455u(strOptString3) ? strOptString3 : iM55593b == 11 ? "#FFFFFF" : "#696969";
            }
            String str5 = this.f66234v0.f65266a;
            String strOptString4 = jSONObject.optString("PcBackgroundColor");
            if (C19598b.m55455u(str5)) {
                str5 = !C19598b.m55455u(strOptString4) ? strOptString4 : iM55593b == 11 ? "#2F2F2F" : "#FFFFFF";
            }
            String str6 = this.f66234v0.f65276k;
            String strOptString5 = jSONObject.optString("PcTextColor");
            if (!C19598b.m55455u(str6)) {
                str2 = str6;
            } else if (!C19598b.m55455u(strOptString5)) {
                str2 = strOptString5;
            } else if (iM55593b == 11) {
                str2 = "#FFFFFF";
            }
            m56020o0();
            String strM55607e = this.f66240y0.m55607e(this.f66234v0.f65275j.f65325a, jSONObject.optString("PcLinksTextColor"));
            C19664v c19664v = this.f66238x0;
            if (c19664v == null || c19664v.f65370a) {
                TextView textView = this.f66217g;
                textView.setPaintFlags(textView.getPaintFlags() | 8);
                TextView textView2 = this.f66218h;
                textView2.setPaintFlags(textView2.getPaintFlags() | 8);
            }
            m56018a();
            m56027w();
            m56019l0();
            m56022q(str5, str3, str4, str, str2, strM55607e);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "Error while applying styles to Vendor details, err : " + e14.getMessage());
        }
    }

    /* renamed from: N */
    public final void m56015N(JSONObject jSONObject, @NonNull JSONObject jSONObject2) throws JSONException {
        if (C19598b.m55456w(this.f66189B0.f66266M)) {
            this.f66221k.setText(jSONObject2.optString("PCVListDataRetentionText", getString(C19617R.string.ot_vd_data_retention_title)));
            this.f66221k.setVisibility(0);
            C46023c1.m145023o0(this.f66221k, true);
            if (jSONObject == null || !jSONObject.has("stdRetention") || C19598b.m55455u(jSONObject.getString("stdRetention"))) {
                return;
            }
            String string = jSONObject.getString("stdRetention");
            if (C19598b.m55455u(string) || Integer.parseInt(string) < 0) {
                return;
            }
            this.f66222l.setVisibility(0);
            this.f66222l.setText(jSONObject2.optString("PCVListStdRetentionText", getString(C19617R.string.ot_vd_standard_data_retention)) + " (" + string + " " + jSONObject2.optString("PCenterVendorListLifespanDays") + ")");
        }
    }

    /* renamed from: U */
    public final void m56016U() {
        this.f66217g.setOnClickListener(this);
        this.f66218h.setOnClickListener(this);
        this.f66188B.setOnClickListener(this);
        this.f66193F.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.r2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                this.f66108a.m56021p(compoundButton, z14);
            }
        });
        this.f66194G.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.s2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                this.f66112a.m56013B(compoundButton, z14);
            }
        });
        this.f66193F.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.t2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f66117d.m56010o(view);
            }
        });
        this.f66194G.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f66149d.m56012y(view);
            }
        });
    }

    /* renamed from: Z */
    public final void m56017Z(@NonNull JSONObject jSONObject) throws JSONException {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        if (!this.f66192E.has("deviceStorageDisclosureUrl")) {
            this.f66241z.setVisibility(8);
            return;
        }
        this.f66235w.setVisibility(8);
        this.f66235w.setText(String.format("%s:", jSONObject.optString("PCenterVendorListDisclosure")));
        String string = this.f66192E.getString("deviceStorageDisclosureUrl");
        Context context = this.f66190C;
        boolean z14 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z14 = true;
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            sharedPreferencesC19595f = null;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        String string2 = sharedPreferences.getString("OT_IAB_PURPOSES_TRANSLATED", "");
        JSONObject jSONObject2 = new JSONObject();
        if (!C19598b.m55455u(string2)) {
            jSONObject2 = new JSONObject(string2);
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject2.has("purposes")) {
            jSONObject3 = jSONObject2.getJSONObject("purposes");
        }
        m56024s(jSONObject, string, jSONObject3);
    }

    /* renamed from: a */
    public final void m56018a() throws NumberFormatException {
        if (!C19598b.m55455u(this.f66234v0.f65270e.f65260a.f65321b)) {
            this.f66216f.setTextSize(Float.parseFloat(this.f66234v0.f65270e.f65260a.f65321b));
        }
        if (!C19598b.m55455u(this.f66234v0.f65273h.f65260a.f65321b)) {
            this.f66228r.setTextSize(Float.parseFloat(this.f66234v0.f65273h.f65260a.f65321b));
        }
        if (!C19598b.m55455u(this.f66234v0.f65274i.f65260a.f65321b)) {
            this.f66229s.setTextSize(Float.parseFloat(this.f66234v0.f65274i.f65260a.f65321b));
        }
        String str = this.f66234v0.f65275j.f65325a.f65260a.f65321b;
        if (!C19598b.m55455u(str)) {
            this.f66217g.setTextSize(Float.parseFloat(str));
            this.f66218h.setTextSize(Float.parseFloat(str));
        }
        if (!C19598b.m55455u(this.f66234v0.f65271f.f65260a.f65321b)) {
            float f14 = Float.parseFloat(this.f66234v0.f65271f.f65260a.f65321b);
            this.f66219i.setTextSize(f14);
            this.f66220j.setTextSize(f14);
            this.f66221k.setTextSize(f14);
            this.f66223m.setTextSize(f14);
            this.f66225o.setTextSize(f14);
            this.f66226p.setTextSize(f14);
            this.f66224n.setTextSize(f14);
            this.f66230t.setTextSize(f14);
            this.f66235w.setTextSize(f14);
            this.f66237x.setTextSize(f14);
        }
        if (C19598b.m55455u(this.f66234v0.f65272g.f65260a.f65321b)) {
            return;
        }
        float f15 = Float.parseFloat(this.f66234v0.f65272g.f65260a.f65321b);
        this.f66231u.setTextSize(f15);
        this.f66233v.setTextSize(f15);
        this.f66222l.setTextSize(f15);
    }

    /* renamed from: l0 */
    public final void m56019l0() {
        this.f66240y0.m55616t(this.f66216f, this.f66234v0.f65270e.f65260a, this.f66236w0);
        C19655m c19655m = this.f66234v0.f65275j.f65325a.f65260a;
        this.f66240y0.m55616t(this.f66217g, c19655m, this.f66236w0);
        this.f66240y0.m55616t(this.f66218h, c19655m, this.f66236w0);
        C19655m c19655m2 = this.f66234v0.f65271f.f65260a;
        this.f66240y0.m55616t(this.f66219i, c19655m2, this.f66236w0);
        this.f66240y0.m55616t(this.f66220j, c19655m2, this.f66236w0);
        this.f66240y0.m55616t(this.f66221k, c19655m2, this.f66236w0);
        this.f66240y0.m55616t(this.f66223m, c19655m2, this.f66236w0);
        this.f66240y0.m55616t(this.f66225o, c19655m2, this.f66236w0);
        this.f66240y0.m55616t(this.f66226p, c19655m2, this.f66236w0);
        this.f66240y0.m55616t(this.f66224n, c19655m2, this.f66236w0);
        this.f66240y0.m55616t(this.f66230t, c19655m2, this.f66236w0);
        this.f66240y0.m55616t(this.f66235w, c19655m2, this.f66236w0);
        this.f66240y0.m55616t(this.f66237x, c19655m2, this.f66236w0);
        C19655m c19655m3 = this.f66234v0.f65272g.f65260a;
        this.f66240y0.m55616t(this.f66231u, c19655m3, this.f66236w0);
        this.f66240y0.m55616t(this.f66233v, c19655m3, this.f66236w0);
        this.f66240y0.m55616t(this.f66222l, c19655m3, this.f66236w0);
        this.f66240y0.m55616t(this.f66228r, this.f66234v0.f65273h.f65260a, this.f66236w0);
        this.f66240y0.m55616t(this.f66229s, this.f66234v0.f65274i.f65260a, this.f66236w0);
    }

    /* renamed from: o0 */
    public final void m56020o0() {
        String str = this.f66234v0.f65268c;
        if (str != null && !C19598b.m55455u(str)) {
            this.f66213Z = this.f66234v0.f65268c;
        }
        String str2 = this.f66234v0.f65267b;
        if (str2 != null && !C19598b.m55455u(str2)) {
            this.f66212Y = this.f66234v0.f65267b;
        }
        String str3 = this.f66234v0.f65269d;
        if (str3 == null || C19598b.m55455u(str3)) {
            return;
        }
        this.f66232u0 = this.f66234v0.f65269d;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Context context;
        String str;
        int id4 = view.getId();
        if (id4 == C19617R.id.vendor_detail_back) {
            dismiss();
            b bVar = this.f66207T;
            if (bVar != null) {
                bVar.mo55901a();
                return;
            }
            return;
        }
        if (id4 == C19617R.id.VD_vendors_privacy_notice) {
            context = this.f66190C;
            str = this.f66214d;
        } else {
            if (id4 != C19617R.id.VD_vendors_li_privacy_notice) {
                return;
            }
            context = this.f66190C;
            str = this.f66215e;
        }
        C19598b.m55451q(context, str);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f66240y0.m55613n(getActivity(), this.f66186A);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        if (this.f66191D == null && getActivity() != null) {
            this.f66191D = new OTPublishersHeadlessSDK(getActivity());
        }
        FragmentActivity activity = getActivity();
        if (C19827c.m56039j(activity, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG)) {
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.v2
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f66153a.m56009n(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws JSONException {
        this.f66190C = getContext();
        this.f66189B0 = new C19828d();
        if (!this.f66189B0.m56053m(this.f66191D, this.f66190C, C19638j.m55593b(this.f66190C, this.f66236w0))) {
            dismiss();
            return null;
        }
        Context context = this.f66190C;
        int i14 = C19617R.layout.ot_vendors_details_fragment;
        if (new C19598b().m55460E(context)) {
            layoutInflater = layoutInflater.cloneInContext(new C35847d(context, C19617R.style.Theme_AppCompat_Light_NoActionBar));
        }
        View viewInflate = layoutInflater.inflate(i14, viewGroup, false);
        this.f66216f = (TextView) viewInflate.findViewById(C19617R.id.VD_vendor_name);
        this.f66217g = (TextView) viewInflate.findViewById(C19617R.id.VD_vendors_privacy_notice);
        this.f66218h = (TextView) viewInflate.findViewById(C19617R.id.VD_vendors_li_privacy_notice);
        this.f66202O = (RelativeLayout) viewInflate.findViewById(C19617R.id.vendor_detail_header);
        this.f66203P = (RelativeLayout) viewInflate.findViewById(C19617R.id.vendor_detail_RL);
        this.f66227q = (TextView) viewInflate.findViewById(C19617R.id.VD_page_title);
        this.f66188B = (ImageView) viewInflate.findViewById(C19617R.id.vendor_detail_back);
        this.f66193F = (SwitchCompat) viewInflate.findViewById(C19617R.id.VD_consent_switch);
        this.f66194G = (SwitchCompat) viewInflate.findViewById(C19617R.id.VD_LI_switch);
        this.f66204Q = (LinearLayout) viewInflate.findViewById(C19617R.id.vd_linearLyt);
        this.f66228r = (TextView) viewInflate.findViewById(C19617R.id.VD_consent_title);
        this.f66229s = (TextView) viewInflate.findViewById(C19617R.id.VD_LISwitch_title);
        this.f66208U = viewInflate.findViewById(C19617R.id.name_view);
        this.f66209V = viewInflate.findViewById(C19617R.id.consent_title_view);
        this.f66195H = (RecyclerView) viewInflate.findViewById(C19617R.id.vd_purpose_rv);
        this.f66196I = (RecyclerView) viewInflate.findViewById(C19617R.id.vd_declaration_rv);
        this.f66197J = (RecyclerView) viewInflate.findViewById(C19617R.id.vd_liPurpose_rv);
        this.f66198K = (RecyclerView) viewInflate.findViewById(C19617R.id.vd_feature_rv);
        this.f66199L = (RecyclerView) viewInflate.findViewById(C19617R.id.vd_spFeature_rv);
        this.f66200M = (RecyclerView) viewInflate.findViewById(C19617R.id.vd_SpPurpose_rv);
        this.f66219i = (TextView) viewInflate.findViewById(C19617R.id.VD_purpose_title);
        this.f66220j = (TextView) viewInflate.findViewById(C19617R.id.VD_declaration_title);
        this.f66221k = (TextView) viewInflate.findViewById(C19617R.id.VD_retention_title);
        this.f66222l = (TextView) viewInflate.findViewById(C19617R.id.VD_standard_retention_title);
        this.f66223m = (TextView) viewInflate.findViewById(C19617R.id.VD_LIPurpose_title);
        this.f66224n = (TextView) viewInflate.findViewById(C19617R.id.VD_Feature_title);
        this.f66226p = (TextView) viewInflate.findViewById(C19617R.id.VD_SpFeature_title);
        this.f66225o = (TextView) viewInflate.findViewById(C19617R.id.VD_SpPurpose_title);
        this.f66230t = (TextView) viewInflate.findViewById(C19617R.id.VD_lifespan_label);
        this.f66231u = (TextView) viewInflate.findViewById(C19617R.id.VD_lifespan_value);
        this.f66233v = (TextView) viewInflate.findViewById(C19617R.id.VD_lifespan_desc);
        this.f66241z = (RelativeLayout) viewInflate.findViewById(C19617R.id.disclosure_RL);
        this.f66235w = (TextView) viewInflate.findViewById(C19617R.id.VD_disclosure_title);
        this.f66201N = (RecyclerView) viewInflate.findViewById(C19617R.id.VD_disclosure_rv);
        this.f66205R = (LinearLayout) viewInflate.findViewById(C19617R.id.scrollable_content);
        this.f66187A0 = (TextView) viewInflate.findViewById(C19617R.id.view_powered_by_logo);
        this.f66237x = (TextView) viewInflate.findViewById(C19617R.id.VD_domain_used_title);
        this.f66239y = (RecyclerView) viewInflate.findViewById(C19617R.id.VD_domains_rv);
        C19827c.m56036g("VendorDetail", this.f66190C, viewInflate);
        this.f66240y0 = new C19638j();
        m56016U();
        try {
            JSONObject preferenceCenterData = this.f66191D.getPreferenceCenterData();
            m56014F(preferenceCenterData);
            String strOptString = preferenceCenterData.optString("BConsentText");
            this.f66228r.setText(strOptString);
            this.f66193F.setContentDescription(strOptString);
            String strOptString2 = preferenceCenterData.optString("BLegitInterestText");
            this.f66229s.setText(strOptString2);
            this.f66194G.setContentDescription(strOptString2);
            if (preferenceCenterData.has("PCenterViewPrivacyPolicyText")) {
                this.f66217g.setText(preferenceCenterData.getString("PCenterViewPrivacyPolicyText"));
                if (preferenceCenterData.has("PCPrivacyLinkActionAriaLabel")) {
                    C19827c.m56034e(this.f66217g, preferenceCenterData.optString("PCPrivacyLinkActionAriaLabel"));
                }
            }
            if (preferenceCenterData.has("PCIABVendorLegIntClaimText")) {
                this.f66218h.setText(preferenceCenterData.getString("PCIABVendorLegIntClaimText"));
                if (preferenceCenterData.has("PCPrivacyLinkActionAriaLabel")) {
                    C19827c.m56034e(this.f66218h, preferenceCenterData.optString("PCPrivacyLinkActionAriaLabel"));
                }
            }
            if (preferenceCenterData.has("PCenterBackText")) {
                this.f66188B.setContentDescription(preferenceCenterData.optString("PCenterBackText"));
            }
            if (getArguments() != null) {
                String string = getArguments().getString("vendorId");
                this.f66206S = string;
                JSONObject vendorDetails = this.f66191D.getVendorDetails(OTVendorListMode.IAB, string);
                this.f66192E = vendorDetails;
                if (vendorDetails != null) {
                    String string2 = vendorDetails.getString("name");
                    JSONObject jSONObjectOptJSONObject = this.f66192E.optJSONObject("dataRetention");
                    this.f66216f.setText(string2);
                    C46023c1.m145023o0(this.f66216f, true);
                    if (C19827c.m56038i(this.f66190C)) {
                        C19827c.m56031b(this.f66190C, string2, this.f66204Q, C19617R.id.VD_consent_switch);
                        C19827c.m56031b(this.f66190C, string2, this.f66204Q, C19617R.id.VD_LI_switch);
                    }
                    String str = this.f66189B0.f66266M;
                    JSONObject jSONObject = this.f66192E;
                    String strM278163a = C19598b.m55456w(str) ? C88413e.m278163a(preferenceCenterData, jSONObject, false) : jSONObject.optString("policyUrl");
                    this.f66214d = strM278163a;
                    if (C19598b.m55455u(strM278163a)) {
                        this.f66217g.setVisibility(8);
                    }
                    String strM278163a2 = C19598b.m55456w(this.f66189B0.f66266M) ? C88413e.m278163a(preferenceCenterData, this.f66192E, true) : "";
                    this.f66215e = strM278163a2;
                    if (!C19598b.m55455u(strM278163a2)) {
                        this.f66218h.setVisibility(0);
                    }
                    this.f66230t.setText(String.format("%s:", preferenceCenterData.optString("PCenterVendorListLifespan")));
                    this.f66233v.setText(preferenceCenterData.optString("PCenterVendorListNonCookieUsage"));
                    this.f66231u.setText(new C19638j().m55606d(this.f66192E.optLong("cookieMaxAgeSeconds"), preferenceCenterData));
                    m56017Z(preferenceCenterData);
                    m56025t(preferenceCenterData, jSONObjectOptJSONObject);
                    m56015N(jSONObjectOptJSONObject, preferenceCenterData);
                }
            }
            this.f66189B0.m56044d(this.f66187A0, this.f66236w0);
            return viewInflate;
        } catch (Exception e14) {
            OTLogger.m55341a(6, "VendorDetail", "error while populating Vendor Detail fields" + e14.getMessage());
            return viewInflate;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0071 A[Catch: JSONException -> 0x0084, TryCatch #0 {JSONException -> 0x0084, blocks: (B:3:0x0003, B:6:0x001b, B:12:0x0051, B:14:0x0061, B:16:0x0080, B:15:0x0071, B:7:0x002b, B:9:0x004a, B:8:0x003b), top: B:21:0x0003 }] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResume() throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            r9 = this;
            super.onResume()
            org.json.JSONObject r0 = r9.f66192E     // Catch: org.json.JSONException -> L84
            java.lang.String r1 = "consent"
            int r0 = r0.getInt(r1)     // Catch: org.json.JSONException -> L84
            org.json.JSONObject r1 = r9.f66192E     // Catch: org.json.JSONException -> L84
            java.lang.String r2 = "legIntStatus"
            int r1 = r1.getInt(r2)     // Catch: org.json.JSONException -> L84
            r2 = 0
            r3 = 1
            r4 = 8
            if (r0 == 0) goto L3b
            if (r0 == r3) goto L2b
            androidx.appcompat.widget.SwitchCompat r0 = r9.f66193F     // Catch: org.json.JSONException -> L84
            r0.setVisibility(r4)     // Catch: org.json.JSONException -> L84
            android.widget.TextView r0 = r9.f66228r     // Catch: org.json.JSONException -> L84
            r0.setVisibility(r4)     // Catch: org.json.JSONException -> L84
            android.view.View r0 = r9.f66208U     // Catch: org.json.JSONException -> L84
            r0.setVisibility(r4)     // Catch: org.json.JSONException -> L84
            goto L4d
        L2b:
            androidx.appcompat.widget.SwitchCompat r0 = r9.f66193F     // Catch: org.json.JSONException -> L84
            r0.setChecked(r3)     // Catch: org.json.JSONException -> L84
            com.onetrust.otpublishers.headless.UI.Helper.j r0 = r9.f66240y0     // Catch: org.json.JSONException -> L84
            android.content.Context r5 = r9.f66190C     // Catch: org.json.JSONException -> L84
            androidx.appcompat.widget.SwitchCompat r6 = r9.f66193F     // Catch: org.json.JSONException -> L84
            java.lang.String r7 = r9.f66232u0     // Catch: org.json.JSONException -> L84
            java.lang.String r8 = r9.f66212Y     // Catch: org.json.JSONException -> L84
            goto L4a
        L3b:
            androidx.appcompat.widget.SwitchCompat r0 = r9.f66193F     // Catch: org.json.JSONException -> L84
            r0.setChecked(r2)     // Catch: org.json.JSONException -> L84
            com.onetrust.otpublishers.headless.UI.Helper.j r0 = r9.f66240y0     // Catch: org.json.JSONException -> L84
            android.content.Context r5 = r9.f66190C     // Catch: org.json.JSONException -> L84
            androidx.appcompat.widget.SwitchCompat r6 = r9.f66193F     // Catch: org.json.JSONException -> L84
            java.lang.String r7 = r9.f66232u0     // Catch: org.json.JSONException -> L84
            java.lang.String r8 = r9.f66213Z     // Catch: org.json.JSONException -> L84
        L4a:
            r0.m55612m(r5, r6, r7, r8)     // Catch: org.json.JSONException -> L84
        L4d:
            if (r1 == 0) goto L71
            if (r1 == r3) goto L61
            androidx.appcompat.widget.SwitchCompat r0 = r9.f66194G     // Catch: org.json.JSONException -> L84
            r0.setVisibility(r4)     // Catch: org.json.JSONException -> L84
            android.widget.TextView r0 = r9.f66229s     // Catch: org.json.JSONException -> L84
            r0.setVisibility(r4)     // Catch: org.json.JSONException -> L84
            android.view.View r9 = r9.f66209V     // Catch: org.json.JSONException -> L84
            r9.setVisibility(r4)     // Catch: org.json.JSONException -> L84
            return
        L61:
            androidx.appcompat.widget.SwitchCompat r0 = r9.f66194G     // Catch: org.json.JSONException -> L84
            r0.setChecked(r3)     // Catch: org.json.JSONException -> L84
            com.onetrust.otpublishers.headless.UI.Helper.j r0 = r9.f66240y0     // Catch: org.json.JSONException -> L84
            android.content.Context r1 = r9.f66190C     // Catch: org.json.JSONException -> L84
            androidx.appcompat.widget.SwitchCompat r2 = r9.f66194G     // Catch: org.json.JSONException -> L84
            java.lang.String r3 = r9.f66232u0     // Catch: org.json.JSONException -> L84
            java.lang.String r9 = r9.f66212Y     // Catch: org.json.JSONException -> L84
            goto L80
        L71:
            androidx.appcompat.widget.SwitchCompat r0 = r9.f66194G     // Catch: org.json.JSONException -> L84
            r0.setChecked(r2)     // Catch: org.json.JSONException -> L84
            com.onetrust.otpublishers.headless.UI.Helper.j r0 = r9.f66240y0     // Catch: org.json.JSONException -> L84
            android.content.Context r1 = r9.f66190C     // Catch: org.json.JSONException -> L84
            androidx.appcompat.widget.SwitchCompat r2 = r9.f66194G     // Catch: org.json.JSONException -> L84
            java.lang.String r3 = r9.f66232u0     // Catch: org.json.JSONException -> L84
            java.lang.String r9 = r9.f66213Z     // Catch: org.json.JSONException -> L84
        L80:
            r0.m55612m(r1, r2, r3, r9)     // Catch: org.json.JSONException -> L84
            return
        L84:
            r9 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "error while setting toggle values"
            r0.append(r1)
            java.lang.String r9 = r9.getMessage()
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r0 = 6
            java.lang.String r1 = "VendorDetail"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r0, r1, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19821y2.onResume():void");
    }

    /* renamed from: p */
    public final /* synthetic */ void m56021p(CompoundButton compoundButton, boolean z14) {
        Context context;
        SwitchCompat switchCompat;
        String str;
        String str2;
        this.f66191D.updateVendorConsent(OTVendorListMode.IAB, this.f66206S, z14);
        C19638j c19638j = this.f66240y0;
        if (z14) {
            context = this.f66190C;
            switchCompat = this.f66193F;
            str = this.f66232u0;
            str2 = this.f66212Y;
        } else {
            context = this.f66190C;
            switchCompat = this.f66193F;
            str = this.f66232u0;
            str2 = this.f66213Z;
        }
        c19638j.m55612m(context, switchCompat, str, str2);
    }

    /* renamed from: q */
    public final void m56022q(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull String str5, @NonNull String str6) {
        this.f66216f.setTextColor(Color.parseColor(this.f66211X));
        this.f66227q.setTextColor(Color.parseColor(this.f66211X));
        this.f66228r.setTextColor(Color.parseColor(str2));
        this.f66229s.setTextColor(Color.parseColor(str3));
        this.f66203P.setBackgroundColor(Color.parseColor(str));
        this.f66202O.setBackgroundColor(Color.parseColor(str));
        this.f66205R.setBackgroundColor(Color.parseColor(str));
        this.f66204Q.setBackgroundColor(Color.parseColor(str));
        this.f66188B.setColorFilter(Color.parseColor(str5), PorterDuff.Mode.SRC_IN);
        this.f66217g.setTextColor(Color.parseColor(str6));
        this.f66218h.setTextColor(Color.parseColor(str6));
        this.f66219i.setTextColor(Color.parseColor(str4));
        this.f66220j.setTextColor(Color.parseColor(str4));
        this.f66221k.setTextColor(Color.parseColor(str4));
        this.f66225o.setTextColor(Color.parseColor(str4));
        this.f66226p.setTextColor(Color.parseColor(str4));
        this.f66224n.setTextColor(Color.parseColor(str4));
        this.f66223m.setTextColor(Color.parseColor(str4));
        this.f66230t.setTextColor(Color.parseColor(str4));
        this.f66233v.setTextColor(Color.parseColor(this.f66210W));
        this.f66222l.setTextColor(Color.parseColor(this.f66210W));
        this.f66231u.setTextColor(Color.parseColor(this.f66210W));
        this.f66235w.setTextColor(Color.parseColor(str4));
        this.f66237x.setTextColor(Color.parseColor(str4));
    }

    /* renamed from: r */
    public final void m56023r(@NonNull JSONObject jSONObject) {
        C19643c c19643c = this.f66234v0.f65270e;
        this.f66211X = !C19598b.m55455u(c19643c.f65262c) ? c19643c.f65262c : jSONObject.optString("PcTextColor");
        C19643c c19643c2 = this.f66234v0.f65272g;
        this.f66210W = !C19598b.m55455u(c19643c2.f65262c) ? c19643c2.f65262c : jSONObject.optString("PcTextColor");
    }

    /* renamed from: s */
    public final void m56024s(@NonNull final JSONObject jSONObject, String str, final JSONObject jSONObject2) {
        a aVar = new a() { // from class: com.onetrust.otpublishers.headless.UI.fragment.w2
            @Override // com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19821y2.a
            /* renamed from: a */
            public final void mo55994a(JSONObject jSONObject3) throws JSONException {
                this.f66158a.m56026u(jSONObject2, jSONObject, jSONObject3);
            }
        };
        OTLogger.m55341a(3, "NetworkRequestHandler", "IAB Vendor Disclosure API called ");
        ((InterfaceC19578a) new Retrofit.Builder().baseUrl("https://geolocation.1trust.app/").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(InterfaceC19578a.class)).m55356a(str).enqueue(new C19587j(new C19584g(this.f66190C), new JSONObject[1], aVar));
    }

    /* renamed from: t */
    public final void m56025t(@NonNull JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = null;
        if (this.f66192E.getJSONArray("purposes").length() > 0) {
            this.f66219i.setVisibility(0);
            TextView textView = this.f66219i;
            textView.setText(jSONObject.optString("BConsentPurposesText", getString(C19617R.string.ot_vd_purposes_consent_title)));
            C46023c1.m145023o0(textView, true);
            this.f66195H.setVisibility(0);
            this.f66195H.setLayoutManager(new LinearLayoutManager(this.f66190C));
            this.f66195H.setAdapter(new C19689j0(this.f66192E.getJSONArray("purposes"), this.f66210W, this.f66234v0, this.f66236w0, OTVendorListMode.IAB, (jSONObject2 == null || !jSONObject2.has("purposes")) ? null : jSONObject2.getJSONObject("purposes"), jSONObject.optString("PCenterVendorListLifespanDays", "Days")));
            this.f66195H.setNestedScrollingEnabled(false);
        }
        if (this.f66192E.getJSONArray("legIntPurposes").length() > 0) {
            this.f66223m.setVisibility(0);
            TextView textView2 = this.f66223m;
            textView2.setText(jSONObject.optString("BLegitimateInterestPurposesText", getString(C19617R.string.ot_vd_LIPurposes_consent_title)));
            C46023c1.m145023o0(textView2, true);
            this.f66197J.setVisibility(0);
            this.f66197J.setLayoutManager(new LinearLayoutManager(this.f66190C));
            this.f66197J.setAdapter(new C19689j0(this.f66192E.getJSONArray("legIntPurposes"), this.f66210W, this.f66234v0, this.f66236w0, OTVendorListMode.IAB, null, null));
            this.f66197J.setNestedScrollingEnabled(false);
        }
        if (this.f66192E.getJSONArray("features").length() > 0) {
            this.f66224n.setVisibility(0);
            TextView textView3 = this.f66224n;
            textView3.setText(jSONObject.optString("BFeaturesText", getString(C19617R.string.ot_vd_feature_consent_title)));
            C46023c1.m145023o0(textView3, true);
            this.f66198K.setVisibility(0);
            this.f66198K.setLayoutManager(new LinearLayoutManager(this.f66190C));
            this.f66198K.setAdapter(new C19689j0(this.f66192E.getJSONArray("features"), this.f66210W, this.f66234v0, this.f66236w0, OTVendorListMode.IAB, null, null));
            this.f66198K.setNestedScrollingEnabled(false);
        }
        if (this.f66192E.getJSONArray("specialFeatures").length() > 0) {
            this.f66226p.setVisibility(0);
            TextView textView4 = this.f66226p;
            textView4.setText(jSONObject.optString("BSpecialFeaturesText", getString(C19617R.string.ot_vd_SpFeature_consent_title)));
            C46023c1.m145023o0(textView4, true);
            this.f66199L.setVisibility(0);
            this.f66199L.setLayoutManager(new LinearLayoutManager(this.f66190C));
            this.f66199L.setAdapter(new C19689j0(this.f66192E.getJSONArray("specialFeatures"), this.f66210W, this.f66234v0, this.f66236w0, OTVendorListMode.IAB, null, null));
            this.f66199L.setNestedScrollingEnabled(false);
        }
        if (this.f66192E.getJSONArray("specialPurposes").length() > 0) {
            this.f66225o.setVisibility(0);
            TextView textView5 = this.f66225o;
            textView5.setText(jSONObject.optString("BSpecialPurposesText", getString(C19617R.string.ot_vd_SpPurposes_consent_title)));
            C46023c1.m145023o0(textView5, true);
            this.f66200M.setVisibility(0);
            this.f66200M.setLayoutManager(new LinearLayoutManager(this.f66190C));
            if (jSONObject2 != null && jSONObject2.has("purposes")) {
                jSONObject3 = jSONObject2.getJSONObject("specialPurposes");
            }
            this.f66200M.setAdapter(new C19689j0(this.f66192E.getJSONArray("specialPurposes"), this.f66210W, this.f66234v0, this.f66236w0, OTVendorListMode.IAB, jSONObject3, jSONObject.optString("PCenterVendorListLifespanDays", "Days")));
            this.f66200M.setNestedScrollingEnabled(false);
        }
        if (this.f66192E.getJSONArray("dataDeclaration").length() > 0) {
            this.f66220j.setText(jSONObject.optString("PCVListDataDeclarationText", getString(C19617R.string.ot_vd_data_declaration_title)));
            this.f66220j.setVisibility(0);
            C46023c1.m145023o0(this.f66220j, true);
            this.f66196I.setVisibility(0);
            this.f66196I.setLayoutManager(new LinearLayoutManager(this.f66190C));
            this.f66196I.setAdapter(new C19689j0(this.f66192E.getJSONArray("dataDeclaration"), this.f66210W, this.f66234v0, this.f66236w0, OTVendorListMode.IAB, null, null));
            this.f66196I.setNestedScrollingEnabled(false);
        }
    }

    /* renamed from: u */
    public final void m56026u(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        C19693l0 c19693l0 = new C19693l0(jSONObject3, this.f66191D, this.f66234v0, jSONObject, this.f66236w0);
        try {
            if (C19596a.m55428d(jSONObject3)) {
                this.f66241z.setVisibility(8);
            }
            if (!C19596a.m55428d(jSONObject3) && jSONObject3.has("disclosures") && jSONObject3.getJSONArray("disclosures").length() > 0) {
                this.f66241z.setVisibility(0);
                this.f66235w.setVisibility(0);
                this.f66201N.setLayoutManager(new LinearLayoutManager(this.f66190C));
                this.f66201N.setAdapter(c19693l0);
            }
            JSONArray jSONArray = new JSONArray();
            if (jSONObject3.has("domains")) {
                jSONArray = jSONObject3.getJSONArray("domains");
            }
            if (C19596a.m55427c(jSONArray)) {
                return;
            }
            this.f66241z.setVisibility(0);
            this.f66237x.setVisibility(0);
            this.f66237x.setText(jSONObject2.optString("PCVLSDomainsUsed"));
            C19695m0 c19695m0 = new C19695m0(jSONArray, jSONObject2, this.f66234v0, this.f66236w0);
            this.f66239y.setLayoutManager(new LinearLayoutManager(this.f66190C));
            this.f66239y.setAdapter(c19695m0);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "VendorDetail", "showVendorDisclosureDetails: " + e14);
        }
    }

    /* renamed from: w */
    public final void m56027w() {
        C19638j.m55600u(this.f66216f, this.f66234v0.f65270e.f65261b);
        C19638j.m55600u(this.f66228r, this.f66234v0.f65273h.f65261b);
        C19638j.m55600u(this.f66229s, this.f66234v0.f65274i.f65261b);
        String str = this.f66234v0.f65271f.f65261b;
        C19638j.m55600u(this.f66219i, str);
        C19638j.m55600u(this.f66220j, str);
        C19638j.m55600u(this.f66221k, str);
        C19638j.m55600u(this.f66224n, str);
        C19638j.m55600u(this.f66226p, str);
        C19638j.m55600u(this.f66225o, str);
        C19638j.m55600u(this.f66223m, str);
        C19638j.m55600u(this.f66230t, str);
        C19638j.m55600u(this.f66235w, str);
        C19638j.m55600u(this.f66237x, str);
        String str2 = this.f66234v0.f65272g.f65261b;
        C19638j.m55600u(this.f66231u, str2);
        C19638j.m55600u(this.f66233v, str2);
    }
}
