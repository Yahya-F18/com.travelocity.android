package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.SerializationException;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63334d;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;

/* compiled from: Tuples.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004B%\b\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00028\u00022\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0001H$¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00028\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0018\u0010\t\u001a\u00028\u0000*\u00028\u00028$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u001bR\u0018\u0010\n\u001a\u00028\u0001*\u00028\u00028$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001b\u0082\u0001\u0002\u001d\u001e¨\u0006\u001f"}, m122960d2 = {"Lrw3/z0;", "K", "V", "R", "Lnw3/d;", "keySerializer", "valueSerializer", "<init>", "(Lnw3/d;Lnw3/d;)V", Element.JSON_PROPERTY_KEY, "value", "e", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "Lqw3/f;", "encoder", "", "serialize", "(Lqw3/f;Ljava/lang/Object;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lnw3/d;", "b", "()Lnw3/d;", "d", "(Ljava/lang/Object;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lrw3/j1;", "Lrw3/y1;", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
@SourceDebugExtension
/* renamed from: rw3.z0 */
/* loaded from: classes11.dex */
public abstract class AbstractC66308z0<K, V, R> implements InterfaceC56343d<R> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC56343d<K> keySerializer;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC56343d<V> valueSerializer;

    public /* synthetic */ AbstractC66308z0(InterfaceC56343d interfaceC56343d, InterfaceC56343d interfaceC56343d2, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC56343d, interfaceC56343d2);
    }

    /* renamed from: a */
    public abstract K mo207742a(R r14);

    @NotNull
    /* renamed from: b */
    public final InterfaceC56343d<K> m207894b() {
        return this.keySerializer;
    }

    /* renamed from: c */
    public abstract V mo207743c(R r14);

    @NotNull
    /* renamed from: d */
    public final InterfaceC56343d<V> m207895d() {
        return this.valueSerializer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nw3.InterfaceC56341c
    public R deserialize(@NotNull InterfaceC63335e decoder) {
        R r14;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f descriptor = getDescriptor();
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(descriptor);
        if (interfaceC63333cMo196933c.mo196938i()) {
            r14 = (R) mo207744e(InterfaceC63333c.a.m196992c(interfaceC63333cMo196933c, getDescriptor(), 0, m207894b(), null, 8, null), InterfaceC63333c.a.m196992c(interfaceC63333cMo196933c, getDescriptor(), 1, m207895d(), null, 8, null));
        } else {
            Object objM196992c = C66212e3.f265718a;
            Object objM196992c2 = C66212e3.f265718a;
            while (true) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(getDescriptor());
                if (iMo196988E != -1) {
                    if (iMo196988E == 0) {
                        objM196992c = InterfaceC63333c.a.m196992c(interfaceC63333cMo196933c, getDescriptor(), 0, m207894b(), null, 8, null);
                    } else {
                        if (iMo196988E != 1) {
                            throw new SerializationException("Invalid index: " + iMo196988E);
                        }
                        objM196992c2 = InterfaceC63333c.a.m196992c(interfaceC63333cMo196933c, getDescriptor(), 1, m207895d(), null, 8, null);
                    }
                } else {
                    if (objM196992c == C66212e3.f265718a) {
                        throw new SerializationException("Element 'key' is missing");
                    }
                    if (objM196992c2 == C66212e3.f265718a) {
                        throw new SerializationException("Element 'value' is missing");
                    }
                    r14 = (R) mo207744e(objM196992c, objM196992c2);
                }
            }
        }
        interfaceC63333cMo196933c.mo196932b(descriptor);
        return r14;
    }

    /* renamed from: e */
    public abstract R mo207744e(K key, V value);

    @Override // nw3.InterfaceC56356q
    public void serialize(@NotNull InterfaceC63336f encoder, R value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(getDescriptor());
        interfaceC63334dMo196965c.mo196976o(getDescriptor(), 0, this.keySerializer, mo207742a(value));
        interfaceC63334dMo196965c.mo196976o(getDescriptor(), 1, this.valueSerializer, mo207743c(value));
        interfaceC63334dMo196965c.mo196964b(getDescriptor());
    }

    public AbstractC66308z0(InterfaceC56343d<K> interfaceC56343d, InterfaceC56343d<V> interfaceC56343d2) {
        this.keySerializer = interfaceC56343d;
        this.valueSerializer = interfaceC56343d2;
    }
}
