package kotlin.reflect.jvm.internal.impl.descriptors.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import org.jetbrains.annotations.NotNull;

/* compiled from: JavaVisibilities.kt */
/* loaded from: classes11.dex */
public final class JavaVisibilities {

    /* renamed from: a */
    @NotNull
    public static final JavaVisibilities f161386a = new JavaVisibilities();

    /* compiled from: JavaVisibilities.kt */
    public static final class PackageVisibility extends Visibility {

        /* renamed from: c */
        @NotNull
        public static final PackageVisibility f161387c = new PackageVisibility();

        private PackageVisibility() {
            super("package", false);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        /* renamed from: a */
        public Integer mo124999a(@NotNull Visibility visibility) {
            Intrinsics.checkNotNullParameter(visibility, "visibility");
            if (this == visibility) {
                return 0;
            }
            return Visibilities.f161035a.m124997b(visibility) ? 1 : -1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        @NotNull
        /* renamed from: b */
        public String mo124998b() {
            return "public/*package*/";
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        @NotNull
        /* renamed from: d */
        public Visibility mo125001d() {
            return Visibilities.Protected.f161044c;
        }
    }

    /* compiled from: JavaVisibilities.kt */
    public static final class ProtectedAndPackage extends Visibility {

        /* renamed from: c */
        @NotNull
        public static final ProtectedAndPackage f161388c = new ProtectedAndPackage();

        private ProtectedAndPackage() {
            super("protected_and_package", true);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        /* renamed from: a */
        public Integer mo124999a(@NotNull Visibility visibility) {
            Intrinsics.checkNotNullParameter(visibility, "visibility");
            if (Intrinsics.m123810e(this, visibility)) {
                return 0;
            }
            if (visibility == Visibilities.Internal.f161039c) {
                return null;
            }
            return Visibilities.f161035a.m124997b(visibility) ? 1 : -1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        @NotNull
        /* renamed from: b */
        public String mo124998b() {
            return "protected/*protected and package*/";
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        @NotNull
        /* renamed from: d */
        public Visibility mo125001d() {
            return Visibilities.Protected.f161044c;
        }
    }

    /* compiled from: JavaVisibilities.kt */
    public static final class ProtectedStaticVisibility extends Visibility {

        /* renamed from: c */
        @NotNull
        public static final ProtectedStaticVisibility f161389c = new ProtectedStaticVisibility();

        private ProtectedStaticVisibility() {
            super("protected_static", true);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        @NotNull
        /* renamed from: b */
        public String mo124998b() {
            return "protected/*protected static*/";
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        @NotNull
        /* renamed from: d */
        public Visibility mo125001d() {
            return Visibilities.Protected.f161044c;
        }
    }

    private JavaVisibilities() {
    }
}
