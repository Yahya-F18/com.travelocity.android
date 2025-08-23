package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import ba.C6260c;
import ba.C6264g;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import ga.C29195w;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.Okio;
import p284ha.AbstractC31649c;
import p315ia.C33940d;
import p315ia.C33944h;

/* compiled from: LottieCompositionFactory.java */
/* renamed from: com.airbnb.lottie.s */
/* loaded from: classes12.dex */
public class C8640s {

    /* renamed from: a */
    public static final Map<String, C8632n0<C8619h>> f43737a = new HashMap();

    /* renamed from: b */
    public static final Set<InterfaceC8634o0> f43738b = new HashSet();

    /* renamed from: c */
    public static final byte[] f43739c = {80, 75, 3, 4};

    /* renamed from: A */
    public static C8632n0<C8619h> m34892A(Context context, String str) {
        return m34893B(context, str, "url_" + str);
    }

    /* renamed from: B */
    public static C8632n0<C8619h> m34893B(final Context context, final String str, final String str2) {
        return m34911j(str2, new Callable() { // from class: com.airbnb.lottie.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C8640s.m34904c(context, str, str2);
            }
        });
    }

    /* renamed from: C */
    public static C8632n0<C8619h> m34894C(final Context context, final ZipInputStream zipInputStream, final String str) {
        return m34911j(str, new Callable() { // from class: com.airbnb.lottie.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C8640s.m34896E(context, zipInputStream, str);
            }
        });
    }

    /* renamed from: D */
    public static C8632n0<C8619h> m34895D(ZipInputStream zipInputStream, String str) {
        return m34894C(null, zipInputStream, str);
    }

    /* renamed from: E */
    public static C8628l0<C8619h> m34896E(Context context, ZipInputStream zipInputStream, String str) throws IOException {
        try {
            return m34897F(context, zipInputStream, str);
        } finally {
            C33944h.m101006c(zipInputStream);
        }
    }

    /* renamed from: F */
    public static C8628l0<C8619h> m34897F(Context context, ZipInputStream zipInputStream, String str) throws IOException {
        FileOutputStream fileOutputStream;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            C8619h c8619hM34874b = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    c8619hM34874b = m34921t(AbstractC31649c.m94020f(Okio.buffer(Okio.source(zipInputStream))), null, false).m34874b();
                } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                    String[] strArrSplit = name.split(AgentHeaderCreator.AGENT_DIVIDER);
                    map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else if (name.contains(".ttf") || name.contains(".otf")) {
                    String[] strArrSplit2 = name.split(AgentHeaderCreator.AGENT_DIVIDER);
                    String str2 = strArrSplit2[strArrSplit2.length - 1];
                    String str3 = str2.split("\\.")[0];
                    File file = new File(context.getCacheDir(), str2);
                    new FileOutputStream(file);
                    try {
                        fileOutputStream = new FileOutputStream(file);
                    } catch (Throwable th4) {
                        C33940d.m100967d("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th4);
                    }
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i14 = zipInputStream.read(bArr);
                            if (i14 == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i14);
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                        if (!file.delete()) {
                            C33940d.m100966c("Failed to delete temp font file " + file.getAbsolutePath() + TypeaheadConstants.DOT_VALUE);
                        }
                        map2.put(str3, typefaceCreateFromFile);
                    } catch (Throwable th5) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (c8619hM34874b == null) {
                return new C8628l0<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                C8618g0 c8618g0M34912k = m34912k(c8619hM34874b, (String) entry.getKey());
                if (c8618g0M34912k != null) {
                    c8618g0M34912k.m34846f(C33944h.m101015l((Bitmap) entry.getValue(), c8618g0M34912k.m34845e(), c8618g0M34912k.m34843c()));
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                boolean z14 = false;
                for (C6260c c6260c : c8619hM34874b.m34853g().values()) {
                    if (c6260c.m27517a().equals(entry2.getKey())) {
                        c6260c.m27521e((Typeface) entry2.getValue());
                        z14 = true;
                    }
                }
                if (!z14) {
                    C33940d.m100966c("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
                }
            }
            if (map.isEmpty()) {
                Iterator<Map.Entry<String, C8618g0>> it = c8619hM34874b.m34856j().entrySet().iterator();
                while (it.hasNext()) {
                    C8618g0 value = it.next().getValue();
                    if (value == null) {
                        return null;
                    }
                    String strM34842b = value.m34842b();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    if (strM34842b.startsWith("data:") && strM34842b.indexOf("base64,") > 0) {
                        try {
                            byte[] bArrDecode = Base64.decode(strM34842b.substring(strM34842b.indexOf(44) + 1), 0);
                            value.m34846f(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
                        } catch (IllegalArgumentException e14) {
                            C33940d.m100967d("data URL did not have correct base64 format.", e14);
                            return null;
                        }
                    }
                }
            }
            for (Map.Entry<String, C8618g0> entry3 : c8619hM34874b.m34856j().entrySet()) {
                if (entry3.getValue().m34841a() == null) {
                    return new C8628l0<>((Throwable) new IllegalStateException("There is no image for " + entry3.getValue().m34842b()));
                }
            }
            if (str != null) {
                C6264g.m27536b().m27538c(str, c8619hM34874b);
            }
            return new C8628l0<>(c8619hM34874b);
        } catch (IOException e15) {
            return new C8628l0<>((Throwable) e15);
        }
    }

    /* renamed from: G */
    public static boolean m34898G(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* renamed from: H */
    public static Boolean m34899H(BufferedSource bufferedSource) {
        try {
            BufferedSource bufferedSourcePeek = bufferedSource.peek();
            for (byte b14 : f43739c) {
                if (bufferedSourcePeek.readByte() != b14) {
                    return Boolean.FALSE;
                }
            }
            bufferedSourcePeek.close();
            return Boolean.TRUE;
        } catch (Exception e14) {
            C33940d.m100965b("Failed to check zip file header", e14);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    /* renamed from: I */
    public static void m34900I(boolean z14) {
        ArrayList arrayList = new ArrayList(f43738b);
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            ((InterfaceC8634o0) arrayList.get(i14)).m34885a(z14);
        }
    }

    /* renamed from: J */
    public static String m34901J(Context context, int i14) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("rawRes");
        sb4.append(m34898G(context) ? "_night_" : "_day_");
        sb4.append(i14);
        return sb4.toString();
    }

    /* renamed from: a */
    public static /* synthetic */ C8628l0 m34902a(WeakReference weakReference, Context context, int i14, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return m34927z(context, i14, str);
    }

    /* renamed from: c */
    public static /* synthetic */ C8628l0 m34904c(Context context, String str, String str2) {
        C8628l0<C8619h> c8628l0M78997c = C8608c.m34839e(context).m78997c(context, str, str2);
        if (str2 != null && c8628l0M78997c.m34874b() != null) {
            C6264g.m27536b().m27538c(str2, c8628l0M78997c.m34874b());
        }
        return c8628l0M78997c;
    }

    /* renamed from: d */
    public static /* synthetic */ void m34905d(String str, AtomicBoolean atomicBoolean, Throwable th4) {
        Map<String, C8632n0<C8619h>> map = f43737a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            m34900I(true);
        }
    }

    /* renamed from: h */
    public static /* synthetic */ void m34909h(String str, AtomicBoolean atomicBoolean, C8619h c8619h) {
        Map<String, C8632n0<C8619h>> map = f43737a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            m34900I(true);
        }
    }

    /* renamed from: i */
    public static /* synthetic */ C8628l0 m34910i(C8619h c8619h) {
        return new C8628l0(c8619h);
    }

    /* renamed from: j */
    public static C8632n0<C8619h> m34911j(final String str, Callable<C8628l0<C8619h>> callable) {
        final C8619h c8619hM27537a = str == null ? null : C6264g.m27536b().m27537a(str);
        if (c8619hM27537a != null) {
            return new C8632n0<>(new Callable() { // from class: com.airbnb.lottie.n
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return C8640s.m34910i(c8619hM27537a);
                }
            });
        }
        if (str != null) {
            Map<String, C8632n0<C8619h>> map = f43737a;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        C8632n0<C8619h> c8632n0 = new C8632n0<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            c8632n0.m34878d(new InterfaceC8620h0() { // from class: com.airbnb.lottie.o
                @Override // com.airbnb.lottie.InterfaceC8620h0
                public final void onResult(Object obj) {
                    C8640s.m34909h(str, atomicBoolean, (C8619h) obj);
                }
            });
            c8632n0.m34877c(new InterfaceC8620h0() { // from class: com.airbnb.lottie.p
                @Override // com.airbnb.lottie.InterfaceC8620h0
                public final void onResult(Object obj) {
                    C8640s.m34905d(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                Map<String, C8632n0<C8619h>> map2 = f43737a;
                map2.put(str, c8632n0);
                if (map2.size() == 1) {
                    m34900I(false);
                }
            }
        }
        return c8632n0;
    }

    /* renamed from: k */
    public static C8618g0 m34912k(C8619h c8619h, String str) {
        for (C8618g0 c8618g0 : c8619h.m34856j().values()) {
            if (c8618g0.m34842b().equals(str)) {
                return c8618g0;
            }
        }
        return null;
    }

    /* renamed from: l */
    public static C8632n0<C8619h> m34913l(Context context, String str) {
        return m34914m(context, str, "asset_" + str);
    }

    /* renamed from: m */
    public static C8632n0<C8619h> m34914m(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return m34911j(str2, new Callable() { // from class: com.airbnb.lottie.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C8640s.m34916o(applicationContext, str, str2);
            }
        });
    }

    /* renamed from: n */
    public static C8628l0<C8619h> m34915n(Context context, String str) {
        return m34916o(context, str, "asset_" + str);
    }

    /* renamed from: o */
    public static C8628l0<C8619h> m34916o(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return m34918q(context.getAssets().open(str), str2);
            }
            return m34896E(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e14) {
            return new C8628l0<>((Throwable) e14);
        }
    }

    /* renamed from: p */
    public static C8632n0<C8619h> m34917p(final InputStream inputStream, final String str) {
        return m34911j(str, new Callable() { // from class: com.airbnb.lottie.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C8640s.m34918q(inputStream, str);
            }
        });
    }

    /* renamed from: q */
    public static C8628l0<C8619h> m34918q(InputStream inputStream, String str) {
        return m34919r(inputStream, str, true);
    }

    /* renamed from: r */
    public static C8628l0<C8619h> m34919r(InputStream inputStream, String str, boolean z14) throws IOException {
        try {
            return m34920s(AbstractC31649c.m94020f(Okio.buffer(Okio.source(inputStream))), str);
        } finally {
            if (z14) {
                C33944h.m101006c(inputStream);
            }
        }
    }

    /* renamed from: s */
    public static C8628l0<C8619h> m34920s(AbstractC31649c abstractC31649c, String str) {
        return m34921t(abstractC31649c, str, true);
    }

    /* renamed from: t */
    public static C8628l0<C8619h> m34921t(AbstractC31649c abstractC31649c, String str, boolean z14) throws IOException {
        try {
            try {
                C8619h c8619hM86893a = C29195w.m86893a(abstractC31649c);
                if (str != null) {
                    C6264g.m27536b().m27538c(str, c8619hM86893a);
                }
                C8628l0<C8619h> c8628l0 = new C8628l0<>(c8619hM86893a);
                if (z14) {
                    C33944h.m101006c(abstractC31649c);
                }
                return c8628l0;
            } catch (Exception e14) {
                C8628l0<C8619h> c8628l02 = new C8628l0<>(e14);
                if (z14) {
                    C33944h.m101006c(abstractC31649c);
                }
                return c8628l02;
            }
        } catch (Throwable th4) {
            if (z14) {
                C33944h.m101006c(abstractC31649c);
            }
            throw th4;
        }
    }

    /* renamed from: u */
    public static C8632n0<C8619h> m34922u(final String str, final String str2) {
        return m34911j(str2, new Callable() { // from class: com.airbnb.lottie.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C8640s.m34923v(str, str2);
            }
        });
    }

    /* renamed from: v */
    public static C8628l0<C8619h> m34923v(String str, String str2) {
        return m34920s(AbstractC31649c.m94020f(Okio.buffer(Okio.source(new ByteArrayInputStream(str.getBytes())))), str2);
    }

    /* renamed from: w */
    public static C8632n0<C8619h> m34924w(Context context, int i14) {
        return m34925x(context, i14, m34901J(context, i14));
    }

    /* renamed from: x */
    public static C8632n0<C8619h> m34925x(Context context, final int i14, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return m34911j(str, new Callable() { // from class: com.airbnb.lottie.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C8640s.m34902a(weakReference, applicationContext, i14, str);
            }
        });
    }

    /* renamed from: y */
    public static C8628l0<C8619h> m34926y(Context context, int i14) {
        return m34927z(context, i14, m34901J(context, i14));
    }

    /* renamed from: z */
    public static C8628l0<C8619h> m34927z(Context context, int i14, String str) {
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(context.getResources().openRawResource(i14)));
            return m34899H(bufferedSourceBuffer).booleanValue() ? m34896E(context, new ZipInputStream(bufferedSourceBuffer.inputStream()), str) : m34918q(bufferedSourceBuffer.inputStream(), str);
        } catch (Resources.NotFoundException e14) {
            return new C8628l0<>((Throwable) e14);
        }
    }
}
