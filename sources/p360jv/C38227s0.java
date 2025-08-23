package p360jv;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TrackingAction;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import p325iv.PropertySearchQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertySearchQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljv/s0;", "Lma/a;", "Liv/b$e0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Liv/b$e0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Liv/b$e0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jv.s0 */
/* loaded from: classes15.dex */
public final class C38227s0 implements InterfaceC46460a<PropertySearchQuery.PropertySearch> {

    /* renamed from: a */
    @NotNull
    public static final C38227s0 f147772a = new C38227s0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("packageProductCard", "propertySearchListings", "criteria", OTUXParamsKeys.OT_UX_SUMMARY, "pagination", TrackingAction.JSON_PROPERTY_CLICKSTREAM, FlightsConstants.SHOPPING_CONTEXT, "propertyListingsToast", "propertyListingAdaptexAnalyticsSuccessEvents", "tnlFields", "shoppingSearchListingHeader");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertySearchQuery.PropertySearch fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PropertySearchQuery.PackageProductCard packageProductCard = null;
        List listFromJson = null;
        PropertySearchQuery.Criteria criteria = null;
        PropertySearchQuery.Summary summary = null;
        PropertySearchQuery.Pagination pagination = null;
        PropertySearchQuery.Clickstream clickstream = null;
        PropertySearchQuery.ShoppingContext shoppingContext = null;
        PropertySearchQuery.PropertyListingsToast propertyListingsToast = null;
        List listFromJson2 = null;
        List listFromJson3 = null;
        List listFromJson4 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    packageProductCard = (PropertySearchQuery.PackageProductCard) C46463b.m146338b(C46463b.m146339c(C38209m0.f147737a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C38230t0.f147777a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    criteria = (PropertySearchQuery.Criteria) C46463b.m146340d(C38226s.f147770a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    summary = (PropertySearchQuery.Summary) C46463b.m146340d(C38186e1.f147684a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    pagination = (PropertySearchQuery.Pagination) C46463b.m146338b(C46463b.m146340d(C38212n0.f147744a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    clickstream = (PropertySearchQuery.Clickstream) C46463b.m146340d(C38220q.f147758a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    shoppingContext = (PropertySearchQuery.ShoppingContext) C46463b.m146338b(C46463b.m146339c(C38246z0.f147808a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    propertyListingsToast = (PropertySearchQuery.PropertyListingsToast) C46463b.m146338b(C46463b.m146340d(C38224r0.f147766a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C38221q0.f147760a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    listFromJson3 = C46463b.m146337a(C46463b.m146339c(C38189f1.f147691a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    listFromJson4 = C46463b.m146337a(C46463b.m146339c(C38180c1.f147670a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "propertySearchListings");
                        throw new KotlinNothingValueException();
                    }
                    if (criteria == null) {
                        C46471f.m146418a(reader, "criteria");
                        throw new KotlinNothingValueException();
                    }
                    if (summary == null) {
                        C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_SUMMARY);
                        throw new KotlinNothingValueException();
                    }
                    if (clickstream == null) {
                        C46471f.m146418a(reader, TrackingAction.JSON_PROPERTY_CLICKSTREAM);
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "propertyListingAdaptexAnalyticsSuccessEvents");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson3 == null) {
                        C46471f.m146418a(reader, "tnlFields");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson4 != null) {
                        return new PropertySearchQuery.PropertySearch(packageProductCard, listFromJson, criteria, summary, pagination, clickstream, shoppingContext, propertyListingsToast, listFromJson2, listFromJson3, listFromJson4);
                    }
                    C46471f.m146418a(reader, "shoppingSearchListingHeader");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySearchQuery.PropertySearch value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("packageProductCard");
        C46463b.m146338b(C46463b.m146339c(C38209m0.f147737a, true)).toJson(writer, customScalarAdapters, value.getPackageProductCard());
        writer.mo193593r0("propertySearchListings");
        C46463b.m146337a(C46463b.m146339c(C38230t0.f147777a, true)).toJson(writer, customScalarAdapters, value.m106542i());
        writer.mo193593r0("criteria");
        C46463b.m146340d(C38226s.f147770a, false, 1, null).toJson(writer, customScalarAdapters, value.getCriteria());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_SUMMARY);
        C46463b.m146340d(C38186e1.f147684a, false, 1, null).toJson(writer, customScalarAdapters, value.getSummary());
        writer.mo193593r0("pagination");
        C46463b.m146338b(C46463b.m146340d(C38212n0.f147744a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPagination());
        writer.mo193593r0(TrackingAction.JSON_PROPERTY_CLICKSTREAM);
        C46463b.m146340d(C38220q.f147758a, false, 1, null).toJson(writer, customScalarAdapters, value.getClickstream());
        writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
        C46463b.m146338b(C46463b.m146339c(C38246z0.f147808a, true)).toJson(writer, customScalarAdapters, value.getShoppingContext());
        writer.mo193593r0("propertyListingsToast");
        C46463b.m146338b(C46463b.m146340d(C38224r0.f147766a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPropertyListingsToast());
        writer.mo193593r0("propertyListingAdaptexAnalyticsSuccessEvents");
        C46463b.m146337a(C46463b.m146339c(C38221q0.f147760a, true)).toJson(writer, customScalarAdapters, value.m106540g());
        writer.mo193593r0("tnlFields");
        C46463b.m146337a(C46463b.m146339c(C38189f1.f147691a, true)).toJson(writer, customScalarAdapters, value.m106546m());
        writer.mo193593r0("shoppingSearchListingHeader");
        C46463b.m146337a(C46463b.m146339c(C38180c1.f147670a, true)).toJson(writer, customScalarAdapters, value.m106544k());
    }
}
