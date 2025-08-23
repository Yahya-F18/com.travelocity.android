package bo3;

import androidx.annotation.NonNull;
import ao3.InterfaceC5019a;
import ao3.InterfaceC5020b;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import zn3.InterfaceC88075a;
import zn3.InterfaceC88078d;
import zn3.InterfaceC88079e;
import zn3.InterfaceC88080f;
import zn3.InterfaceC88081g;

/* compiled from: JsonDataEncoderBuilder.java */
/* renamed from: bo3.d */
/* loaded from: classes10.dex */
public final class C6798d implements InterfaceC5020b<C6798d> {

    /* renamed from: e */
    public static final InterfaceC88078d<Object> f35559e = new InterfaceC88078d() { // from class: bo3.a
        @Override // zn3.InterfaceC88076b
        /* renamed from: a */
        public final void mo29328a(Object obj, InterfaceC88079e interfaceC88079e) {
            C6798d.m29330c(obj, interfaceC88079e);
        }
    };

    /* renamed from: f */
    public static final InterfaceC88080f<String> f35560f = new InterfaceC88080f() { // from class: bo3.b
        @Override // zn3.InterfaceC88076b
        /* renamed from: a */
        public final void mo29328a(Object obj, InterfaceC88081g interfaceC88081g) throws IOException {
            interfaceC88081g.mo29349f((String) obj);
        }
    };

    /* renamed from: g */
    public static final InterfaceC88080f<Boolean> f35561g = new InterfaceC88080f() { // from class: bo3.c
        @Override // zn3.InterfaceC88076b
        /* renamed from: a */
        public final void mo29328a(Object obj, InterfaceC88081g interfaceC88081g) throws IOException {
            interfaceC88081g.mo29350g(((Boolean) obj).booleanValue());
        }
    };

    /* renamed from: h */
    public static final b f35562h = new b(null);

    /* renamed from: a */
    public final Map<Class<?>, InterfaceC88078d<?>> f35563a = new HashMap();

    /* renamed from: b */
    public final Map<Class<?>, InterfaceC88080f<?>> f35564b = new HashMap();

    /* renamed from: c */
    public InterfaceC88078d<Object> f35565c = f35559e;

    /* renamed from: d */
    public boolean f35566d = false;

    /* compiled from: JsonDataEncoderBuilder.java */
    /* renamed from: bo3.d$a */
    public class a implements InterfaceC88075a {
        public a() {
        }

        @Override // zn3.InterfaceC88075a
        /* renamed from: a */
        public void mo29341a(@NonNull Object obj, @NonNull Writer writer) throws IOException {
            C6799e c6799e = new C6799e(writer, C6798d.this.f35563a, C6798d.this.f35564b, C6798d.this.f35565c, C6798d.this.f35566d);
            c6799e.m29354k(obj, false);
            c6799e.m29364u();
        }

        @Override // zn3.InterfaceC88075a
        /* renamed from: b */
        public String mo29342b(@NonNull Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                mo29341a(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    /* compiled from: JsonDataEncoderBuilder.java */
    /* renamed from: bo3.d$b */
    public static final class b implements InterfaceC88080f<Date> {

        /* renamed from: a */
        public static final DateFormat f35568a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f35568a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        public b() {
        }

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(@NonNull Date date, @NonNull InterfaceC88081g interfaceC88081g) throws IOException {
            interfaceC88081g.mo29349f(f35568a.format(date));
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    public C6798d() {
        m29340m(String.class, f35560f);
        m29340m(Boolean.class, f35561g);
        m29340m(Date.class, f35562h);
    }

    /* renamed from: c */
    public static /* synthetic */ void m29330c(Object obj, InterfaceC88079e interfaceC88079e) {
        throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    @NonNull
    /* renamed from: i */
    public InterfaceC88075a m29336i() {
        return new a();
    }

    @NonNull
    /* renamed from: j */
    public C6798d m29337j(@NonNull InterfaceC5019a interfaceC5019a) {
        interfaceC5019a.mo23759a(this);
        return this;
    }

    @NonNull
    /* renamed from: k */
    public C6798d m29338k(boolean z14) {
        this.f35566d = z14;
        return this;
    }

    @Override // ao3.InterfaceC5020b
    @NonNull
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public <T> C6798d mo23760a(@NonNull Class<T> cls, @NonNull InterfaceC88078d<? super T> interfaceC88078d) {
        this.f35563a.put(cls, interfaceC88078d);
        this.f35564b.remove(cls);
        return this;
    }

    @NonNull
    /* renamed from: m */
    public <T> C6798d m29340m(@NonNull Class<T> cls, @NonNull InterfaceC88080f<? super T> interfaceC88080f) {
        this.f35564b.put(cls, interfaceC88080f);
        this.f35563a.remove(cls);
        return this;
    }
}
