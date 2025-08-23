package com.onetrust.otpublishers.headless.p157UI.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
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
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19642b0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19664v;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19665w;
import com.onetrust.otpublishers.headless.p157UI.adapter.C19688j;
import com.onetrust.otpublishers.headless.p157UI.adapter.InterfaceC19708t;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19828d;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19829e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p308i3.C33545c;

/* renamed from: com.onetrust.otpublishers.headless.UI.fragment.g0 */
/* loaded from: classes11.dex */
public class ViewOnClickListenerC19747g0 extends C18874b implements View.OnClickListener, C19688j.a, InterfaceC19669a, InterfaceC19708t {

    /* renamed from: A */
    public TextView f65851A;

    /* renamed from: A0 */
    public JSONObject f65852A0;

    /* renamed from: B */
    public TextView f65853B;

    /* renamed from: B0 */
    public JSONObject f65854B0;

    /* renamed from: C */
    public TextView f65855C;

    /* renamed from: C0 */
    public String f65856C0;

    /* renamed from: D */
    public TextView f65857D;

    /* renamed from: D0 */
    public C19638j f65858D0;

    /* renamed from: E */
    public DialogC18873a f65859E;

    /* renamed from: F */
    public C19688j f65861F;

    /* renamed from: F0 */
    public String f65862F0;

    /* renamed from: G */
    public Context f65863G;

    /* renamed from: G0 */
    public C19665w f65864G0;

    /* renamed from: H */
    public OTPublishersHeadlessSDK f65865H;

    /* renamed from: H0 */
    public OTConfiguration f65866H0;

    /* renamed from: I */
    public InterfaceC19669a f65867I;

    /* renamed from: I0 */
    public C19664v f65868I0;

    /* renamed from: J */
    public SwitchCompat f65869J;

    /* renamed from: J0 */
    public C19828d f65870J0;

    /* renamed from: K */
    public SwitchCompat f65871K;

    /* renamed from: K0 */
    public C19829e f65872K0;

    /* renamed from: L */
    public SwitchCompat f65873L;

    /* renamed from: L0 */
    public String f65874L0;

    /* renamed from: M */
    public SwitchCompat f65875M;

    /* renamed from: M0 */
    public JSONObject f65876M0;

    /* renamed from: N */
    public SwitchCompat f65877N;

    /* renamed from: O */
    public SwitchCompat f65878O;

    /* renamed from: P */
    public RecyclerView f65879P;

    /* renamed from: Q */
    public RelativeLayout f65880Q;

    /* renamed from: R */
    public RelativeLayout f65881R;

    /* renamed from: S */
    public String f65882S;

    /* renamed from: T */
    public String f65883T;

    /* renamed from: U */
    public String f65884U;

    /* renamed from: V */
    public FrameLayout f65885V;

    /* renamed from: W */
    public int f65886W;

    /* renamed from: X */
    public ImageView f65887X;

    /* renamed from: Y */
    public TextView f65888Y;

    /* renamed from: Z */
    public OTVendorListFragment f65889Z;

    /* renamed from: d */
    public boolean f65890d;

    /* renamed from: e */
    public TextView f65891e;

    /* renamed from: f */
    public TextView f65892f;

    /* renamed from: g */
    public TextView f65893g;

    /* renamed from: h */
    public TextView f65894h;

    /* renamed from: i */
    public TextView f65895i;

    /* renamed from: j */
    public TextView f65896j;

    /* renamed from: k */
    public TextView f65897k;

    /* renamed from: l */
    public TextView f65898l;

    /* renamed from: m */
    public TextView f65899m;

    /* renamed from: n */
    public TextView f65900n;

    /* renamed from: o */
    public TextView f65901o;

    /* renamed from: p */
    public TextView f65902p;

    /* renamed from: q */
    public TextView f65903q;

    /* renamed from: r */
    public TextView f65904r;

    /* renamed from: s */
    public TextView f65905s;

    /* renamed from: t */
    public TextView f65906t;

    /* renamed from: u */
    public TextView f65907u;

    /* renamed from: u0 */
    public OTSDKListFragment f65908u0;

    /* renamed from: v */
    public TextView f65909v;

    /* renamed from: w */
    public TextView f65911w;

    /* renamed from: w0 */
    public boolean f65912w0;

    /* renamed from: x */
    public TextView f65913x;

    /* renamed from: x0 */
    public boolean f65914x0;

    /* renamed from: y */
    public TextView f65915y;

    /* renamed from: y0 */
    public boolean f65916y0;

    /* renamed from: z */
    public TextView f65917z;

    /* renamed from: z0 */
    public boolean f65918z0;

    /* renamed from: v0 */
    public C19541a f65910v0 = new C19541a();

    /* renamed from: E0 */
    public Map<String, String> f65860E0 = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public /* synthetic */ boolean m55840N(DialogInterface dialogInterface, int i14, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i14 != 4) {
            return false;
        }
        m55855Z(4);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public /* synthetic */ void m55849o(DialogInterface dialogInterface) {
        JSONObject jSONObject;
        this.f65859E = (DialogC18873a) dialogInterface;
        this.f65858D0.m55613n(getActivity(), this.f65859E);
        this.f65859E.setCancelable(false);
        DialogC18873a dialogC18873a = this.f65859E;
        if (dialogC18873a != null && (jSONObject = this.f65852A0) != null) {
            dialogC18873a.setTitle(this.f65858D0.m55609h(jSONObject));
        }
        this.f65859E.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.e0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i14, KeyEvent keyEvent) {
                return this.f65827d.m55840N(dialogInterface2, i14, keyEvent);
            }
        });
    }

    /* renamed from: p */
    public static void m55850p(@NonNull View view, int i14, View view2) {
        view.setVisibility(i14);
    }

    /* renamed from: y */
    public static void m55851y(@NonNull List<String> list, @NonNull JSONObject jSONObject) {
        if (!jSONObject.optBoolean("ShowSubgroup", false) || jSONObject.getJSONArray("FirstPartyCookies").length() > 0) {
            list.add(jSONObject.getString("CustomGroupId"));
        }
    }

    /* renamed from: B */
    public final void m55852B(boolean z14, @NonNull SwitchCompat switchCompat) {
        C19638j c19638j;
        Context context;
        String str;
        String str2;
        if (z14) {
            c19638j = this.f65858D0;
            context = this.f65863G;
            C19665w c19665w = this.f65872K0.f66307m;
            str = c19665w.f65376e;
            str2 = c19665w.f65374c;
        } else {
            c19638j = this.f65858D0;
            context = this.f65863G;
            C19665w c19665w2 = this.f65872K0.f66307m;
            str = c19665w2.f65376e;
            str2 = c19665w2.f65375d;
        }
        c19638j.m55612m(context, switchCompat, str, str2);
    }

    /* renamed from: F */
    public final void m55853F(boolean z14, @NonNull String str) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z15;
        Context context = this.f65863G;
        new JSONObject();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z15 = true;
        } else {
            sharedPreferencesC19595f = null;
            z15 = false;
        }
        if (z15) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        new C19594e(context);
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
                this.f65865H.updateSDKConsentStatus(jSONArray.get(i14).toString(), z14);
            } catch (JSONException e15) {
                OTLogger.m55341a(6, "OTPCDetail", "Error while Updating consent of SDK " + e15.getMessage());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02e6  */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55854U() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19747g0.m55854U():void");
    }

    /* renamed from: Z */
    public void m55855Z(int i14) {
        dismiss();
        InterfaceC19669a interfaceC19669a = this.f65867I;
        if (interfaceC19669a != null) {
            interfaceC19669a.mo55683a(i14);
        }
    }

    @Override // com.onetrust.otpublishers.headless.p157UI.adapter.InterfaceC19708t
    /* renamed from: a */
    public void mo55773a() {
        m55862r0();
        C19688j c19688j = this.f65861F;
        if (c19688j != null) {
            c19688j.notifyDataSetChanged();
        }
    }

    /* renamed from: l0 */
    public final void m55856l0(String str, View view) {
        try {
            m55871w(str, this.f65878O.isChecked(), this.f65878O);
            SwitchCompat switchCompat = this.f65878O;
            JSONArray jSONArrayOptJSONArray = this.f65852A0.optJSONArray("FirstPartyCookies");
            if (!C19596a.m55427c(jSONArrayOptJSONArray) && jSONArrayOptJSONArray.length() > 0) {
                m55853F(switchCompat.isChecked(), str);
            }
            m55863s(this.f65878O, false);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "Error in setting subgroup consent parent for parentGroupConsentToggleNonIab " + e14.getMessage());
        }
    }

    /* renamed from: o0 */
    public final void m55857o0(String str, boolean z14, SwitchCompat switchCompat) throws JSONException {
        this.f65865H.updatePurposeLegitInterest(str, z14);
        C19542b c19542b = new C19542b(11);
        c19542b.f64777b = str;
        c19542b.f64778c = z14 ? 1 : 0;
        this.f65858D0.m55617v(c19542b, this.f65910v0);
        m55852B(z14, switchCompat);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        int id4 = view.getId();
        if (id4 == C19617R.id.back_to_pc) {
            m55855Z(4);
            return;
        }
        boolean z14 = false;
        z14 = false;
        if (id4 == C19617R.id.vendors_list_link || id4 == C19617R.id.vendors_list_link_below || id4 == C19617R.id.vendors_list_link_parent || id4 == C19617R.id.vendors_list_link_parent_below_combined) {
            if (this.f65889Z.isAdded() || getActivity() == null) {
                return;
            }
            try {
                if (!this.f65852A0.optBoolean("IsIabPurpose") && C19829e.m56059f(this.f65852A0)) {
                    z14 = true;
                }
                Bundle bundleM56061a = z14 ? this.f65872K0.m56061a(this.f65860E0) : this.f65872K0.m56063g(this.f65860E0);
                bundleM56061a.putBoolean("generalVendors", z14);
                this.f65889Z.setArguments(bundleM56061a);
                OTVendorListFragment oTVendorListFragment = this.f65889Z;
                oTVendorListFragment.f66005i = this;
                oTVendorListFragment.show(getActivity().getSupportFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
                this.f65858D0.m55617v(new C19542b(12), this.f65910v0);
                return;
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OTPCDetail", "error thrown onClick: Vendor list link " + e14);
                return;
            }
        }
        if (id4 == C19617R.id.view_legal_text || id4 == C19617R.id.view_legal_text_below || id4 == C19617R.id.view_legal_text_parent || id4 == C19617R.id.view_legal_text_parent_below_combined || id4 == C19617R.id.view_legal_text_parent_below) {
            C19598b.m55451q(this.f65863G, this.f65872K0.f66302h);
            return;
        }
        if (id4 != C19617R.id.sdk_list_link && id4 != C19617R.id.sdk_list_link_child && id4 != C19617R.id.sdk_list_link_child_below && id4 != C19617R.id.sdk_list_link_parent_below_combined) {
            if (id4 == C19617R.id.view_iab_illustration) {
                OTConfiguration oTConfiguration = this.f65866H0;
                JSONObject jSONObject = this.f65852A0;
                ViewOnClickListenerC19814x viewOnClickListenerC19814x = new ViewOnClickListenerC19814x();
                Bundle bundle = new Bundle();
                bundle.putString("string", OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
                viewOnClickListenerC19814x.setArguments(bundle);
                viewOnClickListenerC19814x.f66172o = oTConfiguration;
                viewOnClickListenerC19814x.f66176s = jSONObject;
                viewOnClickListenerC19814x.f66167j = this.f65865H;
                if (viewOnClickListenerC19814x.isAdded()) {
                    return;
                }
                viewOnClickListenerC19814x.show(((FragmentActivity) this.f65863G).getSupportFragmentManager(), OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
                return;
            }
            return;
        }
        if (this.f65908u0.isAdded() || getActivity() == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        try {
            ArrayList arrayList = new ArrayList();
            m55851y(arrayList, this.f65852A0);
            if (this.f65852A0.has("SubGroups") && this.f65852A0.optBoolean("ShowSubgroup", false)) {
                JSONArray jSONArray = this.f65852A0.getJSONArray("SubGroups");
                for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                    m55851y(arrayList, jSONArray.getJSONObject(i14));
                }
            }
            bundle2.putString("OT_GROUP_ID_LIST", arrayList.toString());
            bundle2.putString("GroupName", this.f65852A0.getString("GroupName"));
            bundle2.putString("CustomGroupId", this.f65852A0.getString("CustomGroupId"));
            bundle2.putString("sdkLevelOptOutShow", this.f65874L0);
            bundle2.putString("SDK_LIST_VIEW_TITLE", this.f65864G0.f65384m.f65325a.f65264e);
            bundle2.putString("ALWAYS_ACTIVE_TEXT", this.f65864G0.f65383l.f65264e);
            bundle2.putString("ALWAYS_ACTIVE_TEXT_COLOR", this.f65864G0.f65383l.f65262c);
        } catch (JSONException e15) {
            OTLogger.m55341a(6, "OTPCDetail", "error in passing sdklist : " + e15.getMessage());
        }
        this.f65908u0.setArguments(bundle2);
        this.f65908u0.show(getActivity().getSupportFragmentManager(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f65858D0.m55613n(getActivity(), this.f65859E);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext != null && this.f65865H == null) {
            this.f65865H = new OTPublishersHeadlessSDK(applicationContext);
        }
        FragmentActivity activity = getActivity();
        if (C19827c.m56039j(activity, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG)) {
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.d0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f65823a.m55849o(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        String string;
        JSONObject jSONObject;
        this.f65863G = getContext();
        OTVendorListFragment oTVendorListFragmentM55942a = OTVendorListFragment.f65998q.m55942a(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, this.f65910v0, this.f65866H0);
        this.f65889Z = oTVendorListFragmentM55942a;
        oTVendorListFragmentM55942a.m55932d(this.f65865H);
        OTConfiguration oTConfiguration = this.f65866H0;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG, "fragmentTag");
        Bundle bundleM99648b = C33545c.m99648b(TuplesKt.m122991a(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG));
        OTSDKListFragment oTSDKListFragment = new OTSDKListFragment();
        oTSDKListFragment.setArguments(bundleM99648b);
        oTSDKListFragment.f65785g = oTConfiguration;
        this.f65908u0 = oTSDKListFragment;
        Intrinsics.checkNotNullParameter(this, "listener");
        oTSDKListFragment.f65787i = this;
        OTSDKListFragment oTSDKListFragment2 = this.f65908u0;
        OTPublishersHeadlessSDK otPublishersHeadlessSDK = this.f65865H;
        oTSDKListFragment2.getClass();
        Intrinsics.checkNotNullParameter(otPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        oTSDKListFragment2.f65784f = otPublishersHeadlessSDK;
        this.f65858D0 = new C19638j();
        Bundle arguments = getArguments();
        this.f65872K0 = new C19829e();
        if (arguments != null) {
            string = arguments.getString("SUBGROUP_ARRAY");
            this.f65886W = arguments.getInt("PARENT_POSITION");
            this.f65874L0 = arguments.getString("sdkLevelOptOutShow");
        } else {
            string = "";
        }
        int iM55593b = C19638j.m55593b(this.f65863G, this.f65866H0);
        C19829e c19829e = this.f65872K0;
        Context context = this.f65863G;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f65865H;
        c19829e.getClass();
        boolean z14 = false;
        if (!C19598b.m55455u(string)) {
            try {
                JSONObject jSONObject2 = new JSONObject(string);
                c19829e.f66295a = jSONObject2;
                c19829e.f66299e = jSONObject2.optBoolean("ShowSubgroup", false);
                c19829e.f66300f = c19829e.f66295a.optBoolean("ShowSubgroupToggle", false);
                c19829e.f66301g = c19829e.f66295a.optBoolean("ShowSubGroupDescription", false);
                c19829e.f66296b = c19829e.f66295a.optString("Type", "");
                c19829e.f66297c = c19829e.f66295a.optString("Type").equalsIgnoreCase("IAB2_STACK") || c19829e.f66295a.optString("Type").equalsIgnoreCase("IAB2V2_STACK");
                c19829e.f66298d = c19829e.f66295a.optString("CustomGroupId");
                C19642b0 c19642b0 = new C19642b0(context, iM55593b);
                c19829e.f66307m = c19642b0.m55624d();
                c19829e.f66308n = c19642b0.f65254a.m55636d();
                JSONObject preferenceCenterData = oTPublishersHeadlessSDK.getPreferenceCenterData();
                if (preferenceCenterData != null) {
                    c19829e.f66302h = preferenceCenterData.optString("IabLegalTextUrl");
                    c19829e.f66303i = preferenceCenterData.optString("PCVendorsCountText");
                    c19829e.f66304j = preferenceCenterData.optBoolean("IsIabEnabled");
                    c19829e.f66305k = preferenceCenterData.optString("IabType");
                    c19829e.f66309o = oTPublishersHeadlessSDK;
                    c19829e.f66310p = context;
                    c19829e.f66306l = preferenceCenterData.optString("PCGrpDescType", "");
                    C19643c c19643c = c19829e.f66307m.f65383l;
                    if (C19598b.m55455u(c19643c.f65264e)) {
                        c19643c.f65264e = preferenceCenterData.optString("AlwaysActiveText", "");
                    }
                    if (C19598b.m55455u(c19643c.f65262c)) {
                        String str = c19643c.f65262c;
                        String strOptString = preferenceCenterData.optString("PcLinksTextColor");
                        if (C19598b.m55455u(str)) {
                            str = !C19598b.m55455u(strOptString) ? strOptString : "#3860BE";
                        }
                        c19643c.f65262c = str;
                    }
                    C19665w c19665w = c19829e.f66307m;
                    c19665w.f65383l = c19643c;
                    if (C19598b.m55455u(c19665w.f65377f)) {
                        c19829e.f66307m.f65377f = preferenceCenterData.getString("PcTextColor");
                    }
                    if (C19598b.m55455u(c19829e.f66307m.f65372a)) {
                        c19829e.f66307m.f65372a = preferenceCenterData.getString("PcBackgroundColor");
                    }
                    if (C19598b.m55455u(c19829e.f66307m.f65376e)) {
                        c19829e.f66307m.f65376e = "#d1d1d1";
                    }
                    if (C19598b.m55455u(c19829e.f66307m.f65374c)) {
                        c19829e.f66307m.f65374c = "#67B54B";
                    }
                    if (C19598b.m55455u(c19829e.f66307m.f65375d)) {
                        c19829e.f66307m.f65375d = "#788381";
                    }
                    C19829e.m56056c(c19829e.f66307m.f65378g, c19829e.f66295a, preferenceCenterData, "PcTextColor");
                    C19829e.m56056c(c19829e.f66307m.f65379h, c19829e.f66295a, preferenceCenterData, "PcTextColor");
                    C19643c c19643c2 = c19829e.f66307m.f65381j;
                    String strOptString2 = preferenceCenterData.optString("BConsentText");
                    if (C19598b.m55455u(c19643c2.f65262c)) {
                        c19643c2.f65262c = preferenceCenterData.optString("PcTextColor");
                    }
                    c19643c2.f65264e = strOptString2;
                    C19643c c19643c3 = c19829e.f66307m.f65382k;
                    String strOptString3 = preferenceCenterData.optString("BLegitInterestText");
                    if (C19598b.m55455u(c19643c3.f65262c)) {
                        c19643c3.f65262c = preferenceCenterData.optString("PcTextColor");
                    }
                    c19643c3.f65264e = strOptString3;
                    C19829e.m56057d(c19829e.f66307m.f65384m, preferenceCenterData.optString("ThirdPartyCookieListText", "First Party Cookies"), preferenceCenterData, "PcLinksTextColor");
                    C19829e.m56057d(c19829e.f66307m.f65385n, preferenceCenterData.getString("VendorListText"), preferenceCenterData, "PcLinksTextColor");
                    C19829e.m56057d(c19829e.f66307m.f65386o, preferenceCenterData.optString("PCVendorFullLegalText", ""), preferenceCenterData, "PcLinksTextColor");
                    c19829e.f66307m.f65387p.f65324a = preferenceCenterData.optString("PCenterBackText");
                    c19829e.f66307m.f65386o.f65329e = preferenceCenterData.optString("PCPrivacyLinkActionAriaLabel");
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "PC Detail", "No Data found to initialize PC Detail Config, " + e14);
            }
        }
        this.f65852A0 = this.f65872K0.f66295a;
        SharedPreferencesC19595f sharedPreferencesC19595f = null;
        if (this.f65870J0 == null) {
            C19828d c19828d = new C19828d();
            this.f65870J0 = c19828d;
            if (!c19828d.m56053m(this.f65865H, this.f65863G, iM55593b)) {
                dismiss();
                return null;
            }
        }
        C19828d c19828d2 = this.f65870J0;
        if (c19828d2 != null) {
            this.f65912w0 = c19828d2.f66283o;
        }
        C19829e c19829e2 = this.f65872K0;
        this.f65864G0 = c19829e2.f66307m;
        this.f65868I0 = c19829e2.f66308n;
        Context context2 = this.f65863G;
        SharedPreferences sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context2, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z14 = true;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        String string2 = sharedPreferences.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
        OTLogger.m55341a(3, "IAB2V2Flow", "Getting vendorCountForCategoryString = " + string2);
        if (C19598b.m55455u(string2)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(string2);
            } catch (JSONException e15) {
                OTLogger.m55341a(6, "OTSPUtils", "Error on getting vendor count for categories : " + e15.getMessage());
            }
        }
        this.f65876M0 = jSONObject;
        View viewM55605c = this.f65858D0.m55605c(this.f65863G, layoutInflater, viewGroup, C19617R.layout.ot_preference_center_details_fragment);
        this.f65881R = (RelativeLayout) viewM55605c.findViewById(C19617R.id.main_sub_layout);
        this.f65891e = (TextView) viewM55605c.findViewById(C19617R.id.parent_group_name);
        this.f65896j = (TextView) viewM55605c.findViewById(C19617R.id.parent_group_desc);
        this.f65895i = (TextView) viewM55605c.findViewById(C19617R.id.sub_group_name);
        this.f65897k = (TextView) viewM55605c.findViewById(C19617R.id.sub_group_desc);
        this.f65885V = (FrameLayout) viewM55605c.findViewById(C19617R.id.group_layout);
        this.f65880Q = (RelativeLayout) viewM55605c.findViewById(C19617R.id.pc_details_main_layout);
        this.f65893g = (TextView) viewM55605c.findViewById(C19617R.id.tv_consent);
        this.f65894h = (TextView) viewM55605c.findViewById(C19617R.id.tv_legit_Int);
        this.f65869J = (SwitchCompat) viewM55605c.findViewById(C19617R.id.parent_group_consent_toggle);
        this.f65873L = (SwitchCompat) viewM55605c.findViewById(C19617R.id.consent_toggle);
        this.f65875M = (SwitchCompat) viewM55605c.findViewById(C19617R.id.legitInt_toggle);
        this.f65887X = (ImageView) viewM55605c.findViewById(C19617R.id.back_to_pc);
        this.f65898l = (TextView) viewM55605c.findViewById(C19617R.id.vendors_list_link);
        this.f65900n = (TextView) viewM55605c.findViewById(C19617R.id.view_legal_text);
        this.f65892f = (TextView) viewM55605c.findViewById(C19617R.id.parent_tv_consent);
        this.f65899m = (TextView) viewM55605c.findViewById(C19617R.id.parent_tv_legit_Int);
        this.f65871K = (SwitchCompat) viewM55605c.findViewById(C19617R.id.parent_group_li_toggle);
        this.f65877N = (SwitchCompat) viewM55605c.findViewById(C19617R.id.consent_toggle_non_iab);
        this.f65878O = (SwitchCompat) viewM55605c.findViewById(C19617R.id.parent_consent_toggle_non_iab);
        this.f65879P = (RecyclerView) viewM55605c.findViewById(C19617R.id.rv_pc_details);
        this.f65902p = (TextView) viewM55605c.findViewById(C19617R.id.alwaysActiveText);
        this.f65901o = (TextView) viewM55605c.findViewById(C19617R.id.alwaysActiveTextChild);
        this.f65855C = (TextView) viewM55605c.findViewById(C19617R.id.alwaysActiveText_non_iab);
        this.f65903q = (TextView) viewM55605c.findViewById(C19617R.id.vendors_list_link_below);
        this.f65904r = (TextView) viewM55605c.findViewById(C19617R.id.view_legal_text_below);
        this.f65906t = (TextView) viewM55605c.findViewById(C19617R.id.vendors_list_link_parent);
        this.f65907u = (TextView) viewM55605c.findViewById(C19617R.id.view_legal_text_parent);
        this.f65909v = (TextView) viewM55605c.findViewById(C19617R.id.view_legal_text_parent_below);
        this.f65911w = (TextView) viewM55605c.findViewById(C19617R.id.sdk_list_link);
        this.f65913x = (TextView) viewM55605c.findViewById(C19617R.id.sdk_list_link_child);
        this.f65851A = (TextView) viewM55605c.findViewById(C19617R.id.sdk_list_link_parent_below_combined);
        this.f65853B = (TextView) viewM55605c.findViewById(C19617R.id.sdk_list_link_child_below);
        this.f65915y = (TextView) viewM55605c.findViewById(C19617R.id.vendors_list_link_parent_below_combined);
        this.f65917z = (TextView) viewM55605c.findViewById(C19617R.id.view_legal_text_parent_below_combined);
        this.f65857D = (TextView) viewM55605c.findViewById(C19617R.id.parent_alwaysActiveText_non_iab);
        this.f65888Y = (TextView) viewM55605c.findViewById(C19617R.id.view_powered_by_logo);
        this.f65905s = (TextView) viewM55605c.findViewById(C19617R.id.view_iab_illustration);
        this.f65879P.setHasFixedSize(true);
        this.f65879P.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f65887X.setOnClickListener(this);
        this.f65898l.setOnClickListener(this);
        this.f65900n.setOnClickListener(this);
        this.f65904r.setOnClickListener(this);
        this.f65905s.setOnClickListener(this);
        this.f65903q.setOnClickListener(this);
        this.f65906t.setOnClickListener(this);
        this.f65907u.setOnClickListener(this);
        this.f65915y.setOnClickListener(this);
        this.f65917z.setOnClickListener(this);
        this.f65909v.setOnClickListener(this);
        this.f65911w.setOnClickListener(this);
        this.f65913x.setOnClickListener(this);
        this.f65851A.setOnClickListener(this);
        this.f65853B.setOnClickListener(this);
        C19827c.m56036g("OTPCDetail", this.f65863G, viewM55605c);
        try {
            m55858p0();
        } catch (JSONException e16) {
            OTLogger.m55341a(6, "OneTrust", "error in populating views with data " + e16.getMessage());
        }
        return viewM55605c;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f65910v0 = null;
        this.f65867I = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m55862r0();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x030e  */
    /* renamed from: p0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55858p0() throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19747g0.m55858p0():void");
    }

    /* renamed from: q */
    public final void m55859q(@NonNull TextView textView) {
        if (!C19598b.m55456w(this.f65870J0.f66266M)) {
            textView.setVisibility(0);
            return;
        }
        textView.setVisibility(8);
        if (C19638j.m55603z(this.f65852A0)) {
            m55850p(this.f65905s, 0, null);
        }
    }

    /* renamed from: q0 */
    public final void m55860q0(String str, View view) {
        try {
            m55857o0(str, this.f65871K.isChecked(), this.f65871K);
            m55863s(this.f65871K, true);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "Error in setting subgroup consent parent for parentGroupLegitIntToggle " + e14.getMessage());
        }
    }

    /* renamed from: r */
    public final void m55861r(@NonNull TextView textView, C19643c c19643c) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        textView.setText(c19643c.f65264e);
        textView.setTextColor(Color.parseColor(c19643c.f65262c));
        C19655m c19655m = c19643c.f65260a;
        OTConfiguration oTConfiguration = this.f65866H0;
        String str = c19655m.f65323d;
        if (C19598b.m55455u(str) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
            int style = c19655m.f65322c;
            if (style == -1 && (typeface = textView.getTypeface()) != null) {
                style = typeface.getStyle();
            }
            textView.setTypeface(!C19598b.m55455u(c19655m.f65320a) ? Typeface.create(c19655m.f65320a, style) : Typeface.create(textView.getTypeface(), style));
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (!C19598b.m55455u(c19655m.f65321b)) {
            textView.setTextSize(Float.parseFloat(c19655m.f65321b));
        }
        C19638j.m55600u(textView, c19643c.f65261b);
    }

    /* renamed from: r0 */
    public final void m55862r0() {
        String str = this.f65872K0.f66298d;
        boolean z14 = this.f65865H.getPurposeConsentLocal(str) == 1;
        if (!this.f65890d) {
            this.f65878O.setChecked(z14);
            m55852B(z14, this.f65878O);
            this.f65877N.setChecked(z14);
            m55852B(z14, this.f65877N);
            return;
        }
        boolean z15 = this.f65865H.getPurposeLegitInterestLocal(str) == 1;
        this.f65869J.setChecked(z14);
        this.f65871K.setChecked(z15);
        m55852B(z14, this.f65869J);
        m55852B(z15, this.f65871K);
        this.f65873L.setChecked(z14);
        m55852B(z14, this.f65873L);
        this.f65875M.setChecked(z15);
        m55852B(z15, this.f65875M);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* renamed from: s */
    public final void m55863s(SwitchCompat switchCompat, boolean z14) throws JSONException {
        JSONArray jSONArray;
        boolean z15;
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z16;
        if (this.f65852A0.has("SubGroups")) {
            C19829e c19829e = this.f65872K0;
            JSONArray jSONArray2 = this.f65852A0.getJSONArray("SubGroups");
            boolean zIsChecked = switchCompat.isChecked();
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f65865H;
            c19829e.getClass();
            ?? r64 = 0;
            int i14 = 0;
            while (i14 < jSONArray2.length()) {
                JSONObject jSONObject = jSONArray2.getJSONObject(i14);
                boolean zOptBoolean = jSONObject.optBoolean("HasConsentOptOut", r64);
                String string = jSONObject.getString("CustomGroupId");
                if (z14) {
                    jSONArray = jSONArray2;
                    z15 = r64;
                    if (oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(string) >= 0) {
                        oTPublishersHeadlessSDK.updatePurposeLegitInterest(string, zIsChecked);
                    }
                } else if (zOptBoolean) {
                    oTPublishersHeadlessSDK.updatePurposeConsent(string, zIsChecked);
                    Context context = c19829e.f66310p;
                    new JSONObject();
                    SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", r64);
                    SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", r64);
                    Boolean bool = Boolean.FALSE;
                    if (C19573z.m55339y(sharedPreferences2.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), r64)) {
                        jSONArray = jSONArray2;
                        sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z16 = true;
                    } else {
                        jSONArray = jSONArray2;
                        sharedPreferencesC19595f = null;
                        z16 = false;
                    }
                    if (z16) {
                        sharedPreferences = sharedPreferencesC19595f;
                    }
                    z15 = false;
                    SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                        new SharedPreferencesC19595f(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    String string2 = sharedPreferences.getString("OTT_INTERNAL_SDK_GROUP_MAP", "");
                    JSONArray jSONArray3 = new JSONArray();
                    if (!C19598b.m55455u(string2)) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(string2);
                            if (jSONObject2.has(string)) {
                                jSONArray3 = new JSONArray(jSONObject2.get(string).toString());
                            }
                        } catch (JSONException e14) {
                            OTLogger.m55341a(6, "SdkListHelper", "Error while fetching Sdks by group : " + e14.getMessage());
                        }
                    }
                    OTLogger.m55341a(4, "PC Detail", "SDKs of group : " + string + " is " + jSONArray3);
                    for (int i15 = 0; i15 < jSONArray3.length(); i15++) {
                        try {
                            c19829e.f66309o.updateSDKConsentStatus(jSONArray3.get(i15).toString(), zIsChecked);
                        } catch (JSONException e15) {
                            OTLogger.m55341a(6, "OneTrust", "Error in setting group sdk status " + e15.getMessage());
                        }
                    }
                } else {
                    jSONArray = jSONArray2;
                    z15 = r64;
                }
                i14++;
                r64 = z15;
                jSONArray2 = jSONArray;
            }
            this.f65861F.notifyDataSetChanged();
        }
    }

    /* renamed from: s0 */
    public final /* synthetic */ void m55864s0(String str, View view) {
        m55871w(str, this.f65873L.isChecked(), this.f65873L);
        m55853F(this.f65873L.isChecked(), str);
    }

    /* renamed from: t */
    public final void m55865t(String str) {
        TextView textView;
        int i14;
        if (str == null || C19598b.m55455u(str)) {
            textView = this.f65896j;
            i14 = 8;
        } else {
            this.f65858D0.m55611l(this.f65863G, this.f65896j, str);
            textView = this.f65896j;
            i14 = 0;
        }
        m55850p(textView, i14, null);
    }

    /* renamed from: t0 */
    public final void m55866t0() throws Resources.NotFoundException {
        final String str = this.f65872K0.f66298d;
        this.f65869J.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f66180d.m55869v(str, view);
            }
        });
        this.f65878O.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f66243d.m55856l0(str, view);
            }
        });
        this.f65871K.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f65779d.m55860q0(str, view);
            }
        });
        this.f65873L.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f65799d.m55864s0(str, view);
            }
        });
        this.f65877N.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f65818d.m55868u0(str, view);
            }
        });
        m55870v0();
    }

    /* renamed from: u */
    public void m55867u(String str, int i14, boolean z14, boolean z15) throws JSONException, Resources.NotFoundException {
        SwitchCompat switchCompat;
        if (z15) {
            this.f65871K.setChecked(z14);
            this.f65865H.updatePurposeLegitInterest(str, z14);
            switchCompat = this.f65871K;
        } else if (this.f65890d) {
            this.f65869J.setChecked(z14);
            this.f65865H.updatePurposeConsent(str, z14);
            switchCompat = this.f65869J;
        } else {
            this.f65878O.setChecked(z14);
            this.f65865H.updatePurposeConsent(str, z14);
            switchCompat = this.f65878O;
        }
        m55852B(z14, switchCompat);
    }

    /* renamed from: u0 */
    public final /* synthetic */ void m55868u0(String str, View view) {
        m55871w(str, this.f65877N.isChecked(), this.f65877N);
        m55853F(this.f65877N.isChecked(), str);
    }

    /* renamed from: v */
    public final void m55869v(String str, View view) {
        try {
            m55871w(str, this.f65869J.isChecked(), this.f65869J);
            SwitchCompat switchCompat = this.f65869J;
            JSONArray jSONArrayOptJSONArray = this.f65852A0.optJSONArray("FirstPartyCookies");
            if (!C19596a.m55427c(jSONArrayOptJSONArray) && jSONArrayOptJSONArray.length() > 0) {
                m55853F(switchCompat.isChecked(), str);
            }
            m55863s(this.f65869J, false);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "Error in setting subgroup consent parent for parentGroupConsentToggle " + e14.getMessage());
        }
    }

    /* renamed from: v0 */
    public final void m55870v0() throws Resources.NotFoundException {
        C19638j c19638j;
        Context context;
        SwitchCompat switchCompat;
        String str;
        String str2;
        final String str3 = this.f65872K0.f66298d;
        this.f65875M.setChecked(this.f65865H.getPurposeLegitInterestLocal(str3) == 1);
        if (this.f65865H.getPurposeLegitInterestLocal(str3) == 1) {
            c19638j = this.f65858D0;
            context = this.f65863G;
            switchCompat = this.f65875M;
            C19665w c19665w = this.f65872K0.f66307m;
            str = c19665w.f65376e;
            str2 = c19665w.f65374c;
        } else {
            c19638j = this.f65858D0;
            context = this.f65863G;
            switchCompat = this.f65875M;
            C19665w c19665w2 = this.f65872K0.f66307m;
            str = c19665w2.f65376e;
            str2 = c19665w2.f65375d;
        }
        c19638j.m55612m(context, switchCompat, str, str2);
        this.f65875M.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                this.f65831d.m55872w0(str3, view);
            }
        });
    }

    /* renamed from: w */
    public final void m55871w(String str, boolean z14, SwitchCompat switchCompat) {
        OTLogger.m55341a(3, "OTPCDetail", "Updating consent of parent :" + z14);
        this.f65865H.updatePurposeConsent(str, z14);
        C19542b c19542b = new C19542b(7);
        c19542b.f64777b = str;
        c19542b.f64778c = z14 ? 1 : 0;
        this.f65858D0.m55617v(c19542b, this.f65910v0);
        m55852B(z14, switchCompat);
    }

    /* renamed from: w0 */
    public final /* synthetic */ void m55872w0(String str, View view) throws JSONException {
        m55857o0(str, this.f65875M.isChecked(), this.f65875M);
    }

    /* renamed from: x0 */
    public final void m55873x0() {
        TextView textView = this.f65900n;
        textView.setPaintFlags(textView.getPaintFlags() | 8);
        TextView textView2 = this.f65904r;
        textView2.setPaintFlags(textView2.getPaintFlags() | 8);
        TextView textView3 = this.f65905s;
        textView3.setPaintFlags(textView3.getPaintFlags() | 8);
        TextView textView4 = this.f65907u;
        textView4.setPaintFlags(textView4.getPaintFlags() | 8);
        TextView textView5 = this.f65909v;
        textView5.setPaintFlags(textView5.getPaintFlags() | 8);
        this.f65917z.setPaintFlags(this.f65909v.getPaintFlags() | 8);
        TextView textView6 = this.f65898l;
        textView6.setPaintFlags(textView6.getPaintFlags() | 8);
        TextView textView7 = this.f65903q;
        textView7.setPaintFlags(textView7.getPaintFlags() | 8);
        TextView textView8 = this.f65906t;
        textView8.setPaintFlags(textView8.getPaintFlags() | 8);
        TextView textView9 = this.f65915y;
        textView9.setPaintFlags(textView9.getPaintFlags() | 8);
        TextView textView10 = this.f65913x;
        textView10.setPaintFlags(textView10.getPaintFlags() | 8);
        TextView textView11 = this.f65911w;
        textView11.setPaintFlags(textView11.getPaintFlags() | 8);
        TextView textView12 = this.f65851A;
        textView12.setPaintFlags(textView12.getPaintFlags() | 8);
        TextView textView13 = this.f65853B;
        textView13.setPaintFlags(textView13.getPaintFlags() | 8);
    }

    /* renamed from: y0 */
    public final void m55874y0() {
        C19665w c19665w = this.f65864G0;
        String str = c19665w.f65381j.f65264e;
        String str2 = c19665w.f65382k.f65264e;
        this.f65869J.setContentDescription(str);
        this.f65873L.setContentDescription(str);
        this.f65877N.setContentDescription(str);
        this.f65878O.setContentDescription(str);
        this.f65875M.setContentDescription(str2);
        this.f65871K.setContentDescription(str2);
    }

    /* renamed from: z0 */
    public void m55875z0() {
        TextView textView;
        if (!this.f65918z0 || this.f65884U == null || !C19829e.m56060i(this.f65852A0)) {
            m55850p(this.f65911w, 8, null);
            m55850p(this.f65913x, 8, null);
        } else {
            if (this.f65884U.equals("bottom")) {
                m55850p(this.f65853B, 0, null);
                m55850p(this.f65911w, 8, null);
                textView = this.f65913x;
                m55850p(textView, 8, null);
            }
            if (!this.f65884U.equals("top")) {
                return;
            }
            m55850p(this.f65911w, 0, null);
            m55850p(this.f65913x, 0, null);
        }
        m55850p(this.f65851A, 8, null);
        textView = this.f65853B;
        m55850p(textView, 8, null);
    }

    @Override // com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a
    /* renamed from: a */
    public void mo55683a(int i14) {
        if (i14 == 1) {
            dismiss();
            InterfaceC19669a interfaceC19669a = this.f65867I;
            if (interfaceC19669a != null) {
                interfaceC19669a.mo55683a(i14);
            }
        }
        if (i14 == 3) {
            OTVendorListFragment oTVendorListFragmentM55942a = OTVendorListFragment.f65998q.m55942a(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, this.f65910v0, this.f65866H0);
            this.f65889Z = oTVendorListFragmentM55942a;
            oTVendorListFragmentM55942a.m55932d(this.f65865H);
        }
    }
}
