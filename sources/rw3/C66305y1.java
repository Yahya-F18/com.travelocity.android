package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import pw3.C61512a;
import pw3.C61523l;
import pw3.InterfaceC61517f;

/* compiled from: Tuples.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003B#\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ+\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R$\u0010\n\u001a\u00028\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u000b\u001a\u00028\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrw3/y1;", "K", "V", "Lrw3/z0;", "Lkotlin/Pair;", "Lnw3/d;", "keySerializer", "valueSerializer", "<init>", "(Lnw3/d;Lnw3/d;)V", Element.JSON_PROPERTY_KEY, "value", "j", "(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;", "Lpw3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "h", "(Lkotlin/Pair;)Ljava/lang/Object;", "i", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
/* renamed from: rw3.y1 */
/* loaded from: classes11.dex */
public final class C66305y1<K, V> extends AbstractC66308z0<K, V, Pair<? extends K, ? extends V>> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC61517f descriptor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C66305y1(@NotNull final InterfaceC56343d<K> keySerializer, @NotNull final InterfaceC56343d<V> valueSerializer) {
        super(keySerializer, valueSerializer, null);
        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        this.descriptor = C61523l.m192131c("kotlin.Pair", new InterfaceC61517f[0], new Function1() { // from class: rw3.x1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C66305y1.m207890g(keySerializer, valueSerializer, (C61512a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final Unit m207890g(InterfaceC56343d interfaceC56343d, InterfaceC56343d interfaceC56343d2, C61512a buildClassSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        C61512a.m192096b(buildClassSerialDescriptor, "first", interfaceC56343d.getDescriptor(), null, false, 12, null);
        C61512a.m192096b(buildClassSerialDescriptor, "second", interfaceC56343d2.getDescriptor(), null, false, 12, null);
        return Unit.f159932a;
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return this.descriptor;
    }

    @Override // rw3.AbstractC66308z0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public K mo207742a(@NotNull Pair<? extends K, ? extends V> pair) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        return pair.m122970e();
    }

    @Override // rw3.AbstractC66308z0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public V mo207743c(@NotNull Pair<? extends K, ? extends V> pair) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        return pair.m122971f();
    }

    @Override // rw3.AbstractC66308z0
    @NotNull
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public Pair<K, V> mo207744e(K key, V value) {
        return TuplesKt.m122991a(key, value);
    }
}
