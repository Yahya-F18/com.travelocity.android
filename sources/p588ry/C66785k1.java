package p588ry;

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
import p556qy.PropertyContentQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.AboutThisHost;
import sy.AboutThisProperty;
import sy.Amenities;
import sy.C70417ez;
import sy.C70830q1;
import sy.C70841qc;
import sy.C70903s0;
import sy.C70943t3;
import sy.C71051w0;
import sy.ImportantInfo;
import sy.Policies;
import sy.SpecialFeatures;

/* compiled from: PropertyContentQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lry/k1;", "Lma/a;", "Lqy/i$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lqy/i$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lqy/i$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ry.k1 */
/* loaded from: classes15.dex */
public final class C66785k1 implements InterfaceC46460a<PropertyContentQuery.PropertyInfo> {

    /* renamed from: a */
    @NotNull
    public static final C66785k1 f267529a = new C66785k1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "id");

    /* renamed from: c */
    public static final int f267531c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyContentQuery.PropertyInfo fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 1) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        reader.rewind();
        AboutThisProperty aboutThisPropertyFromJson = C71051w0.f284791a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        AboutThisHost aboutThisHostFromJson = C70903s0.f284303a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        Amenities amenitiesFromJson = C70830q1.f283981a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        Policies policiesFromJson = C70841qc.f284009a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        ImportantInfo importantInfoFromJson = C70943t3.f284439a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        SpecialFeatures specialFeaturesFromJson = C70417ez.f282056a.fromJson(reader, customScalarAdapters);
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new PropertyContentQuery.PropertyInfo(strFromJson, strFromJson2, aboutThisPropertyFromJson, aboutThisHostFromJson, amenitiesFromJson, policiesFromJson, importantInfoFromJson, specialFeaturesFromJson);
        }
        C46471f.m146418a(reader, "id");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyContentQuery.PropertyInfo value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("id");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        C71051w0.f284791a.toJson(writer, customScalarAdapters, value.getAboutThisProperty());
        C70903s0.f284303a.toJson(writer, customScalarAdapters, value.getAboutThisHost());
        C70830q1.f283981a.toJson(writer, customScalarAdapters, value.getAmenities());
        C70841qc.f284009a.toJson(writer, customScalarAdapters, value.getPolicies());
        C70943t3.f284439a.toJson(writer, customScalarAdapters, value.getImportantInfo());
        C70417ez.f282056a.toJson(writer, customScalarAdapters, value.getSpecialFeatures());
    }
}
