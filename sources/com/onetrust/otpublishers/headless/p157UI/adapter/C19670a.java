package com.onetrust.otpublishers.headless.p157UI.adapter;

import android.content.Context;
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
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19644c0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19828d;
import org.json.JSONArray;
import p423m3.C46023c1;

/* renamed from: com.onetrust.otpublishers.headless.UI.adapter.a */
/* loaded from: classes11.dex */
public class C19670a extends RecyclerView.AbstractC4670h<a> {

    /* renamed from: d */
    public final OTConfiguration f65442d;

    /* renamed from: e */
    public final String f65443e;

    /* renamed from: f */
    public final int f65444f;

    /* renamed from: g */
    public final C19644c0 f65445g;

    /* renamed from: h */
    public final String f65446h;

    /* renamed from: i */
    public final Context f65447i;

    /* renamed from: j */
    public final C19828d f65448j;

    /* renamed from: k */
    public JSONArray f65449k;

    /* renamed from: l */
    public String f65450l;

    /* renamed from: m */
    public C19644c0 f65451m;

    /* renamed from: n */
    public String f65452n;

    /* renamed from: com.onetrust.otpublishers.headless.UI.adapter.a$a */
    public static class a extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public final TextView f65453d;

        /* renamed from: e */
        public final TextView f65454e;

        /* renamed from: f */
        public final TextView f65455f;

        /* renamed from: g */
        public final TextView f65456g;

        public a(View view) {
            super(view);
            this.f65453d = (TextView) view.findViewById(C19617R.id.vd_purpose_item);
            this.f65454e = (TextView) view.findViewById(C19617R.id.general_vendor_description);
            this.f65455f = (TextView) view.findViewById(C19617R.id.general_vendor_sdk_list_title);
            this.f65456g = (TextView) view.findViewById(C19617R.id.view_powered_by_logo);
        }
    }

    public C19670a(@NonNull Context context, @NonNull JSONArray jSONArray, @NonNull String str, C19644c0 c19644c0, OTConfiguration oTConfiguration, @NonNull String str2, String str3, @NonNull OTConfiguration oTConfiguration2, int i14, @NonNull C19644c0 c19644c02, String str4, @NonNull C19828d c19828d) {
        this.f65447i = context;
        this.f65449k = jSONArray;
        this.f65450l = str;
        this.f65451m = c19644c0;
        this.f65442d = oTConfiguration;
        this.f65452n = str2;
        this.f65443e = str3;
        this.f65444f = i14;
        this.f65445g = c19644c02;
        this.f65446h = str4;
        this.f65448j = c19828d;
    }

    /* renamed from: a */
    public final void m55684a(@NonNull C19643c c19643c, @NonNull TextView textView) {
        if (C19598b.m55455u(c19643c.f65260a.f65321b)) {
            return;
        }
        textView.setTextSize(Float.parseFloat(c19643c.f65260a.f65321b));
    }

    /* renamed from: b */
    public final void m55685b(@NonNull a aVar) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        m55684a(this.f65451m.f65272g, aVar.f65453d);
        C19638j.m55600u(aVar.f65453d, this.f65451m.f65272g.f65261b);
        C19655m c19655m = this.f65451m.f65272g.f65260a;
        TextView textView = aVar.f65453d;
        OTConfiguration oTConfiguration = this.f65442d;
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
        return this.f65449k.length() + 3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NonNull RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) {
        TextView textView;
        Typeface typeface;
        C19643c c19643c;
        TextView textView2;
        Typeface otTypeFaceMap;
        Typeface typeface2;
        Typeface otTypeFaceMap2;
        a aVar = (a) abstractC4667e0;
        aVar.setIsRecyclable(false);
        try {
            if (i14 == this.f65449k.length() + 2) {
                aVar.f65453d.setVisibility(8);
                aVar.f65455f.setVisibility(8);
                aVar.f65454e.setVisibility(8);
                this.f65448j.m56044d(aVar.f65456g, this.f65442d);
                return;
            }
            if (i14 > 1) {
                aVar.f65453d.setText(this.f65449k.getJSONObject(i14 - 2).getString(OTVendorListMode.GENERAL.equalsIgnoreCase(this.f65452n) ? "Name" : "name"));
                aVar.f65453d.setTextColor(Color.parseColor(this.f65450l));
                TextView textView3 = aVar.f65453d;
                String str = this.f65450l;
                for (Drawable drawable : textView3.getCompoundDrawablesRelative()) {
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN));
                    }
                }
                if (this.f65451m != null) {
                    m55685b(aVar);
                    return;
                }
                return;
            }
            if (i14 == 0) {
                aVar.f65453d.setVisibility(8);
                aVar.f65455f.setVisibility(8);
                aVar.f65456g.setVisibility(8);
                if (C19598b.m55455u(this.f65446h)) {
                    textView = aVar.f65454e;
                    textView.setVisibility(8);
                    return;
                }
                aVar.f65454e.setVisibility(0);
                new C19638j().m55611l(this.f65447i, aVar.f65454e, this.f65446h);
                aVar.f65454e.setTextColor(Color.parseColor(this.f65450l));
                C19655m c19655m = this.f65445g.f65272g.f65260a;
                TextView textView4 = aVar.f65454e;
                OTConfiguration oTConfiguration = this.f65442d;
                String str2 = c19655m.f65323d;
                if (C19598b.m55455u(str2) || oTConfiguration == null || (otTypeFaceMap2 = oTConfiguration.getOtTypeFaceMap(str2)) == null) {
                    int style = c19655m.f65322c;
                    if (style == -1 && (typeface2 = textView4.getTypeface()) != null) {
                        style = typeface2.getStyle();
                    }
                    textView4.setTypeface(!C19598b.m55455u(c19655m.f65320a) ? Typeface.create(c19655m.f65320a, style) : Typeface.create(textView4.getTypeface(), style));
                } else {
                    textView4.setTypeface(otTypeFaceMap2);
                }
                C19638j.m55600u(aVar.f65454e, this.f65445g.f65272g.f65261b);
                c19643c = this.f65445g.f65272g;
                textView2 = aVar.f65454e;
                m55684a(c19643c, textView2);
            }
            if (i14 == 1) {
                aVar.f65453d.setVisibility(8);
                aVar.f65454e.setVisibility(8);
                aVar.f65456g.setVisibility(8);
                if (C19598b.m55455u(this.f65443e)) {
                    textView = aVar.f65455f;
                    textView.setVisibility(8);
                    return;
                }
                aVar.f65455f.setVisibility(0);
                aVar.f65455f.setText(this.f65443e);
                aVar.f65455f.setTextColor(this.f65444f);
                C46023c1.m145023o0(aVar.f65455f, true);
                C19655m c19655m2 = this.f65445g.f65271f.f65260a;
                TextView textView5 = aVar.f65455f;
                OTConfiguration oTConfiguration2 = this.f65442d;
                String str3 = c19655m2.f65323d;
                if (C19598b.m55455u(str3) || oTConfiguration2 == null || (otTypeFaceMap = oTConfiguration2.getOtTypeFaceMap(str3)) == null) {
                    int style2 = c19655m2.f65322c;
                    if (style2 == -1 && (typeface = textView5.getTypeface()) != null) {
                        style2 = typeface.getStyle();
                    }
                    textView5.setTypeface(!C19598b.m55455u(c19655m2.f65320a) ? Typeface.create(c19655m2.f65320a, style2) : Typeface.create(textView5.getTypeface(), style2));
                } else {
                    textView5.setTypeface(otTypeFaceMap);
                }
                C19638j.m55600u(aVar.f65455f, this.f65445g.f65271f.f65261b);
                c19643c = this.f65445g.f65271f;
                textView2 = aVar.f65455f;
                m55684a(c19643c, textView2);
            }
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OneTrust", "error while rendering purpose items in Vendor detail screen " + e14.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i14) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_general_vendor_details_purpose_item, viewGroup, false));
    }
}
