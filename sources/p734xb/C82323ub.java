package p734xb;

import com.expedia.flights.shared.FlightsConstants;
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
import p699wb.PackageDetailsPrimersQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PackageDetailsPrimersQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/ub;", "Lma/a;", "Lwb/r0$e0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/r0$e0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/r0$e0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.ub */
/* loaded from: classes12.dex */
public final class C82323ub implements InterfaceC46460a<PackageDetailsPrimersQuery.OnMishopUIFlightContentPrimer> {

    /* renamed from: a */
    @NotNull
    public static final C82323ub f339900a = new C82323ub();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(FlightsConstants.UPSELL_OFFER_TOKEN, "contentHeader", "fallbackError", "detailsCriteria", "errorMessage", "naturalKey");

    /* renamed from: c */
    public static final int f339902c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PackageDetailsPrimersQuery.OnMishopUIFlightContentPrimer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        PackageDetailsPrimersQuery.ContentHeader contentHeader = null;
        PackageDetailsPrimersQuery.FallbackError fallbackError = null;
        PackageDetailsPrimersQuery.DetailsCriteria detailsCriteria = null;
        PackageDetailsPrimersQuery.ErrorMessage errorMessage = null;
        PackageDetailsPrimersQuery.NaturalKey naturalKey = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                contentHeader = (PackageDetailsPrimersQuery.ContentHeader) C46463b.m146338b(C46463b.m146340d(C81926ab.f338815a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                fallbackError = (PackageDetailsPrimersQuery.FallbackError) C46463b.m146339c(C82066hb.f339199a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                detailsCriteria = (PackageDetailsPrimersQuery.DetailsCriteria) C46463b.m146340d(C82006eb.f339037a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                errorMessage = (PackageDetailsPrimersQuery.ErrorMessage) C46463b.m146340d(C82046gb.f339149a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                naturalKey = (PackageDetailsPrimersQuery.NaturalKey) C46463b.m146339c(C82265rb.f339748a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, FlightsConstants.UPSELL_OFFER_TOKEN);
            throw new KotlinNothingValueException();
        }
        if (fallbackError == null) {
            C46471f.m146418a(reader, "fallbackError");
            throw new KotlinNothingValueException();
        }
        if (detailsCriteria == null) {
            C46471f.m146418a(reader, "detailsCriteria");
            throw new KotlinNothingValueException();
        }
        if (errorMessage == null) {
            C46471f.m146418a(reader, "errorMessage");
            throw new KotlinNothingValueException();
        }
        if (naturalKey != null) {
            return new PackageDetailsPrimersQuery.OnMishopUIFlightContentPrimer(strFromJson, contentHeader, fallbackError, detailsCriteria, errorMessage, naturalKey);
        }
        C46471f.m146418a(reader, "naturalKey");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PackageDetailsPrimersQuery.OnMishopUIFlightContentPrimer value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(FlightsConstants.UPSELL_OFFER_TOKEN);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getUpsellOfferToken());
        writer.mo193593r0("contentHeader");
        C46463b.m146338b(C46463b.m146340d(C81926ab.f338815a, false, 1, null)).toJson(writer, customScalarAdapters, value.getContentHeader());
        writer.mo193593r0("fallbackError");
        C46463b.m146339c(C82066hb.f339199a, true).toJson(writer, customScalarAdapters, value.getFallbackError());
        writer.mo193593r0("detailsCriteria");
        C46463b.m146340d(C82006eb.f339037a, false, 1, null).toJson(writer, customScalarAdapters, value.getDetailsCriteria());
        writer.mo193593r0("errorMessage");
        C46463b.m146340d(C82046gb.f339149a, false, 1, null).toJson(writer, customScalarAdapters, value.getErrorMessage());
        writer.mo193593r0("naturalKey");
        C46463b.m146339c(C82265rb.f339748a, true).toJson(writer, customScalarAdapters, value.getNaturalKey());
    }
}
