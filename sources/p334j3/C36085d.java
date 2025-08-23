package p334j3;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p034b3.C5936e;
import p334j3.C36088g;

/* compiled from: FontProvider.java */
/* renamed from: j3.d */
/* loaded from: classes.dex */
public class C36085d {

    /* renamed from: a */
    public static final Comparator<byte[]> f138371a = new Comparator() { // from class: j3.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C36085d.m107961a((byte[]) obj, (byte[]) obj2);
        }
    };

    /* compiled from: FontProvider.java */
    /* renamed from: j3.d$a */
    public interface a {
        /* renamed from: a */
        static a m107968a(Context context, Uri uri) {
            return new b(context, uri);
        }

        /* renamed from: b */
        Cursor mo107969b(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal);

        void close();
    }

    /* compiled from: FontProvider.java */
    /* renamed from: j3.d$b */
    public static class b implements a {

        /* renamed from: a */
        public final ContentProviderClient f138372a;

        public b(Context context, Uri uri) {
            this.f138372a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // p334j3.C36085d.a
        /* renamed from: b */
        public Cursor mo107969b(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.f138372a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException e14) {
                Log.w("FontsProvider", "Unable to query the content provider", e14);
                return null;
            }
        }

        @Override // p334j3.C36085d.a
        public void close() {
            ContentProviderClient contentProviderClient = this.f138372a;
            if (contentProviderClient != null) {
                contentProviderClient.close();
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ int m107961a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i14 = 0; i14 < bArr.length; i14++) {
            byte b14 = bArr[i14];
            byte b15 = bArr2[i14];
            if (b14 != b15) {
                return b14 - b15;
            }
        }
        return 0;
    }

    /* renamed from: b */
    public static List<byte[]> m107962b(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    /* renamed from: c */
    public static boolean m107963c(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i14 = 0; i14 < list.size(); i14++) {
            if (!Arrays.equals(list.get(i14), list2.get(i14))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public static List<List<byte[]>> m107964d(C36086e c36086e, Resources resources) {
        return c36086e.m107971b() != null ? c36086e.m107971b() : C5936e.m26595c(resources, c36086e.m107972c());
    }

    @NonNull
    /* renamed from: e */
    public static C36088g.a m107965e(@NonNull Context context, @NonNull C36086e c36086e, CancellationSignal cancellationSignal) throws PackageManager.NameNotFoundException {
        ProviderInfo providerInfoM107966f = m107966f(context.getPackageManager(), c36086e, context.getResources());
        return providerInfoM107966f == null ? C36088g.a.m107990a(1, null) : C36088g.a.m107990a(0, m107967g(context, c36086e, providerInfoM107966f.authority, cancellationSignal));
    }

    /* renamed from: f */
    public static ProviderInfo m107966f(@NonNull PackageManager packageManager, @NonNull C36086e c36086e, Resources resources) throws PackageManager.NameNotFoundException {
        String strM107974e = c36086e.m107974e();
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(strM107974e, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + strM107974e);
        }
        if (!providerInfoResolveContentProvider.packageName.equals(c36086e.m107975f())) {
            throw new PackageManager.NameNotFoundException("Found content provider " + strM107974e + ", but package was not " + c36086e.m107975f());
        }
        List<byte[]> listM107962b = m107962b(packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures);
        Collections.sort(listM107962b, f138371a);
        List<List<byte[]>> listM107964d = m107964d(c36086e, resources);
        for (int i14 = 0; i14 < listM107964d.size(); i14++) {
            ArrayList arrayList = new ArrayList(listM107964d.get(i14));
            Collections.sort(arrayList, f138371a);
            if (m107963c(listM107962b, arrayList)) {
                return providerInfoResolveContentProvider;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d3  */
    @androidx.annotation.NonNull
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p334j3.C36088g.b[] m107967g(android.content.Context r16, p334j3.C36086e r17, java.lang.String r18, android.os.CancellationSignal r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p334j3.C36085d.m107967g(android.content.Context, j3.e, java.lang.String, android.os.CancellationSignal):j3.g$b[]");
    }
}
