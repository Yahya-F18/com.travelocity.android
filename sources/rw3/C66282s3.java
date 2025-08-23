package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.ExperimentalUuidApi;
import kotlin.uuid.Uuid;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61516e;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;

/* compiled from: BuiltInSerializers.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lrw3/s3;", "Lnw3/d;", "Lkotlin/uuid/Uuid;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "b", "(Lqw3/f;Lkotlin/uuid/Uuid;)V", "Lqw3/e;", "decoder", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqw3/e;)Lkotlin/uuid/Uuid;", "Lpw3/f;", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
@ExperimentalUuidApi
/* renamed from: rw3.s3 */
/* loaded from: classes11.dex */
public final class C66282s3 implements InterfaceC56343d<Uuid> {

    /* renamed from: a */
    @NotNull
    public static final C66282s3 f265827a = new C66282s3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC61517f descriptor = new PrimitiveDescriptor("kotlin.uuid.Uuid", AbstractC61516e.i.f244592a);

    @Override // nw3.InterfaceC56341c
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Uuid deserialize(@NotNull InterfaceC63335e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Uuid.INSTANCE.m130535c(decoder.mo196945p());
    }

    @Override // nw3.InterfaceC56356q
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull Uuid value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.mo196980s(value.toString());
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return descriptor;
    }
}
