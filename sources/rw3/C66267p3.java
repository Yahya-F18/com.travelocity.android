package rw3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import io.ably.lib.transport.Defaults;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63334d;

/* compiled from: PrimitiveArraysSerializers.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lrw3/p3;", "Lnw3/d;", "Lkotlin/UShortArray;", "Lrw3/n2;", "Lkotlin/UShort;", "Lrw3/o3;", "<init>", "()V", "", Defaults.ABLY_VERSION_PARAM, "([S)I", "y", "([S)Lrw3/o3;", "w", "()[S", "Lqw3/c;", "decoder", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "builder", "", "checkIndex", "", "x", "(Lqw3/c;ILrw3/o3;Z)V", "Lqw3/d;", "encoder", "content", "size", "z", "(Lqw3/d;[SI)V", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
@ExperimentalUnsignedTypes
/* renamed from: rw3.p3 */
/* loaded from: classes11.dex */
public final class C66267p3 extends AbstractC66256n2<UShort, UShortArray, C66262o3> implements InterfaceC56343d<UShortArray> {

    /* renamed from: c */
    @NotNull
    public static final C66267p3 f265805c = new C66267p3();

    public C66267p3() {
        super(C58471a.m182812y(UShort.INSTANCE));
    }

    @Override // rw3.AbstractC66188a
    /* renamed from: e */
    public /* bridge */ /* synthetic */ int mo207556e(Object obj) {
        return m207820v(((UShortArray) obj).getCom.google.android.libraries.places.api.model.PlaceTypes.STORAGE java.lang.String());
    }

    @Override // rw3.AbstractC66188a
    /* renamed from: k */
    public /* bridge */ /* synthetic */ Object mo207561k(Object obj) {
        return m207823y(((UShortArray) obj).getCom.google.android.libraries.places.api.model.PlaceTypes.STORAGE java.lang.String());
    }

    @Override // rw3.AbstractC66256n2
    /* renamed from: r */
    public /* bridge */ /* synthetic */ UShortArray mo207593r() {
        return UShortArray.m123070b(m207821w());
    }

    @Override // rw3.AbstractC66256n2
    /* renamed from: u */
    public /* bridge */ /* synthetic */ void mo207594u(InterfaceC63334d interfaceC63334d, UShortArray uShortArray, int i14) {
        m207824z(interfaceC63334d, uShortArray.getCom.google.android.libraries.places.api.model.PlaceTypes.STORAGE java.lang.String(), i14);
    }

    /* renamed from: v */
    public int m207820v(@NotNull short[] collectionSize) {
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return UShortArray.m123077u(collectionSize);
    }

    @NotNull
    /* renamed from: w */
    public short[] m207821w() {
        return UShortArray.m123071j(0);
    }

    @Override // rw3.AbstractC66295w, rw3.AbstractC66188a
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo207559h(@NotNull InterfaceC63333c decoder, int index, @NotNull C66262o3 builder, boolean checkIndex) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.m207802e(UShort.m123063b(decoder.mo196936g(getDescriptor(), index).mo196941l()));
    }

    @NotNull
    /* renamed from: y */
    public C66262o3 m207823y(@NotNull short[] toBuilder) {
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        return new C66262o3(toBuilder, null);
    }

    /* renamed from: z */
    public void m207824z(@NotNull InterfaceC63334d encoder, @NotNull short[] content, int size) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i14 = 0; i14 < size; i14++) {
            encoder.mo196979r(getDescriptor(), i14).mo196968g(UShortArray.m123076s(content, i14));
        }
    }
}
