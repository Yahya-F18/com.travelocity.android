package yq3;

import android.content.Context;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import ar3.ViewOnKeyListenerC5154t;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.Helper.C19551e;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import zq3.C88411c;
import zq3.C88412d;

/* renamed from: yq3.q */
/* loaded from: classes11.dex */
public class C85971q extends RecyclerView.AbstractC4670h<c> {

    /* renamed from: l */
    public static final Pattern f354596l = Pattern.compile("([a-f]).*");

    /* renamed from: m */
    public static final Pattern f354597m = Pattern.compile("([g-l]).*");

    /* renamed from: n */
    public static final Pattern f354598n = Pattern.compile("([m-r]).*");

    /* renamed from: o */
    public static final Pattern f354599o = Pattern.compile("([s-z]).*");

    /* renamed from: d */
    public b f354600d;

    /* renamed from: g */
    public List<String> f354603g;

    /* renamed from: h */
    public int f354604h;

    /* renamed from: i */
    public List<JSONObject> f354605i;

    /* renamed from: j */
    public ArrayList<String> f354606j;

    /* renamed from: k */
    public Context f354607k;

    /* renamed from: f */
    public C88411c f354602f = C88411c.m278137o();

    /* renamed from: e */
    public JSONArray f354601e = C88412d.m278157d().m278161f();

    /* renamed from: yq3.q$a */
    public class a implements Comparator<JSONObject> {
        public a(C85971q c85971q) {
        }

        @Override // java.util.Comparator
        public int compare(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
            String lowerCase;
            JSONObject jSONObject3 = jSONObject2;
            String lowerCase2 = "";
            try {
                String string = jSONObject.getString("Name");
                Locale locale = Locale.ENGLISH;
                lowerCase = string.toLowerCase(locale);
                try {
                    lowerCase2 = jSONObject3.getString("Name").toLowerCase(locale);
                } catch (JSONException e14) {
                    e = e14;
                    OTLogger.m55341a(6, "TVSdkList", "error while sorting VL json object lists,err : " + e.toString());
                    return lowerCase.compareTo(lowerCase2);
                }
            } catch (JSONException e15) {
                e = e15;
                lowerCase = "";
            }
            return lowerCase.compareTo(lowerCase2);
        }
    }

    /* renamed from: yq3.q$b */
    public interface b {
    }

    /* renamed from: yq3.q$c */
    public static class c extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public final TextView f354608d;

        /* renamed from: e */
        public final LinearLayout f354609e;

        public c(View view) {
            super(view);
            this.f354608d = (TextView) view.findViewById(C19617R.id.tv_grp_name);
            this.f354609e = (LinearLayout) view.findViewById(C19617R.id.tv_grp_layout);
        }
    }

    public C85971q(@NonNull Context context, @NonNull b bVar, List<String> list) {
        this.f354603g = new ArrayList();
        this.f354600d = bVar;
        this.f354603g = list;
        this.f354607k = context;
    }

    /* renamed from: c */
    public List<JSONObject> m269956c() {
        JSONArray jSONArrayM55146b = new C19551e(this.f354607k).m55146b(this.f354603g, this.f354601e);
        this.f354605i = new ArrayList();
        if (this.f354606j == null) {
            this.f354606j = new ArrayList<>();
        }
        if (C19596a.m55427c(jSONArrayM55146b)) {
            OTLogger.m55341a(6, "TVSdkList", "setSDKListData: Empty data found for SDKs");
            return null;
        }
        for (int i14 = 0; i14 < jSONArrayM55146b.length(); i14++) {
            try {
                JSONObject jSONObject = jSONArrayM55146b.getJSONObject(i14);
                if (this.f354606j.isEmpty()) {
                    this.f354605i.add(jSONObject);
                } else {
                    m269957d(this.f354605i, jSONObject);
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "TVSdkList", "error while constructing SDK List json object lists,err : " + e14.toString());
            }
        }
        Collections.sort(this.f354605i, new a(this));
        return this.f354605i;
    }

    /* renamed from: d */
    public final void m269957d(@NonNull List<JSONObject> list, @NonNull JSONObject jSONObject) {
        String strTrim = jSONObject.getString("Name").toLowerCase(Locale.ENGLISH).trim();
        if (this.f354606j.contains("A_F") && f354596l.matcher(strTrim).matches()) {
            list.add(jSONObject);
        }
        if (this.f354606j.contains("G_L") && f354597m.matcher(strTrim).matches()) {
            list.add(jSONObject);
        }
        if (this.f354606j.contains("M_R") && f354598n.matcher(strTrim).matches()) {
            list.add(jSONObject);
        }
        if (this.f354606j.contains("S_Z") && f354599o.matcher(strTrim).matches()) {
            list.add(jSONObject);
        }
    }

    /* renamed from: e */
    public final void m269958e(JSONObject jSONObject, c cVar, View view, boolean z14) {
        if (!z14) {
            cVar.f354608d.setTextColor(Color.parseColor(this.f354602f.f365966k.f65389B.f65334b));
            cVar.f354609e.setBackgroundColor(Color.parseColor(this.f354602f.f365966k.f65389B.f65333a));
            return;
        }
        ViewOnKeyListenerC5154t viewOnKeyListenerC5154t = (ViewOnKeyListenerC5154t) this.f354600d;
        viewOnKeyListenerC5154t.f28067E = false;
        viewOnKeyListenerC5154t.m24238n(jSONObject);
        cVar.f354608d.setTextColor(Color.parseColor(this.f354602f.f365966k.f65389B.f65336d));
        cVar.f354609e.setBackgroundColor(Color.parseColor(this.f354602f.f365966k.f65389B.f65335c));
        if (cVar.getAdapterPosition() == -1 || cVar.getAdapterPosition() == this.f354604h) {
            return;
        }
        this.f354604h = cVar.getAdapterPosition();
    }

    /* renamed from: f */
    public void m269959f(@NonNull final c cVar) {
        JSONException e14;
        JSONObject jSONObject;
        int adapterPosition = cVar.getAdapterPosition();
        OTLogger.m55341a(2, "TVSdkList", "filtered sdks count " + this.f354605i.size());
        final JSONObject jSONObject2 = new JSONObject();
        if (this.f354605i != null) {
            try {
                cVar.setIsRecyclable(false);
                jSONObject = this.f354605i.get(adapterPosition);
                try {
                    new C19638j().m55611l(cVar.f354609e.getContext(), cVar.f354608d, jSONObject.getString("Name"));
                } catch (JSONException e15) {
                    e14 = e15;
                    OTLogger.m55341a(6, "OneTrust", "exception thrown when rendering SDKs, err : " + e14.getMessage());
                    jSONObject2 = jSONObject;
                    cVar.f354608d.setTextColor(Color.parseColor(this.f354602f.f365966k.f65389B.f65334b));
                    cVar.f354609e.setBackgroundColor(Color.parseColor(this.f354602f.f365966k.f65389B.f65333a));
                    cVar.itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: yq3.o
                        @Override // android.view.View.OnFocusChangeListener
                        public final void onFocusChange(View view, boolean z14) {
                            this.f354591d.m269958e(jSONObject2, cVar, view, z14);
                        }
                    });
                    cVar.itemView.setOnKeyListener(new View.OnKeyListener() { // from class: yq3.p
                        @Override // android.view.View.OnKeyListener
                        public final boolean onKey(View view, int i14, KeyEvent keyEvent) {
                            return this.f354594d.m269960g(cVar, view, i14, keyEvent);
                        }
                    });
                }
            } catch (JSONException e16) {
                e14 = e16;
                jSONObject = jSONObject2;
            }
            jSONObject2 = jSONObject;
        }
        cVar.f354608d.setTextColor(Color.parseColor(this.f354602f.f365966k.f65389B.f65334b));
        cVar.f354609e.setBackgroundColor(Color.parseColor(this.f354602f.f365966k.f65389B.f65333a));
        cVar.itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: yq3.o
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z14) {
                this.f354591d.m269958e(jSONObject2, cVar, view, z14);
            }
        });
        cVar.itemView.setOnKeyListener(new View.OnKeyListener() { // from class: yq3.p
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i14, KeyEvent keyEvent) {
                return this.f354594d.m269960g(cVar, view, i14, keyEvent);
            }
        });
    }

    /* renamed from: g */
    public final boolean m269960g(c cVar, View view, int i14, KeyEvent keyEvent) {
        Button button;
        if (C19636h.m55580a(i14, keyEvent) == 22) {
            this.f354604h = cVar.getAdapterPosition();
            ViewOnKeyListenerC5154t viewOnKeyListenerC5154t = (ViewOnKeyListenerC5154t) this.f354600d;
            viewOnKeyListenerC5154t.f28067E = true;
            viewOnKeyListenerC5154t.f28083r.m24225a();
            viewOnKeyListenerC5154t.f28086u.clearFocus();
            viewOnKeyListenerC5154t.f28085t.clearFocus();
            viewOnKeyListenerC5154t.f28084s.clearFocus();
            cVar.f354608d.setTextColor(Color.parseColor(this.f354602f.f365966k.f65389B.f65338f));
            cVar.f354609e.setBackgroundColor(Color.parseColor(this.f354602f.f365966k.f65389B.f65337e));
            return true;
        }
        if (cVar.getAdapterPosition() != 0 || C19636h.m55580a(i14, keyEvent) != 25) {
            return false;
        }
        ViewOnKeyListenerC5154t viewOnKeyListenerC5154t2 = (ViewOnKeyListenerC5154t) this.f354600d;
        if (viewOnKeyListenerC5154t2.f28064B.equals("A_F")) {
            button = viewOnKeyListenerC5154t2.f28087v;
        } else if (viewOnKeyListenerC5154t2.f28064B.equals("G_L")) {
            button = viewOnKeyListenerC5154t2.f28088w;
        } else {
            if (!viewOnKeyListenerC5154t2.f28064B.equals("M_R")) {
                if (viewOnKeyListenerC5154t2.f28064B.equals("S_Z")) {
                    button = viewOnKeyListenerC5154t2.f28090y;
                }
                return true;
            }
            button = viewOnKeyListenerC5154t2.f28089x;
        }
        button.requestFocus();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.f354605i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) {
        m269959f((c) abstractC4667e0);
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
        if (cVar.getAdapterPosition() == this.f354604h) {
            cVar.itemView.requestFocus();
        }
    }
}
