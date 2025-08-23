package com.onetrust.otpublishers.headless.p157UI.adapter;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19646d0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19771m0;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.UI.adapter.p */
/* loaded from: classes11.dex */
public class C19700p extends RecyclerView.AbstractC4670h<b> {

    /* renamed from: d */
    public final OTConfiguration f65653d;

    /* renamed from: e */
    public final a f65654e;

    /* renamed from: f */
    public JSONArray f65655f;

    /* renamed from: g */
    public Map<String, String> f65656g = new HashMap();

    /* renamed from: h */
    public C19646d0 f65657h;

    /* renamed from: com.onetrust.otpublishers.headless.UI.adapter.p$a */
    public interface a {
    }

    /* renamed from: com.onetrust.otpublishers.headless.UI.adapter.p$b */
    public static class b extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public TextView f65658d;

        /* renamed from: e */
        public CheckBox f65659e;

        /* renamed from: f */
        public View f65660f;

        public b(View view) {
            super(view);
            this.f65658d = (TextView) view.findViewById(C19617R.id.purpose_name);
            this.f65659e = (CheckBox) view.findViewById(C19617R.id.purpose_select);
            this.f65660f = view.findViewById(C19617R.id.purpose_name_divider);
        }
    }

    public C19700p(@NonNull JSONArray jSONArray, @NonNull Map<String, String> map, @NonNull C19646d0 c19646d0, OTConfiguration oTConfiguration, @NonNull a aVar) {
        this.f65655f = jSONArray;
        this.f65657h = c19646d0;
        this.f65653d = oTConfiguration;
        this.f65654e = aVar;
        m55757f(map);
    }

    @NonNull
    /* renamed from: b */
    public Map<String, String> m55753b() {
        OTLogger.m55341a(4, "OneTrust", "Purposes to pass on apply filters : " + this.f65656g);
        return this.f65656g;
    }

    /* renamed from: c */
    public final void m55754c(@NonNull TextView textView, @NonNull C19643c c19643c) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        C19655m c19655m = c19643c.f65260a;
        OTConfiguration oTConfiguration = this.f65653d;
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
        if (!C19598b.m55455u(c19643c.f65262c)) {
            textView.setTextColor(Color.parseColor(c19643c.f65262c));
        }
        C19638j.m55600u(textView, c19643c.f65261b);
    }

    /* renamed from: d */
    public void m55755d(final b bVar) throws JSONException {
        bVar.setIsRecyclable(false);
        try {
            JSONObject jSONObject = this.f65655f.getJSONObject(bVar.getAdapterPosition());
            final String string = jSONObject.getString("Type");
            bVar.f65658d.setText(jSONObject.getString("GroupName"));
            final String string2 = jSONObject.getString("CustomGroupId");
            boolean zContainsKey = m55753b().containsKey(string2);
            OTLogger.m55341a(3, "OTPurposeListAdapter", "purpose status : " + zContainsKey);
            bVar.f65659e.setChecked(zContainsKey);
            bVar.f65659e.setContentDescription("Filter");
            bVar.f65658d.setLabelFor(C19617R.id.purpose_select);
            C19646d0 c19646d0 = this.f65657h;
            if (c19646d0 != null) {
                m55754c(bVar.f65658d, c19646d0.f65290m);
                if (!C19598b.m55455u(this.f65657h.f65285h) && !C19598b.m55455u(this.f65657h.f65290m.f65262c)) {
                    C19827c.m56033d(bVar.f65659e, Color.parseColor(this.f65657h.f65285h), Color.parseColor(this.f65657h.f65290m.f65262c));
                }
                String str = this.f65657h.f65279b;
                C19827c.m56032c(bVar.f65660f, str);
                if (bVar.getAdapterPosition() == 0) {
                    OTLogger.m55341a(3, "OT_Automation", "setLineBreakColor Vendor Filter List: " + str);
                }
            }
            bVar.f65659e.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f65647d.m55756e(bVar, string2, string, view);
                }
            });
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "error while parsing " + e14.getMessage());
        }
    }

    /* renamed from: e */
    public final void m55756e(b bVar, String str, String str2, View view) {
        String str3;
        boolean zIsChecked = bVar.f65659e.isChecked();
        C19646d0 c19646d0 = this.f65657h;
        if (c19646d0 != null && !C19598b.m55455u(c19646d0.f65285h) && !C19598b.m55455u(this.f65657h.f65290m.f65262c)) {
            C19827c.m56033d(bVar.f65659e, Color.parseColor(this.f65657h.f65285h), Color.parseColor(this.f65657h.f65290m.f65262c));
        }
        if (!zIsChecked) {
            this.f65656g.remove(str);
            ((ViewOnClickListenerC19771m0) this.f65654e).f66036o = this.f65656g;
            str3 = "Purposes Removed : " + str;
        } else {
            if (this.f65656g.containsKey(str)) {
                return;
            }
            this.f65656g.put(str, str2);
            ((ViewOnClickListenerC19771m0) this.f65654e).f66036o = this.f65656g;
            str3 = "Purposes Added : " + str;
        }
        OTLogger.m55341a(4, "OneTrust", str3);
    }

    /* renamed from: f */
    public final void m55757f(@NonNull Map<String, String> map) {
        this.f65656g = new HashMap(map);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.f65655f.length();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) throws JSONException {
        m55755d((b) abstractC4667e0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(ViewGroup viewGroup, int i14) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_purpose_list_item, viewGroup, false));
    }
}
