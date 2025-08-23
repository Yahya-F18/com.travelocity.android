package com.onetrust.otpublishers.headless.p157UI.adapter;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19644c0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.UI.adapter.m0 */
/* loaded from: classes11.dex */
public class C19695m0 extends RecyclerView.AbstractC4670h<a> {

    /* renamed from: d */
    public JSONArray f65617d;

    /* renamed from: e */
    public C19644c0 f65618e;

    /* renamed from: f */
    public JSONObject f65619f;

    /* renamed from: g */
    public OTConfiguration f65620g;

    /* renamed from: com.onetrust.otpublishers.headless.UI.adapter.m0$a */
    public static class a extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public TextView f65621d;

        /* renamed from: e */
        public TextView f65622e;

        /* renamed from: f */
        public TextView f65623f;

        /* renamed from: g */
        public TextView f65624g;

        public a(View view) {
            super(view);
            this.f65621d = (TextView) view.findViewById(C19617R.id.domain_label);
            this.f65622e = (TextView) view.findViewById(C19617R.id.domain_value);
            this.f65623f = (TextView) view.findViewById(C19617R.id.used_label);
            this.f65624g = (TextView) view.findViewById(C19617R.id.used_val);
        }
    }

    public C19695m0(@NonNull JSONArray jSONArray, @NonNull JSONObject jSONObject, @NonNull C19644c0 c19644c0, OTConfiguration oTConfiguration) {
        this.f65617d = jSONArray;
        this.f65619f = jSONObject;
        this.f65618e = c19644c0;
        this.f65620g = oTConfiguration;
    }

    /* renamed from: a */
    public final void m55739a(@NonNull TextView textView, String str) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        C19644c0 c19644c0 = this.f65618e;
        if (c19644c0 == null) {
            return;
        }
        C19643c c19643c = c19644c0.f65272g;
        if (!C19598b.m55455u(str)) {
            textView.setText(str);
        }
        textView.setTextColor(Color.parseColor(!C19598b.m55455u(c19643c.f65262c) ? c19643c.f65262c : this.f65619f.optString("PcTextColor")));
        C19638j.m55600u(textView, c19643c.f65261b);
        if (!C19598b.m55455u(c19643c.f65260a.f65321b)) {
            textView.setTextSize(Float.parseFloat(c19643c.f65260a.f65321b));
        }
        C19655m c19655m = c19643c.f65260a;
        OTConfiguration oTConfiguration = this.f65620g;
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

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        try {
            return this.f65617d.length();
        } catch (Exception unused) {
            OTLogger.m55341a(6, "OneTrust", "Error on populating domains used");
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NonNull RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) throws JSONException {
        a aVar = (a) abstractC4667e0;
        try {
            JSONObject jSONObject = this.f65617d.getJSONObject(aVar.getAdapterPosition());
            if (this.f65619f == null || C19596a.m55428d(jSONObject)) {
                return;
            }
            if (!jSONObject.has("domain") || C19598b.m55455u(jSONObject.optString("domain"))) {
                aVar.f65621d.setVisibility(8);
                aVar.f65622e.setVisibility(8);
            } else {
                m55739a(aVar.f65621d, this.f65619f.optString("PCenterVendorListStorageDomain"));
                m55739a(aVar.f65622e, jSONObject.optString("domain"));
            }
            if (!jSONObject.has("use") || C19598b.m55455u(jSONObject.optString("use"))) {
                aVar.f65623f.setVisibility(8);
                aVar.f65624g.setVisibility(8);
            } else {
                m55739a(aVar.f65623f, this.f65619f.optString("PCVLSUse"));
                m55739a(aVar.f65624g, jSONObject.optString("use"));
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "Error on populating disclosures, err : " + e14.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i14) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_vendor_domains_used_item, viewGroup, false));
    }
}
