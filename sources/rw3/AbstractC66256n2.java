package rw3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;
import rw3.AbstractC66246l2;

/* compiled from: CollectionSerializers.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b!\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u000e\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005B\u0017\b\u0000\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\n*\u00028\u0002H\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00028\u0001*\u00028\u0002H\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u0010*\u00028\u00022\u0006\u0010\u000f\u001a\u00020\nH\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013*\u00028\u0001H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u0010*\u00028\u00022\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00028\u0002H\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00028\u0001H$¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010!\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\nH$¢\u0006\u0004\b!\u0010\"J\u001d\u0010%\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020#2\u0006\u0010$\u001a\u00028\u0001¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00028\u00012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*R\u0017\u00100\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, m122960d2 = {"Lrw3/n2;", "Element", "Array", "Lrw3/l2;", "Builder", "Lrw3/w;", "Lnw3/d;", "primitiveSerializer", "<init>", "(Lnw3/d;)V", "", "p", "(Lrw3/l2;)I", "t", "(Lrw3/l2;)Ljava/lang/Object;", "size", "", "q", "(Lrw3/l2;I)V", "", "d", "(Ljava/lang/Object;)Ljava/util/Iterator;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, ModuleResponse.JSON_PROPERTY_ELEMENT, "s", "(Lrw3/l2;ILjava/lang/Object;)V", "o", "()Lrw3/l2;", "r", "()Ljava/lang/Object;", "Lqw3/d;", "encoder", "content", "u", "(Lqw3/d;Ljava/lang/Object;I)V", "Lqw3/f;", "value", "serialize", "(Lqw3/f;Ljava/lang/Object;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Ljava/lang/Object;", "Lpw3/f;", "b", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
@SourceDebugExtension
/* renamed from: rw3.n2 */
/* loaded from: classes11.dex */
public abstract class AbstractC66256n2<Element, Array, Builder extends AbstractC66246l2<Array>> extends AbstractC66295w<Element, Array, Builder> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC61517f descriptor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC66256n2(@NotNull InterfaceC56343d<Element> primitiveSerializer) {
        super(primitiveSerializer, null);
        Intrinsics.checkNotNullParameter(primitiveSerializer, "primitiveSerializer");
        this.descriptor = new C66251m2(primitiveSerializer.getDescriptor());
    }

    @Override // rw3.AbstractC66188a
    @NotNull
    /* renamed from: d */
    public final Iterator<Element> mo207555d(Array array) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // rw3.AbstractC66188a, nw3.InterfaceC56341c
    public final Array deserialize(@NotNull InterfaceC63335e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return m207557f(decoder, null);
    }

    @Override // rw3.AbstractC66295w, nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return this.descriptor;
    }

    @Override // rw3.AbstractC66188a
    @NotNull
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public final Builder mo207552a() {
        return mo207561k(mo207593r());
    }

    @Override // rw3.AbstractC66188a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public final int mo207553b(@NotNull Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        return builder.getPosition();
    }

    @Override // rw3.AbstractC66188a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void mo207554c(@NotNull Builder builder, int i14) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        builder.mo207564b(i14);
    }

    /* renamed from: r */
    public abstract Array mo207593r();

    @Override // rw3.AbstractC66295w
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void mo207657n(@NotNull Builder builder, int i14, Element element) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    @Override // rw3.AbstractC66295w, nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, Array value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iMo207556e = mo207556e(value);
        InterfaceC61517f interfaceC61517f = this.descriptor;
        InterfaceC63334d interfaceC63334dMo196983v = encoder.mo196983v(interfaceC61517f, iMo207556e);
        mo207594u(interfaceC63334dMo196983v, value, iMo207556e);
        interfaceC63334dMo196983v.mo196964b(interfaceC61517f);
    }

    @Override // rw3.AbstractC66188a
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public final Array mo207562l(@NotNull Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        return (Array) builder.mo207563a();
    }

    /* renamed from: u */
    public abstract void mo207594u(@NotNull InterfaceC63334d encoder, Array content, int size);
}
