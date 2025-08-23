package androidx.core.app;

import android.app.RemoteInput;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: RemoteInput.java */
/* renamed from: androidx.core.app.w */
/* loaded from: classes.dex */
public final class C3753w {

    /* renamed from: a */
    public final String f21189a;

    /* renamed from: b */
    public final CharSequence f21190b;

    /* renamed from: c */
    public final CharSequence[] f21191c;

    /* renamed from: d */
    public final boolean f21192d;

    /* renamed from: e */
    public final int f21193e;

    /* renamed from: f */
    public final Bundle f21194f;

    /* renamed from: g */
    public final Set<String> f21195g;

    /* compiled from: RemoteInput.java */
    /* renamed from: androidx.core.app.w$a */
    public static class a {
        /* renamed from: a */
        public static void m16467a(Object obj, Intent intent, Bundle bundle) {
            RemoteInput.addResultsToIntent((RemoteInput[]) obj, intent, bundle);
        }

        /* renamed from: b */
        public static RemoteInput m16468b(C3753w c3753w) {
            RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(c3753w.m16465i()).setLabel(c3753w.m16464h()).setChoices(c3753w.m16461e()).setAllowFreeFormInput(c3753w.m16459c()).addExtras(c3753w.m16463g());
            Set<String> setM16460d = c3753w.m16460d();
            if (setM16460d != null) {
                Iterator<String> it = setM16460d.iterator();
                while (it.hasNext()) {
                    b.m16473d(builderAddExtras, it.next(), true);
                }
            }
            c.m16475b(builderAddExtras, c3753w.m16462f());
            return builderAddExtras.build();
        }

        /* renamed from: c */
        public static Bundle m16469c(Intent intent) {
            return RemoteInput.getResultsFromIntent(intent);
        }
    }

    /* compiled from: RemoteInput.java */
    /* renamed from: androidx.core.app.w$b */
    public static class b {
        /* renamed from: a */
        public static void m16470a(C3753w c3753w, Intent intent, Map<String, Uri> map) {
            RemoteInput.addDataResultToIntent(C3753w.m16457a(c3753w), intent, map);
        }

        /* renamed from: b */
        public static Set<String> m16471b(Object obj) {
            return ((RemoteInput) obj).getAllowedDataTypes();
        }

        /* renamed from: c */
        public static Map<String, Uri> m16472c(Intent intent, String str) {
            return RemoteInput.getDataResultsFromIntent(intent, str);
        }

        /* renamed from: d */
        public static RemoteInput.Builder m16473d(RemoteInput.Builder builder, String str, boolean z14) {
            return builder.setAllowDataType(str, z14);
        }
    }

    /* compiled from: RemoteInput.java */
    /* renamed from: androidx.core.app.w$c */
    public static class c {
        /* renamed from: a */
        public static int m16474a(Object obj) {
            return ((RemoteInput) obj).getEditChoicesBeforeSending();
        }

        /* renamed from: b */
        public static RemoteInput.Builder m16475b(RemoteInput.Builder builder, int i14) {
            return builder.setEditChoicesBeforeSending(i14);
        }
    }

    /* renamed from: a */
    public static RemoteInput m16457a(C3753w c3753w) {
        return a.m16468b(c3753w);
    }

    /* renamed from: b */
    public static RemoteInput[] m16458b(C3753w[] c3753wArr) {
        if (c3753wArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[c3753wArr.length];
        for (int i14 = 0; i14 < c3753wArr.length; i14++) {
            remoteInputArr[i14] = m16457a(c3753wArr[i14]);
        }
        return remoteInputArr;
    }

    /* renamed from: c */
    public boolean m16459c() {
        return this.f21192d;
    }

    /* renamed from: d */
    public Set<String> m16460d() {
        return this.f21195g;
    }

    /* renamed from: e */
    public CharSequence[] m16461e() {
        return this.f21191c;
    }

    /* renamed from: f */
    public int m16462f() {
        return this.f21193e;
    }

    @NonNull
    /* renamed from: g */
    public Bundle m16463g() {
        return this.f21194f;
    }

    /* renamed from: h */
    public CharSequence m16464h() {
        return this.f21190b;
    }

    @NonNull
    /* renamed from: i */
    public String m16465i() {
        return this.f21189a;
    }

    /* renamed from: j */
    public boolean m16466j() {
        if (m16459c()) {
            return false;
        }
        return ((m16461e() != null && m16461e().length != 0) || m16460d() == null || m16460d().isEmpty()) ? false : true;
    }
}
