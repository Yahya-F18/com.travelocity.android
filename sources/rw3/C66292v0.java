package rw3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63334d;

/* compiled from: PrimitiveArraysSerializers.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0005*\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lrw3/v0;", "Lnw3/d;", "", "Lrw3/n2;", "", "Lrw3/u0;", "<init>", "()V", Defaults.ABLY_VERSION_PARAM, "([I)I", "y", "([I)Lrw3/u0;", "w", "()[I", "Lqw3/c;", "decoder", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "builder", "", "checkIndex", "", "x", "(Lqw3/c;ILrw3/u0;Z)V", "Lqw3/d;", "encoder", "content", "size", "z", "(Lqw3/d;[II)V", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
/* renamed from: rw3.v0 */
/* loaded from: classes11.dex */
public final class C66292v0 extends AbstractC66256n2<Integer, int[], C66288u0> implements InterfaceC56343d<int[]> {

    /* renamed from: c */
    @NotNull
    public static final C66292v0 f265844c = new C66292v0();

    public C66292v0() {
        super(C58471a.m182782F(IntCompanionObject.f160316a));
    }

    @Override // rw3.AbstractC66188a
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public int mo207556e(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        return iArr.length;
    }

    @Override // rw3.AbstractC66256n2
    @NotNull
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public int[] mo207593r() {
        return new int[0];
    }

    @Override // rw3.AbstractC66295w, rw3.AbstractC66188a
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo207559h(@NotNull InterfaceC63333c decoder, int index, @NotNull C66288u0 builder, boolean checkIndex) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.m207860e(decoder.mo196924B(getDescriptor(), index));
    }

    @Override // rw3.AbstractC66188a
    @NotNull
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public C66288u0 mo207561k(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        return new C66288u0(iArr);
    }

    @Override // rw3.AbstractC66256n2
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo207594u(@NotNull InterfaceC63334d encoder, @NotNull int[] content, int size) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i14 = 0; i14 < size; i14++) {
            encoder.mo196971j(getDescriptor(), i14, content[i14]);
        }
    }
}
