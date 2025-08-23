package nw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61524m;
import pw3.C61512a;
import pw3.C61513b;
import pw3.C61523l;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;
import rw3.C66201c2;
import uw3.AbstractC76757e;

/* compiled from: ContextualSerializer.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B7\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\u0012\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001e\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR\u001a\u0010$\u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Lnw3/b;", "", "T", "Lnw3/d;", "Lkotlin/reflect/KClass;", "serializableClass", "fallbackSerializer", "", "typeArgumentsSerializers", "<init>", "(Lkotlin/reflect/KClass;Lnw3/d;[Lnw3/d;)V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Ljava/lang/Object;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Ljava/lang/Object;", "Luw3/e;", "serializersModule", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luw3/e;)Lnw3/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/reflect/KClass;", "b", "Lnw3/d;", "", "Ljava/util/List;", "Lpw3/f;", "d", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nw3.b */
/* loaded from: classes11.dex */
public final class C56339b<T> implements InterfaceC56343d<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final KClass<T> serializableClass;

    /* renamed from: b, reason: from kotlin metadata */
    public final InterfaceC56343d<T> fallbackSerializer;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC56343d<?>> typeArgumentsSerializers;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC61517f descriptor;

    public C56339b(@NotNull KClass<T> serializableClass, InterfaceC56343d<T> interfaceC56343d, @NotNull InterfaceC56343d<?>[] typeArgumentsSerializers) {
        Intrinsics.checkNotNullParameter(serializableClass, "serializableClass");
        Intrinsics.checkNotNullParameter(typeArgumentsSerializers, "typeArgumentsSerializers");
        this.serializableClass = serializableClass;
        this.fallbackSerializer = interfaceC56343d;
        this.typeArgumentsSerializers = ArraysKt___ArraysJvmKt.m123146d(typeArgumentsSerializers);
        this.descriptor = C61513b.m192106c(C61523l.m192132d("kotlinx.serialization.ContextualSerializer", AbstractC61524m.a.f244613a, new InterfaceC61517f[0], new Function1() { // from class: nw3.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C56339b.m175535b(this.f223333d, (C61512a) obj);
            }
        }), serializableClass);
    }

    /* renamed from: b */
    public static final Unit m175535b(C56339b c56339b, C61512a buildSerialDescriptor) {
        InterfaceC61517f descriptor;
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        InterfaceC56343d<T> interfaceC56343d = c56339b.fallbackSerializer;
        List<Annotation> annotations = (interfaceC56343d == null || (descriptor = interfaceC56343d.getDescriptor()) == null) ? null : descriptor.getAnnotations();
        if (annotations == null) {
            annotations = C41063f.m123527n();
        }
        buildSerialDescriptor.m192103h(annotations);
        return Unit.f159932a;
    }

    /* renamed from: c */
    public final InterfaceC56343d<T> m175536c(AbstractC76757e serializersModule) {
        InterfaceC56343d<T> interfaceC56343dMo240486b = serializersModule.mo240486b(this.serializableClass, this.typeArgumentsSerializers);
        if (interfaceC56343dMo240486b != null) {
            return interfaceC56343dMo240486b;
        }
        InterfaceC56343d<T> interfaceC56343d = this.fallbackSerializer;
        if (interfaceC56343d != null) {
            return interfaceC56343d;
        }
        C66201c2.m207653f(this.serializableClass);
        throw new KotlinNothingValueException();
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public T deserialize(@NotNull InterfaceC63335e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return (T) decoder.mo196944o(m175536c(decoder.getSerializersModule()));
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return this.descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull T value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.mo196967f(m175536c(encoder.getSerializersModule()), value);
    }
}
