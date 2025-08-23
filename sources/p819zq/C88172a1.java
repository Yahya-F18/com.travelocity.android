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
import org.jetbrains.annotations.NotNull;
import p819zq.NearbyAirportOptionsFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: NearbyAirportOptionsFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzq/a1;", "Lma/a;", "Lzq/v0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzq/v0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzq/v0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zq.a1 */
/* loaded from: classes14.dex */
public final class C88172a1 implements InterfaceC46460a<NearbyAirportOptionsFragment> {

    /* renamed from: a */
    @NotNull
    public static final C88172a1 f364823a = new C88172a1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("badge", "action", "primary", "secondaries", "tertiaries", "button", "multiItemShoppingAction");

    /* renamed from: c */
    public static final int f364825c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public NearbyAirportOptionsFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        NearbyAirportOptionsFragment.Badge badge = null;
        NearbyAirportOptionsFragment.Action action = null;
        NearbyAirportOptionsFragment.Primary primary = null;
        List listFromJson = null;
        List listFromJson2 = null;
        NearbyAirportOptionsFragment.Button button = null;
        NearbyAirportOptionsFragment.MultiItemShoppingAction multiItemShoppingAction = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    badge = (NearbyAirportOptionsFragment.Badge) C46463b.m146338b(C46463b.m146339c(C88252x0.f365184a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    action = (NearbyAirportOptionsFragment.Action) C46463b.m146338b(C46463b.m146339c(C88249w0.f365171a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    primary = (NearbyAirportOptionsFragment.Primary) C46463b.m146339c(C88176b1.f364836a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C88180c1.f364848a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C88184d1.f364860a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    button = (NearbyAirportOptionsFragment.Button) C46463b.m146338b(C46463b.m146339c(C88255y0.f365193a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    multiItemShoppingAction = (NearbyAirportOptionsFragment.MultiItemShoppingAction) C46463b.m146338b(C46463b.m146339c(C88258z0.f365202a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (primary == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "secondaries");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 != null) {
                        return new NearbyAirportOptionsFragment(badge, action, primary, listFromJson, listFromJson2, button, multiItemShoppingAction);
                    }
                    C46471f.m146418a(reader, "tertiaries");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull NearbyAirportOptionsFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C88252x0.f365184a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C88249w0.f365171a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("primary");
        C46463b.m146339c(C88176b1.f364836a, true).toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146337a(C46463b.m146339c(C88180c1.f364848a, true)).toJson(writer, customScalarAdapters, value.m277727f());
        writer.mo193593r0("tertiaries");
        C46463b.m146337a(C46463b.m146339c(C88184d1.f364860a, true)).toJson(writer, customScalarAdapters, value.m277728g());
        writer.mo193593r0("button");
        C46463b.m146338b(C46463b.m146339c(C88255y0.f365193a, true)).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0("multiItemShoppingAction");
        C46463b.m146338b(C46463b.m146339c(C88258z0.f365202a, true)).toJson(writer, customScalarAdapters, value.getMultiItemShoppingAction());
    }
}
