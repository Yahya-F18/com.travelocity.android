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
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.widget.C3772c;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.offline.events.ConstantsKt;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Event.C19541a;
import com.onetrust.otpublishers.headless.Internal.Event.C19542b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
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

/* renamed from: ar3.m */
/* loaded from: classes11.dex */
public class ViewOnKeyListenerC5147m extends Fragment implements C85964j.a, View.OnKeyListener, View.OnFocusChangeListener {

    /* renamed from: A */
    public CheckBox f27971A;

    /* renamed from: B */
    public CheckBox f27972B;

    /* renamed from: C */
    public CheckBox f27973C;

    /* renamed from: D */
    public ImageView f27974D;

    /* renamed from: E */
    public int f27975E;

    /* renamed from: F */
    public CardView f27976F;

    /* renamed from: G */
    public CardView f27977G;

    /* renamed from: H */
    public LinearLayout f27978H;

    /* renamed from: I */
    public LinearLayout f27979I;

    /* renamed from: J */
    public TextView f27980J;

    /* renamed from: K */
    public TextView f27981K;

    /* renamed from: L */
    public CardView f27982L;

    /* renamed from: M */
    public LinearLayout f27983M;

    /* renamed from: N */
    public TextView f27984N;

    /* renamed from: O */
    public String f27985O;

    /* renamed from: d */
    public TextView f27986d;

    /* renamed from: e */
    public TextView f27987e;

    /* renamed from: f */
    public TextView f27988f;

    /* renamed from: g */
    public TextView f27989g;

    /* renamed from: h */
    public TextView f27990h;

    /* renamed from: i */
    public RecyclerView f27991i;

    /* renamed from: j */
    public Context f27992j;

    /* renamed from: k */
    public LinearLayout f27993k;

    /* renamed from: l */
    public LinearLayout f27994l;

    /* renamed from: m */
    public TextView f27995m;

    /* renamed from: n */
    public OTPublishersHeadlessSDK f27996n;

    /* renamed from: o */
    public JSONObject f27997o;

    /* renamed from: p */
    public LinearLayout f27998p;

    /* renamed from: q */
    public C19541a f27999q;

    /* renamed from: r */
    public a f28000r;

    /* renamed from: s */
    public boolean f28001s;

    /* renamed from: t */
    public C85964j f28002t;

    /* renamed from: u */
    public View f28003u;

    /* renamed from: v */
    public C88411c f28004v;

    /* renamed from: w */
    public CardView f28005w;

    /* renamed from: x */
    public CardView f28006x;

    /* renamed from: y */
    public TextView f28007y;

    /* renamed from: z */
    public CheckBox f28008z;

    /* renamed from: ar3.m$a */
    public interface a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m24200f(CompoundButton compoundButton, boolean z14) {
        this.f27975E = this.f27975E > 1 ? 3 : 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m24201p(CompoundButton compoundButton, boolean z14) throws JSONException {
        String strOptString = this.f27997o.optString("CustomGroupId");
        this.f27996n.updatePurposeLegitInterest(strOptString, z14);
        m24206n(z14, strOptString, 11);
        if (this.f27997o.has("SubGroups") && C19598b.m55455u(this.f27997o.optString("Parent"))) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f27996n;
            JSONObject jSONObject = this.f27997o;
            for (int i14 = 0; i14 < jSONObject.getJSONArray("SubGroups").length(); i14++) {
                try {
                    oTPublishersHeadlessSDK.updatePurposeLegitInterest(jSONObject.getJSONArray("SubGroups").getJSONObject(i14).optString("CustomGroupId"), z14);
                } catch (Exception e14) {
                    OTLogger.m55341a(6, "OneTrust", "error while updating subgroup LI status on TV, err : " + e14.getMessage());
                }
            }
        } else if (!this.f27997o.has("SubGroups") && !C19598b.m55455u(this.f27997o.optString("Parent"))) {
            String strOptString2 = this.f27997o.optString("Parent");
            if (z14) {
                try {
                    if (C88411c.m278137o().m278147i(strOptString2, this.f27996n)) {
                        this.f27996n.updatePurposeLegitInterest(strOptString2, true);
                    }
                } catch (JSONException e15) {
                    OTLogger.m55341a(6, "OneTrust", "error while updating parent LI status on TV, err: " + e15.getMessage());
                }
            } else {
                this.f27996n.updatePurposeLegitInterest(strOptString2, false);
            }
        }
        C85964j c85964j = this.f28002t;
        if (c85964j != null) {
            c85964j.notifyDataSetChanged();
        }
        int i15 = this.f27975E;
        int i16 = 2;
        if (i15 != 0 && i15 != 2) {
            i16 = 3;
        }
        this.f27975E = i16;
    }

    @Override // yq3.C85964j.a
    /* renamed from: a */
    public void mo24141a() {
    }

    /* renamed from: e */
    public final void m24202e(@NonNull View view) {
        this.f27986d = (TextView) view.findViewById(C19617R.id.tv_category_title);
        this.f27987e = (TextView) view.findViewById(C19617R.id.tv_category_desc);
        this.f27993k = (LinearLayout) view.findViewById(C19617R.id.group_status_on);
        this.f27994l = (LinearLayout) view.findViewById(C19617R.id.group_status_off);
        this.f27991i = (RecyclerView) view.findViewById(C19617R.id.tv_subgroup_list);
        this.f27988f = (TextView) view.findViewById(C19617R.id.subgroup_list_title);
        this.f28003u = view.findViewById(C19617R.id.ot_grp_dtl_sg_div);
        this.f27998p = (LinearLayout) view.findViewById(C19617R.id.tv_grp_detail_lyt);
        this.f28005w = (CardView) view.findViewById(C19617R.id.tv_sg_card_on);
        this.f28006x = (CardView) view.findViewById(C19617R.id.tv_sg_card_off);
        this.f27972B = (CheckBox) view.findViewById(C19617R.id.tv_consent_on_sg_cb);
        this.f27973C = (CheckBox) view.findViewById(C19617R.id.tv_consent_off_sg_cb);
        this.f27989g = (TextView) view.findViewById(C19617R.id.group_status_on_tv);
        this.f27990h = (TextView) view.findViewById(C19617R.id.group_status_off_tv);
        this.f27995m = (TextView) view.findViewById(C19617R.id.ot_iab_legal_desc_tv);
        this.f28007y = (TextView) view.findViewById(C19617R.id.always_active_status_iab);
        this.f28008z = (CheckBox) view.findViewById(C19617R.id.tv_consent_cb);
        this.f27971A = (CheckBox) view.findViewById(C19617R.id.tv_li_cb);
        this.f27974D = (ImageView) view.findViewById(C19617R.id.tv_sub_grp_back);
        this.f27991i.setHasFixedSize(true);
        this.f27991i.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f28005w.setOnKeyListener(this);
        this.f28006x.setOnKeyListener(this);
        this.f28005w.setOnFocusChangeListener(this);
        this.f28006x.setOnFocusChangeListener(this);
        this.f27974D.setOnKeyListener(this);
        this.f27995m.setOnKeyListener(this);
        this.f27974D.setOnFocusChangeListener(this);
        this.f27982L = (CardView) view.findViewById(C19617R.id.card_list_of_sdks_sg);
        this.f27983M = (LinearLayout) view.findViewById(C19617R.id.list_of_sdks_lyt_sg);
        this.f27984N = (TextView) view.findViewById(C19617R.id.list_of_sdks_sg_tv);
        this.f28008z.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ar3.k
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                this.f27969a.m24200f(compoundButton, z14);
            }
        });
        this.f27971A.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ar3.l
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) throws JSONException {
                this.f27970a.m24201p(compoundButton, z14);
            }
        });
        this.f27976F = (CardView) view.findViewById(C19617R.id.card_list_of_partners);
        this.f27978H = (LinearLayout) view.findViewById(C19617R.id.list_of_partners_lyt);
        this.f27980J = (TextView) view.findViewById(C19617R.id.list_of_partners_tv);
        this.f27977G = (CardView) view.findViewById(C19617R.id.card_list_of_policy_link);
        this.f27979I = (LinearLayout) view.findViewById(C19617R.id.list_of_policy_link_layout);
        this.f27981K = (TextView) view.findViewById(C19617R.id.list_of_policy_link_tv);
        this.f27976F.setOnKeyListener(this);
        this.f27976F.setOnFocusChangeListener(this);
        this.f27977G.setOnKeyListener(this);
        this.f27977G.setOnFocusChangeListener(this);
        this.f27982L.setOnKeyListener(this);
        this.f27982L.setOnFocusChangeListener(this);
    }

    /* renamed from: g */
    public final void m24203g(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        C3772c.m16594d(this.f28008z, new ColorStateList(iArr, iArr2));
        C3772c.m16594d(this.f27972B, new ColorStateList(iArr, iArr2));
        this.f28007y.setTextColor(Color.parseColor(str));
        this.f27989g.setTextColor(Color.parseColor(str));
        this.f27993k.setBackgroundColor(Color.parseColor(str2));
        C19636h.m55582e(this.f27989g, str);
    }

    /* renamed from: h */
    public final void m24204h(boolean z14) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z15;
        String strOptString = this.f27997o.optString("CustomGroupId");
        m24206n(z14, strOptString, 7);
        this.f27996n.updatePurposeConsent(strOptString, z14);
        if (this.f27997o.optBoolean("IsIabPurpose")) {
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
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f27996n;
        String string = sharedPreferences.getString("OTT_INTERNAL_SDK_GROUP_MAP", "");
        JSONArray jSONArray = new JSONArray();
        if (!C19598b.m55455u(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.has(strOptString)) {
                    jSONArray = new JSONArray(jSONObject.get(strOptString).toString());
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

    /* renamed from: m */
    public final void m24205m(boolean z14, C19648f c19648f, CardView cardView, LinearLayout linearLayout, TextView textView) {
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
            linearLayout.setBackgroundColor(Color.parseColor(this.f27985O));
            strM278152r = this.f28004v.m278152r();
        }
        textView.setTextColor(Color.parseColor(strM278152r));
    }

    /* renamed from: n */
    public final void m24206n(boolean z14, @NonNull String str, int i14) {
        C19542b c19542b = new C19542b(i14);
        c19542b.f64777b = str;
        c19542b.f64778c = z14 ? 1 : 0;
        C19541a c19541a = this.f27999q;
        if (c19541a != null) {
            c19541a.m55080a(c19542b);
        } else {
            OTLogger.m55341a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    /* renamed from: o */
    public final void m24207o() {
        ImageView imageView;
        int i14;
        SharedPreferencesC19595f sharedPreferencesC19595f;
        JSONObject jSONObject;
        C19638j c19638j = new C19638j();
        this.f28004v = C88411c.m278137o();
        C88410b c88410bM278130b = C88410b.m278130b();
        Context context = this.f27992j;
        TextView textView = this.f27986d;
        JSONObject jSONObject2 = this.f27997o;
        c19638j.m55611l(context, textView, jSONObject2.optString(C19598b.m55455u(jSONObject2.optString("GroupNameOTT")) ? "GroupName" : "GroupNameOTT"));
        this.f27989g.setText(c88410bM278130b.f365934b);
        this.f27990h.setText(c88410bM278130b.f365935c);
        this.f27995m.setVisibility(this.f28004v.m278151q(this.f27997o));
        c19638j.m55611l(this.f27992j, this.f27995m, C88411c.m278136n(this.f27997o));
        this.f27980J.setText(this.f28004v.f365966k.f65392E.f65325a.f65264e);
        this.f27981K.setText(this.f28004v.f365972q);
        this.f27974D.setVisibility(0);
        if (C19598b.m55455u(C88411c.m278135l(this.f27997o))) {
            this.f27987e.setVisibility(8);
        } else {
            c19638j.m55611l(this.f27992j, this.f27987e, C88411c.m278135l(this.f27997o));
        }
        C88411c c88411c = this.f28004v;
        this.f27985O = new C19636h().m55590c(c88411c.m278148k());
        String strM278152r = c88411c.m278152r();
        this.f27987e.setTextColor(Color.parseColor(strM278152r));
        this.f27986d.setTextColor(Color.parseColor(strM278152r));
        this.f27998p.setBackgroundColor(Color.parseColor(c88411c.m278148k()));
        this.f28003u.setBackgroundColor(Color.parseColor(strM278152r));
        this.f27988f.setTextColor(Color.parseColor(strM278152r));
        this.f27995m.setTextColor(Color.parseColor(strM278152r));
        m24205m(false, c88411c.f365966k.f65424y, this.f27976F, this.f27978H, this.f27980J);
        m24205m(false, c88411c.f365966k.f65424y, this.f27977G, this.f27979I, this.f27981K);
        m24203g(strM278152r, this.f27985O);
        m24208q(strM278152r, this.f27985O);
        this.f28005w.setCardElevation(1.0f);
        this.f28006x.setCardElevation(1.0f);
        C19636h.m55587j(false, c88411c.f365966k.f65424y, this.f27974D);
        m24210s();
        this.f28005w.setVisibility(this.f28004v.m278155u(this.f27997o));
        this.f28006x.setVisibility(this.f28004v.m278155u(this.f27997o));
        if (this.f27997o.optBoolean("IsIabPurpose")) {
            this.f28005w.setVisibility(this.f27997o.optBoolean("HasConsentOptOut") ? 0 : 8);
            this.f28006x.setVisibility(this.f27997o.optBoolean("HasLegIntOptOut") ? 0 : 8);
        }
        if (this.f28005w.getVisibility() == 0) {
            imageView = this.f27974D;
            i14 = C19617R.id.tv_sg_card_on;
        } else {
            imageView = this.f27974D;
            i14 = C19617R.id.tv_category_desc;
        }
        imageView.setNextFocusDownId(i14);
        this.f27976F.setVisibility(this.f27997o.optBoolean("IsIabPurpose") ? 0 : 8);
        this.f27977G.setVisibility((this.f27997o.optBoolean("IsIabPurpose") && C19638j.m55603z(this.f27997o)) ? 0 : 8);
        this.f27982L.setVisibility(this.f28004v.m278153s(this.f27997o));
        this.f27984N.setText(this.f28004v.f365966k.f65393F.f65325a.f65264e);
        m24205m(false, this.f28004v.f365966k.f65424y, this.f27982L, this.f27983M, this.f27984N);
        boolean z14 = true;
        if (this.f27997o.optString(ConstantsKt.STATUS).contains("always")) {
            if (!this.f27997o.optBoolean("isAlertNotice")) {
                this.f28005w.setVisibility(0);
            }
            String strM278141b = this.f28004v.m278141b();
            if (this.f28004v.m278154t()) {
                this.f27989g.setText(this.f28004v.m278142c(!this.f27997o.optBoolean("IsIabPurpose")));
                this.f28007y.setVisibility(0);
                this.f28007y.setText(strM278141b);
            } else {
                this.f27989g.setText(strM278141b);
                m24210s();
            }
            this.f27972B.setVisibility(8);
            if (C19598b.m55455u(strM278141b)) {
                this.f28005w.setVisibility(8);
            }
        } else if (this.f28004v.m278154t()) {
            OTLogger.m55341a(3, "TVPCDetail", "Showing Consent Toggle UI");
            this.f27972B.setVisibility(8);
            this.f27973C.setVisibility(8);
            this.f27989g.setText(this.f28004v.m278142c(!this.f27997o.optBoolean("IsIabPurpose")));
            this.f27990h.setText(this.f28004v.f365964i);
            int purposeLegitInterestLocal = this.f27996n.getPurposeLegitInterestLocal(this.f27997o.optString("CustomGroupId"));
            int iM278140a = this.f28004v.m278140a(purposeLegitInterestLocal);
            this.f28006x.setVisibility(iM278140a);
            this.f27971A.setVisibility(iM278140a);
            this.f28008z.setVisibility(0);
            if (iM278140a == 0) {
                this.f27971A.setChecked(purposeLegitInterestLocal == 1);
            }
            this.f28008z.setChecked(this.f27996n.getPurposeConsentLocal(this.f27997o.optString("CustomGroupId")) == 1);
        }
        this.f27988f.setVisibility(8);
        this.f28003u.setVisibility(this.f27976F.getVisibility());
        this.f28003u.setVisibility(this.f27977G.getVisibility());
        if (this.f28001s || C88411c.m278139w(this.f27997o)) {
            return;
        }
        Context context2 = this.f27992j;
        SharedPreferences sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context2, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            sharedPreferencesC19595f = null;
            z14 = false;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        String string = sharedPreferences.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
        OTLogger.m55341a(3, "IAB2V2Flow", "Getting vendorCountForCategoryString = " + string);
        if (C19598b.m55455u(string)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OTSPUtils", "Error on getting vendor count for categories : " + e14.getMessage());
            }
        }
        JSONObject jSONObject3 = jSONObject;
        JSONArray jSONArrayOptJSONArray = this.f27997o.optJSONArray("SubGroups");
        Objects.requireNonNull(jSONArrayOptJSONArray);
        C85964j c85964j = new C85964j(jSONArrayOptJSONArray, this.f27992j, this.f27996n, this, jSONObject3);
        this.f28002t = c85964j;
        this.f27991i.setAdapter(c85964j);
        this.f27988f.setText(c88410bM278130b.f365936d);
        this.f27988f.setVisibility(0);
        this.f28003u.setVisibility(this.f28006x.getVisibility());
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f27992j = getContext();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.f27992j;
        int i14 = C19617R.layout.ot_pc_subgroupdetail_tv;
        if (new C19598b().m55460E(context)) {
            layoutInflater = layoutInflater.cloneInContext(new C35847d(context, C19617R.style.Theme_AppCompat_Light_NoActionBar));
        }
        View viewInflate = layoutInflater.inflate(i14, viewGroup, false);
        m24202e(viewInflate);
        m24207o();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z14) {
        ViewOnKeyListenerC5147m viewOnKeyListenerC5147m;
        boolean z15;
        if (view.getId() == C19617R.id.tv_sg_card_on) {
            if (z14) {
                C19648f c19648f = this.f28004v.f365966k.f65424y;
                m24203g(c19648f.f65307j, c19648f.f65306i);
                this.f28005w.setCardElevation(6.0f);
            } else {
                m24203g(this.f28004v.m278152r(), this.f27985O);
                this.f28005w.setCardElevation(1.0f);
            }
        }
        if (view.getId() == C19617R.id.tv_sg_card_off) {
            if (z14) {
                C19648f c19648f2 = this.f28004v.f365966k.f65424y;
                m24208q(c19648f2.f65307j, c19648f2.f65306i);
                this.f28006x.setCardElevation(6.0f);
            } else {
                m24208q(this.f28004v.m278152r(), this.f27985O);
                this.f28006x.setCardElevation(1.0f);
            }
        }
        if (view.getId() == C19617R.id.card_list_of_partners) {
            m24205m(z14, this.f28004v.f365966k.f65424y, this.f27976F, this.f27978H, this.f27980J);
            viewOnKeyListenerC5147m = this;
            z15 = z14;
        } else {
            viewOnKeyListenerC5147m = this;
            z15 = z14;
        }
        if (view.getId() == C19617R.id.card_list_of_policy_link) {
            viewOnKeyListenerC5147m.m24205m(z15, viewOnKeyListenerC5147m.f28004v.f365966k.f65424y, viewOnKeyListenerC5147m.f27977G, viewOnKeyListenerC5147m.f27979I, viewOnKeyListenerC5147m.f27981K);
        }
        if (view.getId() == C19617R.id.card_list_of_sdks_sg) {
            viewOnKeyListenerC5147m.m24205m(z15, viewOnKeyListenerC5147m.f28004v.f365966k.f65424y, viewOnKeyListenerC5147m.f27982L, viewOnKeyListenerC5147m.f27983M, viewOnKeyListenerC5147m.f27984N);
        }
        if (view.getId() == C19617R.id.tv_sub_grp_back) {
            C19636h.m55587j(z15, viewOnKeyListenerC5147m.f28004v.f365966k.f65424y, viewOnKeyListenerC5147m.f27974D);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i14, KeyEvent keyEvent) {
        if (this.f28004v.m278154t()) {
            if (view.getId() == C19617R.id.tv_sg_card_on && C19636h.m55580a(i14, keyEvent) == 21) {
                boolean z14 = !this.f28008z.isChecked();
                this.f28008z.setChecked(z14);
                m24204h(z14);
            } else if (view.getId() == C19617R.id.tv_sg_card_off && C19636h.m55580a(i14, keyEvent) == 21) {
                this.f27971A.setChecked(!r0.isChecked());
            }
        } else if (view.getId() == C19617R.id.tv_sg_card_on && C19636h.m55580a(i14, keyEvent) == 21) {
            if (!this.f27972B.isChecked()) {
                m24204h(true);
                this.f27972B.setChecked(true);
                this.f27973C.setChecked(false);
                this.f27975E = 1;
            }
        } else if (view.getId() == C19617R.id.tv_sg_card_off && C19636h.m55580a(i14, keyEvent) == 21 && !this.f27973C.isChecked()) {
            m24204h(false);
            this.f27972B.setChecked(false);
            this.f27973C.setChecked(true);
            this.f27975E = 1;
        }
        if (view.getId() == C19617R.id.card_list_of_partners && C19636h.m55580a(i14, keyEvent) == 21) {
            HashMap map = new HashMap();
            map.put(this.f27997o.optString("CustomGroupId"), this.f27997o.optString("Type"));
            ((ViewOnKeyListenerC5150p) this.f28000r).m24220m(map);
        }
        if (view.getId() == C19617R.id.card_list_of_policy_link && C19636h.m55580a(i14, keyEvent) == 21) {
            ((ViewOnKeyListenerC5150p) this.f28000r).m24215a(this.f27997o, true, true);
        }
        if (view.getId() == C19617R.id.tv_sub_grp_back && C19636h.m55580a(i14, keyEvent) == 21) {
            ((ViewOnKeyListenerC5150p) this.f28000r).m24217f(this.f27975E, this.f27996n.getPurposeConsentLocal(this.f27997o.optString("CustomGroupId")) == 1, this.f27996n.getPurposeLegitInterestLocal(this.f27997o.optString("CustomGroupId")) == 1);
        }
        if (view.getId() == C19617R.id.ot_iab_legal_desc_tv && keyEvent.getKeyCode() == 20) {
            ((ViewOnKeyListenerC5150p) this.f28000r).m24213a();
            return true;
        }
        if (view.getId() == C19617R.id.card_list_of_sdks_sg && C19636h.m55580a(i14, keyEvent) == 21) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f27997o.optString("CustomGroupId"));
            ((ViewOnKeyListenerC5150p) this.f28000r).m24219h(arrayList);
        }
        return false;
    }

    /* renamed from: q */
    public final void m24208q(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        C3772c.m16594d(this.f27971A, new ColorStateList(iArr, iArr2));
        C3772c.m16594d(this.f27973C, new ColorStateList(iArr, iArr2));
        this.f27990h.setTextColor(Color.parseColor(str));
        this.f27994l.setBackgroundColor(Color.parseColor(str2));
        C19636h.m55582e(this.f27990h, str);
    }

    /* renamed from: r */
    public void m24209r() {
        CardView cardView;
        CardView cardView2 = this.f28005w;
        if (cardView2 == null || cardView2.getVisibility() != 0) {
            CardView cardView3 = this.f28006x;
            if (cardView3 == null || cardView3.getVisibility() != 0) {
                TextView textView = this.f27987e;
                if (textView != null) {
                    textView.requestFocus();
                    return;
                }
                return;
            }
            cardView = this.f28006x;
        } else {
            cardView = this.f28005w;
        }
        cardView.requestFocus();
    }

    /* renamed from: s */
    public final void m24210s() {
        (this.f27996n.getPurposeConsentLocal(this.f27997o.optString("CustomGroupId")) == 1 ? this.f27972B : this.f27973C).setChecked(true);
    }

    @Override // yq3.C85964j.a
    /* renamed from: a */
    public void mo24142a(JSONObject jSONObject, boolean z14, boolean z15) {
        ((ViewOnKeyListenerC5150p) this.f28000r).m24215a(jSONObject, z14, z15);
    }
}
