package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* compiled from: ValueParameterDescriptor.kt */
/* loaded from: classes11.dex */
public interface ValueParameterDescriptor extends ParameterDescriptor, VariableDescriptor {

    /* compiled from: ValueParameterDescriptor.kt */
    public static final class DefaultImpls {
    }

    /* renamed from: C0 */
    KotlinType mo124986C0();

    @NotNull
    /* renamed from: J */
    ValueParameterDescriptor mo124987J(@NotNull CallableDescriptor callableDescriptor, @NotNull Name name, int i14);

    /* renamed from: S */
    boolean mo124988S();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: a */
    ValueParameterDescriptor mo124810a();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: b */
    CallableDescriptor mo124658b();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    @NotNull
    /* renamed from: g */
    Collection<ValueParameterDescriptor> mo124812g();

    int getIndex();

    /* renamed from: x0 */
    boolean mo124989x0();

    /* renamed from: z0 */
    boolean mo124990z0();
}
