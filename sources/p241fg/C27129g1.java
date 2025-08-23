package p241fg;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eg.AndroidPackagesShoppingPathPrimersQuery;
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
import nd0.C54840xc;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AndroidPackagesShoppingPathPrimersQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfg/g1;", "Lma/a;", "Leg/b$m0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Leg/b$m0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Leg/b$m0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fg.g1 */
/* loaded from: classes13.dex */
public final class C27129g1 implements InterfaceC46460a<AndroidPackagesShoppingPathPrimersQuery.OnMishopUIFlightContentPrimer> {

    /* renamed from: a */
    @NotNull
    public static final C27129g1 f99443a = new C27129g1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("contentHeader", "detailsCriteria", "errorMessage", "naturalKey", "supportedAncillaries", FlightsConstants.UPSELL_OFFER_TOKEN, "fallbackError");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidPackagesShoppingPathPrimersQuery.OnMishopUIFlightContentPrimer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AndroidPackagesShoppingPathPrimersQuery.ContentHeader contentHeader = null;
        AndroidPackagesShoppingPathPrimersQuery.DetailsCriteria detailsCriteria = null;
        AndroidPackagesShoppingPathPrimersQuery.ErrorMessage errorMessage = null;
        AndroidPackagesShoppingPathPrimersQuery.NaturalKey naturalKey = null;
        List list = null;
        String strFromJson = null;
        AndroidPackagesShoppingPathPrimersQuery.FallbackError fallbackError = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    contentHeader = (AndroidPackagesShoppingPathPrimersQuery.ContentHeader) C46463b.m146338b(C46463b.m146340d(C27133h0.f99451a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    detailsCriteria = (AndroidPackagesShoppingPathPrimersQuery.DetailsCriteria) C46463b.m146340d(C27163n0.f99510a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    errorMessage = (AndroidPackagesShoppingPathPrimersQuery.ErrorMessage) C46463b.m146340d(C27178q0.f99538a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    naturalKey = (AndroidPackagesShoppingPathPrimersQuery.NaturalKey) C46463b.m146339c(C27099a1.f99383a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C54840xc.f217240a)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    fallbackError = (AndroidPackagesShoppingPathPrimersQuery.FallbackError) C46463b.m146339c(C27183r0.f99547a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (detailsCriteria == null) {
                        C46471f.m146418a(reader, "detailsCriteria");
                        throw new KotlinNothingValueException();
                    }
                    if (errorMessage == null) {
                        C46471f.m146418a(reader, "errorMessage");
                        throw new KotlinNothingValueException();
                    }
                    if (naturalKey == null) {
                        C46471f.m146418a(reader, "naturalKey");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, FlightsConstants.UPSELL_OFFER_TOKEN);
                        throw new KotlinNothingValueException();
                    }
                    if (fallbackError != null) {
                        return new AndroidPackagesShoppingPathPrimersQuery.OnMishopUIFlightContentPrimer(contentHeader, detailsCriteria, errorMessage, naturalKey, list, strFromJson, fallbackError);
                    }
                    C46471f.m146418a(reader, "fallbackError");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidPackagesShoppingPathPrimersQuery.OnMishopUIFlightContentPrimer value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("contentHeader");
        C46463b.m146338b(C46463b.m146340d(C27133h0.f99451a, false, 1, null)).toJson(writer, customScalarAdapters, value.getContentHeader());
        writer.mo193593r0("detailsCriteria");
        C46463b.m146340d(C27163n0.f99510a, false, 1, null).toJson(writer, customScalarAdapters, value.getDetailsCriteria());
        writer.mo193593r0("errorMessage");
        C46463b.m146340d(C27178q0.f99538a, false, 1, null).toJson(writer, customScalarAdapters, value.getErrorMessage());
        writer.mo193593r0("naturalKey");
        C46463b.m146339c(C27099a1.f99383a, true).toJson(writer, customScalarAdapters, value.getNaturalKey());
        writer.mo193593r0("supportedAncillaries");
        C46463b.m146338b(C46463b.m146337a(C54840xc.f217240a)).toJson(writer, customScalarAdapters, value.m73211f());
        writer.mo193593r0(FlightsConstants.UPSELL_OFFER_TOKEN);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getUpsellOfferToken());
        writer.mo193593r0("fallbackError");
        C46463b.m146339c(C27183r0.f99547a, true).toJson(writer, customScalarAdapters, value.getFallbackError());
    }
}
