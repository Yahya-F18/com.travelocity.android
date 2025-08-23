package p330j;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.collection.C1739a1;
import java.util.ArrayList;
import p228f3.InterfaceMenuC26305a;
import p228f3.InterfaceMenuItemC26306b;
import p330j.AbstractC35845b;
import p365k.MenuC38511d;

/* compiled from: SupportActionModeWrapper.java */
/* renamed from: j.f */
/* loaded from: classes.dex */
public class C35849f extends ActionMode {

    /* renamed from: a */
    public final Context f137212a;

    /* renamed from: b */
    public final AbstractC35845b f137213b;

    /* compiled from: SupportActionModeWrapper.java */
    /* renamed from: j.f$a */
    public static class a implements AbstractC35845b.a {

        /* renamed from: a */
        public final ActionMode.Callback f137214a;

        /* renamed from: b */
        public final Context f137215b;

        /* renamed from: c */
        public final ArrayList<C35849f> f137216c = new ArrayList<>();

        /* renamed from: d */
        public final C1739a1<Menu, Menu> f137217d = new C1739a1<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f137215b = context;
            this.f137214a = callback;
        }

        @Override // p330j.AbstractC35845b.a
        /* renamed from: a */
        public void mo4983a(AbstractC35845b abstractC35845b) {
            this.f137214a.onDestroyActionMode(m107185e(abstractC35845b));
        }

        @Override // p330j.AbstractC35845b.a
        /* renamed from: b */
        public boolean mo4984b(AbstractC35845b abstractC35845b, Menu menu) {
            return this.f137214a.onPrepareActionMode(m107185e(abstractC35845b), m107186f(menu));
        }

        @Override // p330j.AbstractC35845b.a
        /* renamed from: c */
        public boolean mo4985c(AbstractC35845b abstractC35845b, Menu menu) {
            return this.f137214a.onCreateActionMode(m107185e(abstractC35845b), m107186f(menu));
        }

        @Override // p330j.AbstractC35845b.a
        /* renamed from: d */
        public boolean mo4986d(AbstractC35845b abstractC35845b, MenuItem menuItem) {
            return this.f137214a.onActionItemClicked(m107185e(abstractC35845b), new MenuItemWrapperICS(this.f137215b, (InterfaceMenuItemC26306b) menuItem));
        }

        /* renamed from: e */
        public ActionMode m107185e(AbstractC35845b abstractC35845b) {
            int size = this.f137216c.size();
            for (int i14 = 0; i14 < size; i14++) {
                C35849f c35849f = this.f137216c.get(i14);
                if (c35849f != null && c35849f.f137213b == abstractC35845b) {
                    return c35849f;
                }
            }
            C35849f c35849f2 = new C35849f(this.f137215b, abstractC35845b);
            this.f137216c.add(c35849f2);
            return c35849f2;
        }

        /* renamed from: f */
        public final Menu m107186f(Menu menu) {
            Menu menu2 = this.f137217d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            MenuC38511d menuC38511d = new MenuC38511d(this.f137215b, (InterfaceMenuC26305a) menu);
            this.f137217d.put(menu, menuC38511d);
            return menuC38511d;
        }
    }

    public C35849f(Context context, AbstractC35845b abstractC35845b) {
        this.f137212a = context;
        this.f137213b = abstractC35845b;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f137213b.mo5130c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f137213b.mo5131d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuC38511d(this.f137212a, (InterfaceMenuC26305a) this.f137213b.mo5132e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f137213b.mo5133f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f137213b.mo5134g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f137213b.m107176h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f137213b.mo5135i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f137213b.m107177j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f137213b.mo5136k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f137213b.mo5137l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f137213b.mo5138m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f137213b.mo5140o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f137213b.m107178p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f137213b.mo5142r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z14) {
        this.f137213b.mo5143s(z14);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i14) {
        this.f137213b.mo5139n(i14);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i14) {
        this.f137213b.mo5141q(i14);
    }
}
