package yq3;

import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import ar3.ViewOnKeyListenerC5139e0;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import zq3.C88411c;

/* renamed from: yq3.d0 */
/* loaded from: classes11.dex */
public class C85958d0 extends RecyclerView.AbstractC4670h<c> {

    /* renamed from: d */
    public b f354528d;

    /* renamed from: e */
    public OTPublishersHeadlessSDK f354529e;

    /* renamed from: f */
    public OTVendorUtils f354530f;

    /* renamed from: g */
    public C88411c f354531g = C88411c.m278137o();

    /* renamed from: h */
    public boolean f354532h;

    /* renamed from: i */
    public Map<String, String> f354533i;

    /* renamed from: j */
    public int f354534j;

    /* renamed from: k */
    public JSONObject f354535k;

    /* renamed from: l */
    public List<JSONObject> f354536l;

    /* renamed from: m */
    public ArrayList<String> f354537m;

    /* renamed from: yq3.d0$a */
    public class a implements Comparator<JSONObject> {
        public a(C85958d0 c85958d0) {
        }

        @Override // java.util.Comparator
        public int compare(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
            String lowerCase;
            JSONObject jSONObject3 = jSONObject2;
            String lowerCase2 = "";
            try {
                String string = jSONObject.getString("name");
                Locale locale = Locale.ENGLISH;
                lowerCase = string.toLowerCase(locale);
                try {
                    lowerCase2 = jSONObject3.getString("name").toLowerCase(locale);
                } catch (JSONException e14) {
                    e = e14;
                    OTLogger.m55341a(6, "TVVendorlist", "error while sorting VL json object lists,err : " + e.toString());
                    return lowerCase.compareTo(lowerCase2);
                }
            } catch (JSONException e15) {
                e = e15;
                lowerCase = "";
            }
            return lowerCase.compareTo(lowerCase2);
        }
    }

    /* renamed from: yq3.d0$b */
    public interface b {
    }

    /* renamed from: yq3.d0$c */
    public static class c extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public final TextView f354538d;

        /* renamed from: e */
        public final LinearLayout f354539e;

        public c(View view) {
            super(view);
            this.f354538d = (TextView) view.findViewById(C19617R.id.tv_grp_name);
            this.f354539e = (LinearLayout) view.findViewById(C19617R.id.tv_grp_layout);
        }
    }

    public C85958d0(@NonNull OTVendorUtils oTVendorUtils, @NonNull b bVar, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, boolean z14, Map<String, String> map) {
        this.f354533i = new HashMap();
        this.f354530f = oTVendorUtils;
        this.f354528d = bVar;
        this.f354529e = oTPublishersHeadlessSDK;
        this.f354532h = z14;
        this.f354533i = map;
        oTVendorUtils.refreshList(OTVendorListMode.IAB);
        oTVendorUtils.setVendorsListObject(OTVendorListMode.IAB, m269929c(), false);
    }

    @NonNull
    /* renamed from: c */
    public final JSONObject m269929c() {
        JSONObject jSONObject = new JSONObject();
        if (this.f354532h) {
            JSONObject vendorsByPurpose = this.f354530f.getVendorsByPurpose(this.f354533i, this.f354529e.getVendorListUI(OTVendorListMode.IAB));
            OTLogger.m55341a(3, "TVVendorlist", "Total vendors count with filtered purpose : " + vendorsByPurpose.length());
            return vendorsByPurpose;
        }
        JSONObject vendorListUI = this.f354529e.getVendorListUI(OTVendorListMode.IAB);
        if (vendorListUI != null) {
            jSONObject = vendorListUI;
        }
        OTLogger.m55341a(3, "TVVendorlist", "Total IAB vendors count without filter : " + jSONObject.length());
        return jSONObject;
    }

    /* renamed from: d */
    public final void m269930d(String str, c cVar, View view, boolean z14) {
        if (!z14) {
            cVar.f354538d.setTextColor(Color.parseColor(this.f354531g.f365966k.f65389B.f65334b));
            cVar.f354539e.setBackgroundColor(Color.parseColor(this.f354531g.f365966k.f65389B.f65333a));
            return;
        }
        ViewOnKeyListenerC5139e0 viewOnKeyListenerC5139e0 = (ViewOnKeyListenerC5139e0) this.f354528d;
        viewOnKeyListenerC5139e0.f27874L = false;
        viewOnKeyListenerC5139e0.m24158m(str);
        cVar.f354538d.setTextColor(Color.parseColor(this.f354531g.f365966k.f65389B.f65336d));
        cVar.f354539e.setBackgroundColor(Color.parseColor(this.f354531g.f365966k.f65389B.f65335c));
        if (cVar.getAdapterPosition() == -1 || cVar.getAdapterPosition() == this.f354534j) {
            return;
        }
        this.f354534j = cVar.getAdapterPosition();
    }

    /* renamed from: e */
    public final void m269931e(@NonNull List<JSONObject> list, @NonNull JSONObject jSONObject) {
        String lowerCase = jSONObject.getString("name").toLowerCase(Locale.ENGLISH);
        if (this.f354537m.contains("A_F") && lowerCase.matches("(a|b|c|d|e|f).*")) {
            list.add(jSONObject);
        }
        if (this.f354537m.contains("G_L") && lowerCase.matches("(g|h|i|j|k|l).*")) {
            list.add(jSONObject);
        }
        if (this.f354537m.contains("M_R") && lowerCase.matches("(m|n|o|p|q|r).*")) {
            list.add(jSONObject);
        }
        if (this.f354537m.contains("S_Z") && lowerCase.matches("(s|t|u|v|w|x|y|z).*")) {
            list.add(jSONObject);
        }
    }

    /* renamed from: f */
    public void m269932f(@NonNull final c cVar) throws JSONException {
        int adapterPosition = cVar.getAdapterPosition();
        OTLogger.m55341a(2, "TVVendorlist", "filtered vendors count " + this.f354536l.size());
        final String string = "";
        if (this.f354535k.names() != null) {
            try {
                cVar.setIsRecyclable(false);
                JSONObject jSONObject = this.f354536l.get(adapterPosition);
                string = jSONObject.getString("id");
                cVar.f354538d.setText(jSONObject.getString("name"));
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OneTrust", "exception thrown when rendering vendors, err : " + e14.getMessage());
            }
        }
        cVar.f354538d.setTextColor(Color.parseColor(this.f354531g.f365966k.f65389B.f65334b));
        cVar.f354539e.setBackgroundColor(Color.parseColor(this.f354531g.f365966k.f65389B.f65333a));
        cVar.itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: yq3.b0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z14) {
                this.f354507d.m269930d(string, cVar, view, z14);
            }
        });
        cVar.itemView.setOnKeyListener(new View.OnKeyListener() { // from class: yq3.c0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i14, KeyEvent keyEvent) {
                return this.f354520d.m269933g(cVar, view, i14, keyEvent);
            }
        });
    }

    /* renamed from: g */
    public final boolean m269933g(c cVar, View view, int i14, KeyEvent keyEvent) {
        if (C19636h.m55580a(i14, keyEvent) == 22) {
            this.f354534j = cVar.getAdapterPosition();
            ((ViewOnKeyListenerC5139e0) this.f354528d).m24167y();
            cVar.f354538d.setTextColor(Color.parseColor(this.f354531g.f365966k.f65389B.f65338f));
            cVar.f354539e.setBackgroundColor(Color.parseColor(this.f354531g.f365966k.f65389B.f65337e));
            return true;
        }
        if (cVar.getAdapterPosition() != 0 || C19636h.m55580a(i14, keyEvent) != 25) {
            return false;
        }
        ((ViewOnKeyListenerC5139e0) this.f354528d).m24165u();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.f354536l.size();
    }

    /* renamed from: h */
    public void m269934h() {
        this.f354530f.setVendorsListObject(OTVendorListMode.IAB, m269929c(), false);
        this.f354535k = new JSONObject();
        this.f354535k = this.f354530f.getVendorsListObject(OTVendorListMode.IAB);
        this.f354536l = new ArrayList();
        if (this.f354537m == null) {
            this.f354537m = new ArrayList<>();
        }
        if (C19596a.m55428d(this.f354535k)) {
            OTLogger.m55341a(6, "TVVendorlist", "setVendorListObject: Empty data found for Vendors");
            return;
        }
        JSONArray jSONArrayNames = this.f354535k.names();
        if (jSONArrayNames == null) {
            OTLogger.m55341a(6, "TVVendorlist", "setVendorListObject: Vendor data is empty");
            return;
        }
        for (int i14 = 0; i14 < this.f354535k.length(); i14++) {
            try {
                JSONObject jSONObject = this.f354535k.getJSONObject(jSONArrayNames.get(i14).toString());
                if (this.f354537m.isEmpty()) {
                    this.f354536l.add(jSONObject);
                } else {
                    m269931e(this.f354536l, jSONObject);
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "TVVendorlist", "error while constructing VL json object lists,err : " + e14.toString());
            }
        }
        Collections.sort(this.f354536l, new a(this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) throws JSONException {
        m269932f((c) abstractC4667e0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(ViewGroup viewGroup, int i14) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_pc_list_item_tv, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onViewAttachedToWindow(@NonNull RecyclerView.AbstractC4667e0 abstractC4667e0) {
        c cVar = (c) abstractC4667e0;
        super.onViewAttachedToWindow(cVar);
        if (cVar.getAdapterPosition() == this.f354534j) {
            cVar.itemView.requestFocus();
        }
    }
}
