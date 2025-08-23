package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public interface CallableDescriptor extends DeclarationDescriptorNonRoot, DeclarationDescriptorWithVisibility, Substitutable<CallableDescriptor> {

    public interface UserDataKey<V> {
    }

    @NotNull
    /* renamed from: D0 */
    List<ReceiverParameterDescriptor> mo124808D0();

    /* renamed from: P */
    <V> V mo124809P(UserDataKey<V> userDataKey);

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: a */
    CallableDescriptor mo124810a();

    /* renamed from: e0 */
    ReceiverParameterDescriptor mo124811e0();

    @NotNull
    /* renamed from: g */
    Collection<? extends CallableDescriptor> mo124812g();

    KotlinType getReturnType();

    @NotNull
    List<TypeParameterDescriptor> getTypeParameters();

    /* renamed from: h0 */
    ReceiverParameterDescriptor mo124813h0();

    @NotNull
    /* renamed from: j */
    List<ValueParameterDescriptor> mo124814j();

    /* renamed from: q0 */
    boolean mo124815q0();
}
