package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;
import ru3.C66060g;
import ru3.C66061h;

/* compiled from: ScopesHolderForClass.kt */
/* loaded from: classes11.dex */
public final class ScopesHolderForClass<T extends MemberScope> {

    /* renamed from: a */
    @NotNull
    public final ClassDescriptor f161028a;

    /* renamed from: b */
    @NotNull
    public final Function1<KotlinTypeRefiner, T> f161029b;

    /* renamed from: c */
    @NotNull
    public final KotlinTypeRefiner f161030c;

    /* renamed from: d */
    @NotNull
    public final NotNullLazyValue f161031d;

    /* renamed from: f */
    public static final /* synthetic */ KProperty<Object>[] f161027f = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(ScopesHolderForClass.class), "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};

    /* renamed from: e */
    @NotNull
    public static final Companion f161026e = new Companion(null);

    /* compiled from: ScopesHolderForClass.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final <T extends MemberScope> ScopesHolderForClass<T> m124964a(@NotNull ClassDescriptor classDescriptor, @NotNull StorageManager storageManager, @NotNull KotlinTypeRefiner kotlinTypeRefinerForOwnerModule, @NotNull Function1<? super KotlinTypeRefiner, ? extends T> scopeFactory) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            Intrinsics.checkNotNullParameter(storageManager, "storageManager");
            Intrinsics.checkNotNullParameter(kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
            Intrinsics.checkNotNullParameter(scopeFactory, "scopeFactory");
            return new ScopesHolderForClass<>(classDescriptor, storageManager, scopeFactory, kotlinTypeRefinerForOwnerModule, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ ScopesHolderForClass(ClassDescriptor classDescriptor, StorageManager storageManager, Function1 function1, KotlinTypeRefiner kotlinTypeRefiner, DefaultConstructorMarker defaultConstructorMarker) {
        this(classDescriptor, storageManager, function1, kotlinTypeRefiner);
    }

    /* renamed from: d */
    public static final MemberScope m124960d(ScopesHolderForClass scopesHolderForClass, KotlinTypeRefiner kotlinTypeRefiner) {
        return scopesHolderForClass.f161029b.invoke(kotlinTypeRefiner);
    }

    /* renamed from: f */
    public static final MemberScope m124961f(ScopesHolderForClass scopesHolderForClass) {
        return scopesHolderForClass.f161029b.invoke(scopesHolderForClass.f161030c);
    }

    @NotNull
    /* renamed from: c */
    public final T m124962c(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (!kotlinTypeRefiner.mo129814d(DescriptorUtilsKt.m128889s(this.f161028a))) {
            return (T) m124963e();
        }
        TypeConstructor typeConstructorMo124665o = this.f161028a.mo124665o();
        Intrinsics.checkNotNullExpressionValue(typeConstructorMo124665o, "getTypeConstructor(...)");
        return !kotlinTypeRefiner.mo129815e(typeConstructorMo124665o) ? (T) m124963e() : (T) kotlinTypeRefiner.mo129813c(this.f161028a, new C66061h(this, kotlinTypeRefiner));
    }

    /* renamed from: e */
    public final T m124963e() {
        return (T) StorageKt.m129397a(this.f161031d, this, f161027f[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ScopesHolderForClass(ClassDescriptor classDescriptor, StorageManager storageManager, Function1<? super KotlinTypeRefiner, ? extends T> function1, KotlinTypeRefiner kotlinTypeRefiner) {
        this.f161028a = classDescriptor;
        this.f161029b = function1;
        this.f161030c = kotlinTypeRefiner;
        this.f161031d = storageManager.mo129359e(new C66060g(this));
    }
}
