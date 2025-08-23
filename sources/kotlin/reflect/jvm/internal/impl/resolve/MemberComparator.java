package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Comparator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.AnnotationArgumentsRenderingPolicy;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererModifier;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* loaded from: classes11.dex */
public class MemberComparator implements Comparator<DeclarationDescriptor> {

    /* renamed from: d */
    public static final MemberComparator f163280d = new MemberComparator();

    /* renamed from: e */
    public static final DescriptorRenderer f163281e = DescriptorRenderer.f163152a.m128298b(new C41277a());

    public static class NameAndTypeMemberComparator implements Comparator<DeclarationDescriptor> {

        /* renamed from: d */
        public static final NameAndTypeMemberComparator f163282d = new NameAndTypeMemberComparator();

        private NameAndTypeMemberComparator() {
        }

        /* renamed from: c */
        public static Integer m128636c(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
            int iM128637d = m128637d(declarationDescriptor2) - m128637d(declarationDescriptor);
            if (iM128637d != 0) {
                return Integer.valueOf(iM128637d);
            }
            if (DescriptorUtils.m128585B(declarationDescriptor) && DescriptorUtils.m128585B(declarationDescriptor2)) {
                return 0;
            }
            int iCompareTo = declarationDescriptor.getName().compareTo(declarationDescriptor2.getName());
            if (iCompareTo != 0) {
                return Integer.valueOf(iCompareTo);
            }
            return null;
        }

        /* renamed from: d */
        public static int m128637d(DeclarationDescriptor declarationDescriptor) {
            if (DescriptorUtils.m128585B(declarationDescriptor)) {
                return 8;
            }
            if (declarationDescriptor instanceof ConstructorDescriptor) {
                return 7;
            }
            if (declarationDescriptor instanceof PropertyDescriptor) {
                return ((PropertyDescriptor) declarationDescriptor).mo124813h0() == null ? 6 : 5;
            }
            if (declarationDescriptor instanceof FunctionDescriptor) {
                return ((FunctionDescriptor) declarationDescriptor).mo124813h0() == null ? 4 : 3;
            }
            if (declarationDescriptor instanceof ClassDescriptor) {
                return 2;
            }
            return declarationDescriptor instanceof TypeAliasDescriptor ? 1 : 0;
        }

        @Override // java.util.Comparator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compare(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
            Integer numM128636c = m128636c(declarationDescriptor, declarationDescriptor2);
            if (numM128636c != null) {
                return numM128636c.intValue();
            }
            return 0;
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.MemberComparator$a */
    public static class C41277a implements Function1<DescriptorRendererOptions, Unit> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(DescriptorRendererOptions descriptorRendererOptions) {
            descriptorRendererOptions.mo128427n(false);
            descriptorRendererOptions.mo128409h(true);
            descriptorRendererOptions.mo128439r(AnnotationArgumentsRenderingPolicy.f163143g);
            descriptorRendererOptions.mo128406g(DescriptorRendererModifier.f163174g);
            return Unit.f159932a;
        }
    }

    private MemberComparator() {
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        Integer numM128636c = NameAndTypeMemberComparator.m128636c(declarationDescriptor, declarationDescriptor2);
        if (numM128636c != null) {
            return numM128636c.intValue();
        }
        if ((declarationDescriptor instanceof TypeAliasDescriptor) && (declarationDescriptor2 instanceof TypeAliasDescriptor)) {
            DescriptorRenderer descriptorRenderer = f163281e;
            int iCompareTo = descriptorRenderer.mo128294W(((TypeAliasDescriptor) declarationDescriptor).mo124968B0()).compareTo(descriptorRenderer.mo128294W(((TypeAliasDescriptor) declarationDescriptor2).mo124968B0()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        } else if ((declarationDescriptor instanceof CallableDescriptor) && (declarationDescriptor2 instanceof CallableDescriptor)) {
            CallableDescriptor callableDescriptor = (CallableDescriptor) declarationDescriptor;
            CallableDescriptor callableDescriptor2 = (CallableDescriptor) declarationDescriptor2;
            ReceiverParameterDescriptor receiverParameterDescriptorMo124813h0 = callableDescriptor.mo124813h0();
            ReceiverParameterDescriptor receiverParameterDescriptorMo124813h02 = callableDescriptor2.mo124813h0();
            if (receiverParameterDescriptorMo124813h0 != null) {
                DescriptorRenderer descriptorRenderer2 = f163281e;
                int iCompareTo2 = descriptorRenderer2.mo128294W(receiverParameterDescriptorMo124813h0.getType()).compareTo(descriptorRenderer2.mo128294W(receiverParameterDescriptorMo124813h02.getType()));
                if (iCompareTo2 != 0) {
                    return iCompareTo2;
                }
            }
            List<ValueParameterDescriptor> listMo124814j = callableDescriptor.mo124814j();
            List<ValueParameterDescriptor> listMo124814j2 = callableDescriptor2.mo124814j();
            for (int i14 = 0; i14 < Math.min(listMo124814j.size(), listMo124814j2.size()); i14++) {
                DescriptorRenderer descriptorRenderer3 = f163281e;
                int iCompareTo3 = descriptorRenderer3.mo128294W(listMo124814j.get(i14).getType()).compareTo(descriptorRenderer3.mo128294W(listMo124814j2.get(i14).getType()));
                if (iCompareTo3 != 0) {
                    return iCompareTo3;
                }
            }
            int size = listMo124814j.size() - listMo124814j2.size();
            if (size != 0) {
                return size;
            }
            List<TypeParameterDescriptor> typeParameters = callableDescriptor.getTypeParameters();
            List<TypeParameterDescriptor> typeParameters2 = callableDescriptor2.getTypeParameters();
            for (int i15 = 0; i15 < Math.min(typeParameters.size(), typeParameters2.size()); i15++) {
                List<KotlinType> upperBounds = typeParameters.get(i15).getUpperBounds();
                List<KotlinType> upperBounds2 = typeParameters2.get(i15).getUpperBounds();
                int size2 = upperBounds.size() - upperBounds2.size();
                if (size2 != 0) {
                    return size2;
                }
                for (int i16 = 0; i16 < upperBounds.size(); i16++) {
                    DescriptorRenderer descriptorRenderer4 = f163281e;
                    int iCompareTo4 = descriptorRenderer4.mo128294W(upperBounds.get(i16)).compareTo(descriptorRenderer4.mo128294W(upperBounds2.get(i16)));
                    if (iCompareTo4 != 0) {
                        return iCompareTo4;
                    }
                }
            }
            int size3 = typeParameters.size() - typeParameters2.size();
            if (size3 != 0) {
                return size3;
            }
            if ((callableDescriptor instanceof CallableMemberDescriptor) && (callableDescriptor2 instanceof CallableMemberDescriptor)) {
                int iOrdinal = ((CallableMemberDescriptor) callableDescriptor).mo124818h().ordinal() - ((CallableMemberDescriptor) callableDescriptor2).mo124818h().ordinal();
                if (iOrdinal != 0) {
                    return iOrdinal;
                }
            }
        } else {
            if (!(declarationDescriptor instanceof ClassDescriptor) || !(declarationDescriptor2 instanceof ClassDescriptor)) {
                throw new AssertionError(String.format("Unsupported pair of descriptors:\n'%s' Class: %s\n%s' Class: %s", declarationDescriptor, declarationDescriptor.getClass(), declarationDescriptor2, declarationDescriptor2.getClass()));
            }
            ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptor;
            ClassDescriptor classDescriptor2 = (ClassDescriptor) declarationDescriptor2;
            if (classDescriptor.mo124659h().ordinal() != classDescriptor2.mo124659h().ordinal()) {
                return classDescriptor.mo124659h().ordinal() - classDescriptor2.mo124659h().ordinal();
            }
            if (classDescriptor.mo124664n0() != classDescriptor2.mo124664n0()) {
                return classDescriptor.mo124664n0() ? 1 : -1;
            }
        }
        DescriptorRenderer descriptorRenderer5 = f163281e;
        int iCompareTo5 = descriptorRenderer5.mo128289Q(declarationDescriptor).compareTo(descriptorRenderer5.mo128289Q(declarationDescriptor2));
        return iCompareTo5 != 0 ? iCompareTo5 : DescriptorUtils.m128603g(declarationDescriptor).getName().compareTo(DescriptorUtils.m128603g(declarationDescriptor2).getName());
    }
}
