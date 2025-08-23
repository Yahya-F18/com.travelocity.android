package com.salesforce.marketingcloud.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.media.AbstractC20200u;
import com.salesforce.marketingcloud.media.C20194o;
import com.salesforce.marketingcloud.media.C20198s;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.media.n */
/* loaded from: classes11.dex */
public class RunnableC20193n implements Runnable {

    /* renamed from: m */
    private static final String f68942m = "ImageHandler-";

    /* renamed from: n */
    private static final String f68943n = "ImageHandler-Idle";

    /* renamed from: o */
    private static final ThreadLocal<StringBuilder> f68944o = new a();

    /* renamed from: p */
    private static final AbstractC20200u f68945p = new b();

    /* renamed from: a */
    final C20194o f68946a;

    /* renamed from: b */
    final C20187h f68947b;

    /* renamed from: c */
    final String f68948c;

    /* renamed from: d */
    final AbstractC20200u f68949d;

    /* renamed from: e */
    final C20182c f68950e;

    /* renamed from: f */
    C20198s f68951f;

    /* renamed from: g */
    AbstractC20180a f68952g;

    /* renamed from: h */
    List<AbstractC20180a> f68953h;

    /* renamed from: i */
    AbstractC20200u.b f68954i;

    /* renamed from: j */
    Future<?> f68955j;

    /* renamed from: k */
    Exception f68956k;

    /* renamed from: l */
    C20194o.c f68957l;

    /* renamed from: com.salesforce.marketingcloud.media.n$a */
    public class a extends ThreadLocal<StringBuilder> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder(RunnableC20193n.f68942m);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.media.n$b */
    public class b extends AbstractC20200u {
        @Override // com.salesforce.marketingcloud.media.AbstractC20200u
        /* renamed from: a */
        public boolean mo58264a(C20198s c20198s) {
            return true;
        }

        @Override // com.salesforce.marketingcloud.media.AbstractC20200u
        /* renamed from: a */
        public void mo58263a(C20194o c20194o, C20198s c20198s, AbstractC20200u.a aVar) throws IOException {
            aVar.mo58286a(new C20190k(c20198s));
        }
    }

    /* renamed from: com.salesforce.marketingcloud.media.n$c */
    public class c implements AbstractC20200u.a {

        /* renamed from: a */
        final /* synthetic */ AtomicReference f68958a;

        /* renamed from: b */
        final /* synthetic */ CountDownLatch f68959b;

        /* renamed from: c */
        final /* synthetic */ AtomicReference f68960c;

        public c(AtomicReference atomicReference, CountDownLatch countDownLatch, AtomicReference atomicReference2) {
            this.f68958a = atomicReference;
            this.f68959b = countDownLatch;
            this.f68960c = atomicReference2;
        }

        @Override // com.salesforce.marketingcloud.media.AbstractC20200u.a
        /* renamed from: a */
        public void mo58286a(Throwable th4) {
            this.f68960c.set(th4);
            this.f68959b.countDown();
        }

        @Override // com.salesforce.marketingcloud.media.AbstractC20200u.a
        /* renamed from: a */
        public void mo58285a(AbstractC20200u.b bVar) {
            this.f68958a.set(bVar);
            this.f68959b.countDown();
        }
    }

    public RunnableC20193n(C20194o c20194o, C20187h c20187h, C20182c c20182c, AbstractC20180a abstractC20180a, AbstractC20200u abstractC20200u) {
        this.f68946a = c20194o;
        this.f68947b = c20187h;
        this.f68950e = c20182c;
        this.f68952g = abstractC20180a;
        this.f68948c = abstractC20180a.m58227c();
        this.f68951f = abstractC20180a.m58229e();
        this.f68949d = abstractC20200u;
        this.f68957l = abstractC20180a.m58228d();
    }

    /* renamed from: a */
    public void m58272a(AbstractC20180a abstractC20180a) {
        if (this.f68952g == null) {
            this.f68952g = abstractC20180a;
            return;
        }
        if (this.f68953h == null) {
            this.f68953h = new ArrayList();
        }
        this.f68953h.add(abstractC20180a);
        C20194o.c cVarM58228d = abstractC20180a.m58228d();
        if (cVarM58228d.ordinal() > this.f68957l.ordinal()) {
            this.f68957l = cVarM58228d;
        }
    }

    /* renamed from: b */
    public void m58275b(AbstractC20180a abstractC20180a) {
        if (this.f68952g == abstractC20180a) {
            this.f68952g = null;
            return;
        }
        List<AbstractC20180a> list = this.f68953h;
        if (list != null) {
            list.remove(abstractC20180a);
        }
    }

    /* renamed from: c */
    public AbstractC20180a m58276c() {
        return this.f68952g;
    }

    /* renamed from: d */
    public List<AbstractC20180a> m58277d() {
        return this.f68953h;
    }

    /* renamed from: e */
    public C20198s m58278e() {
        return this.f68951f;
    }

    /* renamed from: f */
    public Exception m58279f() {
        return this.f68956k;
    }

    /* renamed from: g */
    public C20194o m58280g() {
        return this.f68946a;
    }

    /* renamed from: h */
    public String m58281h() {
        return this.f68948c;
    }

    /* renamed from: i */
    public AbstractC20200u.b m58282i() {
        return this.f68954i;
    }

    /* renamed from: j */
    public boolean m58283j() {
        Future<?> future = this.f68955j;
        return future != null && future.isCancelled();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                m58270a(this.f68951f);
                AbstractC20200u.b bVarM58274b = m58274b();
                this.f68954i = bVarM58274b;
                if (bVarM58274b.m58347d()) {
                    C20144g.m57923a("IMAGE", "onSuccess - Loaded from: %s", this.f68954i.m58346c());
                    this.f68947b.m58257b(this);
                } else {
                    this.f68947b.m58259c(this);
                }
            } catch (Exception e14) {
                this.f68956k = e14;
                this.f68947b.m58259c(this);
            }
            Thread.currentThread().setName(f68943n);
        } catch (Throwable th4) {
            Thread.currentThread().setName(f68943n);
            throw th4;
        }
    }

    /* renamed from: a */
    public boolean m58273a() {
        List<AbstractC20180a> list;
        Future<?> future;
        return this.f68952g == null && ((list = this.f68953h) == null || list.isEmpty()) && (future = this.f68955j) != null && future.cancel(false);
    }

    /* renamed from: b */
    public AbstractC20200u.b m58274b() throws InterruptedException, IOException {
        Bitmap bitmapM58239a;
        if (C20198s.b.m58322a(this.f68951f.f68990d) && (bitmapM58239a = this.f68950e.m58239a(this.f68948c)) != null) {
            return new AbstractC20200u.b(bitmapM58239a, C20194o.b.MEMORY);
        }
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            this.f68949d.mo58263a(this.f68946a, this.f68951f, new c(atomicReference, countDownLatch, atomicReference2));
            countDownLatch.await();
            Throwable th4 = (Throwable) atomicReference2.get();
            if (th4 != null) {
                throw new RuntimeException(th4);
            }
            AbstractC20200u.b bVar = (AbstractC20200u.b) atomicReference.get();
            if (bVar.m58347d()) {
                Bitmap bitmapM58344a = bVar.m58344a();
                if (this.f68951f.m58313e()) {
                    if (this.f68951f.m58312d()) {
                        bitmapM58344a = m58271b(this.f68951f, bitmapM58344a);
                    }
                    if (this.f68951f.m58311c()) {
                        bitmapM58344a = m58268a(this.f68951f, bitmapM58344a);
                    }
                    return new AbstractC20200u.b(bitmapM58344a, bVar.m58346c());
                }
            }
            return bVar;
        } catch (InterruptedException e14) {
            throw new InterruptedIOException(e14.getMessage());
        }
    }

    /* renamed from: a */
    public static Bitmap m58268a(C20198s c20198s, Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f14 = c20198s.f68995i;
        float f15 = c20198s.f68996j;
        float f16 = width;
        float f17 = height;
        RectF rectF = new RectF(0.0f, 0.0f, f16, f17);
        RectF rectF2 = new RectF(0.0f, 0.0f, f16, f17);
        Paint paint = new Paint();
        Paint paint2 = new Paint();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        if (f15 > 0.0f) {
            paint2.setStrokeWidth(f15);
            paint2.setColor(c20198s.f68997k);
            float f18 = f15 / 2.0f;
            rectF2.inset(f18, f18);
            float fFloor = (float) Math.floor(f18);
            rectF.inset(fFloor, fFloor);
        }
        if (f14 > 0.0f) {
            canvas.drawRoundRect(rectF, f14, f14, paint);
            if (f15 > 0.0f) {
                canvas.drawRoundRect(rectF2, f14, f14, paint2);
            }
        } else {
            canvas.drawRect(rectF, paint);
            if (f15 > 0.0f) {
                canvas.drawRect(rectF2, paint2);
            }
        }
        if (bitmap == bitmapCreateBitmap) {
            return bitmap;
        }
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    /* renamed from: b */
    public static Bitmap m58271b(C20198s c20198s, Bitmap bitmap) {
        int i14;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f24;
        float f25;
        float f26;
        float f27;
        float f28;
        float f29;
        int i15;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        int i16 = 0;
        if (c20198s.m58312d()) {
            int i17 = c20198s.f68991e;
            int i18 = c20198s.f68992f;
            if (c20198s.f68993g) {
                if (i17 != 0) {
                    f26 = i17;
                    f27 = width;
                } else {
                    f26 = i18;
                    f27 = height;
                }
                float f34 = f26 / f27;
                if (i18 != 0) {
                    f28 = i18;
                    f29 = height;
                } else {
                    f28 = i17;
                    f29 = width;
                }
                float f35 = f28 / f29;
                if (f34 > f35) {
                    int iCeil = (int) Math.ceil(height * (f35 / f34));
                    f35 = i18 / iCeil;
                    i15 = (height - iCeil) / 2;
                    height = iCeil;
                } else if (f34 < f35) {
                    int iCeil2 = (int) Math.ceil(width * (f34 / f35));
                    int i19 = (width - iCeil2) / 2;
                    width = iCeil2;
                    f34 = i17 / iCeil2;
                    i15 = 0;
                    i16 = i19;
                } else {
                    i15 = 0;
                    f34 = f35;
                }
                matrix.preScale(f34, f35);
                i14 = i15;
            } else {
                if (c20198s.f68994h) {
                    if (i17 != 0) {
                        f18 = i17;
                        f19 = width;
                    } else {
                        f18 = i18;
                        f19 = height;
                    }
                    float f36 = f18 / f19;
                    if (i18 != 0) {
                        f24 = i18;
                        f25 = height;
                    } else {
                        f24 = i17;
                        f25 = width;
                    }
                    float f37 = f24 / f25;
                    if (f36 >= f37) {
                        f36 = f37;
                    }
                    matrix.preScale(f36, f36);
                } else if ((i17 != 0 || i18 != 0) && (i17 != width || i18 != height)) {
                    if (i17 != 0) {
                        f14 = i17;
                        f15 = width;
                    } else {
                        f14 = i18;
                        f15 = height;
                    }
                    float f38 = f14 / f15;
                    if (i18 != 0) {
                        f16 = i18;
                        f17 = height;
                    } else {
                        f16 = i17;
                        f17 = width;
                    }
                    matrix.preScale(f38, f16 / f17);
                }
                i14 = 0;
            }
        } else {
            i14 = 0;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i16, i14, width, height, matrix, true);
        if (bitmapCreateBitmap == bitmap) {
            return bitmap;
        }
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    /* renamed from: a */
    public static RunnableC20193n m58269a(C20194o c20194o, C20187h c20187h, C20182c c20182c, AbstractC20180a abstractC20180a) {
        C20198s c20198sM58229e = abstractC20180a.m58229e();
        List<AbstractC20200u> listM58291a = c20194o.m58291a();
        int size = listM58291a.size();
        for (int i14 = 0; i14 < size; i14++) {
            AbstractC20200u abstractC20200u = listM58291a.get(i14);
            if (abstractC20200u.mo58264a(c20198sM58229e)) {
                return new RunnableC20193n(c20194o, c20187h, c20182c, abstractC20180a, abstractC20200u);
            }
        }
        return new RunnableC20193n(c20194o, c20187h, c20182c, abstractC20180a, f68945p);
    }

    /* renamed from: a */
    public static void m58270a(C20198s c20198s) {
        String strM58310b = c20198s.m58310b();
        StringBuilder sb4 = f68944o.get();
        sb4.ensureCapacity(strM58310b.length() + 13);
        sb4.replace(13, sb4.length(), strM58310b);
        Thread.currentThread().setName(sb4.toString());
    }
}
