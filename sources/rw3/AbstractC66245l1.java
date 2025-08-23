package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntProgression;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61516e;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63334d;
import qw3.InterfaceC63336f;

/* compiled from: CollectionSerializers.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u0003*\u0014\b\u0003\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042 \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006B%\b\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u00032\u0006\u0010\u0018\u001a\u00020\u0017H\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0014\u0010)\u001a\u00020&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(\u0082\u0001\u0002*+¨\u0006,"}, m122960d2 = {"Lrw3/l1;", "Key", "Value", "Collection", "", "Builder", "Lrw3/a;", "", "Lnw3/d;", "keySerializer", "valueSerializer", "<init>", "(Lnw3/d;Lnw3/d;)V", "Lqw3/c;", "decoder", "builder", "", "startIndex", "size", "", "o", "(Lqw3/c;Ljava/util/Map;II)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "checkIndex", "p", "(Lqw3/c;ILjava/util/Map;Z)V", "Lqw3/f;", "encoder", "value", "serialize", "(Lqw3/f;Ljava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lnw3/d;", "m", "()Lnw3/d;", "b", "n", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "Lrw3/p0;", "Lrw3/b1;", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw3.l1 */
/* loaded from: classes11.dex */
public abstract class AbstractC66245l1<Key, Value, Collection, Builder extends Map<Key, Value>> extends AbstractC66188a<Map.Entry<? extends Key, ? extends Value>, Collection, Builder> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC56343d<Key> keySerializer;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC56343d<Value> valueSerializer;

    public /* synthetic */ AbstractC66245l1(InterfaceC56343d interfaceC56343d, InterfaceC56343d interfaceC56343d2, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC56343d, interfaceC56343d2);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public abstract InterfaceC61517f getDescriptor();

    @NotNull
    /* renamed from: m */
    public final InterfaceC56343d<Key> m207770m() {
        return this.keySerializer;
    }

    @NotNull
    /* renamed from: n */
    public final InterfaceC56343d<Value> m207771n() {
        return this.valueSerializer;
    }

    @Override // rw3.AbstractC66188a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public final void mo207558g(@NotNull InterfaceC63333c decoder, @NotNull Builder builder, int startIndex, int size) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (size < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        IntProgression intProgressionM123964B = C41123b.m123964B(C41123b.m123966D(0, size * 2), 2);
        int first = intProgressionM123964B.getFirst();
        int last = intProgressionM123964B.getLast();
        int step = intProgressionM123964B.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return;
        }
        while (true) {
            mo207559h(decoder, startIndex + first, builder, false);
            if (first == last) {
                return;
            } else {
                first += step;
            }
        }
    }

    @Override // rw3.AbstractC66188a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void mo207559h(@NotNull InterfaceC63333c decoder, int index, @NotNull Builder builder, boolean checkIndex) {
        int iMo196988E;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Object objM196992c = InterfaceC63333c.a.m196992c(decoder, getDescriptor(), index, this.keySerializer, null, 8, null);
        if (checkIndex) {
            iMo196988E = decoder.mo196988E(getDescriptor());
            if (iMo196988E != index + 1) {
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + index + ", returned index for value: " + iMo196988E).toString());
            }
        } else {
            iMo196988E = index + 1;
        }
        int i14 = iMo196988E;
        builder.put(objM196992c, (!builder.containsKey(objM196992c) || (this.valueSerializer.getDescriptor().getKind() instanceof AbstractC61516e)) ? InterfaceC63333c.a.m196992c(decoder, getDescriptor(), i14, this.valueSerializer, null, 8, null) : decoder.mo196946q(getDescriptor(), i14, this.valueSerializer, C41077t.m123591k(builder, objM196992c)));
    }

    @Override // nw3.InterfaceC56356q
    public void serialize(@NotNull InterfaceC63336f encoder, Collection value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iMo207556e = mo207556e(value);
        InterfaceC61517f descriptor = getDescriptor();
        InterfaceC63334d interfaceC63334dMo196983v = encoder.mo196983v(descriptor, iMo207556e);
        Iterator<Map.Entry<? extends Key, ? extends Value>> itMo207555d = mo207555d(value);
        int i14 = 0;
        while (itMo207555d.hasNext()) {
            Map.Entry<? extends Key, ? extends Value> next = itMo207555d.next();
            Key key = next.getKey();
            Value value2 = next.getValue();
            int i15 = i14 + 1;
            interfaceC63334dMo196983v.mo196976o(getDescriptor(), i14, m207770m(), key);
            i14 += 2;
            interfaceC63334dMo196983v.mo196976o(getDescriptor(), i15, m207771n(), value2);
        }
        interfaceC63334dMo196983v.mo196964b(descriptor);
    }

    public AbstractC66245l1(InterfaceC56343d<Key> interfaceC56343d, InterfaceC56343d<Value> interfaceC56343d2) {
        super(null);
        this.keySerializer = interfaceC56343d;
        this.valueSerializer = interfaceC56343d2;
    }
}
