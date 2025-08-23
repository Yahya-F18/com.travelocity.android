package p330j;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.C1594e;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import p330j.AbstractC35845b;

/* compiled from: StandaloneActionMode.java */
/* renamed from: j.e */
/* loaded from: classes.dex */
public class C35848e extends AbstractC35845b implements C1594e.a {

    /* renamed from: f */
    public Context f137205f;

    /* renamed from: g */
    public ActionBarContextView f137206g;

    /* renamed from: h */
    public AbstractC35845b.a f137207h;

    /* renamed from: i */
    public WeakReference<View> f137208i;

    /* renamed from: j */
    public boolean f137209j;

    /* renamed from: k */
    public boolean f137210k;

    /* renamed from: l */
    public C1594e f137211l;

    public C35848e(Context context, ActionBarContextView actionBarContextView, AbstractC35845b.a aVar, boolean z14) {
        this.f137205f = context;
        this.f137206g = actionBarContextView;
        this.f137207h = aVar;
        C1594e c1594eM5244T = new C1594e(actionBarContextView.getContext()).m5244T(1);
        this.f137211l = c1594eM5244T;
        c1594eM5244T.mo5243S(this);
        this.f137210k = z14;
    }

    @Override // androidx.appcompat.view.menu.C1594e.a
    /* renamed from: a */
    public boolean mo4912a(@NonNull C1594e c1594e, @NonNull MenuItem menuItem) {
        return this.f137207h.mo4986d(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C1594e.a
    /* renamed from: b */
    public void mo4915b(@NonNull C1594e c1594e) {
        mo5136k();
        this.f137206g.m5344l();
    }

    @Override // p330j.AbstractC35845b
    /* renamed from: c */
    public void mo5130c() {
        if (this.f137209j) {
            return;
        }
        this.f137209j = true;
        this.f137207h.mo4983a(this);
    }

    @Override // p330j.AbstractC35845b
    /* renamed from: d */
    public View mo5131d() {
        WeakReference<View> weakReference = this.f137208i;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // p330j.AbstractC35845b
    /* renamed from: e */
    public Menu mo5132e() {
        return this.f137211l;
    }

    @Override // p330j.AbstractC35845b
    /* renamed from: f */
    public MenuInflater mo5133f() {
        return new C35850g(this.f137206g.getContext());
    }

    @Override // p330j.AbstractC35845b
    /* renamed from: g */
    public CharSequence mo5134g() {
        return this.f137206g.getSubtitle();
    }

    @Override // p330j.AbstractC35845b
    /* renamed from: i */
    public CharSequence mo5135i() {
        return this.f137206g.getTitle();
    }

    @Override // p330j.AbstractC35845b
    /* renamed from: k */
    public void mo5136k() {
        this.f137207h.mo4984b(this, this.f137211l);
    }

    @Override // p330j.AbstractC35845b
    /* renamed from: l */
    public boolean mo5137l() {
        return this.f137206g.m5342j();
    }

    @Override // p330j.AbstractC35845b
    /* renamed from: m */
    public void mo5138m(View view) {
        this.f137206g.setCustomView(view);
        this.f137208i = view != null ? new WeakReference<>(view) : null;
    }

    @Override // p330j.AbstractC35845b
    /* renamed from: n */
    public void mo5139n(int i14) {
        mo5140o(this.f137205f.getString(i14));
    }

    @Override // p330j.AbstractC35845b
    /* renamed from: o */
    public void mo5140o(CharSequence charSequence) {
        this.f137206g.setSubtitle(charSequence);
    }

    @Override // p330j.AbstractC35845b
    /* renamed from: q */
    public void mo5141q(int i14) {
        mo5142r(this.f137205f.getString(i14));
    }

    @Override // p330j.AbstractC35845b
    /* renamed from: r */
    public void mo5142r(CharSequence charSequence) {
        this.f137206g.setTitle(charSequence);
    }

    @Override // p330j.AbstractC35845b
    /* renamed from: s */
    public void mo5143s(boolean z14) {
        super.mo5143s(z14);
        this.f137206g.setTitleOptional(z14);
    }
}
