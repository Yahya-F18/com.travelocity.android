package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAliasExpansion.kt */
/* loaded from: classes11.dex */
public final class TypeAliasExpansion {

    /* renamed from: e */
    @NotNull
    public static final Companion f163798e = new Companion(null);

    /* renamed from: a */
    public final TypeAliasExpansion f163799a;

    /* renamed from: b */
    @NotNull
    public final TypeAliasDescriptor f163800b;

    /* renamed from: c */
    @NotNull
    public final List<TypeProjection> f163801c;

    /* renamed from: d */
    @NotNull
    public final Map<TypeParameterDescriptor, TypeProjection> f163802d;

    /* compiled from: TypeAliasExpansion.kt */
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final TypeAliasExpansion m129602a(TypeAliasExpansion typeAliasExpansion, @NotNull TypeAliasDescriptor typeAliasDescriptor, @NotNull List<? extends TypeProjection> arguments) {
            Intrinsics.checkNotNullParameter(typeAliasDescriptor, "typeAliasDescriptor");
            Intrinsics.checkNotNullParameter(arguments, "arguments");
            List<TypeParameterDescriptor> parameters = typeAliasDescriptor.mo124665o().getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            List<TypeParameterDescriptor> list = parameters;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TypeParameterDescriptor) it.next()).mo125214K0());
            }
            return new TypeAliasExpansion(typeAliasExpansion, typeAliasDescriptor, arguments, C41077t.m123602v(CollectionsKt.m123299B1(arrayList, arguments)), null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ TypeAliasExpansion(TypeAliasExpansion typeAliasExpansion, TypeAliasDescriptor typeAliasDescriptor, List list, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeAliasExpansion, typeAliasDescriptor, list, map);
    }

    @NotNull
    /* renamed from: a */
    public final List<TypeProjection> m129598a() {
        return this.f163801c;
    }

    @NotNull
    /* renamed from: b */
    public final TypeAliasDescriptor m129599b() {
        return this.f163800b;
    }

    /* renamed from: c */
    public final TypeProjection m129600c(@NotNull TypeConstructor constructor) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        ClassifierDescriptor classifierDescriptorMo124677c = constructor.mo124677c();
        if (classifierDescriptorMo124677c instanceof TypeParameterDescriptor) {
            return this.f163802d.get(classifierDescriptorMo124677c);
        }
        return null;
    }

    /* renamed from: d */
    public final boolean m129601d(@NotNull TypeAliasDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (Intrinsics.m123810e(this.f163800b, descriptor)) {
            return true;
        }
        TypeAliasExpansion typeAliasExpansion = this.f163799a;
        return typeAliasExpansion != null ? typeAliasExpansion.m129601d(descriptor) : false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TypeAliasExpansion(TypeAliasExpansion typeAliasExpansion, TypeAliasDescriptor typeAliasDescriptor, List<? extends TypeProjection> list, Map<TypeParameterDescriptor, ? extends TypeProjection> map) {
        this.f163799a = typeAliasExpansion;
        this.f163800b = typeAliasDescriptor;
        this.f163801c = list;
        this.f163802d = map;
    }
}
