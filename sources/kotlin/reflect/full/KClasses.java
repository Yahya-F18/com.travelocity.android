package kotlin.reflect.full;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.KClassImpl;
import org.jetbrains.annotations.NotNull;

/* compiled from: KClasses.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\">\u0010\t\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u00040\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006\"\u001c\u0010\u000e\u001a\u00020\u000b*\u0006\u0012\u0002\b\u00030\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u001c\u0010\u0010\u001a\u00020\u000b*\u0006\u0012\u0002\b\u00030\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u0011"}, m122960d2 = {"", "T", "Lkotlin/reflect/KClass;", "", "Lkotlin/reflect/KProperty1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/reflect/KClass;)Ljava/util/Collection;", "getMemberProperties$annotations", "(Lkotlin/reflect/KClass;)V", "memberProperties", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "", "b", "(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z", "isExtension", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "isNotExtension", "kotlin-reflection"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class KClasses {
    @NotNull
    /* renamed from: a */
    public static final <T> Collection<KProperty1<T, ?>> m124016a(@NotNull KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        Collection<KCallableImpl<?>> collectionM124187H = ((KClassImpl) kClass).m124142X().getValue().m124187H();
        ArrayList arrayList = new ArrayList();
        for (T t14 : collectionM124187H) {
            KCallableImpl kCallableImpl = (KCallableImpl) t14;
            if (m124018c(kCallableImpl) && (kCallableImpl instanceof KProperty1)) {
                arrayList.add(t14);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final boolean m124017b(KCallableImpl<?> kCallableImpl) {
        return kCallableImpl.mo124318h0().mo124813h0() != null;
    }

    /* renamed from: c */
    public static final boolean m124018c(KCallableImpl<?> kCallableImpl) {
        return !m124017b(kCallableImpl);
    }
}
