package sw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61516e;
import pw3.C61523l;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;
import tw3.C74357t;

/* compiled from: JsonElementSerializers.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lsw3/h0;", "Lnw3/d;", "Lsw3/g0;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "b", "(Lqw3/f;Lsw3/g0;)V", "Lqw3/e;", "decoder", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqw3/e;)Lsw3/g0;", "Lpw3/f;", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
/* renamed from: sw3.h0 */
/* loaded from: classes11.dex */
public final class C70112h0 implements InterfaceC56343d<AbstractC70110g0> {

    /* renamed from: a */
    @NotNull
    public static final C70112h0 f280717a = new C70112h0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC61517f descriptor = C61523l.m192133e("kotlinx.serialization.json.JsonPrimitive", AbstractC61516e.i.f244592a, new InterfaceC61517f[0], null, 8, null);

    @Override // nw3.InterfaceC56341c
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC70110g0 deserialize(@NotNull InterfaceC63335e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        AbstractC70113i abstractC70113iMo218791x = C70124s.m218827d(decoder).mo218791x();
        if (abstractC70113iMo218791x instanceof AbstractC70110g0) {
            return (AbstractC70110g0) abstractC70113iMo218791x;
        }
        throw C74357t.m234294f(-1, "Unexpected JSON element, expected JsonPrimitive, had " + Reflection.m123839c(abstractC70113iMo218791x.getClass()), abstractC70113iMo218791x.toString());
    }

    @Override // nw3.InterfaceC56356q
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull AbstractC70110g0 value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        C70124s.m218831h(encoder);
        if (value instanceof C70098a0) {
            encoder.mo196967f(C70100b0.f280669a, C70098a0.INSTANCE);
        } else {
            encoder.mo196967f(C70129x.f280726a, (C70128w) value);
        }
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return descriptor;
    }
}
