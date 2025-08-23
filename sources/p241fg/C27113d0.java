package p241fg;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eg.AndroidPackagesShoppingPathPrimersQuery;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AndroidPackagesShoppingPathPrimersQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfg/d0;", "Lma/a;", "Leg/b$i;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Leg/b$i;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Leg/b$i;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fg.d0 */
/* loaded from: classes13.dex */
public final class C27113d0 implements InterfaceC46460a<AndroidPackagesShoppingPathPrimersQuery.ChangeRoomAction> {

    /* renamed from: a */
    @NotNull
    public static final C27113d0 f99411a = new C27113d0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e(FlightsConstants.SHOPPING_CONTEXT);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidPackagesShoppingPathPrimersQuery.ChangeRoomAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AndroidPackagesShoppingPathPrimersQuery.ShoppingContext1 shoppingContext1 = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            shoppingContext1 = (AndroidPackagesShoppingPathPrimersQuery.ShoppingContext1) C46463b.m146339c(C27115d2.f99415a, true).fromJson(reader, customScalarAdapters);
        }
        if (shoppingContext1 != null) {
            return new AndroidPackagesShoppingPathPrimersQuery.ChangeRoomAction(shoppingContext1);
        }
        C46471f.m146418a(reader, FlightsConstants.SHOPPING_CONTEXT);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidPackagesShoppingPathPrimersQuery.ChangeRoomAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
        C46463b.m146339c(C27115d2.f99415a, true).toJson(writer, customScalarAdapters, value.getShoppingContext());
    }
}
