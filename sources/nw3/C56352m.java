package nw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.Grouping;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import pw3.AbstractC61515d;
import pw3.AbstractC61524m;
import pw3.C61512a;
import pw3.C61523l;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63336f;
import rw3.AbstractC66193b;

/* compiled from: SealedSerializer.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BI\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00060\b\u0012\u0014\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n0\b¢\u0006\u0004\b\f\u0010\rBY\b\u0011\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00060\b\u0012\u0014\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n0\b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\f\u0010\u0010J)\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00142\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010&\u001a\u0004\b'\u0010(R0\u0010,\u001a\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010+R(\u0010-\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010+¨\u0006."}, m122960d2 = {"Lnw3/m;", "", "T", "Lrw3/b;", "", "serialName", "Lkotlin/reflect/KClass;", "baseClass", "", "subclasses", "Lnw3/d;", "subclassSerializers", "<init>", "(Ljava/lang/String;Lkotlin/reflect/KClass;[Lkotlin/reflect/KClass;[Lnw3/d;)V", "", "classAnnotations", "(Ljava/lang/String;Lkotlin/reflect/KClass;[Lkotlin/reflect/KClass;[Lnw3/d;[Ljava/lang/annotation/Annotation;)V", "Lqw3/c;", "decoder", "klassName", "Lnw3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lqw3/c;Ljava/lang/String;)Lnw3/c;", "Lqw3/f;", "encoder", "value", "Lnw3/q;", "d", "(Lqw3/f;Ljava/lang/Object;)Lnw3/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/reflect/KClass;", "e", "()Lkotlin/reflect/KClass;", "", "b", "Ljava/util/List;", "_annotations", "Lpw3/f;", "Lkotlin/Lazy;", "getDescriptor", "()Lpw3/f;", "descriptor", "", "Ljava/util/Map;", "class2Serializer", "serialName2Serializer", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nw3.m */
/* loaded from: classes11.dex */
public final class C56352m<T> extends AbstractC66193b<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final KClass<T> baseClass;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public List<? extends Annotation> _annotations;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy descriptor;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<KClass<? extends T>, InterfaceC56343d<? extends T>> class2Serializer;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<String, InterfaceC56343d<? extends T>> serialName2Serializer;

    /* compiled from: _Collections.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u0015\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b¸\u0006\u0000"}, m122960d2 = {"kotlin/collections/CollectionsKt___CollectionsKt$groupingBy$1", "Lkotlin/collections/Grouping;", "", "b", "()Ljava/util/Iterator;", ModuleResponse.JSON_PROPERTY_ELEMENT, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nw3.m$a */
    public static final class a implements Grouping<Map.Entry<? extends KClass<? extends T>, ? extends InterfaceC56343d<? extends T>>, String> {

        /* renamed from: a */
        public final /* synthetic */ Iterable f223353a;

        public a(Iterable iterable) {
            this.f223353a = iterable;
        }

        @Override // kotlin.collections.Grouping
        /* renamed from: a */
        public String mo123290a(Map.Entry<? extends KClass<? extends T>, ? extends InterfaceC56343d<? extends T>> element) {
            return element.getValue().getDescriptor().getSerialName();
        }

        @Override // kotlin.collections.Grouping
        /* renamed from: b */
        public Iterator<Map.Entry<? extends KClass<? extends T>, ? extends InterfaceC56343d<? extends T>>> mo123291b() {
            return this.f223353a.iterator();
        }
    }

    public C56352m(@NotNull final String serialName, @NotNull KClass<T> baseClass, @NotNull KClass<? extends T>[] subclasses, @NotNull InterfaceC56343d<? extends T>[] subclassSerializers) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(subclasses, "subclasses");
        Intrinsics.checkNotNullParameter(subclassSerializers, "subclassSerializers");
        this.baseClass = baseClass;
        this._annotations = C41063f.m123527n();
        this.descriptor = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: nw3.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C56352m.m175560i(serialName, this);
            }
        });
        if (subclasses.length != subclassSerializers.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + mo175554e().mo123794y() + " should be marked @Serializable");
        }
        Map<KClass<? extends T>, InterfaceC56343d<? extends T>> mapM123602v = C41077t.m123602v(ArraysKt___ArraysKt.m123280r1(subclasses, subclassSerializers));
        this.class2Serializer = mapM123602v;
        Grouping aVar = new a(mapM123602v.entrySet());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> itMo123291b = aVar.mo123291b();
        while (itMo123291b.hasNext()) {
            T next = itMo123291b.next();
            Object objMo123290a = aVar.mo123290a(next);
            Object obj = linkedHashMap.get(objMo123290a);
            if (obj == null) {
                linkedHashMap.containsKey(objMo123290a);
            }
            Map.Entry entry = (Map.Entry) next;
            Map.Entry entry2 = (Map.Entry) obj;
            String str = (String) objMo123290a;
            if (entry2 != null) {
                throw new IllegalStateException(("Multiple sealed subclasses of '" + mo175554e() + "' have the same serial name '" + str + "': '" + entry2.getKey() + "', '" + entry.getKey() + '\'').toString());
            }
            linkedHashMap.put(objMo123290a, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C41076s.m123583e(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (InterfaceC56343d) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.serialName2Serializer = linkedHashMap2;
    }

    /* renamed from: i */
    public static final InterfaceC61517f m175560i(String str, final C56352m c56352m) {
        return C61523l.m192132d(str, AbstractC61515d.b.f244583a, new InterfaceC61517f[0], new Function1() { // from class: nw3.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C56352m.m175561j(this.f223346d, (C61512a) obj);
            }
        });
    }

    /* renamed from: j */
    public static final Unit m175561j(final C56352m c56352m, C61512a buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        C61512a.m192096b(buildSerialDescriptor, "type", C58471a.m182785I(StringCompanionObject.f160334a).getDescriptor(), null, false, 12, null);
        C61512a.m192096b(buildSerialDescriptor, "value", C61523l.m192132d("kotlinx.serialization.Sealed<" + c56352m.mo175554e().mo123794y() + '>', AbstractC61524m.a.f244613a, new InterfaceC61517f[0], new Function1() { // from class: nw3.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C56352m.m175562k(this.f223347d, (C61512a) obj);
            }
        }), null, false, 12, null);
        buildSerialDescriptor.m192103h(c56352m._annotations);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m175562k(C56352m c56352m, C61512a buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        for (Map.Entry<String, InterfaceC56343d<? extends T>> entry : c56352m.serialName2Serializer.entrySet()) {
            C61512a.m192096b(buildSerialDescriptor, entry.getKey(), entry.getValue().getDescriptor(), null, false, 12, null);
        }
        return Unit.f159932a;
    }

    @Override // rw3.AbstractC66193b
    /* renamed from: c */
    public InterfaceC56341c<T> mo175563c(@NotNull InterfaceC63333c decoder, String klassName) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC56343d<? extends T> interfaceC56343d = this.serialName2Serializer.get(klassName);
        return interfaceC56343d != null ? interfaceC56343d : super.mo175563c(decoder, klassName);
    }

    @Override // rw3.AbstractC66193b
    /* renamed from: d */
    public InterfaceC56356q<T> mo175564d(@NotNull InterfaceC63336f encoder, @NotNull T value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC56343d<? extends T> interfaceC56343dMo175564d = this.class2Serializer.get(Reflection.m123839c(value.getClass()));
        if (interfaceC56343dMo175564d == null) {
            interfaceC56343dMo175564d = super.mo175564d(encoder, value);
        }
        if (interfaceC56343dMo175564d != null) {
            return interfaceC56343dMo175564d;
        }
        return null;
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @PublishedApi
    public C56352m(@NotNull String serialName, @NotNull KClass<T> baseClass, @NotNull KClass<? extends T>[] subclasses, @NotNull InterfaceC56343d<? extends T>[] subclassSerializers, @NotNull Annotation[] classAnnotations) {
        this(serialName, baseClass, subclasses, subclassSerializers);
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(subclasses, "subclasses");
        Intrinsics.checkNotNullParameter(subclassSerializers, "subclassSerializers");
        Intrinsics.checkNotNullParameter(classAnnotations, "classAnnotations");
        this._annotations = ArraysKt___ArraysJvmKt.m123146d(classAnnotations);
    }
}
