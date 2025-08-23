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
import ar3.ViewOnKeyListenerC5152r;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import zq3.C88411c;

/* renamed from: yq3.n */
/* loaded from: classes11.dex */
public class C85968n extends RecyclerView.AbstractC4670h<b> {

    /* renamed from: d */
    public final a f354583d;

    /* renamed from: e */
    public JSONArray f354584e;

    /* renamed from: f */
    public String f354585f;

    /* renamed from: g */
    public List<String> f354586g;

    /* renamed from: yq3.n$a */
    public interface a {
    }

    /* renamed from: yq3.n$b */
    public static class b extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public final TextView f354587d;

        /* renamed from: e */
        public final CheckBox f354588e;

        /* renamed from: f */
        public final LinearLayout f354589f;

        /* renamed from: g */
        public CardView f354590g;

        public b(View view) {
            super(view);
            this.f354587d = (TextView) view.findViewById(C19617R.id.ot_tv_filter_purpose);
            this.f354588e = (CheckBox) view.findViewById(C19617R.id.ot_tv_filter_item_cb);
            this.f354589f = (LinearLayout) view.findViewById(C19617R.id.ot_tv_filter_item_layout);
            this.f354590g = (CardView) view.findViewById(C19617R.id.ot_tv_filter_item_card);
        }
    }

    public C85968n(@NonNull JSONArray jSONArray, @NonNull String str, @NonNull List<String> list, @NonNull a aVar) {
        new ArrayList();
        this.f354584e = jSONArray;
        this.f354585f = str;
        this.f354583d = aVar;
        this.f354586g = list;
    }

    /* renamed from: g */
    public static /* synthetic */ boolean m269949g(b bVar, View view, int i14, KeyEvent keyEvent) {
        if (C19636h.m55580a(i14, keyEvent) != 21) {
            return false;
        }
        bVar.f354588e.setChecked(!r0.isChecked());
        return false;
    }

    /* renamed from: c */
    public void m269950c(@NonNull CheckBox checkBox, int i14) {
        checkBox.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{i14, i14}));
    }

    /* renamed from: d */
    public void m269951d(final b bVar) throws JSONException {
        boolean z14 = false;
        bVar.setIsRecyclable(false);
        try {
            final C88411c c88411cM278137o = C88411c.m278137o();
            JSONObject jSONObject = this.f354584e.getJSONObject(bVar.getAdapterPosition());
            bVar.f354587d.setText(jSONObject.getString("GroupName"));
            final String strOptString = jSONObject.optString("CustomGroupId", "");
            int i14 = 0;
            while (true) {
                if (i14 >= this.f354586g.size()) {
                    break;
                }
                if (this.f354586g.get(i14).trim().equals(strOptString)) {
                    z14 = true;
                    break;
                }
                i14++;
            }
            bVar.f354588e.setChecked(z14);
            final String strM55590c = new C19636h().m55590c(c88411cM278137o.m278148k());
            bVar.f354589f.setBackgroundColor(Color.parseColor(strM55590c));
            bVar.f354587d.setTextColor(Color.parseColor(this.f354585f));
            m269950c(bVar.f354588e, Color.parseColor(this.f354585f));
            bVar.f354590g.setCardElevation(1.0f);
            bVar.itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: yq3.k
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z15) {
                    this.f354575d.m269953f(bVar, c88411cM278137o, strM55590c, view, z15);
                }
            });
            bVar.f354590g.setOnKeyListener(new View.OnKeyListener() { // from class: yq3.l
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i15, KeyEvent keyEvent) {
                    return C85968n.m269949g(bVar, view, i15, keyEvent);
                }
            });
            bVar.f354588e.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: yq3.m
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z15) {
                    this.f354580a.m269952e(bVar, strOptString, compoundButton, z15);
                }
            });
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "error while parsing " + e14.getMessage());
        }
    }

    /* renamed from: e */
    public final void m269952e(b bVar, String str, CompoundButton compoundButton, boolean z14) {
        String str2;
        if (!bVar.f354588e.isChecked()) {
            this.f354586g.remove(str);
            ((ViewOnKeyListenerC5152r) this.f354583d).f28058j = this.f354586g;
            str2 = "Purposes Removed : " + str;
        } else {
            if (this.f354586g.contains(str)) {
                return;
            }
            this.f354586g.add(str);
            ((ViewOnKeyListenerC5152r) this.f354583d).f28058j = this.f354586g;
            str2 = "Purposes Added : " + str;
        }
        OTLogger.m55341a(4, "OneTrust", str2);
    }

    /* renamed from: f */
    public final void m269953f(b bVar, C88411c c88411c, String str, View view, boolean z14) {
        if (z14) {
            bVar.f354589f.setBackgroundColor(Color.parseColor(c88411c.f365966k.f65424y.f65306i));
            bVar.f354587d.setTextColor(Color.parseColor(c88411c.f365966k.f65424y.f65307j));
            m269950c(bVar.f354588e, Color.parseColor(c88411c.f365966k.f65424y.f65307j));
            bVar.f354590g.setCardElevation(6.0f);
            return;
        }
        bVar.f354589f.setBackgroundColor(Color.parseColor(str));
        bVar.f354587d.setTextColor(Color.parseColor(this.f354585f));
        m269950c(bVar.f354588e, Color.parseColor(this.f354585f));
        bVar.f354590g.setCardElevation(1.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.f354584e.length();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) throws JSONException {
        m269951d((b) abstractC4667e0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(ViewGroup viewGroup, int i14) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_tv_purpose_filter_item, viewGroup, false));
    }
}
