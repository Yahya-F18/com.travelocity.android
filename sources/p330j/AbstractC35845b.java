package p330j;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* compiled from: ActionMode.java */
/* renamed from: j.b */
/* loaded from: classes.dex */
public abstract class AbstractC35845b {

    /* renamed from: d */
    public Object f137197d;

    /* renamed from: e */
    public boolean f137198e;

    /* compiled from: ActionMode.java */
    /* renamed from: j.b$a */
    public interface a {
        /* renamed from: a */
        void mo4983a(AbstractC35845b abstractC35845b);

        /* renamed from: b */
        boolean mo4984b(AbstractC35845b abstractC35845b, Menu menu);

        /* renamed from: c */
        boolean mo4985c(AbstractC35845b abstractC35845b, Menu menu);

        /* renamed from: d */
        boolean mo4986d(AbstractC35845b abstractC35845b, MenuItem menuItem);
    }

    /* renamed from: c */
    public abstract void mo5130c();

    /* renamed from: d */
    public abstract View mo5131d();

    /* renamed from: e */
    public abstract Menu mo5132e();

    /* renamed from: f */
    public abstract MenuInflater mo5133f();

    /* renamed from: g */
    public abstract CharSequence mo5134g();

    /* renamed from: h */
    public Object m107176h() {
        return this.f137197d;
    }

    /* renamed from: i */
    public abstract CharSequence mo5135i();

    /* renamed from: j */
    public boolean m107177j() {
        return this.f137198e;
    }

    /* renamed from: k */
    public abstract void mo5136k();

    /* renamed from: l */
    public abstract boolean mo5137l();

    /* renamed from: m */
    public abstract void mo5138m(View view);

    /* renamed from: n */
    public abstract void mo5139n(int i14);

    /* renamed from: o */
    public abstract void mo5140o(CharSequence charSequence);

    /* renamed from: p */
    public void m107178p(Object obj) {
        this.f137197d = obj;
    }

    /* renamed from: q */
    public abstract void mo5141q(int i14);

    /* renamed from: r */
    public abstract void mo5142r(CharSequence charSequence);

    /* renamed from: s */
    public void mo5143s(boolean z14) {
        this.f137198e = z14;
    }
}
