package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public abstract class VariableDescriptorWithInitializerImpl extends VariableDescriptorImpl {

    /* renamed from: i */
    public final boolean f161383i;

    /* renamed from: j */
    public NullableLazyValue<ConstantValue<?>> f161384j;

    /* renamed from: k */
    public Function0<NullableLazyValue<ConstantValue<?>>> f161385k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VariableDescriptorWithInitializerImpl(@NotNull DeclarationDescriptor declarationDescriptor, @NotNull Annotations annotations, @NotNull Name name, KotlinType kotlinType, boolean z14, @NotNull SourceElement sourceElement) {
        super(declarationDescriptor, annotations, name, kotlinType, sourceElement);
        if (declarationDescriptor == null) {
            m125310r0(0);
        }
        if (annotations == null) {
            m125310r0(1);
        }
        if (name == null) {
            m125310r0(2);
        }
        if (sourceElement == null) {
            m125310r0(3);
        }
        this.f161383i = z14;
    }

    /* renamed from: r0 */
    private static /* synthetic */ void m125310r0(int i14) {
        Object[] objArr = new Object[3];
        if (i14 == 1) {
            objArr[0] = "annotations";
        } else if (i14 == 2) {
            objArr[0] = "name";
        } else if (i14 == 3) {
            objArr[0] = "source";
        } else if (i14 == 4 || i14 == 5) {
            objArr[0] = "compileTimeInitializerFactory";
        } else {
            objArr[0] = "containingDeclaration";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
        if (i14 == 4) {
            objArr[2] = "setCompileTimeInitializerFactory";
        } else if (i14 != 5) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "setCompileTimeInitializer";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    /* renamed from: D */
    public boolean mo124991D() {
        return this.f161383i;
    }

    /* renamed from: L0 */
    public void m125311L0(NullableLazyValue<ConstantValue<?>> nullableLazyValue, @NotNull Function0<NullableLazyValue<ConstantValue<?>>> function0) {
        if (function0 == null) {
            m125310r0(5);
        }
        this.f161385k = function0;
        if (nullableLazyValue == null) {
            nullableLazyValue = function0.invoke();
        }
        this.f161384j = nullableLazyValue;
    }

    /* renamed from: M0 */
    public void m125312M0(@NotNull Function0<NullableLazyValue<ConstantValue<?>>> function0) {
        if (function0 == null) {
            m125310r0(4);
        }
        m125311L0(null, function0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    /* renamed from: w0 */
    public ConstantValue<?> mo124994w0() {
        NullableLazyValue<ConstantValue<?>> nullableLazyValue = this.f161384j;
        if (nullableLazyValue != null) {
            return nullableLazyValue.invoke();
        }
        return null;
    }
}
