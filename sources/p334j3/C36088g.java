package p334j3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.NonNull;
import p052c3.C7445f;
import p397l3.C42826i;

/* compiled from: FontsContractCompat.java */
/* renamed from: j3.g */
/* loaded from: classes.dex */
public class C36088g {

    /* compiled from: FontsContractCompat.java */
    /* renamed from: j3.g$a */
    public static class a {

        /* renamed from: a */
        public final int f138395a;

        /* renamed from: b */
        public final b[] f138396b;

        @Deprecated
        public a(int i14, b[] bVarArr) {
            this.f138395a = i14;
            this.f138396b = bVarArr;
        }

        /* renamed from: a */
        public static a m107990a(int i14, b[] bVarArr) {
            return new a(i14, bVarArr);
        }

        /* renamed from: b */
        public b[] m107991b() {
            return this.f138396b;
        }

        /* renamed from: c */
        public int m107992c() {
            return this.f138395a;
        }
    }

    /* compiled from: FontsContractCompat.java */
    /* renamed from: j3.g$b */
    public static class b {

        /* renamed from: a */
        public final Uri f138397a;

        /* renamed from: b */
        public final int f138398b;

        /* renamed from: c */
        public final int f138399c;

        /* renamed from: d */
        public final boolean f138400d;

        /* renamed from: e */
        public final int f138401e;

        @Deprecated
        public b(@NonNull Uri uri, int i14, int i15, boolean z14, int i16) {
            this.f138397a = (Uri) C42826i.m135060g(uri);
            this.f138398b = i14;
            this.f138399c = i15;
            this.f138400d = z14;
            this.f138401e = i16;
        }

        /* renamed from: a */
        public static b m107993a(@NonNull Uri uri, int i14, int i15, boolean z14, int i16) {
            return new b(uri, i14, i15, z14, i16);
        }

        /* renamed from: b */
        public int m107994b() {
            return this.f138401e;
        }

        /* renamed from: c */
        public int m107995c() {
            return this.f138398b;
        }

        @NonNull
        /* renamed from: d */
        public Uri m107996d() {
            return this.f138397a;
        }

        /* renamed from: e */
        public int m107997e() {
            return this.f138399c;
        }

        /* renamed from: f */
        public boolean m107998f() {
            return this.f138400d;
        }
    }

    /* compiled from: FontsContractCompat.java */
    /* renamed from: j3.g$c */
    public static class c {
        /* renamed from: a */
        public void mo31314a(int i14) {
            throw null;
        }

        /* renamed from: b */
        public void mo31315b(Typeface typeface) {
            throw null;
        }
    }

    /* renamed from: a */
    public static Typeface m107987a(@NonNull Context context, CancellationSignal cancellationSignal, @NonNull b[] bVarArr) {
        return C7445f.m31308b(context, cancellationSignal, bVarArr, 0);
    }

    @NonNull
    /* renamed from: b */
    public static a m107988b(@NonNull Context context, CancellationSignal cancellationSignal, @NonNull C36086e c36086e) throws PackageManager.NameNotFoundException {
        return C36085d.m107965e(context, c36086e, cancellationSignal);
    }

    /* renamed from: c */
    public static Typeface m107989c(@NonNull Context context, @NonNull C36086e c36086e, int i14, boolean z14, int i15, @NonNull Handler handler, @NonNull c cVar) {
        C36082a c36082a = new C36082a(cVar, handler);
        return z14 ? C36087f.m107981e(context, c36086e, c36082a, i14, i15) : C36087f.m107980d(context, c36086e, i14, null, c36082a);
    }
}
