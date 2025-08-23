package re;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.FlightDelayBenefitPass;

/* compiled from: FlightDelayBenefitPassImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/kv;", "Lma/a;", "Lre/iv;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/iv;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/iv;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.kv */
/* loaded from: classes13.dex */
public final class C64591kv implements InterfaceC46460a<FlightDelayBenefitPass> {

    /* renamed from: a */
    @NotNull
    public static final C64591kv f258056a = new C64591kv();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("brandLogo", "expiresOn", "expiresOnAccessibilityLabel", "expiresOnLabel", "name", "paginationText", "passAccessibilityLabel", "qrCode", "qrId", "qrIdAccessibilityLabel");

    /* renamed from: c */
    public static final int f258058c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightDelayBenefitPass fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightDelayBenefitPass.BrandLogo brandLogo = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        FlightDelayBenefitPass.QrCode qrCode = null;
        String strFromJson7 = null;
        String strFromJson8 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    brandLogo = (FlightDelayBenefitPass.BrandLogo) C46463b.m146339c(C64529jv.f257822a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    qrCode = (FlightDelayBenefitPass.QrCode) C46463b.m146339c(C64633lv.f258305a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson7 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    strFromJson8 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (brandLogo == null) {
                        C46471f.m146418a(reader, "brandLogo");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "expiresOn");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "expiresOnLabel");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, "name");
                        throw new KotlinNothingValueException();
                    }
                    if (qrCode == null) {
                        C46471f.m146418a(reader, "qrCode");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson7 != null) {
                        return new FlightDelayBenefitPass(brandLogo, strFromJson, strFromJson2, strFromJson3, strFromJson4, strFromJson5, strFromJson6, qrCode, strFromJson7, strFromJson8);
                    }
                    C46471f.m146418a(reader, "qrId");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightDelayBenefitPass value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("brandLogo");
        C46463b.m146339c(C64529jv.f257822a, true).toJson(writer, customScalarAdapters, value.getBrandLogo());
        writer.mo193593r0("expiresOn");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getExpiresOn());
        writer.mo193593r0("expiresOnAccessibilityLabel");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getExpiresOnAccessibilityLabel());
        writer.mo193593r0("expiresOnLabel");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getExpiresOnLabel());
        writer.mo193593r0("name");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getName());
        writer.mo193593r0("paginationText");
        c46496r0.toJson(writer, customScalarAdapters, value.getPaginationText());
        writer.mo193593r0("passAccessibilityLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getPassAccessibilityLabel());
        writer.mo193593r0("qrCode");
        C46463b.m146339c(C64633lv.f258305a, true).toJson(writer, customScalarAdapters, value.getQrCode());
        writer.mo193593r0("qrId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getQrId());
        writer.mo193593r0("qrIdAccessibilityLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getQrIdAccessibilityLabel());
    }
}
