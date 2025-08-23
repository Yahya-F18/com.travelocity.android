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
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import zq3.C88411c;

/* renamed from: yq3.c */
/* loaded from: classes11.dex */
public class C85955c extends RecyclerView.AbstractC4670h<c> {

    /* renamed from: d */
    public b f354510d;

    /* renamed from: e */
    public OTPublishersHeadlessSDK f354511e;

    /* renamed from: f */
    public OTVendorUtils f354512f;

    /* renamed from: g */
    public C88411c f354513g = C88411c.m278137o();

    /* renamed from: h */
    public int f354514h;

    /* renamed from: i */
    public JSONObject f354515i;

    /* renamed from: j */
    public List<JSONObject> f354516j;

    /* renamed from: k */
    public ArrayList<String> f354517k;

    /* renamed from: yq3.c$a */
    public class a implements Comparator<JSONObject> {
        public a(C85955c c85955c) {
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
                    OTLogger.m55341a(6, "TVGoogleVendors", "error while sorting VL json object lists,err : " + e.toString());
                    return lowerCase.compareTo(lowerCase2);
                }
            } catch (JSONException e15) {
                e = e15;
                lowerCase = "";
            }
            return lowerCase.compareTo(lowerCase2);
        }
    }

    /* renamed from: yq3.c$b */
    public interface b {
    }

    /* renamed from: yq3.c$c */
    public static class c extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public final TextView f354518d;

        /* renamed from: e */
        public final LinearLayout f354519e;

        public c(View view) {
            super(view);
            this.f354518d = (TextView) view.findViewById(C19617R.id.tv_grp_name);
            this.f354519e = (LinearLayout) view.findViewById(C19617R.id.tv_grp_layout);
        }
    }

    public C85955c(@NonNull OTVendorUtils oTVendorUtils, @NonNull b bVar, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        this.f354512f = oTVendorUtils;
        this.f354510d = bVar;
        this.f354511e = oTPublishersHeadlessSDK;
        oTVendorUtils.refreshList(OTVendorListMode.GOOGLE);
        oTVendorUtils.setVendorsListObject(OTVendorListMode.GOOGLE, m269921c(), false);
    }

    @NonNull
    /* renamed from: c */
    public final JSONObject m269921c() {
        JSONObject jSONObject = new JSONObject();
        JSONObject vendorListUI = this.f354511e.getVendorListUI(OTVendorListMode.GOOGLE);
        if (vendorListUI != null) {
            jSONObject = vendorListUI;
        }
        OTLogger.m55341a(3, "TVGoogleVendors", "Total Google vendors count: " + jSONObject.length());
        return jSONObject;
    }

    /* renamed from: d */
    public final void m269922d(String str, c cVar, View view, boolean z14) {
        if (!z14) {
            cVar.f354518d.setTextColor(Color.parseColor(this.f354513g.f365966k.f65389B.f65334b));
            cVar.f354519e.setBackgroundColor(Color.parseColor(this.f354513g.f365966k.f65389B.f65333a));
            return;
        }
        ViewOnKeyListenerC5139e0 viewOnKeyListenerC5139e0 = (ViewOnKeyListenerC5139e0) this.f354510d;
        viewOnKeyListenerC5139e0.f27874L = false;
        viewOnKeyListenerC5139e0.m24158m(str);
        cVar.f354518d.setTextColor(Color.parseColor(this.f354513g.f365966k.f65389B.f65336d));
        cVar.f354519e.setBackgroundColor(Color.parseColor(this.f354513g.f365966k.f65389B.f65335c));
        if (cVar.getAdapterPosition() == -1 || cVar.getAdapterPosition() == this.f354514h) {
            return;
        }
        this.f354514h = cVar.getAdapterPosition();
    }

    /* renamed from: e */
    public final void m269923e(@NonNull List<JSONObject> list, @NonNull JSONObject jSONObject) {
        String lowerCase = jSONObject.getString("name").toLowerCase(Locale.ENGLISH);
        if (this.f354517k.contains("A_F") && lowerCase.matches("(a|b|c|d|e|f]).*")) {
            list.add(jSONObject);
        }
        if (this.f354517k.contains("G_L") && lowerCase.matches("(g|h|i|j|k|l]).*")) {
            list.add(jSONObject);
        }
        if (this.f354517k.contains("M_R") && lowerCase.matches("(m|n|o|p|q|r]).*")) {
            list.add(jSONObject);
        }
        if (this.f354517k.contains("S_Z") && lowerCase.matches("(s|t|u|v|w|x|y|z]).*")) {
            list.add(jSONObject);
        }
    }

    /* renamed from: f */
    public void m269924f(@NonNull final c cVar) throws JSONException {
        int adapterPosition = cVar.getAdapterPosition();
        final String string = "";
        if (this.f354515i.names() != null) {
            try {
                cVar.setIsRecyclable(false);
                JSONObject jSONObject = this.f354516j.get(adapterPosition);
                string = jSONObject.getString("id");
                cVar.f354518d.setText(jSONObject.getString("name"));
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OneTrust", "exception thrown when rendering vendors, err : " + e14.getMessage());
            }
        }
        cVar.f354518d.setTextColor(Color.parseColor(this.f354513g.f365966k.f65389B.f65334b));
        cVar.f354519e.setBackgroundColor(Color.parseColor(this.f354513g.f365966k.f65389B.f65333a));
        cVar.itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: yq3.a
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z14) {
                this.f354478d.m269922d(string, cVar, view, z14);
            }
        });
        cVar.itemView.setOnKeyListener(new View.OnKeyListener() { // from class: yq3.b
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i14, KeyEvent keyEvent) {
                return this.f354505d.m269925g(cVar, view, i14, keyEvent);
            }
        });
    }

    /* renamed from: g */
    public final boolean m269925g(c cVar, View view, int i14, KeyEvent keyEvent) {
        if (C19636h.m55580a(i14, keyEvent) == 22) {
            this.f354514h = cVar.getAdapterPosition();
            ((ViewOnKeyListenerC5139e0) this.f354510d).m24167y();
            cVar.f354518d.setTextColor(Color.parseColor(this.f354513g.f365966k.f65389B.f65338f));
            cVar.f354519e.setBackgroundColor(Color.parseColor(this.f354513g.f365966k.f65389B.f65337e));
            return true;
        }
        if (cVar.getAdapterPosition() != 0 || C19636h.m55580a(i14, keyEvent) != 25) {
            return false;
        }
        ((ViewOnKeyListenerC5139e0) this.f354510d).m24165u();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.f354516j.size();
    }

    /* renamed from: h */
    public void m269926h() {
        this.f354512f.setVendorsListObject(OTVendorListMode.GOOGLE, m269921c(), false);
        this.f354515i = new JSONObject();
        this.f354515i = this.f354512f.getVendorsListObject(OTVendorListMode.GOOGLE);
        this.f354516j = new ArrayList();
        if (this.f354517k == null) {
            this.f354517k = new ArrayList<>();
        }
        if (C19596a.m55428d(this.f354515i)) {
            OTLogger.m55341a(6, "TVGoogleVendors", "setVendorListObject: Empty data found for Vendors");
            return;
        }
        JSONArray jSONArrayNames = this.f354515i.names();
        if (jSONArrayNames == null) {
            OTLogger.m55341a(6, "TVGoogleVendors", "setVendorListObject: Vendor data is empty");
            return;
        }
        for (int i14 = 0; i14 < this.f354515i.length(); i14++) {
            try {
                JSONObject jSONObject = this.f354515i.getJSONObject(jSONArrayNames.get(i14).toString());
                if (this.f354517k.isEmpty()) {
                    this.f354516j.add(jSONObject);
                } else {
                    m269923e(this.f354516j, jSONObject);
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "TVGoogleVendors", "error while constructing VL json object lists,err : " + e14.toString());
            }
        }
        Collections.sort(this.f354516j, new a(this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) throws JSONException {
        m269924f((c) abstractC4667e0);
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
        if (cVar.getAdapterPosition() == this.f354514h) {
            cVar.itemView.requestFocus();
        }
    }
}
