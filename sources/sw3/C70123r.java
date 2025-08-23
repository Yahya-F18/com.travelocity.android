package sw3;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61515d;
import pw3.C61512a;
import pw3.C61523l;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;

/* compiled from: JsonElementSerializers.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lsw3/r;", "Lnw3/d;", "Lsw3/i;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "n", "(Lqw3/f;Lsw3/i;)V", "Lqw3/e;", "decoder", "m", "(Lqw3/e;)Lsw3/i;", "Lpw3/f;", "b", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
/* renamed from: sw3.r */
/* loaded from: classes11.dex */
public final class C70123r implements InterfaceC56343d<AbstractC70113i> {

    /* renamed from: a */
    @NotNull
    public static final C70123r f280720a = new C70123r();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC61517f descriptor = C61523l.m192132d("kotlinx.serialization.json.JsonElement", AbstractC61515d.b.f244583a, new InterfaceC61517f[0], new Function1() { // from class: sw3.l
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return C70123r.m218816g((C61512a) obj);
        }
    });

    /* renamed from: g */
    public static final Unit m218816g(C61512a buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        C61512a.m192096b(buildSerialDescriptor, "JsonPrimitive", C70124s.m218829f(new Function0() { // from class: sw3.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C70123r.m218817h();
            }
        }), null, false, 12, null);
        C61512a.m192096b(buildSerialDescriptor, "JsonNull", C70124s.m218829f(new Function0() { // from class: sw3.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C70123r.m218818i();
            }
        }), null, false, 12, null);
        C61512a.m192096b(buildSerialDescriptor, "JsonLiteral", C70124s.m218829f(new Function0() { // from class: sw3.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C70123r.m218819j();
            }
        }), null, false, 12, null);
        C61512a.m192096b(buildSerialDescriptor, "JsonObject", C70124s.m218829f(new Function0() { // from class: sw3.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C70123r.m218820k();
            }
        }), null, false, 12, null);
        C61512a.m192096b(buildSerialDescriptor, "JsonArray", C70124s.m218829f(new Function0() { // from class: sw3.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C70123r.m218821l();
            }
        }), null, false, 12, null);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final InterfaceC61517f m218817h() {
        return C70112h0.f280717a.getDescriptor();
    }

    /* renamed from: i */
    public static final InterfaceC61517f m218818i() {
        return C70100b0.f280669a.getDescriptor();
    }

    /* renamed from: j */
    public static final InterfaceC61517f m218819j() {
        return C70129x.f280726a.getDescriptor();
    }

    /* renamed from: k */
    public static final InterfaceC61517f m218820k() {
        return C70108f0.f280696a.getDescriptor();
    }

    /* renamed from: l */
    public static final InterfaceC61517f m218821l() {
        return C70103d.f280672a.getDescriptor();
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public AbstractC70113i deserialize(@NotNull InterfaceC63335e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return C70124s.m218827d(decoder).mo218791x();
    }

    @Override // nw3.InterfaceC56356q
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull AbstractC70113i value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        C70124s.m218831h(encoder);
        if (value instanceof AbstractC70110g0) {
            encoder.mo196967f(C70112h0.f280717a, value);
        } else if (value instanceof C70104d0) {
            encoder.mo196967f(C70108f0.f280696a, value);
        } else {
            if (!(value instanceof C70101c)) {
                throw new NoWhenBranchMatchedException();
            }
            encoder.mo196967f(C70103d.f280672a, value);
        }
    }
}
