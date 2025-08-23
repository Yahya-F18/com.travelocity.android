package com.onetrust.otpublishers.headless.p157UI.adapter;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19552e0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.p157UI.DataModels.C19622e;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19640a0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19642b0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19666x;
import com.onetrust.otpublishers.headless.p157UI.fragment.C19776n1;
import java.util.ArrayList;
import java.util.Objects;
import org.json.JSONException;

/* renamed from: com.onetrust.otpublishers.headless.UI.adapter.f0 */
/* loaded from: classes11.dex */
public class C19681f0 extends RecyclerView.AbstractC4670h<a> implements InterfaceC19669a {

    /* renamed from: d */
    public String f65508d;

    /* renamed from: e */
    public Context f65509e;

    /* renamed from: f */
    public String f65510f;

    /* renamed from: g */
    public String f65511g;

    /* renamed from: h */
    public ArrayList<C19622e> f65512h;

    /* renamed from: i */
    public final InterfaceC19669a f65513i;

    /* renamed from: j */
    public C19552e0 f65514j;

    /* renamed from: k */
    public C19642b0 f65515k;

    /* renamed from: l */
    public C19640a0 f65516l;

    /* renamed from: m */
    public boolean f65517m;

    /* renamed from: n */
    public OTConfiguration f65518n;

    /* renamed from: o */
    public C19666x f65519o;

    /* renamed from: com.onetrust.otpublishers.headless.UI.adapter.f0$a */
    public static class a extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public TextView f65520d;

        /* renamed from: e */
        public TextView f65521e;

        /* renamed from: f */
        public LinearLayout f65522f;

        public a(View view) {
            super(view);
            this.f65521e = (TextView) view.findViewById(C19617R.id.item_title);
            this.f65520d = (TextView) view.findViewById(C19617R.id.item_status);
            this.f65522f = (LinearLayout) view.findViewById(C19617R.id.main_layout);
        }
    }

    public C19681f0(@NonNull Context context, @NonNull ArrayList<C19622e> arrayList, @NonNull String str, @NonNull String str2, C19666x c19666x, @NonNull String str3, @NonNull InterfaceC19669a interfaceC19669a, @NonNull C19552e0 c19552e0, boolean z14, OTConfiguration oTConfiguration) {
        this.f65509e = context;
        this.f65512h = arrayList;
        this.f65511g = str;
        this.f65510f = str2;
        this.f65508d = str3;
        this.f65519o = c19666x;
        this.f65513i = interfaceC19669a;
        this.f65514j = c19552e0;
        this.f65517m = z14;
        try {
            this.f65515k = new C19642b0(context);
            this.f65516l = this.f65515k.m55623c(this.f65514j, C19638j.m55593b(this.f65509e, oTConfiguration));
        } catch (JSONException e14) {
            OTLogger.m55346f("OneTrust", "error in parsing ucp data " + e14.getMessage());
        }
        this.f65518n = oTConfiguration;
    }

    /* renamed from: b */
    public void m55698b(final a aVar) {
        C19622e c19622e = this.f65512h.get(aVar.getAdapterPosition());
        String str = this.f65519o.f65419t.f65262c;
        String str2 = this.f65508d;
        if (C19598b.m55455u(str)) {
            str = str2;
        }
        TextView textView = aVar.f65521e;
        String str3 = c19622e.f65154d;
        if (str3 != null) {
            textView.setText(str3);
        }
        if (str != null) {
            textView.setTextColor(Color.parseColor(str));
        }
        TextView textView2 = aVar.f65521e;
        C19643c c19643c = this.f65519o.f65411l;
        if (!C19598b.m55455u(c19643c.f65260a.f65321b)) {
            textView2.setTextSize(Float.parseFloat(c19643c.f65260a.f65321b));
        }
        TextView textView3 = aVar.f65520d;
        String str4 = this.f65516l.f65246b;
        if (str4 != null) {
            textView3.setText(str4);
        }
        if (str != null) {
            textView3.setTextColor(Color.parseColor(str));
        }
        TextView textView4 = aVar.f65520d;
        C19643c c19643c2 = this.f65519o.f65411l;
        if (!C19598b.m55455u(c19643c2.f65260a.f65321b)) {
            textView4.setTextSize(Float.parseFloat(c19643c2.f65260a.f65321b));
        }
        String str5 = this.f65519o.f65406g;
        String str6 = this.f65508d;
        if (C19598b.m55455u(str5)) {
            str5 = str6;
        }
        if (str5 != null) {
            C19636h.m55582e(aVar.f65520d, str5);
        }
        OTConfiguration oTConfiguration = this.f65518n;
        final C19776n1 c19776n1 = new C19776n1();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_CONSENT_PREF_FRAGMENT_TAG);
        c19776n1.setArguments(bundle);
        c19776n1.f66072z = oTConfiguration;
        aVar.f65522f.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f65502d.m55699c(c19776n1, aVar, view);
            }
        });
    }

    /* renamed from: c */
    public final void m55699c(C19776n1 c19776n1, a aVar, View view) {
        if (c19776n1.isAdded()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("TOPIC_PREF_ARRAY", this.f65512h);
        bundle.putString("ITEM_LABEL", this.f65511g);
        bundle.putString("ITEM_DESC", this.f65510f);
        bundle.putInt("ITEM_POSITION", aVar.getAdapterPosition());
        bundle.putString("DESC_TEXT_COLOR", this.f65508d);
        bundle.putString("TITLE_TEXT_COLOR", this.f65508d);
        bundle.putBoolean("PURPOSE_TOGGLE_STATE", this.f65517m);
        c19776n1.setArguments(bundle);
        c19776n1.f66067u = this.f65514j;
        c19776n1.f66060n = this.f65513i;
        FragmentActivity fragmentActivity = (FragmentActivity) this.f65509e;
        Objects.requireNonNull(fragmentActivity);
        c19776n1.show(fragmentActivity.getSupportFragmentManager(), OTFragmentTags.OT_CONSENT_PREF_FRAGMENT_TAG);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.f65512h.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) {
        m55698b((a) abstractC4667e0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(ViewGroup viewGroup, int i14) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_uc_purposes_item_list, viewGroup, false));
    }

    @Override // com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a
    /* renamed from: a */
    public void mo55683a(int i14) {
        InterfaceC19669a interfaceC19669a = this.f65513i;
        if (interfaceC19669a != null) {
            interfaceC19669a.mo55683a(i14);
        }
    }
}
