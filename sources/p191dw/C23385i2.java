package p191dw;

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
import p191dw.IdentityAuthenticateByPasswordFormResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: IdentityAuthenticateByPasswordFormResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldw/i2;", "Lma/a;", "Ldw/d2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldw/d2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldw/d2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.i2 */
/* loaded from: classes15.dex */
public final class C23385i2 implements InterfaceC46460a<IdentityAuthenticateByPasswordFormResponse> {

    /* renamed from: a */
    @NotNull
    public static final C23385i2 f81666a = new C23385i2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "heading", "emailLabel", "emailValue", "emailAuthButton", "passwordInputField", "forgotPasswordLink", "rememberMeCheckbox", "signInButton", "otherOptionsButton", "toolbar", "analytics");

    /* renamed from: c */
    public static final int f81668c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentityAuthenticateByPasswordFormResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        IdentityAuthenticateByPasswordFormResponse.EmailValue emailValue = null;
        IdentityAuthenticateByPasswordFormResponse.EmailAuthButton emailAuthButton = null;
        IdentityAuthenticateByPasswordFormResponse.PasswordInputField passwordInputField = null;
        IdentityAuthenticateByPasswordFormResponse.ForgotPasswordLink forgotPasswordLink = null;
        IdentityAuthenticateByPasswordFormResponse.RememberMeCheckbox rememberMeCheckbox = null;
        IdentityAuthenticateByPasswordFormResponse.SignInButton signInButton = null;
        IdentityAuthenticateByPasswordFormResponse.OtherOptionsButton otherOptionsButton = null;
        IdentityAuthenticateByPasswordFormResponse.Toolbar toolbar = null;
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
                    emailValue = (IdentityAuthenticateByPasswordFormResponse.EmailValue) C46463b.m146338b(C46463b.m146339c(C23363g2.f81566a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    emailAuthButton = (IdentityAuthenticateByPasswordFormResponse.EmailAuthButton) C46463b.m146338b(C46463b.m146339c(C23352f2.f81516a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    passwordInputField = (IdentityAuthenticateByPasswordFormResponse.PasswordInputField) C46463b.m146338b(C46463b.m146339c(C23407k2.f81755a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    forgotPasswordLink = (IdentityAuthenticateByPasswordFormResponse.ForgotPasswordLink) C46463b.m146338b(C46463b.m146339c(C23374h2.f81625a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    rememberMeCheckbox = (IdentityAuthenticateByPasswordFormResponse.RememberMeCheckbox) C46463b.m146338b(C46463b.m146339c(C23418l2.f81843a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    signInButton = (IdentityAuthenticateByPasswordFormResponse.SignInButton) C46463b.m146338b(C46463b.m146339c(C23429m2.f81885a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    otherOptionsButton = (IdentityAuthenticateByPasswordFormResponse.OtherOptionsButton) C46463b.m146338b(C46463b.m146339c(C23396j2.f81706a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    toolbar = (IdentityAuthenticateByPasswordFormResponse.Toolbar) C46463b.m146338b(C46463b.m146339c(C23440n2.f81938a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23341e2.f81461a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson != null) {
                        return new IdentityAuthenticateByPasswordFormResponse(strFromJson, strFromJson2, strFromJson3, emailValue, emailAuthButton, passwordInputField, forgotPasswordLink, rememberMeCheckbox, signInButton, otherOptionsButton, toolbar, list);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentityAuthenticateByPasswordFormResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("heading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("emailLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getEmailLabel());
        writer.mo193593r0("emailValue");
        C46463b.m146338b(C46463b.m146339c(C23363g2.f81566a, true)).toJson(writer, customScalarAdapters, value.getEmailValue());
        writer.mo193593r0("emailAuthButton");
        C46463b.m146338b(C46463b.m146339c(C23352f2.f81516a, true)).toJson(writer, customScalarAdapters, value.getEmailAuthButton());
        writer.mo193593r0("passwordInputField");
        C46463b.m146338b(C46463b.m146339c(C23407k2.f81755a, true)).toJson(writer, customScalarAdapters, value.getPasswordInputField());
        writer.mo193593r0("forgotPasswordLink");
        C46463b.m146338b(C46463b.m146339c(C23374h2.f81625a, true)).toJson(writer, customScalarAdapters, value.getForgotPasswordLink());
        writer.mo193593r0("rememberMeCheckbox");
        C46463b.m146338b(C46463b.m146339c(C23418l2.f81843a, true)).toJson(writer, customScalarAdapters, value.getRememberMeCheckbox());
        writer.mo193593r0("signInButton");
        C46463b.m146338b(C46463b.m146339c(C23429m2.f81885a, true)).toJson(writer, customScalarAdapters, value.getSignInButton());
        writer.mo193593r0("otherOptionsButton");
        C46463b.m146338b(C46463b.m146339c(C23396j2.f81706a, true)).toJson(writer, customScalarAdapters, value.getOtherOptionsButton());
        writer.mo193593r0("toolbar");
        C46463b.m146338b(C46463b.m146339c(C23440n2.f81938a, true)).toJson(writer, customScalarAdapters, value.getToolbar());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23341e2.f81461a, true))).toJson(writer, customScalarAdapters, value.m68384a());
    }
}
