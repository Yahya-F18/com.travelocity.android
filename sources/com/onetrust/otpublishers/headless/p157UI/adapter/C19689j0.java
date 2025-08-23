package com.onetrust.otpublishers.headless.p157UI.adapter;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19644c0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.UI.adapter.j0 */
/* loaded from: classes11.dex */
public class C19689j0 extends RecyclerView.AbstractC4670h<a> {

    /* renamed from: d */
    public final OTConfiguration f65584d;

    /* renamed from: e */
    public final String f65585e;

    /* renamed from: f */
    public JSONArray f65586f;

    /* renamed from: g */
    public JSONObject f65587g;

    /* renamed from: h */
    public String f65588h;

    /* renamed from: i */
    public C19644c0 f65589i;

    /* renamed from: j */
    public String f65590j;

    /* renamed from: com.onetrust.otpublishers.headless.UI.adapter.j0$a */
    public static class a extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public TextView f65591d;

        public a(View view) {
            super(view);
            this.f65591d = (TextView) view.findViewById(C19617R.id.vd_purpose_item);
        }
    }

    public C19689j0(@NonNull JSONArray jSONArray, @NonNull String str, C19644c0 c19644c0, OTConfiguration oTConfiguration, @NonNull String str2, JSONObject jSONObject, String str3) {
        this.f65586f = jSONArray;
        this.f65587g = jSONObject;
        this.f65588h = str;
        this.f65589i = c19644c0;
        this.f65584d = oTConfiguration;
        this.f65590j = str2;
        this.f65585e = str3;
    }

    @NonNull
    /* renamed from: a */
    public final String m55734a(@NonNull a aVar, @NonNull String str) throws JSONException {
        String string = this.f65586f.getJSONObject(aVar.getAdapterPosition()).getString(str);
        if (this.f65587g != null) {
            String strOptString = this.f65587g.optString(this.f65586f.getJSONObject(aVar.getAdapterPosition()).getString("id"));
            if (!C19598b.m55455u(strOptString) && Integer.parseInt(strOptString) >= 0) {
                return string + " (" + strOptString + " " + this.f65585e + ")";
            }
        }
        return string;
    }

    /* renamed from: b */
    public final void m55735b(@NonNull a aVar) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        if (!C19598b.m55455u(this.f65589i.f65272g.f65260a.f65321b)) {
            aVar.f65591d.setTextSize(Float.parseFloat(this.f65589i.f65272g.f65260a.f65321b));
        }
        if (!C19598b.m55455u(this.f65589i.f65272g.f65261b)) {
            aVar.f65591d.setTextAlignment(Integer.parseInt(this.f65589i.f65272g.f65261b));
        }
        C19655m c19655m = this.f65589i.f65272g.f65260a;
        TextView textView = aVar.f65591d;
        OTConfiguration oTConfiguration = this.f65584d;
        String str = c19655m.f65323d;
        if (!C19598b.m55455u(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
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
        return this.f65586f.length();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NonNull RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) {
        a aVar = (a) abstractC4667e0;
        aVar.setIsRecyclable(false);
        try {
            aVar.f65591d.setText(m55734a(aVar, OTVendorListMode.GENERAL.equalsIgnoreCase(this.f65590j) ? "Name" : "name"));
            aVar.f65591d.setTextColor(Color.parseColor(this.f65588h));
            TextView textView = aVar.f65591d;
            String str = this.f65588h;
            for (Drawable drawable : textView.getCompoundDrawablesRelative()) {
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN));
                }
            }
            if (this.f65589i != null) {
                m55735b(aVar);
            }
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OneTrust", "error while rendering purpose items in Vendor detail screen " + e14.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i14) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_vendor_details_purpose_item, viewGroup, false));
    }
}
