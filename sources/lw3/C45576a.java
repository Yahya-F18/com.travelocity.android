package lw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kw3.C42335b;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61516e;
import pw3.C61523l;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;

/* compiled from: InstantSerializers.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Llw3/a;", "Lnw3/d;", "Lkw3/b;", "<init>", "()V", "Lqw3/e;", "decoder", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqw3/e;)Lkw3/b;", "Lqw3/f;", "encoder", "value", "", "b", "(Lqw3/f;Lkw3/b;)V", "Lpw3/f;", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "kotlinx-datetime"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: lw3.a */
/* loaded from: classes11.dex */
public final class C45576a implements InterfaceC56343d<C42335b> {

    /* renamed from: a */
    @NotNull
    public static final C45576a f183021a = new C45576a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC61517f descriptor = C61523l.m192130b("Instant", AbstractC61516e.i.f244592a);

    @Override // nw3.InterfaceC56341c
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C42335b deserialize(@NotNull InterfaceC63335e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return C42335b.INSTANCE.m133396c(decoder.mo196945p());
    }

    @Override // nw3.InterfaceC56356q
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull C42335b value) {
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
