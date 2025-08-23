package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeSubstitution.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class IndexedParametersSubstitution extends TypeSubstitution {

    /* renamed from: c */
    @NotNull
    public final TypeParameterDescriptor[] f163770c;

    /* renamed from: d */
    @NotNull
    public final TypeProjection[] f163771d;

    /* renamed from: e */
    public final boolean f163772e;

    public /* synthetic */ IndexedParametersSubstitution(TypeParameterDescriptor[] typeParameterDescriptorArr, TypeProjection[] typeProjectionArr, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeParameterDescriptorArr, typeProjectionArr, (i14 & 4) != 0 ? false : z14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* renamed from: b */
    public boolean mo128808b() {
        return this.f163772e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* renamed from: e */
    public TypeProjection mo126054e(@NotNull KotlinType key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ClassifierDescriptor classifierDescriptorMo124677c = key.mo128792M0().mo124677c();
        TypeParameterDescriptor typeParameterDescriptor = classifierDescriptorMo124677c instanceof TypeParameterDescriptor ? (TypeParameterDescriptor) classifierDescriptorMo124677c : null;
        if (typeParameterDescriptor == null) {
            return null;
        }
        int index = typeParameterDescriptor.getIndex();
        TypeParameterDescriptor[] typeParameterDescriptorArr = this.f163770c;
        if (index >= typeParameterDescriptorArr.length || !Intrinsics.m123810e(typeParameterDescriptorArr[index].mo124665o(), typeParameterDescriptor.mo124665o())) {
            return null;
        }
        return this.f163771d[index];
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* renamed from: f */
    public boolean mo126055f() {
        return this.f163771d.length == 0;
    }

    @NotNull
    /* renamed from: i */
    public final TypeProjection[] m129516i() {
        return this.f163771d;
    }

    @NotNull
    /* renamed from: j */
    public final TypeParameterDescriptor[] m129517j() {
        return this.f163770c;
    }

    public IndexedParametersSubstitution(@NotNull TypeParameterDescriptor[] parameters, @NotNull TypeProjection[] arguments, boolean z14) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.f163770c = parameters;
        this.f163771d = arguments;
        this.f163772e = z14;
        int length = parameters.length;
        int length2 = arguments.length;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IndexedParametersSubstitution(@NotNull List<? extends TypeParameterDescriptor> parameters, @NotNull List<? extends TypeProjection> argumentsList) {
        this((TypeParameterDescriptor[]) parameters.toArray(new TypeParameterDescriptor[0]), (TypeProjection[]) argumentsList.toArray(new TypeProjection[0]), false, 4, null);
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(argumentsList, "argumentsList");
    }
}
