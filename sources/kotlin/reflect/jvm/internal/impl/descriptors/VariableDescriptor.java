package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public interface VariableDescriptor extends ValueDescriptor {
    /* renamed from: D */
    boolean mo124991D();

    /* renamed from: E0 */
    boolean mo124992E0();

    /* renamed from: K */
    boolean mo124993K();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* renamed from: c */
    VariableDescriptor mo124820c(@NotNull TypeSubstitutor typeSubstitutor);

    /* renamed from: w0 */
    ConstantValue<?> mo124994w0();
}
