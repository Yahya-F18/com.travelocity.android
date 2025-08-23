package sw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41404j;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import pw3.AbstractC61516e;
import pw3.C61523l;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;
import tw3.C74357t;

/* compiled from: JsonElementSerializers.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lsw3/x;", "Lnw3/d;", "Lsw3/w;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "b", "(Lqw3/f;Lsw3/w;)V", "Lqw3/e;", "decoder", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqw3/e;)Lsw3/w;", "Lpw3/f;", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sw3.x */
/* loaded from: classes11.dex */
public final class C70129x implements InterfaceC56343d<C70128w> {

    /* renamed from: a */
    @NotNull
    public static final C70129x f280726a = new C70129x();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC61517f descriptor = C61523l.m192130b("kotlinx.serialization.json.JsonLiteral", AbstractC61516e.i.f244592a);

    @Override // nw3.InterfaceC56341c
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C70128w deserialize(@NotNull InterfaceC63335e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        AbstractC70113i abstractC70113iMo218791x = C70124s.m218827d(decoder).mo218791x();
        if (abstractC70113iMo218791x instanceof C70128w) {
            return (C70128w) abstractC70113iMo218791x;
        }
        throw C74357t.m234294f(-1, "Unexpected JSON element, expected JsonLiteral, had " + Reflection.m123839c(abstractC70113iMo218791x.getClass()), abstractC70113iMo218791x.toString());
    }

    @Override // nw3.InterfaceC56356q
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull C70128w value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        C70124s.m218831h(encoder);
        if (value.getIsString()) {
            encoder.mo196980s(value.getContent());
            return;
        }
        if (value.getCoerceToInlineType() != null) {
            encoder.mo196975n(value.getCoerceToInlineType()).mo196980s(value.getContent());
            return;
        }
        Long lQ = StringsKt.m130275q(value.getContent());
        if (lQ != null) {
            encoder.mo196986y(lQ.longValue());
            return;
        }
        ULong uLongM130375h = UStringsKt.m130375h(value.getContent());
        if (uLongM130375h != null) {
            encoder.mo196975n(C58471a.m182811x(ULong.INSTANCE).getDescriptor()).mo196986y(uLongM130375h.getData());
            return;
        }
        Double dM130396m = C41404j.m130396m(value.getContent());
        if (dM130396m != null) {
            encoder.mo196982u(dM130396m.doubleValue());
            return;
        }
        Boolean boolS1 = StringsKt.m130350s1(value.getContent());
        if (boolS1 != null) {
            encoder.mo196969h(boolS1.booleanValue());
        } else {
            encoder.mo196980s(value.getContent());
        }
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return descriptor;
    }
}
