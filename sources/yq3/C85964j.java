package yq3;

import android.content.Context;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.offline.events.ConstantsKt;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19659q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import zq3.C88410b;
import zq3.C88411c;

/* renamed from: yq3.j */
/* loaded from: classes11.dex */
public class C85964j extends RecyclerView.AbstractC4670h<b> {

    /* renamed from: d */
    public final JSONObject f354561d;

    /* renamed from: e */
    public a f354562e;

    /* renamed from: f */
    public JSONArray f354563f;

    /* renamed from: g */
    public Context f354564g;

    /* renamed from: h */
    public OTPublishersHeadlessSDK f354565h;

    /* renamed from: k */
    public String f354568k = "OTPCSubGroupTVAdapter";

    /* renamed from: i */
    public C88410b f354566i = C88410b.m278130b();

    /* renamed from: j */
    public C88411c f354567j = C88411c.m278137o();

    /* renamed from: yq3.j$a */
    public interface a {
        /* renamed from: a */
        void mo24141a();

        /* renamed from: a */
        void mo24142a(JSONObject jSONObject, boolean z14, boolean z15);
    }

    /* renamed from: yq3.j$b */
    public static class b extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public TextView f354569d;

        /* renamed from: e */
        public TextView f354570e;

        /* renamed from: f */
        public TextView f354571f;

        /* renamed from: g */
        public TextView f354572g;

        /* renamed from: h */
        public ImageView f354573h;

        /* renamed from: i */
        public LinearLayout f354574i;

        public b(View view) {
            super(view);
            this.f354570e = (TextView) view.findViewById(C19617R.id.tv_grp_name);
            this.f354571f = (TextView) view.findViewById(C19617R.id.tv_sub_group_vendor_count);
            this.f354572g = (TextView) view.findViewById(C19617R.id.always_active_textview);
            this.f354569d = (TextView) view.findViewById(C19617R.id.group_status_text);
            this.f354573h = (ImageView) view.findViewById(C19617R.id.group_show_more);
            this.f354574i = (LinearLayout) view.findViewById(C19617R.id.tv_grp_layout);
        }
    }

    public C85964j(@NonNull JSONArray jSONArray, @NonNull Context context, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, a aVar, @NonNull JSONObject jSONObject) {
        this.f354564g = context;
        this.f354563f = jSONArray;
        this.f354565h = oTPublishersHeadlessSDK;
        this.f354562e = aVar;
        this.f354561d = jSONObject;
    }

    /* renamed from: e */
    public static void m269942e(@NonNull b bVar, @NonNull String str, @NonNull String str2) {
        bVar.f354574i.setBackgroundColor(Color.parseColor(str2));
        bVar.f354570e.setTextColor(Color.parseColor(str));
        bVar.f354571f.setTextColor(Color.parseColor(str));
        bVar.f354569d.setTextColor(Color.parseColor(str));
        bVar.f354572g.setTextColor(Color.parseColor(str));
        bVar.f354573h.getDrawable().setTint(Color.parseColor(str));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull final b bVar, int i14) throws JSONException {
        try {
            String strOptString = this.f354563f.getJSONObject(bVar.getAdapterPosition()).optString("Type");
            if (this.f354563f.getJSONObject(bVar.getAdapterPosition()).optString(ConstantsKt.STATUS).contains("always") || C19598b.m55436A(strOptString) || C19598b.m55457y(strOptString)) {
                bVar.f354572g.setVisibility(0);
                bVar.f354572g.setText(C88411c.m278137o().m278141b());
                bVar.f354569d.setVisibility(8);
            } else {
                bVar.f354572g.setVisibility(8);
                bVar.f354569d.setVisibility(0);
            }
            JSONObject jSONObject = this.f354563f.getJSONObject(bVar.getAdapterPosition());
            new C19638j().m55611l(this.f354564g, bVar.f354570e, jSONObject.optString(C19598b.m55455u(jSONObject.optString("GroupNameOTT")) ? "GroupName" : "GroupNameOTT"));
            bVar.f354573h.setVisibility(0);
            m269945f(bVar, jSONObject);
            bVar.f354569d.setText(this.f354565h.getPurposeConsentLocal(this.f354563f.getJSONObject(i14).optString("CustomGroupId", "")) == 1 ? this.f354566i.f365934b : this.f354566i.f365935c);
            final String strM55590c = new C19636h().m55590c(this.f354567j.m278148k());
            m269942e(bVar, this.f354567j.m278152r(), strM55590c);
            bVar.itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: yq3.h
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z14) {
                    this.f354556d.m269944d(bVar, strM55590c, view, z14);
                }
            });
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "Error while rendering subgroup " + e14.getMessage());
        }
        bVar.itemView.setOnKeyListener(new View.OnKeyListener() { // from class: yq3.i
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i15, KeyEvent keyEvent) {
                return this.f354559d.m269946g(bVar, view, i15, keyEvent);
            }
        });
    }

    /* renamed from: d */
    public final void m269944d(b bVar, String str, View view, boolean z14) {
        if (!z14) {
            m269942e(bVar, this.f354567j.m278152r(), str);
        } else {
            C19659q c19659q = this.f354567j.f365966k.f65389B;
            m269942e(bVar, c19659q.f65336d, c19659q.f65335c);
        }
    }

    /* renamed from: f */
    public final void m269945f(@NonNull b bVar, @NonNull JSONObject jSONObject) {
        try {
            C19638j c19638j = new C19638j();
            C88411c c88411c = this.f354567j;
            String strM55608g = c19638j.m55608g(c88411c.f365962g, this.f354561d, jSONObject, c88411c.f365961f, c88411c.f365960e);
            if (C19598b.m55455u(strM55608g)) {
                bVar.f354571f.setVisibility(8);
            } else {
                bVar.f354571f.setText(strM55608g);
                bVar.f354571f.setVisibility(0);
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, this.f354568k, "Error on displaying vendor count on TV pc details page. Error = " + e14.getMessage());
        }
    }

    /* renamed from: g */
    public final boolean m269946g(b bVar, View view, int i14, KeyEvent keyEvent) {
        if (C19636h.m55580a(i14, keyEvent) == 22 || C19636h.m55580a(i14, keyEvent) == 21) {
            try {
                this.f354562e.mo24142a(this.f354563f.getJSONObject(bVar.getAdapterPosition()), true, false);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OneTrust", "Error in navigating to subgroups : " + e14.getMessage());
            }
        }
        if (C19636h.m55580a(i14, keyEvent) == 24) {
            this.f354562e.mo24141a();
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        JSONArray jSONArray = this.f354563f;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i14) {
        return new b(LayoutInflater.from(this.f354564g).inflate(C19617R.layout.ot_pc_groupitem_tv, viewGroup, false));
    }
}
