package p330j;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import androidx.appcompat.C1533R;

/* compiled from: ContextThemeWrapper.java */
/* renamed from: j.d */
/* loaded from: classes.dex */
public class C35847d extends ContextWrapper {

    /* renamed from: f */
    public static Configuration f137199f;

    /* renamed from: a */
    public int f137200a;

    /* renamed from: b */
    public Resources.Theme f137201b;

    /* renamed from: c */
    public LayoutInflater f137202c;

    /* renamed from: d */
    public Configuration f137203d;

    /* renamed from: e */
    public Resources f137204e;

    public C35847d() {
        super(null);
    }

    /* renamed from: e */
    public static boolean m107179e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f137199f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f137199f = configuration2;
        }
        return configuration.equals(f137199f);
    }

    /* renamed from: a */
    public void m107180a(Configuration configuration) {
        if (this.f137204e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f137203d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f137203d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* renamed from: b */
    public final Resources m107181b() {
        if (this.f137204e == null) {
            Configuration configuration = this.f137203d;
            if (configuration == null || m107179e(configuration)) {
                this.f137204e = super.getResources();
            } else {
                this.f137204e = createConfigurationContext(this.f137203d).getResources();
            }
        }
        return this.f137204e;
    }

    /* renamed from: c */
    public int m107182c() {
        return this.f137200a;
    }

    /* renamed from: d */
    public final void m107183d() {
        boolean z14 = this.f137201b == null;
        if (z14) {
            this.f137201b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f137201b.setTo(theme);
            }
        }
        m107184f(this.f137201b, this.f137200a, z14);
    }

    /* renamed from: f */
    public void m107184f(Resources.Theme theme, int i14, boolean z14) {
        theme.applyStyle(i14, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m107181b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f137202c == null) {
            this.f137202c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f137202c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f137201b;
        if (theme != null) {
            return theme;
        }
        if (this.f137200a == 0) {
            this.f137200a = C1533R.style.Theme_AppCompat_Light;
        }
        m107183d();
        return this.f137201b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i14) {
        if (this.f137200a != i14) {
            this.f137200a = i14;
            m107183d();
        }
    }

    public C35847d(Context context, int i14) {
        super(context);
        this.f137200a = i14;
    }

    public C35847d(Context context, Resources.Theme theme) {
        super(context);
        this.f137201b = theme;
    }
}
