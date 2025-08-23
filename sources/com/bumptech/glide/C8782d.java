package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C8780b;
import ee0.C24620k;
import fe0.InterfaceC27039b;
import java.util.List;
import java.util.Map;
import te0.C72488g;
import te0.InterfaceC72487f;
import ue0.AbstractC75552i;
import ue0.C75549f;
import xe0.C82582f;

/* compiled from: GlideContext.java */
/* renamed from: com.bumptech.glide.d */
/* loaded from: classes17.dex */
public class C8782d extends ContextWrapper {

    /* renamed from: k */
    public static final AbstractC8790k<?, ?> f43998k = new C8779a();

    /* renamed from: a */
    public final InterfaceC27039b f43999a;

    /* renamed from: b */
    public final C82582f.b<Registry> f44000b;

    /* renamed from: c */
    public final C75549f f44001c;

    /* renamed from: d */
    public final ComponentCallbacks2C8780b.a f44002d;

    /* renamed from: e */
    public final List<InterfaceC72487f<Object>> f44003e;

    /* renamed from: f */
    public final Map<Class<?>, AbstractC8790k<?, ?>> f44004f;

    /* renamed from: g */
    public final C24620k f44005g;

    /* renamed from: h */
    public final C8783e f44006h;

    /* renamed from: i */
    public final int f44007i;

    /* renamed from: j */
    public C72488g f44008j;

    public C8782d(@NonNull Context context, @NonNull InterfaceC27039b interfaceC27039b, @NonNull C82582f.b<Registry> bVar, @NonNull C75549f c75549f, @NonNull ComponentCallbacks2C8780b.a aVar, @NonNull Map<Class<?>, AbstractC8790k<?, ?>> map, @NonNull List<InterfaceC72487f<Object>> list, @NonNull C24620k c24620k, @NonNull C8783e c8783e, int i14) {
        super(context.getApplicationContext());
        this.f43999a = interfaceC27039b;
        this.f44001c = c75549f;
        this.f44002d = aVar;
        this.f44003e = list;
        this.f44004f = map;
        this.f44005g = c24620k;
        this.f44006h = c8783e;
        this.f44007i = i14;
        this.f44000b = C82582f.m260860a(bVar);
    }

    @NonNull
    /* renamed from: a */
    public <X> AbstractC75552i<ImageView, X> m35178a(@NonNull ImageView imageView, @NonNull Class<X> cls) {
        return this.f44001c.m236766a(imageView, cls);
    }

    @NonNull
    /* renamed from: b */
    public InterfaceC27039b m35179b() {
        return this.f43999a;
    }

    /* renamed from: c */
    public List<InterfaceC72487f<Object>> m35180c() {
        return this.f44003e;
    }

    /* renamed from: d */
    public synchronized C72488g m35181d() {
        try {
            if (this.f44008j == null) {
                this.f44008j = this.f44002d.build().m226544O();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return this.f44008j;
    }

    @NonNull
    /* renamed from: e */
    public <T> AbstractC8790k<?, T> m35182e(@NonNull Class<T> cls) {
        AbstractC8790k<?, T> abstractC8790k = (AbstractC8790k) this.f44004f.get(cls);
        if (abstractC8790k == null) {
            for (Map.Entry<Class<?>, AbstractC8790k<?, ?>> entry : this.f44004f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    abstractC8790k = (AbstractC8790k) entry.getValue();
                }
            }
        }
        return abstractC8790k == null ? (AbstractC8790k<?, T>) f43998k : abstractC8790k;
    }

    @NonNull
    /* renamed from: f */
    public C24620k m35183f() {
        return this.f44005g;
    }

    /* renamed from: g */
    public C8783e m35184g() {
        return this.f44006h;
    }

    /* renamed from: h */
    public int m35185h() {
        return this.f44007i;
    }

    @NonNull
    /* renamed from: i */
    public Registry m35186i() {
        return this.f44000b.get();
    }
}
