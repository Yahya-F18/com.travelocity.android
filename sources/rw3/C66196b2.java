package rw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlin.time.Duration;
import kotlin.uuid.Uuid;
import kotlinx.serialization.SerializationException;
import nw3.C56347h;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56344e;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;

/* compiled from: Platform.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001aM\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\r\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\n\b\u0001\u0010\t*\u0004\u0018\u00018\u0000*\u0012\u0012\u0004\u0012\u00028\u00010\nj\b\u0012\u0004\u0012\u00028\u0001`\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0011\u001a\u00020\u0010*\u0006\u0012\u0002\b\u00030\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0014\u001a\u00020\u0010*\u0006\u0012\u0002\b\u00030\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aO\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\"\u0010\u0016\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001aO\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00132\"\u0010\u0016\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001aO\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00132\"\u0010\u0016\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001a\u001a%\u0010\u001c\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010\u001e\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a#\u0010 \u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0002¢\u0006\u0004\b \u0010\u001f\u001aQ\u0010\"\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u00002\n\u0010!\u001a\u0006\u0012\u0002\b\u00030\u00132\"\u0010\u0016\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0002¢\u0006\u0004\b\"\u0010\u001a\u001aM\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010#\u001a\u00020\u00002\"\u0010\u0016\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0002¢\u0006\u0004\b$\u0010%\u001a!\u0010(\u001a\u0004\u0018\u00010\u0000*\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)\u001a)\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0002¢\u0006\u0004\b*\u0010+\u001a+\u0010,\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0002¢\u0006\u0004\b,\u0010+\u001a\u001d\u0010.\u001a\u00020\u00032\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\u0000¢\u0006\u0004\b.\u0010\u0005\u001a#\u00100\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060/H\u0000¢\u0006\u0004\b0\u00101¨\u00062"}, m122960d2 = {"", "T", "Lkotlin/reflect/KClass;", "", "l", "(Lkotlin/reflect/KClass;)Z", "Lnw3/d;", "b", "(Lkotlin/reflect/KClass;)Lnw3/d;", "E", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "eClass", "", "r", "(Ljava/util/ArrayList;Lkotlin/reflect/KClass;)[Ljava/lang/Object;", "", "p", "(Lkotlin/reflect/KClass;)Ljava/lang/Void;", "Ljava/lang/Class;", "q", "(Ljava/lang/Class;)Ljava/lang/Void;", "args", "d", "(Lkotlin/reflect/KClass;[Lnw3/d;)Lnw3/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Class;[Lnw3/d;)Lnw3/d;", PhoneLaunchActivity.TAG, "g", "(Ljava/lang/Class;)Ljava/lang/Object;", "m", "(Ljava/lang/Class;)Z", "n", "jClass", "k", "companion", "j", "(Ljava/lang/Object;[Lnw3/d;)Lnw3/d;", "", "companionName", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", "e", "(Ljava/lang/Class;)Lnw3/d;", "h", "rootClass", "o", "", "i", "()Ljava/util/Map;", "kotlinx-serialization-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw3.b2 */
/* loaded from: classes11.dex */
public final class C66196b2 {
    /* renamed from: a */
    public static final Object m207607a(Class<?> cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static final <T> InterfaceC56343d<T> m207608b(@NotNull KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return m207610d(kClass, new InterfaceC56343d[0]);
    }

    /* renamed from: c */
    public static final <T> InterfaceC56343d<T> m207609c(@NotNull Class<T> cls, @NotNull InterfaceC56343d<Object>... args) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(args, "args");
        if (cls.isEnum() && m207619m(cls)) {
            return m207611e(cls);
        }
        InterfaceC56343d<T> interfaceC56343dM207617k = m207617k(cls, (InterfaceC56343d[]) Arrays.copyOf(args, args.length));
        if (interfaceC56343dM207617k != null) {
            return interfaceC56343dM207617k;
        }
        InterfaceC56343d<T> interfaceC56343dM207614h = m207614h(cls);
        if (interfaceC56343dM207614h != null) {
            return interfaceC56343dM207614h;
        }
        InterfaceC56343d<T> interfaceC56343dM207612f = m207612f(cls, (InterfaceC56343d[]) Arrays.copyOf(args, args.length));
        if (interfaceC56343dM207612f != null) {
            return interfaceC56343dM207612f;
        }
        if (m207620n(cls)) {
            return new C56347h(JvmClassMappingKt.m123765e(cls));
        }
        return null;
    }

    /* renamed from: d */
    public static final <T> InterfaceC56343d<T> m207610d(@NotNull KClass<T> kClass, @NotNull InterfaceC56343d<Object>... args) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        Intrinsics.checkNotNullParameter(args, "args");
        return m207609c(JvmClassMappingKt.m123762b(kClass), (InterfaceC56343d[]) Arrays.copyOf(args, args.length));
    }

    /* renamed from: e */
    public static final <T> InterfaceC56343d<T> m207611e(Class<T> cls) {
        T[] enumConstants = cls.getEnumConstants();
        String canonicalName = cls.getCanonicalName();
        Intrinsics.checkNotNullExpressionValue(canonicalName, "getCanonicalName(...)");
        Intrinsics.m123813h(enumConstants, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
        return new C66229i0(canonicalName, (Enum[]) enumConstants);
    }

    /* renamed from: f */
    public static final <T> InterfaceC56343d<T> m207612f(Class<T> cls, InterfaceC56343d<Object>... interfaceC56343dArr) {
        Field field;
        InterfaceC56343d<T> interfaceC56343dM207616j;
        Object objM207613g = m207613g(cls);
        if (objM207613g != null && (interfaceC56343dM207616j = m207616j(objM207613g, (InterfaceC56343d[]) Arrays.copyOf(interfaceC56343dArr, interfaceC56343dArr.length))) != null) {
            return interfaceC56343dM207616j;
        }
        try {
            Class<?>[] declaredClasses = cls.getDeclaredClasses();
            Intrinsics.checkNotNullExpressionValue(declaredClasses, "getDeclaredClasses(...)");
            int length = declaredClasses.length;
            int i14 = 0;
            Class<?> cls2 = null;
            boolean z14 = false;
            while (true) {
                if (i14 < length) {
                    Class<?> cls3 = declaredClasses[i14];
                    if (Intrinsics.m123810e(cls3.getSimpleName(), "$serializer")) {
                        if (z14) {
                            break;
                        }
                        z14 = true;
                        cls2 = cls3;
                    }
                    i14++;
                } else if (!z14) {
                }
            }
            cls2 = null;
            Object obj = (cls2 == null || (field = cls2.getField("INSTANCE")) == null) ? null : field.get(null);
            if (obj instanceof InterfaceC56343d) {
                return (InterfaceC56343d) obj;
            }
        } catch (NoSuchFieldException unused) {
        }
        return null;
    }

    /* renamed from: g */
    public static final <T> Object m207613g(Class<T> cls) {
        Class<?> cls2;
        Class<?>[] declaredClasses = cls.getDeclaredClasses();
        Intrinsics.checkNotNullExpressionValue(declaredClasses, "getDeclaredClasses(...)");
        int length = declaredClasses.length;
        int i14 = 0;
        while (true) {
            if (i14 >= length) {
                cls2 = null;
                break;
            }
            cls2 = declaredClasses[i14];
            if (cls2.getAnnotation(InterfaceC66255n1.class) != null) {
                break;
            }
            i14++;
        }
        if (cls2 == null) {
            return null;
        }
        String simpleName = cls2.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return m207607a(cls, simpleName);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0096, code lost:
    
        r5 = null;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> nw3.InterfaceC56343d<T> m207614h(java.lang.Class<T> r11) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            java.lang.String r0 = r11.getCanonicalName()
            r1 = 0
            if (r0 == 0) goto Lae
            java.lang.String r2 = "java."
            r3 = 0
            r4 = 2
            boolean r2 = kotlin.text.C41405k.m130413P(r0, r2, r3, r4, r1)
            if (r2 != 0) goto Lae
            java.lang.String r2 = "kotlin."
            boolean r0 = kotlin.text.C41405k.m130413P(r0, r2, r3, r4, r1)
            if (r0 == 0) goto L1b
            goto Lae
        L1b:
            java.lang.reflect.Field[] r0 = r11.getDeclaredFields()
            java.lang.String r2 = "getDeclaredFields(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            int r2 = r0.length
            r6 = r1
            r4 = r3
            r5 = r4
        L28:
            r7 = 1
            if (r4 >= r2) goto L56
            r8 = r0[r4]
            java.lang.String r9 = r8.getName()
            java.lang.String r10 = "INSTANCE"
            boolean r9 = kotlin.jvm.internal.Intrinsics.m123810e(r9, r10)
            if (r9 == 0) goto L53
            java.lang.Class r9 = r8.getType()
            boolean r9 = kotlin.jvm.internal.Intrinsics.m123810e(r9, r11)
            if (r9 == 0) goto L53
            int r9 = r8.getModifiers()
            boolean r9 = java.lang.reflect.Modifier.isStatic(r9)
            if (r9 == 0) goto L53
            if (r5 == 0) goto L51
        L4f:
            r6 = r1
            goto L59
        L51:
            r5 = r7
            r6 = r8
        L53:
            int r4 = r4 + 1
            goto L28
        L56:
            if (r5 != 0) goto L59
            goto L4f
        L59:
            if (r6 != 0) goto L5c
            return r1
        L5c:
            java.lang.Object r0 = r6.get(r1)
            java.lang.reflect.Method[] r11 = r11.getMethods()
            java.lang.String r2 = "getMethods(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r2)
            int r2 = r11.length
            r5 = r1
            r4 = r3
        L6c:
            if (r3 >= r2) goto L9d
            r6 = r11[r3]
            java.lang.String r8 = r6.getName()
            java.lang.String r9 = "serializer"
            boolean r8 = kotlin.jvm.internal.Intrinsics.m123810e(r8, r9)
            if (r8 == 0) goto L9a
            java.lang.Class[] r8 = r6.getParameterTypes()
            java.lang.String r9 = "getParameterTypes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r9)
            int r8 = r8.length
            if (r8 != 0) goto L9a
            java.lang.Class r8 = r6.getReturnType()
            java.lang.Class<nw3.d> r9 = nw3.InterfaceC56343d.class
            boolean r8 = kotlin.jvm.internal.Intrinsics.m123810e(r8, r9)
            if (r8 == 0) goto L9a
            if (r4 == 0) goto L98
        L96:
            r5 = r1
            goto La0
        L98:
            r5 = r6
            r4 = r7
        L9a:
            int r3 = r3 + 1
            goto L6c
        L9d:
            if (r4 != 0) goto La0
            goto L96
        La0:
            if (r5 != 0) goto La3
            return r1
        La3:
            java.lang.Object r11 = r5.invoke(r0, r1)
            boolean r0 = r11 instanceof nw3.InterfaceC56343d
            if (r0 == 0) goto Lae
            nw3.d r11 = (nw3.InterfaceC56343d) r11
            return r11
        Lae:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: rw3.C66196b2.m207614h(java.lang.Class):nw3.d");
    }

    @NotNull
    /* renamed from: i */
    public static final Map<KClass<?>, InterfaceC56343d<?>> m207615i() {
        Map mapM123581c = C41076s.m123581c();
        mapM123581c.put(Reflection.m123839c(String.class), C58471a.m182785I(StringCompanionObject.f160334a));
        mapM123581c.put(Reflection.m123839c(Character.TYPE), C58471a.m182779C(CharCompanionObject.f160303a));
        mapM123581c.put(Reflection.m123839c(char[].class), C58471a.m182791d());
        mapM123581c.put(Reflection.m123839c(Double.TYPE), C58471a.m182780D(DoubleCompanionObject.f160312a));
        mapM123581c.put(Reflection.m123839c(double[].class), C58471a.m182792e());
        mapM123581c.put(Reflection.m123839c(Float.TYPE), C58471a.m182781E(FloatCompanionObject.f160314a));
        mapM123581c.put(Reflection.m123839c(float[].class), C58471a.m182793f());
        mapM123581c.put(Reflection.m123839c(Long.TYPE), C58471a.m182783G(LongCompanionObject.f160317a));
        mapM123581c.put(Reflection.m123839c(long[].class), C58471a.m182796i());
        mapM123581c.put(Reflection.m123839c(ULong.class), C58471a.m182811x(ULong.INSTANCE));
        mapM123581c.put(Reflection.m123839c(Integer.TYPE), C58471a.m182782F(IntCompanionObject.f160316a));
        mapM123581c.put(Reflection.m123839c(int[].class), C58471a.m182794g());
        mapM123581c.put(Reflection.m123839c(UInt.class), C58471a.m182810w(UInt.INSTANCE));
        mapM123581c.put(Reflection.m123839c(Short.TYPE), C58471a.m182784H(ShortCompanionObject.f160332a));
        mapM123581c.put(Reflection.m123839c(short[].class), C58471a.m182802o());
        mapM123581c.put(Reflection.m123839c(UShort.class), C58471a.m182812y(UShort.INSTANCE));
        mapM123581c.put(Reflection.m123839c(Byte.TYPE), C58471a.m182778B(ByteCompanionObject.f160301a));
        mapM123581c.put(Reflection.m123839c(byte[].class), C58471a.m182790c());
        mapM123581c.put(Reflection.m123839c(UByte.class), C58471a.m182809v(UByte.INSTANCE));
        mapM123581c.put(Reflection.m123839c(Boolean.TYPE), C58471a.m182777A(BooleanCompanionObject.f160300a));
        mapM123581c.put(Reflection.m123839c(boolean[].class), C58471a.m182789b());
        mapM123581c.put(Reflection.m123839c(Unit.class), C58471a.m182813z(Unit.f159932a));
        mapM123581c.put(Reflection.m123839c(Void.class), C58471a.m182799l());
        try {
            mapM123581c.put(Reflection.m123839c(Duration.class), C58471a.m182786J(Duration.INSTANCE));
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        try {
            mapM123581c.put(Reflection.m123839c(ULongArray.class), C58471a.m182806s());
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
        }
        try {
            mapM123581c.put(Reflection.m123839c(UIntArray.class), C58471a.m182805r());
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        try {
            mapM123581c.put(Reflection.m123839c(UShortArray.class), C58471a.m182807t());
        } catch (ClassNotFoundException | NoClassDefFoundError unused4) {
        }
        try {
            mapM123581c.put(Reflection.m123839c(UByteArray.class), C58471a.m182804q());
        } catch (ClassNotFoundException | NoClassDefFoundError unused5) {
        }
        try {
            mapM123581c.put(Reflection.m123839c(Uuid.class), C58471a.m182787K(Uuid.INSTANCE));
        } catch (ClassNotFoundException | NoClassDefFoundError unused6) {
        }
        return C41076s.m123580b(mapM123581c);
    }

    /* renamed from: j */
    public static final <T> InterfaceC56343d<T> m207616j(Object obj, InterfaceC56343d<Object>... interfaceC56343dArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class[] clsArr;
        try {
            if (interfaceC56343dArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = interfaceC56343dArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i14 = 0; i14 < length; i14++) {
                    clsArr2[i14] = InterfaceC56343d.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(interfaceC56343dArr, interfaceC56343dArr.length));
            if (objInvoke instanceof InterfaceC56343d) {
                return (InterfaceC56343d) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e14) {
            Throwable cause = e14.getCause();
            if (cause == null) {
                throw e14;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e14.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    /* renamed from: k */
    public static final <T> InterfaceC56343d<T> m207617k(Class<?> cls, InterfaceC56343d<Object>... interfaceC56343dArr) {
        Object objM207607a = m207607a(cls, "Companion");
        if (objM207607a == null) {
            return null;
        }
        return m207616j(objM207607a, (InterfaceC56343d[]) Arrays.copyOf(interfaceC56343dArr, interfaceC56343dArr.length));
    }

    /* renamed from: l */
    public static final <T> boolean m207618l(@NotNull KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return JvmClassMappingKt.m123762b(kClass).isInterface();
    }

    /* renamed from: m */
    public static final <T> boolean m207619m(Class<T> cls) {
        return cls.getAnnotation(InterfaceC56355p.class) == null && cls.getAnnotation(InterfaceC56344e.class) == null;
    }

    /* renamed from: n */
    public static final <T> boolean m207620n(Class<T> cls) {
        if (cls.getAnnotation(InterfaceC56344e.class) != null) {
            return true;
        }
        InterfaceC56355p interfaceC56355p = (InterfaceC56355p) cls.getAnnotation(InterfaceC56355p.class);
        return interfaceC56355p != null && Intrinsics.m123810e(Reflection.m123839c(interfaceC56355p.with()), Reflection.m123839c(C56347h.class));
    }

    /* renamed from: o */
    public static final boolean m207621o(@NotNull KClass<Object> rootClass) {
        Intrinsics.checkNotNullParameter(rootClass, "rootClass");
        return JvmClassMappingKt.m123762b(rootClass).isArray();
    }

    @NotNull
    /* renamed from: p */
    public static final Void m207622p(@NotNull KClass<?> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        C66201c2.m207653f(kClass);
        throw new KotlinNothingValueException();
    }

    @NotNull
    /* renamed from: q */
    public static final Void m207623q(@NotNull Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        throw new SerializationException(C66201c2.m207652e(JvmClassMappingKt.m123765e(cls)));
    }

    @NotNull
    /* renamed from: r */
    public static final <T, E extends T> E[] m207624r(@NotNull ArrayList<E> arrayList, @NotNull KClass<T> eClass) throws NegativeArraySizeException {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(eClass, "eClass");
        Object objNewInstance = Array.newInstance((Class<?>) JvmClassMappingKt.m123762b(eClass), arrayList.size());
        Intrinsics.m123813h(objNewInstance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        E[] eArr = (E[]) arrayList.toArray((Object[]) objNewInstance);
        Intrinsics.checkNotNullExpressionValue(eArr, "toArray(...)");
        return eArr;
    }
}
