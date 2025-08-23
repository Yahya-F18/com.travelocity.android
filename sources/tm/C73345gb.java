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
import tm.UniversalProfilePhoneField;

/* compiled from: UniversalProfilePhoneFieldImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltm/gb;", "Lma/a;", "Ltm/bb;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltm/bb;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltm/bb;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.gb */
/* loaded from: classes14.dex */
public final class C73345gb implements InterfaceC46460a<UniversalProfilePhoneField> {

    /* renamed from: a */
    @NotNull
    public static final C73345gb f296303a = new C73345gb();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "countryCode", "number", "smsInfo", "universalProfileIdentifier");

    /* renamed from: c */
    public static final int f296305c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfilePhoneField fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        UniversalProfilePhoneField.Heading heading = null;
        UniversalProfilePhoneField.CountryCode countryCode = null;
        UniversalProfilePhoneField.Number number = null;
        UniversalProfilePhoneField.SmsInfo smsInfo = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                heading = (UniversalProfilePhoneField.Heading) C46463b.m146339c(C73297db.f296109a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                countryCode = (UniversalProfilePhoneField.CountryCode) C46463b.m146339c(C73281cb.f296033a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                number = (UniversalProfilePhoneField.Number) C46463b.m146339c(C73313eb.f296164a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                smsInfo = (UniversalProfilePhoneField.SmsInfo) C46463b.m146338b(C46463b.m146339c(C73329fb.f296236a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
        if (heading == null) {
            C46471f.m146418a(reader, "heading");
            throw new KotlinNothingValueException();
        }
        if (countryCode == null) {
            C46471f.m146418a(reader, "countryCode");
            throw new KotlinNothingValueException();
        }
        if (number != null) {
            return new UniversalProfilePhoneField(heading, countryCode, number, smsInfo, strFromJson);
        }
        C46471f.m146418a(reader, "number");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfilePhoneField value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146339c(C73297db.f296109a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("countryCode");
        C46463b.m146339c(C73281cb.f296033a, true).toJson(writer, customScalarAdapters, value.getCountryCode());
        writer.mo193593r0("number");
        C46463b.m146339c(C73313eb.f296164a, true).toJson(writer, customScalarAdapters, value.getNumber());
        writer.mo193593r0("smsInfo");
        C46463b.m146338b(C46463b.m146339c(C73329fb.f296236a, true)).toJson(writer, customScalarAdapters, value.getSmsInfo());
        writer.mo193593r0("universalProfileIdentifier");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getUniversalProfileIdentifier());
    }
}
