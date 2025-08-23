package p819zq;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p819zq.FlightSearchMultiItemShoppingAction;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightSearchMultiItemShoppingActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzq/n0;", "Lma/a;", "Lzq/k0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzq/k0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzq/k0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zq.n0 */
/* loaded from: classes14.dex */
public final class C88222n0 implements InterfaceC46460a<FlightSearchMultiItemShoppingAction> {

    /* renamed from: a */
    @NotNull
    public static final C88222n0 f365044a = new C88222n0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(FlightsConstants.SHOPPING_CONTEXT, "journeyContinuationId", "multiItemSearchContext", "__typename");

    /* renamed from: c */
    public static final int f365046c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightSearchMultiItemShoppingAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightSearchMultiItemShoppingAction.ShoppingContext shoppingContext = null;
        String strFromJson = null;
        FlightSearchMultiItemShoppingAction.MultiItemSearchContext multiItemSearchContext = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                shoppingContext = (FlightSearchMultiItemShoppingAction.ShoppingContext) C46463b.m146339c(C88240t0.f365126a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                multiItemSearchContext = (FlightSearchMultiItemShoppingAction.MultiItemSearchContext) C46463b.m146340d(C88228p0.f365062a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (shoppingContext == null) {
            C46471f.m146418a(reader, FlightsConstants.SHOPPING_CONTEXT);
            throw new KotlinNothingValueException();
        }
        if (multiItemSearchContext == null) {
            C46471f.m146418a(reader, "multiItemSearchContext");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new FlightSearchMultiItemShoppingAction(shoppingContext, strFromJson, multiItemSearchContext, strFromJson2);
        }
        C46471f.m146418a(reader, "__typename");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightSearchMultiItemShoppingAction value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
        C46463b.m146339c(C88240t0.f365126a, true).toJson(writer, customScalarAdapters, value.getShoppingContext());
        writer.mo193593r0("journeyContinuationId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getJourneyContinuationId());
        writer.mo193593r0("multiItemSearchContext");
        C46463b.m146340d(C88228p0.f365062a, false, 1, null).toJson(writer, customScalarAdapters, value.getMultiItemSearchContext());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
