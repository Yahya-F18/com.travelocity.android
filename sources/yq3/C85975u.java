package yq3;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import ar3.ViewOnKeyListenerC5131a0;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import zq3.C88411c;

/* renamed from: yq3.u */
/* loaded from: classes11.dex */
public class C85975u extends RecyclerView.AbstractC4670h<b> {

    /* renamed from: d */
    public final a f354619d;

    /* renamed from: e */
    public JSONArray f354620e;

    /* renamed from: f */
    public String f354621f;

    /* renamed from: g */
    public Map<String, String> f354622g;

    /* renamed from: yq3.u$a */
    public interface a {
    }

    /* renamed from: yq3.u$b */
    public static class b extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public final TextView f354623d;

        /* renamed from: e */
        public final CheckBox f354624e;

        /* renamed from: f */
        public final LinearLayout f354625f;

        /* renamed from: g */
        public CardView f354626g;

        public b(View view) {
            super(view);
            this.f354623d = (TextView) view.findViewById(C19617R.id.ot_tv_filter_purpose);
            this.f354624e = (CheckBox) view.findViewById(C19617R.id.ot_tv_filter_item_cb);
            this.f354625f = (LinearLayout) view.findViewById(C19617R.id.ot_tv_filter_item_layout);
            this.f354626g = (CardView) view.findViewById(C19617R.id.ot_tv_filter_item_card);
        }
    }

    public C85975u(@NonNull JSONArray jSONArray, @NonNull String str, @NonNull Map<String, String> map, @NonNull a aVar) {
        this.f354622g = new HashMap();
        this.f354620e = jSONArray;
        this.f354621f = str;
        this.f354619d = aVar;
        this.f354622g = new HashMap(map);
    }

    /* renamed from: h */
    public static /* synthetic */ boolean m269963h(b bVar, View view, int i14, KeyEvent keyEvent) {
        if (C19636h.m55580a(i14, keyEvent) != 21) {
            return false;
        }
        bVar.f354624e.setChecked(!r0.isChecked());
        return false;
    }

    /* renamed from: c */
    public Map<String, String> m269964c() {
        OTLogger.m55341a(4, "OneTrust", "Purposes to pass on apply filters : " + this.f354622g);
        return this.f354622g;
    }

    /* renamed from: d */
    public void m269965d(@NonNull CheckBox checkBox, int i14) {
        checkBox.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{i14, i14}));
    }

    /* renamed from: e */
    public void m269966e(final b bVar) throws JSONException {
        bVar.setIsRecyclable(false);
        try {
            final C88411c c88411cM278137o = C88411c.m278137o();
            JSONObject jSONObject = this.f354620e.getJSONObject(bVar.getAdapterPosition());
            bVar.f354623d.setText(jSONObject.getString("GroupName"));
            final String strOptString = jSONObject.optString("CustomGroupId", "");
            bVar.f354624e.setChecked(m269964c() != null ? m269964c().containsKey(strOptString) : false);
            final String strM55590c = new C19636h().m55590c(c88411cM278137o.m278148k());
            bVar.f354625f.setBackgroundColor(Color.parseColor(strM55590c));
            bVar.f354623d.setTextColor(Color.parseColor(this.f354621f));
            m269965d(bVar.f354624e, Color.parseColor(this.f354621f));
            bVar.f354626g.setCardElevation(1.0f);
            bVar.itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: yq3.r
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z14) {
                    this.f354610d.m269968g(bVar, c88411cM278137o, strM55590c, view, z14);
                }
            });
            bVar.f354626g.setOnKeyListener(new View.OnKeyListener() { // from class: yq3.s
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i14, KeyEvent keyEvent) {
                    return C85975u.m269963h(bVar, view, i14, keyEvent);
                }
            });
            final String string = jSONObject.getString("Type");
            bVar.f354624e.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: yq3.t
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                    this.f354615a.m269967f(bVar, strOptString, string, compoundButton, z14);
                }
            });
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "error while parsing " + e14.getMessage());
        }
    }

    /* renamed from: f */
    public final void m269967f(b bVar, String str, String str2, CompoundButton compoundButton, boolean z14) {
        String str3;
        if (!bVar.f354624e.isChecked()) {
            this.f354622g.remove(str);
            ((ViewOnKeyListenerC5131a0) this.f354619d).f27826j = this.f354622g;
            str3 = "Purposes Removed : " + str;
        } else {
            if (this.f354622g.containsKey(str)) {
                return;
            }
            this.f354622g.put(str, str2);
            ((ViewOnKeyListenerC5131a0) this.f354619d).f27826j = this.f354622g;
            str3 = "Purposes Added : " + str;
        }
        OTLogger.m55341a(4, "OneTrust", str3);
    }

    /* renamed from: g */
    public final void m269968g(b bVar, C88411c c88411c, String str, View view, boolean z14) {
        if (z14) {
            bVar.f354625f.setBackgroundColor(Color.parseColor(c88411c.f365966k.f65424y.f65306i));
            bVar.f354623d.setTextColor(Color.parseColor(c88411c.f365966k.f65424y.f65307j));
            m269965d(bVar.f354624e, Color.parseColor(c88411c.f365966k.f65424y.f65307j));
            bVar.f354626g.setCardElevation(6.0f);
            return;
        }
        bVar.f354625f.setBackgroundColor(Color.parseColor(str));
        bVar.f354623d.setTextColor(Color.parseColor(this.f354621f));
        m269965d(bVar.f354624e, Color.parseColor(this.f354621f));
        bVar.f354626g.setCardElevation(1.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.f354620e.length();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) throws JSONException {
        m269966e((b) abstractC4667e0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(ViewGroup viewGroup, int i14) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_tv_purpose_filter_item, viewGroup, false));
    }
}
