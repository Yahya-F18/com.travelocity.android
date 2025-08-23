package p237fc;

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
import p237fc.AffiliatesTripsSaveItemFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesTripsSaveItemFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfc/b4;", "Lma/a;", "Lfc/a4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfc/a4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfc/a4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.b4 */
/* loaded from: classes12.dex */
public final class C26740b4 implements InterfaceC46460a<AffiliatesTripsSaveItemFragment> {

    /* renamed from: a */
    @NotNull
    public static final C26740b4 f97791a = new C26740b4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("tripsSaveItem", "saveTripItemAction", "removeTripItemAction");

    /* renamed from: c */
    public static final int f97793c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesTripsSaveItemFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesTripsSaveItemFragment.TripsSaveItem tripsSaveItem = null;
        AffiliatesTripsSaveItemFragment.SaveTripItemAction saveTripItemAction = null;
        AffiliatesTripsSaveItemFragment.RemoveTripItemAction removeTripItemAction = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                tripsSaveItem = (AffiliatesTripsSaveItemFragment.TripsSaveItem) C46463b.m146339c(C26767e4.f97987a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                saveTripItemAction = (AffiliatesTripsSaveItemFragment.SaveTripItemAction) C46463b.m146339c(C26758d4.f97960a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                removeTripItemAction = (AffiliatesTripsSaveItemFragment.RemoveTripItemAction) C46463b.m146339c(C26749c4.f97914a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (tripsSaveItem == null) {
            C46471f.m146418a(reader, "tripsSaveItem");
            throw new KotlinNothingValueException();
        }
        if (saveTripItemAction == null) {
            C46471f.m146418a(reader, "saveTripItemAction");
            throw new KotlinNothingValueException();
        }
        if (removeTripItemAction != null) {
            return new AffiliatesTripsSaveItemFragment(tripsSaveItem, saveTripItemAction, removeTripItemAction);
        }
        C46471f.m146418a(reader, "removeTripItemAction");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesTripsSaveItemFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("tripsSaveItem");
        C46463b.m146339c(C26767e4.f97987a, true).toJson(writer, customScalarAdapters, value.getTripsSaveItem());
        writer.mo193593r0("saveTripItemAction");
        C46463b.m146339c(C26758d4.f97960a, true).toJson(writer, customScalarAdapters, value.getSaveTripItemAction());
        writer.mo193593r0("removeTripItemAction");
        C46463b.m146339c(C26749c4.f97914a, true).toJson(writer, customScalarAdapters, value.getRemoveTripItemAction());
    }
}
