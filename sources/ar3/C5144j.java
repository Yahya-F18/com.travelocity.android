package ar3;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import ar3.ViewOnKeyListenerC5130a;
import ar3.ViewOnKeyListenerC5139e0;
import ar3.ViewOnKeyListenerC5150p;
import ar3.ViewOnKeyListenerC5154t;
import com.google.android.material.C18818R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.C18874b;
import com.google.android.material.bottomsheet.DialogC18873a;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Event.C19541a;
import com.onetrust.otpublishers.headless.Internal.Event.C19542b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import java.util.Map;
import org.json.JSONException;
import p330j.C35847d;

/* renamed from: ar3.j */
/* loaded from: classes11.dex */
public class C5144j extends C18874b implements ViewOnKeyListenerC5150p.a, ViewOnKeyListenerC5130a.a, ViewOnKeyListenerC5139e0.a, ViewOnKeyListenerC5154t.a {

    /* renamed from: d */
    public BottomSheetBehavior<View> f27958d;

    /* renamed from: e */
    public FrameLayout f27959e;

    /* renamed from: f */
    public DialogC18873a f27960f;

    /* renamed from: g */
    public Context f27961g;

    /* renamed from: h */
    public OTPublishersHeadlessSDK f27962h;

    /* renamed from: i */
    public C19541a f27963i;

    /* renamed from: j */
    public int f27964j;

    /* renamed from: k */
    public C19638j f27965k;

    /* renamed from: l */
    public int f27966l;

    /* renamed from: m */
    public Fragment f27967m;

    /* renamed from: n */
    public OTConfiguration f27968n;

    @NonNull
    /* renamed from: g */
    public static C5144j m24186g(@NonNull String str, @NonNull C19541a c19541a, int i14, OTConfiguration oTConfiguration) {
        C5144j c5144j = new C5144j();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, str);
        c5144j.setArguments(bundle);
        c5144j.f27963i = c19541a;
        c5144j.f27964j = i14;
        c5144j.f27968n = oTConfiguration;
        return c5144j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public /* synthetic */ boolean m24187p(DialogInterface dialogInterface, int i14, KeyEvent keyEvent) {
        if (i14 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        m24194q();
        return false;
    }

    /* renamed from: a */
    public void m24188a(int i14) {
        if (i14 == 14) {
            m24196s(OTConsentInteractionType.PC_CONFIRM, 10);
        }
        if (i14 == 11) {
            m24196s(OTConsentInteractionType.BANNER_ALLOW_ALL, 3);
        }
        if (i14 == 12) {
            m24196s(OTConsentInteractionType.BANNER_REJECT_ALL, 4);
        }
        if (i14 == 21) {
            m24196s(OTConsentInteractionType.PC_ALLOW_ALL, 8);
        }
        if (i14 == 22) {
            m24196s(OTConsentInteractionType.PC_REJECT_ALL, 9);
        }
        if (i14 == 13) {
            m24196s(OTConsentInteractionType.BANNER_CLOSE, 2);
        }
        if (i14 == 16) {
            m24196s(OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING, 2);
        }
        if (i14 == 15) {
            this.f27966l = 3;
            m24195r(2);
            m24193o(null, false, false);
        }
        if (i14 == 17) {
            this.f27966l = 5;
            m24193o(null, false, false);
        }
        if (i14 == 18) {
            this.f27966l = 4;
            m24193o(null, false, true);
        }
        if (i14 == 32) {
            m24196s(OTConsentInteractionType.VENDOR_LIST_REJECT_ALL, 20);
        }
        if (i14 == 31) {
            m24196s(OTConsentInteractionType.VENDOR_LIST_ALLOW_ALL, 19);
        }
        if (i14 == 33) {
            m24196s(OTConsentInteractionType.VENDOR_LIST_CONFIRM, 14);
        }
        if (i14 == 23) {
            m24194q();
        }
        if (i14 == 42) {
            m24196s(OTConsentInteractionType.SDK_LIST_REJECT_ALL, 22);
        }
        if (i14 == 41) {
            m24196s(OTConsentInteractionType.SDK_LIST_ALLOW_ALL, 21);
        }
        if (i14 == 43) {
            m24196s(OTConsentInteractionType.SDK_LIST_CONFIRM, 23);
        }
    }

    /* renamed from: f */
    public final int m24189f() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (getActivity() != null) {
            getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        } else {
            OTLogger.m55341a(6, "OneTrust", "TV: getActivity() returned null");
        }
        return displayMetrics.heightPixels;
    }

    /* renamed from: h */
    public final /* synthetic */ void m24190h(DialogInterface dialogInterface) {
        DialogC18873a dialogC18873a = (DialogC18873a) dialogInterface;
        this.f27960f = dialogC18873a;
        m24191m(dialogC18873a);
        FrameLayout frameLayout = (FrameLayout) this.f27960f.findViewById(C18818R.id.design_bottom_sheet);
        this.f27959e = frameLayout;
        if (frameLayout != null) {
            this.f27958d = BottomSheetBehavior.m50089G(frameLayout);
        }
        this.f27960f.setCancelable(false);
        this.f27960f.setCanceledOnTouchOutside(false);
        this.f27958d.m50144k0(true);
        this.f27958d.m50137d0(false);
        this.f27958d.m50140g0(m24189f());
        this.f27960f.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: ar3.i
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i14, KeyEvent keyEvent) {
                return this.f27957d.m24187p(dialogInterface2, i14, keyEvent);
            }
        });
    }

    /* renamed from: m */
    public final void m24191m(DialogC18873a dialogC18873a) {
        if (getActivity() != null && dialogC18873a == null) {
            OTLogger.m55341a(3, "OTTV", "setupFullHeight: null instance found, recreating bottomSheetDialog");
            dialogC18873a = new DialogC18873a(getActivity());
        }
        FrameLayout frameLayout = (FrameLayout) dialogC18873a.findViewById(C19617R.id.design_bottom_sheet);
        this.f27959e = frameLayout;
        if (frameLayout != null) {
            this.f27958d = BottomSheetBehavior.m50089G(frameLayout);
            ViewGroup.LayoutParams layoutParams = this.f27959e.getLayoutParams();
            int iM24189f = m24189f();
            if (layoutParams != null) {
                layoutParams.height = iM24189f;
            }
            this.f27959e.setLayoutParams(layoutParams);
            this.f27958d.m50145l0(3);
        }
    }

    /* renamed from: n */
    public final void m24192n(String str, int i14) throws JSONException {
        OTLogger.m55341a(4, "OneTrust", "Saving Consent on BG thread");
        this.f27962h.saveConsent(str);
        this.f27965k.m55617v(new C19542b(i14), this.f27963i);
        C19542b c19542b = new C19542b(17);
        c19542b.f64779d = str;
        this.f27965k.m55617v(c19542b, this.f27963i);
    }

    /* renamed from: o */
    public final void m24193o(Map<String, String> map, boolean z14, boolean z15) {
        this.f27965k.m55617v(new C19542b(12), this.f27963i);
        C19541a c19541a = this.f27963i;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f27962h;
        OTConfiguration oTConfiguration = this.f27968n;
        ViewOnKeyListenerC5139e0 viewOnKeyListenerC5139e0 = new ViewOnKeyListenerC5139e0();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        viewOnKeyListenerC5139e0.setArguments(bundle);
        viewOnKeyListenerC5139e0.f27879g = c19541a;
        viewOnKeyListenerC5139e0.f27878f = this;
        viewOnKeyListenerC5139e0.f27877e = oTPublishersHeadlessSDK;
        viewOnKeyListenerC5139e0.f27890r = oTPublishersHeadlessSDK.getOtVendorUtils();
        viewOnKeyListenerC5139e0.f27889q = z14;
        viewOnKeyListenerC5139e0.f27888p = map;
        viewOnKeyListenerC5139e0.f27873K = OTVendorListMode.IAB;
        viewOnKeyListenerC5139e0.f27875M = oTConfiguration;
        if (z15) {
            viewOnKeyListenerC5139e0.f27873K = OTVendorListMode.GOOGLE;
        }
        getChildFragmentManager().m18184r().m18387r(C19617R.id.tv_main_lyt, viewOnKeyListenerC5139e0).m18385h(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG).mo18250i();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m24191m(this.f27960f);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00dc  */
    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ar3.C5144j.onCreate(android.os.Bundle):void");
    }

    @Override // com.google.android.material.bottomsheet.C18874b, androidx.appcompat.app.C1575q, androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ar3.h
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f27956a.m24190h(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.f27961g;
        int i14 = C19617R.layout.ot_pc_main_tvfragment;
        return new C19598b().m55460E(context) ? layoutInflater.cloneInContext(new C35847d(context, C19617R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i14, viewGroup, false) : layoutInflater.inflate(i14, viewGroup, false);
    }

    /* renamed from: q */
    public final void m24194q() {
        String str;
        int i14 = this.f27966l;
        String str2 = OTConsentInteractionType.PC_CLOSE;
        if (i14 == 0) {
            this.f27965k.m55617v(new C19542b(2), this.f27963i);
            str = OTConsentInteractionType.BANNER_CLOSE;
        } else {
            str = OTConsentInteractionType.PC_CLOSE;
        }
        if (this.f27966l == 1) {
            this.f27965k.m55617v(new C19542b(6), this.f27963i);
            this.f27966l = 0;
        } else {
            str2 = str;
        }
        if (this.f27966l == 3) {
            this.f27965k.m55617v(new C19542b(13), this.f27963i);
            this.f27966l = 0;
        }
        int i15 = this.f27966l;
        if (i15 == 4 || 5 == i15) {
            this.f27965k.m55617v(new C19542b(13), this.f27963i);
            this.f27966l = 1;
        }
        if (this.f27966l == 6) {
            this.f27965k.m55617v(new C19542b(26), this.f27963i);
            this.f27966l = 1;
        }
        if (!str2.equals(OTConsentInteractionType.BANNER_CLOSE)) {
            getChildFragmentManager().m18159g1();
        }
        if (getChildFragmentManager().m18199w0() > 1 || str2.equals(OTConsentInteractionType.BANNER_CLOSE)) {
            return;
        }
        C19542b c19542b = new C19542b(17);
        c19542b.f64779d = str2;
        this.f27965k.m55617v(c19542b, this.f27963i);
        dismiss();
    }

    /* renamed from: r */
    public final void m24195r(int i14) {
        Fragment fragment = this.f27967m;
        if (fragment == null || fragment.getArguments() == null) {
            return;
        }
        this.f27967m.getArguments().putInt("OT_TV_FOCUSED_BTN", i14);
    }

    /* renamed from: s */
    public final void m24196s(@NonNull final String str, final int i14) {
        new Thread(new Runnable() { // from class: ar3.g
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.f27953d.m24192n(str, i14);
            }
        }).start();
        dismiss();
    }

    /* renamed from: t */
    public final void m24197t() {
        this.f27966l = 1;
        C19541a c19541a = this.f27963i;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f27962h;
        OTConfiguration oTConfiguration = this.f27968n;
        ViewOnKeyListenerC5150p viewOnKeyListenerC5150p = new ViewOnKeyListenerC5150p();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        viewOnKeyListenerC5150p.setArguments(bundle);
        viewOnKeyListenerC5150p.f28014g = c19541a;
        viewOnKeyListenerC5150p.f28013f = this;
        viewOnKeyListenerC5150p.f28012e = oTPublishersHeadlessSDK;
        viewOnKeyListenerC5150p.f28029v = oTConfiguration;
        getChildFragmentManager().m18184r().m18387r(C19617R.id.tv_main_lyt, viewOnKeyListenerC5150p).m18385h(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG).mo18250i();
    }
}
