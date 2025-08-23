package p333j2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.jvm.JvmInline;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import p368k2.InterfaceC38617a;

/* compiled from: PreviewUtils.android.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0003\u001a\u0010\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u0002\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a5\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0014\u0010\u0005\u001a\u0010\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u0002\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b*\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"", "Ljava/lang/Class;", "Lk2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/Class;", "parameterProviderClass", "", "parameterProviderIndex", "", "", "b", "(Ljava/lang/Class;I)[Ljava/lang/Object;", "classToCheck", "d", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlin/sequences/Sequence;", "size", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/sequences/Sequence;I)[Ljava/lang/Object;", "ui-tooling_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j2.d */
/* loaded from: classes.dex */
public final class C35998d {
    /* renamed from: a */
    public static final Class<? extends InterfaceC38617a<?>> m107726a(@NotNull String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e14) {
            C35997c.INSTANCE.m107724a("Unable to find PreviewProvider '" + str + '\'', e14);
            return null;
        }
    }

    @NotNull
    /* renamed from: b */
    public static final Object[] m107727b(Class<? extends InterfaceC38617a<?>> cls, int i14) throws IllegalAccessException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (cls == null) {
            return new Object[0];
        }
        try {
            Constructor<?>[] constructors = cls.getConstructors();
            int length = constructors.length;
            int i15 = 0;
            boolean z14 = false;
            Constructor<?> constructor = null;
            while (true) {
                if (i15 < length) {
                    Constructor<?> constructor2 = constructors[i15];
                    if (constructor2.getParameterTypes().length == 0) {
                        if (z14) {
                            break;
                        }
                        z14 = true;
                        constructor = constructor2;
                    }
                    i15++;
                } else if (!z14) {
                }
            }
            constructor = null;
            if (constructor == null) {
                throw new IllegalArgumentException("PreviewParameterProvider constructor can not have parameters");
            }
            constructor.setAccessible(true);
            Object objNewInstance = constructor.newInstance(null);
            Intrinsics.m123813h(objNewInstance, "null cannot be cast to non-null type androidx.compose.ui.tooling.preview.PreviewParameterProvider<*>");
            InterfaceC38617a interfaceC38617a = (InterfaceC38617a) objNewInstance;
            if (i14 < 0) {
                return m107728c(interfaceC38617a.m115484a(), interfaceC38617a.getCount());
            }
            List listM123518e = C41062e.m123518e(SequencesKt___SequencesKt.m130136p(interfaceC38617a.m115484a(), i14));
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM123518e, 10));
            Iterator it = listM123518e.iterator();
            while (it.hasNext()) {
                arrayList.add(m107729d(it.next()));
            }
            return arrayList.toArray(new Object[0]);
        } catch (KotlinReflectionNotSupportedError unused) {
            throw new IllegalStateException("Deploying Compose Previews with PreviewParameterProvider arguments requires adding a dependency to the kotlin-reflect library.\nConsider adding 'debugImplementation \"org.jetbrains.kotlin:kotlin-reflect:$kotlin_version\"' to the module's build.gradle.");
        }
    }

    /* renamed from: c */
    public static final Object[] m107728c(Sequence<? extends Object> sequence, int i14) {
        Iterator<? extends Object> it = sequence.iterator();
        Object[] objArr = new Object[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            objArr[i15] = it.next();
        }
        return objArr;
    }

    /* renamed from: d */
    public static final Object m107729d(Object obj) throws NoSuchFieldException, SecurityException {
        if (obj != null) {
            for (Annotation annotation : obj.getClass().getAnnotations()) {
                if (annotation instanceof JvmInline) {
                    for (Field field : obj.getClass().getDeclaredFields()) {
                        if (field.getType().isPrimitive()) {
                            Field declaredField = obj.getClass().getDeclaredField(field.getName());
                            declaredField.setAccessible(true);
                            return declaredField.get(obj);
                        }
                    }
                    throw new NoSuchElementException("Array contains no element matching the predicate.");
                }
            }
        }
        return obj;
    }
}
