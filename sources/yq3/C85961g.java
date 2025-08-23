package yq3;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import ar3.ViewOnKeyListenerC5150p;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19659q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import zq3.C88411c;

/* renamed from: yq3.g */
/* loaded from: classes11.dex */
public class C85961g extends RecyclerView.AbstractC4670h<b> {

    /* renamed from: d */
    public a f354548d;

    /* renamed from: e */
    public JSONArray f354549e;

    /* renamed from: f */
    public C88411c f354550f = C88411c.m278137o();

    /* renamed from: g */
    public int f354551g;

    /* renamed from: h */
    public final JSONObject f354552h;

    /* renamed from: yq3.g$a */
    public interface a {
    }

    /* renamed from: yq3.g$b */
    public static class b extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public TextView f354553d;

        /* renamed from: e */
        public TextView f354554e;

        /* renamed from: f */
        public LinearLayout f354555f;

        public b(View view) {
            super(view);
            this.f354553d = (TextView) view.findViewById(C19617R.id.tv_grp_name);
            this.f354554e = (TextView) view.findViewById(C19617R.id.tv_group_vendor_count);
            this.f354555f = (LinearLayout) view.findViewById(C19617R.id.tv_grp_layout);
        }
    }

    public C85961g(@NonNull Context context, @NonNull JSONArray jSONArray, @NonNull a aVar) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        JSONObject jSONObject;
        this.f354549e = jSONArray;
        this.f354548d = aVar;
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
        this.f354552h = jSONObject;
    }

    /* renamed from: c */
    public final void m269937c(JSONObject jSONObject, b bVar, C19659q c19659q, View view, boolean z14) {
        if (!z14) {
            bVar.f354555f.setBackgroundColor(Color.parseColor(c19659q.f65333a));
            bVar.f354553d.setTextColor(Color.parseColor(c19659q.f65334b));
            bVar.f354554e.setTextColor(Color.parseColor(c19659q.f65334b));
            return;
        }
        a aVar = this.f354548d;
        int adapterPosition = bVar.getAdapterPosition();
        ViewOnKeyListenerC5150p viewOnKeyListenerC5150p = (ViewOnKeyListenerC5150p) aVar;
        viewOnKeyListenerC5150p.m24221n(jSONObject, false);
        if (adapterPosition != -1) {
            C85961g c85961g = viewOnKeyListenerC5150p.f28027t;
            if (adapterPosition != c85961g.f354551g) {
                c85961g.f354551g = adapterPosition;
                viewOnKeyListenerC5150p.f28028u = false;
            }
        }
        bVar.f354555f.setBackgroundColor(Color.parseColor(c19659q.f65335c));
        bVar.f354553d.setTextColor(Color.parseColor(c19659q.f65336d));
        bVar.f354554e.setTextColor(Color.parseColor(c19659q.f65336d));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(final b bVar, final int i14) throws JSONException {
        StringBuilder sb4;
        try {
            final C19659q c19659q = this.f354550f.f365966k.f65389B;
            final JSONObject jSONObject = this.f354549e.getJSONObject(bVar.getAdapterPosition());
            bVar.f354553d.setTextColor(Color.parseColor(this.f354550f.f365966k.f65389B.f65334b));
            bVar.f354555f.setBackgroundColor(Color.parseColor(c19659q.f65333a));
            C19638j c19638j = new C19638j();
            c19638j.m55611l(bVar.f354555f.getContext(), bVar.f354553d, jSONObject.optString(C19598b.m55455u(jSONObject.optString("GroupNameOTT")) ? "GroupName" : "GroupNameOTT"));
            bVar.f354554e.setTextColor(Color.parseColor(this.f354550f.f365966k.f65389B.f65334b));
            C88411c c88411c = this.f354550f;
            String strM55608g = c19638j.m55608g(c88411c.f365962g, this.f354552h, jSONObject, c88411c.f365961f, c88411c.f365960e);
            if (C19598b.m55455u(strM55608g)) {
                bVar.f354554e.setVisibility(8);
            } else {
                c19638j.m55611l(bVar.f354555f.getContext(), bVar.f354554e, strM55608g);
                bVar.f354554e.setVisibility(0);
            }
            bVar.itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: yq3.e
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z14) {
                    this.f354540d.m269937c(jSONObject, bVar, c19659q, view, z14);
                }
            });
            bVar.itemView.setOnKeyListener(new View.OnKeyListener() { // from class: yq3.f
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i15, KeyEvent keyEvent) {
                    return this.f354544d.m269939e(bVar, c19659q, i14, view, i15, keyEvent);
                }
            });
        } catch (StringIndexOutOfBoundsException e14) {
            sb4 = new StringBuilder();
            sb4.append("TV PC: error in rendering groups due to corrupted data,  ");
            sb4.append(e14);
            OTLogger.m55341a(6, "OneTrust", sb4.toString());
        } catch (JSONException e15) {
            sb4 = new StringBuilder();
            sb4.append("TV PC: error in rendering groups ");
            sb4.append(e15.getMessage());
            OTLogger.m55341a(6, "OneTrust", sb4.toString());
        }
    }

    /* renamed from: e */
    public final boolean m269939e(b bVar, C19659q c19659q, int i14, View view, int i15, KeyEvent keyEvent) {
        if (C19636h.m55580a(i15, keyEvent) == 22) {
            int adapterPosition = bVar.getAdapterPosition();
            this.f354551g = adapterPosition;
            ViewOnKeyListenerC5150p viewOnKeyListenerC5150p = (ViewOnKeyListenerC5150p) this.f354548d;
            viewOnKeyListenerC5150p.f28028u = true;
            viewOnKeyListenerC5150p.f28023p.m24180s();
            Bundle bundle = new Bundle();
            bundle.putInt("OT_FOCUSED_PC_LIST_ITEM", adapterPosition);
            viewOnKeyListenerC5150p.setArguments(bundle);
            bVar.f354555f.setBackgroundColor(Color.parseColor(c19659q.f65337e));
            bVar.f354553d.setTextColor(Color.parseColor(c19659q.f65338f));
            bVar.f354554e.setTextColor(Color.parseColor(c19659q.f65338f));
            return true;
        }
        if (C19636h.m55580a(i15, keyEvent) == 24) {
            ((ViewOnKeyListenerC5150p) this.f354548d).f28027t.notifyDataSetChanged();
        }
        if (bVar.getAdapterPosition() == 0 && C19636h.m55580a(i15, keyEvent) == 25) {
            bVar.f354555f.requestFocus();
            return true;
        }
        if (i14 != this.f354549e.length() - 1 || C19636h.m55580a(i15, keyEvent) != 26) {
            return false;
        }
        ViewOnKeyListenerC5150p viewOnKeyListenerC5150p2 = (ViewOnKeyListenerC5150p) this.f354548d;
        viewOnKeyListenerC5150p2.f28028u = false;
        viewOnKeyListenerC5150p2.f28015h.requestFocus();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.f354549e.length();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(ViewGroup viewGroup, int i14) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_pc_list_item_tv, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onViewAttachedToWindow(@NonNull RecyclerView.AbstractC4667e0 abstractC4667e0) {
        b bVar = (b) abstractC4667e0;
        super.onViewAttachedToWindow(bVar);
        if (bVar.getAdapterPosition() == this.f354551g) {
            bVar.itemView.requestFocus();
        }
    }
}
