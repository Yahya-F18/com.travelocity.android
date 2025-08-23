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
import p819zq.CarSearchCriteriaFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CarSearchCriteriaFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzq/e;", "Lma/a;", "Lzq/a$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzq/a$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzq/a$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zq.e */
/* loaded from: classes14.dex */
public final class C88186e implements InterfaceC46460a<CarSearchCriteriaFragment.OnPrimaryCarCriteria> {

    /* renamed from: a */
    @NotNull
    public static final C88186e f364882a = new C88186e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("dropOffDateTime", "dropOffLocation", "pickUpDateTime", "pickUpLocation");

    /* renamed from: c */
    public static final int f364884c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarSearchCriteriaFragment.OnPrimaryCarCriteria fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CarSearchCriteriaFragment.DropOffDateTime dropOffDateTime = null;
        CarSearchCriteriaFragment.DropOffLocation dropOffLocation = null;
        CarSearchCriteriaFragment.PickUpDateTime pickUpDateTime = null;
        CarSearchCriteriaFragment.PickUpLocation pickUpLocation = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                dropOffDateTime = (CarSearchCriteriaFragment.DropOffDateTime) C46463b.m146339c(C88178c.f364842a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                dropOffLocation = (CarSearchCriteriaFragment.DropOffLocation) C46463b.m146338b(C46463b.m146339c(C88182d.f364854a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                pickUpDateTime = (CarSearchCriteriaFragment.PickUpDateTime) C46463b.m146339c(C88190f.f364906a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                pickUpLocation = (CarSearchCriteriaFragment.PickUpLocation) C46463b.m146339c(C88194g.f364918a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (dropOffDateTime == null) {
            C46471f.m146418a(reader, "dropOffDateTime");
            throw new KotlinNothingValueException();
        }
        if (pickUpDateTime == null) {
            C46471f.m146418a(reader, "pickUpDateTime");
            throw new KotlinNothingValueException();
        }
        if (pickUpLocation != null) {
            return new CarSearchCriteriaFragment.OnPrimaryCarCriteria(dropOffDateTime, dropOffLocation, pickUpDateTime, pickUpLocation);
        }
        C46471f.m146418a(reader, "pickUpLocation");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarSearchCriteriaFragment.OnPrimaryCarCriteria value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("dropOffDateTime");
        C46463b.m146339c(C88178c.f364842a, true).toJson(writer, customScalarAdapters, value.getDropOffDateTime());
        writer.mo193593r0("dropOffLocation");
        C46463b.m146338b(C46463b.m146339c(C88182d.f364854a, true)).toJson(writer, customScalarAdapters, value.getDropOffLocation());
        writer.mo193593r0("pickUpDateTime");
        C46463b.m146339c(C88190f.f364906a, true).toJson(writer, customScalarAdapters, value.getPickUpDateTime());
        writer.mo193593r0("pickUpLocation");
        C46463b.m146339c(C88194g.f364918a, true).toJson(writer, customScalarAdapters, value.getPickUpLocation());
    }
}
