package g60;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g60.TripsUISaveCarOfferAttributes;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsUISaveCarOfferAttributesImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lg60/p2;", "Lma/a;", "Lg60/m2$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lg60/m2$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lg60/m2$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g60.p2 */
/* loaded from: classes16.dex */
public final class C28989p2 implements InterfaceC46460a<TripsUISaveCarOfferAttributes.OnPrimaryCarCriteria> {

    /* renamed from: a */
    @NotNull
    public static final C28989p2 f107586a = new C28989p2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("dropOffDateTime", "dropOffLocation", "pickUpDateTime", "pickUpLocation");

    /* renamed from: c */
    public static final int f107588c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUISaveCarOfferAttributes.OnPrimaryCarCriteria fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUISaveCarOfferAttributes.DropOffDateTime dropOffDateTime = null;
        TripsUISaveCarOfferAttributes.DropOffLocation dropOffLocation = null;
        TripsUISaveCarOfferAttributes.PickUpDateTime pickUpDateTime = null;
        TripsUISaveCarOfferAttributes.PickUpLocation pickUpLocation = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                dropOffDateTime = (TripsUISaveCarOfferAttributes.DropOffDateTime) C46463b.m146339c(C28979n2.f107553a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                dropOffLocation = (TripsUISaveCarOfferAttributes.DropOffLocation) C46463b.m146338b(C46463b.m146339c(C28984o2.f107568a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                pickUpDateTime = (TripsUISaveCarOfferAttributes.PickUpDateTime) C46463b.m146339c(C28994q2.f107601a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                pickUpLocation = (TripsUISaveCarOfferAttributes.PickUpLocation) C46463b.m146339c(C28999r2.f107616a, true).fromJson(reader, customScalarAdapters);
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
            return new TripsUISaveCarOfferAttributes.OnPrimaryCarCriteria(dropOffDateTime, dropOffLocation, pickUpDateTime, pickUpLocation);
        }
        C46471f.m146418a(reader, "pickUpLocation");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUISaveCarOfferAttributes.OnPrimaryCarCriteria value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("dropOffDateTime");
        C46463b.m146339c(C28979n2.f107553a, true).toJson(writer, customScalarAdapters, value.getDropOffDateTime());
        writer.mo193593r0("dropOffLocation");
        C46463b.m146338b(C46463b.m146339c(C28984o2.f107568a, true)).toJson(writer, customScalarAdapters, value.getDropOffLocation());
        writer.mo193593r0("pickUpDateTime");
        C46463b.m146339c(C28994q2.f107601a, true).toJson(writer, customScalarAdapters, value.getPickUpDateTime());
        writer.mo193593r0("pickUpLocation");
        C46463b.m146339c(C28999r2.f107616a, true).toJson(writer, customScalarAdapters, value.getPickUpLocation());
    }
}
