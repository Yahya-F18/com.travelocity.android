package p183dn;

import com.expedia.cars.utils.CarConstants;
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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p183dn.TripCostEstimatorTypeAhead;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripCostEstimatorTypeAheadImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldn/f9;", "Lma/a;", "Ldn/c9$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldn/c9$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldn/c9$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.f9 */
/* loaded from: classes14.dex */
public final class C22549f9 implements InterfaceC46460a<TripCostEstimatorTypeAhead.TypeaheadInfo> {

    /* renamed from: a */
    @NotNull
    public static final C22549f9 f77928a = new C22549f9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("client", "isDestination", "personalize", "maxNumberOfResults", "domain", "trending", "typeaheadFeatures", CarConstants.KEY_LINE_OF_BUSINESS, "regionId", "regionType");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripCostEstimatorTypeAhead.TypeaheadInfo fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        Boolean boolFromJson2 = null;
        String strFromJson = null;
        Boolean boolFromJson3 = null;
        Integer numFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        Integer numFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson2;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 2:
                    boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 3:
                    bool = boolFromJson2;
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    bool = boolFromJson2;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    bool = boolFromJson2;
                    boolFromJson3 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    bool = boolFromJson2;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    bool = boolFromJson2;
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    bool = boolFromJson2;
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    bool = boolFromJson2;
                    numFromJson2 = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Boolean bool2 = boolFromJson2;
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "isDestination");
                        throw new KotlinNothingValueException();
                    }
                    Boolean bool3 = boolFromJson3;
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (bool2 == null) {
                        C46471f.m146418a(reader, "personalize");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue2 = bool2.booleanValue();
                    if (bool3 != null) {
                        return new TripCostEstimatorTypeAhead.TypeaheadInfo(strFromJson, zBooleanValue, zBooleanValue2, numFromJson, strFromJson2, bool3.booleanValue(), strFromJson3, strFromJson4, strFromJson5, numFromJson2);
                    }
                    C46471f.m146418a(reader, "trending");
                    throw new KotlinNothingValueException();
            }
            boolFromJson2 = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripCostEstimatorTypeAhead.TypeaheadInfo value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("client");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getClient());
        writer.mo193593r0("isDestination");
        InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIsDestination()));
        writer.mo193593r0("personalize");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getPersonalize()));
        writer.mo193593r0("maxNumberOfResults");
        C46496r0<Integer> c46496r02 = C46463b.f186417k;
        c46496r02.toJson(writer, customScalarAdapters, value.getMaxNumberOfResults());
        writer.mo193593r0("domain");
        c46496r0.toJson(writer, customScalarAdapters, value.getDomain());
        writer.mo193593r0("trending");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getTrending()));
        writer.mo193593r0("typeaheadFeatures");
        c46496r0.toJson(writer, customScalarAdapters, value.getTypeaheadFeatures());
        writer.mo193593r0(CarConstants.KEY_LINE_OF_BUSINESS);
        c46496r0.toJson(writer, customScalarAdapters, value.getLineOfBusiness());
        writer.mo193593r0("regionId");
        c46496r0.toJson(writer, customScalarAdapters, value.getRegionId());
        writer.mo193593r0("regionType");
        c46496r02.toJson(writer, customScalarAdapters, value.getRegionType());
    }
}
