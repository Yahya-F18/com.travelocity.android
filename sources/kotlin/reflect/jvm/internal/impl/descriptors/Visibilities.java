package kotlin.reflect.jvm.internal.impl.descriptors;

import com.google.android.gms.common.internal.ImagesContract;
import java.util.Map;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Visibilities.kt */
/* loaded from: classes11.dex */
public final class Visibilities {

    /* renamed from: a */
    @NotNull
    public static final Visibilities f161035a = new Visibilities();

    /* renamed from: b */
    @NotNull
    public static final Map<Visibility, Integer> f161036b;

    /* renamed from: c */
    @NotNull
    public static final Public f161037c;

    /* compiled from: Visibilities.kt */
    public static final class Inherited extends Visibility {

        /* renamed from: c */
        @NotNull
        public static final Inherited f161038c = new Inherited();

        private Inherited() {
            super("inherited", false);
        }
    }

    /* compiled from: Visibilities.kt */
    public static final class Internal extends Visibility {

        /* renamed from: c */
        @NotNull
        public static final Internal f161039c = new Internal();

        private Internal() {
            super("internal", false);
        }
    }

    /* compiled from: Visibilities.kt */
    public static final class InvisibleFake extends Visibility {

        /* renamed from: c */
        @NotNull
        public static final InvisibleFake f161040c = new InvisibleFake();

        private InvisibleFake() {
            super("invisible_fake", false);
        }
    }

    /* compiled from: Visibilities.kt */
    public static final class Local extends Visibility {

        /* renamed from: c */
        @NotNull
        public static final Local f161041c = new Local();

        private Local() {
            super(ImagesContract.LOCAL, false);
        }
    }

    /* compiled from: Visibilities.kt */
    public static final class Private extends Visibility {

        /* renamed from: c */
        @NotNull
        public static final Private f161042c = new Private();

        private Private() {
            super("private", false);
        }
    }

    /* compiled from: Visibilities.kt */
    public static final class PrivateToThis extends Visibility {

        /* renamed from: c */
        @NotNull
        public static final PrivateToThis f161043c = new PrivateToThis();

        private PrivateToThis() {
            super("private_to_this", false);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        @NotNull
        /* renamed from: b */
        public String mo124998b() {
            return "private/*private to this*/";
        }
    }

    /* compiled from: Visibilities.kt */
    public static final class Protected extends Visibility {

        /* renamed from: c */
        @NotNull
        public static final Protected f161044c = new Protected();

        private Protected() {
            super("protected", true);
        }
    }

    /* compiled from: Visibilities.kt */
    public static final class Public extends Visibility {

        /* renamed from: c */
        @NotNull
        public static final Public f161045c = new Public();

        private Public() {
            super("public", true);
        }
    }

    /* compiled from: Visibilities.kt */
    public static final class Unknown extends Visibility {

        /* renamed from: c */
        @NotNull
        public static final Unknown f161046c = new Unknown();

        private Unknown() {
            super("unknown", false);
        }
    }

    static {
        Map mapM123581c = C41076s.m123581c();
        mapM123581c.put(PrivateToThis.f161043c, 0);
        mapM123581c.put(Private.f161042c, 0);
        mapM123581c.put(Internal.f161039c, 1);
        mapM123581c.put(Protected.f161044c, 1);
        Public r14 = Public.f161045c;
        mapM123581c.put(r14, 2);
        f161036b = C41076s.m123580b(mapM123581c);
        f161037c = r14;
    }

    private Visibilities() {
    }

    /* renamed from: a */
    public final Integer m124996a(@NotNull Visibility first, @NotNull Visibility second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (first == second) {
            return 0;
        }
        Map<Visibility, Integer> map = f161036b;
        Integer num = map.get(first);
        Integer num2 = map.get(second);
        if (num == null || num2 == null || Intrinsics.m123810e(num, num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    /* renamed from: b */
    public final boolean m124997b(@NotNull Visibility visibility) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        return visibility == Private.f161042c || visibility == PrivateToThis.f161043c;
    }
}
