package com.onetrust.otpublishers.headless.p157UI.fragment;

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
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.C18874b;
import com.google.android.material.bottomsheet.DialogC18873a;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19552e0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19640a0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19642b0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19666x;
import com.onetrust.otpublishers.headless.p157UI.adapter.C19712x;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import org.json.JSONException;
import org.json.JSONObject;
import p330j.C35847d;

/* renamed from: com.onetrust.otpublishers.headless.UI.fragment.j1 */
/* loaded from: classes11.dex */
public class ViewOnClickListenerC19760j1 extends C18874b implements View.OnClickListener, InterfaceC19669a {

    /* renamed from: d */
    public RelativeLayout f65976d;

    /* renamed from: e */
    public TextView f65977e;

    /* renamed from: f */
    public TextView f65978f;

    /* renamed from: g */
    public TextView f65979g;

    /* renamed from: h */
    public View f65980h;

    /* renamed from: i */
    public View f65981i;

    /* renamed from: j */
    public Button f65982j;

    /* renamed from: k */
    public RecyclerView f65983k;

    /* renamed from: l */
    public DialogC18873a f65984l;

    /* renamed from: m */
    public ImageView f65985m;

    /* renamed from: n */
    public TextView f65986n;

    /* renamed from: o */
    public Context f65987o;

    /* renamed from: p */
    public OTPublishersHeadlessSDK f65988p;

    /* renamed from: q */
    public JSONObject f65989q;

    /* renamed from: r */
    public C19640a0 f65990r;

    /* renamed from: s */
    public C19666x f65991s;

    /* renamed from: t */
    public C19638j f65992t;

    /* renamed from: u */
    public C19552e0 f65993u;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public /* synthetic */ void m55895g(DialogInterface dialogInterface) {
        this.f65984l = (DialogC18873a) dialogInterface;
        this.f65992t.m55613n(getActivity(), this.f65984l);
        this.f65984l.setCancelable(false);
        this.f65984l.setCanceledOnTouchOutside(false);
        this.f65984l.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.i1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i14, KeyEvent keyEvent) {
                return this.f65927d.m55896n(dialogInterface2, i14, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public boolean m55896n(DialogInterface dialogInterface, int i14, KeyEvent keyEvent) {
        if (i14 == 4 && keyEvent.getAction() == 1) {
            dismiss();
        }
        return true;
    }

    @Override // com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a
    /* renamed from: a */
    public void mo55683a(int i14) {
        if (i14 == 1) {
            dismiss();
        }
    }

    @NonNull
    /* renamed from: f */
    public final String m55897f(String str, String str2) {
        return (str == null || C19598b.m55455u(str)) ? this.f65989q.optString(str2) : str;
    }

    /* renamed from: h */
    public final void m55898h(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C19617R.id.consent_preferences_list);
        this.f65983k = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.f65983k.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f65979g = (TextView) view.findViewById(C19617R.id.title);
        this.f65982j = (Button) view.findViewById(C19617R.id.btn_save_consent_preferences);
        this.f65978f = (TextView) view.findViewById(C19617R.id.consent_preferences_title);
        this.f65977e = (TextView) view.findViewById(C19617R.id.consent_preferences_description);
        this.f65985m = (ImageView) view.findViewById(C19617R.id.close_cp);
        this.f65980h = view.findViewById(C19617R.id.header_rv_divider);
        this.f65981i = view.findViewById(C19617R.id.pc_title_divider);
        this.f65985m.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f65923d.m55900o(view2);
            }
        });
        this.f65986n = (TextView) view.findViewById(C19617R.id.view_powered_by_logo);
        this.f65976d = (RelativeLayout) view.findViewById(C19617R.id.uc_purpose_layout);
    }

    /* renamed from: m */
    public final void m55899m(@NonNull C19643c c19643c, @NonNull TextView textView) {
        textView.setTextColor(Color.parseColor(m55897f(c19643c.f65262c, "PcTextColor")));
        if (C19598b.m55455u(c19643c.f65260a.f65321b)) {
            return;
        }
        textView.setTextSize(Float.parseFloat(c19643c.f65260a.f65321b));
    }

    /* renamed from: o */
    public final /* synthetic */ void m55900o(View view) {
        dismiss();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        int id4 = view.getId();
        if (id4 == C19617R.id.btn_save_consent_preferences) {
            this.f65988p.saveConsent(OTConsentInteractionType.UC_PC_CONFIRM);
            dismiss();
        } else if (id4 == C19617R.id.close_cp) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f65992t.m55613n(getActivity(), this.f65984l);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext != null && this.f65988p == null) {
            this.f65988p = new OTPublishersHeadlessSDK(applicationContext);
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f65988p;
        if (oTPublishersHeadlessSDK != null) {
            this.f65993u = oTPublishersHeadlessSDK.getUcpHandler();
        }
        this.f65992t = new C19638j();
        FragmentActivity activity = getActivity();
        if (C19827c.m56039j(activity, OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG)) {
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.g1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f65919a.m55895g(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = getContext();
        this.f65987o = context;
        int i14 = C19617R.layout.fragment_ot_uc_purposes;
        if (new C19598b().m55460E(context)) {
            layoutInflater = layoutInflater.cloneInContext(new C35847d(context, C19617R.style.Theme_AppCompat_Light_NoActionBar));
        }
        View viewInflate = layoutInflater.inflate(i14, viewGroup, false);
        int iM55593b = C19638j.m55593b(this.f65987o, null);
        m55898h(viewInflate);
        this.f65982j.setOnClickListener(this);
        this.f65985m.setOnClickListener(this);
        Context context2 = this.f65987o;
        try {
            this.f65989q = this.f65988p.getPreferenceCenterData();
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OTUCPurposesFragment", "Error in PC data initialization. Error msg = " + e14.getMessage());
        }
        try {
            C19642b0 c19642b0 = new C19642b0(context2);
            this.f65990r = c19642b0.m55623c(this.f65993u, iM55593b);
            this.f65991s = c19642b0.m55622b(iM55593b);
        } catch (JSONException e15) {
            OTLogger.m55341a(6, "OTUCPurposesFragment", "Error in ui property object, error message = " + e15.getMessage());
        }
        C19640a0 c19640a0 = this.f65990r;
        if (c19640a0 != null && this.f65991s != null) {
            this.f65979g.setText(c19640a0.f65247c);
            this.f65976d.setBackgroundColor(Color.parseColor(m55897f(this.f65991s.f65400a, "PcBackgroundColor")));
            C19643c c19643c = this.f65990r.f65249e;
            C19643c c19643c2 = this.f65991s.f65410k;
            this.f65979g.setTextColor(Color.parseColor(m55897f(c19643c2.f65262c, "PcTextColor")));
            m55899m(c19643c2, this.f65978f);
            this.f65978f.setVisibility(c19643c.m55628a() ? 0 : 8);
            this.f65992t.m55611l(this.f65987o, this.f65978f, c19643c.f65264e);
            C19643c c19643c3 = this.f65990r.f65250f;
            C19643c c19643c4 = this.f65991s.f65411l;
            m55899m(c19643c4, this.f65977e);
            this.f65977e.setVisibility(c19643c3.m55628a() ? 0 : 8);
            this.f65992t.m55611l(this.f65987o, this.f65977e, c19643c3.f65264e);
            this.f65986n.setVisibility(this.f65990r.f65248d ? 0 : 8);
            m55899m(c19643c4, this.f65986n);
            this.f65986n.setText(requireContext().getString(C19617R.string.ot_powered_by_one_trust));
            if (this.f65990r.f65252h.size() == 0) {
                this.f65980h.setVisibility(8);
            }
            String str = this.f65991s.f65401b;
            if (!C19598b.m55455u(str)) {
                this.f65980h.setBackgroundColor(Color.parseColor(str));
                this.f65981i.setBackgroundColor(Color.parseColor(str));
            }
            this.f65983k.setAdapter(new C19712x(this.f65987o, this.f65990r, this.f65991s, this.f65989q.optString("PcTextColor"), this, this.f65993u, null));
            C19648f c19648f = this.f65990r.f65251g;
            C19648f c19648f2 = this.f65991s.f65424y;
            Button button = this.f65982j;
            button.setText(c19648f2.mo55574a());
            C19655m c19655m = c19648f2.f65298a;
            if (!C19598b.m55455u(c19655m.f65321b)) {
                button.setTextSize(Float.parseFloat(c19655m.f65321b));
            }
            button.setTextColor(Color.parseColor(!C19598b.m55455u(c19648f2.mo55576c()) ? c19648f2.mo55576c() : this.f65989q.optString("PcButtonTextColor")));
            C19638j.m55596k(this.f65987o, button, c19648f2, !C19598b.m55455u(c19648f2.f65299b) ? c19648f2.f65299b : this.f65989q.optString("PcButtonColor"), c19648f2.f65301d);
            this.f65982j.setText(c19648f.mo55574a());
            String strM55897f = this.f65991s.f65425z.f65315e;
            if (C19598b.m55455u(strM55897f)) {
                strM55897f = m55897f(this.f65991s.f65411l.f65262c, "PcTextColor");
            }
            this.f65985m.setColorFilter(Color.parseColor(strM55897f));
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }
}
