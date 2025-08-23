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
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19668z;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19744f1;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19830f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.UI.adapter.v */
/* loaded from: classes11.dex */
public class C19710v extends RecyclerView.AbstractC4670h<b> {

    /* renamed from: d */
    public final OTConfiguration f65710d;

    /* renamed from: e */
    public JSONArray f65711e;

    /* renamed from: f */
    public List<String> f65712f;

    /* renamed from: g */
    public C19668z f65713g;

    /* renamed from: h */
    public a f65714h;

    /* renamed from: com.onetrust.otpublishers.headless.UI.adapter.v$a */
    public interface a {
    }

    /* renamed from: com.onetrust.otpublishers.headless.UI.adapter.v$b */
    public static class b extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public TextView f65715d;

        /* renamed from: e */
        public CheckBox f65716e;

        /* renamed from: f */
        public View f65717f;

        public b(View view) {
            super(view);
            this.f65715d = (TextView) view.findViewById(C19617R.id.category_name);
            this.f65716e = (CheckBox) view.findViewById(C19617R.id.category_select);
            this.f65717f = view.findViewById(C19617R.id.sdk_name_divider);
        }
    }

    public C19710v(@NonNull JSONArray jSONArray, @NonNull List<String> list, OTConfiguration oTConfiguration, C19830f c19830f, a aVar) {
        this.f65711e = jSONArray;
        this.f65713g = c19830f.m56071a();
        this.f65710d = oTConfiguration;
        this.f65714h = aVar;
        m55778e(list);
    }

    /* renamed from: b */
    public final void m55775b(@NonNull TextView textView, @NonNull C19643c c19643c) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        C19655m c19655m = c19643c.f65260a;
        OTConfiguration oTConfiguration = this.f65710d;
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

    /* renamed from: c */
    public void m55776c(final b bVar) throws JSONException {
        boolean z14 = false;
        bVar.setIsRecyclable(false);
        try {
            JSONObject jSONObject = this.f65711e.getJSONObject(bVar.getAdapterPosition());
            String string = jSONObject.getString("GroupName");
            bVar.f65715d.setText(string);
            if (this.f65713g == null) {
                return;
            }
            bVar.f65715d.setLabelFor(C19617R.id.category_select);
            C19668z c19668z = this.f65713g;
            final String str = c19668z.f65436j;
            final String str2 = c19668z.f65438l.f65262c;
            final String string2 = jSONObject.getString("CustomGroupId");
            int i14 = 0;
            while (true) {
                if (i14 >= this.f65712f.size()) {
                    break;
                }
                if (this.f65712f.get(i14).trim().equals(string2)) {
                    z14 = true;
                    break;
                }
                i14++;
            }
            OTLogger.m55341a(3, "OTPurposeListAdapter", "CategoryName : " + string + ", purpose status : " + z14);
            bVar.f65716e.setChecked(z14);
            m55775b(bVar.f65715d, this.f65713g.f65438l);
            C19827c.m56033d(bVar.f65716e, Color.parseColor(str), Color.parseColor(str2));
            String str3 = this.f65713g.f65428b;
            C19827c.m56032c(bVar.f65717f, str3);
            if (bVar.getAdapterPosition() == 0) {
                OTLogger.m55341a(3, "OT_Automation", "setLineBreakColor SDK Filter List: " + str3);
            }
            bVar.f65716e.setContentDescription("Filter");
            bVar.f65716e.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f65705d.m55777d(bVar, str, str2, string2, view);
                }
            });
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "error while parsing " + e14.getMessage());
        }
    }

    /* renamed from: d */
    public final void m55777d(b bVar, String str, String str2, String str3, View view) {
        String str4;
        boolean zIsChecked = bVar.f65716e.isChecked();
        C19827c.m56033d(bVar.f65716e, Color.parseColor(str), Color.parseColor(str2));
        if (!zIsChecked) {
            boolean zRemove = this.f65712f.remove(str3);
            a aVar = this.f65714h;
            List<String> list = this.f65712f;
            ViewOnClickListenerC19744f1 viewOnClickListenerC19744f1 = (ViewOnClickListenerC19744f1) aVar;
            viewOnClickListenerC19744f1.getClass();
            viewOnClickListenerC19744f1.f65844o = Collections.unmodifiableList(list);
            str4 = "onClick remove:" + str3 + ", status : " + zRemove;
        } else {
            if (this.f65712f.contains(str3)) {
                return;
            }
            this.f65712f.add(str3);
            a aVar2 = this.f65714h;
            List<String> list2 = this.f65712f;
            ViewOnClickListenerC19744f1 viewOnClickListenerC19744f12 = (ViewOnClickListenerC19744f1) aVar2;
            viewOnClickListenerC19744f12.getClass();
            viewOnClickListenerC19744f12.f65844o = Collections.unmodifiableList(list2);
            str4 = "onClick add:" + str3;
        }
        OTLogger.m55341a(4, "OTPurposeListAdapter", str4);
    }

    /* renamed from: e */
    public final void m55778e(@NonNull List<String> list) {
        this.f65712f = new ArrayList(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.f65711e.length();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) throws JSONException {
        m55776c((b) abstractC4667e0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(ViewGroup viewGroup, int i14) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_sdk_list_filter_item, viewGroup, false));
    }
}
