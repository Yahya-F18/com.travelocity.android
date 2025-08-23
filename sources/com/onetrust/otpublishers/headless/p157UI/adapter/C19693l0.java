package com.onetrust.otpublishers.headless.p157UI.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19644c0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.UI.adapter.l0 */
/* loaded from: classes11.dex */
public class C19693l0 extends RecyclerView.AbstractC4670h<a> {

    /* renamed from: d */
    public JSONObject f65599d;

    /* renamed from: e */
    public OTPublishersHeadlessSDK f65600e;

    /* renamed from: f */
    public C19644c0 f65601f;

    /* renamed from: g */
    public JSONObject f65602g;

    /* renamed from: h */
    public OTConfiguration f65603h;

    /* renamed from: com.onetrust.otpublishers.headless.UI.adapter.l0$a */
    public static class a extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public TextView f65604d;

        /* renamed from: e */
        public TextView f65605e;

        /* renamed from: f */
        public TextView f65606f;

        /* renamed from: g */
        public TextView f65607g;

        /* renamed from: h */
        public TextView f65608h;

        /* renamed from: i */
        public TextView f65609i;

        /* renamed from: j */
        public TextView f65610j;

        /* renamed from: k */
        public TextView f65611k;

        /* renamed from: l */
        public TextView f65612l;

        /* renamed from: m */
        public RecyclerView f65613m;

        public a(View view) {
            super(view);
            this.f65605e = (TextView) view.findViewById(C19617R.id.disclosure_id_label);
            this.f65608h = (TextView) view.findViewById(C19617R.id.disclosure_type_label);
            this.f65606f = (TextView) view.findViewById(C19617R.id.disclosure_ls_label);
            this.f65607g = (TextView) view.findViewById(C19617R.id.disclosure_domain_label);
            this.f65604d = (TextView) view.findViewById(C19617R.id.disclosure_purpose_label);
            this.f65609i = (TextView) view.findViewById(C19617R.id.disclosure_id_val);
            this.f65610j = (TextView) view.findViewById(C19617R.id.disclosure_type_val);
            this.f65611k = (TextView) view.findViewById(C19617R.id.disclosure_ls_val);
            this.f65612l = (TextView) view.findViewById(C19617R.id.disclosure_domain_val);
            this.f65613m = (RecyclerView) view.findViewById(C19617R.id.disclosure_purpose_listview);
        }
    }

    public C19693l0(@NonNull JSONObject jSONObject, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NonNull C19644c0 c19644c0, JSONObject jSONObject2, OTConfiguration oTConfiguration) {
        this.f65599d = jSONObject;
        this.f65600e = oTPublishersHeadlessSDK;
        this.f65601f = c19644c0;
        this.f65602g = jSONObject2;
        this.f65603h = oTConfiguration;
    }

    /* renamed from: a */
    public static void m55736a(@NonNull a aVar, C19644c0 c19644c0) {
        String str = c19644c0.f65272g.f65261b;
        C19638j.m55600u(aVar.f65605e, str);
        C19638j.m55600u(aVar.f65609i, str);
        C19638j.m55600u(aVar.f65608h, str);
        C19638j.m55600u(aVar.f65610j, str);
        C19638j.m55600u(aVar.f65607g, str);
        C19638j.m55600u(aVar.f65612l, str);
        C19638j.m55600u(aVar.f65606f, str);
        C19638j.m55600u(aVar.f65611k, str);
        C19638j.m55600u(aVar.f65604d, str);
    }

    /* renamed from: b */
    public final void m55737b(@NonNull a aVar, JSONObject jSONObject, JSONArray jSONArray) {
        if (C19596a.m55427c(jSONArray) || C19596a.m55428d(this.f65602g)) {
            aVar.f65604d.setVisibility(8);
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject2 = this.f65602g;
        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
            if (jSONArray.getInt(i14) <= 10) {
                jSONArray2.put(jSONObject2.getJSONObject(jSONArray.get(i14).toString()));
            }
        }
        C19643c c19643c = this.f65601f.f65272g;
        C19689j0 c19689j0 = new C19689j0(jSONArray2, !C19598b.m55455u(c19643c.f65262c) ? c19643c.f65262c : jSONObject.optString("PcTextColor"), this.f65601f, this.f65603h, OTVendorListMode.IAB, null, null);
        RecyclerView recyclerView = aVar.f65613m;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        aVar.f65613m.setAdapter(c19689j0);
    }

    /* renamed from: c */
    public final void m55738c(@NonNull JSONObject jSONObject, @NonNull a aVar) throws NumberFormatException {
        String strOptString;
        try {
            C19644c0 c19644c0 = this.f65601f;
            if (c19644c0 != null) {
                C19643c c19643c = c19644c0.f65272g;
                strOptString = !C19598b.m55455u(c19643c.f65262c) ? c19643c.f65262c : jSONObject.optString("PcTextColor");
                if (!C19598b.m55455u(this.f65601f.f65272g.f65260a.f65321b)) {
                    float f14 = Float.parseFloat(this.f65601f.f65272g.f65260a.f65321b);
                    aVar.f65605e.setTextSize(f14);
                    aVar.f65609i.setTextSize(f14);
                    aVar.f65608h.setTextSize(f14);
                    aVar.f65610j.setTextSize(f14);
                    aVar.f65607g.setTextSize(f14);
                    aVar.f65612l.setTextSize(f14);
                    aVar.f65606f.setTextSize(f14);
                    aVar.f65611k.setTextSize(f14);
                    aVar.f65604d.setTextSize(f14);
                }
                m55736a(aVar, this.f65601f);
                C19638j c19638j = new C19638j();
                C19655m c19655m = this.f65601f.f65272g.f65260a;
                c19638j.m55616t(aVar.f65605e, c19655m, this.f65603h);
                c19638j.m55616t(aVar.f65609i, c19655m, this.f65603h);
                c19638j.m55616t(aVar.f65608h, c19655m, this.f65603h);
                c19638j.m55616t(aVar.f65610j, c19655m, this.f65603h);
                c19638j.m55616t(aVar.f65607g, c19655m, this.f65603h);
                c19638j.m55616t(aVar.f65612l, c19655m, this.f65603h);
                c19638j.m55616t(aVar.f65606f, c19655m, this.f65603h);
                c19638j.m55616t(aVar.f65611k, c19655m, this.f65603h);
                c19638j.m55616t(aVar.f65604d, c19655m, this.f65603h);
            } else {
                strOptString = jSONObject.optString("PcTextColor");
            }
            aVar.f65605e.setTextColor(Color.parseColor(strOptString));
            aVar.f65609i.setTextColor(Color.parseColor(strOptString));
            aVar.f65608h.setTextColor(Color.parseColor(strOptString));
            aVar.f65610j.setTextColor(Color.parseColor(strOptString));
            aVar.f65607g.setTextColor(Color.parseColor(strOptString));
            aVar.f65612l.setTextColor(Color.parseColor(strOptString));
            aVar.f65606f.setTextColor(Color.parseColor(strOptString));
            aVar.f65611k.setTextColor(Color.parseColor(strOptString));
            aVar.f65604d.setTextColor(Color.parseColor(strOptString));
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OneTrust", "Error while applying styles to Vendor disclosures, err : " + e14.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        try {
            return this.f65599d.getJSONArray("disclosures").length();
        } catch (JSONException unused) {
            OTLogger.m55341a(6, "OneTrust", "Error on populating disclosures");
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0085 A[Catch: Exception -> 0x0106, TryCatch #0 {Exception -> 0x0106, blocks: (B:3:0x000a, B:5:0x001a, B:7:0x0038, B:11:0x005e, B:13:0x006c, B:15:0x0085, B:17:0x009d, B:19:0x00b2, B:21:0x00ca, B:20:0x00c0, B:16:0x0093, B:8:0x0043, B:10:0x0051, B:12:0x0062), top: B:26:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093 A[Catch: Exception -> 0x0106, TryCatch #0 {Exception -> 0x0106, blocks: (B:3:0x000a, B:5:0x001a, B:7:0x0038, B:11:0x005e, B:13:0x006c, B:15:0x0085, B:17:0x009d, B:19:0x00b2, B:21:0x00ca, B:20:0x00c0, B:16:0x0093, B:8:0x0043, B:10:0x0051, B:12:0x0062), top: B:26:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b2 A[Catch: Exception -> 0x0106, TryCatch #0 {Exception -> 0x0106, blocks: (B:3:0x000a, B:5:0x001a, B:7:0x0038, B:11:0x005e, B:13:0x006c, B:15:0x0085, B:17:0x009d, B:19:0x00b2, B:21:0x00ca, B:20:0x00c0, B:16:0x0093, B:8:0x0043, B:10:0x0051, B:12:0x0062), top: B:26:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c0 A[Catch: Exception -> 0x0106, TryCatch #0 {Exception -> 0x0106, blocks: (B:3:0x000a, B:5:0x001a, B:7:0x0038, B:11:0x005e, B:13:0x006c, B:15:0x0085, B:17:0x009d, B:19:0x00b2, B:21:0x00ca, B:20:0x00c0, B:16:0x0093, B:8:0x0043, B:10:0x0051, B:12:0x0062), top: B:26:0x000a }] */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindViewHolder(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView.AbstractC4667e0 r10, int r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.adapter.C19693l0.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$e0, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i14) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_vendor_disclosure_item, viewGroup, false));
    }
}
