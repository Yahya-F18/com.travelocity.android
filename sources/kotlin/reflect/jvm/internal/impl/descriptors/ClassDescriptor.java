package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public interface ClassDescriptor extends ClassOrPackageFragmentDescriptor, ClassifierDescriptorWithTypeParameters {
    /* renamed from: A */
    ClassConstructorDescriptor mo124646A();

    @NotNull
    /* renamed from: H */
    MemberScope mo124821H();

    @NotNull
    /* renamed from: I */
    MemberScope mo124822I();

    /* renamed from: I0 */
    boolean mo124647I0();

    @NotNull
    /* renamed from: W */
    ReceiverParameterDescriptor mo124823W();

    @NotNull
    /* renamed from: X */
    Collection<ClassDescriptor> mo124655X();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: a */
    ClassDescriptor mo124810a();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: b */
    DeclarationDescriptor mo124658b();

    @NotNull
    DescriptorVisibility getVisibility();

    @NotNull
    /* renamed from: h */
    ClassKind mo124659h();

    /* renamed from: i0 */
    ValueClassRepresentation<SimpleType> mo124661i0();

    boolean isInline();

    @NotNull
    /* renamed from: l */
    Modality mo124663l();

    @NotNull
    /* renamed from: l0 */
    List<ReceiverParameterDescriptor> mo124824l0();

    /* renamed from: n0 */
    boolean mo124664n0();

    @NotNull
    /* renamed from: p */
    Collection<ClassConstructorDescriptor> mo124666p();

    /* renamed from: p0 */
    boolean mo124667p0();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    @NotNull
    /* renamed from: t */
    SimpleType mo124825t();

    @NotNull
    /* renamed from: u */
    List<TypeParameterDescriptor> mo124670u();

    @NotNull
    /* renamed from: u0 */
    MemberScope mo124671u0();

    /* renamed from: v */
    boolean mo124672v();

    /* renamed from: v0 */
    ClassDescriptor mo124673v0();

    @NotNull
    /* renamed from: y0 */
    MemberScope mo124826y0(@NotNull TypeSubstitution typeSubstitution);
}
