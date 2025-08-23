package uw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.C41079v;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import nw3.InterfaceC56341c;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56356q;
import org.jetbrains.annotations.NotNull;
import rw3.C66196b2;
import uw3.AbstractC76753a;

/* compiled from: SerializersModuleBuilders.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000b\u001a\u00020\n\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJX\u0010\u0013\u001a\u00020\n\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062/\u0010\u0012\u001a+\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014JM\u0010\u001a\u001a\u00020\n\"\b\b\u0000\u0010\u0015*\u00020\u0004\"\b\b\u0001\u0010\u0016*\u00028\u00002\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJR\u0010\u001f\u001a\u00020\n\"\b\b\u0000\u0010\u0015*\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062)\u0010\u001e\u001a%\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001c\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d0\rH\u0016¢\u0006\u0004\b\u001f\u0010\u0014JT\u0010$\u001a\u00020\n\"\b\b\u0000\u0010\u0015*\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062+\u0010#\u001a'\u0012\u0015\u0012\u0013\u0018\u00010 ¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(!\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\"0\rH\u0016¢\u0006\u0004\b$\u0010\u0014J9\u0010)\u001a\u00020\n\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u0012\u001a\u00020&2\b\b\u0002\u0010(\u001a\u00020'H\u0001¢\u0006\u0004\b)\u0010*JZ\u0010+\u001a\u00020\n\"\b\b\u0000\u0010\u0015*\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062)\u0010\u001e\u001a%\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001c\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d0\r2\u0006\u0010(\u001a\u00020'H\u0001¢\u0006\u0004\b+\u0010,J\\\u0010-\u001a\u00020\n\"\b\b\u0000\u0010\u0015*\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062+\u0010#\u001a'\u0012\u0015\u0012\u0013\u0018\u00010 ¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(!\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\"0\r2\u0006\u0010(\u001a\u00020'H\u0001¢\u0006\u0004\b-\u0010,JW\u00100\u001a\u00020\n\"\b\b\u0000\u0010\u0015*\u00020\u0004\"\b\b\u0001\u0010\u0016*\u00028\u00002\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00010\b2\b\b\u0002\u0010(\u001a\u00020'H\u0001¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0001¢\u0006\u0004\b3\u00104R$\u00107\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020&058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00106R8\u00108\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0018\u0012\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b05058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00106R<\u0010:\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u001d0\rj\u0006\u0012\u0002\b\u0003`9058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00106R4\u0010;\u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020 \u0012\b\u0012\u0006\u0012\u0002\b\u00030\b05058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00106RO\u0010=\u001a=\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012/\u0012-\u0012\u0015\u0012\u0013\u0018\u00010 ¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(!\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\"0\rj\u0006\u0012\u0002\b\u0003`<058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00106R\u0016\u0010?\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010>¨\u0006@"}, m122960d2 = {"Luw3/f;", "Luw3/i;", "<init>", "()V", "", "T", "Lkotlin/reflect/KClass;", "kClass", "Lnw3/d;", "serializer", "", "b", "(Lkotlin/reflect/KClass;Lnw3/d;)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "typeArgumentsSerializers", "provider", "e", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V", "Base", "Sub", "baseClass", "actualClass", "actualSerializer", "d", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lnw3/d;)V", "value", "Lnw3/q;", "defaultSerializerProvider", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "className", "Lnw3/c;", "defaultDeserializerProvider", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "forClass", "Luw3/a;", "", "allowOverwrite", "k", "(Lkotlin/reflect/KClass;Luw3/a;Z)V", "h", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;Z)V", "g", "concreteClass", "concreteSerializer", "i", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lnw3/d;Z)V", "Luw3/e;", PhoneLaunchActivity.TAG, "()Luw3/e;", "", "Ljava/util/Map;", "class2ContextualProvider", "polyBase2Serializers", "Lkotlinx/serialization/modules/PolymorphicSerializerProvider;", "polyBase2DefaultSerializerProvider", "polyBase2NamedSerializers", "Lkotlinx/serialization/modules/PolymorphicDeserializerProvider;", "polyBase2DefaultDeserializerProvider", "Z", "hasInterfaceContextualSerializers", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uw3.f */
/* loaded from: classes11.dex */
public final class C76758f implements InterfaceC76761i {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<KClass<?>, AbstractC76753a> class2ContextualProvider = new HashMap();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<KClass<?>, Map<KClass<?>, InterfaceC56343d<?>>> polyBase2Serializers = new HashMap();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<KClass<?>, Function1<?, InterfaceC56356q<?>>> polyBase2DefaultSerializerProvider = new HashMap();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<KClass<?>, Map<String, InterfaceC56343d<?>>> polyBase2NamedSerializers = new HashMap();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<KClass<?>, Function1<String, InterfaceC56341c<?>>> polyBase2DefaultDeserializerProvider = new HashMap();

    /* renamed from: f, reason: from kotlin metadata */
    public boolean hasInterfaceContextualSerializers;

    @PublishedApi
    public C76758f() {
    }

    /* renamed from: j */
    public static /* synthetic */ void m240491j(C76758f c76758f, KClass kClass, KClass kClass2, InterfaceC56343d interfaceC56343d, boolean z14, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        c76758f.m240496i(kClass, kClass2, interfaceC56343d, z14);
    }

    /* renamed from: l */
    public static /* synthetic */ void m240492l(C76758f c76758f, KClass kClass, AbstractC76753a abstractC76753a, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        c76758f.m240497k(kClass, abstractC76753a, z14);
    }

    @Override // uw3.InterfaceC76761i
    /* renamed from: a */
    public <Base> void mo234251a(@NotNull KClass<Base> baseClass, @NotNull Function1<? super String, ? extends InterfaceC56341c<? extends Base>> defaultDeserializerProvider) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultDeserializerProvider, "defaultDeserializerProvider");
        m240494g(baseClass, defaultDeserializerProvider, false);
    }

    @Override // uw3.InterfaceC76761i
    /* renamed from: b */
    public <T> void mo234252b(@NotNull KClass<T> kClass, @NotNull InterfaceC56343d<T> serializer) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        m240492l(this, kClass, new AbstractC76753a.a(serializer), false, 4, null);
    }

    @Override // uw3.InterfaceC76761i
    /* renamed from: c */
    public <Base> void mo234253c(@NotNull KClass<Base> baseClass, @NotNull Function1<? super Base, ? extends InterfaceC56356q<? super Base>> defaultSerializerProvider) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultSerializerProvider, "defaultSerializerProvider");
        m240495h(baseClass, defaultSerializerProvider, false);
    }

    @Override // uw3.InterfaceC76761i
    /* renamed from: d */
    public <Base, Sub extends Base> void mo234254d(@NotNull KClass<Base> baseClass, @NotNull KClass<Sub> actualClass, @NotNull InterfaceC56343d<Sub> actualSerializer) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(actualClass, "actualClass");
        Intrinsics.checkNotNullParameter(actualSerializer, "actualSerializer");
        m240491j(this, baseClass, actualClass, actualSerializer, false, 8, null);
    }

    @Override // uw3.InterfaceC76761i
    /* renamed from: e */
    public <T> void mo234255e(@NotNull KClass<T> kClass, @NotNull Function1<? super List<? extends InterfaceC56343d<?>>, ? extends InterfaceC56343d<?>> provider) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(provider, "provider");
        m240492l(this, kClass, new AbstractC76753a.b(provider), false, 4, null);
    }

    @PublishedApi
    @NotNull
    /* renamed from: f */
    public final AbstractC76757e m240493f() {
        return new C76755c(this.class2ContextualProvider, this.polyBase2Serializers, this.polyBase2DefaultSerializerProvider, this.polyBase2NamedSerializers, this.polyBase2DefaultDeserializerProvider, this.hasInterfaceContextualSerializers);
    }

    @JvmName
    /* renamed from: g */
    public final <Base> void m240494g(@NotNull KClass<Base> baseClass, @NotNull Function1<? super String, ? extends InterfaceC56341c<? extends Base>> defaultDeserializerProvider, boolean allowOverwrite) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultDeserializerProvider, "defaultDeserializerProvider");
        Function1<String, InterfaceC56341c<?>> function1 = this.polyBase2DefaultDeserializerProvider.get(baseClass);
        if (function1 == null || Intrinsics.m123810e(function1, defaultDeserializerProvider) || allowOverwrite) {
            this.polyBase2DefaultDeserializerProvider.put(baseClass, defaultDeserializerProvider);
            return;
        }
        throw new IllegalArgumentException("Default deserializers provider for " + baseClass + " is already registered: " + function1);
    }

    @JvmName
    /* renamed from: h */
    public final <Base> void m240495h(@NotNull KClass<Base> baseClass, @NotNull Function1<? super Base, ? extends InterfaceC56356q<? super Base>> defaultSerializerProvider, boolean allowOverwrite) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultSerializerProvider, "defaultSerializerProvider");
        Function1<?, InterfaceC56356q<?>> function1 = this.polyBase2DefaultSerializerProvider.get(baseClass);
        if (function1 == null || Intrinsics.m123810e(function1, defaultSerializerProvider) || allowOverwrite) {
            this.polyBase2DefaultSerializerProvider.put(baseClass, defaultSerializerProvider);
            return;
        }
        throw new IllegalArgumentException("Default serializers provider for " + baseClass + " is already registered: " + function1);
    }

    @JvmName
    /* renamed from: i */
    public final <Base, Sub extends Base> void m240496i(@NotNull KClass<Base> baseClass, @NotNull KClass<Sub> concreteClass, @NotNull InterfaceC56343d<Sub> concreteSerializer, boolean allowOverwrite) {
        Object next;
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(concreteClass, "concreteClass");
        Intrinsics.checkNotNullParameter(concreteSerializer, "concreteSerializer");
        String serialName = concreteSerializer.getDescriptor().getSerialName();
        Map<KClass<?>, Map<KClass<?>, InterfaceC56343d<?>>> map = this.polyBase2Serializers;
        Map<KClass<?>, InterfaceC56343d<?>> map2 = map.get(baseClass);
        if (map2 == null) {
            map2 = new HashMap<>();
            map.put(baseClass, map2);
        }
        Map<KClass<?>, InterfaceC56343d<?>> map3 = map2;
        InterfaceC56343d<?> interfaceC56343d = map3.get(concreteClass);
        Map<KClass<?>, Map<String, InterfaceC56343d<?>>> map4 = this.polyBase2NamedSerializers;
        Map<String, InterfaceC56343d<?>> map5 = map4.get(baseClass);
        if (map5 == null) {
            map5 = new HashMap<>();
            map4.put(baseClass, map5);
        }
        Map<String, InterfaceC56343d<?>> map6 = map5;
        if (allowOverwrite) {
            if (interfaceC56343d != null) {
                map6.remove(interfaceC56343d.getDescriptor().getSerialName());
            }
            map3.put(concreteClass, concreteSerializer);
            map6.put(serialName, concreteSerializer);
            return;
        }
        if (interfaceC56343d != null) {
            if (!Intrinsics.m123810e(interfaceC56343d, concreteSerializer)) {
                throw new C76756d(baseClass, concreteClass);
            }
            map6.remove(interfaceC56343d.getDescriptor().getSerialName());
        }
        InterfaceC56343d<?> interfaceC56343d2 = map6.get(serialName);
        if (interfaceC56343d2 == null) {
            map3.put(concreteClass, concreteSerializer);
            map6.put(serialName, concreteSerializer);
            return;
        }
        Map<KClass<?>, InterfaceC56343d<?>> map7 = this.polyBase2Serializers.get(baseClass);
        Intrinsics.m123812g(map7);
        Iterator it = C41079v.m123623C(map7).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Map.Entry) next).getValue() == interfaceC56343d2) {
                    break;
                }
            }
        }
        throw new IllegalArgumentException("Multiple polymorphic serializers for base class '" + baseClass + "' have the same serial name '" + serialName + "': '" + concreteClass + "' and '" + ((Map.Entry) next) + '\'');
    }

    @JvmName
    /* renamed from: k */
    public final <T> void m240497k(@NotNull KClass<T> forClass, @NotNull AbstractC76753a provider, boolean allowOverwrite) {
        AbstractC76753a abstractC76753a;
        Intrinsics.checkNotNullParameter(forClass, "forClass");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (allowOverwrite || (abstractC76753a = this.class2ContextualProvider.get(forClass)) == null || Intrinsics.m123810e(abstractC76753a, provider)) {
            this.class2ContextualProvider.put(forClass, provider);
            if (C66196b2.m207618l(forClass)) {
                this.hasInterfaceContextualSerializers = true;
                return;
            }
            return;
        }
        throw new C76756d("Contextual serializer or serializer provider for " + forClass + " already registered in this module");
    }
}
