package com.onetrust.otpublishers.headless.p157UI.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.C18874b;
import com.google.android.material.bottomsheet.DialogC18873a;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19646d0;
import com.onetrust.otpublishers.headless.p157UI.adapter.C19700p;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import java.util.Map;

/* renamed from: com.onetrust.otpublishers.headless.UI.fragment.m0 */
/* loaded from: classes11.dex */
public class ViewOnClickListenerC19771m0 extends C18874b implements C19700p.a, View.OnClickListener, InterfaceC19669a {

    /* renamed from: d */
    public TextView f66025d;

    /* renamed from: e */
    public RecyclerView f66026e;

    /* renamed from: f */
    public Button f66027f;

    /* renamed from: g */
    public DialogC18873a f66028g;

    /* renamed from: h */
    public C19700p f66029h;

    /* renamed from: i */
    public RelativeLayout f66030i;

    /* renamed from: j */
    public Context f66031j;

    /* renamed from: k */
    public RelativeLayout f66032k;

    /* renamed from: l */
    public OTPublishersHeadlessSDK f66033l;

    /* renamed from: m */
    public a f66034m;

    /* renamed from: n */
    public Map<String, String> f66035n;

    /* renamed from: o */
    public Map<String, String> f66036o;

    /* renamed from: p */
    public C19646d0 f66037p;

    /* renamed from: q */
    public OTConfiguration f66038q;

    /* renamed from: r */
    public View f66039r;

    /* renamed from: s */
    public C19827c f66040s;

    /* renamed from: t */
    public String f66041t;

    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.m0$a */
    public interface a {
        /* renamed from: a */
        void mo55947a(@NonNull Map<String, String> map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m55945e(DialogInterface dialogInterface) {
        DialogC18873a dialogC18873a = (DialogC18873a) dialogInterface;
        this.f66028g = dialogC18873a;
        this.f66040s.m56040a(this.f66031j, dialogC18873a);
        this.f66028g.setCancelable(false);
        this.f66028g.setCanceledOnTouchOutside(false);
        this.f66028g.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.l0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i14, KeyEvent keyEvent) {
                return this.f66021d.m55946f(dialogInterface2, i14, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ boolean m55946f(DialogInterface dialogInterface, int i14, KeyEvent keyEvent) {
        if (!C19827c.m56037h(i14, keyEvent)) {
            return false;
        }
        this.f66036o = this.f66035n;
        dismiss();
        return false;
    }

    @Override // com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a
    /* renamed from: a */
    public void mo55683a(int i14) {
        if (i14 == 1) {
            this.f66034m.mo55947a(this.f66029h.m55753b());
            dismiss();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id4 = view.getId();
        if (id4 == C19617R.id.btn_apply_filter) {
            this.f66034m.mo55947a(this.f66029h.m55753b());
            dismiss();
        } else if (id4 == C19617R.id.ot_cancel_filter) {
            this.f66036o = this.f66035n;
            dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f66040s.m56040a(this.f66031j, this.f66028g);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        if (this.f66033l == null) {
            dismiss();
        }
        FragmentActivity activity = getActivity();
        if (C19827c.m56039j(activity, OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG)) {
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.k0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f65996a.m55945e(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0231 A[Catch: JSONException -> 0x0245, TryCatch #0 {JSONException -> 0x0245, blocks: (B:78:0x0227, B:79:0x022b, B:81:0x0231, B:83:0x0241), top: B:143:0x0227 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x029b  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater r13, android.view.ViewGroup r14, android.os.Bundle r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19771m0.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
