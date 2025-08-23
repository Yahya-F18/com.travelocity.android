package e20;

import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e20.PackagesSearchFormSelectionFragment;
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

/* compiled from: PackagesSearchFormSelectionFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Le20/p;", "Lma/a;", "Le20/j;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Le20/j;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Le20/j;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e20.p */
/* loaded from: classes15.dex */
public final class C23866p implements InterfaceC46460a<PackagesSearchFormSelectionFragment> {

    /* renamed from: a */
    @NotNull
    public static final C23866p f83698a = new C23866p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("car", Constants.PRODUCT_FLIGHT, "stay", "noSelectionMessage", UrlParamsAndKeys.optionsParam);

    /* renamed from: c */
    public static final int f83700c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PackagesSearchFormSelectionFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PackagesSearchFormSelectionFragment.Car car = null;
        PackagesSearchFormSelectionFragment.Flight flight = null;
        PackagesSearchFormSelectionFragment.Stay stay = null;
        PackagesSearchFormSelectionFragment.NoSelectionMessage noSelectionMessage = null;
        PackagesSearchFormSelectionFragment.Options options = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                car = (PackagesSearchFormSelectionFragment.Car) C46463b.m146338b(C46463b.m146339c(C23861k.f83683a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                flight = (PackagesSearchFormSelectionFragment.Flight) C46463b.m146338b(C46463b.m146339c(C23862l.f83686a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                stay = (PackagesSearchFormSelectionFragment.Stay) C46463b.m146338b(C46463b.m146339c(C23867q.f83701a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                noSelectionMessage = (PackagesSearchFormSelectionFragment.NoSelectionMessage) C46463b.m146339c(C23864n.f83692a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                options = (PackagesSearchFormSelectionFragment.Options) C46463b.m146338b(C46463b.m146340d(C23865o.f83695a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (noSelectionMessage != null) {
            return new PackagesSearchFormSelectionFragment(car, flight, stay, noSelectionMessage, options);
        }
        C46471f.m146418a(reader, "noSelectionMessage");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PackagesSearchFormSelectionFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("car");
        C46463b.m146338b(C46463b.m146339c(C23861k.f83683a, true)).toJson(writer, customScalarAdapters, value.getCar());
        writer.mo193593r0(Constants.PRODUCT_FLIGHT);
        C46463b.m146338b(C46463b.m146339c(C23862l.f83686a, true)).toJson(writer, customScalarAdapters, value.getFlight());
        writer.mo193593r0("stay");
        C46463b.m146338b(C46463b.m146339c(C23867q.f83701a, true)).toJson(writer, customScalarAdapters, value.getStay());
        writer.mo193593r0("noSelectionMessage");
        C46463b.m146339c(C23864n.f83692a, true).toJson(writer, customScalarAdapters, value.getNoSelectionMessage());
        writer.mo193593r0(UrlParamsAndKeys.optionsParam);
        C46463b.m146338b(C46463b.m146340d(C23865o.f83695a, false, 1, null)).toJson(writer, customScalarAdapters, value.getOptions());
    }
}
