package rw3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import io.ably.lib.transport.Defaults;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63334d;

/* compiled from: PrimitiveArraysSerializers.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lrw3/m3;", "Lnw3/d;", "Lkotlin/ULongArray;", "Lrw3/n2;", "Lkotlin/ULong;", "Lrw3/l3;", "<init>", "()V", "", Defaults.ABLY_VERSION_PARAM, "([J)I", "y", "([J)Lrw3/l3;", "w", "()[J", "Lqw3/c;", "decoder", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "builder", "", "checkIndex", "", "x", "(Lqw3/c;ILrw3/l3;Z)V", "Lqw3/d;", "encoder", "content", "size", "z", "(Lqw3/d;[JI)V", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
@ExperimentalUnsignedTypes
/* renamed from: rw3.m3 */
/* loaded from: classes11.dex */
public final class C66252m3 extends AbstractC66256n2<ULong, ULongArray, C66247l3> implements InterfaceC56343d<ULongArray> {

    /* renamed from: c */
    @NotNull
    public static final C66252m3 f265792c = new C66252m3();

    public C66252m3() {
        super(C58471a.m182811x(ULong.INSTANCE));
    }

    @Override // rw3.AbstractC66188a
    /* renamed from: e */
    public /* bridge */ /* synthetic */ int mo207556e(Object obj) {
        return m207780v(((ULongArray) obj).getCom.google.android.libraries.places.api.model.PlaceTypes.STORAGE java.lang.String());
    }

    @Override // rw3.AbstractC66188a
    /* renamed from: k */
    public /* bridge */ /* synthetic */ Object mo207561k(Object obj) {
        return m207783y(((ULongArray) obj).getCom.google.android.libraries.places.api.model.PlaceTypes.STORAGE java.lang.String());
    }

    @Override // rw3.AbstractC66256n2
    /* renamed from: r */
    public /* bridge */ /* synthetic */ ULongArray mo207593r() {
        return ULongArray.m123047b(m207781w());
    }

    @Override // rw3.AbstractC66256n2
    /* renamed from: u */
    public /* bridge */ /* synthetic */ void mo207594u(InterfaceC63334d interfaceC63334d, ULongArray uLongArray, int i14) {
        m207784z(interfaceC63334d, uLongArray.getCom.google.android.libraries.places.api.model.PlaceTypes.STORAGE java.lang.String(), i14);
    }

    /* renamed from: v */
    public int m207780v(@NotNull long[] collectionSize) {
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return ULongArray.m123054u(collectionSize);
    }

    @NotNull
    /* renamed from: w */
    public long[] m207781w() {
        return ULongArray.m123048j(0);
    }

    @Override // rw3.AbstractC66295w, rw3.AbstractC66188a
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo207559h(@NotNull InterfaceC63333c decoder, int index, @NotNull C66247l3 builder, boolean checkIndex) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.m207775e(ULong.m123039b(decoder.mo196936g(getDescriptor(), index).mo196937h()));
    }

    @NotNull
    /* renamed from: y */
    public C66247l3 m207783y(@NotNull long[] toBuilder) {
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        return new C66247l3(toBuilder, null);
    }

    /* renamed from: z */
    public void m207784z(@NotNull InterfaceC63334d encoder, @NotNull long[] content, int size) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i14 = 0; i14 < size; i14++) {
            encoder.mo196979r(getDescriptor(), i14).mo196986y(ULongArray.m123053s(content, i14));
        }
    }
}
