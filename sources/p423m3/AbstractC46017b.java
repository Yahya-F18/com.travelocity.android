package p423m3;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;

/* compiled from: ActionProvider.java */
/* renamed from: m3.b */
/* loaded from: classes.dex */
public abstract class AbstractC46017b {

    /* renamed from: a */
    public final Context f184944a;

    /* renamed from: b */
    public a f184945b;

    /* renamed from: c */
    public b f184946c;

    /* compiled from: ActionProvider.java */
    /* renamed from: m3.b$a */
    public interface a {
    }

    /* compiled from: ActionProvider.java */
    /* renamed from: m3.b$b */
    public interface b {
        void onActionProviderVisibilityChanged(boolean z14);
    }

    public AbstractC46017b(@NonNull Context context) {
        this.f184944a = context;
    }

    /* renamed from: a */
    public boolean mo5169a() {
        return false;
    }

    /* renamed from: b */
    public boolean mo5170b() {
        return true;
    }

    @NonNull
    /* renamed from: c */
    public abstract View mo5171c();

    @NonNull
    /* renamed from: d */
    public View mo5172d(@NonNull MenuItem menuItem) {
        return mo5171c();
    }

    /* renamed from: e */
    public boolean mo5173e() {
        return false;
    }

    /* renamed from: g */
    public boolean mo5175g() {
        return false;
    }

    /* renamed from: h */
    public void m144931h() {
        this.f184946c = null;
        this.f184945b = null;
    }

    /* renamed from: i */
    public void m144932i(a aVar) {
        this.f184945b = aVar;
    }

    /* renamed from: j */
    public void mo5176j(b bVar) {
        if (this.f184946c != null && bVar != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f184946c = bVar;
    }

    /* renamed from: f */
    public void mo5174f(@NonNull SubMenu subMenu) {
    }
}
