package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

/* compiled from: SyntheticJavaPartsProvider.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class CompositeSyntheticJavaPartsProvider implements SyntheticJavaPartsProvider {

    /* renamed from: b */
    @NotNull
    public final List<SyntheticJavaPartsProvider> f163356b;

    /* JADX WARN: Multi-variable type inference failed */
    public CompositeSyntheticJavaPartsProvider(@NotNull List<? extends SyntheticJavaPartsProvider> inner) {
        Intrinsics.checkNotNullParameter(inner, "inner");
        this.f163356b = inner;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    /* renamed from: a */
    public void mo128902a(@NotNull ClassDescriptor thisDescriptor, @NotNull List<ClassConstructorDescriptor> result, @NotNull LazyJavaResolverContext c14) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c14, "c");
        Iterator<T> it = this.f163356b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider) it.next()).mo128902a(thisDescriptor, result, c14);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    @NotNull
    /* renamed from: b */
    public PropertyDescriptorImpl mo128903b(@NotNull ClassDescriptor thisDescriptor, @NotNull PropertyDescriptorImpl propertyDescriptor, @NotNull LazyJavaResolverContext c14) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(propertyDescriptor, "propertyDescriptor");
        Intrinsics.checkNotNullParameter(c14, "c");
        Iterator<T> it = this.f163356b.iterator();
        while (it.hasNext()) {
            propertyDescriptor = ((SyntheticJavaPartsProvider) it.next()).mo128903b(thisDescriptor, propertyDescriptor, c14);
        }
        return propertyDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    @NotNull
    /* renamed from: c */
    public List<Name> mo128904c(@NotNull ClassDescriptor thisDescriptor, @NotNull LazyJavaResolverContext c14) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(c14, "c");
        List<SyntheticJavaPartsProvider> list = this.f163356b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, ((SyntheticJavaPartsProvider) it.next()).mo128904c(thisDescriptor, c14));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    @NotNull
    /* renamed from: d */
    public List<Name> mo128905d(@NotNull ClassDescriptor thisDescriptor, @NotNull LazyJavaResolverContext c14) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(c14, "c");
        List<SyntheticJavaPartsProvider> list = this.f163356b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, ((SyntheticJavaPartsProvider) it.next()).mo128905d(thisDescriptor, c14));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    /* renamed from: e */
    public void mo128906e(@NotNull ClassDescriptor thisDescriptor, @NotNull Name name, @NotNull Collection<SimpleFunctionDescriptor> result, @NotNull LazyJavaResolverContext c14) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c14, "c");
        Iterator<T> it = this.f163356b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider) it.next()).mo128906e(thisDescriptor, name, result, c14);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    /* renamed from: f */
    public void mo128907f(@NotNull ClassDescriptor thisDescriptor, @NotNull Name name, @NotNull Collection<SimpleFunctionDescriptor> result, @NotNull LazyJavaResolverContext c14) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c14, "c");
        Iterator<T> it = this.f163356b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider) it.next()).mo128907f(thisDescriptor, name, result, c14);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    @NotNull
    /* renamed from: g */
    public List<Name> mo128908g(@NotNull ClassDescriptor thisDescriptor, @NotNull LazyJavaResolverContext c14) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(c14, "c");
        List<SyntheticJavaPartsProvider> list = this.f163356b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, ((SyntheticJavaPartsProvider) it.next()).mo128908g(thisDescriptor, c14));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    /* renamed from: h */
    public void mo128909h(@NotNull ClassDescriptor thisDescriptor, @NotNull Name name, @NotNull List<ClassDescriptor> result, @NotNull LazyJavaResolverContext c14) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c14, "c");
        Iterator<T> it = this.f163356b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider) it.next()).mo128909h(thisDescriptor, name, result, c14);
        }
    }
}
