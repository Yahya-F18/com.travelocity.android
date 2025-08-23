package com.onetrust.otpublishers.headless.p157UI.adapter;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19644c0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19828d;
import org.json.JSONArray;
import p423m3.C46023c1;

/* renamed from: com.onetrust.otpublishers.headless.UI.adapter.b */
/* loaded from: classes11.dex */
public class C19672b extends RecyclerView.AbstractC4670h<a> {

    /* renamed from: d */
    public final OTConfiguration f65459d;

    /* renamed from: e */
    public final String f65460e;

    /* renamed from: f */
    public final int f65461f;

    /* renamed from: g */
    public final C19644c0 f65462g;

    /* renamed from: h */
    public final String f65463h;

    /* renamed from: i */
    public final Context f65464i;

    /* renamed from: j */
    public final C19828d f65465j;

    /* renamed from: k */
    public final JSONArray f65466k;

    /* renamed from: l */
    public final String f65467l;

    /* renamed from: m */
    public final C19644c0 f65468m;

    /* renamed from: com.onetrust.otpublishers.headless.UI.adapter.b$a */
    public static class a extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public final TextView f65469d;

        /* renamed from: e */
        public final RelativeLayout f65470e;

        /* renamed from: f */
        public final View f65471f;

        /* renamed from: g */
        public final TextView f65472g;

        /* renamed from: h */
        public final TextView f65473h;

        /* renamed from: i */
        public final TextView f65474i;

        public a(View view) {
            super(view);
            this.f65469d = (TextView) view.findViewById(C19617R.id.iab_illustration_purpose_item);
            this.f65470e = (RelativeLayout) view.findViewById(C19617R.id.iab_illustration_item_header);
            this.f65471f = view.findViewById(C19617R.id.iab_illustration_purpose_item_divider);
            this.f65472g = (TextView) view.findViewById(C19617R.id.general_vendor_description);
            this.f65473h = (TextView) view.findViewById(C19617R.id.general_vendor_sdk_list_title);
            this.f65474i = (TextView) view.findViewById(C19617R.id.view_powered_by_logo);
        }
    }

    public C19672b(@NonNull Context context, @NonNull JSONArray jSONArray, @NonNull String str, C19644c0 c19644c0, OTConfiguration oTConfiguration, String str2, int i14, @NonNull C19644c0 c19644c02, String str3, @NonNull C19828d c19828d) {
        this.f65464i = context;
        this.f65466k = jSONArray;
        this.f65467l = str;
        this.f65468m = c19644c0;
        this.f65459d = oTConfiguration;
        this.f65460e = str2;
        this.f65461f = i14;
        this.f65462g = c19644c02;
        this.f65463h = str3;
        this.f65465j = c19828d;
    }

    /* renamed from: a */
    public final void m55686a(@NonNull C19643c c19643c, @NonNull TextView textView) {
        if (C19598b.m55455u(c19643c.f65260a.f65321b)) {
            return;
        }
        textView.setTextSize(Float.parseFloat(c19643c.f65260a.f65321b));
    }

    /* renamed from: b */
    public final void m55687b(@NonNull a aVar) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        m55686a(this.f65468m.f65272g, aVar.f65469d);
        C19638j.m55600u(aVar.f65469d, this.f65468m.f65272g.f65261b);
        C19655m c19655m = this.f65468m.f65272g.f65260a;
        TextView textView = aVar.f65469d;
        OTConfiguration oTConfiguration = this.f65459d;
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
        return this.f65466k.length() + 3;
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
            if (i14 == this.f65466k.length() + 2) {
                aVar.f65469d.setVisibility(8);
                aVar.f65473h.setVisibility(8);
                aVar.f65472g.setVisibility(8);
                this.f65465j.m56044d(aVar.f65474i, this.f65459d);
                return;
            }
            if (i14 > 1) {
                if (i14 == 2) {
                    aVar.f65471f.setVisibility(8);
                }
                aVar.f65470e.setVisibility(0);
                new C19638j().m55611l(this.f65464i, aVar.f65469d, this.f65466k.getString(i14 - 2));
                aVar.f65469d.setTextColor(Color.parseColor(this.f65467l));
                if (this.f65468m != null) {
                    m55687b(aVar);
                    return;
                }
                return;
            }
            if (i14 == 0) {
                aVar.f65469d.setVisibility(8);
                aVar.f65473h.setVisibility(8);
                aVar.f65474i.setVisibility(8);
                if (C19598b.m55455u(this.f65463h)) {
                    textView = aVar.f65472g;
                    textView.setVisibility(8);
                    return;
                }
                aVar.f65472g.setVisibility(0);
                new C19638j().m55611l(this.f65464i, aVar.f65472g, this.f65463h);
                aVar.f65472g.setTextColor(Color.parseColor(this.f65467l));
                C19655m c19655m = this.f65462g.f65272g.f65260a;
                TextView textView3 = aVar.f65472g;
                OTConfiguration oTConfiguration = this.f65459d;
                String str = c19655m.f65323d;
                if (C19598b.m55455u(str) || oTConfiguration == null || (otTypeFaceMap2 = oTConfiguration.getOtTypeFaceMap(str)) == null) {
                    int style = c19655m.f65322c;
                    if (style == -1 && (typeface2 = textView3.getTypeface()) != null) {
                        style = typeface2.getStyle();
                    }
                    textView3.setTypeface(!C19598b.m55455u(c19655m.f65320a) ? Typeface.create(c19655m.f65320a, style) : Typeface.create(textView3.getTypeface(), style));
                } else {
                    textView3.setTypeface(otTypeFaceMap2);
                }
                C19638j.m55600u(aVar.f65472g, this.f65462g.f65272g.f65261b);
                c19643c = this.f65462g.f65272g;
                textView2 = aVar.f65472g;
                m55686a(c19643c, textView2);
            }
            if (i14 == 1) {
                aVar.f65469d.setVisibility(8);
                aVar.f65472g.setVisibility(8);
                aVar.f65474i.setVisibility(8);
                if (C19598b.m55455u(this.f65460e)) {
                    textView = aVar.f65473h;
                    textView.setVisibility(8);
                    return;
                }
                aVar.f65473h.setVisibility(0);
                aVar.f65473h.setText(this.f65460e);
                aVar.f65473h.setTextColor(this.f65461f);
                C46023c1.m145023o0(aVar.f65473h, true);
                C19655m c19655m2 = this.f65462g.f65271f.f65260a;
                TextView textView4 = aVar.f65473h;
                OTConfiguration oTConfiguration2 = this.f65459d;
                String str2 = c19655m2.f65323d;
                if (C19598b.m55455u(str2) || oTConfiguration2 == null || (otTypeFaceMap = oTConfiguration2.getOtTypeFaceMap(str2)) == null) {
                    int style2 = c19655m2.f65322c;
                    if (style2 == -1 && (typeface = textView4.getTypeface()) != null) {
                        style2 = typeface.getStyle();
                    }
                    textView4.setTypeface(!C19598b.m55455u(c19655m2.f65320a) ? Typeface.create(c19655m2.f65320a, style2) : Typeface.create(textView4.getTypeface(), style2));
                } else {
                    textView4.setTypeface(otTypeFaceMap);
                }
                C19638j.m55600u(aVar.f65473h, this.f65462g.f65271f.f65261b);
                c19643c = this.f65462g.f65271f;
                textView2 = aVar.f65473h;
                m55686a(c19643c, textView2);
            }
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OneTrust", "error while rendering purpose items in Vendor detail screen " + e14.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i14) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_iab_illustration_details_purpose_item, viewGroup, false));
    }
}
