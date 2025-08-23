package ar3;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.widget.C3772c;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Event.C19541a;
import com.onetrust.otpublishers.headless.Internal.Event.C19542b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Network.InterfaceC19578a;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p330j.C35847d;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;
import yq3.C85952a0;
import zq3.C88411c;
import zq3.C88413e;

/* renamed from: ar3.z */
/* loaded from: classes11.dex */
public class ViewOnKeyListenerC5160z extends Fragment implements C85952a0.c, View.OnKeyListener, View.OnFocusChangeListener {

    /* renamed from: A */
    public C85952a0 f28098A;

    /* renamed from: B */
    public C19541a f28099B;

    /* renamed from: E */
    public ScrollView f28102E;

    /* renamed from: F */
    public String f28103F;

    /* renamed from: G */
    public C88413e f28104G;

    /* renamed from: d */
    public TextView f28106d;

    /* renamed from: e */
    public TextView f28107e;

    /* renamed from: f */
    public TextView f28108f;

    /* renamed from: g */
    public TextView f28109g;

    /* renamed from: h */
    public TextView f28110h;

    /* renamed from: i */
    public TextView f28111i;

    /* renamed from: j */
    public TextView f28112j;

    /* renamed from: k */
    public TextView f28113k;

    /* renamed from: l */
    public RelativeLayout f28114l;

    /* renamed from: m */
    public CardView f28115m;

    /* renamed from: n */
    public CardView f28116n;

    /* renamed from: o */
    public LinearLayout f28117o;

    /* renamed from: p */
    public LinearLayout f28118p;

    /* renamed from: q */
    public View f28119q;

    /* renamed from: r */
    public RecyclerView f28120r;

    /* renamed from: s */
    public Context f28121s;

    /* renamed from: t */
    public OTPublishersHeadlessSDK f28122t;

    /* renamed from: u */
    public JSONObject f28123u;

    /* renamed from: v */
    public a f28124v;

    /* renamed from: w */
    public C88411c f28125w;

    /* renamed from: x */
    public CheckBox f28126x;

    /* renamed from: y */
    public CheckBox f28127y;

    /* renamed from: z */
    public JSONObject f28128z;

    /* renamed from: C */
    public boolean f28100C = true;

    /* renamed from: D */
    public boolean f28101D = true;

    /* renamed from: H */
    public int f28105H = -1;

    /* renamed from: ar3.z$a */
    public interface a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m24244a() {
        C85952a0 c85952a0 = this.f28098A;
        if (c85952a0 != null) {
            c85952a0.notifyDataSetChanged();
            this.f28105H = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m24248h(CompoundButton compoundButton, boolean z14) {
        String strTrim = this.f28123u.optString("id").trim();
        this.f28122t.updateVendorConsent(strTrim, z14);
        if (this.f28100C) {
            m24256q(z14, strTrim, 15);
        }
        ((ViewOnKeyListenerC5139e0) this.f28124v).getClass();
    }

    /* renamed from: n */
    public static void m24249n(JSONArray jSONArray, @NonNull String str, @NonNull JSONObject jSONObject, boolean z14, boolean z15, JSONObject jSONObject2, String str2) throws JSONException {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    jSONObject.put(str, 1);
                    int i14 = 0;
                    while (i14 < jSONArray.length()) {
                        JSONObject jSONObject3 = jSONObject;
                        boolean z16 = z14;
                        boolean z17 = z15;
                        JSONObject jSONObject4 = jSONObject2;
                        String str3 = str2;
                        m24251p(jSONObject3, z17, jSONArray.optJSONObject(i14), z16, jSONObject4, str3);
                        i14++;
                        jSONObject = jSONObject3;
                        z15 = z17;
                        z14 = z16;
                        jSONObject2 = jSONObject4;
                        str2 = str3;
                    }
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OneTrust", "exception thrown while constructing vendor purpose data, err: " + e14);
            }
        }
    }

    /* renamed from: o */
    public static void m24250o(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull C88413e c88413e) throws JSONException {
        String string = jSONObject.getString("stdRetention");
        if (C19598b.m55455u(string) || Integer.parseInt(string) < 0) {
            return;
        }
        jSONObject2.put(c88413e.f365983A + " (" + string + " " + c88413e.f365984B + ")", 5);
    }

    /* renamed from: p */
    public static void m24251p(@NonNull JSONObject jSONObject, boolean z14, JSONObject jSONObject2, boolean z15, JSONObject jSONObject3, String str) throws JSONException {
        if (C19596a.m55428d(jSONObject2)) {
            return;
        }
        String string = z14 ? jSONObject2.toString() : jSONObject2.optString("name");
        if (jSONObject3 != null && jSONObject2.has("id")) {
            String string2 = jSONObject2.getString("id");
            if (jSONObject3.has(string2) && !C19598b.m55455u(str)) {
                String strOptString = jSONObject3.optString(string2);
                if (!C19598b.m55455u(strOptString) && Integer.parseInt(strOptString) >= 0) {
                    string = string + " (" + strOptString + " " + str + ")";
                }
            }
        }
        jSONObject.put(string, z14 ? z15 ? 4 : 3 : 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m24252s(CompoundButton compoundButton, boolean z14) {
        String strTrim = this.f28123u.optString("id").trim();
        this.f28122t.updateVendorLegitInterest(strTrim, z14);
        if (this.f28101D) {
            m24256q(z14, strTrim, 16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    @androidx.annotation.NonNull
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject m24253f(@androidx.annotation.NonNull zq3.C88413e r12, @androidx.annotation.NonNull org.json.JSONObject r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ar3.ViewOnKeyListenerC5160z.m24253f(zq3.e, org.json.JSONObject):org.json.JSONObject");
    }

    /* renamed from: g */
    public final void m24254g(@NonNull View view) {
        CardView cardView;
        this.f28106d = (TextView) view.findViewById(C19617R.id.vendor_name_tv);
        this.f28107e = (TextView) view.findViewById(C19617R.id.vendors_privacy_notice_tv);
        this.f28108f = (TextView) view.findViewById(C19617R.id.vendors_privacy_li_notice_tv);
        this.f28109g = (TextView) view.findViewById(C19617R.id.lifespan_label_tv);
        this.f28110h = (TextView) view.findViewById(C19617R.id.VD_lifespan_value);
        this.f28114l = (RelativeLayout) view.findViewById(C19617R.id.vd_linearLyt_tv);
        this.f28115m = (CardView) view.findViewById(C19617R.id.tv_vd_card_consent);
        this.f28116n = (CardView) view.findViewById(C19617R.id.tv_vd_card_li);
        this.f28117o = (LinearLayout) view.findViewById(C19617R.id.vd_consent_lyt);
        this.f28118p = (LinearLayout) view.findViewById(C19617R.id.vd_li_lyt);
        this.f28111i = (TextView) view.findViewById(C19617R.id.vd_consent_label_tv);
        this.f28112j = (TextView) view.findViewById(C19617R.id.vd_li_label_tv);
        this.f28113k = (TextView) view.findViewById(C19617R.id.lifespan_desc_tv);
        this.f28119q = view.findViewById(C19617R.id.tv_vd_cb_div);
        this.f28120r = (RecyclerView) view.findViewById(C19617R.id.vd_purpose_rv);
        this.f28126x = (CheckBox) view.findViewById(C19617R.id.tv_vd_consent_cb);
        this.f28127y = (CheckBox) view.findViewById(C19617R.id.tv_vd_li_cb);
        this.f28102E = (ScrollView) view.findViewById(C19617R.id.bg_main);
        this.f28126x.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ar3.x
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                this.f28096a.m24248h(compoundButton, z14);
            }
        });
        this.f28127y.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ar3.y
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                this.f28097a.m24252s(compoundButton, z14);
            }
        });
        this.f28115m.setOnKeyListener(this);
        this.f28116n.setOnKeyListener(this);
        this.f28115m.setOnFocusChangeListener(this);
        this.f28116n.setOnFocusChangeListener(this);
        this.f28107e.setOnKeyListener(this);
        this.f28108f.setOnKeyListener(this);
        this.f28107e.setOnFocusChangeListener(this);
        this.f28108f.setOnFocusChangeListener(this);
        this.f28113k.setOnFocusChangeListener(this);
        if (this.f28116n.getVisibility() == 8 && this.f28115m.getVisibility() == 0) {
            cardView = this.f28115m;
        } else if (this.f28116n.getVisibility() != 0) {
            return;
        } else {
            cardView = this.f28116n;
        }
        cardView.setNextFocusDownId(C19617R.id.lifespan_desc_tv);
    }

    /* renamed from: m */
    public final void m24255m(String str, String str2) {
        C3772c.m16594d(this.f28126x, new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}));
        this.f28111i.setTextColor(Color.parseColor(str));
        this.f28117o.setBackgroundColor(Color.parseColor(str2));
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f28121s = getContext();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.f28121s;
        int i14 = C19617R.layout.ot_vendor_details_tv_fragment;
        if (new C19598b().m55460E(context)) {
            layoutInflater = layoutInflater.cloneInContext(new C35847d(context, C19617R.style.Theme_AppCompat_Light_NoActionBar));
        }
        View viewInflate = layoutInflater.inflate(i14, viewGroup, false);
        this.f28128z = new JSONObject();
        this.f28104G = C88413e.m278164b();
        m24254g(viewInflate);
        this.f28104G.m278165c(this.f28123u, OTVendorListMode.IAB);
        this.f28125w = C88411c.m278137o();
        this.f28098A = new C85952a0(m24253f(this.f28104G, this.f28128z), this);
        this.f28120r.setLayoutManager(new LinearLayoutManager(this.f28121s));
        this.f28120r.setAdapter(this.f28098A);
        this.f28102E.setSmoothScrollingEnabled(true);
        this.f28106d.setText(this.f28104G.f365989c);
        if (C19598b.m55455u(this.f28104G.f365990d)) {
            this.f28107e.setVisibility(8);
        } else {
            this.f28107e.setText(this.f28104G.f365992f);
        }
        if (C19598b.m55455u(this.f28104G.f365991e)) {
            this.f28108f.setVisibility(8);
        } else {
            this.f28108f.setText(this.f28104G.f365993g);
            this.f28108f.setVisibility(0);
        }
        this.f28109g.setText(this.f28104G.f365994h);
        this.f28110h.setText(this.f28104G.f365995i);
        this.f28111i.setText(this.f28125w.m278142c(false));
        this.f28112j.setText(this.f28125w.f365964i);
        this.f28113k.setText(this.f28104G.f366002p);
        JSONObject jSONObject = this.f28123u;
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
            this.f28100C = false;
            this.f28101D = false;
            this.f28127y.setChecked(iOptInt == 1);
            this.f28126x.setChecked(this.f28123u.optInt(OTVendorUtils.CONSENT_TYPE) == 1);
            this.f28116n.setVisibility(this.f28125w.m278140a(this.f28123u.optInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE)));
            this.f28115m.setVisibility(this.f28123u.optInt(OTVendorUtils.CONSENT_TYPE) > -1 ? 0 : 8);
        }
        this.f28103F = new C19636h().m55590c(this.f28125w.m278148k());
        String strM278152r = this.f28125w.m278152r();
        this.f28106d.setTextColor(Color.parseColor(strM278152r));
        this.f28107e.setTextColor(Color.parseColor(strM278152r));
        this.f28108f.setTextColor(Color.parseColor(strM278152r));
        this.f28113k.setTextColor(Color.parseColor(strM278152r));
        this.f28109g.setTextColor(Color.parseColor(strM278152r));
        this.f28110h.setTextColor(Color.parseColor(strM278152r));
        this.f28114l.setBackgroundColor(Color.parseColor(this.f28125w.m278148k()));
        this.f28119q.setBackgroundColor(Color.parseColor(strM278152r));
        this.f28115m.setCardElevation(1.0f);
        this.f28116n.setCardElevation(1.0f);
        m24255m(strM278152r, this.f28103F);
        m24258t(strM278152r, this.f28103F);
        this.f28105H = 0;
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z14) {
        TextView textView;
        String strM278152r;
        TextView textView2;
        String strM278152r2;
        if (view.getId() == C19617R.id.tv_vd_card_consent) {
            if (z14) {
                C19648f c19648f = this.f28125w.f365966k.f65424y;
                m24255m(c19648f.f65307j, c19648f.f65306i);
                this.f28115m.setCardElevation(6.0f);
            } else {
                m24255m(this.f28125w.m278152r(), this.f28103F);
                this.f28115m.setCardElevation(1.0f);
            }
        }
        if (view.getId() == C19617R.id.tv_vd_card_li) {
            if (z14) {
                C19648f c19648f2 = this.f28125w.f365966k.f65424y;
                m24258t(c19648f2.f65307j, c19648f2.f65306i);
                this.f28116n.setCardElevation(6.0f);
            } else {
                m24258t(this.f28125w.m278152r(), this.f28103F);
                this.f28116n.setCardElevation(1.0f);
            }
        }
        if (view.getId() == C19617R.id.vendors_privacy_notice_tv) {
            if (z14) {
                this.f28107e.setBackgroundColor(Color.parseColor(this.f28125w.f365966k.f65424y.f65306i));
                textView2 = this.f28107e;
                strM278152r2 = this.f28125w.f365966k.f65424y.f65307j;
            } else {
                this.f28107e.setBackgroundColor(Color.parseColor(this.f28103F));
                textView2 = this.f28107e;
                strM278152r2 = this.f28125w.m278152r();
            }
            textView2.setTextColor(Color.parseColor(strM278152r2));
        }
        if (view.getId() == C19617R.id.vendors_privacy_li_notice_tv) {
            if (z14) {
                this.f28108f.setBackgroundColor(Color.parseColor(this.f28125w.f365966k.f65424y.f65306i));
                textView = this.f28108f;
                strM278152r = this.f28125w.f365966k.f65424y.f65307j;
            } else {
                this.f28108f.setBackgroundColor(Color.parseColor(this.f28103F));
                textView = this.f28108f;
                strM278152r = this.f28125w.m278152r();
            }
            textView.setTextColor(Color.parseColor(strM278152r));
        }
        if (view.getId() == C19617R.id.lifespan_desc_tv && z14 && this.f28105H <= 1) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: ar3.w
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28095d.m24244a();
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c7 A[RETURN] */
    @Override // android.view.View.OnKeyListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onKey(android.view.View r9, int r10, android.view.KeyEvent r11) {
        /*
            r8 = this;
            int r0 = r9.getId()
            int r1 = com.onetrust.otpublishers.headless.C19617R.id.tv_vd_card_consent
            r2 = 21
            r3 = 1
            if (r0 != r1) goto L1a
            int r0 = com.onetrust.otpublishers.headless.p157UI.Helper.C19636h.m55580a(r10, r11)
            if (r0 != r2) goto L1a
            r8.f28100C = r3
            android.widget.CheckBox r0 = r8.f28126x
        L15:
            boolean r1 = r0.isChecked()
            goto L2d
        L1a:
            int r0 = r9.getId()
            int r1 = com.onetrust.otpublishers.headless.C19617R.id.tv_vd_card_li
            if (r0 != r1) goto L31
            int r0 = com.onetrust.otpublishers.headless.p157UI.Helper.C19636h.m55580a(r10, r11)
            if (r0 != r2) goto L31
            r8.f28101D = r3
            android.widget.CheckBox r0 = r8.f28127y
            goto L15
        L2d:
            r1 = r1 ^ r3
            r0.setChecked(r1)
        L31:
            zq3.e r0 = r8.f28104G
            java.lang.String r0 = r0.f365990d
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r0)
            r1 = 8
            if (r0 != 0) goto L64
            int r0 = r9.getId()
            int r4 = com.onetrust.otpublishers.headless.C19617R.id.vendors_privacy_notice_tv
            if (r0 != r4) goto L69
            int r0 = com.onetrust.otpublishers.headless.p157UI.Helper.C19636h.m55580a(r10, r11)
            if (r0 != r2) goto L69
            com.onetrust.otpublishers.headless.UI.Helper.h r0 = new com.onetrust.otpublishers.headless.UI.Helper.h
            r0.<init>()
            androidx.fragment.app.FragmentActivity r4 = r8.getActivity()
            zq3.e r5 = r8.f28104G
            java.lang.String r6 = r5.f365990d
            java.lang.String r5 = r5.f365992f
            zq3.c r7 = r8.f28125w
            com.onetrust.otpublishers.headless.UI.UIProperty.x r7 = r7.f365966k
            com.onetrust.otpublishers.headless.UI.UIProperty.f r7 = r7.f65424y
            r0.m55591d(r4, r6, r5, r7)
            goto L69
        L64:
            android.widget.TextView r0 = r8.f28107e
            r0.setVisibility(r1)
        L69:
            zq3.e r0 = r8.f28104G
            java.lang.String r0 = r0.f365991e
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r0)
            r4 = 0
            if (r0 != 0) goto La0
            int r9 = r9.getId()
            int r0 = com.onetrust.otpublishers.headless.C19617R.id.vendors_privacy_li_notice_tv
            if (r9 != r0) goto La5
            int r9 = com.onetrust.otpublishers.headless.p157UI.Helper.C19636h.m55580a(r10, r11)
            if (r9 != r2) goto La5
            android.widget.TextView r9 = r8.f28108f
            r9.setVisibility(r4)
            com.onetrust.otpublishers.headless.UI.Helper.h r9 = new com.onetrust.otpublishers.headless.UI.Helper.h
            r9.<init>()
            androidx.fragment.app.FragmentActivity r0 = r8.getActivity()
            zq3.e r1 = r8.f28104G
            java.lang.String r2 = r1.f365991e
            java.lang.String r1 = r1.f365993g
            zq3.c r5 = r8.f28125w
            com.onetrust.otpublishers.headless.UI.UIProperty.x r5 = r5.f365966k
            com.onetrust.otpublishers.headless.UI.UIProperty.f r5 = r5.f65424y
            r9.m55591d(r0, r2, r1, r5)
            goto La5
        La0:
            android.widget.TextView r9 = r8.f28108f
            r9.setVisibility(r1)
        La5:
            r9 = 4
            if (r10 != r9) goto Lb7
            int r9 = r11.getAction()
            if (r9 != r3) goto Lb7
            ar3.z$a r9 = r8.f28124v
            ar3.e0 r9 = (ar3.ViewOnKeyListenerC5139e0) r9
            r0 = 23
            r9.m24155a(r0)
        Lb7:
            int r9 = com.onetrust.otpublishers.headless.p157UI.Helper.C19636h.m55580a(r10, r11)
            r10 = 24
            if (r9 != r10) goto Lc7
            ar3.z$a r8 = r8.f28124v
            ar3.e0 r8 = (ar3.ViewOnKeyListenerC5139e0) r8
            r8.m24155a(r10)
            return r3
        Lc7:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ar3.ViewOnKeyListenerC5160z.onKey(android.view.View, int, android.view.KeyEvent):boolean");
    }

    /* renamed from: q */
    public final void m24256q(boolean z14, @NonNull String str, int i14) {
        C19542b c19542b = new C19542b(i14);
        c19542b.f64777b = str;
        c19542b.f64778c = z14 ? 1 : 0;
        C19541a c19541a = this.f28099B;
        if (c19541a != null) {
            c19541a.m55080a(c19542b);
        } else {
            OTLogger.m55341a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    /* renamed from: r */
    public void m24257r() {
        ((ViewOnKeyListenerC5139e0) this.f28124v).m24155a(24);
    }

    /* renamed from: t */
    public final void m24258t(String str, String str2) {
        C3772c.m16594d(this.f28127y, new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}));
        this.f28112j.setTextColor(Color.parseColor(str));
        this.f28118p.setBackgroundColor(Color.parseColor(str2));
    }

    /* renamed from: u */
    public void m24259u() {
        View view;
        C88413e c88413e = this.f28104G;
        if (c88413e != null && !C19598b.m55455u(c88413e.f366003q)) {
            String str = this.f28104G.f366003q;
            OTLogger.m55341a(3, "TV Vendor", "IAB Vendor Disclosure API called ");
            ((InterfaceC19578a) new Retrofit.Builder().baseUrl("https://geolocation.1trust.app/").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(InterfaceC19578a.class)).m55356a(str).enqueue(new C5156v(this));
        }
        TextView textView = this.f28107e;
        if (textView == null || C19598b.m55455u(textView.getText().toString())) {
            TextView textView2 = this.f28108f;
            if (textView2 == null || C19598b.m55455u(textView2.getText().toString())) {
                CardView cardView = this.f28115m;
                if (cardView == null || cardView.getVisibility() != 0) {
                    CardView cardView2 = this.f28116n;
                    if (cardView2 == null || cardView2.getVisibility() != 0) {
                        return;
                    } else {
                        view = this.f28116n;
                    }
                } else {
                    view = this.f28115m;
                }
            } else {
                view = this.f28108f;
            }
        } else {
            view = this.f28107e;
        }
        view.requestFocus();
    }
}
