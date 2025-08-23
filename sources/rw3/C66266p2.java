package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.C41399e;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61516e;
import pw3.InterfaceC61517f;

/* compiled from: Primitives.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r\"\b\b\u0000\u0010\u000b*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\"(\u0010\u0012\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"", "serialName", "Lpw3/e;", "kind", "Lpw3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lpw3/e;)Lpw3/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)V", "", "T", "Lkotlin/reflect/KClass;", "Lnw3/d;", "b", "(Lkotlin/reflect/KClass;)Lnw3/d;", "", "Ljava/util/Map;", "BUILTIN_SERIALIZERS", "kotlinx-serialization-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw3.p2 */
/* loaded from: classes11.dex */
public final class C66266p2 {

    /* renamed from: a */
    @NotNull
    public static final Map<KClass<?>, InterfaceC56343d<?>> f265804a = C66196b2.m207615i();

    @NotNull
    /* renamed from: a */
    public static final InterfaceC61517f m207817a(@NotNull String serialName, @NotNull AbstractC61516e kind) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        m207819c(serialName);
        return new PrimitiveDescriptor(serialName, kind);
    }

    /* renamed from: b */
    public static final <T> InterfaceC56343d<T> m207818b(@NotNull KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return (InterfaceC56343d) f265804a.get(kClass);
    }

    /* renamed from: c */
    public static final void m207819c(String str) {
        for (InterfaceC56343d<?> interfaceC56343d : f265804a.values()) {
            if (Intrinsics.m123810e(str, interfaceC56343d.getDescriptor().getSerialName())) {
                throw new IllegalArgumentException(C41399e.m130387f("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name " + str + " there already exists " + Reflection.m123839c(interfaceC56343d.getClass()).mo123794y() + ".\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
            }
        }
    }
}
