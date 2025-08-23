package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import org.jetbrains.annotations.NotNull;

/* compiled from: context.kt */
/* loaded from: classes11.dex */
public interface JavaResolverSettings {

    /* compiled from: context.kt */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f161740a = new Companion();

        private Companion() {
        }
    }

    /* compiled from: context.kt */
    public static final class Default implements JavaResolverSettings {

        /* renamed from: a */
        @NotNull
        public static final Default f161741a = new Default();

        private Default() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings
        /* renamed from: a */
        public boolean mo125776a() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings
        /* renamed from: b */
        public boolean mo125777b() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings
        /* renamed from: c */
        public boolean mo125778c() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings
        /* renamed from: d */
        public boolean mo125779d() {
            return false;
        }
    }

    /* renamed from: a */
    boolean mo125776a();

    /* renamed from: b */
    boolean mo125777b();

    /* renamed from: c */
    boolean mo125778c();

    /* renamed from: d */
    boolean mo125779d();
}
