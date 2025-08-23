package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63334d;
import qw3.InterfaceC63336f;

/* compiled from: CollectionSerializers.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004B\u0017\b\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\f*\u00028\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u0000H$¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00028\u00022\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00028\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#\u0082\u0001\u0003%&'¨\u0006("}, m122960d2 = {"Lrw3/w;", "Element", "Collection", "Builder", "Lrw3/a;", "Lnw3/d;", "elementSerializer", "<init>", "(Lnw3/d;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, ModuleResponse.JSON_PROPERTY_ELEMENT, "", "n", "(Ljava/lang/Object;ILjava/lang/Object;)V", "Lqw3/f;", "encoder", "value", "serialize", "(Lqw3/f;Ljava/lang/Object;)V", "Lqw3/c;", "decoder", "builder", "startIndex", "size", "g", "(Lqw3/c;Ljava/lang/Object;II)V", "", "checkIndex", "h", "(Lqw3/c;ILjava/lang/Object;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lnw3/d;", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "Lrw3/x;", "Lrw3/n2;", "Lrw3/q2;", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
@SourceDebugExtension
/* renamed from: rw3.w */
/* loaded from: classes11.dex */
public abstract class AbstractC66295w<Element, Collection, Builder> extends AbstractC66188a<Element, Collection, Builder> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC56343d<Element> elementSerializer;

    public /* synthetic */ AbstractC66295w(InterfaceC56343d interfaceC56343d, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC56343d);
    }

    @Override // rw3.AbstractC66188a
    /* renamed from: g */
    public final void mo207558g(@NotNull InterfaceC63333c decoder, Builder builder, int startIndex, int size) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        if (size < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        for (int i14 = 0; i14 < size; i14++) {
            mo207559h(decoder, startIndex + i14, builder, false);
        }
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public abstract InterfaceC61517f getDescriptor();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rw3.AbstractC66188a
    /* renamed from: h */
    public void mo207559h(@NotNull InterfaceC63333c decoder, int index, Builder builder, boolean checkIndex) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        mo207657n(builder, index, InterfaceC63333c.a.m196992c(decoder, getDescriptor(), index, this.elementSerializer, null, 8, null));
    }

    /* renamed from: n */
    public abstract void mo207657n(Builder builder, int i14, Element element);

    @Override // nw3.InterfaceC56356q
    public void serialize(@NotNull InterfaceC63336f encoder, Collection value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iMo207556e = mo207556e(value);
        InterfaceC61517f descriptor = getDescriptor();
        InterfaceC63334d interfaceC63334dMo196983v = encoder.mo196983v(descriptor, iMo207556e);
        Iterator<Element> itMo207555d = mo207555d(value);
        for (int i14 = 0; i14 < iMo207556e; i14++) {
            interfaceC63334dMo196983v.mo196976o(getDescriptor(), i14, this.elementSerializer, itMo207555d.next());
        }
        interfaceC63334dMo196983v.mo196964b(descriptor);
    }

    public AbstractC66295w(InterfaceC56343d<Element> interfaceC56343d) {
        super(null);
        this.elementSerializer = interfaceC56343d;
    }
}
