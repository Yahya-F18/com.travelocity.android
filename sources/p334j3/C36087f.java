package p334j3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.annotation.NonNull;
import androidx.collection.C1738a0;
import androidx.collection.C1739a1;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p052c3.C7445f;
import p334j3.C36088g;
import p397l3.InterfaceC42819b;

/* compiled from: FontRequestWorker.java */
/* renamed from: j3.f */
/* loaded from: classes.dex */
public class C36087f {

    /* renamed from: a */
    public static final C1738a0<String, Typeface> f138379a = new C1738a0<>(16);

    /* renamed from: b */
    public static final ExecutorService f138380b = C36089h.m107999a("fonts-androidx", 10, Constants.LX_LAST_PAGE_INDEX);

    /* renamed from: c */
    public static final Object f138381c = new Object();

    /* renamed from: d */
    public static final C1739a1<String, ArrayList<InterfaceC42819b<e>>> f138382d = new C1739a1<>();

    /* compiled from: FontRequestWorker.java */
    /* renamed from: j3.f$a */
    public class a implements Callable<e> {

        /* renamed from: d */
        public final /* synthetic */ String f138383d;

        /* renamed from: e */
        public final /* synthetic */ Context f138384e;

        /* renamed from: f */
        public final /* synthetic */ C36086e f138385f;

        /* renamed from: g */
        public final /* synthetic */ int f138386g;

        public a(String str, Context context, C36086e c36086e, int i14) {
            this.f138383d = str;
            this.f138384e = context;
            this.f138385f = c36086e;
            this.f138386g = i14;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return C36087f.m107979c(this.f138383d, this.f138384e, this.f138385f, this.f138386g);
        }
    }

    /* compiled from: FontRequestWorker.java */
    /* renamed from: j3.f$b */
    public class b implements InterfaceC42819b<e> {

        /* renamed from: a */
        public final /* synthetic */ C36082a f138387a;

        public b(C36082a c36082a) {
            this.f138387a = c36082a;
        }

        @Override // p397l3.InterfaceC42819b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f138387a.m107958b(eVar);
        }
    }

    /* compiled from: FontRequestWorker.java */
    /* renamed from: j3.f$c */
    public class c implements Callable<e> {

        /* renamed from: d */
        public final /* synthetic */ String f138388d;

        /* renamed from: e */
        public final /* synthetic */ Context f138389e;

        /* renamed from: f */
        public final /* synthetic */ C36086e f138390f;

        /* renamed from: g */
        public final /* synthetic */ int f138391g;

        public c(String str, Context context, C36086e c36086e, int i14) {
            this.f138388d = str;
            this.f138389e = context;
            this.f138390f = c36086e;
            this.f138391g = i14;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return C36087f.m107979c(this.f138388d, this.f138389e, this.f138390f, this.f138391g);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* compiled from: FontRequestWorker.java */
    /* renamed from: j3.f$d */
    public class d implements InterfaceC42819b<e> {

        /* renamed from: a */
        public final /* synthetic */ String f138392a;

        public d(String str) {
            this.f138392a = str;
        }

        @Override // p397l3.InterfaceC42819b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (C36087f.f138381c) {
                try {
                    C1739a1<String, ArrayList<InterfaceC42819b<e>>> c1739a1 = C36087f.f138382d;
                    ArrayList<InterfaceC42819b<e>> arrayList = c1739a1.get(this.f138392a);
                    if (arrayList == null) {
                        return;
                    }
                    c1739a1.remove(this.f138392a);
                    for (int i14 = 0; i14 < arrayList.size(); i14++) {
                        arrayList.get(i14).accept(eVar);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* renamed from: a */
    public static String m107977a(@NonNull C36086e c36086e, int i14) {
        return c36086e.m107973d() + FlightsConstants.MINUS_OPERATOR + i14;
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: b */
    public static int m107978b(@NonNull C36088g.a aVar) {
        int i14 = 1;
        if (aVar.m107992c() != 0) {
            return aVar.m107992c() != 1 ? -3 : -2;
        }
        C36088g.b[] bVarArrM107991b = aVar.m107991b();
        if (bVarArrM107991b != null && bVarArrM107991b.length != 0) {
            i14 = 0;
            for (C36088g.b bVar : bVarArrM107991b) {
                int iM107994b = bVar.m107994b();
                if (iM107994b != 0) {
                    if (iM107994b < 0) {
                        return -3;
                    }
                    return iM107994b;
                }
            }
        }
        return i14;
    }

    @NonNull
    /* renamed from: c */
    public static e m107979c(@NonNull String str, @NonNull Context context, @NonNull C36086e c36086e, int i14) {
        C1738a0<String, Typeface> c1738a0 = f138379a;
        Typeface typeface = c1738a0.get(str);
        if (typeface != null) {
            return new e(typeface);
        }
        try {
            C36088g.a aVarM107965e = C36085d.m107965e(context, c36086e, null);
            int iM107978b = m107978b(aVarM107965e);
            if (iM107978b != 0) {
                return new e(iM107978b);
            }
            Typeface typefaceM31308b = C7445f.m31308b(context, null, aVarM107965e.m107991b(), i14);
            if (typefaceM31308b == null) {
                return new e(-3);
            }
            c1738a0.put(str, typefaceM31308b);
            return new e(typefaceM31308b);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        }
    }

    /* renamed from: d */
    public static Typeface m107980d(@NonNull Context context, @NonNull C36086e c36086e, int i14, Executor executor, @NonNull C36082a c36082a) {
        String strM107977a = m107977a(c36086e, i14);
        Typeface typeface = f138379a.get(strM107977a);
        if (typeface != null) {
            c36082a.m107958b(new e(typeface));
            return typeface;
        }
        b bVar = new b(c36082a);
        synchronized (f138381c) {
            try {
                C1739a1<String, ArrayList<InterfaceC42819b<e>>> c1739a1 = f138382d;
                ArrayList<InterfaceC42819b<e>> arrayList = c1739a1.get(strM107977a);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList<InterfaceC42819b<e>> arrayList2 = new ArrayList<>();
                arrayList2.add(bVar);
                c1739a1.put(strM107977a, arrayList2);
                c cVar = new c(strM107977a, context, c36086e, i14);
                if (executor == null) {
                    executor = f138380b;
                }
                C36089h.m108000b(executor, cVar, new d(strM107977a));
                return null;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: e */
    public static Typeface m107981e(@NonNull Context context, @NonNull C36086e c36086e, @NonNull C36082a c36082a, int i14, int i15) {
        String strM107977a = m107977a(c36086e, i14);
        Typeface typeface = f138379a.get(strM107977a);
        if (typeface != null) {
            c36082a.m107958b(new e(typeface));
            return typeface;
        }
        if (i15 == -1) {
            e eVarM107979c = m107979c(strM107977a, context, c36086e, i14);
            c36082a.m107958b(eVarM107979c);
            return eVarM107979c.f138393a;
        }
        try {
            e eVar = (e) C36089h.m108001c(f138380b, new a(strM107977a, context, c36086e, i14), i15);
            c36082a.m107958b(eVar);
            return eVar.f138393a;
        } catch (InterruptedException unused) {
            c36082a.m107958b(new e(-3));
            return null;
        }
    }

    /* compiled from: FontRequestWorker.java */
    /* renamed from: j3.f$e */
    public static final class e {

        /* renamed from: a */
        public final Typeface f138393a;

        /* renamed from: b */
        public final int f138394b;

        public e(int i14) {
            this.f138393a = null;
            this.f138394b = i14;
        }

        @SuppressLint({"WrongConstant"})
        /* renamed from: a */
        public boolean m107986a() {
            return this.f138394b == 0;
        }

        @SuppressLint({"WrongConstant"})
        public e(@NonNull Typeface typeface) {
            this.f138393a = typeface;
            this.f138394b = 0;
        }
    }
}
