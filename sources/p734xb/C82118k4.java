package p734xb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.pa0;
import nd0.C54317j7;
import org.jetbrains.annotations.NotNull;
import p699wb.CreditCardApplicationPrefillScreenQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CreditCardApplicationPrefillScreenQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/k4;", "Lma/a;", "Lwb/s$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/s$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/s$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.k4 */
/* loaded from: classes12.dex */
public final class C82118k4 implements InterfaceC46460a<CreditCardApplicationPrefillScreenQuery.CreditCardApplicationPrefillScreen> {

    /* renamed from: a */
    @NotNull
    public static final C82118k4 f339347a = new C82118k4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("acquisitionId", "toolbarTitle", "header", "cardType", "inactivityAndTimeout", "title", "subtitles", "phoneNumber", "phoneNumberDescriptionExpando", "ssnItinInputField", OTUXParamsKeys.OT_UX_BUTTONS, "earlyExitDialog");

    /* renamed from: c */
    public static final int f339349c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreditCardApplicationPrefillScreenQuery.CreditCardApplicationPrefillScreen fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        CreditCardApplicationPrefillScreenQuery.Header header = null;
        pa0 pa0VarFromJson = null;
        CreditCardApplicationPrefillScreenQuery.InactivityAndTimeout inactivityAndTimeout = null;
        String strFromJson3 = null;
        List listFromJson = null;
        CreditCardApplicationPrefillScreenQuery.PhoneNumber phoneNumber = null;
        CreditCardApplicationPrefillScreenQuery.PhoneNumberDescriptionExpando phoneNumberDescriptionExpando = null;
        CreditCardApplicationPrefillScreenQuery.SsnItinInputField ssnItinInputField = null;
        List listFromJson2 = null;
        CreditCardApplicationPrefillScreenQuery.EarlyExitDialog earlyExitDialog = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    header = (CreditCardApplicationPrefillScreenQuery.Header) C46463b.m146339c(C82178n4.f339511a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    pa0VarFromJson = C54317j7.f216713a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    inactivityAndTimeout = (CreditCardApplicationPrefillScreenQuery.InactivityAndTimeout) C46463b.m146339c(C82198o4.f339567a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    phoneNumber = (CreditCardApplicationPrefillScreenQuery.PhoneNumber) C46463b.m146339c(C82218p4.f339619a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    phoneNumberDescriptionExpando = (CreditCardApplicationPrefillScreenQuery.PhoneNumberDescriptionExpando) C46463b.m146339c(C82238q4.f339673a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    ssnItinInputField = (CreditCardApplicationPrefillScreenQuery.SsnItinInputField) C46463b.m146339c(C82258r4.f339727a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C82098j4.f339289a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    earlyExitDialog = (CreditCardApplicationPrefillScreenQuery.EarlyExitDialog) C46463b.m146339c(C82158m4.f339457a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "acquisitionId");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "toolbarTitle");
                        throw new KotlinNothingValueException();
                    }
                    if (header == null) {
                        C46471f.m146418a(reader, "header");
                        throw new KotlinNothingValueException();
                    }
                    if (pa0VarFromJson == null) {
                        C46471f.m146418a(reader, "cardType");
                        throw new KotlinNothingValueException();
                    }
                    if (inactivityAndTimeout == null) {
                        C46471f.m146418a(reader, "inactivityAndTimeout");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "subtitles");
                        throw new KotlinNothingValueException();
                    }
                    if (phoneNumber == null) {
                        C46471f.m146418a(reader, "phoneNumber");
                        throw new KotlinNothingValueException();
                    }
                    if (phoneNumberDescriptionExpando == null) {
                        C46471f.m146418a(reader, "phoneNumberDescriptionExpando");
                        throw new KotlinNothingValueException();
                    }
                    if (ssnItinInputField == null) {
                        C46471f.m146418a(reader, "ssnItinInputField");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_BUTTONS);
                        throw new KotlinNothingValueException();
                    }
                    if (earlyExitDialog != null) {
                        return new CreditCardApplicationPrefillScreenQuery.CreditCardApplicationPrefillScreen(strFromJson, strFromJson2, header, pa0VarFromJson, inactivityAndTimeout, strFromJson3, listFromJson, phoneNumber, phoneNumberDescriptionExpando, ssnItinInputField, listFromJson2, earlyExitDialog);
                    }
                    C46471f.m146418a(reader, "earlyExitDialog");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CreditCardApplicationPrefillScreenQuery.CreditCardApplicationPrefillScreen value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("acquisitionId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAcquisitionId());
        writer.mo193593r0("toolbarTitle");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getToolbarTitle());
        writer.mo193593r0("header");
        C46463b.m146339c(C82178n4.f339511a, true).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("cardType");
        C54317j7.f216713a.toJson(writer, customScalarAdapters, value.getCardType());
        writer.mo193593r0("inactivityAndTimeout");
        C46463b.m146339c(C82198o4.f339567a, true).toJson(writer, customScalarAdapters, value.getInactivityAndTimeout());
        writer.mo193593r0("title");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("subtitles");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m249135j());
        writer.mo193593r0("phoneNumber");
        C46463b.m146339c(C82218p4.f339619a, true).toJson(writer, customScalarAdapters, value.getPhoneNumber());
        writer.mo193593r0("phoneNumberDescriptionExpando");
        C46463b.m146339c(C82238q4.f339673a, true).toJson(writer, customScalarAdapters, value.getPhoneNumberDescriptionExpando());
        writer.mo193593r0("ssnItinInputField");
        C46463b.m146339c(C82258r4.f339727a, true).toJson(writer, customScalarAdapters, value.getSsnItinInputField());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_BUTTONS);
        C46463b.m146337a(C46463b.m146339c(C82098j4.f339289a, true)).toJson(writer, customScalarAdapters, value.m249127b());
        writer.mo193593r0("earlyExitDialog");
        C46463b.m146339c(C82158m4.f339457a, true).toJson(writer, customScalarAdapters, value.getEarlyExitDialog());
    }
}
