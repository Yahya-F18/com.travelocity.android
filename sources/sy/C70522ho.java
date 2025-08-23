package sy;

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
import p497oy.AmenitiesLinkFragment;
import p497oy.C58726m;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.PropertySummaryAmenities;

/* compiled from: PropertySummaryAmenitiesImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/ho;", "Lma/a;", "Lsy/go$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/go$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/go$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.ho */
/* loaded from: classes15.dex */
public final class C70522ho implements InterfaceC46460a<PropertySummaryAmenities.Amenities> {

    /* renamed from: a */
    @NotNull
    public static final C70522ho f282497a = new C70522ho();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "topAmenities", "propertyContentPreferences", "amenitiesAdaptExSuccessEvents");

    /* renamed from: c */
    public static final int f282499c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertySummaryAmenities.Amenities fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        PropertySummaryAmenities.TopAmenities topAmenities = null;
        PropertySummaryAmenities.PropertyContentPreferences propertyContentPreferences = null;
        List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                topAmenities = (PropertySummaryAmenities.TopAmenities) C46463b.m146338b(C46463b.m146339c(C70705mo.f283272a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                propertyContentPreferences = (PropertySummaryAmenities.PropertyContentPreferences) C46463b.m146338b(C46463b.m146339c(C70594jo.f282786a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70558io.f282682a, true))).fromJson(reader, customScalarAdapters);
            }
        }
        reader.rewind();
        AmenitiesLinkFragment amenitiesLinkFragmentM183687a = C58726m.f233490a.fromJson(reader, customScalarAdapters);
        if (strFromJson != null) {
            return new PropertySummaryAmenities.Amenities(strFromJson, topAmenities, propertyContentPreferences, list, amenitiesLinkFragmentM183687a);
        }
        C46471f.m146418a(reader, "__typename");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySummaryAmenities.Amenities value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("topAmenities");
        C46463b.m146338b(C46463b.m146339c(C70705mo.f283272a, true)).toJson(writer, customScalarAdapters, value.getTopAmenities());
        writer.mo193593r0("propertyContentPreferences");
        C46463b.m146338b(C46463b.m146339c(C70594jo.f282786a, true)).toJson(writer, customScalarAdapters, value.getPropertyContentPreferences());
        writer.mo193593r0("amenitiesAdaptExSuccessEvents");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70558io.f282682a, true))).toJson(writer, customScalarAdapters, value.m219990a());
        C58726m.f233490a.toJson(writer, customScalarAdapters, value.getAmenitiesLinkFragment());
    }
}
