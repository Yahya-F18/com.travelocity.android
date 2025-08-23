package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import org.jetbrains.annotations.NotNull;

/* compiled from: constantValues.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class EnumValue extends ConstantValue<Pair<? extends ClassId, ? extends Name>> {

    /* renamed from: b */
    @NotNull
    public final ClassId f163324b;

    /* renamed from: c */
    @NotNull
    public final Name f163325c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnumValue(@NotNull ClassId enumClassId, @NotNull Name enumEntryName) {
        super(TuplesKt.m122991a(enumClassId, enumEntryName));
        Intrinsics.checkNotNullParameter(enumClassId, "enumClassId");
        Intrinsics.checkNotNullParameter(enumEntryName, "enumEntryName");
        this.f163324b = enumClassId;
        this.f163325c = enumEntryName;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    @NotNull
    /* renamed from: a */
    public KotlinType mo128809a(@NotNull ModuleDescriptor module) {
        SimpleType simpleTypeMo124825t;
        Intrinsics.checkNotNullParameter(module, "module");
        ClassDescriptor classDescriptorM124876b = FindClassInModuleKt.m124876b(module, this.f163324b);
        if (classDescriptorM124876b != null) {
            if (!DescriptorUtils.m128584A(classDescriptorM124876b)) {
                classDescriptorM124876b = null;
            }
            if (classDescriptorM124876b != null && (simpleTypeMo124825t = classDescriptorM124876b.mo124825t()) != null) {
                return simpleTypeMo124825t;
            }
        }
        return ErrorUtils.m129899d(ErrorTypeKind.f163995V0, this.f163324b.toString(), this.f163325c.toString());
    }

    @NotNull
    /* renamed from: c */
    public final Name m128827c() {
        return this.f163325c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f163324b.m127845h());
        sb4.append('.');
        sb4.append(this.f163325c);
        return sb4.toString();
    }
}
