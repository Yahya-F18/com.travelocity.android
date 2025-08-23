package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.C41064g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;
import tu3.C74191j;

/* compiled from: ValueParameterDescriptorImpl.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public class ValueParameterDescriptorImpl extends VariableDescriptorImpl implements ValueParameterDescriptor {

    /* renamed from: o */
    @NotNull
    public static final Companion f161374o = new Companion(null);

    /* renamed from: i */
    public final int f161375i;

    /* renamed from: j */
    public final boolean f161376j;

    /* renamed from: k */
    public final boolean f161377k;

    /* renamed from: l */
    public final boolean f161378l;

    /* renamed from: m */
    public final KotlinType f161379m;

    /* renamed from: n */
    @NotNull
    public final ValueParameterDescriptor f161380n;

    /* compiled from: ValueParameterDescriptorImpl.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final ValueParameterDescriptorImpl m125304a(@NotNull CallableDescriptor containingDeclaration, ValueParameterDescriptor valueParameterDescriptor, int i14, @NotNull Annotations annotations, @NotNull Name name, @NotNull KotlinType outType, boolean z14, boolean z15, boolean z16, KotlinType kotlinType, @NotNull SourceElement source, Function0<? extends List<? extends VariableDescriptor>> function0) {
            Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
            Intrinsics.checkNotNullParameter(annotations, "annotations");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(outType, "outType");
            Intrinsics.checkNotNullParameter(source, "source");
            return function0 == null ? new ValueParameterDescriptorImpl(containingDeclaration, valueParameterDescriptor, i14, annotations, name, outType, z14, z15, z16, kotlinType, source) : new WithDestructuringDeclaration(containingDeclaration, valueParameterDescriptor, i14, annotations, name, outType, z14, z15, z16, kotlinType, source, function0);
        }

        private Companion() {
        }
    }

    /* compiled from: ValueParameterDescriptorImpl.kt */
    public static final class WithDestructuringDeclaration extends ValueParameterDescriptorImpl {

        /* renamed from: p */
        @NotNull
        public final Lazy f161381p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WithDestructuringDeclaration(@NotNull CallableDescriptor containingDeclaration, ValueParameterDescriptor valueParameterDescriptor, int i14, @NotNull Annotations annotations, @NotNull Name name, @NotNull KotlinType outType, boolean z14, boolean z15, boolean z16, KotlinType kotlinType, @NotNull SourceElement source, @NotNull Function0<? extends List<? extends VariableDescriptor>> destructuringVariables) {
            super(containingDeclaration, valueParameterDescriptor, i14, annotations, name, outType, z14, z15, z16, kotlinType, source);
            Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
            Intrinsics.checkNotNullParameter(annotations, "annotations");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(outType, "outType");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(destructuringVariables, "destructuringVariables");
            this.f161381p = LazyKt__LazyJVMKt.m122956b(destructuringVariables);
        }

        /* renamed from: P0 */
        public static final List m125306P0(WithDestructuringDeclaration withDestructuringDeclaration) {
            return withDestructuringDeclaration.m125307Q0();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor
        @NotNull
        /* renamed from: J */
        public ValueParameterDescriptor mo124987J(@NotNull CallableDescriptor newOwner, @NotNull Name newName, int i14) {
            Intrinsics.checkNotNullParameter(newOwner, "newOwner");
            Intrinsics.checkNotNullParameter(newName, "newName");
            Annotations annotations = getAnnotations();
            Intrinsics.checkNotNullExpressionValue(annotations, "<get-annotations>(...)");
            KotlinType type = getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            boolean zMo124988S = mo124988S();
            boolean zMo124990z0 = mo124990z0();
            boolean zMo124989x0 = mo124989x0();
            KotlinType kotlinTypeMo124986C0 = mo124986C0();
            SourceElement NO_SOURCE = SourceElement.f161032a;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
            return new WithDestructuringDeclaration(newOwner, null, i14, annotations, newName, type, zMo124988S, zMo124990z0, zMo124989x0, kotlinTypeMo124986C0, NO_SOURCE, new C74191j(this));
        }

        @NotNull
        /* renamed from: Q0 */
        public final List<VariableDescriptor> m125307Q0() {
            return (List) this.f161381p.getValue();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValueParameterDescriptorImpl(@NotNull CallableDescriptor containingDeclaration, ValueParameterDescriptor valueParameterDescriptor, int i14, @NotNull Annotations annotations, @NotNull Name name, @NotNull KotlinType outType, boolean z14, boolean z15, boolean z16, KotlinType kotlinType, @NotNull SourceElement source) {
        super(containingDeclaration, annotations, name, outType, source);
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(outType, "outType");
        Intrinsics.checkNotNullParameter(source, "source");
        this.f161375i = i14;
        this.f161376j = z14;
        this.f161377k = z15;
        this.f161378l = z16;
        this.f161379m = kotlinType;
        this.f161380n = valueParameterDescriptor == null ? this : valueParameterDescriptor;
    }

    @JvmStatic
    @NotNull
    /* renamed from: L0 */
    public static final ValueParameterDescriptorImpl m125301L0(@NotNull CallableDescriptor callableDescriptor, ValueParameterDescriptor valueParameterDescriptor, int i14, @NotNull Annotations annotations, @NotNull Name name, @NotNull KotlinType kotlinType, boolean z14, boolean z15, boolean z16, KotlinType kotlinType2, @NotNull SourceElement sourceElement, Function0<? extends List<? extends VariableDescriptor>> function0) {
        return f161374o.m125304a(callableDescriptor, valueParameterDescriptor, i14, annotations, name, kotlinType, z14, z15, z16, kotlinType2, sourceElement, function0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor
    /* renamed from: C0 */
    public KotlinType mo124986C0() {
        return this.f161379m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    /* renamed from: D */
    public boolean mo124991D() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor
    @NotNull
    /* renamed from: J */
    public ValueParameterDescriptor mo124987J(@NotNull CallableDescriptor newOwner, @NotNull Name newName, int i14) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(newName, "newName");
        Annotations annotations = getAnnotations();
        Intrinsics.checkNotNullExpressionValue(annotations, "<get-annotations>(...)");
        KotlinType type = getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        boolean zMo124988S = mo124988S();
        boolean zMo124990z0 = mo124990z0();
        boolean zMo124989x0 = mo124989x0();
        KotlinType kotlinTypeMo124986C0 = mo124986C0();
        SourceElement NO_SOURCE = SourceElement.f161032a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        return new ValueParameterDescriptorImpl(newOwner, null, i14, annotations, newName, type, zMo124988S, zMo124990z0, zMo124989x0, kotlinTypeMo124986C0, NO_SOURCE);
    }

    /* renamed from: M0 */
    public Void m125302M0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    @NotNull
    /* renamed from: N0, reason: merged with bridge method [inline-methods] */
    public ValueParameterDescriptor mo124820c(@NotNull TypeSubstitutor substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        if (substitutor.m129687k()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor
    /* renamed from: S */
    public boolean mo124988S() {
        if (!this.f161376j) {
            return false;
        }
        CallableDescriptor callableDescriptorMo124658b = mo124658b();
        Intrinsics.m123813h(callableDescriptorMo124658b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableMemberDescriptor");
        return ((CallableMemberDescriptor) callableDescriptorMo124658b).mo124818h().m124819a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* renamed from: Y */
    public <R, D> R mo124833Y(@NotNull DeclarationDescriptorVisitor<R, D> visitor, D d14) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        return visitor.mo124837e(this, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    @NotNull
    /* renamed from: g */
    public Collection<ValueParameterDescriptor> mo124812g() {
        Collection<? extends CallableDescriptor> collectionMo124812g = mo124658b().mo124812g();
        Intrinsics.checkNotNullExpressionValue(collectionMo124812g, "getOverriddenDescriptors(...)");
        Collection<? extends CallableDescriptor> collection = collectionMo124812g;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((CallableDescriptor) it.next()).mo124814j().get(getIndex()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor
    public int getIndex() {
        return this.f161375i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    @NotNull
    public DescriptorVisibility getVisibility() {
        DescriptorVisibility LOCAL = DescriptorVisibilities.f160986f;
        Intrinsics.checkNotNullExpressionValue(LOCAL, "LOCAL");
        return LOCAL;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    /* renamed from: w0 */
    public /* bridge */ /* synthetic */ ConstantValue mo124994w0() {
        return (ConstantValue) m125302M0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor
    /* renamed from: x0 */
    public boolean mo124989x0() {
        return this.f161378l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor
    /* renamed from: z0 */
    public boolean mo124990z0() {
        return this.f161377k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: b */
    public CallableDescriptor mo124658b() {
        DeclarationDescriptor declarationDescriptorMo124658b = super.mo124658b();
        Intrinsics.m123813h(declarationDescriptorMo124658b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (CallableDescriptor) declarationDescriptorMo124658b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: a */
    public ValueParameterDescriptor mo124810a() {
        ValueParameterDescriptor valueParameterDescriptor = this.f161380n;
        return valueParameterDescriptor == this ? this : valueParameterDescriptor.mo124810a();
    }
}
