package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: TintContextWrapper.java */
/* renamed from: androidx.appcompat.widget.c0 */
/* loaded from: classes.dex */
public class C1683c0 extends ContextWrapper {

    /* renamed from: c */
    public static final Object f8270c = new Object();

    /* renamed from: d */
    public static ArrayList<WeakReference<C1683c0>> f8271d;

    /* renamed from: a */
    public final Resources f8272a;

    /* renamed from: b */
    public final Resources.Theme f8273b;

    public C1683c0(@NonNull Context context) {
        super(context);
        if (!C1701l0.m5750c()) {
            this.f8272a = new C1687e0(this, context.getResources());
            this.f8273b = null;
            return;
        }
        C1701l0 c1701l0 = new C1701l0(this, context.getResources());
        this.f8272a = c1701l0;
        Resources.Theme themeNewTheme = c1701l0.newTheme();
        this.f8273b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    /* renamed from: a */
    public static boolean m5618a(@NonNull Context context) {
        return ((context instanceof C1683c0) || (context.getResources() instanceof C1687e0) || (context.getResources() instanceof C1701l0) || !C1701l0.m5750c()) ? false : true;
    }

    /* renamed from: b */
    public static Context m5619b(@NonNull Context context) {
        if (!m5618a(context)) {
            return context;
        }
        synchronized (f8270c) {
            try {
                ArrayList<WeakReference<C1683c0>> arrayList = f8271d;
                if (arrayList == null) {
                    f8271d = new ArrayList<>();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference<C1683c0> weakReference = f8271d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f8271d.remove(size);
                        }
                    }
                    for (int size2 = f8271d.size() - 1; size2 >= 0; size2--) {
                        WeakReference<C1683c0> weakReference2 = f8271d.get(size2);
                        C1683c0 c1683c0 = weakReference2 != null ? weakReference2.get() : null;
                        if (c1683c0 != null && c1683c0.getBaseContext() == context) {
                            return c1683c0;
                        }
                    }
                }
                C1683c0 c1683c02 = new C1683c0(context);
                f8271d.add(new WeakReference<>(c1683c02));
                return c1683c02;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f8272a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f8272a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f8273b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i14) {
        Resources.Theme theme = this.f8273b;
        if (theme == null) {
            super.setTheme(i14);
        } else {
            theme.applyStyle(i14, true);
        }
    }
}
