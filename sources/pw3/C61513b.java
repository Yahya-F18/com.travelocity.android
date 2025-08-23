package pw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import rw3.C66276r2;
import uw3.AbstractC76757e;

/* compiled from: ContextAware.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0007\u001a\u00020\u0001*\u00020\u00012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\"$\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005*\u00020\u00018FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, m122960d2 = {"Luw3/e;", "Lpw3/f;", "descriptor", "b", "(Luw3/e;Lpw3/f;)Lpw3/f;", "Lkotlin/reflect/KClass;", "context", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpw3/f;Lkotlin/reflect/KClass;)Lpw3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpw3/f;)Lkotlin/reflect/KClass;", "getCapturedKClass$annotations", "(Lpw3/f;)V", "capturedKClass", "kotlinx-serialization-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw3.b */
/* loaded from: classes11.dex */
public final class C61513b {
    /* renamed from: a */
    public static final KClass<?> m192104a(@NotNull InterfaceC61517f interfaceC61517f) {
        Intrinsics.checkNotNullParameter(interfaceC61517f, "<this>");
        if (interfaceC61517f instanceof ContextDescriptor) {
            return ((ContextDescriptor) interfaceC61517f).kClass;
        }
        if (interfaceC61517f instanceof C66276r2) {
            return m192104a(((C66276r2) interfaceC61517f).getOriginal());
        }
        return null;
    }

    /* renamed from: b */
    public static final InterfaceC61517f m192105b(@NotNull AbstractC76757e abstractC76757e, @NotNull InterfaceC61517f descriptor) {
        InterfaceC56343d interfaceC56343dM240490c;
        Intrinsics.checkNotNullParameter(abstractC76757e, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        KClass<?> kClassM192104a = m192104a(descriptor);
        if (kClassM192104a == null || (interfaceC56343dM240490c = AbstractC76757e.m240490c(abstractC76757e, kClassM192104a, null, 2, null)) == null) {
            return null;
        }
        return interfaceC56343dM240490c.getDescriptor();
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC61517f m192106c(@NotNull InterfaceC61517f interfaceC61517f, @NotNull KClass<?> context) {
        Intrinsics.checkNotNullParameter(interfaceC61517f, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return new ContextDescriptor(interfaceC61517f, context);
    }
}
