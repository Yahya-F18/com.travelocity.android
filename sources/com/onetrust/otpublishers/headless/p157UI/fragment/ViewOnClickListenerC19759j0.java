package com.onetrust.otpublishers.headless.p157UI.fragment;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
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
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.utils.Constants;
import com.google.android.material.bottomsheet.C18874b;
import com.google.android.material.bottomsheet.DialogC18873a;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Event.C19541a;
import com.onetrust.otpublishers.headless.Internal.Event.C19542b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Network.C19588k;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19633e;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19664v;
import com.onetrust.otpublishers.headless.p157UI.adapter.C19696n;
import com.onetrust.otpublishers.headless.p157UI.adapter.InterfaceC19708t;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19828d;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19830f;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import p308i3.C33545c;
import p423m3.C46023c1;

/* renamed from: com.onetrust.otpublishers.headless.UI.fragment.j0 */
/* loaded from: classes11.dex */
public class ViewOnClickListenerC19759j0 extends C18874b implements View.OnClickListener, InterfaceC19669a, InterfaceC19708t {

    /* renamed from: A */
    public OTPublishersHeadlessSDK f65930A;

    /* renamed from: B */
    public OTVendorListFragment f65931B;

    /* renamed from: C */
    public OTSDKListFragment f65932C;

    /* renamed from: D */
    public InterfaceC19669a f65933D;

    /* renamed from: F */
    public OTConfiguration f65935F;

    /* renamed from: G */
    public C19638j f65936G;

    /* renamed from: H */
    public C19664v f65937H;

    /* renamed from: I */
    public View f65938I;

    /* renamed from: J */
    public View f65939J;

    /* renamed from: K */
    public View f65940K;

    /* renamed from: L */
    public View f65941L;

    /* renamed from: M */
    public View f65942M;

    /* renamed from: N */
    public View f65943N;

    /* renamed from: O */
    public TextView f65944O;

    /* renamed from: P */
    public C19828d f65945P;

    /* renamed from: Q */
    public TextView f65946Q;

    /* renamed from: R */
    public TextView f65947R;

    /* renamed from: S */
    public View f65948S;

    /* renamed from: T */
    public View f65949T;

    /* renamed from: U */
    public int f65950U;

    /* renamed from: V */
    public boolean f65951V;

    /* renamed from: d */
    public TextView f65953d;

    /* renamed from: e */
    public TextView f65954e;

    /* renamed from: f */
    public TextView f65955f;

    /* renamed from: g */
    public TextView f65956g;

    /* renamed from: h */
    public TextView f65957h;

    /* renamed from: i */
    public TextView f65958i;

    /* renamed from: j */
    public TextView f65959j;

    /* renamed from: k */
    public TextView f65960k;

    /* renamed from: l */
    public TextView f65961l;

    /* renamed from: m */
    public TextView f65962m;

    /* renamed from: n */
    public RecyclerView f65963n;

    /* renamed from: o */
    public Button f65964o;

    /* renamed from: p */
    public Button f65965p;

    /* renamed from: q */
    public Button f65966q;

    /* renamed from: r */
    public DialogC18873a f65967r;

    /* renamed from: s */
    public ImageView f65968s;

    /* renamed from: t */
    public ImageView f65969t;

    /* renamed from: u */
    public ImageView f65970u;

    /* renamed from: v */
    public TextView f65971v;

    /* renamed from: w */
    public Button f65972w;

    /* renamed from: x */
    public RelativeLayout f65973x;

    /* renamed from: y */
    public Context f65974y;

    /* renamed from: z */
    public RelativeLayout f65975z;

    /* renamed from: E */
    public C19541a f65934E = new C19541a();

    /* renamed from: W */
    public boolean f65952W = true;

    @NonNull
    /* renamed from: e */
    public static ViewOnClickListenerC19759j0 m55878e(@NonNull String str, C19541a c19541a, OTConfiguration oTConfiguration) {
        ViewOnClickListenerC19759j0 viewOnClickListenerC19759j0 = new ViewOnClickListenerC19759j0();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, str);
        viewOnClickListenerC19759j0.setArguments(bundle);
        viewOnClickListenerC19759j0.f65934E = c19541a;
        viewOnClickListenerC19759j0.f65935F = oTConfiguration;
        return viewOnClickListenerC19759j0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public /* synthetic */ void m55879g(DialogInterface dialogInterface) {
        this.f65967r = (DialogC18873a) dialogInterface;
        if (C19827c.m56039j(getActivity(), "OT_PConCreateDialog")) {
            this.f65936G.m55613n(requireActivity(), this.f65967r);
        }
        this.f65967r.setCancelable(false);
        this.f65967r.setCanceledOnTouchOutside(false);
        this.f65967r.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.i0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i14, KeyEvent keyEvent) {
                return this.f65926d.m55880r(dialogInterface2, i14, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public /* synthetic */ boolean m55880r(DialogInterface dialogInterface, int i14, KeyEvent keyEvent) {
        if (i14 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        this.f65936G.m55617v(new C19542b(6), this.f65934E);
        m55881f(2, true);
        return true;
    }

    @Override // com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a
    /* renamed from: a */
    public void mo55683a(int i14) {
        if (i14 == 1) {
            m55881f(i14, false);
        }
        if (i14 == 3) {
            OTVendorListFragment oTVendorListFragmentM55942a = OTVendorListFragment.f65998q.m55942a(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, this.f65934E, this.f65935F);
            this.f65931B = oTVendorListFragmentM55942a;
            oTVendorListFragmentM55942a.m55932d(this.f65930A);
        }
    }

    /* renamed from: f */
    public void m55881f(int i14, boolean z14) {
        dismiss();
        InterfaceC19669a interfaceC19669a = this.f65933D;
        if (interfaceC19669a != null) {
            interfaceC19669a.mo55683a(i14);
        } else if (z14) {
            m55887q(OTConsentInteractionType.PC_CLOSE);
        }
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: h */
    public final void m55882h(C19633e c19633e) {
        this.f65941L.setVisibility(c19633e.f65224m);
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: m */
    public final void m55883m(@NonNull C19633e c19633e, @NonNull Button button) {
        button.setText(c19633e.mo55574a());
        button.setVisibility(c19633e.f65224m);
        button.setTextColor(Color.parseColor(c19633e.mo55576c()));
        if (!C19598b.m55455u(c19633e.f65298a.f65321b)) {
            button.setTextSize(Float.parseFloat(c19633e.f65226o));
        }
        this.f65936G.m55615q(button, c19633e.f65298a, this.f65935F);
        C19638j.m55596k(this.f65974y, button, c19633e.f65227p, c19633e.f65299b, c19633e.f65301d);
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: n */
    public final void m55884n(@NonNull C19633e c19633e, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull Button button) {
        imageView.setVisibility(c19633e.f65224m);
        imageView.setContentDescription(c19633e.mo55574a());
        textView.setVisibility(c19633e.f65228q);
        imageView.getDrawable().setTint(Color.parseColor(c19633e.mo55576c()));
        int i14 = 0;
        if (c19633e.f65229r == 0) {
            button.setVisibility(0);
            button.setText(c19633e.mo55574a());
            button.setTextColor(Color.parseColor(c19633e.mo55576c()));
            if (!C19598b.m55455u(c19633e.f65298a.f65321b)) {
                button.setTextSize(Float.parseFloat(c19633e.f65226o));
            }
            this.f65936G.m55615q(button, c19633e.f65298a, this.f65935F);
            C19638j.m55596k(this.f65974y, button, c19633e.f65227p, c19633e.f65299b, c19633e.f65301d);
        } else if (c19633e.f65228q == 0) {
            textView.setText(c19633e.mo55574a());
            textView.setTextColor(Color.parseColor(c19633e.mo55576c()));
            C19664v c19664v = this.f65937H;
            if (c19664v == null || c19664v.f65370a) {
                textView.setPaintFlags(textView.getPaintFlags() | 8);
            }
        }
        View view = this.f65942M;
        if (c19633e.f65228q == 8 && c19633e.f65224m == 8 && c19633e.f65229r == 8) {
            i14 = 8;
        }
        view.setVisibility(i14);
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: o */
    public final void m55885o(C19633e c19633e, TextView textView) {
        this.f65936G.m55611l(this.f65974y, textView, c19633e.mo55574a());
        textView.setVisibility(c19633e.f65224m);
        textView.setTextColor(Color.parseColor(c19633e.mo55576c()));
        C19638j.m55600u(textView, c19633e.f65225n);
        if (!C19598b.m55455u(c19633e.f65226o)) {
            textView.setTextSize(Float.parseFloat(c19633e.f65226o));
        }
        this.f65936G.m55616t(textView, c19633e.f65298a, this.f65935F);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        int id4 = view.getId();
        if (id4 == C19617R.id.btn_allow_all) {
            this.f65930A.saveConsent(OTConsentInteractionType.PC_ALLOW_ALL);
            this.f65936G.m55617v(new C19542b(8), this.f65934E);
            m55887q(OTConsentInteractionType.PC_ALLOW_ALL);
            m55881f(1, false);
            return;
        }
        if (id4 == C19617R.id.btn_confirm_choices) {
            this.f65930A.saveConsent(OTConsentInteractionType.PC_CONFIRM);
            this.f65936G.m55617v(new C19542b(10), this.f65934E);
            m55887q(OTConsentInteractionType.PC_CONFIRM);
            m55881f(1, false);
            return;
        }
        if (id4 == C19617R.id.close_pc || id4 == C19617R.id.close_pc_text || id4 == C19617R.id.close_pc_button) {
            this.f65936G.m55617v(new C19542b(6), this.f65934E);
            m55881f(2, true);
            return;
        }
        if (id4 == C19617R.id.btn_reject_PC) {
            this.f65930A.saveConsent(OTConsentInteractionType.PC_REJECT_ALL);
            this.f65936G.m55617v(new C19542b(9), this.f65934E);
            m55887q(OTConsentInteractionType.PC_REJECT_ALL);
            m55881f(1, false);
            return;
        }
        if (id4 == C19617R.id.view_all_vendors) {
            if (this.f65931B.isAdded() || getActivity() == null) {
                OTLogger.m55341a(6, "PreferenceCenter", "Show Vendors: Fragment already added or getActivity() returned null");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("IS_FILTERED_VENDOR_LIST", false);
            this.f65931B.setArguments(bundle);
            OTVendorListFragment oTVendorListFragment = this.f65931B;
            oTVendorListFragment.f66005i = this;
            oTVendorListFragment.show(requireActivity().getSupportFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
            this.f65936G.m55617v(new C19542b(12), this.f65934E);
            return;
        }
        if (id4 == C19617R.id.cookie_policy_link) {
            C19598b.m55451q(this.f65974y, this.f65945P.f66285q);
            return;
        }
        if (id4 == C19617R.id.text_copy) {
            Context context = this.f65974y;
            ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("copiedText", this.f65959j.getText().toString()));
            Toast.makeText(context, "Data Copied to Clipboard", 0).show();
            return;
        }
        if (id4 == C19617R.id.view_all_sdks) {
            if (this.f65932C.isAdded() || getActivity() == null) {
                OTLogger.m55341a(6, "PreferenceCenter", "renderSDKListFragment: Fragment already added or getActivity() returned null");
                return;
            }
            Bundle bundle2 = new Bundle();
            C19830f c19830f = new C19830f();
            c19830f.m56073c(this.f65974y, this.f65950U, this.f65930A);
            if (((ArrayList) c19830f.m56072b(C19573z.m55323i(c19830f.f66312b))).isEmpty()) {
                this.f65952W = false;
            }
            bundle2.putString("OT_GROUP_ID_LIST", c19830f.m56072b(C19573z.m55323i(c19830f.f66312b)).toString());
            bundle2.putString("sdkLevelOptOutShow", this.f65945P.f66261H);
            C19633e c19633e = this.f65945P.f66291w;
            bundle2.putString("ALWAYS_ACTIVE_TEXT", c19633e.mo55574a());
            bundle2.putString("ALWAYS_ACTIVE_TEXT_COLOR", c19633e.mo55576c());
            this.f65932C.setArguments(bundle2);
            this.f65932C.show(requireActivity().getSupportFragmentManager(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f65936G.m55613n(getActivity(), this.f65967r);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Context applicationContext;
        super.onCreate(bundle);
        setRetainInstance(true);
        if (C19827c.m56039j(getContext(), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG) && (applicationContext = requireContext().getApplicationContext()) != null && this.f65930A == null) {
            this.f65930A = new OTPublishersHeadlessSDK(applicationContext);
        }
        FragmentActivity activity = getActivity();
        if (C19827c.m56039j(activity, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f65922a.m55879g(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z14;
        this.f65974y = getContext();
        OTVendorListFragment oTVendorListFragmentM55942a = OTVendorListFragment.f65998q.m55942a(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, this.f65934E, this.f65935F);
        this.f65931B = oTVendorListFragmentM55942a;
        oTVendorListFragmentM55942a.m55932d(this.f65930A);
        OTConfiguration oTConfiguration = this.f65935F;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG, "fragmentTag");
        Bundle bundleM99648b = C33545c.m99648b(TuplesKt.m122991a(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG));
        OTSDKListFragment oTSDKListFragment = new OTSDKListFragment();
        oTSDKListFragment.setArguments(bundleM99648b);
        oTSDKListFragment.f65785g = oTConfiguration;
        this.f65932C = oTSDKListFragment;
        Intrinsics.checkNotNullParameter(this, "listener");
        oTSDKListFragment.f65787i = this;
        OTSDKListFragment oTSDKListFragment2 = this.f65932C;
        OTPublishersHeadlessSDK otPublishersHeadlessSDK = this.f65930A;
        oTSDKListFragment2.getClass();
        Intrinsics.checkNotNullParameter(otPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        oTSDKListFragment2.f65784f = otPublishersHeadlessSDK;
        C19638j c19638j = new C19638j();
        this.f65936G = c19638j;
        View viewM55605c = c19638j.m55605c(this.f65974y, layoutInflater, viewGroup, C19617R.layout.fragment_ot_pc);
        RecyclerView recyclerView = (RecyclerView) viewM55605c.findViewById(C19617R.id.preferences_list);
        this.f65963n = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.f65963n.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f65963n.setNestedScrollingEnabled(false);
        this.f65973x = (RelativeLayout) viewM55605c.findViewById(C19617R.id.pc_layout);
        this.f65975z = (RelativeLayout) viewM55605c.findViewById(C19617R.id.footer_layout);
        this.f65954e = (TextView) viewM55605c.findViewById(C19617R.id.main_text);
        this.f65955f = (TextView) viewM55605c.findViewById(C19617R.id.preferences_header);
        this.f65965p = (Button) viewM55605c.findViewById(C19617R.id.btn_confirm_choices);
        this.f65953d = (TextView) viewM55605c.findViewById(C19617R.id.main_info_text);
        this.f65968s = (ImageView) viewM55605c.findViewById(C19617R.id.close_pc);
        this.f65971v = (TextView) viewM55605c.findViewById(C19617R.id.close_pc_text);
        this.f65972w = (Button) viewM55605c.findViewById(C19617R.id.close_pc_button);
        this.f65946Q = (TextView) viewM55605c.findViewById(C19617R.id.ot_pc_vendor_sdk_list_section_header);
        this.f65947R = (TextView) viewM55605c.findViewById(C19617R.id.view_all_sdks);
        this.f65948S = viewM55605c.findViewById(C19617R.id.ot_pc_vendor_sdk_list_header_line_break);
        this.f65949T = viewM55605c.findViewById(C19617R.id.ot_pc_vendor_list_line_break);
        this.f65956g = (TextView) viewM55605c.findViewById(C19617R.id.view_all_vendors);
        this.f65966q = (Button) viewM55605c.findViewById(C19617R.id.btn_reject_PC);
        this.f65964o = (Button) viewM55605c.findViewById(C19617R.id.btn_allow_all);
        this.f65957h = (TextView) viewM55605c.findViewById(C19617R.id.cookie_policy_link);
        this.f65969t = (ImageView) viewM55605c.findViewById(C19617R.id.pc_logo);
        this.f65970u = (ImageView) viewM55605c.findViewById(C19617R.id.text_copy);
        this.f65938I = viewM55605c.findViewById(C19617R.id.ot_pc_vendor_sdk_list_section_divider);
        this.f65943N = viewM55605c.findViewById(C19617R.id.dsId_divider);
        this.f65939J = viewM55605c.findViewById(C19617R.id.ot_pc_allow_all_layout_top_divider);
        this.f65940K = viewM55605c.findViewById(C19617R.id.ot_pc_preferences_header_top_divider);
        this.f65941L = viewM55605c.findViewById(C19617R.id.ot_pc_preferences_list_top_divider);
        this.f65942M = viewM55605c.findViewById(C19617R.id.pc_title_divider);
        this.f65958i = (TextView) viewM55605c.findViewById(C19617R.id.dsid_title);
        this.f65959j = (TextView) viewM55605c.findViewById(C19617R.id.dsid);
        this.f65960k = (TextView) viewM55605c.findViewById(C19617R.id.time_stamp);
        this.f65961l = (TextView) viewM55605c.findViewById(C19617R.id.time_stamp_title);
        this.f65962m = (TextView) viewM55605c.findViewById(C19617R.id.dsid_description);
        this.f65944O = (TextView) viewM55605c.findViewById(C19617R.id.view_powered_by_logo);
        this.f65936G.m55614p(this.f65975z, this.f65974y);
        this.f65964o.setOnClickListener(this);
        this.f65968s.setOnClickListener(this);
        this.f65971v.setOnClickListener(this);
        this.f65972w.setOnClickListener(this);
        this.f65965p.setOnClickListener(this);
        this.f65966q.setOnClickListener(this);
        this.f65957h.setOnClickListener(this);
        this.f65956g.setOnClickListener(this);
        this.f65947R.setOnClickListener(this);
        this.f65970u.setOnClickListener(this);
        this.f65945P = new C19828d();
        if (C19827c.m56039j(this.f65974y, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            C19827c.m56036g("PreferenceCenter", this.f65974y, viewM55605c);
            int iM55593b = C19638j.m55593b(this.f65974y, this.f65935F);
            this.f65950U = iM55593b;
            if (!this.f65945P.m56053m(this.f65930A, this.f65974y, iM55593b)) {
                dismiss();
            }
            this.f65937H = this.f65945P.f66290v;
            try {
                new C19830f().m56073c(this.f65974y, this.f65950U, this.f65930A);
                this.f65952W = !((ArrayList) r13.m56072b(C19573z.m55323i(r13.f66312b))).isEmpty();
                Context context = this.f65974y;
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                String str = "";
                if (C19573z.m55339y(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                    sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z14 = true;
                } else {
                    sharedPreferencesC19595f = null;
                    z14 = false;
                }
                if (z14) {
                    sharedPreferences = sharedPreferencesC19595f;
                }
                String string = sharedPreferences.getString("OT_TEMPLATE_TYPE", "");
                if (!C19598b.m55455u(string)) {
                    str = string;
                }
                this.f65951V = "IAB2".equalsIgnoreCase(str) || "IAB2V2".equalsIgnoreCase(str);
                m55885o(this.f65945P.f66269a, this.f65954e);
                C46023c1.m145023o0(this.f65954e, true);
                m55885o(this.f65945P.f66270b, this.f65953d);
                m55885o(this.f65945P.f66273e, this.f65957h);
                C19827c.m56034e(this.f65957h, this.f65945P.f66289u.f65391D.m55663a());
                TextView textView = this.f65957h;
                C19664v c19664v = this.f65937H;
                if (c19664v == null || c19664v.f65370a) {
                    textView.setPaintFlags(textView.getPaintFlags() | 8);
                }
                m55885o(this.f65945P.f66274f, this.f65946Q);
                C46023c1.m145023o0(this.f65946Q, true);
                m55885o(this.f65945P.f66275g, this.f65956g);
                m55885o(this.f65945P.f66276h, this.f65947R);
                String str2 = this.f65945P.f66287s;
                if (!C19598b.m55455u(str2)) {
                    C19636h.m55582e(this.f65956g, str2);
                    C19636h.m55582e(this.f65947R, str2);
                    C19638j.m55599s(this.f65970u, str2);
                }
                m55888s();
                C19633e c19633e = this.f65945P.f66278j;
                m55885o(c19633e, this.f65955f);
                C46023c1.m145023o0(this.f65955f, true);
                m55883m(this.f65945P.f66279k, this.f65964o);
                m55883m(this.f65945P.f66280l, this.f65966q);
                m55883m(this.f65945P.f66281m, this.f65965p);
                this.f65963n.setAdapter(new C19696n(this.f65974y, this.f65945P, this.f65930A, this.f65934E, this, this.f65935F));
                String str3 = this.f65945P.f66286r;
                this.f65973x.setBackgroundColor(Color.parseColor(str3));
                this.f65963n.setBackgroundColor(Color.parseColor(str3));
                this.f65975z.setBackgroundColor(Color.parseColor(str3));
                OTLogger.m55341a(3, "OT_Automation", "BG color PC: " + str3);
                m55884n(this.f65945P.f66282n, this.f65968s, this.f65971v, this.f65972w);
                m55890u();
                if (this.f65945P.f66263J) {
                    C19638j.m55597o(this.f65943N, 10);
                    C19638j.m55597o(this.f65938I, 10);
                    C19638j.m55597o(this.f65939J, 10);
                    C19638j.m55597o(this.f65940K, 10);
                }
                m55882h(c19633e);
                m55889t();
                this.f65945P.m56044d(this.f65944O, this.f65935F);
                m55891v();
                return viewM55605c;
            } catch (RuntimeException e14) {
                OTLogger.m55341a(6, "PreferenceCenter", "error while populating  PC fields" + e14.getMessage());
            }
        }
        return viewM55605c;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f65934E = null;
    }

    /* renamed from: p */
    public final void m55886p(@NonNull C19828d c19828d, @NonNull TextView textView) {
        C19643c c19643c;
        C19633e c19633e;
        if (textView.equals(this.f65958i)) {
            c19828d.m56046f(textView, c19828d.f66294z, c19828d.f66289u.f65412m.f65264e);
            textView.setText(c19828d.f66255B.f65264e);
            c19828d.m56045e(textView, c19828d.f66255B, c19828d.f66278j, this.f65935F);
            this.f65970u.setContentDescription(c19828d.f66289u.f65394G.m55662a());
            return;
        }
        if (textView.equals(this.f65962m)) {
            c19828d.m56046f(textView, c19828d.f66254A, c19828d.f66289u.f65417r.f65264e);
            this.f65936G.m55611l(this.f65974y, textView, c19828d.f66256C.f65264e);
            c19643c = c19828d.f66256C;
            c19633e = c19828d.f66270b;
        } else {
            if (textView.equals(this.f65959j)) {
                textView.setText(c19828d.f66257D.f65264e);
                c19643c = c19828d.f66257D;
            } else if (textView.equals(this.f65961l)) {
                textView.setText(c19828d.f66259F.f65264e);
                c19643c = c19828d.f66259F;
                c19633e = c19828d.f66278j;
            } else {
                if (!textView.equals(this.f65960k)) {
                    return;
                }
                textView.setText(c19828d.f66258E.f65264e);
                c19643c = c19828d.f66258E;
            }
            c19633e = c19828d.f66292x;
        }
        c19828d.m56045e(textView, c19643c, c19633e, this.f65935F);
    }

    /* renamed from: q */
    public final void m55887q(@NonNull String str) {
        C19542b c19542b = new C19542b(17);
        c19542b.f64779d = str;
        this.f65936G.m55617v(c19542b, this.f65934E);
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: s */
    public final void m55888s() {
        String proxyDomainURLString;
        String str;
        C19633e c19633e = this.f65945P.f66277i;
        this.f65969t.setVisibility(c19633e.f65224m);
        ImageView imageView = this.f65969t;
        String str2 = this.f65945P.f66289u.f65388A.f65332c;
        if (str2 == null) {
            str2 = "";
        }
        imageView.setContentDescription(str2);
        if (c19633e.f65224m == 0) {
            if (C19573z.m55314G(this.f65974y)) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, getResources().getDimensionPixelSize(C19617R.dimen.ot_image_height));
                layoutParams.addRule(18);
                layoutParams.setMargins(0, getResources().getDimensionPixelSize(C19617R.dimen.ot_logo_margin), getResources().getDimensionPixelSize(C19617R.dimen.ot_logo_margin), 0);
                this.f65969t.setMaxHeight(getResources().getDimensionPixelSize(C19617R.dimen.ot_image_height));
                this.f65969t.setMaxWidth(getResources().getDimensionPixelSize(C19617R.dimen.ot_image_width));
                this.f65969t.setLayoutParams(layoutParams);
            }
            if (new C19593d(this.f65974y, "OTT_DEFAULT_USER").m55392a().getBoolean("OTT_LOAD_OFFLINE_DATA", false)) {
                OTConfiguration oTConfiguration = this.f65935F;
                if (oTConfiguration == null || oTConfiguration.getPcLogo() == null) {
                    return;
                } else {
                    str = "Loading offline logo for PC.";
                }
            } else {
                if (!new C19593d(this.f65974y, "OTT_DEFAULT_USER").m55392a().getBoolean("OTT_OFFLINE_DATA_SET_FLAG", false) || new C19588k().m55381a(this.f65974y)) {
                    String strMo55574a = c19633e.mo55574a();
                    try {
                        proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.PCLogo(new URL(strMo55574a)));
                    } catch (MalformedURLException e14) {
                        OTLogger.m55341a(6, "PreferenceCenter", "Error while fetching PC Logo using proxy" + e14.getMessage());
                        proxyDomainURLString = null;
                    }
                    C19573z.m55332r(this.f65969t, proxyDomainURLString, strMo55574a, C19617R.drawable.ic_ot, Constants.LX_LAST_PAGE_INDEX, "Preference Center");
                    return;
                }
                OTConfiguration oTConfiguration2 = this.f65935F;
                if (oTConfiguration2 == null || oTConfiguration2.getPcLogo() == null) {
                    return;
                } else {
                    str = "Loading offline set logo for PC.";
                }
            }
            OTLogger.m55341a(3, "PreferenceCenter", str);
            this.f65969t.setImageDrawable(this.f65935F.getPcLogo());
        }
    }

    /* renamed from: t */
    public final void m55889t() {
        C19828d c19828d = this.f65945P;
        if (c19828d.f66294z != null) {
            m55886p(c19828d, this.f65958i);
            C19828d c19828d2 = this.f65945P;
            if (c19828d2.f66254A != null) {
                m55886p(c19828d2, this.f65962m);
            } else {
                this.f65962m.setVisibility(8);
            }
            m55886p(this.f65945P, this.f65959j);
        } else {
            this.f65958i.setVisibility(8);
            this.f65959j.setVisibility(8);
            this.f65962m.setVisibility(8);
            this.f65970u.setVisibility(8);
            this.f65943N.setVisibility(8);
        }
        if (InterfaceC20301b.a.f69438p.equals(this.f65945P.f66260G)) {
            m55886p(this.f65945P, this.f65961l);
            m55886p(this.f65945P, this.f65960k);
        } else {
            this.f65961l.setVisibility(8);
            this.f65960k.setVisibility(8);
        }
    }

    /* renamed from: u */
    public final void m55890u() {
        String str = this.f65945P.f66288t;
        OTLogger.m55341a(3, "OT_Automation", "setSectionDividerColor PC: " + str);
        C19827c.m56032c(this.f65938I, str);
        C19827c.m56032c(this.f65939J, str);
        C19827c.m56032c(this.f65948S, str);
        C19827c.m56032c(this.f65949T, str);
        C19827c.m56032c(this.f65940K, str);
        C19827c.m56032c(this.f65941L, str);
        C19827c.m56032c(this.f65943N, str);
    }

    /* renamed from: v */
    public final void m55891v() {
        if (!this.f65951V) {
            this.f65949T.setVisibility(8);
        }
        if (this.f65946Q.getVisibility() == 8) {
            this.f65948S.setVisibility(8);
        }
        if (!this.f65945P.f66264K || !this.f65952W) {
            this.f65949T.setVisibility(8);
            if (!this.f65951V) {
                this.f65946Q.setVisibility(8);
                this.f65948S.setVisibility(8);
                this.f65940K.setVisibility(8);
            }
        }
        if (this.f65945P.f66284p.length() > 0) {
            return;
        }
        this.f65947R.setVisibility(8);
    }

    @Override // com.onetrust.otpublishers.headless.p157UI.adapter.InterfaceC19708t
    /* renamed from: a */
    public void mo55773a() {
        if (this.f65963n.getAdapter() != null) {
            C19696n c19696n = (C19696n) this.f65963n.getAdapter();
            C19828d c19828d = c19696n.f65636o;
            c19696n.f65628g = c19828d.f66284p;
            c19696n.f65632k = c19828d.f66289u;
            c19696n.notifyDataSetChanged();
        }
    }
}
