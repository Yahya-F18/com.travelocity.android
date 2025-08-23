package ej0;

import java.security.SecureRandom;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: IdGenerationStrategy.java */
/* renamed from: ej0.m */
/* loaded from: classes17.dex */
public abstract class AbstractC24942m {

    /* renamed from: a */
    public final boolean f89678a;

    /* compiled from: IdGenerationStrategy.java */
    /* renamed from: ej0.m$a */
    public static final class a extends AbstractC24942m {
        @Override // ej0.AbstractC24942m
        /* renamed from: d */
        public long mo74067d() {
            return ThreadLocalRandom.current().nextLong(0L, Long.MAX_VALUE) + 1;
        }

        public a(boolean z14) {
            super(z14);
        }
    }

    /* compiled from: IdGenerationStrategy.java */
    /* renamed from: ej0.m$b */
    public static final class b extends AbstractC24942m {

        /* renamed from: b */
        public final SecureRandom f89679b;

        public b(boolean z14) {
            this(z14, m74068e());
        }

        /* renamed from: e */
        public static d<SecureRandom> m74068e() {
            return new d() { // from class: ej0.n
                @Override // ej0.AbstractC24942m.d
                public final Object get() {
                    return SecureRandom.getInstanceStrong();
                }
            };
        }

        @Override // ej0.AbstractC24942m
        /* renamed from: d */
        public long mo74067d() {
            long jNextLong = this.f89679b.nextLong();
            while (true) {
                long j14 = jNextLong & Long.MAX_VALUE;
                if (j14 != 0) {
                    return j14;
                }
                jNextLong = this.f89679b.nextLong();
            }
        }

        public b(boolean z14, d<SecureRandom> dVar) {
            super(z14);
            try {
                this.f89679b = dVar.get();
            } catch (Throwable th4) {
                throw new ExceptionInInitializerError(th4);
            }
        }
    }

    /* compiled from: IdGenerationStrategy.java */
    /* renamed from: ej0.m$c */
    public static final class c extends AbstractC24942m {

        /* renamed from: b */
        public final AtomicLong f89680b;

        @Override // ej0.AbstractC24942m
        /* renamed from: c */
        public AbstractC24941l mo74066c() {
            return C24939j.m74061f(mo74067d());
        }

        @Override // ej0.AbstractC24942m
        /* renamed from: d */
        public long mo74067d() {
            return this.f89680b.incrementAndGet();
        }

        public c(boolean z14) {
            super(z14);
            this.f89680b = new AtomicLong(0L);
        }
    }

    /* compiled from: IdGenerationStrategy.java */
    @FunctionalInterface
    /* renamed from: ej0.m$d */
    public interface d<T> {
        T get() throws Throwable;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: a */
    public static AbstractC24942m m74064a(String str, boolean z14) {
        String upperCase = str.toUpperCase(Locale.US);
        upperCase.getClass();
        char c14 = 65535;
        switch (upperCase.hashCode()) {
            case -1884956477:
                if (upperCase.equals("RANDOM")) {
                    c14 = 0;
                    break;
                }
                break;
            case 321080575:
                if (upperCase.equals("SEQUENTIAL")) {
                    c14 = 1;
                    break;
                }
                break;
            case 709657227:
                if (upperCase.equals("SECURE_RANDOM")) {
                    c14 = 2;
                    break;
                }
                break;
        }
        switch (c14) {
            case 0:
                return new a(z14);
            case 1:
                return new c(z14);
            case 2:
                return new b(z14);
            default:
                return null;
        }
    }

    /* renamed from: b */
    public long m74065b() {
        return (System.currentTimeMillis() / 1000) << 32;
    }

    /* renamed from: c */
    public AbstractC24941l mo74066c() {
        return this.f89678a ? C24938i.m74056e(m74065b(), mo74067d()) : C24939j.m74061f(mo74067d());
    }

    /* renamed from: d */
    public abstract long mo74067d();

    public AbstractC24942m(boolean z14) {
        this.f89678a = z14;
    }
}
