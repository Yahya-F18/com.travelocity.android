package com.onetrust.otpublishers.headless.p157UI.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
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
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19668z;
import com.onetrust.otpublishers.headless.p157UI.adapter.C19710v;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19830f;
import java.util.ArrayList;
import java.util.List;
import p330j.C35847d;

/* renamed from: com.onetrust.otpublishers.headless.UI.fragment.f1 */
/* loaded from: classes11.dex */
public class ViewOnClickListenerC19744f1 extends C18874b implements View.OnClickListener, C19710v.a {

    /* renamed from: d */
    public TextView f65833d;

    /* renamed from: e */
    public RecyclerView f65834e;

    /* renamed from: f */
    public Button f65835f;

    /* renamed from: g */
    public DialogC18873a f65836g;

    /* renamed from: h */
    public C19710v f65837h;

    /* renamed from: i */
    public RelativeLayout f65838i;

    /* renamed from: j */
    public Context f65839j;

    /* renamed from: k */
    public RelativeLayout f65840k;

    /* renamed from: l */
    public OTPublishersHeadlessSDK f65841l;

    /* renamed from: m */
    public a f65842m;

    /* renamed from: n */
    public List<String> f65843n = new ArrayList();

    /* renamed from: o */
    public List<String> f65844o = new ArrayList();

    /* renamed from: p */
    public C19668z f65845p;

    /* renamed from: q */
    public View f65846q;

    /* renamed from: r */
    public OTConfiguration f65847r;

    /* renamed from: s */
    public C19827c f65848s;

    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.f1$a */
    public interface a {
        /* renamed from: a */
        void mo55839a(@NonNull List<String> list, boolean z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m55837e(DialogInterface dialogInterface) {
        DialogC18873a dialogC18873a = (DialogC18873a) dialogInterface;
        this.f65836g = dialogC18873a;
        this.f65848s.m56040a(this.f65839j, dialogC18873a);
        this.f65836g.setCancelable(false);
        this.f65836g.setCanceledOnTouchOutside(false);
        this.f65836g.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.e1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i14, KeyEvent keyEvent) {
                return this.f65828d.m55838f(dialogInterface2, i14, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ boolean m55838f(DialogInterface dialogInterface, int i14, KeyEvent keyEvent) {
        if (!C19827c.m56037h(i14, keyEvent)) {
            return false;
        }
        this.f65844o = this.f65843n;
        dismiss();
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id4 = view.getId();
        if (id4 == C19617R.id.btn_apply_filter) {
            this.f65842m.mo55839a(this.f65837h.f65712f, this.f65837h.f65712f.isEmpty());
            dismiss();
        } else if (id4 == C19617R.id.ot_cancel_filter) {
            this.f65844o = this.f65843n;
            dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f65848s.m56040a(this.f65839j, this.f65836g);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        if (this.f65841l == null) {
            dismiss();
        }
        FragmentActivity activity = getActivity();
        if (C19827c.m56039j(activity, OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG)) {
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.d1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f65824a.m55837e(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        Typeface otTypeFaceMap2;
        Context context = getContext();
        this.f65839j = context;
        this.f65848s = new C19827c();
        int iM55593b = C19638j.m55593b(context, this.f65847r);
        C19830f c19830f = new C19830f();
        c19830f.m56073c(this.f65839j, iM55593b, this.f65841l);
        this.f65845p = c19830f.f66311a;
        Context context2 = this.f65839j;
        int i14 = C19617R.layout.fragment_ot_sdk_list_filter;
        if (new C19598b().m55460E(context2)) {
            layoutInflater = layoutInflater.cloneInContext(new C35847d(context2, C19617R.style.Theme_AppCompat_Light_NoActionBar));
        }
        View viewInflate = layoutInflater.inflate(i14, viewGroup, false);
        C19827c.m56036g("OTSDKListFragment", this.f65839j, viewInflate);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C19617R.id.filter_list);
        this.f65834e = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.f65834e.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f65833d = (TextView) viewInflate.findViewById(C19617R.id.ot_cancel_filter);
        this.f65840k = (RelativeLayout) viewInflate.findViewById(C19617R.id.footer_layout);
        this.f65835f = (Button) viewInflate.findViewById(C19617R.id.btn_apply_filter);
        this.f65838i = (RelativeLayout) viewInflate.findViewById(C19617R.id.filter_layout);
        this.f65846q = viewInflate.findViewById(C19617R.id.view1);
        this.f65835f.setOnClickListener(this);
        this.f65833d.setOnClickListener(this);
        C19710v c19710v = new C19710v(c19830f.m56074e(C19573z.m55323i(c19830f.f66312b)), this.f65844o, this.f65847r, c19830f, this);
        this.f65837h = c19710v;
        this.f65834e.setAdapter(c19710v);
        C19668z c19668z = this.f65845p;
        if (c19668z != null) {
            String str = c19668z.f65427a;
            this.f65838i.setBackgroundColor(Color.parseColor(str));
            this.f65840k.setBackgroundColor(Color.parseColor(str));
            C19643c c19643c = this.f65845p.f65437k;
            TextView textView = this.f65833d;
            textView.setText(c19643c.f65264e);
            C19655m c19655m = c19643c.f65260a;
            OTConfiguration oTConfiguration = this.f65847r;
            String str2 = c19655m.f65323d;
            if (C19598b.m55455u(str2) || oTConfiguration == null || (otTypeFaceMap2 = oTConfiguration.getOtTypeFaceMap(str2)) == null) {
                int style = c19655m.f65322c;
                if (style == -1 && (typeface = textView.getTypeface()) != null) {
                    style = typeface.getStyle();
                }
                textView.setTypeface(!C19598b.m55455u(c19655m.f65320a) ? Typeface.create(c19655m.f65320a, style) : Typeface.create(textView.getTypeface(), style));
            } else {
                textView.setTypeface(otTypeFaceMap2);
            }
            if (!C19598b.m55455u(c19655m.f65321b)) {
                textView.setTextSize(Float.parseFloat(c19655m.f65321b));
            }
            if (!C19598b.m55455u(c19643c.f65262c)) {
                textView.setTextColor(Color.parseColor(c19643c.f65262c));
            }
            C19638j.m55600u(textView, c19643c.f65261b);
            C19648f c19648f = this.f65845p.f65439m;
            Button button = this.f65835f;
            button.setText(c19648f.mo55574a());
            C19655m c19655m2 = c19648f.f65298a;
            OTConfiguration oTConfiguration2 = this.f65847r;
            String str3 = c19655m2.f65323d;
            if (C19598b.m55455u(str3) || oTConfiguration2 == null || (otTypeFaceMap = oTConfiguration2.getOtTypeFaceMap(str3)) == null) {
                int style2 = c19655m2.f65322c;
                if (style2 == -1 && (typeface2 = button.getTypeface()) != null) {
                    style2 = typeface2.getStyle();
                }
                button.setTypeface(!C19598b.m55455u(c19655m2.f65320a) ? Typeface.create(c19655m2.f65320a, style2) : Typeface.create(button.getTypeface(), style2));
            } else {
                button.setTypeface(otTypeFaceMap);
            }
            if (!C19598b.m55455u(c19655m2.f65321b)) {
                button.setTextSize(Float.parseFloat(c19655m2.f65321b));
            }
            if (!C19598b.m55455u(c19648f.mo55576c())) {
                button.setTextColor(Color.parseColor(c19648f.mo55576c()));
            }
            C19638j.m55596k(this.f65839j, button, c19648f, c19648f.f65299b, c19648f.f65301d);
            String str4 = this.f65845p.f65428b;
            if (!C19598b.m55455u(str4)) {
                this.f65846q.setBackgroundColor(Color.parseColor(str4));
            }
        }
        return viewInflate;
    }
}
