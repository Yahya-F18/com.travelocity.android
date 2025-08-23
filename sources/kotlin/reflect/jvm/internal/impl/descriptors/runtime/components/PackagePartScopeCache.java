package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinderKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ChainedMemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.utils.DeserializationHelpersKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagePartScopeCache.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class PackagePartScopeCache {

    /* renamed from: a */
    @NotNull
    public final DeserializedDescriptorResolver f161390a;

    /* renamed from: b */
    @NotNull
    public final ReflectKotlinClassFinder f161391b;

    /* renamed from: c */
    @NotNull
    public final ConcurrentHashMap<ClassId, MemberScope> f161392c;

    public PackagePartScopeCache(@NotNull DeserializedDescriptorResolver resolver, @NotNull ReflectKotlinClassFinder kotlinClassFinder) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        this.f161390a = resolver;
        this.f161391b = kotlinClassFinder;
        this.f161392c = new ConcurrentHashMap<>();
    }

    @NotNull
    /* renamed from: a */
    public final MemberScope m125313a(@NotNull ReflectKotlinClass fileClass) {
        Collection collectionM123518e;
        Intrinsics.checkNotNullParameter(fileClass, "fileClass");
        ConcurrentHashMap<ClassId, MemberScope> concurrentHashMap = this.f161392c;
        ClassId classIdMo125319a = fileClass.mo125319a();
        MemberScope memberScope = concurrentHashMap.get(classIdMo125319a);
        if (memberScope == null) {
            FqName fqNameM127843f = fileClass.mo125319a().m127843f();
            if (fileClass.mo125322d().m126454c() == KotlinClassHeader.Kind.f162068k) {
                List<String> listM126457f = fileClass.mo125322d().m126457f();
                collectionM123518e = new ArrayList();
                for (String str : listM126457f) {
                    ClassId.Companion companion = ClassId.f162852d;
                    FqName fqNameM128923e = JvmClassName.m128921d(str).m128923e();
                    Intrinsics.checkNotNullExpressionValue(fqNameM128923e, "getFqNameForTopLevelClassMaybeWithDollars(...)");
                    KotlinJvmBinaryClass kotlinJvmBinaryClassM126407b = KotlinClassFinderKt.m126407b(this.f161391b, companion.m127850c(fqNameM128923e), DeserializationHelpersKt.m130040a(this.f161390a.m126347f().m129066g()));
                    if (kotlinJvmBinaryClassM126407b != null) {
                        collectionM123518e.add(kotlinJvmBinaryClassM126407b);
                    }
                }
            } else {
                collectionM123518e = C41062e.m123518e(fileClass);
            }
            EmptyPackageFragmentDescriptor emptyPackageFragmentDescriptor = new EmptyPackageFragmentDescriptor(this.f161390a.m126347f().m129076q(), fqNameM127843f);
            ArrayList arrayList = new ArrayList();
            Iterator it = collectionM123518e.iterator();
            while (it.hasNext()) {
                MemberScope memberScopeM126345c = this.f161390a.m126345c(emptyPackageFragmentDescriptor, (KotlinJvmBinaryClass) it.next());
                if (memberScopeM126345c != null) {
                    arrayList.add(memberScopeM126345c);
                }
            }
            List listQ1 = CollectionsKt.m123352q1(arrayList);
            MemberScope memberScopeM128937a = ChainedMemberScope.f163384d.m128937a("package " + fqNameM127843f + " (" + fileClass + ')', listQ1);
            MemberScope memberScopePutIfAbsent = concurrentHashMap.putIfAbsent(classIdMo125319a, memberScopeM128937a);
            memberScope = memberScopePutIfAbsent == null ? memberScopeM128937a : memberScopePutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(memberScope, "getOrPut(...)");
        return memberScope;
    }
}
