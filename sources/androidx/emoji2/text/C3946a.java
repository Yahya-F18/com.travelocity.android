package androidx.emoji2.text;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.emoji2.text.C3948c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p334j3.C36086e;
import p397l3.C42826i;

/* compiled from: DefaultEmojiCompatConfig.java */
/* renamed from: androidx.emoji2.text.a */
/* loaded from: classes.dex */
public final class C3946a {

    /* compiled from: DefaultEmojiCompatConfig.java */
    /* renamed from: androidx.emoji2.text.a$a */
    public static class a {

        /* renamed from: a */
        public final b f21887a;

        public a(b bVar) {
            this.f21887a = bVar == null ? m17939e() : bVar;
        }

        @NonNull
        /* renamed from: e */
        public static b m17939e() {
            return new d();
        }

        /* renamed from: a */
        public final C3948c.c m17940a(@NonNull Context context, C36086e c36086e) {
            if (c36086e == null) {
                return null;
            }
            return new C3950e(context, c36086e);
        }

        @NonNull
        /* renamed from: b */
        public final List<List<byte[]>> m17941b(@NonNull Signature[] signatureArr) {
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            return Collections.singletonList(arrayList);
        }

        /* renamed from: c */
        public C3948c.c m17942c(@NonNull Context context) {
            return m17940a(context, m17946h(context));
        }

        @NonNull
        /* renamed from: d */
        public final C36086e m17943d(@NonNull ProviderInfo providerInfo, @NonNull PackageManager packageManager) throws PackageManager.NameNotFoundException {
            String str = providerInfo.authority;
            String str2 = providerInfo.packageName;
            return new C36086e(str, str2, "emojicompat-emoji-font", m17941b(this.f21887a.mo17948b(packageManager, str2)));
        }

        /* renamed from: f */
        public final boolean m17944f(ProviderInfo providerInfo) {
            ApplicationInfo applicationInfo;
            return (providerInfo == null || (applicationInfo = providerInfo.applicationInfo) == null || (applicationInfo.flags & 1) != 1) ? false : true;
        }

        /* renamed from: g */
        public final ProviderInfo m17945g(@NonNull PackageManager packageManager) {
            Iterator<ResolveInfo> it = this.f21887a.mo17949c(packageManager, new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
            while (it.hasNext()) {
                ProviderInfo providerInfoMo17947a = this.f21887a.mo17947a(it.next());
                if (m17944f(providerInfoMo17947a)) {
                    return providerInfoMo17947a;
                }
            }
            return null;
        }

        /* renamed from: h */
        public C36086e m17946h(@NonNull Context context) {
            PackageManager packageManager = context.getPackageManager();
            C42826i.m135061h(packageManager, "Package manager required to locate emoji font provider");
            ProviderInfo providerInfoM17945g = m17945g(packageManager);
            if (providerInfoM17945g == null) {
                return null;
            }
            try {
                return m17943d(providerInfoM17945g, packageManager);
            } catch (PackageManager.NameNotFoundException e14) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e14);
                return null;
            }
        }
    }

    /* compiled from: DefaultEmojiCompatConfig.java */
    /* renamed from: androidx.emoji2.text.a$b */
    public static class b {
        /* renamed from: a */
        public ProviderInfo mo17947a(@NonNull ResolveInfo resolveInfo) {
            throw null;
        }

        @NonNull
        /* renamed from: b */
        public Signature[] mo17948b(@NonNull PackageManager packageManager, @NonNull String str) throws PackageManager.NameNotFoundException {
            throw null;
        }

        @NonNull
        /* renamed from: c */
        public List<ResolveInfo> mo17949c(@NonNull PackageManager packageManager, @NonNull Intent intent, int i14) {
            throw null;
        }
    }

    /* compiled from: DefaultEmojiCompatConfig.java */
    /* renamed from: androidx.emoji2.text.a$c */
    public static class c extends b {
        @Override // androidx.emoji2.text.C3946a.b
        /* renamed from: a */
        public ProviderInfo mo17947a(@NonNull ResolveInfo resolveInfo) {
            return resolveInfo.providerInfo;
        }

        @Override // androidx.emoji2.text.C3946a.b
        @NonNull
        /* renamed from: c */
        public List<ResolveInfo> mo17949c(@NonNull PackageManager packageManager, @NonNull Intent intent, int i14) {
            return packageManager.queryIntentContentProviders(intent, i14);
        }
    }

    /* compiled from: DefaultEmojiCompatConfig.java */
    /* renamed from: androidx.emoji2.text.a$d */
    public static class d extends c {
        @Override // androidx.emoji2.text.C3946a.b
        @NonNull
        /* renamed from: b */
        public Signature[] mo17948b(@NonNull PackageManager packageManager, @NonNull String str) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(str, 64).signatures;
        }
    }

    /* renamed from: a */
    public static C3950e m17938a(@NonNull Context context) {
        return (C3950e) new a(null).m17942c(context);
    }
}
