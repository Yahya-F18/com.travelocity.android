package rw3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import io.ably.lib.transport.Defaults;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63334d;

/* compiled from: PrimitiveArraysSerializers.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lrw3/g3;", "Lnw3/d;", "Lkotlin/UByteArray;", "Lrw3/n2;", "Lkotlin/UByte;", "Lrw3/f3;", "<init>", "()V", "", Defaults.ABLY_VERSION_PARAM, "([B)I", "y", "([B)Lrw3/f3;", "w", "()[B", "Lqw3/c;", "decoder", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "builder", "", "checkIndex", "", "x", "(Lqw3/c;ILrw3/f3;Z)V", "Lqw3/d;", "encoder", "content", "size", "z", "(Lqw3/d;[BI)V", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
@ExperimentalUnsignedTypes
/* renamed from: rw3.g3 */
/* loaded from: classes11.dex */
public final class C66222g3 extends AbstractC66256n2<UByte, UByteArray, C66217f3> implements InterfaceC56343d<UByteArray> {

    /* renamed from: c */
    @NotNull
    public static final C66222g3 f265734c = new C66222g3();

    public C66222g3() {
        super(C58471a.m182809v(UByte.INSTANCE));
    }

    @Override // rw3.AbstractC66188a
    /* renamed from: e */
    public /* bridge */ /* synthetic */ int mo207556e(Object obj) {
        return m207697v(((UByteArray) obj).getCom.google.android.libraries.places.api.model.PlaceTypes.STORAGE java.lang.String());
    }

    @Override // rw3.AbstractC66188a
    /* renamed from: k */
    public /* bridge */ /* synthetic */ Object mo207561k(Object obj) {
        return m207700y(((UByteArray) obj).getCom.google.android.libraries.places.api.model.PlaceTypes.STORAGE java.lang.String());
    }

    @Override // rw3.AbstractC66256n2
    /* renamed from: r */
    public /* bridge */ /* synthetic */ UByteArray mo207593r() {
        return UByteArray.m123000b(m207698w());
    }

    @Override // rw3.AbstractC66256n2
    /* renamed from: u */
    public /* bridge */ /* synthetic */ void mo207594u(InterfaceC63334d interfaceC63334d, UByteArray uByteArray, int i14) {
        m207701z(interfaceC63334d, uByteArray.getCom.google.android.libraries.places.api.model.PlaceTypes.STORAGE java.lang.String(), i14);
    }

    /* renamed from: v */
    public int m207697v(@NotNull byte[] collectionSize) {
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return UByteArray.m123007u(collectionSize);
    }

    @NotNull
    /* renamed from: w */
    public byte[] m207698w() {
        return UByteArray.m123001j(0);
    }

    @Override // rw3.AbstractC66295w, rw3.AbstractC66188a
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo207559h(@NotNull InterfaceC63333c decoder, int index, @NotNull C66217f3 builder, boolean checkIndex) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.m207685e(UByte.m122993b(decoder.mo196936g(getDescriptor(), index).mo196929H()));
    }

    @NotNull
    /* renamed from: y */
    public C66217f3 m207700y(@NotNull byte[] toBuilder) {
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        return new C66217f3(toBuilder, null);
    }

    /* renamed from: z */
    public void m207701z(@NotNull InterfaceC63334d encoder, @NotNull byte[] content, int size) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i14 = 0; i14 < size; i14++) {
            encoder.mo196979r(getDescriptor(), i14).mo196966e(UByteArray.m123006s(content, i14));
        }
    }
}
