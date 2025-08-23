package ar3;

import android.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.widget.C3772c;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.offline.events.ConstantsKt;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Event.C19541a;
import com.onetrust.otpublishers.headless.Internal.Event.C19542b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19657o;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19666x;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import com.onetrust.otpublishers.headless.qrcode.OTQRCodeUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p330j.C35847d;
import yq3.C85964j;
import zq3.C88410b;
import zq3.C88411c;

/* renamed from: ar3.f */
/* loaded from: classes11.dex */
public class ViewOnKeyListenerC5140f extends Fragment implements C85964j.a, View.OnKeyListener, View.OnFocusChangeListener {

    /* renamed from: A */
    public a f27899A;

    /* renamed from: B */
    public boolean f27900B;

    /* renamed from: C */
    public C85964j f27901C;

    /* renamed from: D */
    public View f27902D;

    /* renamed from: E */
    public C88411c f27903E;

    /* renamed from: F */
    public CardView f27904F;

    /* renamed from: G */
    public CardView f27905G;

    /* renamed from: H */
    public CardView f27906H;

    /* renamed from: I */
    public CardView f27907I;

    /* renamed from: J */
    public CardView f27908J;

    /* renamed from: K */
    public LinearLayout f27909K;

    /* renamed from: L */
    public LinearLayout f27910L;

    /* renamed from: M */
    public LinearLayout f27911M;

    /* renamed from: N */
    public LinearLayout f27912N;

    /* renamed from: O */
    public LinearLayout f27913O;

    /* renamed from: P */
    public TextView f27914P;

    /* renamed from: Q */
    public TextView f27915Q;

    /* renamed from: R */
    public TextView f27916R;

    /* renamed from: S */
    public RelativeLayout f27917S;

    /* renamed from: T */
    public TextView f27918T;

    /* renamed from: U */
    public CheckBox f27919U;

    /* renamed from: V */
    public CheckBox f27920V;

    /* renamed from: W */
    public CheckBox f27921W;

    /* renamed from: X */
    public CheckBox f27922X;

    /* renamed from: Y */
    public boolean f27923Y = true;

    /* renamed from: Z */
    public boolean f27924Z = true;

    /* renamed from: d */
    public TextView f27925d;

    /* renamed from: e */
    public TextView f27926e;

    /* renamed from: f */
    public TextView f27927f;

    /* renamed from: g */
    public TextView f27928g;

    /* renamed from: h */
    public TextView f27929h;

    /* renamed from: i */
    public RecyclerView f27930i;

    /* renamed from: j */
    public Context f27931j;

    /* renamed from: k */
    public LinearLayout f27932k;

    /* renamed from: l */
    public LinearLayout f27933l;

    /* renamed from: m */
    public TextView f27934m;

    /* renamed from: n */
    public OTPublishersHeadlessSDK f27935n;

    /* renamed from: o */
    public TextView f27936o;

    /* renamed from: p */
    public TextView f27937p;

    /* renamed from: q */
    public TextView f27938q;

    /* renamed from: r */
    public TextView f27939r;

    /* renamed from: s */
    public TextView f27940s;

    /* renamed from: t */
    public View f27941t;

    /* renamed from: u */
    public Button f27942u;

    /* renamed from: u0 */
    public String f27943u0;

    /* renamed from: v */
    public Button f27944v;

    /* renamed from: v0 */
    public ImageView f27945v0;

    /* renamed from: w */
    public TextView f27946w;

    /* renamed from: w0 */
    public LinearLayout f27947w0;

    /* renamed from: x */
    public JSONObject f27948x;

    /* renamed from: x0 */
    public TextView f27949x0;

    /* renamed from: y */
    public LinearLayout f27950y;

    /* renamed from: y0 */
    public View f27951y0;

    /* renamed from: z */
    public C19541a f27952z;

    /* renamed from: ar3.f$a */
    public interface a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m24169e(CompoundButton compoundButton, boolean z14) throws JSONException {
        String strOptString = this.f27948x.optString("CustomGroupId");
        this.f27935n.updatePurposeLegitInterest(strOptString, z14);
        m24176o(z14, strOptString, 11);
        if (this.f27948x.has("SubGroups") && C19598b.m55455u(this.f27948x.optString("Parent")) && this.f27924Z) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f27935n;
            JSONObject jSONObject = this.f27948x;
            for (int i14 = 0; i14 < jSONObject.getJSONArray("SubGroups").length(); i14++) {
                try {
                    oTPublishersHeadlessSDK.updatePurposeLegitInterest(jSONObject.getJSONArray("SubGroups").getJSONObject(i14).optString("CustomGroupId"), z14);
                } catch (Exception e14) {
                    OTLogger.m55341a(6, "OneTrust", "error while updating subgroup LI status on TV, err : " + e14.getMessage());
                }
            }
        }
        C85964j c85964j = this.f27901C;
        if (c85964j != null) {
            c85964j.notifyDataSetChanged();
        }
        this.f27924Z = true;
    }

    @Override // yq3.C85964j.a
    /* renamed from: a */
    public void mo24141a() {
        ((ViewOnKeyListenerC5150p) this.f27899A).m24214a(24);
    }

    /* renamed from: d */
    public final void m24170d(@NonNull View view) {
        this.f27925d = (TextView) view.findViewById(C19617R.id.tv_category_title);
        this.f27926e = (TextView) view.findViewById(C19617R.id.tv_category_desc);
        this.f27932k = (LinearLayout) view.findViewById(C19617R.id.group_status_on);
        this.f27933l = (LinearLayout) view.findViewById(C19617R.id.group_status_off);
        this.f27946w = (TextView) view.findViewById(C19617R.id.tv_vl_desc);
        this.f27930i = (RecyclerView) view.findViewById(C19617R.id.tv_subgroup_list);
        this.f27927f = (TextView) view.findViewById(C19617R.id.subgroup_list_title);
        this.f27902D = view.findViewById(C19617R.id.ot_grp_dtl_sg_div);
        this.f27950y = (LinearLayout) view.findViewById(C19617R.id.tv_grp_detail_lyt);
        this.f27904F = (CardView) view.findViewById(C19617R.id.tv_sg_card_on);
        this.f27905G = (CardView) view.findViewById(C19617R.id.tv_sg_card_off);
        this.f27921W = (CheckBox) view.findViewById(C19617R.id.tv_consent_on_cb);
        this.f27922X = (CheckBox) view.findViewById(C19617R.id.tv_consent_off_cb);
        this.f27930i.setHasFixedSize(true);
        this.f27930i.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f27904F.setOnKeyListener(this);
        this.f27905G.setOnKeyListener(this);
        this.f27904F.setOnFocusChangeListener(this);
        this.f27905G.setOnFocusChangeListener(this);
        this.f27928g = (TextView) view.findViewById(C19617R.id.group_status_on_tv);
        this.f27929h = (TextView) view.findViewById(C19617R.id.group_status_off_tv);
        this.f27934m = (TextView) view.findViewById(C19617R.id.ot_iab_legal_desc_tv);
        this.f27918T = (TextView) view.findViewById(C19617R.id.always_active_status_iab);
        this.f27919U = (CheckBox) view.findViewById(C19617R.id.tv_consent_cb);
        this.f27920V = (CheckBox) view.findViewById(C19617R.id.tv_li_cb);
        this.f27912N = (LinearLayout) view.findViewById(C19617R.id.tv_dsid_layout);
        this.f27936o = (TextView) view.findViewById(C19617R.id.tv_dsid_title);
        this.f27937p = (TextView) view.findViewById(C19617R.id.tv_dsid);
        this.f27938q = (TextView) view.findViewById(C19617R.id.tv_timestamp_title);
        this.f27939r = (TextView) view.findViewById(C19617R.id.tv_timestamp);
        this.f27940s = (TextView) view.findViewById(C19617R.id.tv_dsid_description);
        this.f27941t = view.findViewById(C19617R.id.tv_dsid_divider);
        this.f27913O = (LinearLayout) view.findViewById(C19617R.id.tv_partners_layout);
        this.f27942u = (Button) view.findViewById(C19617R.id.tv_btn_iab_vendor);
        this.f27944v = (Button) view.findViewById(C19617R.id.tv_btn_google_vendor);
        this.f27920V.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ar3.e
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) throws JSONException {
                this.f27862a.m24169e(compoundButton, z14);
            }
        });
        this.f27906H = (CardView) view.findViewById(C19617R.id.card_list_of_partners);
        this.f27907I = (CardView) view.findViewById(C19617R.id.card_list_of_policy_link);
        this.f27909K = (LinearLayout) view.findViewById(C19617R.id.list_of_partners_lyt);
        this.f27910L = (LinearLayout) view.findViewById(C19617R.id.list_of_policy_link_layout);
        this.f27914P = (TextView) view.findViewById(C19617R.id.list_of_partners_tv);
        this.f27915Q = (TextView) view.findViewById(C19617R.id.list_of_policy_link_tv);
        this.f27908J = (CardView) view.findViewById(C19617R.id.card_list_of_sdks);
        this.f27911M = (LinearLayout) view.findViewById(C19617R.id.list_of_sdks_lyt);
        this.f27916R = (TextView) view.findViewById(C19617R.id.list_of_sdks_tv);
        this.f27917S = (RelativeLayout) view.findViewById(C19617R.id.ot_tv_pc_detail_parent_lyt);
        this.f27906H.setOnKeyListener(this);
        this.f27906H.setOnFocusChangeListener(this);
        this.f27907I.setOnKeyListener(this);
        this.f27907I.setOnFocusChangeListener(this);
        this.f27908J.setOnKeyListener(this);
        this.f27908J.setOnFocusChangeListener(this);
        this.f27934m.setOnKeyListener(this);
        this.f27926e.setOnKeyListener(this);
        this.f27925d.setOnKeyListener(this);
        this.f27942u.setOnKeyListener(this);
        this.f27942u.setOnFocusChangeListener(this);
        this.f27944v.setOnFocusChangeListener(this);
        this.f27944v.setOnKeyListener(this);
        this.f27946w.setOnKeyListener(this);
        this.f27947w0 = (LinearLayout) view.findViewById(C19617R.id.tv_qr_code);
        this.f27945v0 = (ImageView) view.findViewById(C19617R.id.qrcode_img_tv);
        this.f27949x0 = (TextView) view.findViewById(C19617R.id.tv_qr_code_text);
        this.f27951y0 = view.findViewById(C19617R.id.ot_qr_code_tv_div);
        this.f27945v0.setOnKeyListener(this);
        this.f27949x0.setOnKeyListener(this);
    }

    /* renamed from: f */
    public final void m24171f(@NonNull TextView textView, @NonNull C19643c c19643c) {
        textView.setText(c19643c.f65264e);
        textView.setTextColor(Color.parseColor(this.f27903E.m278152r()));
        textView.setVisibility(c19643c.f65265f);
    }

    /* renamed from: g */
    public final void m24172g(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        C3772c.m16594d(this.f27919U, new ColorStateList(iArr, iArr2));
        C3772c.m16594d(this.f27921W, new ColorStateList(iArr, iArr2));
        this.f27918T.setTextColor(Color.parseColor(str));
        this.f27928g.setTextColor(Color.parseColor(str));
        this.f27932k.setBackgroundColor(Color.parseColor(str2));
        C19636h.m55582e(this.f27928g, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        r6.f27935n.updatePurposeConsent(r0, true);
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m24173h(boolean r7) {
        /*
            r6 = this;
            org.json.JSONObject r0 = r6.f27948x
            java.lang.String r1 = "CustomGroupId"
            java.lang.String r0 = r0.optString(r1)
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r0)
            if (r0 != 0) goto L8c
            org.json.JSONObject r0 = r6.f27948x
            java.lang.String r0 = r0.optString(r1)
            r1 = 0
            r6.f27923Y = r1
            r2 = 1
            if (r7 != 0) goto L20
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r7 = r6.f27935n
            r7.updatePurposeConsent(r0, r1)
            goto L72
        L20:
            zq3.c r7 = zq3.C88411c.m278137o()     // Catch: org.json.JSONException -> L4f
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r3 = r6.f27935n     // Catch: org.json.JSONException -> L4f
            org.json.JSONObject r7 = r7.f365958c     // Catch: org.json.JSONException -> L4f
            org.json.JSONArray r4 = r7.names()     // Catch: org.json.JSONException -> L4f
            java.lang.String r4 = r4.toString()     // Catch: org.json.JSONException -> L4f
            boolean r4 = r4.contains(r0)     // Catch: org.json.JSONException -> L4f
            if (r4 == 0) goto L72
            org.json.JSONArray r7 = r7.optJSONArray(r0)     // Catch: org.json.JSONException -> L4f
            r4 = r1
        L3b:
            int r5 = r7.length()     // Catch: org.json.JSONException -> L4f
            if (r4 >= r5) goto L51
            java.lang.String r5 = r7.getString(r4)     // Catch: org.json.JSONException -> L4f
            int r5 = r3.getPurposeConsentLocal(r5)     // Catch: org.json.JSONException -> L4f
            if (r5 != 0) goto L4c
            goto L72
        L4c:
            int r4 = r4 + 1
            goto L3b
        L4f:
            r7 = move-exception
            goto L57
        L51:
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r7 = r6.f27935n     // Catch: org.json.JSONException -> L4f
            r7.updatePurposeConsent(r0, r2)     // Catch: org.json.JSONException -> L4f
            goto L72
        L57:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "error while updating parent category status on TV, err: "
            r3.append(r4)
            java.lang.String r7 = r7.getMessage()
            r3.append(r7)
            java.lang.String r7 = r3.toString()
            r3 = 6
            java.lang.String r4 = "OneTrust"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r3, r4, r7)
        L72:
            zq3.c r7 = r6.f27903E
            boolean r7 = r7.m278154t()
            if (r7 == 0) goto L89
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r7 = r6.f27935n
            int r7 = r7.getPurposeConsentLocal(r0)
            if (r7 != r2) goto L83
            r1 = r2
        L83:
            android.widget.CheckBox r6 = r6.f27919U
            r6.setChecked(r1)
            goto L8c
        L89:
            r6.m24182u()
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ar3.ViewOnKeyListenerC5140f.m24173h(boolean):void");
    }

    /* renamed from: m */
    public final void m24174m(boolean z14, C19648f c19648f, CardView cardView, LinearLayout linearLayout, TextView textView) {
        String strM278152r;
        if (z14) {
            cardView.setElevation(6.0f);
            if (C19598b.m55455u(c19648f.f65306i) || C19598b.m55455u(c19648f.f65307j)) {
                return;
            }
            linearLayout.setBackgroundColor(Color.parseColor(c19648f.f65306i));
            strM278152r = c19648f.f65307j;
        } else {
            cardView.setElevation(1.0f);
            linearLayout.setBackgroundColor(Color.parseColor(this.f27943u0));
            strM278152r = this.f27903E.m278152r();
        }
        textView.setTextColor(Color.parseColor(strM278152r));
    }

    /* renamed from: n */
    public final void m24175n(boolean z14, @NonNull String str) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z15;
        if (this.f27948x.optBoolean("IsIabPurpose")) {
            return;
        }
        Context contextRequireContext = requireContext();
        new JSONObject();
        SharedPreferences sharedPreferences = contextRequireContext.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(contextRequireContext, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(contextRequireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z15 = true;
        } else {
            sharedPreferencesC19595f = null;
            z15 = false;
        }
        if (z15) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        new C19594e(contextRequireContext);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f27935n;
        String string = sharedPreferences.getString("OTT_INTERNAL_SDK_GROUP_MAP", "");
        JSONArray jSONArray = new JSONArray();
        if (!C19598b.m55455u(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.has(str)) {
                    jSONArray = new JSONArray(jSONObject.get(str).toString());
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "SdkListHelper", "Error while fetching Sdks by group : " + e14.getMessage());
            }
        }
        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
            try {
                oTPublishersHeadlessSDK.updateSDKConsentStatus(jSONArray.get(i14).toString(), z14);
            } catch (JSONException e15) {
                OTLogger.m55341a(6, "SdkListHelper", "Error while Updating consent of SDK " + e15.getMessage());
            }
        }
    }

    /* renamed from: o */
    public final void m24176o(boolean z14, @NonNull String str, int i14) {
        C19542b c19542b = new C19542b(i14);
        c19542b.f64777b = str;
        c19542b.f64778c = z14 ? 1 : 0;
        C19541a c19541a = this.f27952z;
        if (c19541a != null) {
            c19541a.m55080a(c19542b);
        } else {
            OTLogger.m55341a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f27931j = getContext();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.f27931j;
        int i14 = C19617R.layout.ot_pc_groupdetail_tv;
        if (new C19598b().m55460E(context)) {
            layoutInflater = layoutInflater.cloneInContext(new C35847d(context, C19617R.style.Theme_AppCompat_Light_NoActionBar));
        }
        View viewInflate = layoutInflater.inflate(i14, viewGroup, false);
        m24170d(viewInflate);
        m24177p();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z14) {
        ViewOnKeyListenerC5140f viewOnKeyListenerC5140f;
        boolean z15;
        if (view.getId() == C19617R.id.tv_sg_card_on) {
            if (z14) {
                C19648f c19648f = this.f27903E.f365966k.f65424y;
                m24172g(c19648f.f65307j, c19648f.f65306i);
                this.f27904F.setCardElevation(6.0f);
            } else {
                m24172g(this.f27903E.m278152r(), this.f27943u0);
                this.f27904F.setCardElevation(1.0f);
            }
        }
        if (view.getId() == C19617R.id.tv_sg_card_off) {
            if (z14) {
                C19648f c19648f2 = this.f27903E.f365966k.f65424y;
                m24178q(c19648f2.f65307j, c19648f2.f65306i);
                this.f27905G.setCardElevation(6.0f);
            } else {
                m24178q(this.f27903E.m278152r(), this.f27943u0);
                this.f27905G.setCardElevation(1.0f);
            }
        }
        if (view.getId() == C19617R.id.card_list_of_partners) {
            m24174m(z14, this.f27903E.f365966k.f65424y, this.f27906H, this.f27909K, this.f27914P);
            viewOnKeyListenerC5140f = this;
            z15 = z14;
        } else {
            viewOnKeyListenerC5140f = this;
            z15 = z14;
        }
        if (view.getId() == C19617R.id.card_list_of_policy_link) {
            viewOnKeyListenerC5140f.m24174m(z15, viewOnKeyListenerC5140f.f27903E.f365966k.f65424y, viewOnKeyListenerC5140f.f27907I, viewOnKeyListenerC5140f.f27910L, viewOnKeyListenerC5140f.f27915Q);
        }
        if (view.getId() == C19617R.id.card_list_of_sdks) {
            viewOnKeyListenerC5140f.m24174m(z15, viewOnKeyListenerC5140f.f27903E.f365966k.f65424y, viewOnKeyListenerC5140f.f27908J, viewOnKeyListenerC5140f.f27911M, viewOnKeyListenerC5140f.f27916R);
        }
        if (view.getId() == C19617R.id.tv_btn_google_vendor) {
            C19636h.m55589l(z15, viewOnKeyListenerC5140f.f27944v, viewOnKeyListenerC5140f.f27903E.f365966k.f65424y);
        }
        if (view.getId() == C19617R.id.tv_btn_iab_vendor) {
            C19636h.m55589l(z15, viewOnKeyListenerC5140f.f27942u, viewOnKeyListenerC5140f.f27903E.f365966k.f65424y);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i14, KeyEvent keyEvent) {
        if (this.f27903E.m278154t()) {
            if (view.getId() == C19617R.id.tv_sg_card_on && C19636h.m55580a(i14, keyEvent) == 21) {
                boolean z14 = !this.f27919U.isChecked();
                this.f27919U.setChecked(z14);
                m24181t(z14);
            } else if (view.getId() == C19617R.id.tv_sg_card_off && C19636h.m55580a(i14, keyEvent) == 21) {
                this.f27920V.setChecked(!r0.isChecked());
            }
        } else if (view.getId() == C19617R.id.tv_sg_card_on && C19636h.m55580a(i14, keyEvent) == 21) {
            if (!this.f27921W.isChecked()) {
                m24181t(true);
                this.f27921W.setChecked(true);
                this.f27922X.setChecked(false);
            }
        } else if (view.getId() == C19617R.id.tv_sg_card_off && C19636h.m55580a(i14, keyEvent) == 21 && !this.f27922X.isChecked()) {
            m24181t(false);
            this.f27921W.setChecked(false);
            this.f27922X.setChecked(true);
        }
        if (view.getId() == C19617R.id.card_list_of_partners && C19636h.m55580a(i14, keyEvent) == 21) {
            HashMap map = new HashMap();
            if (!this.f27948x.optString("Type").equals("IAB2_STACK") && !this.f27948x.optString("Type").equals("IAB2V2_STACK")) {
                map.put(this.f27948x.optString("CustomGroupId"), this.f27948x.optString("Type"));
            }
            JSONArray jSONArrayM278138v = C88411c.m278138v(this.f27948x);
            if (jSONArrayM278138v != null) {
                for (int i15 = 0; i15 < jSONArrayM278138v.length(); i15++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayM278138v.optJSONObject(i15);
                    if (jSONObjectOptJSONObject.optBoolean("IsIabPurpose")) {
                        map.put(jSONObjectOptJSONObject.optString("CustomGroupId"), jSONObjectOptJSONObject.optString("Type"));
                    }
                }
            }
            ((ViewOnKeyListenerC5150p) this.f27899A).m24220m(map);
        }
        if (view.getId() == C19617R.id.card_list_of_policy_link && C19636h.m55580a(i14, keyEvent) == 21) {
            ((ViewOnKeyListenerC5150p) this.f27899A).m24215a(this.f27948x, false, true);
        }
        if (i14 == 4 && keyEvent.getAction() == 1) {
            ((ViewOnKeyListenerC5150p) this.f27899A).m24214a(1);
        }
        if (C19636h.m55580a(i14, keyEvent) == 24 || (view.getId() == C19617R.id.qrcode_img_tv && C19636h.m55580a(i14, keyEvent) == 24)) {
            ((ViewOnKeyListenerC5150p) this.f27899A).m24214a(24);
            return true;
        }
        if (view.getId() == C19617R.id.ot_iab_legal_desc_tv && C19636h.m55580a(i14, keyEvent) == 24) {
            ((ViewOnKeyListenerC5150p) this.f27899A).m24214a(24);
        }
        if (view.getId() == C19617R.id.tv_category_desc && C19636h.m55580a(i14, keyEvent) == 24) {
            ((ViewOnKeyListenerC5150p) this.f27899A).m24214a(24);
        }
        if (view.getId() == C19617R.id.tv_category_title && C19636h.m55580a(i14, keyEvent) == 24) {
            ((ViewOnKeyListenerC5150p) this.f27899A).m24214a(24);
        }
        if (view.getId() == C19617R.id.tv_btn_google_vendor && C19636h.m55580a(i14, keyEvent) == 21) {
            ((ViewOnKeyListenerC5150p) this.f27899A).m24214a(18);
        }
        if (view.getId() == C19617R.id.tv_btn_iab_vendor && C19636h.m55580a(i14, keyEvent) == 21) {
            ((ViewOnKeyListenerC5150p) this.f27899A).m24214a(17);
        }
        if (view.getId() == C19617R.id.card_list_of_sdks && C19636h.m55580a(i14, keyEvent) == 21) {
            ArrayList arrayList = new ArrayList();
            if (!C19596a.m55427c(this.f27948x.optJSONArray("FirstPartyCookies"))) {
                arrayList.add(this.f27948x.optString("CustomGroupId"));
            }
            JSONArray jSONArrayM278138v2 = C88411c.m278138v(this.f27948x);
            if (jSONArrayM278138v2 != null) {
                for (int i16 = 0; i16 < jSONArrayM278138v2.length(); i16++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayM278138v2.optJSONObject(i16);
                    if (!jSONObjectOptJSONObject2.optBoolean("IsIabPurpose") && jSONObjectOptJSONObject2.optBoolean("ShowSDKListLink")) {
                        arrayList.add(jSONObjectOptJSONObject2.optString("CustomGroupId"));
                    }
                }
            }
            ((ViewOnKeyListenerC5150p) this.f27899A).m24219h(arrayList);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, int] */
    /* renamed from: p */
    public final void m24177p() {
        String str;
        String str2;
        int i14;
        ?? r122;
        int i15;
        String str3;
        SharedPreferencesC19595f sharedPreferencesC19595f;
        JSONObject jSONObject;
        boolean z14;
        SharedPreferencesC19595f sharedPreferencesC19595f2;
        C19638j c19638j = new C19638j();
        this.f27903E = C88411c.m278137o();
        C88410b c88410bM278130b = C88410b.m278130b();
        Context context = this.f27931j;
        TextView textView = this.f27925d;
        JSONObject jSONObject2 = this.f27948x;
        c19638j.m55611l(context, textView, jSONObject2.optString(C19598b.m55455u(jSONObject2.optString("GroupNameOTT")) ? "GroupName" : "GroupNameOTT"));
        this.f27928g.setText(c88410bM278130b.f365934b);
        this.f27929h.setText(c88410bM278130b.f365935c);
        this.f27934m.setVisibility(this.f27903E.m278151q(this.f27948x));
        c19638j.m55611l(this.f27931j, this.f27934m, C88411c.m278136n(this.f27948x));
        this.f27914P.setText(this.f27903E.f365966k.f65392E.f65325a.f65264e);
        this.f27915Q.setText(this.f27903E.f365972q);
        if (C19598b.m55455u(C88411c.m278135l(this.f27948x))) {
            this.f27926e.setVisibility(8);
        } else {
            c19638j.m55611l(this.f27931j, this.f27926e, C88411c.m278135l(this.f27948x));
        }
        C88411c c88411c = this.f27903E;
        this.f27943u0 = new C19636h().m55590c(c88411c.m278148k());
        String strM278152r = c88411c.m278152r();
        this.f27926e.setTextColor(Color.parseColor(strM278152r));
        this.f27925d.setTextColor(Color.parseColor(strM278152r));
        this.f27950y.setBackgroundColor(Color.parseColor(c88411c.m278148k()));
        this.f27902D.setBackgroundColor(Color.parseColor(strM278152r));
        this.f27927f.setTextColor(Color.parseColor(strM278152r));
        this.f27934m.setTextColor(Color.parseColor(strM278152r));
        m24174m(false, c88411c.f365966k.f65424y, this.f27906H, this.f27909K, this.f27914P);
        m24174m(false, c88411c.f365966k.f65424y, this.f27907I, this.f27910L, this.f27915Q);
        m24172g(strM278152r, this.f27943u0);
        m24178q(strM278152r, this.f27943u0);
        this.f27904F.setCardElevation(1.0f);
        this.f27905G.setCardElevation(1.0f);
        m24182u();
        if (this.f27948x.optBoolean("IS_PARTNERS_LINK")) {
            this.f27904F.setVisibility(8);
            this.f27905G.setVisibility(8);
            this.f27912N.setVisibility(8);
            this.f27913O.setVisibility(0);
            this.f27942u.setText(this.f27903E.f365967l);
            C19638j c19638j2 = new C19638j();
            Context context2 = getContext();
            TextView textView2 = this.f27946w;
            String str4 = this.f27903E.f365969n;
            if (str4 == null) {
                str4 = "";
            }
            c19638j2.m55611l(context2, textView2, str4);
            this.f27946w.setTextColor(Color.parseColor(this.f27903E.m278152r()));
            Context context3 = getContext();
            SharedPreferences sharedPreferences = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (C19573z.m55339y(context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                sharedPreferencesC19595f2 = new SharedPreferencesC19595f(context3, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z14 = true;
            } else {
                z14 = false;
                sharedPreferencesC19595f2 = null;
            }
            if (z14) {
                sharedPreferences = sharedPreferencesC19595f2;
            }
            if (sharedPreferences.getBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", false)) {
                this.f27944v.setVisibility(0);
                this.f27944v.setText(this.f27903E.f365968m);
            }
            C19636h.m55586i(false, this.f27903E.f365966k.f65424y, this.f27942u);
            C19636h.m55586i(false, this.f27903E.f365966k.f65424y, this.f27944v);
            if (C19598b.m55455u(this.f27903E.f365966k.f65424y.f65301d)) {
                this.f27942u.setMinHeight(70);
                this.f27942u.setMinimumHeight(70);
                this.f27944v.setMinHeight(70);
                this.f27944v.setMinimumHeight(70);
            } else {
                this.f27942u.setMinHeight(0);
                this.f27942u.setMinimumHeight(0);
                this.f27944v.setMinHeight(0);
                this.f27944v.setMinimumHeight(0);
                this.f27942u.setPadding(15, 5, 15, 5);
                this.f27944v.setPadding(15, 5, 15, 5);
            }
            str = "";
            str2 = "IsIabPurpose";
            r122 = 0;
            i14 = 1;
        } else if (this.f27948x.optBoolean("isAlertNotice")) {
            str = "";
            str2 = "IsIabPurpose";
            boolean z15 = false;
            i14 = 1;
            this.f27904F.setVisibility(8);
            this.f27905G.setVisibility(8);
            C19666x c19666x = this.f27903E.f365966k;
            if (Boolean.parseBoolean(c19666x.f65396I)) {
                m24171f(this.f27936o, c19666x.f65412m);
                m24171f(this.f27937p, c19666x.f65413n);
                m24171f(this.f27938q, c19666x.f65414o);
                m24171f(this.f27939r, c19666x.f65415p);
                m24171f(this.f27940s, c19666x.f65417r);
                this.f27941t.setBackgroundColor(Color.parseColor(this.f27903E.m278152r()));
            } else {
                this.f27912N.setVisibility(8);
            }
            C19657o c19657o = this.f27903E.f365966k.f65391D;
            String str5 = c19657o.f65326b;
            C19643c c19643c = c19657o.f65325a;
            String str6 = c19643c.f65264e;
            boolean zM55628a = c19643c.m55628a();
            if (!C19598b.m55455u(str5) && zM55628a && C19827c.m56039j(getActivity(), OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG)) {
                this.f27947w0.setVisibility(0);
                try {
                    OTQRCodeUtils.m56138b(str5, getActivity(), this.f27903E.m278148k(), this.f27903E.m278152r(), this.f27945v0, false);
                    this.f27949x0.setText(str6);
                    this.f27949x0.setTextColor(Color.parseColor(this.f27903E.m278152r()));
                    this.f27951y0.setBackgroundColor(Color.parseColor(this.f27903E.m278152r()));
                    r122 = z15;
                } catch (Exception e14) {
                    OTLogger.m55341a(6, "OneTrust", "Exception while rendering QR code," + e14);
                    r122 = z15;
                }
            } else {
                this.f27947w0.setVisibility(8);
                r122 = z15;
            }
        } else {
            this.f27912N.setVisibility(8);
            this.f27904F.setVisibility(this.f27903E.m278155u(this.f27948x));
            this.f27905G.setVisibility(this.f27903E.m278155u(this.f27948x));
            if (this.f27948x.optBoolean("IsIabPurpose")) {
                this.f27904F.setVisibility(this.f27948x.optBoolean("HasConsentOptOut") ? 0 : 8);
                this.f27905G.setVisibility(this.f27948x.optBoolean("HasLegIntOptOut") ? 0 : 8);
            }
            this.f27908J.setVisibility(this.f27903E.m278153s(this.f27948x));
            this.f27916R.setText(this.f27903E.f365966k.f65393F.f65325a.f65264e);
            r122 = 0;
            str2 = "IsIabPurpose";
            str = "";
            i14 = 1;
            m24174m(false, this.f27903E.f365966k.f65424y, this.f27908J, this.f27911M, this.f27916R);
        }
        String str7 = str2;
        this.f27906H.setVisibility(this.f27948x.optBoolean(str7) ? r122 : 8);
        this.f27907I.setVisibility((this.f27948x.optBoolean(str7) && C19638j.m55603z(this.f27948x)) ? r122 : 8);
        if (!this.f27948x.optString(ConstantsKt.STATUS).contains("always")) {
            if (this.f27903E.m278154t() && !this.f27948x.optBoolean("isAlertNotice")) {
                OTLogger.m55341a(3, "TVPCDetail", "Showing Consent Toggle UI");
                this.f27921W.setVisibility(8);
                this.f27922X.setVisibility(8);
                this.f27928g.setText(this.f27903E.m278142c(!this.f27948x.optBoolean(str7)));
                this.f27929h.setText(this.f27903E.f365964i);
                int purposeLegitInterestLocal = this.f27935n.getPurposeLegitInterestLocal(this.f27948x.optString("CustomGroupId"));
                int iM278140a = this.f27903E.m278140a(purposeLegitInterestLocal);
                this.f27905G.setVisibility(iM278140a);
                this.f27920V.setVisibility(iM278140a);
                this.f27919U.setVisibility(r122);
                if (iM278140a == 0) {
                    i15 = i14;
                    this.f27920V.setChecked(purposeLegitInterestLocal == i15 ? i15 : r122);
                } else {
                    i15 = i14;
                }
                this.f27919U.setChecked(this.f27935n.getPurposeConsentLocal(this.f27948x.optString("CustomGroupId")) == i15 ? i15 : r122);
            }
            this.f27927f.setVisibility(8);
            this.f27902D.setVisibility(this.f27906H.getVisibility());
            if (!this.f27900B || C88411c.m278139w(this.f27948x)) {
            }
            Context context4 = this.f27931j;
            SharedPreferences sharedPreferences2 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", r122);
            if (C19573z.m55339y(new C19593d(context4, "OTT_DEFAULT_USER", r122).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), r122)) {
                str3 = str;
                sharedPreferencesC19595f = new SharedPreferencesC19595f(context4, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", str3));
            } else {
                str3 = str;
                i15 = r122;
                sharedPreferencesC19595f = null;
            }
            if (i15 != 0) {
                sharedPreferences2 = sharedPreferencesC19595f;
            }
            String string = sharedPreferences2.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", str3);
            OTLogger.m55341a(3, "IAB2V2Flow", "Getting vendorCountForCategoryString = " + string);
            if (C19598b.m55455u(string)) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException e15) {
                    OTLogger.m55341a(6, "OTSPUtils", "Error on getting vendor count for categories : " + e15.getMessage());
                }
            }
            JSONObject jSONObject3 = jSONObject;
            JSONArray jSONArrayOptJSONArray = this.f27948x.optJSONArray("SubGroups");
            Objects.requireNonNull(jSONArrayOptJSONArray);
            C85964j c85964j = new C85964j(jSONArrayOptJSONArray, this.f27931j, this.f27935n, this, jSONObject3);
            this.f27901C = c85964j;
            this.f27930i.setAdapter(c85964j);
            this.f27927f.setText(c88410bM278130b.f365936d);
            this.f27927f.setVisibility(r122);
            this.f27902D.setVisibility(r122);
            return;
        }
        if (!this.f27948x.optBoolean("isAlertNotice")) {
            this.f27904F.setVisibility(r122);
        }
        String strM278141b = this.f27903E.m278141b();
        if (this.f27903E.m278154t()) {
            this.f27928g.setText(this.f27903E.m278142c(!this.f27948x.optBoolean(str7)));
            this.f27918T.setVisibility(r122);
            this.f27918T.setText(strM278141b);
        } else {
            this.f27928g.setText(strM278141b);
            m24182u();
        }
        this.f27921W.setVisibility(8);
        if (C19598b.m55455u(strM278141b)) {
            this.f27904F.setVisibility(8);
        }
        i15 = i14;
        this.f27927f.setVisibility(8);
        this.f27902D.setVisibility(this.f27906H.getVisibility());
        if (this.f27900B) {
        }
    }

    /* renamed from: q */
    public final void m24178q(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        C3772c.m16594d(this.f27920V, new ColorStateList(iArr, iArr2));
        C3772c.m16594d(this.f27922X, new ColorStateList(iArr, iArr2));
        this.f27929h.setTextColor(Color.parseColor(str));
        this.f27933l.setBackgroundColor(Color.parseColor(str2));
        C19636h.m55582e(this.f27929h, str);
    }

    /* renamed from: r */
    public void m24179r(boolean z14) {
        if (C19598b.m55455u(this.f27948x.optString("CustomGroupId"))) {
            return;
        }
        String strOptString = this.f27948x.optString("CustomGroupId");
        this.f27924Z = false;
        if (z14) {
            try {
                if (C88411c.m278137o().m278147i(strOptString, this.f27935n)) {
                    this.f27935n.updatePurposeLegitInterest(strOptString, true);
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OneTrust", "error while updating parent LI status on TV, err: " + e14.getMessage());
            }
        } else {
            this.f27935n.updatePurposeLegitInterest(strOptString, false);
        }
        this.f27920V.setChecked(this.f27935n.getPurposeLegitInterestLocal(strOptString) == 1);
    }

    /* renamed from: s */
    public void m24180s() {
        View view;
        if (this.f27948x.optBoolean("IS_PARTNERS_LINK")) {
            view = this.f27942u;
        } else if (this.f27904F.getVisibility() == 0) {
            view = this.f27904F;
        } else if (this.f27905G.getVisibility() == 0) {
            view = this.f27905G;
        } else if (this.f27926e.getVisibility() != 0) {
            return;
        } else {
            view = this.f27926e;
        }
        view.requestFocus();
    }

    /* renamed from: t */
    public final void m24181t(boolean z14) {
        String strOptString = this.f27948x.optString("CustomGroupId");
        this.f27935n.updatePurposeConsent(strOptString, z14);
        m24176o(z14, strOptString, 7);
        m24175n(z14, strOptString);
        if (this.f27948x.has("SubGroups") && C19598b.m55455u(this.f27948x.optString("Parent")) && this.f27923Y) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f27935n;
            JSONObject jSONObject = this.f27948x;
            for (int i14 = 0; i14 < jSONObject.getJSONArray("SubGroups").length(); i14++) {
                try {
                    String strOptString2 = jSONObject.getJSONArray("SubGroups").getJSONObject(i14).optString("CustomGroupId");
                    oTPublishersHeadlessSDK.updatePurposeConsent(strOptString2, z14);
                    m24175n(z14, strOptString2);
                } catch (Exception e14) {
                    OTLogger.m55341a(6, "OneTrust", "error while updating subgroup status on TV, err : " + e14.getMessage());
                }
            }
        }
        C85964j c85964j = this.f27901C;
        if (c85964j != null) {
            c85964j.notifyDataSetChanged();
        }
        this.f27923Y = true;
    }

    /* renamed from: u */
    public final void m24182u() {
        CheckBox checkBox;
        if (this.f27935n.getPurposeConsentLocal(this.f27948x.optString("CustomGroupId")) == 1) {
            this.f27921W.setChecked(true);
            checkBox = this.f27922X;
        } else {
            this.f27922X.setChecked(true);
            checkBox = this.f27921W;
        }
        checkBox.setChecked(false);
    }

    @Override // yq3.C85964j.a
    /* renamed from: a */
    public void mo24142a(JSONObject jSONObject, boolean z14, boolean z15) {
        ((ViewOnKeyListenerC5150p) this.f27899A).m24215a(jSONObject, z14, z15);
    }
}
