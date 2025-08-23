package ec0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ec0.TripsUIEditTripFormSheet;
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

/* compiled from: TripsUIEditTripFormSheetImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lec0/p0;", "Lma/a;", "Lec0/i0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lec0/i0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lec0/i0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ec0.p0 */
/* loaded from: classes16.dex */
public final class C24540p0 implements InterfaceC46460a<TripsUIEditTripFormSheet> {

    /* renamed from: a */
    @NotNull
    public static final C24540p0 f87398a = new C24540p0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("toolbar", "primary", "secondaries", "tripNameInput", "tripDescriptionInput", "submitButton", "errorToast", "primer");

    /* renamed from: c */
    public static final int f87400c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIEditTripFormSheet fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIEditTripFormSheet.Toolbar toolbar = null;
        String strFromJson = null;
        List listFromJson = null;
        TripsUIEditTripFormSheet.TripNameInput tripNameInput = null;
        TripsUIEditTripFormSheet.TripDescriptionInput tripDescriptionInput = null;
        TripsUIEditTripFormSheet.SubmitButton submitButton = null;
        TripsUIEditTripFormSheet.ErrorToast errorToast = null;
        TripsUIEditTripFormSheet.Primer primer = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    toolbar = (TripsUIEditTripFormSheet.Toolbar) C46463b.m146339c(C24531m0.f87365a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    tripNameInput = (TripsUIEditTripFormSheet.TripNameInput) C46463b.m146339c(C24537o0.f87389a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    tripDescriptionInput = (TripsUIEditTripFormSheet.TripDescriptionInput) C46463b.m146339c(C24534n0.f87377a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    submitButton = (TripsUIEditTripFormSheet.SubmitButton) C46463b.m146339c(C24528l0.f87356a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    errorToast = (TripsUIEditTripFormSheet.ErrorToast) C46463b.m146339c(C24520j0.f87333a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    primer = (TripsUIEditTripFormSheet.Primer) C46463b.m146339c(C24524k0.f87345a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (toolbar == null) {
                        C46471f.m146418a(reader, "toolbar");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "secondaries");
                        throw new KotlinNothingValueException();
                    }
                    if (tripNameInput == null) {
                        C46471f.m146418a(reader, "tripNameInput");
                        throw new KotlinNothingValueException();
                    }
                    if (tripDescriptionInput == null) {
                        C46471f.m146418a(reader, "tripDescriptionInput");
                        throw new KotlinNothingValueException();
                    }
                    if (submitButton == null) {
                        C46471f.m146418a(reader, "submitButton");
                        throw new KotlinNothingValueException();
                    }
                    if (errorToast == null) {
                        C46471f.m146418a(reader, "errorToast");
                        throw new KotlinNothingValueException();
                    }
                    if (primer != null) {
                        return new TripsUIEditTripFormSheet(toolbar, strFromJson, listFromJson, tripNameInput, tripDescriptionInput, submitButton, errorToast, primer);
                    }
                    C46471f.m146418a(reader, "primer");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIEditTripFormSheet value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("toolbar");
        C46463b.m146339c(C24531m0.f87365a, true).toJson(writer, customScalarAdapters, value.getToolbar());
        writer.mo193593r0("primary");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m72421d());
        writer.mo193593r0("tripNameInput");
        C46463b.m146339c(C24537o0.f87389a, true).toJson(writer, customScalarAdapters, value.getTripNameInput());
        writer.mo193593r0("tripDescriptionInput");
        C46463b.m146339c(C24534n0.f87377a, true).toJson(writer, customScalarAdapters, value.getTripDescriptionInput());
        writer.mo193593r0("submitButton");
        C46463b.m146339c(C24528l0.f87356a, true).toJson(writer, customScalarAdapters, value.getSubmitButton());
        writer.mo193593r0("errorToast");
        C46463b.m146339c(C24520j0.f87333a, true).toJson(writer, customScalarAdapters, value.getErrorToast());
        writer.mo193593r0("primer");
        C46463b.m146339c(C24524k0.f87345a, true).toJson(writer, customScalarAdapters, value.getPrimer());
    }
}
