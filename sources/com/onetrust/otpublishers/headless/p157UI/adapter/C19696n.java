package com.onetrust.otpublishers.headless.p157UI.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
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
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19633e;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19666x;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19747g0;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19828d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p005a3.C0149a;

/* renamed from: com.onetrust.otpublishers.headless.UI.adapter.n */
/* loaded from: classes11.dex */
public class C19696n extends RecyclerView.AbstractC4670h<a> implements InterfaceC19669a {

    /* renamed from: d */
    public final InterfaceC19669a f65625d;

    /* renamed from: e */
    public final OTConfiguration f65626e;

    /* renamed from: f */
    public OTPublishersHeadlessSDK f65627f;

    /* renamed from: g */
    public JSONArray f65628g;

    /* renamed from: h */
    public Context f65629h;

    /* renamed from: i */
    public final C19541a f65630i;

    /* renamed from: j */
    public ViewOnClickListenerC19747g0 f65631j;

    /* renamed from: k */
    public C19666x f65632k;

    /* renamed from: l */
    public String f65633l;

    /* renamed from: m */
    public String f65634m;

    /* renamed from: n */
    public String f65635n;

    /* renamed from: o */
    public final C19828d f65636o;

    /* renamed from: p */
    public final C19638j f65637p = new C19638j();

    /* renamed from: q */
    public final JSONObject f65638q;

    /* renamed from: com.onetrust.otpublishers.headless.UI.adapter.n$a */
    public static class a extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public TextView f65639d;

        /* renamed from: e */
        public TextView f65640e;

        /* renamed from: f */
        public TextView f65641f;

        /* renamed from: g */
        public SwitchCompat f65642g;

        /* renamed from: h */
        public ImageView f65643h;

        /* renamed from: i */
        public View f65644i;

        public a(View view) {
            super(view);
            this.f65639d = (TextView) view.findViewById(C19617R.id.group_name);
            this.f65640e = (TextView) view.findViewById(C19617R.id.group_vendor_count);
            this.f65642g = (SwitchCompat) view.findViewById(C19617R.id.consent_switch);
            this.f65641f = (TextView) view.findViewById(C19617R.id.alwaysActiveText);
            this.f65644i = view.findViewById(C19617R.id.view3);
            this.f65643h = (ImageView) view.findViewById(C19617R.id.show_more);
        }
    }

    public C19696n(@NonNull Context context, @NonNull C19828d c19828d, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NonNull C19541a c19541a, InterfaceC19669a interfaceC19669a, OTConfiguration oTConfiguration) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        JSONObject jSONObject;
        this.f65636o = c19828d;
        this.f65628g = c19828d.m56054n();
        this.f65629h = context;
        this.f65627f = oTPublishersHeadlessSDK;
        this.f65630i = c19541a;
        this.f65625d = interfaceC19669a;
        this.f65632k = c19828d.m56042a();
        this.f65626e = oTConfiguration;
        boolean z14 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z14 = true;
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            sharedPreferencesC19595f = null;
        }
        String string = (z14 ? sharedPreferencesC19595f : sharedPreferences).getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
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
        this.f65638q = jSONObject;
    }

    /* renamed from: d */
    public final void m55743d(int i14, JSONObject jSONObject, View view) {
        if (this.f65631j.isAdded()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("SUBGROUP_ARRAY", jSONObject.toString());
        if (jSONObject.has("SubGroups")) {
            bundle.putInt("PARENT_POSITION", i14);
        }
        bundle.putString("sdkLevelOptOutShow", this.f65636o.f66261H);
        this.f65631j.setArguments(bundle);
        this.f65631j.show(((FragmentActivity) this.f65629h).getSupportFragmentManager(), OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: e */
    public final void m55744e(@NonNull TextView textView, String str, C19633e c19633e) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        textView.setText(str);
        textView.setTextColor(Color.parseColor(c19633e.mo55576c()));
        if (!C19598b.m55455u(c19633e.f65226o)) {
            textView.setTextSize(Float.parseFloat(c19633e.f65226o));
        }
        C19638j.m55600u(textView, c19633e.f65225n);
        textView.setVisibility(c19633e.f65224m);
        C19655m c19655m = c19633e.f65298a;
        OTConfiguration oTConfiguration = this.f65626e;
        String str2 = c19655m.f65323d;
        if (!C19598b.m55455u(str2) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int style = c19655m.f65322c;
        if (style == -1 && (typeface = textView.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        textView.setTypeface(!C19598b.m55455u(c19655m.f65320a) ? Typeface.create(c19655m.f65320a, style) : Typeface.create(textView.getTypeface(), style));
    }

    /* renamed from: f */
    public final void m55745f(@NonNull SwitchCompat switchCompat) {
        Context context = this.f65629h;
        String str = this.f65633l;
        String str2 = this.f65635n;
        if (C19598b.m55455u(str)) {
            switchCompat.getTrackDrawable().setTint(C0149a.getColor(context, C19617R.color.light_greyOT));
        } else {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(str));
        }
        if (C19598b.m55455u(str2)) {
            switchCompat.getThumbDrawable().setTint(C0149a.getColor(context, C19617R.color.contentTextColorOT));
        } else {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(str2));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull final a aVar, int i14) throws JSONException, Resources.NotFoundException {
        try {
            final int adapterPosition = aVar.getAdapterPosition();
            final JSONObject jSONObject = this.f65628g.getJSONObject(adapterPosition);
            C19666x c19666x = this.f65632k;
            this.f65633l = c19666x.f65404e;
            this.f65634m = c19666x.f65402c;
            this.f65635n = c19666x.f65403d;
            String str = this.f65636o.f66287s;
            if (!C19598b.m55455u(str)) {
                C19638j.m55599s(aVar.f65643h, str);
            }
            int i15 = 0;
            boolean zOptBoolean = jSONObject.optBoolean("HasConsentOptOut", false);
            final String string = jSONObject.getString("CustomGroupId");
            C19633e c19633e = this.f65636o.f66291w;
            m55744e(aVar.f65641f, c19633e.mo55574a(), c19633e);
            m55744e(aVar.f65639d, this.f65637p.m55609h(jSONObject), this.f65636o.f66292x);
            C19638j c19638j = this.f65637p;
            C19828d c19828d = this.f65636o;
            String strM55608g = c19638j.m55608g(c19828d.f66268O, this.f65638q, jSONObject, c19828d.f66266M, c19828d.f66265L);
            if (C19598b.m55455u(strM55608g)) {
                aVar.f65640e.setText("");
                aVar.f65640e.setVisibility(8);
            } else {
                aVar.f65640e.setVisibility(0);
                m55750k(aVar.f65640e, strM55608g, this.f65636o.f66293y);
            }
            C19827c.m56032c(aVar.f65644i, this.f65636o.f66288t);
            if (aVar.getAdapterPosition() == 0) {
                OTLogger.m55341a(3, "OT_Automation", "setLineBreakColor PC List: " + this.f65636o.f66288t);
            }
            if (this.f65628g.getJSONObject(adapterPosition).getString(ConstantsKt.STATUS).contains("always")) {
                aVar.f65642g.setVisibility(8);
                aVar.f65641f.setVisibility(0);
            } else {
                aVar.f65641f.setVisibility(4);
                if (zOptBoolean) {
                    aVar.f65642g.setVisibility(0);
                } else {
                    aVar.f65642g.setVisibility(8);
                }
            }
            aVar.f65642g.setOnCheckedChangeListener(null);
            aVar.f65642g.setOnClickListener(null);
            aVar.f65642g.setContentDescription(this.f65636o.f66262I);
            aVar.f65639d.setLabelFor(C19617R.id.consent_switch);
            aVar.f65642g.setChecked(this.f65627f.getPurposeConsentLocal(string) == 1);
            if (this.f65627f.getPurposeConsentLocal(string) == 1) {
                m55751l(aVar.f65642g);
            } else {
                m55745f(aVar.f65642g);
            }
            aVar.f65642g.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    this.f65592d.m55748i(jSONObject, aVar, string, view);
                }
            });
            aVar.f65642g.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.l
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) throws JSONException {
                    this.f65596a.m55747h(jSONObject, aVar, compoundButton, z14);
                }
            });
            C19541a c19541a = this.f65630i;
            OTConfiguration oTConfiguration = this.f65626e;
            C19828d c19828d2 = this.f65636o;
            ViewOnClickListenerC19747g0 viewOnClickListenerC19747g0 = new ViewOnClickListenerC19747g0();
            Bundle bundle = new Bundle();
            bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
            viewOnClickListenerC19747g0.setArguments(bundle);
            viewOnClickListenerC19747g0.f65910v0 = c19541a;
            viewOnClickListenerC19747g0.f65866H0 = oTConfiguration;
            viewOnClickListenerC19747g0.f65870J0 = c19828d2;
            this.f65631j = viewOnClickListenerC19747g0;
            viewOnClickListenerC19747g0.f65867I = this;
            viewOnClickListenerC19747g0.f65865H = this.f65627f;
            aVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f65614d.m55743d(adapterPosition, jSONObject, view);
                }
            });
            View view = aVar.f65644i;
            if (i14 == this.f65628g.length() - 1) {
                i15 = 8;
            }
            view.setVisibility(i15);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "error in rendering groups " + e14.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.f65628g.length();
    }

    /* renamed from: h */
    public final void m55747h(JSONObject jSONObject, a aVar, CompoundButton compoundButton, boolean z14) throws JSONException {
        try {
            String string = jSONObject.getString("CustomGroupId");
            this.f65627f.updatePurposeConsent(string, z14);
            OTLogger.m55341a(3, "OTPCGroupsAdapter", "updated consent of group : " + string + ":" + this.f65627f.getPurposeConsentLocal(string));
            C19542b c19542b = new C19542b(7);
            c19542b.f64777b = string;
            c19542b.f64778c = z14 ? 1 : 0;
            C19541a c19541a = this.f65630i;
            if (c19541a != null) {
                c19541a.m55080a(c19542b);
            } else {
                OTLogger.m55341a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
            if (z14) {
                m55751l(aVar.f65642g);
            } else {
                m55745f(aVar.f65642g);
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "error while updating parent " + e14.getMessage());
        }
    }

    /* renamed from: i */
    public final void m55748i(JSONObject jSONObject, a aVar, String str, View view) throws JSONException {
        try {
            if (jSONObject.has("SubGroups")) {
                JSONArray jSONArray = jSONObject.getJSONArray("SubGroups");
                boolean zIsChecked = aVar.f65642g.isChecked();
                for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i14);
                    String string = jSONObject2.getString("CustomGroupId");
                    if (jSONObject2.optBoolean("HasConsentOptOut", false)) {
                        m55749j(zIsChecked, string);
                        this.f65627f.updatePurposeConsent(string, zIsChecked);
                    }
                }
            }
            m55749j(aVar.f65642g.isChecked(), str);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "error in setting subgroup consent parent " + e14.getMessage());
        }
    }

    /* renamed from: j */
    public final void m55749j(boolean z14, @NonNull String str) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z15;
        Context context = this.f65629h;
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
            this.f65627f.updateSDKConsentStatus(jSONArray.get(i14).toString(), z14);
        }
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: k */
    public final void m55750k(@NonNull TextView textView, String str, C19633e c19633e) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        textView.setText(str);
        textView.setTextColor(Color.parseColor(c19633e.mo55576c()));
        if (!C19598b.m55455u(c19633e.f65226o)) {
            textView.setTextSize(Float.parseFloat(c19633e.f65226o));
        }
        C19638j.m55600u(textView, c19633e.f65225n);
        C19655m c19655m = c19633e.f65298a;
        OTConfiguration oTConfiguration = this.f65626e;
        String str2 = c19655m.f65323d;
        if (!C19598b.m55455u(str2) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int style = c19655m.f65322c;
        if (style == -1 && (typeface = textView.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        textView.setTypeface(!C19598b.m55455u(c19655m.f65320a) ? Typeface.create(c19655m.f65320a, style) : Typeface.create(textView.getTypeface(), style));
    }

    /* renamed from: l */
    public final void m55751l(@NonNull SwitchCompat switchCompat) {
        Context context = this.f65629h;
        String str = this.f65633l;
        String str2 = this.f65634m;
        if (C19598b.m55455u(str)) {
            switchCompat.getTrackDrawable().setTint(C0149a.getColor(context, C19617R.color.light_greyOT));
        } else {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(str));
        }
        if (C19598b.m55455u(str2)) {
            switchCompat.getThumbDrawable().setTint(C0149a.getColor(context, C19617R.color.contentTextColorOT));
        } else {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(str2));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(ViewGroup viewGroup, int i14) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_preference_center_item, viewGroup, false));
    }

    @Override // com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a
    /* renamed from: a */
    public void mo55683a(int i14) {
        if (i14 == 4) {
            notifyDataSetChanged();
        }
        InterfaceC19669a interfaceC19669a = this.f65625d;
        if (interfaceC19669a != null) {
            interfaceC19669a.mo55683a(i14);
        }
    }
}
