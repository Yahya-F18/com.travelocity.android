package nw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import pw3.AbstractC61515d;
import pw3.AbstractC61524m;
import pw3.C61512a;
import pw3.C61513b;
import pw3.C61523l;
import pw3.InterfaceC61517f;
import rw3.AbstractC66193b;

/* compiled from: PolymorphicSerializer.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007B%\b\u0011\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0006\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lnw3/h;", "", "T", "Lrw3/b;", "Lkotlin/reflect/KClass;", "baseClass", "<init>", "(Lkotlin/reflect/KClass;)V", "", "", "classAnnotations", "(Lkotlin/reflect/KClass;[Ljava/lang/annotation/Annotation;)V", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/reflect/KClass;", "e", "()Lkotlin/reflect/KClass;", "", "b", "Ljava/util/List;", "_annotations", "Lpw3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/Lazy;", "getDescriptor", "()Lpw3/f;", "descriptor", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nw3.h */
/* loaded from: classes11.dex */
public final class C56347h<T> extends AbstractC66193b<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final KClass<T> baseClass;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public List<? extends Annotation> _annotations;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy descriptor;

    public C56347h(@NotNull KClass<T> baseClass) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        this.baseClass = baseClass;
        this._annotations = C41063f.m123527n();
        this.descriptor = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: nw3.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C56347h.m175552h(this.f223339d);
            }
        });
    }

    /* renamed from: h */
    public static final InterfaceC61517f m175552h(final C56347h c56347h) {
        return C61513b.m192106c(C61523l.m192132d("kotlinx.serialization.Polymorphic", AbstractC61515d.a.f244582a, new InterfaceC61517f[0], new Function1() { // from class: nw3.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C56347h.m175553i(this.f223340d, (C61512a) obj);
            }
        }), c56347h.mo175554e());
    }

    /* renamed from: i */
    public static final Unit m175553i(C56347h c56347h, C61512a buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        C61512a.m192096b(buildSerialDescriptor, "type", C58471a.m182785I(StringCompanionObject.f160334a).getDescriptor(), null, false, 12, null);
        C61512a.m192096b(buildSerialDescriptor, "value", C61523l.m192133e("kotlinx.serialization.Polymorphic<" + c56347h.mo175554e().mo123794y() + '>', AbstractC61524m.a.f244613a, new InterfaceC61517f[0], null, 8, null), null, false, 12, null);
        buildSerialDescriptor.m192103h(c56347h._annotations);
        return Unit.f159932a;
    }

    @Override // rw3.AbstractC66193b
    @NotNull
    /* renamed from: e */
    public KClass<T> mo175554e() {
        return this.baseClass;
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return (InterfaceC61517f) this.descriptor.getValue();
    }

    @NotNull
    public String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + mo175554e() + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @PublishedApi
    public C56347h(@NotNull KClass<T> baseClass, @NotNull Annotation[] classAnnotations) {
        this(baseClass);
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(classAnnotations, "classAnnotations");
        this._annotations = ArraysKt___ArraysJvmKt.m123146d(classAnnotations);
    }
}
