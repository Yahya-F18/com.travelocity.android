package tw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import pw3.AbstractC61515d;
import pw3.AbstractC61516e;
import pw3.AbstractC61524m;
import pw3.AbstractC61525n;
import pw3.InterfaceC61517f;
import uw3.InterfaceC76761i;

/* compiled from: PolymorphismValidator.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JX\u0010\u0014\u001a\u00020\u0013\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2/\u0010\u0012\u001a+\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\r¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015JM\u0010\u001b\u001a\u00020\u0013\"\b\b\u0000\u0010\u0016*\u00020\b\"\b\b\u0001\u0010\u0017*\u00028\u00002\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\n2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJR\u0010 \u001a\u00020\u0013\"\b\b\u0000\u0010\u0016*\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\n2)\u0010\u001f\u001a%\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001d\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001e0\fH\u0016¢\u0006\u0004\b \u0010\u0015JT\u0010$\u001a\u00020\u0013\"\b\b\u0000\u0010\u0016*\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\n2+\u0010#\u001a'\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(!\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\"0\fH\u0016¢\u0006\u0004\b$\u0010\u0015J#\u0010'\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%2\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b'\u0010(J#\u0010)\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%2\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b)\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Ltw3/j0;", "Luw3/i;", "", "useArrayPolymorphism", "", "discriminator", "<init>", "(ZLjava/lang/String;)V", "", "T", "Lkotlin/reflect/KClass;", "kClass", "Lkotlin/Function1;", "", "Lnw3/d;", "Lkotlin/ParameterName;", "name", "typeArgumentsSerializers", "provider", "", "e", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V", "Base", "Sub", "baseClass", "actualClass", "actualSerializer", "d", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lnw3/d;)V", "value", "Lnw3/q;", "defaultSerializerProvider", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "className", "Lnw3/c;", "defaultDeserializerProvider", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lpw3/f;", "descriptor", "g", "(Lpw3/f;Lkotlin/reflect/KClass;)V", PhoneLaunchActivity.TAG, "Z", "b", "Ljava/lang/String;", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.j0 */
/* loaded from: classes11.dex */
public final class C74338j0 implements InterfaceC76761i {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean useArrayPolymorphism;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String discriminator;

    public C74338j0(boolean z14, @NotNull String discriminator) {
        Intrinsics.checkNotNullParameter(discriminator, "discriminator");
        this.useArrayPolymorphism = z14;
        this.discriminator = discriminator;
    }

    @Override // uw3.InterfaceC76761i
    /* renamed from: a */
    public <Base> void mo234251a(@NotNull KClass<Base> baseClass, @NotNull Function1<? super String, ? extends InterfaceC56341c<? extends Base>> defaultDeserializerProvider) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultDeserializerProvider, "defaultDeserializerProvider");
    }

    @Override // uw3.InterfaceC76761i
    /* renamed from: b */
    public <T> void mo234252b(@NotNull KClass<T> kClass, @NotNull InterfaceC56343d<T> interfaceC56343d) {
        InterfaceC76761i.a.m240500b(this, kClass, interfaceC56343d);
    }

    @Override // uw3.InterfaceC76761i
    /* renamed from: c */
    public <Base> void mo234253c(@NotNull KClass<Base> baseClass, @NotNull Function1<? super Base, ? extends InterfaceC56356q<? super Base>> defaultSerializerProvider) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultSerializerProvider, "defaultSerializerProvider");
    }

    @Override // uw3.InterfaceC76761i
    /* renamed from: d */
    public <Base, Sub extends Base> void mo234254d(@NotNull KClass<Base> baseClass, @NotNull KClass<Sub> actualClass, @NotNull InterfaceC56343d<Sub> actualSerializer) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(actualClass, "actualClass");
        Intrinsics.checkNotNullParameter(actualSerializer, "actualSerializer");
        InterfaceC61517f descriptor = actualSerializer.getDescriptor();
        m234257g(descriptor, actualClass);
        if (this.useArrayPolymorphism) {
            return;
        }
        m234256f(descriptor, actualClass);
    }

    @Override // uw3.InterfaceC76761i
    /* renamed from: e */
    public <T> void mo234255e(@NotNull KClass<T> kClass, @NotNull Function1<? super List<? extends InterfaceC56343d<?>>, ? extends InterfaceC56343d<?>> provider) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    /* renamed from: f */
    public final void m234256f(InterfaceC61517f descriptor, KClass<?> actualClass) {
        int elementsCount = descriptor.getElementsCount();
        for (int i14 = 0; i14 < elementsCount; i14++) {
            String strMo192111f = descriptor.mo192111f(i14);
            if (Intrinsics.m123810e(strMo192111f, this.discriminator)) {
                throw new IllegalArgumentException("Polymorphic serializer for " + actualClass + " has property '" + strMo192111f + "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
            }
        }
    }

    /* renamed from: g */
    public final void m234257g(InterfaceC61517f descriptor, KClass<?> actualClass) {
        AbstractC61524m kind = descriptor.getKind();
        if ((kind instanceof AbstractC61515d) || Intrinsics.m123810e(kind, AbstractC61524m.a.f244613a)) {
            throw new IllegalArgumentException("Serializer for " + actualClass.mo123794y() + " can't be registered as a subclass for polymorphic serialization because its kind " + kind + " is not concrete. To work with multiple hierarchies, register it as a base class.");
        }
        if (this.useArrayPolymorphism) {
            return;
        }
        if (Intrinsics.m123810e(kind, AbstractC61525n.b.f244616a) || Intrinsics.m123810e(kind, AbstractC61525n.c.f244617a) || (kind instanceof AbstractC61516e) || (kind instanceof AbstractC61524m.b)) {
            throw new IllegalArgumentException("Serializer for " + actualClass.mo123794y() + " of kind " + kind + " cannot be serialized polymorphically with class discriminator.");
        }
    }
}
