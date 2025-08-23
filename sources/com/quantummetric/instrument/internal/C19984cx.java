package com.quantummetric.instrument.internal;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Handler;
import android.util.LruCache;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.flights.shared.FlightsConstants;
import com.quantummetric.instrument.internal.RunnableC19976cp;
import com.squareup.picasso.C20383s;
import io.ably.lib.http.HttpConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p469o9.C57178i;

/* renamed from: com.quantummetric.instrument.internal.cx */
/* loaded from: classes11.dex */
public final class C19984cx {

    /* renamed from: a */
    private static C19984cx f67257a;

    /* renamed from: b */
    private static String f67258b;

    /* renamed from: c */
    private static int f67259c;

    /* renamed from: d */
    private static int f67260d;

    /* renamed from: A */
    private Set<Long> f67261A;

    /* renamed from: B */
    private List<String> f67262B;

    /* renamed from: C */
    private boolean f67263C;

    /* renamed from: D */
    private Map<String, String> f67264D;

    /* renamed from: E */
    private List<String> f67265E;

    /* renamed from: F */
    private List<String> f67266F;

    /* renamed from: e */
    private final JSONObject f67267e;

    /* renamed from: f */
    private final C19985cy f67268f;

    /* renamed from: g */
    private final C19977cq f67269g;

    /* renamed from: h */
    private final C20013dy f67270h;

    /* renamed from: k */
    private int f67273k;

    /* renamed from: l */
    private c f67274l;

    /* renamed from: m */
    private Bitmap f67275m;

    /* renamed from: n */
    private int f67276n;

    /* renamed from: p */
    private int f67278p;

    /* renamed from: q */
    private long f67279q;

    /* renamed from: r */
    private boolean f67280r;

    /* renamed from: u */
    private int f67283u;

    /* renamed from: v */
    private WeakReference<LruCache> f67284v;

    /* renamed from: w */
    private WeakReference<Map<String, Bitmap>> f67285w;

    /* renamed from: x */
    private final C19974cn f67286x;

    /* renamed from: y */
    private Set<String> f67287y;

    /* renamed from: z */
    private Set<a> f67288z;

    /* renamed from: i */
    private int f67271i = 0;

    /* renamed from: j */
    private int f67272j = 0;

    /* renamed from: o */
    private boolean f67277o = true;

    /* renamed from: s */
    private boolean f67281s = true;

    /* renamed from: t */
    private boolean f67282t = true;

    /* renamed from: com.quantummetric.instrument.internal.cx$a */
    public static class a {

        /* renamed from: a */
        byte[] f67312a;

        /* renamed from: b */
        boolean f67313b;

        /* renamed from: c */
        long f67314c;

        public a(byte[] bArr, boolean z14, Long l14) {
            this.f67312a = bArr;
            this.f67313b = z14;
            this.f67314c = l14 == null ? 0L : l14.longValue();
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.cx$b */
    public static class b {
        /* renamed from: a */
        public static boolean m56805a(String str) {
            return str.contains(".otf") || str.contains(".ttf") || str.contains(".svg") || str.contains(".woff") || str.contains(".woff2") || str.contains(".eot") || str.contains(".sfnt");
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.cx$c */
    public static class c extends Thread {

        /* renamed from: a */
        boolean f67315a;

        /* renamed from: b */
        private int f67316b;

        private c() {
            this.f67316b = 0;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() throws InterruptedException {
            while (!this.f67315a && C19985cy.m56806a().m56816b()) {
                try {
                    this.f67316b = C19984cx.f67257a.f67272j;
                    Thread.sleep(ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY);
                    if (this.f67315a) {
                        C19984cx.m56779g(C19984cx.f67257a);
                        return;
                    } else if (C19985cy.m56806a().m56816b()) {
                        if (C19984cx.f67257a.f67267e != null && C19984cx.f67257a.f67271i != C19984cx.f67257a.f67272j && this.f67316b == C19984cx.f67257a.f67272j) {
                            C19984cx.m56779g(C19984cx.f67257a);
                        }
                        if (C19984cx.f67257a.f67288z.size() > 0) {
                            C19984cx.f67257a.m56787l();
                        }
                    }
                } catch (Exception unused) {
                    return;
                }
            }
        }

        public /* synthetic */ c(byte b14) {
            this();
        }
    }

    public C19984cx() {
        String strOptString;
        String strOptString2;
        this.f67273k = 0;
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        this.f67268f = c19985cyM56806a;
        if (c19985cyM56806a.m56817c()) {
            C19973cm c19973cmM56820f = c19985cyM56806a.m56820f();
            strOptString = c19973cmM56820f.optString("mobile_rl_url");
            strOptString2 = c19973cmM56820f.optString("mobile_hash_check_url");
        } else {
            strOptString = "";
            strOptString2 = "";
        }
        C20013dy c20013dy = new C20013dy(f67258b, strOptString, strOptString2);
        this.f67270h = c20013dy;
        this.f67267e = m56759b(true);
        C19974cn c19974cn = new C19974cn(m56759b(false), c20013dy);
        this.f67286x = c19974cn;
        this.f67269g = new C19977cq(this);
        if (c19974cn.f67162a) {
            this.f67273k = 0;
            m56788m();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bc  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.graphics.Bitmap m56756b(android.graphics.drawable.Drawable r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19984cx.m56756b(android.graphics.drawable.Drawable, android.view.View):android.graphics.Bitmap");
    }

    @NonNull
    /* renamed from: c */
    private static Canvas m56764c(Drawable drawable) {
        return ((drawable instanceof C19921aq) && ((C19921aq) drawable).m56315e()) ? new Canvas() : new C19920ap();
    }

    /* renamed from: d */
    public static C19984cx m56770d() {
        if (C20020ed.m57232b(f67258b)) {
            C19985cy c19985cyM56806a = C19985cy.m56806a();
            if (c19985cyM56806a.m56816b()) {
                f67258b = c19985cyM56806a.m56819e().m57148d();
            }
        }
        if (f67257a == null) {
            C19984cx c19984cx = new C19984cx();
            f67257a = c19984cx;
            c19984cx.f67287y = Collections.newSetFromMap(new ConcurrentHashMap());
            C19984cx c19984cx2 = f67257a;
            c19984cx2.f67276n = 32;
            try {
                Handler handler = C20383s.f69826n;
                try {
                    c19984cx2.f67284v = new WeakReference<>((LruCache) C19905aa.m56164a(C20383s.class.getMethod("get", null).invoke(null, null), "cache", "cache"));
                } catch (Exception unused) {
                    c19984cx2.f67285w = new WeakReference<>((Map) C19905aa.m56164a(C20383s.class.getMethod("with", Context.class).invoke(null, c19984cx2.f67268f.m56826l()), "cache", "map"));
                }
            } catch (Exception unused2) {
                c19984cx2.f67284v = new WeakReference<>(null);
                c19984cx2.f67281s = false;
            }
            C19984cx c19984cx3 = f67257a;
            try {
                Context contextM56826l = c19984cx3.f67268f.m56826l();
                c19984cx3.f67283u = contextM56826l.getResources().getIdentifier("glide_custom_view_target_tag", "id", c19984cx3.f67268f.m56827m().mo56577j());
            } catch (Exception unused3) {
            }
            f67257a.f67288z = Collections.newSetFromMap(new ConcurrentHashMap());
            f67257a.f67261A = Collections.newSetFromMap(new ConcurrentHashMap());
            f67257a.f67262B = new ArrayList();
            f67257a.f67264D = new ConcurrentHashMap();
            f67257a.f67265E = new ArrayList();
            f67257a.f67266F = new ArrayList();
        }
        return f67257a;
    }

    /* renamed from: e */
    public static String m56774e(String str) {
        try {
            if (C20020ed.m57232b(str) || !b.m56805a(str)) {
                return str;
            }
            String[] strArrSplit = str.split("[/\\.]");
            return strArrSplit.length > 1 ? strArrSplit[strArrSplit.length - 2] : str;
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m56787l() {
        final HashSet hashSet = new HashSet(this.f67288z);
        final JSONArray jSONArray = new JSONArray();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            jSONArray.put(Long.toString(((a) it.next()).f67314c));
        }
        this.f67288z.clear();
        if (jSONArray.length() > 0) {
            new RunnableC19976cp(this.f67270h.m57165a(), new InterfaceC20018eb<RunnableC19976cp.a>() { // from class: com.quantummetric.instrument.internal.cx.4
                @Override // com.quantummetric.instrument.internal.InterfaceC20018eb
                /* renamed from: a */
                public final /* synthetic */ void mo56291a(RunnableC19976cp.a aVar) throws NumberFormatException {
                    a aVar2;
                    RunnableC19976cp.a aVar3 = aVar;
                    for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                        try {
                            String str = (String) jSONArray.get(i14);
                            Set set = hashSet;
                            long j14 = Long.parseLong(str);
                            Iterator it4 = set.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    aVar2 = (a) it4.next();
                                    if (aVar2.f67314c == j14) {
                                        break;
                                    }
                                } else {
                                    aVar2 = null;
                                    break;
                                }
                            }
                            if (aVar3.f67181b.contains(str)) {
                                C19984cx.m56746a(C19984cx.this, aVar2.f67314c, C19984cx.this.f67270h.m57166a(Long.valueOf(aVar2.f67314c)), aVar2.f67313b ? "image/png" : "image/jpeg", aVar2.f67312a, true);
                            } else {
                                C19984cx.m56745a(C19984cx.this, aVar2.f67314c);
                            }
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
            }).m56684a("POST").m56686b(jSONArray.toString()).m56687b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m56788m() {
        C19974cn c19974cn = this.f67286x;
        if (c19974cn != null) {
            synchronized (c19974cn) {
                try {
                    if (this.f67273k < this.f67286x.m56673c()) {
                        this.f67273k = this.f67286x.m56673c();
                        C20020ed.m57244d(m56766c(false), this.f67286x.toString());
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long m56789a(android.graphics.Bitmap r6) {
        /*
            r5 = this;
            java.lang.System.currentTimeMillis()
            r0 = 0
            if (r6 == 0) goto L78
            boolean r2 = r6.isRecycled()
            if (r2 == 0) goto Le
            goto L78
        Le:
            int r2 = r6.getWidth()
            int r3 = r5.f67276n
            r4 = 0
            if (r2 <= r3) goto L50
            int r2 = r6.getHeight()
            int r3 = r5.f67276n
            if (r2 <= r3) goto L50
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createScaledBitmap(r6, r3, r3, r4)
            boolean r5 = r5.m56761b(r6)
            if (r5 == 0) goto L2a
            return r0
        L2a:
            android.graphics.ColorMatrix r5 = new android.graphics.ColorMatrix
            r5.<init>()
            r0 = 0
            r5.setSaturation(r0)
            android.graphics.ColorMatrixColorFilter r1 = new android.graphics.ColorMatrixColorFilter
            r1.<init>(r5)
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
            r2 = 1
            android.graphics.Bitmap r6 = r6.copy(r5, r2)
            android.graphics.Paint r5 = new android.graphics.Paint
            r5.<init>()
            r5.setColorFilter(r1)
            android.graphics.Canvas r1 = new android.graphics.Canvas
            r1.<init>(r6)
            r1.drawBitmap(r6, r0, r0, r5)
            goto L57
        L50:
            boolean r5 = r5.m56761b(r6)
            if (r5 == 0) goto L57
            return r0
        L57:
            int r5 = r6.getAllocationByteCount()
            java.nio.ByteBuffer r5 = java.nio.ByteBuffer.allocate(r5)
            r6.copyPixelsToBuffer(r5)
            byte[] r5 = r5.array()
            com.quantummetric.instrument.internal.cr r6 = new com.quantummetric.instrument.internal.cr
            r6.<init>()
            int r0 = r5.length
            r6.update(r5, r4, r0)
            long r5 = r6.getValue()
            long r5 = java.lang.Math.abs(r5)
            return r5
        L78:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19984cx.m56789a(android.graphics.Bitmap):long");
    }

    /* renamed from: g */
    public final void m56802g() {
        try {
            c cVar = this.f67274l;
            if (cVar != null) {
                cVar.f67315a = true;
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private Bitmap m56738a(Drawable drawable, View view) {
        if (drawable != null) {
            try {
                if (drawable instanceof BitmapDrawable) {
                    return ((BitmapDrawable) drawable).getBitmap();
                }
                if (C20029j.m57327a(drawable)) {
                    return ((RoundedBitmapDrawable) drawable).m16541a();
                }
                if (drawable instanceof C19919ao) {
                    Bitmap bitmapM56308a = drawable instanceof C19918an ? ((C19918an) drawable).m56308a() : null;
                    if (bitmapM56308a != null) {
                        return bitmapM56308a;
                    }
                } else if (!(drawable instanceof LayerDrawable) && !(drawable instanceof StateListDrawable) && !(drawable instanceof NinePatchDrawable) && !m56751a(drawable) && !C20029j.m57332b(drawable) && !(drawable instanceof Animatable) && !C20029j.m57337c(drawable)) {
                    if (drawable != drawable.getCurrent()) {
                        return m56738a(drawable.getCurrent(), view);
                    }
                }
                return m56756b(drawable, view);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: b */
    private Drawable m56757b(Drawable drawable) {
        Drawable drawableM56757b;
        if (drawable != null) {
            try {
                if (drawable instanceof StateListDrawable) {
                    Drawable current = drawable.getCurrent();
                    if (current != null && (drawableM56757b = m56757b(current)) != null) {
                        return drawableM56757b;
                    }
                } else if (drawable instanceof LayerDrawable) {
                    if ((drawable instanceof TransitionDrawable) || (drawable instanceof RippleDrawable) || C20020ed.m57212a(drawable)) {
                        return C20020ed.m57191a((LayerDrawable) drawable);
                    }
                } else if (drawable instanceof DrawableWrapper) {
                    return ((DrawableWrapper) drawable).getDrawable();
                }
            } catch (Throwable unused) {
            }
        }
        return drawable;
    }

    /* renamed from: c */
    private String m56765c(View view) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (!view.getClass().getSimpleName().equals("ReactImageView")) {
            return "";
        }
        try {
            Field declaredField = view.getClass().getDeclaredField("mImageSource");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(view);
            String str = (String) obj.getClass().getDeclaredMethod("getSource", null).invoke(obj, null);
            return m56780g(str) ? str : "";
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: f */
    public static void m56778f() {
        C19984cx c19984cx = f67257a;
        if (c19984cx != null) {
            c19984cx.m56803h();
        }
    }

    /* renamed from: g */
    public static /* synthetic */ void m56779g(C19984cx c19984cx) {
        JSONObject jSONObject = c19984cx.f67267e;
        if (jSONObject != null) {
            synchronized (jSONObject) {
                c19984cx.f67271i = c19984cx.f67267e.length();
                C20020ed.m57244d(c19984cx.m56766c(true), c19984cx.f67267e.toString());
            }
        }
    }

    /* renamed from: j */
    public static /* synthetic */ boolean m56784j() {
        int i14 = f67259c;
        return i14 == 100 || ((float) i14) > C20020ed.m57242d();
    }

    /* renamed from: h */
    public final void m56803h() {
        if (!C19985cy.m56806a().m56816b() || f67257a == null) {
            return;
        }
        try {
            c cVar = this.f67274l;
            if (cVar != null && cVar.isAlive()) {
                this.f67274l.f67315a = true;
            }
            c cVar2 = new c((byte) 0);
            this.f67274l = cVar2;
            cVar2.start();
        } catch (Exception unused) {
        }
    }

    /* renamed from: i */
    public final StringBuilder m56804i() {
        StringBuilder sb4 = new StringBuilder();
        try {
            synchronized (this.f67286x) {
                sb4.append((CharSequence) this.f67286x.m56671b());
            }
            return sb4;
        } catch (Exception unused) {
            return sb4;
        }
    }

    /* renamed from: b */
    private String m56758b(View view) {
        Object objM56164a;
        try {
            int i14 = this.f67283u;
            Object tag = i14 > 0 ? view.getTag(i14) : null;
            if (tag == null) {
                tag = view.getTag();
            }
            if (tag == null || !tag.getClass().getSimpleName().contains("SingleRequest") || (objM56164a = C19905aa.m56164a(tag, "model")) == null) {
                return "";
            }
            String string = objM56164a.toString();
            String[] strArrSplit = string.split("url=");
            if (strArrSplit.length > 1) {
                string = strArrSplit[1];
            }
            return m56780g(string) ? string : "";
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: c */
    private String m56766c(boolean z14) {
        String strM56884a = z14 ? C19994df.m56884a(f67258b) : C19994df.m56887c(f67258b);
        if (C20020ed.m57232b(this.f67270h.f67753a)) {
            return strM56884a;
        }
        return strM56884a + FlightsConstants.MINUS_OPERATOR + Math.abs(C20020ed.m57189a((CharSequence) this.f67270h.f67753a));
    }

    /* renamed from: d */
    private boolean m56772d(View view) throws Resources.NotFoundException {
        boolean z14 = this.f67277o;
        if (z14 && !this.f67266F.isEmpty()) {
            if (!C20020ed.m57232b(C20020ed.m57195a(view))) {
                return !this.f67266F.contains(r3);
            }
        }
        return z14;
    }

    /* renamed from: e */
    public static boolean m56776e() {
        return f67257a != null;
    }

    /* renamed from: g */
    private boolean m56780g(String str) {
        boolean z14 = !C20020ed.m57232b(str) && str.contains("http");
        if (z14 && this.f67262B.size() > 0) {
            Iterator<String> it = this.f67262B.iterator();
            while (it.hasNext()) {
                boolean zM57214a = C20020ed.m57214a(str, it.next());
                boolean z15 = !zM57214a;
                if (zM57214a) {
                    return z15;
                }
                z14 = z15;
            }
        }
        return z14;
    }

    /* renamed from: f */
    public final void m56801f(String str) {
        try {
            synchronized (this.f67286x) {
                this.f67286x.m56672b(str);
                m56788m();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private String m56740a(View view) {
        if (this.f67281s && (view instanceof ImageView) && (((ImageView) view).getDrawable() instanceof BitmapDrawable)) {
            try {
                Bitmap bitmap = ((BitmapDrawable) ((ImageView) view).getDrawable()).getBitmap();
                WeakReference<LruCache> weakReference = this.f67284v;
                if (weakReference == null || weakReference.get() == null) {
                    WeakReference<Map<String, Bitmap>> weakReference2 = this.f67285w;
                    if (weakReference2 != null && weakReference2.get() != null) {
                        for (Map.Entry<String, Bitmap> entry : this.f67285w.get().entrySet()) {
                            if (bitmap == entry.getValue()) {
                                String str = entry.getKey().split("\\n")[0];
                                return m56780g(str) ? str : "";
                            }
                        }
                    }
                } else {
                    for (Map.Entry entry2 : ((LinkedHashMap) this.f67284v.get().snapshot()).entrySet()) {
                        if (bitmap == ((Bitmap) C19905aa.m56164a(entry2.getValue(), "bitmap"))) {
                            String str2 = ((String) entry2.getKey()).split("\\n")[0];
                            return m56780g(str2) ? str2 : "";
                        }
                    }
                }
            } catch (Exception unused) {
                this.f67281s = false;
            }
        }
        return "";
    }

    /* renamed from: d */
    public static boolean m56773d(String str) {
        return b.m56805a(str);
    }

    /* renamed from: b */
    public final JSONObject m56797b() {
        return this.f67267e;
    }

    /* renamed from: b */
    private JSONObject m56759b(boolean z14) {
        String strM57253g = C20020ed.m57253g(m56766c(z14));
        if (!C20020ed.m57232b(strM57253g)) {
            try {
                JSONObject jSONObject = new JSONObject(strM57253g);
                if (!z14) {
                    this.f67273k = jSONObject.length();
                    return jSONObject;
                }
                this.f67272j = jSONObject.length();
                this.f67271i = jSONObject.length();
                return jSONObject;
            } catch (JSONException unused) {
            }
        }
        return new JSONObject();
    }

    /* renamed from: a */
    public final String m56790a(Object obj) {
        if (!this.f67282t) {
            return "";
        }
        try {
            Object objInvoke = obj.getClass().getDeclaredMethod("getRequest", null).invoke(obj, null);
            if (!C20029j.m57349f(objInvoke)) {
                return "";
            }
            String string = ((C57178i) objInvoke).getData().toString();
            return m56780g(string) ? string : "";
        } catch (Throwable unused) {
            this.f67282t = false;
            return "";
        }
    }

    /* renamed from: c */
    public final JSONObject m56799c() {
        return this.f67286x.m56668a();
    }

    /* renamed from: a */
    private static String m56741a(String str, String[] strArr, String str2) {
        if (strArr == null) {
            return "";
        }
        for (String str3 : strArr) {
            if (str3.contains(str2) && b.m56805a(str3)) {
                return str + str3;
            }
        }
        return "";
    }

    /* renamed from: b */
    public static void m56760b(int i14) {
        f67259c = i14;
    }

    /* renamed from: c */
    private static boolean m56768c(Bitmap bitmap) {
        try {
            int height = ((bitmap.getWidth() > bitmap.getHeight() ? bitmap.getHeight() : bitmap.getWidth()) / 10) - 1;
            int i14 = 0;
            int i15 = 10;
            while (i14 <= 10) {
                int i16 = i14 * height;
                if (Color.alpha(bitmap.getPixel(i16, i16)) <= 50 || Color.alpha(bitmap.getPixel(i15 * height, i16)) <= 50) {
                    return true;
                }
                i14++;
                i15--;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* renamed from: a */
    public final void m56791a() {
        this.f67269g.m56693a();
        this.f67261A.clear();
    }

    /* renamed from: b */
    public final void m56798b(String str) {
        String strM56741a;
        try {
            synchronized (this.f67286x) {
                try {
                    Context contextM56826l = this.f67268f.m56826l();
                    String strM56774e = m56774e(str);
                    if (!this.f67286x.m56670a(strM56774e) && !this.f67287y.contains(strM56774e)) {
                        AssetManager assets = contextM56826l.getResources().getAssets();
                        if (b.m56805a(strM56774e)) {
                            strM56741a = strM56774e;
                        } else {
                            strM56741a = m56741a("fonts/", assets.list("fonts"), strM56774e);
                            if (C20020ed.m57232b(strM56741a)) {
                                strM56741a = m56741a("", assets.list(""), strM56774e);
                            }
                        }
                        String str2 = "";
                        if (strM56741a.contains(".otf")) {
                            str2 = "application/x-font-opentype";
                        } else if (strM56741a.contains(".ttf")) {
                            str2 = "application/x-font-ttf";
                        } else if (strM56741a.contains(".svg")) {
                            str2 = "image/svg+xml";
                        } else if (strM56741a.contains(".woff")) {
                            str2 = "application/font-woff";
                        } else if (strM56741a.contains(".woff2")) {
                            str2 = "application/font-woff2";
                        } else if (strM56741a.contains(".eot")) {
                            str2 = "application/vnd.ms-fontobject";
                        } else if (strM56741a.contains(".sfnt")) {
                            str2 = "application/font-sfnt";
                        }
                        m56749a(!C20020ed.m57232b(str2) ? m56754a(assets, strM56741a) : null, str2, strM56774e);
                    }
                } finally {
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public final boolean m56800c(String str) {
        return this.f67287y.contains(str);
    }

    /* renamed from: a */
    public static void m56742a(int i14) {
        f67260d = i14 * 1000;
    }

    /* renamed from: b */
    private boolean m56761b(Bitmap bitmap) {
        if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
            return false;
        }
        Bitmap bitmap2 = this.f67275m;
        if (bitmap2 == null || bitmap2.getConfig() != bitmap.getConfig()) {
            int i14 = this.f67276n;
            this.f67275m = Bitmap.createBitmap(i14, i14, bitmap.getConfig());
        }
        return bitmap.sameAs((bitmap.getWidth() == this.f67276n && bitmap.getHeight() == this.f67276n) ? this.f67275m : Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static byte[] m56769c(Bitmap bitmap, boolean z14) {
        try {
            if (bitmap.isRecycled()) {
                return null;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (z14) {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            } else {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 30, byteArrayOutputStream);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m56762b(C19984cx c19984cx) {
        c19984cx.f67263C = true;
        return true;
    }

    /* renamed from: a */
    public final void m56792a(int i14, String str) {
        try {
            synchronized (this.f67286x) {
                try {
                    if (!this.f67286x.m56670a(str) && !this.f67287y.contains(str)) {
                        byte[] bArrM56755a = m56755a(this.f67268f.m56826l().getResources().openRawResource(i14));
                        String str2 = "";
                        if (bArrM56755a.length > 4) {
                            byte b14 = bArrM56755a[0];
                            if (b14 == 0 && bArrM56755a[1] == 1 && bArrM56755a[2] == 0 && bArrM56755a[3] == 0) {
                                str2 = "application/x-font-ttf";
                            } else if (b14 == 79 && bArrM56755a[1] == 84 && bArrM56755a[2] == 84 && bArrM56755a[3] == 79) {
                                str2 = "application/x-font-opentype";
                            }
                        }
                        m56749a(bArrM56755a, str2, str);
                    }
                } finally {
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m56743a(final long j14, final String str, final String str2, final byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        try {
            new RunnableC19976cp(this.f67270h.m57165a(), new InterfaceC20018eb<RunnableC19976cp.a>() { // from class: com.quantummetric.instrument.internal.cx.3

                /* renamed from: e */
                private /* synthetic */ boolean f67304e = false;

                @Override // com.quantummetric.instrument.internal.InterfaceC20018eb
                /* renamed from: a */
                public final /* synthetic */ void mo56291a(RunnableC19976cp.a aVar) {
                    try {
                        if (aVar.f67181b.length() > 2) {
                            C19984cx.m56746a(C19984cx.this, j14, str, str2, bArr, this.f67304e);
                        } else {
                            C19984cx.this.m56788m();
                        }
                    } catch (Exception unused) {
                    }
                }
            }).m56684a("POST").m56686b("[\"" + j14 + "\"]").m56687b();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m56793a(final Bitmap bitmap, C19949bq c19949bq, final InterfaceC19990db<String> interfaceC19990db) {
        final String str = c19949bq.f66811n;
        if (C19985cy.m56806a().m56834t().m57065a(c19949bq.f67042y)) {
            interfaceC19990db.mo56149a("");
        } else {
            this.f67269g.m56694a(bitmap, 0, true, new InterfaceC19990db<Long>() { // from class: com.quantummetric.instrument.internal.cx.2
                @Override // com.quantummetric.instrument.internal.InterfaceC19990db
                /* renamed from: a */
                public final /* synthetic */ void mo56149a(Long l14) {
                    Long l15 = l14;
                    try {
                        String strM57166a = C19984cx.this.f67270h.m57166a(l15);
                        boolean zM57232b = C20020ed.m57232b(strM57166a);
                        mo56149a(strM57166a);
                        if (l15.longValue() != 0) {
                            String str2 = str;
                            if ((str2 != null && str2.equals(strM57166a)) || zM57232b || C19984cx.this.f67261A.contains(l15) || !C19984cx.m56784j() || C19984cx.this.m56753a(l15)) {
                                return;
                            }
                            boolean zM56750a = C19984cx.m56750a(bitmap, false);
                            C19984cx.m56747a(C19984cx.this, new a(C19984cx.m56769c(bitmap, zM56750a), zM56750a, l15));
                        }
                    } catch (Exception unused) {
                        mo56149a("");
                    }
                }
            });
        }
    }

    /* renamed from: a */
    private void m56744a(Drawable drawable, Drawable drawable2) {
        try {
            if (drawable instanceof LayerDrawable) {
                for (int i14 = 0; i14 < ((LayerDrawable) drawable).getNumberOfLayers(); i14++) {
                    m56744a(((LayerDrawable) drawable).getDrawable(i14), ((LayerDrawable) drawable2).getDrawable(i14));
                }
            } else if (drawable instanceof StateListDrawable) {
                m56744a(((StateListDrawable) drawable).getCurrent(), ((StateListDrawable) drawable2).getCurrent());
            }
            if ((drawable instanceof GradientDrawable) && (drawable2 instanceof GradientDrawable)) {
                ((GradientDrawable) drawable2).setColor(((GradientDrawable) drawable).getColor());
                ((GradientDrawable) drawable2).setColors(((GradientDrawable) drawable).getColors());
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c0 A[Catch: Exception -> 0x01b3, TryCatch #2 {Exception -> 0x01b3, blocks: (B:3:0x0008, B:5:0x0012, B:7:0x0016, B:9:0x0028, B:11:0x0039, B:13:0x003d, B:15:0x0046, B:17:0x004f, B:19:0x0055, B:22:0x005d, B:24:0x0063, B:48:0x00c0, B:49:0x00cc, B:52:0x00d2, B:54:0x00d8, B:25:0x0070, B:27:0x0076, B:46:0x00bc, B:30:0x007d, B:32:0x0081, B:42:0x00af, B:44:0x00b3, B:34:0x008a, B:36:0x008e, B:38:0x00a2, B:40:0x00a8), top: B:126:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f1  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m56794a(com.quantummetric.instrument.internal.C19963cc r17, android.graphics.drawable.Drawable r18, final java.lang.String r19, final com.quantummetric.instrument.internal.InterfaceC19990db<java.lang.String> r20) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19984cx.m56794a(com.quantummetric.instrument.internal.cc, android.graphics.drawable.Drawable, java.lang.String, com.quantummetric.instrument.internal.cu$1):void");
    }

    /* renamed from: a */
    public static /* synthetic */ void m56745a(C19984cx c19984cx, long j14) {
        c19984cx.m56795a(Long.toString(j14));
    }

    /* renamed from: a */
    public static /* synthetic */ void m56746a(C19984cx c19984cx, final long j14, String str, String str2, byte[] bArr, final boolean z14) {
        try {
            if (bArr.length > 0) {
                RunnableC19976cp runnableC19976cp = new RunnableC19976cp(str, new InterfaceC20018eb<RunnableC19976cp.a>() { // from class: com.quantummetric.instrument.internal.cx.5
                    @Override // com.quantummetric.instrument.internal.InterfaceC20018eb
                    /* renamed from: a */
                    public final /* synthetic */ void mo56291a(RunnableC19976cp.a aVar) {
                        if (aVar.f67180a == 204) {
                            if (z14) {
                                C19984cx.m56745a(C19984cx.this, j14);
                            } else {
                                C19984cx.this.m56788m();
                            }
                        }
                    }
                });
                runnableC19976cp.m56684a("PUT");
                C20006dr c20006dr = new C20006dr();
                c20006dr.put(HttpConstants.Headers.CONTENT_TYPE, str2);
                runnableC19976cp.m56683a(c20006dr);
                runnableC19976cp.m56685a(bArr);
                runnableC19976cp.m56687b();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m56747a(C19984cx c19984cx, a aVar) {
        c19984cx.f67261A.add(Long.valueOf(aVar.f67314c));
        c19984cx.f67288z.add(aVar);
        Iterator<a> it = c19984cx.f67288z.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += it.next().f67312a.length;
        }
        if (length > 10000) {
            c19984cx.m56787l();
        }
    }

    /* renamed from: a */
    public final void m56795a(String str) {
        JSONObject jSONObject = this.f67267e;
        if (jSONObject != null) {
            try {
                synchronized (jSONObject) {
                    this.f67267e.put(str, Long.toString(System.currentTimeMillis()));
                    this.f67272j = this.f67267e.length();
                }
            } catch (JSONException unused) {
            }
        }
    }

    /* renamed from: a */
    public final void m56796a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f67277o = jSONObject.optBoolean("scaling_enable", this.f67277o);
            this.f67278p = jSONObject.optInt("h_limit", this.f67278p);
            this.f67279q = jSONObject.optLong("reupload_images_before", this.f67279q);
            boolean zOptBoolean = jSONObject.optBoolean("block_image_intercept", this.f67280r);
            this.f67280r = zOptBoolean;
            this.f67281s = !zOptBoolean;
            this.f67282t = !zOptBoolean;
            this.f67262B = C19973cm.m56649a(jSONObject, "intercept_url_blacklist");
            this.f67265E = C19973cm.m56649a(jSONObject, "save_url_for_id");
            this.f67266F = C19973cm.m56649a(jSONObject, "disable_scaling_list");
            try {
                this.f67263C = false;
                this.f67264D.clear();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("predefined_urls");
                if (jSONArrayOptJSONArray != null) {
                    for (int i14 = 0; i14 < jSONArrayOptJSONArray.length(); i14++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i14);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString("id");
                            String strOptString2 = jSONObjectOptJSONObject.optString("url");
                            if (!C20020ed.m57232b(strOptString)) {
                                this.f67263C = true;
                                this.f67264D.put(strOptString, strOptString2);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m56748a(boolean z14) {
        if (z14 || C20020ed.m57254g()) {
            return;
        }
        f67259c = 0;
    }

    /* renamed from: a */
    private void m56749a(byte[] bArr, String str, String str2) throws JSONException {
        long jAbs;
        if (bArr == null || bArr.length <= 0 || C20020ed.m57232b(str)) {
            this.f67287y.add(str2);
            jAbs = 0;
        } else {
            C19978cr c19978cr = new C19978cr();
            c19978cr.update(bArr, 0, bArr.length);
            jAbs = Math.abs(c19978cr.getValue());
        }
        if (jAbs != 0) {
            JSONObject jSONObjectM56669a = this.f67286x.m56669a(str2, jAbs);
            String strM57166a = this.f67270h.m57166a(Long.valueOf(jAbs));
            C19989da.m56855a(this.f67286x.m56667a(jSONObjectM56669a));
            m56743a(jAbs, strM57166a, str, bArr);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m56750a(Bitmap bitmap, boolean z14) {
        int byteCount = bitmap.getByteCount();
        return byteCount < f67260d || ((byteCount <= f67260d || z14 || !bitmap.hasAlpha()) ? false : m56768c(bitmap));
    }

    /* renamed from: a */
    public static boolean m56751a(Drawable drawable) {
        if (drawable == null || (drawable instanceof BitmapDrawable)) {
            return false;
        }
        boolean z14 = drawable instanceof VectorDrawable;
        if (z14) {
            return z14;
        }
        String name = drawable.getClass().getName();
        return name.contains("VectorDrawable") || name.contains("androidx.vectordrawable");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m56753a(Long l14) {
        try {
            JSONObject jSONObject = this.f67267e;
            if (jSONObject == null) {
                return false;
            }
            synchronized (jSONObject) {
                long jOptLong = this.f67267e.optLong(Long.toString(l14.longValue()));
                if (jOptLong == 0 || jOptLong <= this.f67279q) {
                    return false;
                }
                this.f67267e.put(Long.toString(l14.longValue()), System.currentTimeMillis());
                return true;
            }
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    private static byte[] m56754a(AssetManager assetManager, String str) {
        if (C20020ed.m57232b(str)) {
            return null;
        }
        try {
            return m56755a(assetManager.open(str));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m56755a(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[0];
        try {
            byte[] bArr2 = new byte[inputStream.available()];
            inputStream.read(bArr2);
            return bArr2;
        } catch (Exception unused) {
            return bArr;
        } finally {
            inputStream.close();
        }
    }
}
