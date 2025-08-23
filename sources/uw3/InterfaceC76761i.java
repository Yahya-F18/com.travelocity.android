package uw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import nw3.InterfaceC56341c;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56356q;
import org.jetbrains.annotations.NotNull;
import uw3.InterfaceC76761i;

/* compiled from: SerializersModuleCollector.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J5\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0002*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJX\u0010\u0010\u001a\u00020\u0007\"\b\b\u0000\u0010\u0002*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032/\u0010\u000f\u001a+\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\nH&¢\u0006\u0004\b\u0010\u0010\u0011JM\u0010\u0017\u001a\u00020\u0007\"\b\b\u0000\u0010\u0012*\u00020\u0001\"\b\b\u0001\u0010\u0013*\u00028\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H&¢\u0006\u0004\b\u0017\u0010\u0018JR\u0010\u001c\u001a\u00020\u0007\"\b\b\u0000\u0010\u0012*\u00020\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032)\u0010\u001b\u001a%\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0019\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001a0\nH&¢\u0006\u0004\b\u001c\u0010\u0011JT\u0010!\u001a\u00020\u0007\"\b\b\u0000\u0010\u0012*\u00020\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032+\u0010 \u001a'\u0012\u0015\u0012\u0013\u0018\u00010\u001d¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001e\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001f0\nH&¢\u0006\u0004\b!\u0010\u0011¨\u0006\""}, m122960d2 = {"Luw3/i;", "", "T", "Lkotlin/reflect/KClass;", "kClass", "Lnw3/d;", "serializer", "", "b", "(Lkotlin/reflect/KClass;Lnw3/d;)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "typeArgumentsSerializers", "provider", "e", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V", "Base", "Sub", "baseClass", "actualClass", "actualSerializer", "d", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lnw3/d;)V", "value", "Lnw3/q;", "defaultSerializerProvider", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "className", "Lnw3/c;", "defaultDeserializerProvider", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uw3.i */
/* loaded from: classes11.dex */
public interface InterfaceC76761i {

    /* compiled from: SerializersModuleCollector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uw3.i$a */
    public static final class a {
        /* renamed from: b */
        public static <T> void m240500b(@NotNull InterfaceC76761i interfaceC76761i, @NotNull KClass<T> kClass, @NotNull final InterfaceC56343d<T> serializer) {
            Intrinsics.checkNotNullParameter(kClass, "kClass");
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            interfaceC76761i.mo234255e(kClass, new Function1() { // from class: uw3.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InterfaceC76761i.a.m240501c(serializer, (List) obj);
                }
            });
        }

        /* renamed from: c */
        public static InterfaceC56343d m240501c(InterfaceC56343d interfaceC56343d, List it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return interfaceC56343d;
        }
    }

    /* renamed from: a */
    <Base> void mo234251a(@NotNull KClass<Base> baseClass, @NotNull Function1<? super String, ? extends InterfaceC56341c<? extends Base>> defaultDeserializerProvider);

    /* renamed from: b */
    <T> void mo234252b(@NotNull KClass<T> kClass, @NotNull InterfaceC56343d<T> serializer);

    /* renamed from: c */
    <Base> void mo234253c(@NotNull KClass<Base> baseClass, @NotNull Function1<? super Base, ? extends InterfaceC56356q<? super Base>> defaultSerializerProvider);

    /* renamed from: d */
    <Base, Sub extends Base> void mo234254d(@NotNull KClass<Base> baseClass, @NotNull KClass<Sub> actualClass, @NotNull InterfaceC56343d<Sub> actualSerializer);

    /* renamed from: e */
    <T> void mo234255e(@NotNull KClass<T> kClass, @NotNull Function1<? super List<? extends InterfaceC56343d<?>>, ? extends InterfaceC56343d<?>> provider);
}
