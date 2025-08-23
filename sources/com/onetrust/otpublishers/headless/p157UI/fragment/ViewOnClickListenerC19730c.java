package com.onetrust.otpublishers.headless.p157UI.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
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
import com.expedia.bookings.utils.Constants;
import com.google.android.material.bottomsheet.C18874b;
import com.google.android.material.bottomsheet.DialogC18873a;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19545b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentUICallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19642b0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19661s;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19828d;
import java.net.MalformedURLException;
import java.net.URL;
import org.json.JSONException;
import p005a3.C0149a;

/* renamed from: com.onetrust.otpublishers.headless.UI.fragment.c */
/* loaded from: classes11.dex */
public class ViewOnClickListenerC19730c extends C18874b implements View.OnClickListener, InterfaceC19669a {

    /* renamed from: d */
    public Context f65804d;

    /* renamed from: e */
    public TextView f65805e;

    /* renamed from: f */
    public TextView f65806f;

    /* renamed from: g */
    public Button f65807g;

    /* renamed from: h */
    public Button f65808h;

    /* renamed from: i */
    public ImageView f65809i;

    /* renamed from: j */
    public DialogC18873a f65810j;

    /* renamed from: k */
    public RelativeLayout f65811k;

    /* renamed from: l */
    public TextView f65812l;

    /* renamed from: m */
    public C19638j f65813m;

    /* renamed from: n */
    public OTConfiguration f65814n;

    /* renamed from: o */
    public OTPublishersHeadlessSDK f65815o;

    /* renamed from: p */
    public C19661s f65816p;

    /* renamed from: q */
    public OTConsentUICallback f65817q;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m55829d(DialogInterface dialogInterface) {
        this.f65810j = (DialogC18873a) dialogInterface;
        this.f65813m.m55613n(getActivity(), this.f65810j);
        this.f65810j.setCancelable(false);
        this.f65810j.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.b
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i14, KeyEvent keyEvent) {
                return ViewOnClickListenerC19730c.m55830h(dialogInterface2, i14, keyEvent);
            }
        });
    }

    /* renamed from: h */
    public static /* synthetic */ boolean m55830h(DialogInterface dialogInterface, int i14, KeyEvent keyEvent) {
        return true;
    }

    @Override // com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a
    /* renamed from: a */
    public void mo55683a(int i14) {
        dismiss();
    }

    /* renamed from: e */
    public final void m55832e(@NonNull Button button, @NonNull C19648f c19648f, int i14, int i15) {
        C19655m c19655m = c19648f.f65298a;
        this.f65813m.m55615q(button, c19655m, this.f65814n);
        if (!C19598b.m55455u(c19655m.f65321b)) {
            button.setTextSize(Float.parseFloat(c19655m.f65321b));
        }
        button.setText(c19648f.mo55574a());
        if (!C19598b.m55455u(c19648f.mo55576c())) {
            i15 = Color.parseColor(c19648f.mo55576c());
        } else if (button.equals(this.f65808h)) {
            i15 = C0149a.getColor(this.f65804d, C19617R.color.blackOT);
        }
        button.setTextColor(i15);
        if (!C19598b.m55455u(c19648f.f65299b)) {
            C19638j.m55596k(this.f65804d, button, c19648f, c19648f.f65299b, c19648f.f65301d);
            return;
        }
        if (!button.equals(this.f65808h)) {
            button.setBackgroundColor(i14);
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(Integer.parseInt(Constants.PROMOTION_ID), C0149a.getColor(this.f65804d, C19617R.color.blackOT));
        gradientDrawable.setColor(C0149a.getColor(this.f65804d, C19617R.color.whiteOT));
        button.setBackground(gradientDrawable);
    }

    /* renamed from: f */
    public final void m55833f(@NonNull TextView textView, @NonNull C19643c c19643c, String str) {
        C19655m c19655m = c19643c.f65260a;
        textView.setText(c19643c.f65264e);
        this.f65813m.m55616t(textView, c19643c.f65260a, this.f65814n);
        if (!C19598b.m55455u(c19655m.f65321b)) {
            textView.setTextSize(Float.parseFloat(c19655m.f65321b));
        }
        C19638j.m55600u(textView, c19643c.f65261b);
        textView.setTextColor(!C19598b.m55455u(str) ? Color.parseColor(str) : C0149a.getColor(this.f65804d, C19617R.color.blackOT));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55834g(@androidx.annotation.NonNull com.onetrust.otpublishers.headless.Internal.Helper.C19545b r4, @androidx.annotation.NonNull java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = "OPT_IN"
            boolean r0 = r5.equals(r0)
            r1 = -1
            java.lang.String r2 = "OT_AGE_GATE_USER_CONSENT_STATUS"
            if (r0 == 0) goto L1e
            com.onetrust.otpublishers.headless.Internal.Preferences.d r5 = r4.f64782a
            android.content.SharedPreferences r5 = r5.m55392a()
            android.content.SharedPreferences$Editor r5 = r5.edit()
            r0 = 1
        L16:
            android.content.SharedPreferences$Editor r5 = r5.putInt(r2, r0)
            r5.apply()
            goto L43
        L1e:
            java.lang.String r0 = "OPT_OUT"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L32
            com.onetrust.otpublishers.headless.Internal.Preferences.d r5 = r4.f64782a
            android.content.SharedPreferences r5 = r5.m55392a()
            android.content.SharedPreferences$Editor r5 = r5.edit()
            r0 = 0
            goto L16
        L32:
            com.onetrust.otpublishers.headless.Internal.Preferences.d r5 = r4.f64782a
            android.content.SharedPreferences r5 = r5.m55392a()
            android.content.SharedPreferences$Editor r5 = r5.edit()
            android.content.SharedPreferences$Editor r5 = r5.putInt(r2, r1)
            r5.apply()
        L43:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "Saving Age Gate Consent :"
            r5.append(r0)
            com.onetrust.otpublishers.headless.Internal.Preferences.d r4 = r4.f64782a
            android.content.SharedPreferences r4 = r4.m55392a()
            int r4 = r4.getInt(r2, r1)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "AgeGateConsentHandler"
            r0 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r0, r5, r4)
            r3.dismiss()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Age-Gate Consent Status: "
            r4.append(r5)
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r5 = r3.f65815o
            int r5 = r5.getAgeGatePromptValue()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "OTAgeGateFragment"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r0, r5, r4)
            com.onetrust.otpublishers.headless.Public.OTConsentUICallback r3 = r3.f65817q
            if (r3 == 0) goto L8a
            r3.onCompletion()
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19730c.m55834g(com.onetrust.otpublishers.headless.Internal.Helper.b, java.lang.String):void");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        int id4 = view.getId();
        C19545b c19545b = new C19545b(this.f65804d);
        if (id4 == C19617R.id.btn_accept) {
            str = "OPT_IN";
        } else if (id4 != C19617R.id.btn_not_now) {
            return;
        } else {
            str = "OPT_OUT";
        }
        m55834g(c19545b, str);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f65813m.m55613n(getActivity(), this.f65810j);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        this.f65815o = new OTPublishersHeadlessSDK(getContext().getApplicationContext());
        FragmentActivity activity = getActivity();
        if (C19827c.m56039j(activity, OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG)) {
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.a
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f65778a.m55829d(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f65804d = getContext();
        C19828d c19828d = new C19828d();
        if (!c19828d.m56053m(this.f65815o, this.f65804d, C19638j.m55593b(this.f65804d, this.f65814n))) {
            dismiss();
            return null;
        }
        C19638j c19638j = new C19638j();
        this.f65813m = c19638j;
        View viewM55605c = c19638j.m55605c(this.f65804d, layoutInflater, viewGroup, C19617R.layout.fragment_ot_age_gate);
        this.f65807g = (Button) viewM55605c.findViewById(C19617R.id.btn_accept);
        this.f65808h = (Button) viewM55605c.findViewById(C19617R.id.btn_not_now);
        this.f65811k = (RelativeLayout) viewM55605c.findViewById(C19617R.id.age_gate_parent_layout);
        this.f65805e = (TextView) viewM55605c.findViewById(C19617R.id.age_gate_title);
        this.f65806f = (TextView) viewM55605c.findViewById(C19617R.id.age_gate_description);
        this.f65809i = (ImageView) viewM55605c.findViewById(C19617R.id.age_gate_logo);
        this.f65812l = (TextView) viewM55605c.findViewById(C19617R.id.view_powered_by_logo);
        this.f65807g.setOnClickListener(this);
        this.f65808h.setOnClickListener(this);
        try {
            this.f65816p = new C19642b0(this.f65804d).m55621a();
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OTAgeGateFragment", "Error in ui property object, error message = " + e14.getMessage());
        }
        try {
            m55831a();
            c19828d.m56044d(this.f65812l, this.f65814n);
        } catch (JSONException e15) {
            OTLogger.m55341a(6, "OTAgeGateFragment", "error while populating Age-Gate UI " + e15.getMessage());
        }
        return viewM55605c;
    }

    /* renamed from: a */
    public final void m55831a() {
        RelativeLayout relativeLayout;
        int color;
        String proxyDomainURLString;
        C19661s c19661s = this.f65816p;
        if (c19661s != null) {
            if (C19598b.m55455u(c19661s.f65345d)) {
                relativeLayout = this.f65811k;
                color = C0149a.getColor(this.f65804d, C19617R.color.whiteOT);
            } else {
                relativeLayout = this.f65811k;
                color = Color.parseColor(this.f65816p.f65345d);
            }
            relativeLayout.setBackgroundColor(color);
            int color2 = C0149a.getColor(this.f65804d, C19617R.color.groupItemSelectedBGOT);
            int color3 = C0149a.getColor(this.f65804d, C19617R.color.whiteOT);
            C19643c c19643c = this.f65816p.f65346e;
            m55833f(this.f65805e, c19643c, !C19598b.m55455u(c19643c.f65262c) ? c19643c.f65262c : "");
            C19643c c19643c2 = this.f65816p.f65347f;
            m55833f(this.f65806f, c19643c2, C19598b.m55455u(c19643c2.f65262c) ? "" : c19643c2.f65262c);
            m55832e(this.f65807g, this.f65816p.f65348g, color2, color3);
            m55832e(this.f65808h, this.f65816p.f65349h, color2, color3);
            C19661s c19661s2 = this.f65816p;
            if (!c19661s2.f65343b) {
                this.f65809i.getLayoutParams().height = 20;
                return;
            }
            String str = c19661s2.f65344c;
            if (C19598b.m55455u(str)) {
                this.f65809i.setImageResource(C19617R.drawable.ic_ag);
                return;
            }
            try {
                proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.AgeGateLogo(new URL(str)));
            } catch (MalformedURLException e14) {
                OTLogger.m55341a(6, "OTAgeGateFragment", "Error while fetching age gate logo using proxy" + e14.getMessage());
                proxyDomainURLString = null;
            }
            C19573z.m55332r(this.f65809i, proxyDomainURLString, str, C19617R.drawable.ic_ag, Constants.LX_LAST_PAGE_INDEX, "Age Gate Prompt");
        }
    }
}
