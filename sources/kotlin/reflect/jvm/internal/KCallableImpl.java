package kotlin.reflect.jvm.internal;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import cu3.C20691b;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41067j;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KCallable;
import kotlin.reflect.KParameter;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KVisibility;
import kotlin.reflect.full.IllegalCallableAccessException;
import kotlin.reflect.jvm.KTypesJvm;
import kotlin.reflect.jvm.ReflectJvmMapping;
import kotlin.reflect.jvm.internal.ReflectProperties;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.calls.ValueClassAwareCallerKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import nu3.C56212i;
import nu3.C56215j;
import nu3.C56218k;
import nu3.C56221l;
import nu3.C56224m;
import nu3.C56227n;
import nu3.C56230o;
import nu3.C56233p;
import nu3.C56236q;
import nu3.C56239r;
import org.jetbrains.annotations.NotNull;

/* compiled from: KCallableImpl.kt */
@Metadata(m122959d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00028\u00002\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001a\u001a\u00028\u00002\u0016\u0010\u0010\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001c\u001a\u00028\u00002\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u0012J3\u0010\u001f\u001a\u00028\u00002\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000f2\f\u0010\u001e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001dH\u0000¢\u0006\u0004\b\u001f\u0010 R.\u0010'\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020# $*\n\u0012\u0004\u0012\u00020#\u0018\u00010\"0\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R.\u0010*\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\n $*\n\u0012\u0004\u0012\u00020\n\u0018\u00010(0(0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010&R\"\u0010-\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010+0+0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010&R.\u00100\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020. $*\n\u0012\u0004\u0012\u00020.\u0018\u00010\"0\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010&R2\u00102\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0007 $*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00060!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010&R\u001a\u00107\u001a\b\u0012\u0004\u0012\u000204038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010;\u001a\u0006\u0012\u0002\b\u0003088&X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u001a\u0010=\u001a\b\u0012\u0002\b\u0003\u0018\u0001088&X¦\u0004¢\u0006\u0006\u001a\u0004\b<\u0010:R\u0014\u0010A\u001a\u00020>8&X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010D\u001a\u0002048&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020#0\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\n0\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010FR\u0014\u0010L\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020M0\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010FR\u0016\u0010S\u001a\u0004\u0018\u00010P8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0014\u0010T\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010CR\u0014\u0010U\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010CR\u0014\u0010V\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u0010CR\u0014\u0010X\u001a\u0002048DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bW\u0010CR\u0014\u0010\\\u001a\u00020Y8&X¦\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[¨\u0006]"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KCallableImpl;", "R", "Lkotlin/reflect/KCallable;", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "<init>", "()V", "", "", "Y", "()[Ljava/lang/Object;", "Lkotlin/reflect/KParameter;", "parameter", "", "d0", "(Lkotlin/reflect/KParameter;)I", "", "args", "U", "(Ljava/util/Map;)Ljava/lang/Object;", "Lkotlin/reflect/KType;", "type", "W", "(Lkotlin/reflect/KType;)Ljava/lang/Object;", "Ljava/lang/reflect/Type;", "X", "()Ljava/lang/reflect/Type;", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", "callBy", "Lkotlin/coroutines/Continuation;", "continuationArgument", "V", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "", "", "kotlin.jvm.PlatformType", "d", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "_annotations", "Ljava/util/ArrayList;", "e", "_parameters", "Lkotlin/reflect/jvm/internal/KTypeImpl;", PhoneLaunchActivity.TAG, "_returnType", "Lkotlin/reflect/jvm/internal/KTypeParameterImpl;", "g", "_typeParameters", "h", "_absentArguments", "Lkotlin/Lazy;", "", "i", "Lkotlin/Lazy;", "parametersNeedMFVCFlattening", "Lkotlin/reflect/jvm/internal/calls/Caller;", "Z", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "caller", "b0", "defaultCaller", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "a0", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "container", "f0", "()Z", "isBound", "getAnnotations", "()Ljava/util/List;", "annotations", "getParameters", "parameters", "getReturnType", "()Lkotlin/reflect/KType;", "returnType", "Lkotlin/reflect/KTypeParameter;", "getTypeParameters", "typeParameters", "Lkotlin/reflect/KVisibility;", "getVisibility", "()Lkotlin/reflect/KVisibility;", "visibility", "isFinal", "isOpen", "isAbstract", "e0", "isAnnotationConstructor", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;", "descriptor", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public abstract class KCallableImpl<R> implements KCallable<R>, KTypeParameterOwnerImpl {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ReflectProperties.LazySoftVal<List<Annotation>> _annotations;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ReflectProperties.LazySoftVal<ArrayList<KParameter>> _parameters;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ReflectProperties.LazySoftVal<KTypeImpl> _returnType;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ReflectProperties.LazySoftVal<List<KTypeParameterImpl>> _typeParameters;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final ReflectProperties.LazySoftVal<Object[]> _absentArguments;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy<Boolean> parametersNeedMFVCFlattening;

    public KCallableImpl() {
        ReflectProperties.LazySoftVal<List<Annotation>> lazySoftValM124355c = ReflectProperties.m124355c(new C56212i(this));
        Intrinsics.checkNotNullExpressionValue(lazySoftValM124355c, "lazySoft(...)");
        this._annotations = lazySoftValM124355c;
        ReflectProperties.LazySoftVal<ArrayList<KParameter>> lazySoftValM124355c2 = ReflectProperties.m124355c(new C56215j(this));
        Intrinsics.checkNotNullExpressionValue(lazySoftValM124355c2, "lazySoft(...)");
        this._parameters = lazySoftValM124355c2;
        ReflectProperties.LazySoftVal<KTypeImpl> lazySoftValM124355c3 = ReflectProperties.m124355c(new C56218k(this));
        Intrinsics.checkNotNullExpressionValue(lazySoftValM124355c3, "lazySoft(...)");
        this._returnType = lazySoftValM124355c3;
        ReflectProperties.LazySoftVal<List<KTypeParameterImpl>> lazySoftValM124355c4 = ReflectProperties.m124355c(new C56221l(this));
        Intrinsics.checkNotNullExpressionValue(lazySoftValM124355c4, "lazySoft(...)");
        this._typeParameters = lazySoftValM124355c4;
        ReflectProperties.LazySoftVal<Object[]> lazySoftValM124355c5 = ReflectProperties.m124355c(new C56224m(this));
        Intrinsics.checkNotNullExpressionValue(lazySoftValM124355c5, "lazySoft(...)");
        this._absentArguments = lazySoftValM124355c5;
        this.parametersNeedMFVCFlattening = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new C56227n(this));
    }

    /* renamed from: C */
    public static final List m124103C(KCallableImpl kCallableImpl) {
        return UtilKt.m124390e(kCallableImpl.mo124318h0());
    }

    /* renamed from: D */
    public static final ArrayList m124104D(KCallableImpl kCallableImpl) {
        int i14;
        CallableMemberDescriptor callableMemberDescriptorMo124131c0 = kCallableImpl.mo124318h0();
        ArrayList arrayList = new ArrayList();
        int i15 = 0;
        if (kCallableImpl.mo124134f0()) {
            i14 = 0;
        } else {
            ReceiverParameterDescriptor receiverParameterDescriptorM124394i = UtilKt.m124394i(callableMemberDescriptorMo124131c0);
            if (receiverParameterDescriptorM124394i != null) {
                arrayList.add(new KParameterImpl(kCallableImpl, 0, KParameter.Kind.f160424d, new C56230o(receiverParameterDescriptorM124394i)));
                i14 = 1;
            } else {
                i14 = 0;
            }
            ReceiverParameterDescriptor receiverParameterDescriptorMo124813h0 = callableMemberDescriptorMo124131c0.mo124813h0();
            if (receiverParameterDescriptorMo124813h0 != null) {
                arrayList.add(new KParameterImpl(kCallableImpl, i14, KParameter.Kind.f160425e, new C56233p(receiverParameterDescriptorMo124813h0)));
                i14++;
            }
        }
        int size = callableMemberDescriptorMo124131c0.mo124814j().size();
        while (i15 < size) {
            arrayList.add(new KParameterImpl(kCallableImpl, i14, KParameter.Kind.f160426f, new C56236q(callableMemberDescriptorMo124131c0, i15)));
            i15++;
            i14++;
        }
        if (kCallableImpl.m124133e0() && (callableMemberDescriptorMo124131c0 instanceof JavaCallableMemberDescriptor) && arrayList.size() > 1) {
            C41067j.m123543D(arrayList, new Comparator() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$lambda$5$$inlined$sortBy$1
                @Override // java.util.Comparator
                public final int compare(T t14, T t15) {
                    return C20691b.m60631d(((KParameter) t14).getName(), ((KParameter) t15).getName());
                }
            });
        }
        arrayList.trimToSize();
        return arrayList;
    }

    /* renamed from: G */
    public static final ParameterDescriptor m124107G(CallableMemberDescriptor callableMemberDescriptor, int i14) {
        ValueParameterDescriptor valueParameterDescriptor = callableMemberDescriptor.mo124814j().get(i14);
        Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor, "get(...)");
        return valueParameterDescriptor;
    }

    /* renamed from: H */
    public static final KTypeImpl m124108H(KCallableImpl kCallableImpl) {
        KotlinType returnType = kCallableImpl.mo124318h0().getReturnType();
        Intrinsics.m123812g(returnType);
        return new KTypeImpl(returnType, new C56239r(kCallableImpl));
    }

    /* renamed from: I */
    public static final Type m124109I(KCallableImpl kCallableImpl) {
        Type typeM124126X = kCallableImpl.m124126X();
        return typeM124126X == null ? kCallableImpl.mo124128Z().getReturnType() : typeM124126X;
    }

    /* renamed from: J */
    public static final List m124110J(KCallableImpl kCallableImpl) {
        List<TypeParameterDescriptor> typeParameters = kCallableImpl.mo124318h0().getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        List<TypeParameterDescriptor> list = typeParameters;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (TypeParameterDescriptor typeParameterDescriptor : list) {
            Intrinsics.m123812g(typeParameterDescriptor);
            arrayList.add(new KTypeParameterImpl(kCallableImpl, typeParameterDescriptor));
        }
        return arrayList;
    }

    /* renamed from: g0 */
    public static final boolean m124121g0(KCallableImpl kCallableImpl) {
        List<KParameter> parameters = kCallableImpl.getParameters();
        if ((parameters instanceof Collection) && parameters.isEmpty()) {
            return false;
        }
        Iterator<T> it = parameters.iterator();
        while (it.hasNext()) {
            if (UtilKt.m124396k(((KParameter) it.next()).getType())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: r */
    public static final Object[] m124122r(KCallableImpl kCallableImpl) {
        int iM124132d0;
        List<KParameter> parameters = kCallableImpl.getParameters();
        int size = parameters.size() + (kCallableImpl.isSuspend() ? 1 : 0);
        if (kCallableImpl.parametersNeedMFVCFlattening.getValue().booleanValue()) {
            iM124132d0 = 0;
            for (KParameter kParameter : parameters) {
                iM124132d0 += kParameter.getKind() == KParameter.Kind.f160426f ? kCallableImpl.m124132d0(kParameter) : 0;
            }
        } else {
            List<KParameter> list = parameters;
            if ((list instanceof Collection) && list.isEmpty()) {
                iM124132d0 = 0;
            } else {
                Iterator<T> it = list.iterator();
                iM124132d0 = 0;
                while (it.hasNext()) {
                    if (((KParameter) it.next()).getKind() == KParameter.Kind.f160426f && (iM124132d0 = iM124132d0 + 1) < 0) {
                        C41063f.m123536w();
                    }
                }
            }
        }
        int i14 = (iM124132d0 + 31) / 32;
        Object[] objArr = new Object[size + i14 + 1];
        for (KParameter kParameter2 : parameters) {
            if (kParameter2.mo123992m() && !UtilKt.m124397l(kParameter2.getType())) {
                objArr[kParameter2.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String()] = UtilKt.m124392g(ReflectJvmMapping.m124032f(kParameter2.getType()));
            } else if (kParameter2.mo123991i()) {
                objArr[kParameter2.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String()] = kCallableImpl.m124125W(kParameter2.getType());
            }
        }
        for (int i15 = 0; i15 < i14; i15++) {
            objArr[size + i15] = 0;
        }
        return objArr;
    }

    /* renamed from: U */
    public final R m124123U(Map<KParameter, ? extends Object> args) throws IllegalCallableAccessException, NegativeArraySizeException {
        Object objM124125W;
        List<KParameter> parameters = getParameters();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(parameters, 10));
        for (KParameter kParameter : parameters) {
            if (args.containsKey(kParameter)) {
                objM124125W = args.get(kParameter);
                if (objM124125W == null) {
                    throw new IllegalArgumentException("Annotation argument value cannot be null (" + kParameter + ')');
                }
            } else if (kParameter.mo123992m()) {
                objM124125W = null;
            } else {
                if (!kParameter.mo123991i()) {
                    throw new IllegalArgumentException("No argument provided for a required parameter: " + kParameter);
                }
                objM124125W = m124125W(kParameter.getType());
            }
            arrayList.add(objM124125W);
        }
        Caller<?> callerMo124130b0 = mo124130b0();
        if (callerMo124130b0 != null) {
            try {
                return (R) callerMo124130b0.call(arrayList.toArray(new Object[0]));
            } catch (IllegalAccessException e14) {
                throw new IllegalCallableAccessException(e14);
            }
        }
        throw new KotlinReflectionInternalError("This callable does not support a default call: " + mo124318h0());
    }

    /* renamed from: V */
    public final R m124124V(@NotNull Map<KParameter, ? extends Object> args, Continuation<?> continuationArgument) throws IllegalCallableAccessException {
        Intrinsics.checkNotNullParameter(args, "args");
        List<KParameter> parameters = getParameters();
        boolean z14 = false;
        if (parameters.isEmpty()) {
            try {
                return (R) mo124128Z().call(isSuspend() ? new Continuation[]{continuationArgument} : new Continuation[0]);
            } catch (IllegalAccessException e14) {
                throw new IllegalCallableAccessException(e14);
            }
        }
        int size = parameters.size() + (isSuspend() ? 1 : 0);
        Object[] objArrM124127Y = m124127Y();
        if (isSuspend()) {
            objArrM124127Y[parameters.size()] = continuationArgument;
        }
        boolean zBooleanValue = this.parametersNeedMFVCFlattening.getValue().booleanValue();
        int i14 = 0;
        for (KParameter kParameter : parameters) {
            int iM124132d0 = zBooleanValue ? m124132d0(kParameter) : 1;
            if (args.containsKey(kParameter)) {
                objArrM124127Y[kParameter.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String()] = args.get(kParameter);
            } else if (kParameter.mo123992m()) {
                if (zBooleanValue) {
                    int i15 = i14 + iM124132d0;
                    for (int i16 = i14; i16 < i15; i16++) {
                        int i17 = (i16 / 32) + size;
                        Object obj = objArrM124127Y[i17];
                        Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Int");
                        objArrM124127Y[i17] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i16 % 32)));
                    }
                } else {
                    int i18 = (i14 / 32) + size;
                    Object obj2 = objArrM124127Y[i18];
                    Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.Int");
                    objArrM124127Y[i18] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i14 % 32)));
                }
                z14 = true;
            } else if (!kParameter.mo123991i()) {
                throw new IllegalArgumentException("No argument provided for a required parameter: " + kParameter);
            }
            if (kParameter.getKind() == KParameter.Kind.f160426f) {
                i14 += iM124132d0;
            }
        }
        if (!z14) {
            try {
                Caller<?> callerMo124128Z = mo124128Z();
                Object[] objArrCopyOf = Arrays.copyOf(objArrM124127Y, size);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                return (R) callerMo124128Z.call(objArrCopyOf);
            } catch (IllegalAccessException e15) {
                throw new IllegalCallableAccessException(e15);
            }
        }
        Caller<?> callerMo124130b0 = mo124130b0();
        if (callerMo124130b0 != null) {
            try {
                return (R) callerMo124130b0.call(objArrM124127Y);
            } catch (IllegalAccessException e16) {
                throw new IllegalCallableAccessException(e16);
            }
        }
        throw new KotlinReflectionInternalError("This callable does not support a default call: " + mo124318h0());
    }

    /* renamed from: W */
    public final Object m124125W(KType type) throws NegativeArraySizeException {
        Class clsM123762b = JvmClassMappingKt.m123762b(KTypesJvm.m124026b(type));
        if (clsM123762b.isArray()) {
            Object objNewInstance = Array.newInstance(clsM123762b.getComponentType(), 0);
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "run(...)");
            return objNewInstance;
        }
        throw new KotlinReflectionInternalError("Cannot instantiate the default empty array of type " + clsM123762b.getSimpleName() + ", because it is not an array type");
    }

    /* renamed from: X */
    public final Type m124126X() {
        Type[] lowerBounds;
        if (isSuspend()) {
            Object objI0 = CollectionsKt.m123306I0(mo124128Z().mo124407b());
            ParameterizedType parameterizedType = objI0 instanceof ParameterizedType ? (ParameterizedType) objI0 : null;
            if (Intrinsics.m123810e(parameterizedType != null ? parameterizedType.getRawType() : null, Continuation.class)) {
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
                Object objM123218M0 = ArraysKt___ArraysKt.m123218M0(actualTypeArguments);
                WildcardType wildcardType = objM123218M0 instanceof WildcardType ? (WildcardType) objM123218M0 : null;
                if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                    return (Type) ArraysKt___ArraysKt.m123235V(lowerBounds);
                }
            }
        }
        return null;
    }

    /* renamed from: Y */
    public final Object[] m124127Y() {
        return (Object[]) this._absentArguments.invoke().clone();
    }

    @NotNull
    /* renamed from: Z */
    public abstract Caller<?> mo124128Z();

    @NotNull
    /* renamed from: a0 */
    public abstract KDeclarationContainerImpl getContainer();

    /* renamed from: b0 */
    public abstract Caller<?> mo124130b0();

    @NotNull
    /* renamed from: c0 */
    public abstract CallableMemberDescriptor mo124318h0();

    @Override // kotlin.reflect.KCallable
    public R call(@NotNull Object... args) throws IllegalCallableAccessException {
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            return (R) mo124128Z().call(args);
        } catch (IllegalAccessException e14) {
            throw new IllegalCallableAccessException(e14);
        }
    }

    @Override // kotlin.reflect.KCallable
    public R callBy(@NotNull Map<KParameter, ? extends Object> args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return m124133e0() ? m124123U(args) : m124124V(args, null);
    }

    /* renamed from: d0 */
    public final int m124132d0(KParameter parameter) {
        if (!this.parametersNeedMFVCFlattening.getValue().booleanValue()) {
            throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before");
        }
        if (!UtilKt.m124396k(parameter.getType())) {
            return 1;
        }
        KType type = parameter.getType();
        Intrinsics.m123813h(type, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
        List<Method> listM124464n = ValueClassAwareCallerKt.m124464n(TypeSubstitutionKt.m129669a(((KTypeImpl) type).getType()));
        Intrinsics.m123812g(listM124464n);
        return listM124464n.size();
    }

    /* renamed from: e0 */
    public final boolean m124133e0() {
        return Intrinsics.m123810e(getName(), "<init>") && getContainer().mo123786b().isAnnotation();
    }

    /* renamed from: f0 */
    public abstract boolean mo124134f0();

    @Override // kotlin.reflect.KAnnotatedElement
    @NotNull
    public List<Annotation> getAnnotations() {
        List<Annotation> listInvoke = this._annotations.invoke();
        Intrinsics.checkNotNullExpressionValue(listInvoke, "invoke(...)");
        return listInvoke;
    }

    @Override // kotlin.reflect.KCallable
    @NotNull
    public List<KParameter> getParameters() {
        ArrayList<KParameter> arrayListInvoke = this._parameters.invoke();
        Intrinsics.checkNotNullExpressionValue(arrayListInvoke, "invoke(...)");
        return arrayListInvoke;
    }

    @Override // kotlin.reflect.KCallable
    @NotNull
    public KType getReturnType() {
        KTypeImpl kTypeImplInvoke = this._returnType.invoke();
        Intrinsics.checkNotNullExpressionValue(kTypeImplInvoke, "invoke(...)");
        return kTypeImplInvoke;
    }

    @Override // kotlin.reflect.KCallable
    @NotNull
    public List<KTypeParameter> getTypeParameters() {
        List<KTypeParameterImpl> listInvoke = this._typeParameters.invoke();
        Intrinsics.checkNotNullExpressionValue(listInvoke, "invoke(...)");
        return listInvoke;
    }

    @Override // kotlin.reflect.KCallable
    public KVisibility getVisibility() {
        DescriptorVisibility visibility = mo124318h0().getVisibility();
        Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
        return UtilKt.m124403r(visibility);
    }

    @Override // kotlin.reflect.KCallable
    public boolean isAbstract() {
        return mo124318h0().mo124663l() == Modality.f161007h;
    }

    @Override // kotlin.reflect.KCallable
    public boolean isFinal() {
        return mo124318h0().mo124663l() == Modality.f161004e;
    }

    @Override // kotlin.reflect.KCallable
    public boolean isOpen() {
        return mo124318h0().mo124663l() == Modality.f161006g;
    }

    /* renamed from: E */
    public static final ParameterDescriptor m124105E(ReceiverParameterDescriptor receiverParameterDescriptor) {
        return receiverParameterDescriptor;
    }

    /* renamed from: F */
    public static final ParameterDescriptor m124106F(ReceiverParameterDescriptor receiverParameterDescriptor) {
        return receiverParameterDescriptor;
    }
}
