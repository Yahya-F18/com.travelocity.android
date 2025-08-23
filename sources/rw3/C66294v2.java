package rw3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.ShortCompanionObject;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63334d;

/* compiled from: PrimitiveArraysSerializers.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0017\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lrw3/v2;", "Lnw3/d;", "", "Lrw3/n2;", "", "Lrw3/u2;", "<init>", "()V", "", Defaults.ABLY_VERSION_PARAM, "([S)I", "y", "([S)Lrw3/u2;", "w", "()[S", "Lqw3/c;", "decoder", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "builder", "", "checkIndex", "", "x", "(Lqw3/c;ILrw3/u2;Z)V", "Lqw3/d;", "encoder", "content", "size", "z", "(Lqw3/d;[SI)V", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
/* renamed from: rw3.v2 */
/* loaded from: classes11.dex */
public final class C66294v2 extends AbstractC66256n2<Short, short[], C66290u2> implements InterfaceC56343d<short[]> {

    /* renamed from: c */
    @NotNull
    public static final C66294v2 f265846c = new C66294v2();

    public C66294v2() {
        super(C58471a.m182784H(ShortCompanionObject.f160332a));
    }

    @Override // rw3.AbstractC66188a
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public int mo207556e(@NotNull short[] sArr) {
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        return sArr.length;
    }

    @Override // rw3.AbstractC66256n2
    @NotNull
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public short[] mo207593r() {
        return new short[0];
    }

    @Override // rw3.AbstractC66295w, rw3.AbstractC66188a
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo207559h(@NotNull InterfaceC63333c decoder, int index, @NotNull C66290u2 builder, boolean checkIndex) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.m207862e(decoder.mo196949t(getDescriptor(), index));
    }

    @Override // rw3.AbstractC66188a
    @NotNull
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public C66290u2 mo207561k(@NotNull short[] sArr) {
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        return new C66290u2(sArr);
    }

    @Override // rw3.AbstractC66256n2
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo207594u(@NotNull InterfaceC63334d encoder, @NotNull short[] content, int size) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i14 = 0; i14 < size; i14++) {
            encoder.mo196981t(getDescriptor(), i14, content[i14]);
        }
    }
}
