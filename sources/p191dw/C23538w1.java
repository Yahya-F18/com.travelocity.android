package p191dw;

import com.expedia.cars.utils.CarsTestingTags;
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
import p191dw.IdentityAuthenticateByOTPFormResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: IdentityAuthenticateByOTPFormResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldw/w1;", "Lma/a;", "Ldw/t1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldw/t1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldw/t1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.w1 */
/* loaded from: classes15.dex */
public final class C23538w1 implements InterfaceC46460a<IdentityAuthenticateByOTPFormResponse> {

    /* renamed from: a */
    @NotNull
    public static final C23538w1 f82365a = new C23538w1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "heading", "description", "oneTimePasscodeField", CarsTestingTags.CONTINUE_BUTTON, "resendCodeButton", "otherOptionsButton", "toolbar", "usePasswordButton", "useAlternativeOTPButton", "analytics");

    /* renamed from: c */
    public static final int f82367c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentityAuthenticateByOTPFormResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        IdentityAuthenticateByOTPFormResponse.OneTimePasscodeField oneTimePasscodeField = null;
        IdentityAuthenticateByOTPFormResponse.ContinueButton continueButton = null;
        IdentityAuthenticateByOTPFormResponse.ResendCodeButton resendCodeButton = null;
        IdentityAuthenticateByOTPFormResponse.OtherOptionsButton otherOptionsButton = null;
        IdentityAuthenticateByOTPFormResponse.Toolbar toolbar = null;
        IdentityAuthenticateByOTPFormResponse.UsePasswordButton usePasswordButton = null;
        IdentityAuthenticateByOTPFormResponse.UseAlternativeOTPButton useAlternativeOTPButton = null;
        List list = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    oneTimePasscodeField = (IdentityAuthenticateByOTPFormResponse.OneTimePasscodeField) C46463b.m146338b(C46463b.m146339c(C23549x1.f82411a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    continueButton = (IdentityAuthenticateByOTPFormResponse.ContinueButton) C46463b.m146338b(C46463b.m146339c(C23527v1.f82332a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    resendCodeButton = (IdentityAuthenticateByOTPFormResponse.ResendCodeButton) C46463b.m146338b(C46463b.m146339c(C23571z1.f82501a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    otherOptionsButton = (IdentityAuthenticateByOTPFormResponse.OtherOptionsButton) C46463b.m146338b(C46463b.m146339c(C23560y1.f82453a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    toolbar = (IdentityAuthenticateByOTPFormResponse.Toolbar) C46463b.m146338b(C46463b.m146339c(C23297a2.f81264a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    usePasswordButton = (IdentityAuthenticateByOTPFormResponse.UsePasswordButton) C46463b.m146338b(C46463b.m146339c(C23319c2.f81346a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    useAlternativeOTPButton = (IdentityAuthenticateByOTPFormResponse.UseAlternativeOTPButton) C46463b.m146338b(C46463b.m146339c(C23308b2.f81308a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23516u1.f82265a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson != null) {
                        return new IdentityAuthenticateByOTPFormResponse(strFromJson, strFromJson2, strFromJson3, oneTimePasscodeField, continueButton, resendCodeButton, otherOptionsButton, toolbar, usePasswordButton, useAlternativeOTPButton, list);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentityAuthenticateByOTPFormResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("heading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("description");
        c46496r0.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("oneTimePasscodeField");
        C46463b.m146338b(C46463b.m146339c(C23549x1.f82411a, true)).toJson(writer, customScalarAdapters, value.getOneTimePasscodeField());
        writer.mo193593r0(CarsTestingTags.CONTINUE_BUTTON);
        C46463b.m146338b(C46463b.m146339c(C23527v1.f82332a, true)).toJson(writer, customScalarAdapters, value.getContinueButton());
        writer.mo193593r0("resendCodeButton");
        C46463b.m146338b(C46463b.m146339c(C23571z1.f82501a, true)).toJson(writer, customScalarAdapters, value.getResendCodeButton());
        writer.mo193593r0("otherOptionsButton");
        C46463b.m146338b(C46463b.m146339c(C23560y1.f82453a, true)).toJson(writer, customScalarAdapters, value.getOtherOptionsButton());
        writer.mo193593r0("toolbar");
        C46463b.m146338b(C46463b.m146339c(C23297a2.f81264a, true)).toJson(writer, customScalarAdapters, value.getToolbar());
        writer.mo193593r0("usePasswordButton");
        C46463b.m146338b(C46463b.m146339c(C23319c2.f81346a, true)).toJson(writer, customScalarAdapters, value.getUsePasswordButton());
        writer.mo193593r0("useAlternativeOTPButton");
        C46463b.m146338b(C46463b.m146339c(C23308b2.f81308a, true)).toJson(writer, customScalarAdapters, value.getUseAlternativeOTPButton());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23516u1.f82265a, true))).toJson(writer, customScalarAdapters, value.m69033a());
    }
}
