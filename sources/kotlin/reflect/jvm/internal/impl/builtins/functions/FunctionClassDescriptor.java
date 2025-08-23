package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionTypeKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.utils.addToStdlib.AddToStdlibKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: FunctionClassDescriptor.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class FunctionClassDescriptor extends AbstractClassDescriptor {

    /* renamed from: q */
    @NotNull
    public static final Companion f160855q = new Companion(null);

    /* renamed from: r */
    @NotNull
    public static final ClassId f160856r;

    /* renamed from: s */
    @NotNull
    public static final ClassId f160857s;

    /* renamed from: i */
    @NotNull
    public final StorageManager f160858i;

    /* renamed from: j */
    @NotNull
    public final PackageFragmentDescriptor f160859j;

    /* renamed from: k */
    @NotNull
    public final FunctionTypeKind f160860k;

    /* renamed from: l */
    public final int f160861l;

    /* renamed from: m */
    @NotNull
    public final C41141a f160862m;

    /* renamed from: n */
    @NotNull
    public final FunctionClassScope f160863n;

    /* renamed from: o */
    @NotNull
    public final List<TypeParameterDescriptor> f160864o;

    /* renamed from: p */
    @NotNull
    public final FunctionClassKind f160865p;

    /* compiled from: FunctionClassDescriptor.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: FunctionClassDescriptor.kt */
    @SourceDebugExtension
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassDescriptor$a */
    public final class C41141a extends AbstractClassTypeConstructor {
        public C41141a() {
            super(FunctionClassDescriptor.this.f160858i);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor, kotlin.reflect.jvm.internal.impl.types.ClassifierBasedTypeConstructor, kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        @NotNull
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public FunctionClassDescriptor mo124677c() {
            return FunctionClassDescriptor.this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* renamed from: d */
        public boolean mo124678d() {
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        @NotNull
        public List<TypeParameterDescriptor> getParameters() {
            return FunctionClassDescriptor.this.f160864o;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        @NotNull
        /* renamed from: r */
        public Collection<KotlinType> mo124679r() {
            List listM123530q;
            FunctionTypeKind functionTypeKindM124652U0 = FunctionClassDescriptor.this.m124652U0();
            FunctionTypeKind.Function function = FunctionTypeKind.Function.f160880e;
            if (Intrinsics.m123810e(functionTypeKindM124652U0, function)) {
                listM123530q = C41062e.m123518e(FunctionClassDescriptor.f160856r);
            } else if (Intrinsics.m123810e(functionTypeKindM124652U0, FunctionTypeKind.KFunction.f160881e)) {
                listM123530q = C41063f.m123530q(FunctionClassDescriptor.f160857s, new ClassId(StandardNames.f160701A, function.m124691c(FunctionClassDescriptor.this.m124648Q0())));
            } else {
                FunctionTypeKind.SuspendFunction suspendFunction = FunctionTypeKind.SuspendFunction.f160883e;
                if (Intrinsics.m123810e(functionTypeKindM124652U0, suspendFunction)) {
                    listM123530q = C41062e.m123518e(FunctionClassDescriptor.f160856r);
                } else {
                    if (!Intrinsics.m123810e(functionTypeKindM124652U0, FunctionTypeKind.KSuspendFunction.f160882e)) {
                        AddToStdlibKt.m130079b(null, 1, null);
                        throw null;
                    }
                    listM123530q = C41063f.m123530q(FunctionClassDescriptor.f160857s, new ClassId(StandardNames.f160727s, suspendFunction.m124691c(FunctionClassDescriptor.this.m124648Q0())));
                }
            }
            ModuleDescriptor moduleDescriptorMo124658b = FunctionClassDescriptor.this.f160859j.mo124658b();
            List<ClassId> list = listM123530q;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (ClassId classId : list) {
                ClassDescriptor classDescriptorM124876b = FindClassInModuleKt.m124876b(moduleDescriptorMo124658b, classId);
                if (classDescriptorM124876b == null) {
                    throw new IllegalStateException(("Built-in class " + classId + " not found").toString());
                }
                List listJ1 = CollectionsKt.m123338j1(getParameters(), classDescriptorM124876b.mo124665o().getParameters().size());
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listJ1, 10));
                Iterator it = listJ1.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new TypeProjectionImpl(((TypeParameterDescriptor) it.next()).mo124825t()));
                }
                arrayList.add(KotlinTypeFactory.m129538h(TypeAttributes.f163804e.m129618j(), classDescriptorM124876b, arrayList2));
            }
            return CollectionsKt.m123352q1(arrayList);
        }

        @NotNull
        public String toString() {
            return mo124677c().toString();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        @NotNull
        /* renamed from: v */
        public SupertypeLoopChecker mo124680v() {
            return SupertypeLoopChecker.EMPTY.f161034a;
        }
    }

    static {
        FqName fqName = StandardNames.f160701A;
        Name nameM127885m = Name.m127885m("Function");
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        f160856r = new ClassId(fqName, nameM127885m);
        FqName fqName2 = StandardNames.f160732x;
        Name nameM127885m2 = Name.m127885m("KFunction");
        Intrinsics.checkNotNullExpressionValue(nameM127885m2, "identifier(...)");
        f160857s = new ClassId(fqName2, nameM127885m2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FunctionClassDescriptor(@NotNull StorageManager storageManager, @NotNull PackageFragmentDescriptor containingDeclaration, @NotNull FunctionTypeKind functionTypeKind, int i14) {
        super(storageManager, functionTypeKind.m124691c(i14));
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(functionTypeKind, "functionTypeKind");
        this.f160858i = storageManager;
        this.f160859j = containingDeclaration;
        this.f160860k = functionTypeKind;
        this.f160861l = i14;
        this.f160862m = new C41141a();
        this.f160863n = new FunctionClassScope(storageManager, this);
        ArrayList arrayList = new ArrayList();
        IntRange intRange = new IntRange(1, i14);
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            Variance variance = Variance.f163860i;
            StringBuilder sb4 = new StringBuilder();
            sb4.append('P');
            sb4.append(iNextInt);
            m124640K0(arrayList, this, variance, sb4.toString());
            arrayList2.add(Unit.f159932a);
        }
        m124640K0(arrayList, this, Variance.f163861j, "R");
        this.f160864o = CollectionsKt.m123352q1(arrayList);
        this.f160865p = FunctionClassKind.f160867d.m124682a(this.f160860k);
    }

    /* renamed from: K0 */
    public static final void m124640K0(ArrayList<TypeParameterDescriptor> arrayList, FunctionClassDescriptor functionClassDescriptor, Variance variance, String str) {
        arrayList.add(TypeParameterDescriptorImpl.m125292R0(functionClassDescriptor, Annotations.f161070o0.m125012b(), false, variance, Name.m127885m(str), arrayList.size(), functionClassDescriptor.f160858i));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: A */
    public /* bridge */ /* synthetic */ ClassConstructorDescriptor mo124646A() {
        return (ClassConstructorDescriptor) m124657Y0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: I0 */
    public boolean mo124647I0() {
        return false;
    }

    /* renamed from: Q0 */
    public final int m124648Q0() {
        return this.f160861l;
    }

    /* renamed from: R0 */
    public Void m124649R0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: S0, reason: merged with bridge method [inline-methods] */
    public List<ClassConstructorDescriptor> mo124666p() {
        return C41063f.m123527n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: T0, reason: merged with bridge method [inline-methods] */
    public PackageFragmentDescriptor mo124658b() {
        return this.f160859j;
    }

    @NotNull
    /* renamed from: U0 */
    public final FunctionTypeKind m124652U0() {
        return this.f160860k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: V0, reason: merged with bridge method [inline-methods] */
    public List<ClassDescriptor> mo124655X() {
        return C41063f.m123527n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public MemberScope.Empty mo124671u0() {
        return MemberScope.Empty.f163428b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    @NotNull
    /* renamed from: X0, reason: merged with bridge method [inline-methods] */
    public FunctionClassScope mo124668s0(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f160863n;
    }

    /* renamed from: Y0 */
    public Void m124657Y0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    @NotNull
    public Annotations getAnnotations() {
        return Annotations.f161070o0.m125012b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    @NotNull
    public DescriptorVisibility getVisibility() {
        DescriptorVisibility PUBLIC = DescriptorVisibilities.f160985e;
        Intrinsics.checkNotNullExpressionValue(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: h */
    public ClassKind mo124659h() {
        return ClassKind.f160971f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    @NotNull
    /* renamed from: i */
    public SourceElement mo124660i() {
        SourceElement NO_SOURCE = SourceElement.f161032a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: i0 */
    public ValueClassRepresentation<SimpleType> mo124661i0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExternal() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean isInline() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* renamed from: k0 */
    public boolean mo124662k0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    @NotNull
    /* renamed from: l */
    public Modality mo124663l() {
        return Modality.f161007h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: n0 */
    public boolean mo124664n0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    @NotNull
    /* renamed from: o */
    public TypeConstructor mo124665o() {
        return this.f160862m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: p0 */
    public boolean mo124667p0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* renamed from: t0 */
    public boolean mo124669t0() {
        return false;
    }

    @NotNull
    public String toString() {
        String strM127888b = getName().m127888b();
        Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
        return strM127888b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    @NotNull
    /* renamed from: u */
    public List<TypeParameterDescriptor> mo124670u() {
        return this.f160864o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: v */
    public boolean mo124672v() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: v0 */
    public /* bridge */ /* synthetic */ ClassDescriptor mo124673v0() {
        return (ClassDescriptor) m124649R0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    /* renamed from: y */
    public boolean mo124674y() {
        return false;
    }
}
