package com.onetrust.otpublishers.headless.p157UI.adapter;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.offline.events.ConstantsKt;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Event.C19541a;
import com.onetrust.otpublishers.headless.Internal.Event.C19542b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19664v;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19665w;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19747g0;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19814x;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19829e;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p005a3.C0149a;
import p423m3.C46023c1;

/* renamed from: com.onetrust.otpublishers.headless.UI.adapter.j */
/* loaded from: classes11.dex */
public class C19688j extends RecyclerView.AbstractC4670h<b> {

    /* renamed from: A */
    public String f65545A;

    /* renamed from: B */
    public String f65546B;

    /* renamed from: C */
    public boolean f65547C;

    /* renamed from: d */
    public final OTConfiguration f65548d;

    /* renamed from: e */
    public final JSONObject f65549e;

    /* renamed from: f */
    public final C19664v f65550f;

    /* renamed from: g */
    public JSONArray f65551g;

    /* renamed from: h */
    public String f65552h;

    /* renamed from: i */
    public Boolean f65553i;

    /* renamed from: j */
    public Boolean f65554j;

    /* renamed from: k */
    public Boolean f65555k;

    /* renamed from: l */
    public OTPublishersHeadlessSDK f65556l;

    /* renamed from: m */
    public Context f65557m;

    /* renamed from: n */
    public int f65558n;

    /* renamed from: o */
    public a f65559o;

    /* renamed from: p */
    public boolean f65560p;

    /* renamed from: q */
    public boolean f65561q;

    /* renamed from: r */
    public boolean f65562r;

    /* renamed from: s */
    public boolean f65563s;

    /* renamed from: t */
    public C19541a f65564t = new C19541a();

    /* renamed from: u */
    public String f65565u;

    /* renamed from: v */
    public String f65566v;

    /* renamed from: w */
    public C19665w f65567w;

    /* renamed from: x */
    public JSONObject f65568x;

    /* renamed from: y */
    public C19829e f65569y;

    /* renamed from: z */
    public String f65570z;

    /* renamed from: com.onetrust.otpublishers.headless.UI.adapter.j$a */
    public interface a {
    }

    /* renamed from: com.onetrust.otpublishers.headless.UI.adapter.j$b */
    public static class b extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public final TextView f65571d;

        /* renamed from: e */
        public TextView f65572e;

        /* renamed from: f */
        public TextView f65573f;

        /* renamed from: g */
        public TextView f65574g;

        /* renamed from: h */
        public TextView f65575h;

        /* renamed from: i */
        public TextView f65576i;

        /* renamed from: j */
        public TextView f65577j;

        /* renamed from: k */
        public TextView f65578k;

        /* renamed from: l */
        public SwitchCompat f65579l;

        /* renamed from: m */
        public SwitchCompat f65580m;

        /* renamed from: n */
        public SwitchCompat f65581n;

        /* renamed from: o */
        public View f65582o;

        /* renamed from: p */
        public LinearLayout f65583p;

        public b(View view) {
            super(view);
            this.f65574g = (TextView) view.findViewById(C19617R.id.sub_group_name);
            this.f65575h = (TextView) view.findViewById(C19617R.id.pc_details_group_vendor_count);
            this.f65576i = (TextView) view.findViewById(C19617R.id.sub_group_desc);
            this.f65571d = (TextView) view.findViewById(C19617R.id.view_iab_illustration);
            this.f65579l = (SwitchCompat) view.findViewById(C19617R.id.consent_toggle);
            this.f65580m = (SwitchCompat) view.findViewById(C19617R.id.legitInt_toggle);
            this.f65572e = (TextView) view.findViewById(C19617R.id.tv_consent);
            this.f65573f = (TextView) view.findViewById(C19617R.id.tv_legit_Int);
            this.f65577j = (TextView) view.findViewById(C19617R.id.alwaysActiveTextChild);
            this.f65578k = (TextView) view.findViewById(C19617R.id.alwaysActiveText_non_iab);
            this.f65581n = (SwitchCompat) view.findViewById(C19617R.id.consent_toggle_non_iab);
            this.f65582o = view.findViewById(C19617R.id.item_divider);
            this.f65583p = (LinearLayout) view.findViewById(C19617R.id.group_name_layout);
        }
    }

    public C19688j(a aVar, Context context, @NonNull int i14, boolean z14, OTConfiguration oTConfiguration, C19829e c19829e, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NonNull JSONObject jSONObject) {
        this.f65569y = c19829e;
        this.f65551g = c19829e.m56062b().optJSONArray("SubGroups");
        this.f65553i = Boolean.valueOf(z14);
        this.f65554j = Boolean.valueOf(c19829e.m56068m());
        this.f65555k = Boolean.valueOf(c19829e.m56069n());
        this.f65560p = c19829e.m56067l();
        this.f65556l = oTPublishersHeadlessSDK;
        this.f65557m = context;
        this.f65558n = i14;
        this.f65559o = aVar;
        this.f65566v = c19829e.m56064h();
        this.f65567w = c19829e.m56066k();
        this.f65548d = oTConfiguration;
        this.f65570z = c19829e.m56066k().m55682c();
        this.f65545A = c19829e.m56066k().m55681b();
        this.f65546B = c19829e.m56066k().m55680a();
        this.f65549e = jSONObject;
        this.f65550f = this.f65569y.m56065j();
        m55716h();
    }

    /* renamed from: j */
    public static void m55713j(@NonNull TextView textView, int i14, View view) {
        textView.setVisibility(i14);
        if (view != null) {
            view.setVisibility(i14);
        }
    }

    /* renamed from: A */
    public final void m55714A(@NonNull final b bVar, final JSONObject jSONObject) {
        bVar.f65579l.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.h
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) throws JSONException {
                this.f65527a.m55733z(jSONObject, bVar, compoundButton, z14);
            }
        });
        bVar.f65581n.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.i
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) throws JSONException {
                this.f65532a.m55715B(jSONObject, bVar, compoundButton, z14);
            }
        });
    }

    /* renamed from: B */
    public final void m55715B(JSONObject jSONObject, b bVar, CompoundButton compoundButton, boolean z14) throws JSONException {
        try {
            String string = jSONObject.getString("CustomGroupId");
            this.f65556l.updatePurposeConsent(string, z14);
            C19542b c19542b = new C19542b(7);
            c19542b.f64777b = string;
            c19542b.f64778c = z14 ? 1 : 0;
            C19541a c19541a = this.f65564t;
            if (c19541a != null) {
                c19541a.m55080a(c19542b);
            } else {
                OTLogger.m55341a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
            m55728u(z14, bVar);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OTPCDetailsAdapter", "Error while updating consent status " + e14.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        JSONArray jSONArray = this.f65551g;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    /* renamed from: h */
    public final void m55716h() {
        C19664v c19664v = this.f65550f;
        this.f65547C = c19664v == null || c19664v.f65370a;
    }

    /* renamed from: i */
    public final void m55717i(int i14, b bVar, View view) throws Resources.NotFoundException {
        try {
            m55724q(this.f65551g.getJSONObject(i14).getString("Parent"), this.f65551g.getJSONObject(i14).optString("CustomGroupId", ""), bVar.f65579l.isChecked(), false);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OTPCDetailsAdapter", "Error while setting parent status " + e14.getMessage());
        }
    }

    /* renamed from: k */
    public final void m55718k(@NonNull TextView textView, C19643c c19643c) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        textView.setText(c19643c.f65264e);
        textView.setTextColor(Color.parseColor(c19643c.f65262c));
        C19655m c19655m = c19643c.f65260a;
        OTConfiguration oTConfiguration = this.f65548d;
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

    /* renamed from: l */
    public final void m55719l(@NonNull b bVar) {
        try {
            C19665w c19665w = this.f65567w;
            if (c19665w != null) {
                m55718k(bVar.f65574g, c19665w.f65379h);
                m55718k(bVar.f65576i, this.f65567w.f65380i);
                m55730w(bVar.f65575h, this.f65567w.f65380i);
                m55718k(bVar.f65572e, this.f65567w.f65381j);
                m55718k(bVar.f65573f, this.f65567w.f65382k);
                m55718k(bVar.f65577j, this.f65567w.f65383l);
                m55718k(bVar.f65578k, this.f65567w.f65383l);
                String str = this.f65567w.f65373b;
                C19827c.m56032c(bVar.f65582o, str);
                if (bVar.getAdapterPosition() == 0) {
                    OTLogger.m55341a(3, "OT_Automation", "setLineBreakColor PC Detail Subgroups List: " + str);
                }
                String str2 = this.f65567w.f65381j.f65264e;
                bVar.f65579l.setContentDescription(str2);
                bVar.f65581n.setContentDescription(str2);
                bVar.f65580m.setContentDescription(this.f65567w.f65382k.f65264e);
            }
        } catch (IllegalArgumentException e14) {
            OTLogger.m55341a(6, "OneTrust", "Error while applying Styles to PC Details view, err : " + e14.getMessage());
        }
    }

    /* renamed from: m */
    public final void m55720m(@NonNull final b bVar, final int i14, final JSONObject jSONObject) {
        bVar.f65580m.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.f65478d.m55725r(jSONObject, i14, bVar, view);
            }
        });
        bVar.f65580m.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) throws JSONException {
                this.f65485a.m55727t(jSONObject, bVar, compoundButton, z14);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0058, code lost:
    
        if (com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r5) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0086, code lost:
    
        if (com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r5) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        r6.getThumbDrawable().setTint(android.graphics.Color.parseColor(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0093, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0094, code lost:
    
        r6.getThumbDrawable().setTint(p005a3.C0149a.getColor(r7, com.onetrust.otpublishers.headless.C19617R.color.contentTextColorOT));
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a1, code lost:
    
        return;
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55721n(@androidx.annotation.NonNull com.onetrust.otpublishers.headless.p157UI.adapter.C19688j.b r6, @androidx.annotation.NonNull org.json.JSONObject r7) throws android.content.res.Resources.NotFoundException {
        /*
            r5 = this;
            androidx.appcompat.widget.SwitchCompat r0 = r6.f65580m
            int r0 = r0.getVisibility()
            if (r0 != 0) goto La1
            androidx.appcompat.widget.SwitchCompat r0 = r6.f65580m
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r1 = r5.f65556l
            java.lang.String r2 = "CustomGroupId"
            java.lang.String r3 = ""
            java.lang.String r4 = r7.optString(r2, r3)
            int r1 = r1.getPurposeLegitInterestLocal(r4)
            r4 = 1
            if (r1 != r4) goto L1d
            r1 = r4
            goto L1e
        L1d:
            r1 = 0
        L1e:
            r0.setChecked(r1)
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r0 = r5.f65556l
            java.lang.String r7 = r7.optString(r2, r3)
            int r7 = r0.getPurposeLegitInterestLocal(r7)
            if (r7 != r4) goto L5b
            android.content.Context r7 = r5.f65557m
            androidx.appcompat.widget.SwitchCompat r6 = r6.f65580m
            java.lang.String r0 = r5.f65570z
            java.lang.String r5 = r5.f65545A
            boolean r1 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r0)
            if (r1 != 0) goto L47
            android.graphics.drawable.Drawable r1 = r6.getTrackDrawable()
            int r0 = android.graphics.Color.parseColor(r0)
            r1.setTint(r0)
            goto L54
        L47:
            android.graphics.drawable.Drawable r0 = r6.getTrackDrawable()
            int r1 = com.onetrust.otpublishers.headless.C19617R.color.light_greyOT
            int r1 = p005a3.C0149a.getColor(r7, r1)
            r0.setTint(r1)
        L54:
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r5)
            if (r0 != 0) goto L94
            goto L88
        L5b:
            android.content.Context r7 = r5.f65557m
            androidx.appcompat.widget.SwitchCompat r6 = r6.f65580m
            java.lang.String r0 = r5.f65570z
            java.lang.String r5 = r5.f65546B
            boolean r1 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r0)
            if (r1 != 0) goto L75
            android.graphics.drawable.Drawable r1 = r6.getTrackDrawable()
            int r0 = android.graphics.Color.parseColor(r0)
            r1.setTint(r0)
            goto L82
        L75:
            android.graphics.drawable.Drawable r0 = r6.getTrackDrawable()
            int r1 = com.onetrust.otpublishers.headless.C19617R.color.light_greyOT
            int r1 = p005a3.C0149a.getColor(r7, r1)
            r0.setTint(r1)
        L82:
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r5)
            if (r0 != 0) goto L94
        L88:
            android.graphics.drawable.Drawable r6 = r6.getThumbDrawable()
            int r5 = android.graphics.Color.parseColor(r5)
            r6.setTint(r5)
            return
        L94:
            android.graphics.drawable.Drawable r5 = r6.getThumbDrawable()
            int r6 = com.onetrust.otpublishers.headless.C19617R.color.contentTextColorOT
            int r6 = p005a3.C0149a.getColor(r7, r6)
            r5.setTint(r6)
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.adapter.C19688j.m55721n(com.onetrust.otpublishers.headless.UI.adapter.j$b, org.json.JSONObject):void");
    }

    /* renamed from: o */
    public final void m55722o(@NonNull b bVar, @NonNull JSONObject jSONObject, @NonNull String str) {
        if (this.f65568x != null) {
            C19638j c19638j = new C19638j();
            if (C19598b.m55455u(str)) {
                m55713j(bVar.f65576i, 8, null);
            } else {
                m55713j(bVar.f65576i, 0, null);
            }
            if (!this.f65566v.equalsIgnoreCase("user_friendly")) {
                if (this.f65566v.equalsIgnoreCase("legal")) {
                    if (!jSONObject.getString("Type").equals("COOKIE")) {
                        c19638j.m55611l(this.f65557m, bVar.f65576i, this.f65565u);
                        return;
                    }
                } else if (!this.f65568x.isNull(this.f65566v) && !C19598b.m55455u(this.f65566v)) {
                    return;
                }
            }
            c19638j.m55611l(this.f65557m, bVar.f65576i, str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NonNull RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) throws JSONException, Resources.NotFoundException {
        boolean z14;
        SharedPreferencesC19595f sharedPreferencesC19595f;
        b bVar = (b) abstractC4667e0;
        bVar.setIsRecyclable(false);
        try {
            this.f65568x = this.f65556l.getPreferenceCenterData();
            Context context = this.f65557m;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            String str = "";
            if (C19573z.m55339y(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z14 = true;
            } else {
                z14 = false;
                sharedPreferencesC19595f = null;
            }
            if (z14) {
                sharedPreferences = sharedPreferencesC19595f;
            }
            String string = sharedPreferences.getString("OT_TEMPLATE_TYPE", "");
            if (!C19598b.m55455u(string)) {
                str = string;
            }
            this.f65562r = "IAB2".equalsIgnoreCase(str) || "IAB2V2".equalsIgnoreCase(str);
            m55719l(bVar);
            JSONObject jSONObject = this.f65551g.getJSONObject(bVar.getAdapterPosition());
            this.f65561q = jSONObject.optBoolean("HasLegIntOptOut", false);
            this.f65563s = jSONObject.optBoolean("HasConsentOptOut", false);
            this.f65552h = jSONObject.getString("Type");
            boolean zOptBoolean = jSONObject.optBoolean("HasLegIntOptOut", false);
            if (this.f65562r && jSONObject.getString("Type").contains("IAB")) {
                m55713j(bVar.f65573f, 0, null);
            } else {
                m55713j(bVar.f65573f, 8, null);
            }
            String strOptString = jSONObject.optString("GroupNameMobile");
            if (C19598b.m55455u(strOptString)) {
                strOptString = jSONObject.optString("GroupName");
            }
            bVar.f65574g.setText(strOptString);
            C46023c1.m145023o0(bVar.f65574g, true);
            if (C19827c.m56038i(this.f65557m)) {
                C19827c.m56031b(this.f65557m, strOptString, bVar.f65583p, C19617R.id.consent_toggle);
                C19827c.m56031b(this.f65557m, strOptString, bVar.f65583p, C19617R.id.legitInt_toggle);
                C19827c.m56031b(this.f65557m, strOptString, bVar.f65583p, C19617R.id.consent_toggle_non_iab);
            }
            String strOptString2 = jSONObject.optString("GroupDescription");
            if (jSONObject.has("DescriptionLegal")) {
                this.f65565u = jSONObject.getString("DescriptionLegal");
            }
            String str2 = this.f65567w.f65383l.f65264e;
            bVar.f65577j.setText(str2);
            bVar.f65578k.setText(str2);
            m55722o(bVar, jSONObject, strOptString2);
            m55732y(bVar, jSONObject);
            m55731x(bVar, i14, jSONObject);
            m55714A(bVar, jSONObject);
            m55721n(bVar, jSONObject);
            m55720m(bVar, i14, jSONObject);
            if (this.f65560p) {
                m55713j(bVar.f65576i, 0, null);
            } else {
                m55713j(bVar.f65576i, 8, null);
            }
            m55723p(bVar, jSONObject, zOptBoolean);
            TextView textView = bVar.f65577j;
            TextView textView2 = bVar.f65572e;
            if (jSONObject.optString(ConstantsKt.STATUS).contains("always") && C19598b.m55455u(str2)) {
                textView.setVisibility(8);
                textView2.setVisibility(8);
            }
            if (this.f65568x.optBoolean("IsIabEnabled", false) && jSONObject.optBoolean("IsIabPurpose", false) && C19598b.m55456w(this.f65569y.f66305k) && C19638j.m55603z(jSONObject)) {
                m55713j(bVar.f65571d, 0, null);
            }
            m55718k(bVar.f65571d, this.f65567w.f65386o.f65325a);
            if (this.f65547C) {
                TextView textView3 = bVar.f65571d;
                textView3.setPaintFlags(textView3.getPaintFlags() | 8);
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "error while rendering purpose items in Vendor detail screen " + e14.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i14) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_preference_center_details_item, viewGroup, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0147  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55723p(@androidx.annotation.NonNull com.onetrust.otpublishers.headless.p157UI.adapter.C19688j.b r12, @androidx.annotation.NonNull org.json.JSONObject r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.adapter.C19688j.m55723p(com.onetrust.otpublishers.headless.UI.adapter.j$b, org.json.JSONObject, boolean):void");
    }

    /* renamed from: q */
    public final void m55724q(@NonNull String str, @NonNull String str2, boolean z14, boolean z15) throws JSONException, Resources.NotFoundException {
        int purposeLegitInterestLocal;
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z16 = true;
        if (z14) {
            int length = this.f65551g.length();
            int i14 = 0;
            for (int i15 = 0; i15 < this.f65551g.length(); i15++) {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f65556l;
                JSONObject jSONObject = this.f65551g.getJSONObject(i15);
                if (!z15) {
                    purposeLegitInterestLocal = oTPublishersHeadlessSDK.getPurposeConsentLocal(jSONObject.optString("CustomGroupId", ""));
                } else if (oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(jSONObject.optString("CustomGroupId", "")) >= 0) {
                    purposeLegitInterestLocal = this.f65556l.getPurposeLegitInterestLocal(this.f65551g.getJSONObject(i15).optString("CustomGroupId", ""));
                } else {
                    length--;
                }
                i14 += purposeLegitInterestLocal;
            }
            if (z15) {
                if (i14 == length) {
                    ((ViewOnClickListenerC19747g0) this.f65559o).m55867u(str, this.f65558n, true, true);
                }
            } else if (this.f65551g.length() == i14) {
                ((ViewOnClickListenerC19747g0) this.f65559o).m55867u(str, this.f65558n, true, false);
            }
        } else {
            ((ViewOnClickListenerC19747g0) this.f65559o).m55867u(str, this.f65558n, false, z15);
        }
        Context context = this.f65557m;
        new JSONObject();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            sharedPreferencesC19595f = null;
            z16 = false;
        }
        if (z16) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        new C19593d(context, "OTT_DEFAULT_USER");
        String string = sharedPreferences.getString("OTT_INTERNAL_SDK_GROUP_MAP", "");
        JSONArray jSONArray = new JSONArray();
        if (!C19598b.m55455u(string)) {
            try {
                JSONObject jSONObject2 = new JSONObject(string);
                if (jSONObject2.has(str2)) {
                    jSONArray = new JSONArray(jSONObject2.get(str2).toString());
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "SdkListHelper", "Error while fetching Sdks by group : " + e14.getMessage());
            }
        }
        OTLogger.m55341a(4, "OTPCDetailsAdapter", "SDK Ids of  : " + str2 + " is " + jSONArray);
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            try {
                this.f65556l.updateSDKConsentStatus(jSONArray.get(i16).toString(), z14);
            } catch (JSONException e15) {
                OTLogger.m55341a(6, "OneTrust", "Error in setting group sdk status " + e15.getMessage());
            }
        }
    }

    /* renamed from: r */
    public final void m55725r(JSONObject jSONObject, int i14, b bVar, View view) throws Resources.NotFoundException {
        try {
            m55724q(jSONObject.getString("Parent"), this.f65551g.getJSONObject(i14).optString("CustomGroupId", ""), bVar.f65580m.isChecked(), true);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OTPCDetailsAdapter", "Error while updating parent status " + e14.getMessage());
        }
    }

    /* renamed from: s */
    public final void m55726s(JSONObject jSONObject, View view) {
        OTConfiguration oTConfiguration = this.f65548d;
        ViewOnClickListenerC19814x viewOnClickListenerC19814x = new ViewOnClickListenerC19814x();
        Bundle bundle = new Bundle();
        bundle.putString("string", OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
        viewOnClickListenerC19814x.setArguments(bundle);
        viewOnClickListenerC19814x.f66172o = oTConfiguration;
        viewOnClickListenerC19814x.f66176s = jSONObject;
        viewOnClickListenerC19814x.f66167j = this.f65556l;
        if (viewOnClickListenerC19814x.isAdded()) {
            return;
        }
        viewOnClickListenerC19814x.show(((FragmentActivity) this.f65557m).getSupportFragmentManager(), OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
    }

    /* renamed from: t */
    public final void m55727t(JSONObject jSONObject, b bVar, CompoundButton compoundButton, boolean z14) throws JSONException {
        Drawable trackDrawable;
        int color;
        Drawable thumbDrawable;
        int color2;
        Drawable thumbDrawable2;
        int color3;
        Drawable trackDrawable2;
        int color4;
        try {
            String string = jSONObject.getString("CustomGroupId");
            this.f65556l.updatePurposeLegitInterest(string, z14);
            C19542b c19542b = new C19542b(11);
            c19542b.f64777b = string;
            c19542b.f64778c = z14 ? 1 : 0;
            C19541a c19541a = this.f65564t;
            if (c19541a != null) {
                c19541a.m55080a(c19542b);
            } else {
                OTLogger.m55341a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
            if (z14) {
                Context context = this.f65557m;
                SwitchCompat switchCompat = bVar.f65580m;
                String str = this.f65570z;
                String str2 = this.f65545A;
                if (C19598b.m55455u(str)) {
                    trackDrawable2 = switchCompat.getTrackDrawable();
                    color4 = C0149a.getColor(context, C19617R.color.light_greyOT);
                } else {
                    trackDrawable2 = switchCompat.getTrackDrawable();
                    color4 = Color.parseColor(str);
                }
                trackDrawable2.setTint(color4);
                if (C19598b.m55455u(str2)) {
                    thumbDrawable = switchCompat.getThumbDrawable();
                    color2 = C0149a.getColor(context, C19617R.color.contentTextColorOT);
                    int i14 = color2;
                    thumbDrawable2 = thumbDrawable;
                    color3 = i14;
                } else {
                    thumbDrawable2 = switchCompat.getThumbDrawable();
                    color3 = Color.parseColor(str2);
                }
            } else {
                Context context2 = this.f65557m;
                SwitchCompat switchCompat2 = bVar.f65580m;
                String str3 = this.f65570z;
                String str4 = this.f65546B;
                if (C19598b.m55455u(str3)) {
                    trackDrawable = switchCompat2.getTrackDrawable();
                    color = C0149a.getColor(context2, C19617R.color.light_greyOT);
                } else {
                    trackDrawable = switchCompat2.getTrackDrawable();
                    color = Color.parseColor(str3);
                }
                trackDrawable.setTint(color);
                if (C19598b.m55455u(str4)) {
                    thumbDrawable = switchCompat2.getThumbDrawable();
                    color2 = C0149a.getColor(context2, C19617R.color.contentTextColorOT);
                    int i142 = color2;
                    thumbDrawable2 = thumbDrawable;
                    color3 = i142;
                } else {
                    thumbDrawable2 = switchCompat2.getThumbDrawable();
                    color3 = Color.parseColor(str4);
                }
            }
            thumbDrawable2.setTint(color3);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OTPCDetailsAdapter", "Error while updating LI status " + e14.getMessage());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
    
        if (com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r2) == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
    
        r4.getThumbDrawable().setTint(android.graphics.Color.parseColor(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0068, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
    
        r4.getThumbDrawable().setTint(p005a3.C0149a.getColor(r3, com.onetrust.otpublishers.headless.C19617R.color.contentTextColorOT));
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002d, code lost:
    
        if (com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r2) == false) goto L16;
     */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55728u(boolean r3, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.p157UI.adapter.C19688j.b r4) {
        /*
            r2 = this;
            if (r3 == 0) goto L30
            android.content.Context r3 = r2.f65557m
            androidx.appcompat.widget.SwitchCompat r4 = r4.f65581n
            java.lang.String r0 = r2.f65570z
            java.lang.String r2 = r2.f65545A
            boolean r1 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r0)
            if (r1 != 0) goto L1c
            android.graphics.drawable.Drawable r1 = r4.getTrackDrawable()
            int r0 = android.graphics.Color.parseColor(r0)
            r1.setTint(r0)
            goto L29
        L1c:
            android.graphics.drawable.Drawable r0 = r4.getTrackDrawable()
            int r1 = com.onetrust.otpublishers.headless.C19617R.color.light_greyOT
            int r1 = p005a3.C0149a.getColor(r3, r1)
            r0.setTint(r1)
        L29:
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r2)
            if (r0 != 0) goto L69
            goto L5d
        L30:
            android.content.Context r3 = r2.f65557m
            androidx.appcompat.widget.SwitchCompat r4 = r4.f65581n
            java.lang.String r0 = r2.f65570z
            java.lang.String r2 = r2.f65546B
            boolean r1 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r0)
            if (r1 != 0) goto L4a
            android.graphics.drawable.Drawable r1 = r4.getTrackDrawable()
            int r0 = android.graphics.Color.parseColor(r0)
            r1.setTint(r0)
            goto L57
        L4a:
            android.graphics.drawable.Drawable r0 = r4.getTrackDrawable()
            int r1 = com.onetrust.otpublishers.headless.C19617R.color.light_greyOT
            int r1 = p005a3.C0149a.getColor(r3, r1)
            r0.setTint(r1)
        L57:
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r2)
            if (r0 != 0) goto L69
        L5d:
            android.graphics.drawable.Drawable r3 = r4.getThumbDrawable()
            int r2 = android.graphics.Color.parseColor(r2)
            r3.setTint(r2)
            return
        L69:
            android.graphics.drawable.Drawable r2 = r4.getThumbDrawable()
            int r4 = com.onetrust.otpublishers.headless.C19617R.color.contentTextColorOT
            int r3 = p005a3.C0149a.getColor(r3, r4)
            r2.setTint(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.adapter.C19688j.m55728u(boolean, com.onetrust.otpublishers.headless.UI.adapter.j$b):void");
    }

    /* renamed from: v */
    public final void m55729v(int i14, b bVar, View view) throws Resources.NotFoundException {
        try {
            m55724q(this.f65551g.getJSONObject(i14).getString("Parent"), this.f65551g.getJSONObject(i14).optString("CustomGroupId", ""), bVar.f65581n.isChecked(), false);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OTPCDetailsAdapter", "Error while setting parent status " + e14.getMessage());
        }
    }

    /* renamed from: w */
    public final void m55730w(@NonNull TextView textView, C19643c c19643c) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        textView.setTextColor(Color.parseColor(c19643c.f65262c));
        C19655m c19655m = c19643c.f65260a;
        OTConfiguration oTConfiguration = this.f65548d;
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
        if (C19598b.m55455u(c19643c.f65261b)) {
            return;
        }
        textView.setTextAlignment(Integer.parseInt(c19643c.f65261b));
    }

    /* renamed from: x */
    public final void m55731x(@NonNull final b bVar, final int i14, @NonNull final JSONObject jSONObject) {
        bVar.f65579l.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.f65499d.m55717i(i14, bVar, view);
            }
        });
        bVar.f65581n.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.f65505d.m55729v(i14, bVar, view);
            }
        });
        bVar.f65571d.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f65523d.m55726s(jSONObject, view);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0053, code lost:
    
        if (com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r7) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0082, code lost:
    
        if (com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r7) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00cf, code lost:
    
        if (com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r7) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00fd, code lost:
    
        if (com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r7) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ff, code lost:
    
        r8.getThumbDrawable().setTint(android.graphics.Color.parseColor(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x010a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x010b, code lost:
    
        r8.getThumbDrawable().setTint(p005a3.C0149a.getColor(r9, com.onetrust.otpublishers.headless.C19617R.color.contentTextColorOT));
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0118, code lost:
    
        return;
     */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55732y(@androidx.annotation.NonNull com.onetrust.otpublishers.headless.p157UI.adapter.C19688j.b r8, @androidx.annotation.NonNull org.json.JSONObject r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.adapter.C19688j.m55732y(com.onetrust.otpublishers.headless.UI.adapter.j$b, org.json.JSONObject):void");
    }

    /* renamed from: z */
    public final void m55733z(JSONObject jSONObject, b bVar, CompoundButton compoundButton, boolean z14) throws JSONException {
        Drawable trackDrawable;
        int color;
        Drawable thumbDrawable;
        int color2;
        Drawable thumbDrawable2;
        int color3;
        Drawable trackDrawable2;
        int color4;
        try {
            String string = jSONObject.getString("CustomGroupId");
            this.f65556l.updatePurposeConsent(string, z14);
            C19542b c19542b = new C19542b(7);
            c19542b.f64777b = string;
            c19542b.f64778c = z14 ? 1 : 0;
            C19541a c19541a = this.f65564t;
            if (c19541a != null) {
                c19541a.m55080a(c19542b);
            } else {
                OTLogger.m55341a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
            if (z14) {
                Context context = this.f65557m;
                SwitchCompat switchCompat = bVar.f65579l;
                String str = this.f65570z;
                String str2 = this.f65545A;
                if (C19598b.m55455u(str)) {
                    trackDrawable2 = switchCompat.getTrackDrawable();
                    color4 = C0149a.getColor(context, C19617R.color.light_greyOT);
                } else {
                    trackDrawable2 = switchCompat.getTrackDrawable();
                    color4 = Color.parseColor(str);
                }
                trackDrawable2.setTint(color4);
                if (C19598b.m55455u(str2)) {
                    thumbDrawable = switchCompat.getThumbDrawable();
                    color2 = C0149a.getColor(context, C19617R.color.contentTextColorOT);
                    int i14 = color2;
                    thumbDrawable2 = thumbDrawable;
                    color3 = i14;
                } else {
                    thumbDrawable2 = switchCompat.getThumbDrawable();
                    color3 = Color.parseColor(str2);
                }
            } else {
                Context context2 = this.f65557m;
                SwitchCompat switchCompat2 = bVar.f65579l;
                String str3 = this.f65570z;
                String str4 = this.f65546B;
                if (C19598b.m55455u(str3)) {
                    trackDrawable = switchCompat2.getTrackDrawable();
                    color = C0149a.getColor(context2, C19617R.color.light_greyOT);
                } else {
                    trackDrawable = switchCompat2.getTrackDrawable();
                    color = Color.parseColor(str3);
                }
                trackDrawable.setTint(color);
                if (C19598b.m55455u(str4)) {
                    thumbDrawable = switchCompat2.getThumbDrawable();
                    color2 = C0149a.getColor(context2, C19617R.color.contentTextColorOT);
                    int i142 = color2;
                    thumbDrawable2 = thumbDrawable;
                    color3 = i142;
                } else {
                    thumbDrawable2 = switchCompat2.getThumbDrawable();
                    color3 = Color.parseColor(str4);
                }
            }
            thumbDrawable2.setTint(color3);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OTPCDetailsAdapter", "Error while updating consent status " + e14.getMessage());
        }
    }
}
