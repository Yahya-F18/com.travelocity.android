package ne0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import p005a3.C0149a;
import p034b3.C5939h;
import p273h.C31123a;
import p330j.C35847d;

/* compiled from: DrawableDecoderCompat.java */
/* renamed from: ne0.b */
/* loaded from: classes17.dex */
public final class C54982b {

    /* renamed from: a */
    public static volatile boolean f217522a = true;

    /* renamed from: a */
    public static Drawable m171133a(Context context, int i14, Resources.Theme theme) {
        return m171135c(context, context, i14, theme);
    }

    /* renamed from: b */
    public static Drawable m171134b(Context context, Context context2, int i14) {
        return m171135c(context, context2, i14, null);
    }

    /* renamed from: c */
    public static Drawable m171135c(Context context, Context context2, int i14, Resources.Theme theme) {
        try {
            if (f217522a) {
                return m171137e(context2, i14, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e14) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e14;
            }
            return C0149a.getDrawable(context2, i14);
        } catch (NoClassDefFoundError unused2) {
            f217522a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return m171136d(context2, i14, theme);
    }

    /* renamed from: d */
    public static Drawable m171136d(Context context, int i14, Resources.Theme theme) {
        return C5939h.m26623e(context.getResources(), i14, theme);
    }

    /* renamed from: e */
    public static Drawable m171137e(Context context, int i14, Resources.Theme theme) {
        if (theme != null) {
            C35847d c35847d = new C35847d(context, theme);
            c35847d.m107180a(theme.getResources().getConfiguration());
            context = c35847d;
        }
        return C31123a.m92802b(context, i14);
    }
}
