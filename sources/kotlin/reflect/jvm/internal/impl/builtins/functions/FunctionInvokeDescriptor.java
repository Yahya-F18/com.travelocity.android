package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.util.OperatorNameConventions;
import org.jetbrains.annotations.NotNull;

/* compiled from: FunctionInvokeDescriptor.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class FunctionInvokeDescriptor extends SimpleFunctionDescriptorImpl {

    /* renamed from: H */
    @NotNull
    public static final Factory f160875H = new Factory(null);

    /* compiled from: FunctionInvokeDescriptor.kt */
    @SourceDebugExtension
    public static final class Factory {
        public /* synthetic */ Factory(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FunctionInvokeDescriptor m124687a(@NotNull FunctionClassDescriptor functionClass, boolean z14) {
            Intrinsics.checkNotNullParameter(functionClass, "functionClass");
            List<TypeParameterDescriptor> listMo124670u = functionClass.mo124670u();
            FunctionInvokeDescriptor functionInvokeDescriptor = new FunctionInvokeDescriptor(functionClass, null, CallableMemberDescriptor.Kind.DECLARATION, z14, null);
            ReceiverParameterDescriptor receiverParameterDescriptorMo124823W = functionClass.mo124823W();
            List<ReceiverParameterDescriptor> listM123527n = C41063f.m123527n();
            List<? extends TypeParameterDescriptor> listM123527n2 = C41063f.m123527n();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo124670u) {
                if (((TypeParameterDescriptor) obj).mo124973k() != Variance.f163860i) {
                    break;
                }
                arrayList.add(obj);
            }
            Iterable<IndexedValue> iterableA1 = CollectionsKt.m123297A1(arrayList);
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(iterableA1, 10));
            for (IndexedValue indexedValue : iterableA1) {
                arrayList2.add(FunctionInvokeDescriptor.f160875H.m124688b(functionInvokeDescriptor, indexedValue.m123384c(), (TypeParameterDescriptor) indexedValue.m123385d()));
            }
            functionInvokeDescriptor.mo125117R0(null, receiverParameterDescriptorMo124823W, listM123527n, listM123527n2, arrayList2, ((TypeParameterDescriptor) CollectionsKt.m123304G0(listMo124670u)).mo124825t(), Modality.f161007h, DescriptorVisibilities.f160985e);
            functionInvokeDescriptor.mo125125Z0(true);
            return functionInvokeDescriptor;
        }

        /* renamed from: b */
        public final ValueParameterDescriptor m124688b(FunctionInvokeDescriptor functionInvokeDescriptor, int i14, TypeParameterDescriptor typeParameterDescriptor) {
            String lowerCase;
            String strM127888b = typeParameterDescriptor.getName().m127888b();
            Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
            if (Intrinsics.m123810e(strM127888b, "T")) {
                lowerCase = "instance";
            } else if (Intrinsics.m123810e(strM127888b, "E")) {
                lowerCase = "receiver";
            } else {
                lowerCase = strM127888b.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            Annotations annotationsM125012b = Annotations.f161070o0.m125012b();
            Name nameM127885m = Name.m127885m(lowerCase);
            Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
            SimpleType simpleTypeMo124825t = typeParameterDescriptor.mo124825t();
            Intrinsics.checkNotNullExpressionValue(simpleTypeMo124825t, "getDefaultType(...)");
            SourceElement NO_SOURCE = SourceElement.f161032a;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
            return new ValueParameterDescriptorImpl(functionInvokeDescriptor, null, i14, annotationsM125012b, nameM127885m, simpleTypeMo124825t, false, false, false, null, NO_SOURCE);
        }

        private Factory() {
        }
    }

    public /* synthetic */ FunctionInvokeDescriptor(DeclarationDescriptor declarationDescriptor, FunctionInvokeDescriptor functionInvokeDescriptor, CallableMemberDescriptor.Kind kind, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(declarationDescriptor, functionInvokeDescriptor, kind, z14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    @NotNull
    /* renamed from: L0 */
    public FunctionDescriptorImpl mo124683L0(@NotNull DeclarationDescriptor newOwner, FunctionDescriptor functionDescriptor, @NotNull CallableMemberDescriptor.Kind kind, Name name, @NotNull Annotations annotations, @NotNull SourceElement source) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(source, "source");
        return new FunctionInvokeDescriptor(newOwner, (FunctionInvokeDescriptor) functionDescriptor, kind, isSuspend());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    /* renamed from: M0 */
    public FunctionDescriptor mo124684M0(@NotNull FunctionDescriptorImpl.CopyConfiguration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        FunctionInvokeDescriptor functionInvokeDescriptor = (FunctionInvokeDescriptor) super.mo124684M0(configuration);
        if (functionInvokeDescriptor == null) {
            return null;
        }
        List<ValueParameterDescriptor> listMo124814j = functionInvokeDescriptor.mo124814j();
        Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
        List<ValueParameterDescriptor> list = listMo124814j;
        if ((list instanceof Collection) && list.isEmpty()) {
            return functionInvokeDescriptor;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            KotlinType type = ((ValueParameterDescriptor) it.next()).getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            if (FunctionTypesKt.m124491d(type) != null) {
                List<ValueParameterDescriptor> listMo124814j2 = functionInvokeDescriptor.mo124814j();
                Intrinsics.checkNotNullExpressionValue(listMo124814j2, "getValueParameters(...)");
                List<ValueParameterDescriptor> list2 = listMo124814j2;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it4 = list2.iterator();
                while (it4.hasNext()) {
                    KotlinType type2 = ((ValueParameterDescriptor) it4.next()).getType();
                    Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                    arrayList.add(FunctionTypesKt.m124491d(type2));
                }
                return functionInvokeDescriptor.m124685p1(arrayList);
            }
        }
        return functionInvokeDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExternal() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    public boolean isInline() {
        return false;
    }

    /* renamed from: p1 */
    public final FunctionDescriptor m124685p1(List<Name> list) {
        Name name;
        int size = mo124814j().size() - list.size();
        boolean z14 = true;
        if (size == 0) {
            List<ValueParameterDescriptor> listMo124814j = mo124814j();
            Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
            List<Pair> listB1 = CollectionsKt.m123299B1(list, listMo124814j);
            if ((listB1 instanceof Collection) && listB1.isEmpty()) {
                return this;
            }
            for (Pair pair : listB1) {
                if (!Intrinsics.m123810e((Name) pair.m122967a(), ((ValueParameterDescriptor) pair.m122968b()).getName())) {
                }
            }
            return this;
        }
        List<ValueParameterDescriptor> listMo124814j2 = mo124814j();
        Intrinsics.checkNotNullExpressionValue(listMo124814j2, "getValueParameters(...)");
        List<ValueParameterDescriptor> list2 = listMo124814j2;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (ValueParameterDescriptor valueParameterDescriptor : list2) {
            Name name2 = valueParameterDescriptor.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            int index = valueParameterDescriptor.getIndex();
            int i14 = index - size;
            if (i14 >= 0 && (name = list.get(i14)) != null) {
                name2 = name;
            }
            arrayList.add(valueParameterDescriptor.mo124987J(this, name2, index));
        }
        FunctionDescriptorImpl.CopyConfiguration copyConfigurationM125118S0 = m125118S0(TypeSubstitutor.f163843b);
        List<Name> list3 = list;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            z14 = false;
        } else {
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                if (((Name) it.next()) == null) {
                    break;
                }
            }
            z14 = false;
        }
        FunctionDescriptorImpl.CopyConfiguration copyConfigurationMo124893i = copyConfigurationM125118S0.m125147G(z14).mo124898n(arrayList).mo124893i(mo124810a());
        Intrinsics.checkNotNullExpressionValue(copyConfigurationMo124893i, "setOriginal(...)");
        FunctionDescriptor functionDescriptorMo124684M0 = super.mo124684M0(copyConfigurationMo124893i);
        Intrinsics.m123812g(functionDescriptorMo124684M0);
        return functionDescriptorMo124684M0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    /* renamed from: z */
    public boolean mo124686z() {
        return false;
    }

    public FunctionInvokeDescriptor(DeclarationDescriptor declarationDescriptor, FunctionInvokeDescriptor functionInvokeDescriptor, CallableMemberDescriptor.Kind kind, boolean z14) {
        super(declarationDescriptor, functionInvokeDescriptor, Annotations.f161070o0.m125012b(), OperatorNameConventions.f164135i, kind, SourceElement.f161032a);
        m125130f1(true);
        m125132h1(z14);
        mo125124Y0(false);
    }
}
