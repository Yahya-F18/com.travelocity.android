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
import com.onetrust.otpublishers.headless.Internal.Event.C19541a;
import com.onetrust.otpublishers.headless.Internal.Event.C19542b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19552e0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.p157UI.DataModels.C19619b;
import com.onetrust.otpublishers.headless.p157UI.DataModels.C19622e;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19642b0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19666x;
import com.onetrust.otpublishers.headless.p157UI.adapter.C19677d0;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p330j.C35847d;

/* renamed from: com.onetrust.otpublishers.headless.UI.fragment.n1 */
/* loaded from: classes11.dex */
public class C19776n1 extends C18874b {

    /* renamed from: A */
    public C19666x f66047A;

    /* renamed from: B */
    public RelativeLayout f66048B;

    /* renamed from: C */
    public View f66049C;

    /* renamed from: d */
    public TextView f66050d;

    /* renamed from: e */
    public TextView f66051e;

    /* renamed from: f */
    public TextView f66052f;

    /* renamed from: g */
    public TextView f66053g;

    /* renamed from: h */
    public RecyclerView f66054h;

    /* renamed from: i */
    public DialogC18873a f66055i;

    /* renamed from: j */
    public ImageView f66056j;

    /* renamed from: k */
    public TextView f66057k;

    /* renamed from: l */
    public C19677d0 f66058l;

    /* renamed from: m */
    public OTPublishersHeadlessSDK f66059m;

    /* renamed from: n */
    public InterfaceC19669a f66060n;

    /* renamed from: o */
    public String f66061o;

    /* renamed from: p */
    public String f66062p;

    /* renamed from: q */
    public String f66063q;

    /* renamed from: s */
    public C19638j f66065s;

    /* renamed from: t */
    public int f66066t;

    /* renamed from: u */
    public C19552e0 f66067u;

    /* renamed from: v */
    public boolean f66068v;

    /* renamed from: y */
    public JSONObject f66071y;

    /* renamed from: z */
    public OTConfiguration f66072z;

    /* renamed from: r */
    public C19541a f66064r = new C19541a();

    /* renamed from: w */
    public List<C19622e> f66069w = new ArrayList();

    /* renamed from: x */
    public List<C19619b> f66070x = new ArrayList();

    @NonNull
    /* renamed from: f */
    public static String m55951f(String str, String str2) {
        return C19598b.m55455u(str) ? str2 : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public /* synthetic */ void m55952g(DialogInterface dialogInterface) {
        this.f66055i = (DialogC18873a) dialogInterface;
        this.f66065s.m55613n(getActivity(), this.f66055i);
        this.f66055i.setCancelable(false);
        this.f66055i.setCanceledOnTouchOutside(false);
        this.f66055i.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.m1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i14, KeyEvent keyEvent) {
                return this.f66042d.m55955n(dialogInterface2, i14, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m55953h(View view) {
        dismiss();
        InterfaceC19669a interfaceC19669a = this.f66060n;
        if (interfaceC19669a != null) {
            interfaceC19669a.mo55683a(6);
        }
    }

    /* renamed from: m */
    public static void m55954m(@NonNull C19643c c19643c, String str, @NonNull TextView textView) {
        if (!C19598b.m55455u(str)) {
            textView.setTextColor(Color.parseColor(str));
        }
        String str2 = c19643c.f65260a.f65321b;
        if (C19598b.m55455u(str2)) {
            return;
        }
        textView.setTextSize(Float.parseFloat(str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public boolean m55955n(DialogInterface dialogInterface, int i14, KeyEvent keyEvent) {
        if (i14 == 4 && keyEvent.getAction() == 1) {
            this.f66064r.m55080a(new C19542b(6));
            dismiss();
            InterfaceC19669a interfaceC19669a = this.f66060n;
            if (interfaceC19669a != null) {
                interfaceC19669a.mo55683a(6);
            }
        }
        return true;
    }

    /* renamed from: a */
    public final void m55956a() {
        this.f66056j.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.k1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f65997d.m55953h(view);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f66065s.m55613n(getActivity(), this.f66055i);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext != null && this.f66059m == null) {
            this.f66059m = new OTPublishersHeadlessSDK(applicationContext);
        }
        this.f66065s = new C19638j();
        try {
            this.f66071y = this.f66059m.getPreferenceCenterData();
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "UCPPurposeDetails", "error while fetching PC Data " + e14);
        }
        if (getArguments() != null) {
            if (getArguments().getParcelableArrayList("CUSTOM_PREF_ARRAY") != null) {
                this.f66070x = getArguments().getParcelableArrayList("CUSTOM_PREF_ARRAY");
            } else if (getArguments().getParcelableArrayList("TOPIC_PREF_ARRAY") != null) {
                this.f66069w = getArguments().getParcelableArrayList("TOPIC_PREF_ARRAY");
            }
            this.f66061o = getArguments().getString("ITEM_LABEL");
            this.f66062p = getArguments().getString("ITEM_DESC");
            this.f66066t = getArguments().getInt("ITEM_POSITION");
            this.f66063q = getArguments().getString("TITLE_TEXT_COLOR");
            this.f66068v = getArguments().getBoolean("PURPOSE_TOGGLE_STATE");
        }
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.l1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f66022a.m55952g(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = getContext();
        int i14 = C19617R.layout.fragment_ot_uc_purposes_options;
        if (new C19598b().m55460E(context)) {
            layoutInflater = layoutInflater.cloneInContext(new C35847d(context, C19617R.style.Theme_AppCompat_Light_NoActionBar));
        }
        View viewInflate = layoutInflater.inflate(i14, viewGroup, false);
        try {
            this.f66047A = new C19642b0(context).m55622b(C19638j.m55593b(context, this.f66072z));
        } catch (JSONException e14) {
            e14.printStackTrace();
        }
        this.f66050d = (TextView) viewInflate.findViewById(C19617R.id.title);
        this.f66051e = (TextView) viewInflate.findViewById(C19617R.id.selected_item_title);
        this.f66052f = (TextView) viewInflate.findViewById(C19617R.id.selected_item_description);
        this.f66053g = (TextView) viewInflate.findViewById(C19617R.id.list_title);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C19617R.id.consent_preferences_selection_list);
        this.f66054h = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.f66054h.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f66056j = (ImageView) viewInflate.findViewById(C19617R.id.back_cp);
        this.f66057k = (TextView) viewInflate.findViewById(C19617R.id.view_powered_by_logo);
        this.f66048B = (RelativeLayout) viewInflate.findViewById(C19617R.id.option_main_layout);
        this.f66049C = viewInflate.findViewById(C19617R.id.pc_title_divider);
        m55956a();
        this.f66051e.setText(this.f66061o);
        this.f66052f.setText(this.f66062p);
        String strM55951f = m55951f(this.f66047A.f65400a, this.f66071y.optString("PcBackgroundColor"));
        C19666x c19666x = this.f66047A;
        C19643c c19643c = c19666x.f65419t;
        C19643c c19643c2 = c19666x.f65411l;
        String strM55951f2 = m55951f(c19643c.f65262c, this.f66063q);
        String strM55951f3 = m55951f(this.f66047A.f65410k.f65262c, this.f66063q);
        String strM55951f4 = m55951f(c19643c2.f65262c, this.f66063q);
        m55954m(c19643c, strM55951f2, this.f66051e);
        m55954m(c19643c2, strM55951f2, this.f66052f);
        m55954m(c19643c2, strM55951f2, this.f66053g);
        this.f66050d.setTextColor(Color.parseColor(strM55951f3));
        this.f66056j.setColorFilter(Color.parseColor(strM55951f3));
        this.f66048B.setBackgroundColor(Color.parseColor(strM55951f));
        this.f66057k.setVisibility(this.f66047A.f65408i ? 0 : 8);
        m55954m(c19643c2, strM55951f4, this.f66057k);
        String str = this.f66047A.f65401b;
        if (!C19598b.m55455u(str)) {
            this.f66049C.setBackgroundColor(Color.parseColor(str));
        }
        if (this.f66070x.size() > 0) {
            this.f66053g.setText(this.f66070x.get(this.f66066t).f65126e);
            this.f66050d.setText(this.f66070x.get(this.f66066t).f65126e);
            this.f66058l = new C19677d0(this.f66070x.get(this.f66066t).f65130i, "customPrefOptionType", this.f66070x.get(this.f66066t).f65128g, this.f66067u, this.f66068v, strM55951f2, this.f66047A);
        } else if (this.f66069w.size() > 0) {
            this.f66053g.setText(this.f66069w.get(this.f66066t).f65154d);
            this.f66050d.setText(this.f66069w.get(this.f66066t).f65154d);
            this.f66058l = new C19677d0(this.f66069w.get(this.f66066t).f65155e, "topicOptionType", "null", this.f66067u, this.f66068v, strM55951f2, this.f66047A);
        }
        this.f66054h.setAdapter(this.f66058l);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f66060n = null;
    }
}
