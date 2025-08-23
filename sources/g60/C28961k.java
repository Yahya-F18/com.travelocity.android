package g60;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g60.TripsUICreateTripFormSheet;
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

/* compiled from: TripsUICreateTripFormSheetImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lg60/k;", "Lma/a;", "Lg60/g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lg60/g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lg60/g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g60.k */
/* loaded from: classes16.dex */
public final class C28961k implements InterfaceC46460a<TripsUICreateTripFormSheet> {

    /* renamed from: a */
    @NotNull
    public static final C28961k f107467a = new C28961k();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("primary", "secondaries", "submitButton", "toolbar", "tripNameInput");

    /* renamed from: c */
    public static final int f107469c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUICreateTripFormSheet fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List list = null;
        TripsUICreateTripFormSheet.SubmitButton submitButton = null;
        TripsUICreateTripFormSheet.Toolbar toolbar = null;
        TripsUICreateTripFormSheet.TripNameInput tripNameInput = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                submitButton = (TripsUICreateTripFormSheet.SubmitButton) C46463b.m146339c(C28946h.f107413a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                toolbar = (TripsUICreateTripFormSheet.Toolbar) C46463b.m146339c(C28951i.f107427a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                tripNameInput = (TripsUICreateTripFormSheet.TripNameInput) C46463b.m146339c(C28956j.f107451a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "primary");
            throw new KotlinNothingValueException();
        }
        if (submitButton == null) {
            C46471f.m146418a(reader, "submitButton");
            throw new KotlinNothingValueException();
        }
        if (toolbar == null) {
            C46471f.m146418a(reader, "toolbar");
            throw new KotlinNothingValueException();
        }
        if (tripNameInput != null) {
            return new TripsUICreateTripFormSheet(strFromJson, list, submitButton, toolbar, tripNameInput);
        }
        C46471f.m146418a(reader, "tripNameInput");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUICreateTripFormSheet value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("primary");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m86185b());
        writer.mo193593r0("submitButton");
        C46463b.m146339c(C28946h.f107413a, true).toJson(writer, customScalarAdapters, value.getSubmitButton());
        writer.mo193593r0("toolbar");
        C46463b.m146339c(C28951i.f107427a, true).toJson(writer, customScalarAdapters, value.getToolbar());
        writer.mo193593r0("tripNameInput");
        C46463b.m146339c(C28956j.f107451a, true).toJson(writer, customScalarAdapters, value.getTripNameInput());
    }
}
