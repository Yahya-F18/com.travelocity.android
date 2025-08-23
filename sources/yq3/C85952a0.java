package yq3;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ar3.ViewOnKeyListenerC5160z;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import zq3.C88412d;
import zq3.C88413e;

/* renamed from: yq3.a0 */
/* loaded from: classes11.dex */
public class C85952a0 extends RecyclerView.AbstractC4670h<RecyclerView.AbstractC4667e0> {

    /* renamed from: d */
    public JSONObject f354481d;

    /* renamed from: e */
    public final C88412d f354482e = C88412d.m278157d();

    /* renamed from: f */
    public c f354483f;

    /* renamed from: yq3.a0$a */
    public static class a extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public TextView f354484d;

        /* renamed from: e */
        public TextView f354485e;

        /* renamed from: f */
        public TextView f354486f;

        /* renamed from: g */
        public TextView f354487g;

        /* renamed from: h */
        public TextView f354488h;

        /* renamed from: i */
        public TextView f354489i;

        /* renamed from: j */
        public TextView f354490j;

        /* renamed from: k */
        public TextView f354491k;

        /* renamed from: l */
        public TextView f354492l;

        /* renamed from: m */
        public RecyclerView f354493m;

        /* renamed from: n */
        public LinearLayout f354494n;

        /* renamed from: o */
        public LinearLayout f354495o;

        /* renamed from: p */
        public LinearLayout f354496p;

        /* renamed from: q */
        public LinearLayout f354497q;

        /* renamed from: r */
        public LinearLayout f354498r;

        public a(View view) {
            super(view);
            this.f354484d = (TextView) view.findViewById(C19617R.id.disclosure_id_label);
            this.f354485e = (TextView) view.findViewById(C19617R.id.disclosure_type_label);
            this.f354486f = (TextView) view.findViewById(C19617R.id.disclosure_ls_label);
            this.f354487g = (TextView) view.findViewById(C19617R.id.disclosure_domain_label);
            this.f354488h = (TextView) view.findViewById(C19617R.id.disclosure_purpose_label);
            this.f354489i = (TextView) view.findViewById(C19617R.id.disclosure_id_val);
            this.f354490j = (TextView) view.findViewById(C19617R.id.disclosure_type_val);
            this.f354491k = (TextView) view.findViewById(C19617R.id.disclosure_ls_val);
            this.f354492l = (TextView) view.findViewById(C19617R.id.disclosure_domain_val);
            this.f354493m = (RecyclerView) view.findViewById(C19617R.id.disclosure_purpose_listview);
            this.f354494n = (LinearLayout) view.findViewById(C19617R.id.disclosure_id_lyt);
            this.f354495o = (LinearLayout) view.findViewById(C19617R.id.disclosure_type_lyt);
            this.f354496p = (LinearLayout) view.findViewById(C19617R.id.disclosure_ls_lyt);
            this.f354497q = (LinearLayout) view.findViewById(C19617R.id.disclosure_domain_lyt);
            this.f354498r = (LinearLayout) view.findViewById(C19617R.id.disclosure_purpose_lyt);
        }
    }

    /* renamed from: yq3.a0$b */
    public static class b extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public TextView f354499d;

        /* renamed from: e */
        public TextView f354500e;

        /* renamed from: f */
        public TextView f354501f;

        /* renamed from: g */
        public TextView f354502g;

        public b(View view) {
            super(view);
            this.f354499d = (TextView) view.findViewById(C19617R.id.domain_label);
            this.f354500e = (TextView) view.findViewById(C19617R.id.domain_value);
            this.f354501f = (TextView) view.findViewById(C19617R.id.used_label);
            this.f354502g = (TextView) view.findViewById(C19617R.id.used_val);
        }
    }

    /* renamed from: yq3.a0$c */
    public interface c {
    }

    /* renamed from: yq3.a0$d */
    public static class d extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public TextView f354503d;

        public d(View view) {
            super(view);
            this.f354503d = (TextView) view.findViewById(C19617R.id.tv_vd_purpose_item);
        }
    }

    /* renamed from: yq3.a0$e */
    public static class e extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public TextView f354504d;

        public e(View view) {
            super(view);
            this.f354504d = (TextView) view.findViewById(C19617R.id.tv_vd_purpose_title);
        }
    }

    public C85952a0(@NonNull JSONObject jSONObject, c cVar) {
        this.f354481d = jSONObject;
        this.f354483f = cVar;
    }

    /* renamed from: f */
    public static void m269909f(@NonNull TextView textView, @NonNull String str, @NonNull TextView textView2, @NonNull String str2, @NonNull LinearLayout linearLayout) {
        if (C19598b.m55455u(str2)) {
            linearLayout.setVisibility(8);
        } else {
            textView.setText(str);
            textView2.setText(str2);
        }
    }

    /* renamed from: e */
    public final void m269910e(@NonNull TextView textView, String str) {
        String str2 = this.f354482e.f365976b;
        if (!C19598b.m55455u(str)) {
            textView.setText(str);
        }
        textView.setTextColor(Color.parseColor(str2));
    }

    /* renamed from: g */
    public final void m269911g(final a aVar, int i14) {
        boolean z14;
        SharedPreferencesC19595f sharedPreferencesC19595f;
        JSONArray jSONArrayNames = this.f354481d.names();
        if (jSONArrayNames == null) {
            return;
        }
        String strOptString = jSONArrayNames.optString(i14);
        C88413e c88413eM278164b = C88413e.m278164b();
        String str = this.f354482e.f365976b;
        aVar.itemView.setFocusable(true);
        try {
            JSONObject jSONObject = new JSONObject(strOptString);
            long jOptLong = jSONObject.optLong("maxAgeSeconds");
            Context context = aVar.f354493m.getContext();
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z14 = true;
            } else {
                z14 = false;
                sharedPreferencesC19595f = null;
            }
            if (z14) {
                sharedPreferences = sharedPreferencesC19595f;
            }
            String string = sharedPreferences.getString("OT_IAB_PURPOSES_TRANSLATED", "");
            if (C19598b.m55455u(string)) {
                aVar.f354498r.setVisibility(8);
            } else {
                JSONObject jSONObject2 = new JSONObject(string);
                JSONObject jSONObject3 = jSONObject2.has("purposes") ? jSONObject2.getJSONObject("purposes") : null;
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("purposes");
                if (!C19596a.m55427c(jSONArrayOptJSONArray) && !C19596a.m55428d(jSONObject3)) {
                    JSONArray jSONArray = new JSONArray();
                    for (int i15 = 0; i15 < jSONArrayOptJSONArray.length(); i15++) {
                        jSONArray.put(jSONObject3.getJSONObject(jSONArrayOptJSONArray.get(i15).toString()));
                    }
                    C85976v c85976v = new C85976v(jSONArray, str);
                    aVar.f354488h.setText(c88413eM278164b.f366008v);
                    aVar.f354488h.setTextColor(Color.parseColor(str));
                    RecyclerView recyclerView = aVar.f354493m;
                    recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
                    aVar.f354493m.setAdapter(c85976v);
                }
            }
            m269909f(aVar.f354484d, c88413eM278164b.f366004r, aVar.f354489i, (jSONObject.has(ConditionArgument.JSON_PROPERTY_IDENTIFIER) || jSONObject.has("name")) ? jSONObject.optString(ConditionArgument.JSON_PROPERTY_IDENTIFIER).isEmpty() ? jSONObject.optString("name") : jSONObject.optString(ConditionArgument.JSON_PROPERTY_IDENTIFIER) : "", aVar.f354494n);
            m269909f(aVar.f354485e, c88413eM278164b.f366005s, aVar.f354490j, jSONObject.optString("type"), aVar.f354495o);
            m269909f(aVar.f354487g, c88413eM278164b.f366007u, aVar.f354492l, jSONObject.optString("domain"), aVar.f354497q);
            m269909f(aVar.f354486f, c88413eM278164b.f366006t, aVar.f354491k, new C19638j().m55606d(jOptLong, this.f354482e.m278159b(aVar.itemView.getContext())), aVar.f354496p);
            aVar.f354488h.setTextColor(Color.parseColor(str));
            aVar.f354484d.setTextColor(Color.parseColor(str));
            aVar.f354487g.setTextColor(Color.parseColor(str));
            aVar.f354486f.setTextColor(Color.parseColor(str));
            aVar.f354485e.setTextColor(Color.parseColor(str));
            aVar.f354489i.setTextColor(Color.parseColor(str));
            aVar.f354492l.setTextColor(Color.parseColor(str));
            aVar.f354491k.setTextColor(Color.parseColor(str));
            aVar.f354490j.setTextColor(Color.parseColor(str));
            aVar.itemView.setOnKeyListener(new View.OnKeyListener() { // from class: yq3.y
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i16, KeyEvent keyEvent) {
                    return this.f354634d.m269915k(aVar, view, i16, keyEvent);
                }
            });
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "exception thrown while populating disclosure items, err : " + e14.toString());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        JSONObject jSONObject = this.f354481d;
        if (jSONObject == null) {
            return 0;
        }
        return jSONObject.length();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemViewType(int i14) {
        try {
            JSONArray jSONArrayNames = this.f354481d.names();
            if (jSONArrayNames != null) {
                return this.f354481d.getInt(jSONArrayNames.get(i14).toString());
            }
            return 0;
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OneTrust", "error while getting view type " + e14.getMessage());
            return 0;
        }
    }

    /* renamed from: h */
    public final void m269912h(final b bVar, int i14) {
        JSONArray jSONArrayNames = this.f354481d.names();
        if (jSONArrayNames == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(jSONArrayNames.optString(i14));
            C88413e c88413eM278164b = C88413e.m278164b();
            if (!C19596a.m55428d(jSONObject)) {
                if (!jSONObject.has("domain") || C19598b.m55455u(jSONObject.optString("domain"))) {
                    bVar.f354499d.setVisibility(8);
                    bVar.f354500e.setVisibility(8);
                } else {
                    m269910e(bVar.f354499d, c88413eM278164b.f366007u);
                    m269910e(bVar.f354500e, jSONObject.optString("domain"));
                }
                if (!jSONObject.has("use") || C19598b.m55455u(jSONObject.optString("use"))) {
                    bVar.f354501f.setVisibility(8);
                    bVar.f354502g.setVisibility(8);
                } else {
                    m269910e(bVar.f354501f, c88413eM278164b.f366010x);
                    m269910e(bVar.f354502g, jSONObject.optString("use"));
                }
            }
            bVar.itemView.setFocusable(true);
            bVar.itemView.setOnKeyListener(new View.OnKeyListener() { // from class: yq3.x
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i15, KeyEvent keyEvent) {
                    return this.f354632d.m269916l(bVar, view, i15, keyEvent);
                }
            });
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OneTrust", "Error on populating disclosures, err : " + e14.getMessage());
        }
    }

    /* renamed from: i */
    public final void m269913i(final d dVar, int i14) {
        JSONArray jSONArrayNames = this.f354481d.names();
        if (jSONArrayNames == null) {
            return;
        }
        dVar.f354503d.setText(jSONArrayNames.optString(i14));
        dVar.f354503d.setTextColor(Color.parseColor(this.f354482e.f365976b));
        C19636h.m55582e(dVar.f354503d, this.f354482e.f365976b);
        dVar.itemView.setFocusable(true);
        dVar.itemView.setOnKeyListener(new View.OnKeyListener() { // from class: yq3.w
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i15, KeyEvent keyEvent) {
                return this.f354630d.m269917m(dVar, view, i15, keyEvent);
            }
        });
    }

    /* renamed from: j */
    public final void m269914j(final e eVar, int i14) {
        JSONArray jSONArrayNames = this.f354481d.names();
        if (jSONArrayNames == null) {
            return;
        }
        eVar.f354504d.setText(jSONArrayNames.optString(i14));
        eVar.f354504d.setTextColor(Color.parseColor(this.f354482e.f365976b));
        eVar.itemView.setFocusable(true);
        eVar.itemView.setOnKeyListener(new View.OnKeyListener() { // from class: yq3.z
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i15, KeyEvent keyEvent) {
                return this.f354636d.m269918n(eVar, view, i15, keyEvent);
            }
        });
    }

    /* renamed from: k */
    public final /* synthetic */ boolean m269915k(a aVar, View view, int i14, KeyEvent keyEvent) {
        if (C19636h.m55580a(i14, keyEvent) != 24) {
            return false;
        }
        ((ViewOnKeyListenerC5160z) this.f354483f).m24257r();
        aVar.itemView.setFocusable(false);
        return true;
    }

    /* renamed from: l */
    public final /* synthetic */ boolean m269916l(b bVar, View view, int i14, KeyEvent keyEvent) {
        if (C19636h.m55580a(i14, keyEvent) != 24) {
            return false;
        }
        ((ViewOnKeyListenerC5160z) this.f354483f).m24257r();
        bVar.itemView.setFocusable(false);
        return true;
    }

    /* renamed from: m */
    public final /* synthetic */ boolean m269917m(d dVar, View view, int i14, KeyEvent keyEvent) {
        if (C19636h.m55580a(i14, keyEvent) != 24) {
            return false;
        }
        ((ViewOnKeyListenerC5160z) this.f354483f).m24257r();
        dVar.itemView.setFocusable(false);
        return true;
    }

    /* renamed from: n */
    public final /* synthetic */ boolean m269918n(e eVar, View view, int i14, KeyEvent keyEvent) {
        if (C19636h.m55580a(i14, keyEvent) != 24) {
            return false;
        }
        ((ViewOnKeyListenerC5160z) this.f354483f).m24257r();
        eVar.itemView.setFocusable(false);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) {
        int itemViewType = abstractC4667e0.getItemViewType();
        if (itemViewType == 1) {
            m269914j((e) abstractC4667e0, i14);
            return;
        }
        if (itemViewType != 2) {
            if (itemViewType == 3) {
                m269911g((a) abstractC4667e0, i14);
                return;
            } else if (itemViewType == 4) {
                m269912h((b) abstractC4667e0, i14);
                return;
            } else if (itemViewType != 5) {
                return;
            }
        }
        m269913i((d) abstractC4667e0, i14);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i14) {
        if (i14 == 1) {
            return new e(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_tv_vendor_details_purpose_title_item, viewGroup, false));
        }
        if (i14 == 2) {
            return new d(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_tv_vendor_details_purpose_item, viewGroup, false));
        }
        if (i14 == 3) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_tv_vendor_disclosure_item, viewGroup, false));
        }
        if (i14 == 4) {
            return new b(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_tv_vendor_domains_used_item, viewGroup, false));
        }
        if (i14 == 5) {
            return new d(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_tv_vendor_details_standard_retention_item, viewGroup, false));
        }
        throw new RuntimeException("Invalid view type found");
    }
}
