package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: KotlinTypeRefiner.kt */
/* loaded from: classes11.dex */
public abstract class KotlinTypeRefiner extends AbstractTypeRefiner {

    /* compiled from: KotlinTypeRefiner.kt */
    public static final class Default extends KotlinTypeRefiner {

        /* renamed from: a */
        @NotNull
        public static final Default f163877a = new Default();

        private Default() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner
        /* renamed from: b */
        public ClassDescriptor mo129812b(@NotNull ClassId classId) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner
        @NotNull
        /* renamed from: c */
        public <S extends MemberScope> S mo129813c(@NotNull ClassDescriptor classDescriptor, @NotNull Function0<? extends S> compute) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            Intrinsics.checkNotNullParameter(compute, "compute");
            return compute.invoke();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner
        /* renamed from: d */
        public boolean mo129814d(@NotNull ModuleDescriptor moduleDescriptor) {
            Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner
        /* renamed from: e */
        public boolean mo129815e(@NotNull TypeConstructor typeConstructor) {
            Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner
        @NotNull
        /* renamed from: g */
        public Collection<KotlinType> mo129817g(@NotNull ClassDescriptor classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            Collection<KotlinType> collectionMo125053f = classDescriptor.mo124665o().mo125053f();
            Intrinsics.checkNotNullExpressionValue(collectionMo125053f, "getSupertypes(...)");
            return collectionMo125053f;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeRefiner
        @NotNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public KotlinType mo129471a(@NotNull KotlinTypeMarker type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return (KotlinType) type;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public ClassDescriptor mo129816f(@NotNull DeclarationDescriptor descriptor) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return null;
        }
    }

    /* renamed from: b */
    public abstract ClassDescriptor mo129812b(@NotNull ClassId classId);

    @NotNull
    /* renamed from: c */
    public abstract <S extends MemberScope> S mo129813c(@NotNull ClassDescriptor classDescriptor, @NotNull Function0<? extends S> function0);

    /* renamed from: d */
    public abstract boolean mo129814d(@NotNull ModuleDescriptor moduleDescriptor);

    /* renamed from: e */
    public abstract boolean mo129815e(@NotNull TypeConstructor typeConstructor);

    /* renamed from: f */
    public abstract ClassifierDescriptor mo129816f(@NotNull DeclarationDescriptor declarationDescriptor);

    @NotNull
    /* renamed from: g */
    public abstract Collection<KotlinType> mo129817g(@NotNull ClassDescriptor classDescriptor);

    @NotNull
    /* renamed from: h */
    public abstract KotlinType mo129471a(@NotNull KotlinTypeMarker kotlinTypeMarker);
}
