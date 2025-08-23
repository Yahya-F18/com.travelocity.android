package p558r;

import android.os.Handler;
import androidx.annotation.NonNull;
import com.expedia.flights.shared.FlightsConstants;
import java.util.UUID;
import java.util.concurrent.Executor;
import p590s.C66920g;
import p590s.C66922i;
import p590s.InterfaceC66915b;
import p590s.InterfaceC66916c;
import p590s.InterfaceC66917d;
import p590s.InterfaceC66919f;
import p590s.InterfaceC66924k;
import p605t.InterfaceC71249a;

/* compiled from: CameraXConfig.java */
/* renamed from: r.c */
/* loaded from: classes.dex */
public final class C63491c implements InterfaceC71249a<C63490b> {

    /* renamed from: d */
    public static final InterfaceC66917d.a<InterfaceC66916c> f253300d = InterfaceC66917d.a.m209757a("camerax.core.appConfig.cameraFactoryProvider", InterfaceC66916c.class);

    /* renamed from: e */
    public static final InterfaceC66917d.a<InterfaceC66915b> f253301e = InterfaceC66917d.a.m209757a("camerax.core.appConfig.deviceSurfaceManagerProvider", InterfaceC66915b.class);

    /* renamed from: f */
    public static final InterfaceC66917d.a<InterfaceC66924k> f253302f = InterfaceC66917d.a.m209757a("camerax.core.appConfig.useCaseConfigFactoryProvider", InterfaceC66924k.class);

    /* renamed from: g */
    public static final InterfaceC66917d.a<Executor> f253303g = InterfaceC66917d.a.m209757a("camerax.core.appConfig.cameraExecutor", Executor.class);

    /* renamed from: h */
    public static final InterfaceC66917d.a<Handler> f253304h = InterfaceC66917d.a.m209757a("camerax.core.appConfig.schedulerHandler", Handler.class);

    /* renamed from: i */
    public static final InterfaceC66917d.a<Integer> f253305i = InterfaceC66917d.a.m209757a("camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE);

    /* renamed from: j */
    public static final InterfaceC66917d.a<C63489a> f253306j = InterfaceC66917d.a.m209757a("camerax.core.appConfig.availableCamerasLimiter", C63489a.class);

    /* renamed from: c */
    public final C66922i f253307c;

    /* compiled from: CameraXConfig.java */
    /* renamed from: r.c$a */
    public static final class a {

        /* renamed from: a */
        public final C66920g f253308a;

        public a() {
            this(C66920g.m209761k());
        }

        @NonNull
        /* renamed from: a */
        public C63491c m197658a() {
            return new C63491c(C66922i.m209764i(this.f253308a));
        }

        @NonNull
        /* renamed from: b */
        public final InterfaceC66919f m197659b() {
            return this.f253308a;
        }

        @NonNull
        /* renamed from: c */
        public a m197660c(@NonNull InterfaceC66916c interfaceC66916c) {
            m197659b().mo209760g(C63491c.f253300d, interfaceC66916c);
            return this;
        }

        @NonNull
        /* renamed from: d */
        public a m197661d(@NonNull InterfaceC66915b interfaceC66915b) {
            m197659b().mo209760g(C63491c.f253301e, interfaceC66915b);
            return this;
        }

        @NonNull
        /* renamed from: e */
        public a m197662e(@NonNull Class<C63490b> cls) {
            m197659b().mo209760g(InterfaceC71249a.f285458b, cls);
            if (m197659b().mo209756d(InterfaceC71249a.f285457a, null) == null) {
                m197663f(cls.getCanonicalName() + FlightsConstants.MINUS_OPERATOR + UUID.randomUUID());
            }
            return this;
        }

        @NonNull
        /* renamed from: f */
        public a m197663f(@NonNull String str) {
            m197659b().mo209760g(InterfaceC71249a.f285457a, str);
            return this;
        }

        @NonNull
        /* renamed from: g */
        public a m197664g(@NonNull InterfaceC66924k interfaceC66924k) {
            m197659b().mo209760g(C63491c.f253302f, interfaceC66924k);
            return this;
        }

        public a(C66920g c66920g) {
            this.f253308a = c66920g;
            Class cls = (Class) c66920g.mo209756d(InterfaceC71249a.f285458b, null);
            if (cls == null || cls.equals(C63490b.class)) {
                m197662e(C63490b.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    public C63491c(C66922i c66922i) {
        this.f253307c = c66922i;
    }

    @Override // p590s.InterfaceC66923j
    @NonNull
    /* renamed from: e */
    public InterfaceC66917d mo197657e() {
        return this.f253307c;
    }
}
