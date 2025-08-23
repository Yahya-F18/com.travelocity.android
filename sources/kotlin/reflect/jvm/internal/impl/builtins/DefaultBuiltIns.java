package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import pu3.C61061b;

/* compiled from: DefaultBuiltIns.kt */
/* loaded from: classes11.dex */
public final class DefaultBuiltIns extends KotlinBuiltIns {

    /* renamed from: h */
    @NotNull
    public static final Companion f160655h = new Companion(null);

    /* renamed from: i */
    @NotNull
    public static final Lazy<DefaultBuiltIns> f160656i = LazyKt__LazyJVMKt.m122956b(C61061b.f242898d);

    /* compiled from: DefaultBuiltIns.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final DefaultBuiltIns m124487a() {
            return (DefaultBuiltIns) DefaultBuiltIns.f160656i.getValue();
        }

        private Companion() {
        }
    }

    public DefaultBuiltIns() {
        this(false, 1, null);
    }

    /* renamed from: F0 */
    public static final DefaultBuiltIns m124484F0() {
        return new DefaultBuiltIns(false, 1, null);
    }

    public DefaultBuiltIns(boolean z14) {
        super(new LockBasedStorageManager("DefaultBuiltIns"));
        if (z14) {
            m124571f(false);
        }
    }

    public /* synthetic */ DefaultBuiltIns(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? true : z14);
    }
}
