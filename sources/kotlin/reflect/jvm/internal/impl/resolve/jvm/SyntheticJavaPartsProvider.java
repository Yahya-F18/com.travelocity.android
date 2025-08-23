package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import java.util.Collection;
import java.util.List;
import kotlin.collections.C41063f;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

/* compiled from: SyntheticJavaPartsProvider.kt */
/* loaded from: classes11.dex */
public interface SyntheticJavaPartsProvider {

    /* renamed from: a */
    @NotNull
    public static final Companion f163379a = Companion.f163380a;

    /* compiled from: SyntheticJavaPartsProvider.kt */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f163380a = new Companion();

        /* renamed from: b */
        @NotNull
        public static final CompositeSyntheticJavaPartsProvider f163381b = new CompositeSyntheticJavaPartsProvider(C41063f.m123527n());

        private Companion() {
        }

        @NotNull
        /* renamed from: a */
        public final CompositeSyntheticJavaPartsProvider m128933a() {
            return f163381b;
        }
    }

    /* renamed from: a */
    void mo128902a(@NotNull ClassDescriptor classDescriptor, @NotNull List<ClassConstructorDescriptor> list, @NotNull LazyJavaResolverContext lazyJavaResolverContext);

    @NotNull
    /* renamed from: b */
    PropertyDescriptorImpl mo128903b(@NotNull ClassDescriptor classDescriptor, @NotNull PropertyDescriptorImpl propertyDescriptorImpl, @NotNull LazyJavaResolverContext lazyJavaResolverContext);

    @NotNull
    /* renamed from: c */
    List<Name> mo128904c(@NotNull ClassDescriptor classDescriptor, @NotNull LazyJavaResolverContext lazyJavaResolverContext);

    @NotNull
    /* renamed from: d */
    List<Name> mo128905d(@NotNull ClassDescriptor classDescriptor, @NotNull LazyJavaResolverContext lazyJavaResolverContext);

    /* renamed from: e */
    void mo128906e(@NotNull ClassDescriptor classDescriptor, @NotNull Name name, @NotNull Collection<SimpleFunctionDescriptor> collection, @NotNull LazyJavaResolverContext lazyJavaResolverContext);

    /* renamed from: f */
    void mo128907f(@NotNull ClassDescriptor classDescriptor, @NotNull Name name, @NotNull Collection<SimpleFunctionDescriptor> collection, @NotNull LazyJavaResolverContext lazyJavaResolverContext);

    @NotNull
    /* renamed from: g */
    List<Name> mo128908g(@NotNull ClassDescriptor classDescriptor, @NotNull LazyJavaResolverContext lazyJavaResolverContext);

    /* renamed from: h */
    void mo128909h(@NotNull ClassDescriptor classDescriptor, @NotNull Name name, @NotNull List<ClassDescriptor> list, @NotNull LazyJavaResolverContext lazyJavaResolverContext);
}
