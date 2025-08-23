package p191dw;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAddPhoneFormSuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: IdentityAddPhoneFormSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldw/i0;", "Lma/a;", "Ldw/f0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldw/f0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldw/f0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.i0 */
/* loaded from: classes15.dex */
public final class C23383i0 implements InterfaceC46460a<IdentityAddPhoneFormSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C23383i0 f81660a = new C23383i0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "description", "phoneNumberField", "sendCodeButton", "skipNowButton", "deletePhoneNumberButton", "addPhoneFormContext", "privacyStatement", "analytics");

    /* renamed from: c */
    public static final int f81662c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentityAddPhoneFormSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        IdentityAddPhoneFormSuccessResponse.PhoneNumberField phoneNumberField = null;
        IdentityAddPhoneFormSuccessResponse.SendCodeButton sendCodeButton = null;
        IdentityAddPhoneFormSuccessResponse.SkipNowButton skipNowButton = null;
        IdentityAddPhoneFormSuccessResponse.DeletePhoneNumberButton deletePhoneNumberButton = null;
        String strFromJson3 = null;
        IdentityAddPhoneFormSuccessResponse.PrivacyStatement privacyStatement = null;
        List list = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    phoneNumberField = (IdentityAddPhoneFormSuccessResponse.PhoneNumberField) C46463b.m146338b(C46463b.m146339c(C23394j0.f81700a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    sendCodeButton = (IdentityAddPhoneFormSuccessResponse.SendCodeButton) C46463b.m146338b(C46463b.m146339c(C23416l0.f81837a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    skipNowButton = (IdentityAddPhoneFormSuccessResponse.SkipNowButton) C46463b.m146338b(C46463b.m146339c(C23427m0.f81879a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    deletePhoneNumberButton = (IdentityAddPhoneFormSuccessResponse.DeletePhoneNumberButton) C46463b.m146338b(C46463b.m146339c(C23372h0.f81619a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    privacyStatement = (IdentityAddPhoneFormSuccessResponse.PrivacyStatement) C46463b.m146338b(C46463b.m146339c(C23405k0.f81743a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23361g0.f81555a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new IdentityAddPhoneFormSuccessResponse(strFromJson, strFromJson2, phoneNumberField, sendCodeButton, skipNowButton, deletePhoneNumberButton, strFromJson3, privacyStatement, list);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentityAddPhoneFormSuccessResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("description");
        c46496r0.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("phoneNumberField");
        C46463b.m146338b(C46463b.m146339c(C23394j0.f81700a, true)).toJson(writer, customScalarAdapters, value.getPhoneNumberField());
        writer.mo193593r0("sendCodeButton");
        C46463b.m146338b(C46463b.m146339c(C23416l0.f81837a, true)).toJson(writer, customScalarAdapters, value.getSendCodeButton());
        writer.mo193593r0("skipNowButton");
        C46463b.m146338b(C46463b.m146339c(C23427m0.f81879a, true)).toJson(writer, customScalarAdapters, value.getSkipNowButton());
        writer.mo193593r0("deletePhoneNumberButton");
        C46463b.m146338b(C46463b.m146339c(C23372h0.f81619a, true)).toJson(writer, customScalarAdapters, value.getDeletePhoneNumberButton());
        writer.mo193593r0("addPhoneFormContext");
        c46496r0.toJson(writer, customScalarAdapters, value.getAddPhoneFormContext());
        writer.mo193593r0("privacyStatement");
        C46463b.m146338b(C46463b.m146339c(C23405k0.f81743a, true)).toJson(writer, customScalarAdapters, value.getPrivacyStatement());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23361g0.f81555a, true))).toJson(writer, customScalarAdapters, value.m68461b());
    }
}
