package kotlin.reflect;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.KTypeBase;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C41405k;
import mu3.C53215a;
import mu3.C53216b;
import mu3.C53217c;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypesJVM.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a)\u0010\u000b\u001a\u00020\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\"\u001e\u0010\u0015\u001a\u00020\u0003*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\"\u001e\u0010\u0015\u001a\u00020\u0003*\u00020\t8BX\u0083\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lkotlin/reflect/KType;", "", "forceWrapper", "Ljava/lang/reflect/Type;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/reflect/KType;Z)Ljava/lang/reflect/Type;", "Ljava/lang/Class;", "jClass", "", "Lkotlin/reflect/KTypeProjection;", Condition.JSON_PROPERTY_ARGUMENTS, "e", "(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Type;", "type", "", "h", "(Ljava/lang/reflect/Type;)Ljava/lang/String;", PhoneLaunchActivity.TAG, "(Lkotlin/reflect/KType;)Ljava/lang/reflect/Type;", "getJavaType$annotations", "(Lkotlin/reflect/KType;)V", "javaType", "g", "(Lkotlin/reflect/KTypeProjection;)Ljava/lang/reflect/Type;", "(Lkotlin/reflect/KTypeProjection;)V", "kotlin-stdlib"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class TypesJVMKt {

    /* compiled from: TypesJVM.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f160445a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.f160435e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.f160434d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.f160436f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f160445a = iArr;
        }
    }

    /* compiled from: TypesJVM.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: kotlin.reflect.TypesJVMKt$a */
    public /* synthetic */ class C41125a extends FunctionReferenceImpl implements Function1<Class<?>, Class<?>> {

        /* renamed from: d */
        public static final C41125a f160446d = new C41125a();

        public C41125a() {
            super(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Class<?> invoke(Class<?> p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            return p04.getComponentType();
        }
    }

    @ExperimentalStdlibApi
    /* renamed from: c */
    public static final Type m124007c(KType kType, boolean z14) {
        KClassifier kClassifierMo123898g = kType.mo123898g();
        if (kClassifierMo123898g instanceof KTypeParameter) {
            return new C53217c((KTypeParameter) kClassifierMo123898g);
        }
        if (!(kClassifierMo123898g instanceof KClass)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + kType);
        }
        KClass kClass = (KClass) kClassifierMo123898g;
        Class clsM123763c = z14 ? JvmClassMappingKt.m123763c(kClass) : JvmClassMappingKt.m123762b(kClass);
        List<KTypeProjection> arguments = kType.getArguments();
        if (arguments.isEmpty()) {
            return clsM123763c;
        }
        if (!clsM123763c.isArray()) {
            return m124009e(clsM123763c, arguments);
        }
        if (clsM123763c.getComponentType().isPrimitive()) {
            return clsM123763c;
        }
        KTypeProjection kTypeProjection = (KTypeProjection) CollectionsKt.m123326c1(arguments);
        if (kTypeProjection == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + kType);
        }
        KVariance variance = kTypeProjection.getVariance();
        KType type = kTypeProjection.getType();
        int i14 = variance == null ? -1 : WhenMappings.f160445a[variance.ordinal()];
        if (i14 == -1 || i14 == 1) {
            return clsM123763c;
        }
        if (i14 != 2 && i14 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Intrinsics.m123812g(type);
        Type typeM124008d = m124008d(type, false, 1, null);
        return typeM124008d instanceof Class ? clsM123763c : new C53215a(typeM124008d);
    }

    /* renamed from: d */
    public static /* synthetic */ Type m124008d(KType kType, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return m124007c(kType, z14);
    }

    @ExperimentalStdlibApi
    /* renamed from: e */
    public static final Type m124009e(Class<?> cls, List<KTypeProjection> list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            List<KTypeProjection> list2 = list;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(m124011g((KTypeProjection) it.next()));
            }
            return new C53216b(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            List<KTypeProjection> list3 = list;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list3, 10));
            Iterator<T> it4 = list3.iterator();
            while (it4.hasNext()) {
                arrayList2.add(m124011g((KTypeProjection) it4.next()));
            }
            return new C53216b(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        Type typeM124009e = m124009e(declaringClass, list.subList(length, list.size()));
        List<KTypeProjection> listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listSubList, 10));
        Iterator<T> it5 = listSubList.iterator();
        while (it5.hasNext()) {
            arrayList3.add(m124011g((KTypeProjection) it5.next()));
        }
        return new C53216b(cls, typeM124009e, arrayList3);
    }

    @NotNull
    /* renamed from: f */
    public static final Type m124010f(@NotNull KType kType) {
        Type typeMo123829a;
        Intrinsics.checkNotNullParameter(kType, "<this>");
        return (!(kType instanceof KTypeBase) || (typeMo123829a = ((KTypeBase) kType).mo123829a()) == null) ? m124008d(kType, false, 1, null) : typeMo123829a;
    }

    /* renamed from: g */
    public static final Type m124011g(KTypeProjection kTypeProjection) {
        KVariance kVarianceM123998d = kTypeProjection.m123998d();
        if (kVarianceM123998d == null) {
            return WildcardTypeImpl.f160447f.m124015a();
        }
        KType kTypeM123997c = kTypeProjection.m123997c();
        Intrinsics.m123812g(kTypeM123997c);
        int i14 = WhenMappings.f160445a[kVarianceM123998d.ordinal()];
        if (i14 == 1) {
            return new WildcardTypeImpl(null, m124007c(kTypeM123997c, true));
        }
        if (i14 == 2) {
            return m124007c(kTypeM123997c, true);
        }
        if (i14 == 3) {
            return new WildcardTypeImpl(m124007c(kTypeM123997c, true), null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: h */
    public static final String m124012h(Type type) {
        String name;
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (cls.isArray()) {
            Sequence sequenceM130115i = SequencesKt__SequencesKt.m130115i(type, C41125a.f160446d);
            name = ((Class) SequencesKt___SequencesKt.m130146z(sequenceM130115i)).getName() + C41405k.m130403F(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, SequencesKt___SequencesKt.m130134n(sequenceM130115i));
        } else {
            name = cls.getName();
        }
        Intrinsics.m123812g(name);
        return name;
    }
}
