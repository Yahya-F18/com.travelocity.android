package p052c3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.collection.C1738a0;
import p034b3.C5936e;
import p034b3.C5939h;
import p334j3.C36088g;

/* compiled from: TypefaceCompat.java */
/* renamed from: c3.f */
/* loaded from: classes.dex */
public class C7445f {

    /* renamed from: a */
    public static final C7447h f38461a = new C7446g();

    /* renamed from: b */
    public static final C1738a0<String, Typeface> f38462b = new C1738a0<>(16);

    /* compiled from: TypefaceCompat.java */
    /* renamed from: c3.f$a */
    public static class a extends C36088g.c {

        /* renamed from: a */
        public C5939h.e f38463a;

        public a(C5939h.e eVar) {
            this.f38463a = eVar;
        }

        @Override // p334j3.C36088g.c
        /* renamed from: a */
        public void mo31314a(int i14) {
            C5939h.e eVar = this.f38463a;
            if (eVar != null) {
                eVar.mo5784f(i14);
            }
        }

        @Override // p334j3.C36088g.c
        /* renamed from: b */
        public void mo31315b(@NonNull Typeface typeface) {
            C5939h.e eVar = this.f38463a;
            if (eVar != null) {
                eVar.mo5785g(typeface);
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public static Typeface m31307a(@NonNull Context context, Typeface typeface, int i14) {
        if (context != null) {
            return Typeface.create(typeface, i14);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    /* renamed from: b */
    public static Typeface m31308b(@NonNull Context context, CancellationSignal cancellationSignal, @NonNull C36088g.b[] bVarArr, int i14) {
        return f38461a.mo31318b(context, cancellationSignal, bVarArr, i14);
    }

    /* renamed from: c */
    public static Typeface m31309c(@NonNull Context context, @NonNull C5936e.b bVar, @NonNull Resources resources, int i14, String str, int i15, int i16, C5939h.e eVar, Handler handler, boolean z14) {
        Typeface typefaceMo31317a;
        if (bVar instanceof C5936e.e) {
            C5936e.e eVar2 = (C5936e.e) bVar;
            Typeface typefaceM31313g = m31313g(eVar2.m26610c());
            if (typefaceM31313g != null) {
                if (eVar != null) {
                    eVar.m26641d(typefaceM31313g, handler);
                }
                return typefaceM31313g;
            }
            typefaceMo31317a = C36088g.m107989c(context, eVar2.m26609b(), i16, !z14 ? eVar != null : eVar2.m26608a() != 0, z14 ? eVar2.m26611d() : -1, C5939h.e.m26639e(handler), new a(eVar));
        } else {
            typefaceMo31317a = f38461a.mo31317a(context, (C5936e.c) bVar, resources, i16);
            if (eVar != null) {
                if (typefaceMo31317a != null) {
                    eVar.m26641d(typefaceMo31317a, handler);
                } else {
                    eVar.m26640c(-3, handler);
                }
            }
        }
        if (typefaceMo31317a != null) {
            f38462b.put(m31311e(resources, i14, str, i15, i16), typefaceMo31317a);
        }
        return typefaceMo31317a;
    }

    /* renamed from: d */
    public static Typeface m31310d(@NonNull Context context, @NonNull Resources resources, int i14, String str, int i15, int i16) {
        Typeface typefaceMo31319c = f38461a.mo31319c(context, resources, i14, str, i16);
        if (typefaceMo31319c != null) {
            f38462b.put(m31311e(resources, i14, str, i15, i16), typefaceMo31319c);
        }
        return typefaceMo31319c;
    }

    /* renamed from: e */
    public static String m31311e(Resources resources, int i14, String str, int i15, int i16) {
        return resources.getResourcePackageName(i14) + '-' + str + '-' + i15 + '-' + i14 + '-' + i16;
    }

    /* renamed from: f */
    public static Typeface m31312f(@NonNull Resources resources, int i14, String str, int i15, int i16) {
        return f38462b.get(m31311e(resources, i14, str, i15, i16));
    }

    /* renamed from: g */
    public static Typeface m31313g(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }
}
