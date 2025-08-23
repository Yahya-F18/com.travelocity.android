package com.onetrust.otpublishers.headless.p157UI.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19552e0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.p157UI.DataModels.C19619b;
import com.onetrust.otpublishers.headless.p157UI.DataModels.C19620c;
import com.onetrust.otpublishers.headless.p157UI.DataModels.C19621d;
import com.onetrust.otpublishers.headless.p157UI.DataModels.C19622e;
import com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19640a0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19666x;
import java.util.ArrayList;
import p005a3.C0149a;

/* renamed from: com.onetrust.otpublishers.headless.UI.adapter.x */
/* loaded from: classes11.dex */
public class C19712x extends RecyclerView.AbstractC4670h<a> implements InterfaceC19669a {

    /* renamed from: d */
    public final InterfaceC19669a f65722d;

    /* renamed from: e */
    public String f65723e;

    /* renamed from: f */
    public String f65724f;

    /* renamed from: g */
    public Context f65725g;

    /* renamed from: h */
    public String f65726h;

    /* renamed from: i */
    public ArrayList<C19620c> f65727i;

    /* renamed from: j */
    public C19640a0 f65728j;

    /* renamed from: k */
    public C19552e0 f65729k;

    /* renamed from: l */
    public OTConfiguration f65730l = null;

    /* renamed from: m */
    public C19666x f65731m;

    /* renamed from: com.onetrust.otpublishers.headless.UI.adapter.x$a */
    public static class a extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public TextView f65732d;

        /* renamed from: e */
        public TextView f65733e;

        /* renamed from: f */
        public SwitchCompat f65734f;

        /* renamed from: g */
        public RecyclerView f65735g;

        /* renamed from: h */
        public RecyclerView f65736h;

        /* renamed from: i */
        public View f65737i;

        public a(View view) {
            super(view);
            this.f65733e = (TextView) view.findViewById(C19617R.id.purpose_name);
            this.f65732d = (TextView) view.findViewById(C19617R.id.purpose_description);
            this.f65736h = (RecyclerView) view.findViewById(C19617R.id.consent_preferences_list_child);
            this.f65735g = (RecyclerView) view.findViewById(C19617R.id.consent_preferences_list_topic);
            this.f65734f = (SwitchCompat) view.findViewById(C19617R.id.purpose_toggle);
            this.f65737i = view.findViewById(C19617R.id.purpose_divider);
        }
    }

    public C19712x(@NonNull Context context, @NonNull C19640a0 c19640a0, C19666x c19666x, @NonNull String str, @NonNull InterfaceC19669a interfaceC19669a, @NonNull C19552e0 c19552e0, @NonNull OTConfiguration oTConfiguration) {
        this.f65725g = context;
        this.f65728j = c19640a0;
        this.f65731m = c19666x;
        this.f65727i = c19640a0.m55619a();
        this.f65726h = str;
        this.f65722d = interfaceC19669a;
        this.f65729k = c19552e0;
    }

    /* renamed from: b */
    public final void m55780b(@NonNull TextView textView, @NonNull C19643c c19643c, @NonNull String str) {
        String str2 = c19643c.f65262c;
        if (C19598b.m55455u(str2)) {
            str2 = this.f65726h;
        }
        textView.setTextColor(Color.parseColor(str2));
        textView.setText(str);
        if (C19598b.m55455u(c19643c.f65260a.f65321b)) {
            return;
        }
        textView.setTextSize(Float.parseFloat(c19643c.f65260a.f65321b));
    }

    /* renamed from: c */
    public final void m55781c(@NonNull SwitchCompat switchCompat) {
        Drawable thumbDrawable;
        int color;
        switchCompat.getTrackDrawable().setTint(C0149a.getColor(this.f65725g, C19617R.color.light_greyOT));
        if (C19598b.m55455u(this.f65731m.f65403d)) {
            thumbDrawable = switchCompat.getThumbDrawable();
            color = C0149a.getColor(this.f65725g, C19617R.color.contentTextColorOT);
        } else {
            thumbDrawable = switchCompat.getThumbDrawable();
            color = Color.parseColor(this.f65731m.f65403d);
        }
        thumbDrawable.setTint(color);
    }

    /* renamed from: d */
    public final void m55782d(C19620c c19620c, a aVar, int i14, View view) {
        this.f65729k.m55170h(c19620c.f65131a, aVar.f65734f.isChecked());
        if (aVar.f65734f.isChecked()) {
            m55785g(aVar.f65734f);
            this.f65727i.get(i14).f65141k = "ACTIVE";
            m55784f(aVar, c19620c, true);
            return;
        }
        m55781c(aVar.f65734f);
        this.f65727i.get(i14).f65141k = "OPT_OUT";
        m55784f(aVar, c19620c, false);
        ArrayList<C19622e> arrayList = c19620c.f65139i;
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            ArrayList<C19621d> arrayList2 = arrayList.get(i15).f65155e;
            for (int i16 = 0; i16 < arrayList2.size(); i16++) {
                arrayList2.get(i16).f65149h = "OPT_OUT";
            }
        }
        ArrayList<C19619b> arrayList3 = c19620c.f65140j;
        for (int i17 = 0; i17 < arrayList3.size(); i17++) {
            ArrayList<C19621d> arrayList4 = arrayList3.get(i17).f65130i;
            for (int i18 = 0; i18 < arrayList4.size(); i18++) {
                arrayList4.get(i18).f65149h = "OPT_OUT";
            }
        }
    }

    /* renamed from: e */
    public void m55783e(final a aVar) throws Resources.NotFoundException {
        final int adapterPosition = aVar.getAdapterPosition();
        final C19620c c19620c = this.f65727i.get(adapterPosition);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(aVar.f65736h.getContext(), 1, false);
        linearLayoutManager.setInitialPrefetchItemCount(c19620c.f65140j.size());
        aVar.f65736h.setLayoutManager(linearLayoutManager);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(aVar.f65735g.getContext(), 1, false);
        linearLayoutManager2.setInitialPrefetchItemCount(c19620c.f65139i.size());
        aVar.f65735g.setLayoutManager(linearLayoutManager2);
        if (!C19598b.m55455u(c19620c.f65132b)) {
            this.f65723e = c19620c.f65132b;
        }
        if (!C19598b.m55455u(c19620c.f65133c)) {
            this.f65724f = c19620c.f65133c;
        }
        OTLogger.m55341a(3, "OTConsentPreferencesAdapter", "error in setting subgroup consent parent " + c19620c.f65139i.size());
        aVar.f65736h.setRecycledViewPool(null);
        aVar.f65735g.setRecycledViewPool(null);
        boolean z14 = this.f65729k.m55182u(c19620c.f65131a) == 1;
        aVar.f65734f.setChecked(z14);
        String str = this.f65731m.f65401b;
        if (!C19598b.m55455u(str)) {
            aVar.f65737i.setBackgroundColor(Color.parseColor(str));
        }
        if (z14) {
            m55785g(aVar.f65734f);
        } else {
            m55781c(aVar.f65734f);
        }
        m55780b(aVar.f65733e, this.f65731m.f65419t, this.f65723e);
        m55780b(aVar.f65732d, this.f65731m.f65419t, this.f65724f);
        TextView textView = aVar.f65732d;
        C19643c c19643c = this.f65731m.f65411l;
        if (!C19598b.m55455u(c19643c.f65260a.f65321b)) {
            textView.setTextSize(Float.parseFloat(c19643c.f65260a.f65321b));
        }
        aVar.f65734f.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f65718d.m55782d(c19620c, aVar, adapterPosition, view);
            }
        });
        m55784f(aVar, c19620c, aVar.f65734f.isChecked());
    }

    /* renamed from: f */
    public final void m55784f(a aVar, C19620c c19620c, boolean z14) {
        C19681f0 c19681f0 = new C19681f0(this.f65725g, c19620c.f65139i, this.f65723e, this.f65724f, this.f65731m, this.f65726h, this.f65722d, this.f65729k, z14, this.f65730l);
        C19714z c19714z = new C19714z(this.f65725g, c19620c.f65140j, this.f65723e, this.f65724f, this.f65731m, this.f65726h, this.f65722d, this.f65729k, z14, this.f65730l);
        aVar.f65735g.setAdapter(c19681f0);
        aVar.f65736h.setAdapter(c19714z);
    }

    /* renamed from: g */
    public final void m55785g(@NonNull SwitchCompat switchCompat) {
        Drawable thumbDrawable;
        int color;
        switchCompat.getTrackDrawable().setTint(C0149a.getColor(this.f65725g, C19617R.color.light_greyOT));
        if (C19598b.m55455u(this.f65731m.f65402c)) {
            thumbDrawable = switchCompat.getThumbDrawable();
            color = C0149a.getColor(this.f65725g, C19617R.color.colorPrimaryOT);
        } else {
            thumbDrawable = switchCompat.getThumbDrawable();
            color = Color.parseColor(this.f65731m.f65402c);
        }
        thumbDrawable.setTint(color);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.f65727i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public long getItemId(int i14) {
        return i14;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) throws Resources.NotFoundException {
        m55783e((a) abstractC4667e0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(ViewGroup viewGroup, int i14) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_uc_purposes_list, viewGroup, false));
    }

    @Override // com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a
    /* renamed from: a */
    public void mo55683a(int i14) {
        InterfaceC19669a interfaceC19669a = this.f65722d;
        if (interfaceC19669a != null) {
            interfaceC19669a.mo55683a(i14);
        }
    }
}
