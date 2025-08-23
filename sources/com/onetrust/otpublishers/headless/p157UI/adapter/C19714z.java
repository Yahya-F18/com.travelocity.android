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
import com.onetrust.otpublishers.headless.p157UI.DataModels.C19619b;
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

/* renamed from: com.onetrust.otpublishers.headless.UI.adapter.z */
/* loaded from: classes11.dex */
public class C19714z extends RecyclerView.AbstractC4670h<a> implements InterfaceC19669a {

    /* renamed from: d */
    public final InterfaceC19669a f65741d;

    /* renamed from: e */
    public String f65742e;

    /* renamed from: f */
    public Context f65743f;

    /* renamed from: g */
    public String f65744g;

    /* renamed from: h */
    public String f65745h;

    /* renamed from: i */
    public C19552e0 f65746i;

    /* renamed from: j */
    public ArrayList<C19619b> f65747j;

    /* renamed from: k */
    public C19642b0 f65748k;

    /* renamed from: l */
    public C19640a0 f65749l;

    /* renamed from: m */
    public boolean f65750m;

    /* renamed from: n */
    public OTConfiguration f65751n;

    /* renamed from: o */
    public C19666x f65752o;

    /* renamed from: com.onetrust.otpublishers.headless.UI.adapter.z$a */
    public static class a extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public TextView f65753d;

        /* renamed from: e */
        public TextView f65754e;

        /* renamed from: f */
        public LinearLayout f65755f;

        public a(View view) {
            super(view);
            this.f65754e = (TextView) view.findViewById(C19617R.id.item_title);
            this.f65753d = (TextView) view.findViewById(C19617R.id.item_status);
            this.f65755f = (LinearLayout) view.findViewById(C19617R.id.main_layout);
        }
    }

    public C19714z(@NonNull Context context, @NonNull ArrayList<C19619b> arrayList, @NonNull String str, @NonNull String str2, C19666x c19666x, @NonNull String str3, @NonNull InterfaceC19669a interfaceC19669a, @NonNull C19552e0 c19552e0, boolean z14, @NonNull OTConfiguration oTConfiguration) {
        this.f65743f = context;
        this.f65747j = arrayList;
        this.f65745h = str;
        this.f65744g = str2;
        this.f65742e = str3;
        this.f65752o = c19666x;
        this.f65741d = interfaceC19669a;
        this.f65746i = c19552e0;
        this.f65750m = z14;
        try {
            this.f65748k = new C19642b0(context);
            this.f65749l = this.f65748k.m55623c(this.f65746i, C19638j.m55593b(this.f65743f, oTConfiguration));
        } catch (JSONException e14) {
            OTLogger.m55346f("OneTrust", "error in parsing ucp data " + e14.getMessage());
        }
        this.f65751n = oTConfiguration;
    }

    /* renamed from: b */
    public void m55787b(final a aVar) {
        C19619b c19619b = this.f65747j.get(aVar.getAdapterPosition());
        String str = this.f65752o.f65419t.f65262c;
        String str2 = this.f65742e;
        if (C19598b.m55455u(str)) {
            str = str2;
        }
        TextView textView = aVar.f65754e;
        String str3 = c19619b.f65126e;
        if (str3 != null) {
            textView.setText(str3);
        }
        if (str != null) {
            textView.setTextColor(Color.parseColor(str));
        }
        TextView textView2 = aVar.f65754e;
        C19643c c19643c = this.f65752o.f65411l;
        if (!C19598b.m55455u(c19643c.f65260a.f65321b)) {
            textView2.setTextSize(Float.parseFloat(c19643c.f65260a.f65321b));
        }
        TextView textView3 = aVar.f65753d;
        String str4 = this.f65749l.f65246b;
        if (str4 != null) {
            textView3.setText(str4);
        }
        if (str != null) {
            textView3.setTextColor(Color.parseColor(str));
        }
        TextView textView4 = aVar.f65753d;
        C19643c c19643c2 = this.f65752o.f65411l;
        if (!C19598b.m55455u(c19643c2.f65260a.f65321b)) {
            textView4.setTextSize(Float.parseFloat(c19643c2.f65260a.f65321b));
        }
        String str5 = this.f65752o.f65406g;
        String str6 = this.f65742e;
        if (C19598b.m55455u(str5)) {
            str5 = str6;
        }
        if (str5 != null) {
            C19636h.m55582e(aVar.f65753d, str5);
        }
        OTConfiguration oTConfiguration = this.f65751n;
        final C19776n1 c19776n1 = new C19776n1();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_CONSENT_PREF_OPTION_FRAGMENT_TAG);
        c19776n1.setArguments(bundle);
        c19776n1.f66072z = oTConfiguration;
        aVar.f65755f.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f65738d.m55788c(c19776n1, aVar, view);
            }
        });
    }

    /* renamed from: c */
    public final void m55788c(C19776n1 c19776n1, a aVar, View view) {
        if (c19776n1.isAdded()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("CUSTOM_PREF_ARRAY", this.f65747j);
        bundle.putString("ITEM_LABEL", this.f65745h);
        bundle.putString("ITEM_DESC", this.f65744g);
        bundle.putInt("ITEM_POSITION", aVar.getAdapterPosition());
        bundle.putString("DESC_TEXT_COLOR", this.f65742e);
        bundle.putString("TITLE_TEXT_COLOR", null);
        bundle.putBoolean("PURPOSE_TOGGLE_STATE", this.f65750m);
        c19776n1.setArguments(bundle);
        c19776n1.f66067u = this.f65746i;
        c19776n1.f66060n = this.f65741d;
        FragmentActivity fragmentActivity = (FragmentActivity) this.f65743f;
        Objects.requireNonNull(fragmentActivity);
        c19776n1.show(fragmentActivity.getSupportFragmentManager(), OTFragmentTags.OT_CONSENT_PREF_OPTION_FRAGMENT_TAG);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.f65747j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) {
        m55787b((a) abstractC4667e0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(ViewGroup viewGroup, int i14) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_uc_purposes_item_list, viewGroup, false));
    }

    @Override // com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a
    /* renamed from: a */
    public void mo55683a(int i14) {
        InterfaceC19669a interfaceC19669a = this.f65741d;
        if (interfaceC19669a != null) {
            interfaceC19669a.mo55683a(i14);
        }
    }
}
