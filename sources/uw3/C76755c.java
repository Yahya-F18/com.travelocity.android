package uw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import nw3.InterfaceC56341c;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56356q;
import org.jetbrains.annotations.NotNull;
import uw3.AbstractC76753a;

/* compiled from: SerializersModule.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001Bî\u0001\u0012\u0016\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012*\u0010\u0007\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0018\u0012\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00020\u0002\u0012.\u0010\u000b\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\t0\bj\u0006\u0012\u0002\b\u0003`\n0\u0002\u0012&\u0010\r\u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00020\u0002\u0012A\u0010\u0013\u001a=\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012/\u0012-\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00110\bj\u0006\u0012\u0002\b\u0003`\u00120\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J9\u0010\u001c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t\"\b\b\u0000\u0010\u0019*\u00020\u00182\u000e\u0010\u001a\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00032\u0006\u0010\u001b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ;\u0010\u001f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0011\"\b\b\u0000\u0010\u0019*\u00020\u00182\u000e\u0010\u001a\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001f\u0010 JA\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0019*\u00020\u00182\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0010\u0010#\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b)\u0010*R$\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010+R8\u0010\u0007\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0018\u0012\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u0010+R<\u0010\u000b\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\t0\bj\u0006\u0012\u0002\b\u0003`\n0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010+R4\u0010\r\u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+RO\u0010\u0013\u001a=\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012/\u0012-\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00110\bj\u0006\u0012\u0002\b\u0003`\u00120\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010+R\u001a\u0010\u0015\u001a\u00020\u00148\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u001c\u0010.\u001a\u0004\b-\u0010/¨\u00060"}, m122960d2 = {"Luw3/c;", "Luw3/e;", "", "Lkotlin/reflect/KClass;", "Luw3/a;", "class2ContextualFactory", "Lnw3/d;", "polyBase2Serializers", "Lkotlin/Function1;", "Lnw3/q;", "Lkotlinx/serialization/modules/PolymorphicSerializerProvider;", "polyBase2DefaultSerializerProvider", "", "polyBase2NamedSerializers", "Lkotlin/ParameterName;", "name", "className", "Lnw3/c;", "Lkotlinx/serialization/modules/PolymorphicDeserializerProvider;", "polyBase2DefaultDeserializerProvider", "", "hasInterfaceContextualSerializers", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Z)V", "", "T", "baseClass", "value", PhoneLaunchActivity.TAG, "(Lkotlin/reflect/KClass;Ljava/lang/Object;)Lnw3/q;", "serializedClassName", "e", "(Lkotlin/reflect/KClass;Ljava/lang/String;)Lnw3/c;", "kClass", "", "typeArgumentsSerializers", "b", "(Lkotlin/reflect/KClass;Ljava/util/List;)Lnw3/d;", "Luw3/i;", "collector", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luw3/i;)V", "Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Z", "()Z", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uw3.c */
/* loaded from: classes11.dex */
public final class C76755c extends AbstractC76757e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<KClass<?>, AbstractC76753a> class2ContextualFactory;

    /* renamed from: b, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final Map<KClass<?>, Map<KClass<?>, InterfaceC56343d<?>>> polyBase2Serializers;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<KClass<?>, Function1<?, InterfaceC56356q<?>>> polyBase2DefaultSerializerProvider;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<KClass<?>, Map<String, InterfaceC56343d<?>>> polyBase2NamedSerializers;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<KClass<?>, Function1<String, InterfaceC56341c<?>>> polyBase2DefaultDeserializerProvider;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean hasInterfaceContextualSerializers;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C76755c(@NotNull Map<KClass<?>, ? extends AbstractC76753a> class2ContextualFactory, @NotNull Map<KClass<?>, ? extends Map<KClass<?>, ? extends InterfaceC56343d<?>>> polyBase2Serializers, @NotNull Map<KClass<?>, ? extends Function1<?, ? extends InterfaceC56356q<?>>> polyBase2DefaultSerializerProvider, @NotNull Map<KClass<?>, ? extends Map<String, ? extends InterfaceC56343d<?>>> polyBase2NamedSerializers, @NotNull Map<KClass<?>, ? extends Function1<? super String, ? extends InterfaceC56341c<?>>> polyBase2DefaultDeserializerProvider, boolean z14) {
        super(null);
        Intrinsics.checkNotNullParameter(class2ContextualFactory, "class2ContextualFactory");
        Intrinsics.checkNotNullParameter(polyBase2Serializers, "polyBase2Serializers");
        Intrinsics.checkNotNullParameter(polyBase2DefaultSerializerProvider, "polyBase2DefaultSerializerProvider");
        Intrinsics.checkNotNullParameter(polyBase2NamedSerializers, "polyBase2NamedSerializers");
        Intrinsics.checkNotNullParameter(polyBase2DefaultDeserializerProvider, "polyBase2DefaultDeserializerProvider");
        this.class2ContextualFactory = class2ContextualFactory;
        this.polyBase2Serializers = polyBase2Serializers;
        this.polyBase2DefaultSerializerProvider = polyBase2DefaultSerializerProvider;
        this.polyBase2NamedSerializers = polyBase2NamedSerializers;
        this.polyBase2DefaultDeserializerProvider = polyBase2DefaultDeserializerProvider;
        this.hasInterfaceContextualSerializers = z14;
    }

    @Override // uw3.AbstractC76757e
    /* renamed from: a */
    public void mo240485a(@NotNull InterfaceC76761i collector) {
        Intrinsics.checkNotNullParameter(collector, "collector");
        for (Map.Entry<KClass<?>, AbstractC76753a> entry : this.class2ContextualFactory.entrySet()) {
            KClass<?> key = entry.getKey();
            AbstractC76753a value = entry.getValue();
            if (value instanceof AbstractC76753a.a) {
                Intrinsics.m123813h(key, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                InterfaceC56343d<?> interfaceC56343dM240481b = ((AbstractC76753a.a) value).m240481b();
                Intrinsics.m123813h(interfaceC56343dM240481b, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                collector.mo234252b(key, interfaceC56343dM240481b);
            } else {
                if (!(value instanceof AbstractC76753a.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                collector.mo234255e(key, ((AbstractC76753a.b) value).m240482b());
            }
        }
        for (Map.Entry<KClass<?>, Map<KClass<?>, InterfaceC56343d<?>>> entry2 : this.polyBase2Serializers.entrySet()) {
            KClass<?> key2 = entry2.getKey();
            for (Map.Entry<KClass<?>, InterfaceC56343d<?>> entry3 : entry2.getValue().entrySet()) {
                KClass<?> key3 = entry3.getKey();
                InterfaceC56343d<?> value2 = entry3.getValue();
                Intrinsics.m123813h(key2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                Intrinsics.m123813h(key3, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                Intrinsics.m123813h(value2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                collector.mo234254d(key2, key3, value2);
            }
        }
        for (Map.Entry<KClass<?>, Function1<?, InterfaceC56356q<?>>> entry4 : this.polyBase2DefaultSerializerProvider.entrySet()) {
            KClass<?> key4 = entry4.getKey();
            Function1<?, InterfaceC56356q<?>> value3 = entry4.getValue();
            Intrinsics.m123813h(key4, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            Intrinsics.m123813h(value3, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"value\")] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>");
            collector.mo234253c(key4, (Function1) TypeIntrinsics.m123877f(value3, 1));
        }
        for (Map.Entry<KClass<?>, Function1<String, InterfaceC56341c<?>>> entry5 : this.polyBase2DefaultDeserializerProvider.entrySet()) {
            KClass<?> key5 = entry5.getKey();
            Function1<String, InterfaceC56341c<?>> value4 = entry5.getValue();
            Intrinsics.m123813h(key5, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            Intrinsics.m123813h(value4, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"className\")] kotlin.String?, kotlinx.serialization.DeserializationStrategy<kotlin.Any>?>");
            collector.mo234251a(key5, (Function1) TypeIntrinsics.m123877f(value4, 1));
        }
    }

    @Override // uw3.AbstractC76757e
    /* renamed from: b */
    public <T> InterfaceC56343d<T> mo240486b(@NotNull KClass<T> kClass, @NotNull List<? extends InterfaceC56343d<?>> typeArgumentsSerializers) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(typeArgumentsSerializers, "typeArgumentsSerializers");
        AbstractC76753a abstractC76753a = this.class2ContextualFactory.get(kClass);
        InterfaceC56343d<T> interfaceC56343d = abstractC76753a != null ? (InterfaceC56343d<T>) abstractC76753a.mo240480a(typeArgumentsSerializers) : null;
        if (interfaceC56343d != null) {
            return interfaceC56343d;
        }
        return null;
    }

    @Override // uw3.AbstractC76757e
    /* renamed from: d, reason: from getter */
    public boolean getHasInterfaceContextualSerializers() {
        return this.hasInterfaceContextualSerializers;
    }

    @Override // uw3.AbstractC76757e
    /* renamed from: e */
    public <T> InterfaceC56341c<T> mo240488e(@NotNull KClass<? super T> baseClass, String serializedClassName) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Map<String, InterfaceC56343d<?>> map = this.polyBase2NamedSerializers.get(baseClass);
        InterfaceC56343d<?> interfaceC56343d = map != null ? map.get(serializedClassName) : null;
        if (interfaceC56343d == null) {
            interfaceC56343d = null;
        }
        if (interfaceC56343d != null) {
            return interfaceC56343d;
        }
        Function1<String, InterfaceC56341c<?>> function1 = this.polyBase2DefaultDeserializerProvider.get(baseClass);
        Function1<String, InterfaceC56341c<?>> function12 = TypeIntrinsics.m123884m(function1, 1) ? function1 : null;
        if (function12 != null) {
            return (InterfaceC56341c) function12.invoke(serializedClassName);
        }
        return null;
    }

    @Override // uw3.AbstractC76757e
    /* renamed from: f */
    public <T> InterfaceC56356q<T> mo240489f(@NotNull KClass<? super T> baseClass, @NotNull T value) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!baseClass.mo123793x(value)) {
            return null;
        }
        Map<KClass<?>, InterfaceC56343d<?>> map = this.polyBase2Serializers.get(baseClass);
        InterfaceC56343d<?> interfaceC56343d = map != null ? map.get(Reflection.m123839c(value.getClass())) : null;
        if (interfaceC56343d == null) {
            interfaceC56343d = null;
        }
        if (interfaceC56343d != null) {
            return interfaceC56343d;
        }
        Function1<?, InterfaceC56356q<?>> function1 = this.polyBase2DefaultSerializerProvider.get(baseClass);
        Function1<?, InterfaceC56356q<?>> function12 = TypeIntrinsics.m123884m(function1, 1) ? function1 : null;
        if (function12 != null) {
            return (InterfaceC56356q) function12.invoke(value);
        }
        return null;
    }
}
