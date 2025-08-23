package p819zq;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.ud1;
import nd0.C54547pf;
import org.jetbrains.annotations.NotNull;
import p819zq.FlightSearchMultiItemShoppingAction;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightSearchMultiItemShoppingActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzq/q0;", "Lma/a;", "Lzq/k0$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzq/k0$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzq/k0$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zq.q0 */
/* loaded from: classes14.dex */
public final class C88231q0 implements InterfaceC46460a<FlightSearchMultiItemShoppingAction.Primary> {

    /* renamed from: a */
    @NotNull
    public static final C88231q0 f365099a = new C88231q0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("tripType", "travelers", "journeyCriterias", "searchPreferences");

    /* renamed from: c */
    public static final int f365101c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightSearchMultiItemShoppingAction.Primary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ud1 ud1VarFromJson = null;
        List listFromJson = null;
        List listFromJson2 = null;
        FlightSearchMultiItemShoppingAction.SearchPreferences searchPreferences = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                ud1VarFromJson = C54547pf.f216947a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146340d(C88243u0.f365135a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson2 = C46463b.m146337a(C46463b.m146339c(C88225o0.f365053a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                searchPreferences = (FlightSearchMultiItemShoppingAction.SearchPreferences) C46463b.m146338b(C46463b.m146339c(C88237s0.f365117a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (ud1VarFromJson == null) {
            C46471f.m146418a(reader, "tripType");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "travelers");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 != null) {
            return new FlightSearchMultiItemShoppingAction.Primary(ud1VarFromJson, listFromJson, listFromJson2, searchPreferences);
        }
        C46471f.m146418a(reader, "journeyCriterias");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightSearchMultiItemShoppingAction.Primary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("tripType");
        C54547pf.f216947a.toJson(writer, customScalarAdapters, value.getTripType());
        writer.mo193593r0("travelers");
        C46463b.m146337a(C46463b.m146340d(C88243u0.f365135a, false, 1, null)).toJson(writer, customScalarAdapters, value.m277606c());
        writer.mo193593r0("journeyCriterias");
        C46463b.m146337a(C46463b.m146339c(C88225o0.f365053a, true)).toJson(writer, customScalarAdapters, value.m277604a());
        writer.mo193593r0("searchPreferences");
        C46463b.m146338b(C46463b.m146339c(C88237s0.f365117a, true)).toJson(writer, customScalarAdapters, value.getSearchPreferences());
    }
}
