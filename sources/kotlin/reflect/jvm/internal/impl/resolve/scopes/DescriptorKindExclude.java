package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import org.jetbrains.annotations.NotNull;

/* compiled from: MemberScope.kt */
/* loaded from: classes11.dex */
public abstract class DescriptorKindExclude {

    /* compiled from: MemberScope.kt */
    public static final class NonExtensions extends DescriptorKindExclude {

        /* renamed from: a */
        @NotNull
        public static final NonExtensions f163387a = new NonExtensions();

        /* renamed from: b */
        public static final int f163388b;

        static {
            DescriptorKindFilter.Companion companion = DescriptorKindFilter.f163390c;
            f163388b = (~(companion.m128962i() | companion.m128957d())) & companion.m128955b();
        }

        private NonExtensions() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude
        /* renamed from: a */
        public int mo128939a() {
            return f163388b;
        }
    }

    /* compiled from: MemberScope.kt */
    public static final class TopLevelPackages extends DescriptorKindExclude {

        /* renamed from: a */
        @NotNull
        public static final TopLevelPackages f163389a = new TopLevelPackages();

        private TopLevelPackages() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude
        /* renamed from: a */
        public int mo128939a() {
            return 0;
        }
    }

    /* renamed from: a */
    public abstract int mo128939a();

    public String toString() {
        return getClass().getSimpleName();
    }
}
