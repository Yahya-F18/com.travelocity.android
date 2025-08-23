package tm;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import tm.UniversalProfileAddressField;

/* compiled from: UniversalProfileAddressFieldImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltm/q1;", "Lma/a;", "Ltm/j1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltm/j1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltm/j1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.q1 */
/* loaded from: classes14.dex */
public final class C73495q1 implements InterfaceC46460a<UniversalProfileAddressField> {

    /* renamed from: a */
    @NotNull
    public static final C73495q1 f296892a = new C73495q1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "country", "addressLine1", "addressLine2", "city", "state", "zipCode", "universalProfileIdentifier");

    /* renamed from: c */
    public static final int f296894c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileAddressField fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        UniversalProfileAddressField.Heading heading = null;
        UniversalProfileAddressField.Country country = null;
        UniversalProfileAddressField.AddressLine1 addressLine1 = null;
        UniversalProfileAddressField.AddressLine2 addressLine2 = null;
        UniversalProfileAddressField.City city = null;
        UniversalProfileAddressField.State state = null;
        UniversalProfileAddressField.ZipCode zipCode = null;
        String strFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    heading = (UniversalProfileAddressField.Heading) C46463b.m146339c(C73463o1.f296748a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    country = (UniversalProfileAddressField.Country) C46463b.m146339c(C73447n1.f296700a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    addressLine1 = (UniversalProfileAddressField.AddressLine1) C46463b.m146339c(C73399k1.f296529a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    addressLine2 = (UniversalProfileAddressField.AddressLine2) C46463b.m146339c(C73415l1.f296587a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    city = (UniversalProfileAddressField.City) C46463b.m146339c(C73431m1.f296637a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    state = (UniversalProfileAddressField.State) C46463b.m146339c(C73479p1.f296827a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    zipCode = (UniversalProfileAddressField.ZipCode) C46463b.m146339c(C73511r1.f296965a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (heading == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (country == null) {
                        C46471f.m146418a(reader, "country");
                        throw new KotlinNothingValueException();
                    }
                    if (addressLine1 == null) {
                        C46471f.m146418a(reader, "addressLine1");
                        throw new KotlinNothingValueException();
                    }
                    if (addressLine2 == null) {
                        C46471f.m146418a(reader, "addressLine2");
                        throw new KotlinNothingValueException();
                    }
                    if (city == null) {
                        C46471f.m146418a(reader, "city");
                        throw new KotlinNothingValueException();
                    }
                    if (state == null) {
                        C46471f.m146418a(reader, "state");
                        throw new KotlinNothingValueException();
                    }
                    if (zipCode != null) {
                        return new UniversalProfileAddressField(heading, country, addressLine1, addressLine2, city, state, zipCode, strFromJson);
                    }
                    C46471f.m146418a(reader, "zipCode");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileAddressField value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146339c(C73463o1.f296748a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("country");
        C46463b.m146339c(C73447n1.f296700a, true).toJson(writer, customScalarAdapters, value.getCountry());
        writer.mo193593r0("addressLine1");
        C46463b.m146339c(C73399k1.f296529a, true).toJson(writer, customScalarAdapters, value.getAddressLine1());
        writer.mo193593r0("addressLine2");
        C46463b.m146339c(C73415l1.f296587a, true).toJson(writer, customScalarAdapters, value.getAddressLine2());
        writer.mo193593r0("city");
        C46463b.m146339c(C73431m1.f296637a, true).toJson(writer, customScalarAdapters, value.getCity());
        writer.mo193593r0("state");
        C46463b.m146339c(C73479p1.f296827a, true).toJson(writer, customScalarAdapters, value.getState());
        writer.mo193593r0("zipCode");
        C46463b.m146339c(C73511r1.f296965a, true).toJson(writer, customScalarAdapters, value.getZipCode());
        writer.mo193593r0("universalProfileIdentifier");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getUniversalProfileIdentifier());
    }
}
