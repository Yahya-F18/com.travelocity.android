package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewKotlinTypeChecker.kt */
/* loaded from: classes11.dex */
public interface NewKotlinTypeChecker extends KotlinTypeChecker {

    /* renamed from: b */
    @NotNull
    public static final Companion f163890b = Companion.f163891a;

    /* compiled from: NewKotlinTypeChecker.kt */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f163891a = new Companion();

        /* renamed from: b */
        @NotNull
        public static final NewKotlinTypeCheckerImpl f163892b = new NewKotlinTypeCheckerImpl(KotlinTypeRefiner.Default.f163877a, null, 2, 0 == true ? 1 : 0);

        private Companion() {
        }

        @NotNull
        /* renamed from: a */
        public final NewKotlinTypeCheckerImpl m129845a() {
            return f163892b;
        }
    }

    @NotNull
    /* renamed from: b */
    OverridingUtil mo129843b();

    @NotNull
    /* renamed from: c */
    KotlinTypeRefiner mo129844c();
}
