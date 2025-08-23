package com.onetrust.otpublishers.headless.p157UI.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19552e0;
import com.onetrust.otpublishers.headless.p157UI.DataModels.C19621d;
import com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19666x;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import java.util.List;
import java.util.Objects;

/* renamed from: com.onetrust.otpublishers.headless.UI.adapter.d0 */
/* loaded from: classes11.dex */
public class C19677d0 extends RecyclerView.AbstractC4670h<a> implements InterfaceC19669a {

    /* renamed from: d */
    public String f65488d;

    /* renamed from: e */
    public String f65489e;

    /* renamed from: f */
    public int f65490f = -1;

    /* renamed from: g */
    public RadioButton f65491g;

    /* renamed from: h */
    public List<C19621d> f65492h;

    /* renamed from: i */
    public C19552e0 f65493i;

    /* renamed from: j */
    public boolean f65494j;

    /* renamed from: k */
    public String f65495k;

    /* renamed from: l */
    public C19666x f65496l;

    /* renamed from: com.onetrust.otpublishers.headless.UI.adapter.d0$a */
    public static class a extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public CheckBox f65497d;

        /* renamed from: e */
        public RadioButton f65498e;

        public a(View view) {
            super(view);
            this.f65497d = (CheckBox) view.findViewById(C19617R.id.multi_selection);
            this.f65498e = (RadioButton) view.findViewById(C19617R.id.single_selection);
        }
    }

    public C19677d0(@NonNull List<C19621d> list, @NonNull String str, String str2, @NonNull C19552e0 c19552e0, boolean z14, String str3, C19666x c19666x) {
        this.f65492h = list;
        this.f65489e = str;
        this.f65488d = str2;
        this.f65493i = c19552e0;
        this.f65494j = z14;
        this.f65496l = c19666x;
        this.f65495k = str3;
    }

    /* renamed from: d */
    public static void m55691d(@NonNull C19643c c19643c, String str, @NonNull TextView textView) {
        if (!C19598b.m55455u(str)) {
            textView.setTextColor(Color.parseColor(str));
        }
        String str2 = c19643c.f65260a.f65321b;
        if (C19598b.m55455u(str2)) {
            return;
        }
        textView.setTextSize(Float.parseFloat(str2));
    }

    /* renamed from: e */
    public void m55692e(final a aVar) {
        final int adapterPosition = aVar.getAdapterPosition();
        aVar.f65497d.setEnabled(this.f65494j);
        C19643c c19643c = this.f65496l.f65411l;
        m55691d(c19643c, this.f65495k, aVar.f65497d);
        m55691d(c19643c, this.f65495k, aVar.f65498e);
        if (this.f65494j) {
            C19827c.m56033d(aVar.f65497d, Color.parseColor(this.f65495k), Color.parseColor(this.f65495k));
        }
        C19827c.m56033d(aVar.f65498e, Color.parseColor(this.f65495k), Color.parseColor(this.f65495k));
        if (!this.f65489e.equals("customPrefOptionType")) {
            if (this.f65489e.equals("topicOptionType") && this.f65488d.equals("null")) {
                aVar.f65498e.setVisibility(8);
                aVar.f65497d.setVisibility(0);
                aVar.f65497d.setText(this.f65492h.get(adapterPosition).f65144c);
                aVar.f65497d.setChecked(this.f65493i.m55163a(this.f65492h.get(adapterPosition).f65142a, this.f65492h.get(adapterPosition).f65151j) == 1);
                aVar.f65497d.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.b0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f65475d.m55694g(aVar, adapterPosition, view);
                    }
                });
                return;
            }
            return;
        }
        if ("MULTI_CHOICE".equals(this.f65488d)) {
            aVar.f65498e.setVisibility(8);
            aVar.f65497d.setVisibility(0);
            aVar.f65497d.setText(this.f65492h.get(adapterPosition).f65146e);
            aVar.f65497d.setChecked(this.f65493i.m55164b(this.f65492h.get(adapterPosition).f65142a, this.f65492h.get(adapterPosition).f65151j, this.f65492h.get(adapterPosition).f65152k) == 1);
            m55693f(aVar, adapterPosition);
        } else if ("SINGLE_CHOICE".equals(this.f65488d)) {
            aVar.f65498e.setText(this.f65492h.get(adapterPosition).f65146e);
            aVar.f65498e.setTag(Integer.valueOf(adapterPosition));
            aVar.f65498e.setChecked(adapterPosition == this.f65490f);
            aVar.f65497d.setVisibility(8);
            aVar.f65498e.setVisibility(0);
            if (this.f65491g == null) {
                aVar.f65498e.setChecked(this.f65492h.get(adapterPosition).f65149h.equals("OPT_IN"));
                this.f65491g = aVar.f65498e;
            }
        }
        aVar.f65498e.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f65457d.m55695h(aVar, view);
            }
        });
    }

    /* renamed from: f */
    public final void m55693f(final a aVar, final int i14) {
        aVar.f65497d.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f65482d.m55696i(aVar, i14, view);
            }
        });
    }

    /* renamed from: g */
    public final void m55694g(a aVar, int i14, View view) {
        C19621d c19621d;
        String str;
        if (aVar.f65497d.isChecked()) {
            C19552e0 c19552e0 = this.f65493i;
            String str2 = this.f65492h.get(i14).f65153l;
            String str3 = this.f65492h.get(i14).f65142a;
            Objects.requireNonNull(str3);
            c19552e0.m55181t(str2, str3, true);
            c19621d = this.f65492h.get(i14);
            str = "OPT_IN";
        } else {
            C19552e0 c19552e02 = this.f65493i;
            String str4 = this.f65492h.get(i14).f65153l;
            String str5 = this.f65492h.get(i14).f65142a;
            Objects.requireNonNull(str5);
            c19552e02.m55181t(str4, str5, false);
            c19621d = this.f65492h.get(i14);
            str = "OPT_OUT";
        }
        c19621d.f65149h = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.f65492h.size();
    }

    /* renamed from: h */
    public final /* synthetic */ void m55695h(a aVar, View view) {
        RadioButton radioButton = this.f65491g;
        if (radioButton != null) {
            radioButton.setChecked(false);
        }
        aVar.f65498e.setChecked(true);
        this.f65491g = aVar.f65498e;
    }

    /* renamed from: i */
    public final void m55696i(a aVar, int i14, View view) {
        C19621d c19621d;
        String str;
        if (aVar.f65497d.isChecked()) {
            this.f65493i.m55169g(this.f65492h.get(i14).f65152k, this.f65492h.get(i14).f65150i, true, this.f65492h.get(i14).f65142a);
            c19621d = this.f65492h.get(i14);
            str = "OPT_IN";
        } else {
            this.f65493i.m55169g(this.f65492h.get(i14).f65152k, this.f65492h.get(i14).f65150i, false, this.f65492h.get(i14).f65142a);
            c19621d = this.f65492h.get(i14);
            str = "OPT_OUT";
        }
        c19621d.f65149h = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) {
        m55692e((a) abstractC4667e0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(ViewGroup viewGroup, int i14) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_uc_purposes_options_item, viewGroup, false));
    }

    @Override // com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a
    /* renamed from: a */
    public void mo55683a(int i14) {
        if (i14 == 4) {
            notifyDataSetChanged();
        }
    }
}
