package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;

/* compiled from: CollectionSerializers.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\n\b\u0001\u0010\u0003*\u0004\u0018\u00018\u00002*\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u00070\u0004B#\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011*\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u0007H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u000e*\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u0007H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005*\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u0007H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u0007*\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001e\u001a\u00020\u001d*\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u00072\u0006\u0010\u001c\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010\"\u001a\u00020\u001d*\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u00072\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\"\u0010#R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010+\u001a\u00020&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, m122960d2 = {"Lrw3/q2;", "", "ElementKlass", "Element", "Lrw3/w;", "", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Lkotlin/reflect/KClass;", "kClass", "Lnw3/d;", "eSerializer", "<init>", "(Lkotlin/reflect/KClass;Lnw3/d;)V", "", "s", "([Ljava/lang/Object;)I", "", "r", "([Ljava/lang/Object;)Ljava/util/Iterator;", "o", "()Ljava/util/ArrayList;", "p", "(Ljava/util/ArrayList;)I", Defaults.ABLY_VERSION_PARAM, "(Ljava/util/ArrayList;)[Ljava/lang/Object;", "u", "([Ljava/lang/Object;)Ljava/util/ArrayList;", "size", "", "q", "(Ljava/util/ArrayList;I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, ModuleResponse.JSON_PROPERTY_ELEMENT, "t", "(Ljava/util/ArrayList;ILjava/lang/Object;)V", "b", "Lkotlin/reflect/KClass;", "Lpw3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
/* renamed from: rw3.q2 */
/* loaded from: classes11.dex */
public final class C66271q2<ElementKlass, Element extends ElementKlass> extends AbstractC66295w<Element, Element[], ArrayList<Element>> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final KClass<ElementKlass> kClass;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC61517f descriptor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C66271q2(@NotNull KClass<ElementKlass> kClass, @NotNull InterfaceC56343d<Element> eSerializer) {
        super(eSerializer, null);
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(eSerializer, "eSerializer");
        this.kClass = kClass;
        this.descriptor = new C66203d(eSerializer.getDescriptor());
    }

    @Override // rw3.AbstractC66295w, nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return this.descriptor;
    }

    @Override // rw3.AbstractC66188a
    @NotNull
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public ArrayList<Element> mo207552a() {
        return new ArrayList<>();
    }

    @Override // rw3.AbstractC66188a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public int mo207553b(@NotNull ArrayList<Element> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        return arrayList.size();
    }

    @Override // rw3.AbstractC66188a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo207554c(@NotNull ArrayList<Element> arrayList, int i14) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        arrayList.ensureCapacity(i14);
    }

    @Override // rw3.AbstractC66188a
    @NotNull
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Iterator<Element> mo207555d(@NotNull Element[] elementArr) {
        Intrinsics.checkNotNullParameter(elementArr, "<this>");
        return ArrayIteratorKt.m123776a(elementArr);
    }

    @Override // rw3.AbstractC66188a
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public int mo207556e(@NotNull Element[] elementArr) {
        Intrinsics.checkNotNullParameter(elementArr, "<this>");
        return elementArr.length;
    }

    @Override // rw3.AbstractC66295w
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void mo207657n(@NotNull ArrayList<Element> arrayList, int i14, Element element) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        arrayList.add(i14, element);
    }

    @Override // rw3.AbstractC66188a
    @NotNull
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public ArrayList<Element> mo207561k(@NotNull Element[] elementArr) {
        Intrinsics.checkNotNullParameter(elementArr, "<this>");
        return new ArrayList<>(ArraysKt___ArraysJvmKt.m123146d(elementArr));
    }

    @Override // rw3.AbstractC66188a
    @NotNull
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public Element[] mo207562l(@NotNull ArrayList<Element> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        return (Element[]) C66196b2.m207624r(arrayList, this.kClass);
    }
}
