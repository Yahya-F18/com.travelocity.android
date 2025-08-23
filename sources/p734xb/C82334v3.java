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
import org.jetbrains.annotations.NotNull;
import p699wb.CreditCardApplicationConfirmIdentityScreenQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CreditCardApplicationConfirmIdentityScreenQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/v3;", "Lma/a;", "Lwb/q$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/q$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/q$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.v3 */
/* loaded from: classes12.dex */
public final class C82334v3 implements InterfaceC46460a<CreditCardApplicationConfirmIdentityScreenQuery.CreditCardApplicationConfirmIdentityScreen> {

    /* renamed from: a */
    @NotNull
    public static final C82334v3 f339929a = new C82334v3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("toolbarTitle", "description", "header", "inactivityAndTimeout", "title", OTUXParamsKeys.OT_UX_BUTTONS, "earlyExitDialog", "requestNewSecurityCode", "securityCodeNotReceived", "securityCodeRequestToast", "securityCode", "footer");

    /* renamed from: c */
    public static final int f339931c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreditCardApplicationConfirmIdentityScreenQuery.CreditCardApplicationConfirmIdentityScreen fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List listFromJson = null;
        CreditCardApplicationConfirmIdentityScreenQuery.Header header = null;
        CreditCardApplicationConfirmIdentityScreenQuery.InactivityAndTimeout inactivityAndTimeout = null;
        String strFromJson2 = null;
        List listFromJson2 = null;
        CreditCardApplicationConfirmIdentityScreenQuery.EarlyExitDialog earlyExitDialog = null;
        CreditCardApplicationConfirmIdentityScreenQuery.RequestNewSecurityCode requestNewSecurityCode = null;
        CreditCardApplicationConfirmIdentityScreenQuery.SecurityCodeNotReceived securityCodeNotReceived = null;
        CreditCardApplicationConfirmIdentityScreenQuery.SecurityCodeRequestToast securityCodeRequestToast = null;
        CreditCardApplicationConfirmIdentityScreenQuery.SecurityCode securityCode = null;
        String strFromJson3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C82372x3.f340041a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    header = (CreditCardApplicationConfirmIdentityScreenQuery.Header) C46463b.m146339c(C82410z3.f340141a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    inactivityAndTimeout = (CreditCardApplicationConfirmIdentityScreenQuery.InactivityAndTimeout) C46463b.m146339c(C81919a4.f338798a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C82315u3.f339876a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    earlyExitDialog = (CreditCardApplicationConfirmIdentityScreenQuery.EarlyExitDialog) C46463b.m146339c(C82391y3.f340090a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    requestNewSecurityCode = (CreditCardApplicationConfirmIdentityScreenQuery.RequestNewSecurityCode) C46463b.m146339c(C81939b4.f338854a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    securityCodeNotReceived = (CreditCardApplicationConfirmIdentityScreenQuery.SecurityCodeNotReceived) C46463b.m146339c(C81979d4.f338966a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    securityCodeRequestToast = (CreditCardApplicationConfirmIdentityScreenQuery.SecurityCodeRequestToast) C46463b.m146338b(C46463b.m146339c(C81999e4.f339016a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    securityCode = (CreditCardApplicationConfirmIdentityScreenQuery.SecurityCode) C46463b.m146339c(C81959c4.f338912a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "toolbarTitle");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "description");
                        throw new KotlinNothingValueException();
                    }
                    if (header == null) {
                        C46471f.m146418a(reader, "header");
                        throw new KotlinNothingValueException();
                    }
                    if (inactivityAndTimeout == null) {
                        C46471f.m146418a(reader, "inactivityAndTimeout");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_BUTTONS);
                        throw new KotlinNothingValueException();
                    }
                    if (earlyExitDialog == null) {
                        C46471f.m146418a(reader, "earlyExitDialog");
                        throw new KotlinNothingValueException();
                    }
                    if (requestNewSecurityCode == null) {
                        C46471f.m146418a(reader, "requestNewSecurityCode");
                        throw new KotlinNothingValueException();
                    }
                    if (securityCodeNotReceived == null) {
                        C46471f.m146418a(reader, "securityCodeNotReceived");
                        throw new KotlinNothingValueException();
                    }
                    if (securityCode == null) {
                        C46471f.m146418a(reader, "securityCode");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 != null) {
                        return new CreditCardApplicationConfirmIdentityScreenQuery.CreditCardApplicationConfirmIdentityScreen(strFromJson, listFromJson, header, inactivityAndTimeout, strFromJson2, listFromJson2, earlyExitDialog, requestNewSecurityCode, securityCodeNotReceived, securityCodeRequestToast, securityCode, strFromJson3);
                    }
                    C46471f.m146418a(reader, "footer");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CreditCardApplicationConfirmIdentityScreenQuery.CreditCardApplicationConfirmIdentityScreen value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("toolbarTitle");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getToolbarTitle());
        writer.mo193593r0("description");
        C46463b.m146337a(C46463b.m146339c(C82372x3.f340041a, true)).toJson(writer, customScalarAdapters, value.m248948b());
        writer.mo193593r0("header");
        C46463b.m146339c(C82410z3.f340141a, true).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("inactivityAndTimeout");
        C46463b.m146339c(C81919a4.f338798a, true).toJson(writer, customScalarAdapters, value.getInactivityAndTimeout());
        writer.mo193593r0("title");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_BUTTONS);
        C46463b.m146337a(C46463b.m146339c(C82315u3.f339876a, true)).toJson(writer, customScalarAdapters, value.m248947a());
        writer.mo193593r0("earlyExitDialog");
        C46463b.m146339c(C82391y3.f340090a, true).toJson(writer, customScalarAdapters, value.getEarlyExitDialog());
        writer.mo193593r0("requestNewSecurityCode");
        C46463b.m146339c(C81939b4.f338854a, true).toJson(writer, customScalarAdapters, value.getRequestNewSecurityCode());
        writer.mo193593r0("securityCodeNotReceived");
        C46463b.m146339c(C81979d4.f338966a, true).toJson(writer, customScalarAdapters, value.getSecurityCodeNotReceived());
        writer.mo193593r0("securityCodeRequestToast");
        C46463b.m146338b(C46463b.m146339c(C81999e4.f339016a, true)).toJson(writer, customScalarAdapters, value.getSecurityCodeRequestToast());
        writer.mo193593r0("securityCode");
        C46463b.m146339c(C81959c4.f338912a, true).toJson(writer, customScalarAdapters, value.getSecurityCode());
        writer.mo193593r0("footer");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getFooter());
    }
}
