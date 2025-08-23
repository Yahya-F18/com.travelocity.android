package p251fw;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityResendCodeButton;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: IdentityResendCodeButtonImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfw/z4;", "Lma/a;", "Lfw/y4$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfw/y4$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfw/y4$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fw.z4 */
/* loaded from: classes15.dex */
public final class C28394z4 implements InterfaceC46460a<IdentityResendCodeButton.Action> {

    /* renamed from: a */
    @NotNull
    public static final C28394z4 f105375a = new C28394z4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f105377c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentityResendCodeButton.Action fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        IdentitySendCodeAction identitySendCodeActionM84428a;
        IdentitySkipNowAction identitySkipNowActionM83733a;
        IdentityVerifyOTPAction identityVerifyOTPActionM84028a;
        IdentityResendOTPAction identityResendOTPActionM83996a;
        IdentityResendEmailOTPAction identityResendEmailOTPActionM83843a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        IdentityResendSMSOTPAction identityResendSMSOTPActionM84136a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentitySendCodeAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identitySendCodeActionM84428a = C28351v5.f105158a.fromJson(reader, customScalarAdapters);
        } else {
            identitySendCodeActionM84428a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentitySkipNowAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identitySkipNowActionM83733a = C28143c6.f104314a.fromJson(reader, customScalarAdapters);
        } else {
            identitySkipNowActionM83733a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityVerifyOTPAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityVerifyOTPActionM84028a = C28232k7.f104670a.fromJson(reader, customScalarAdapters);
        } else {
            identityVerifyOTPActionM84028a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityResendOTPAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityResendOTPActionM83996a = C28219j5.f104628a.fromJson(reader, customScalarAdapters);
        } else {
            identityResendOTPActionM83996a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityResendEmailOTPAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityResendEmailOTPActionM83843a = C28175f5.f104444a.fromJson(reader, customScalarAdapters);
        } else {
            identityResendEmailOTPActionM83843a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityResendSMSOTPAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityResendSMSOTPActionM84136a = C28263n5.f104799a.fromJson(reader, customScalarAdapters);
        }
        return new IdentityResendCodeButton.Action(strFromJson, identitySendCodeActionM84428a, identitySkipNowActionM83733a, identityVerifyOTPActionM84028a, identityResendOTPActionM83996a, identityResendEmailOTPActionM83843a, identityResendSMSOTPActionM84136a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentityResendCodeButton.Action value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getIdentitySendCodeAction() != null) {
            C28351v5.f105158a.toJson(writer, customScalarAdapters, value.getIdentitySendCodeAction());
        }
        if (value.getIdentitySkipNowAction() != null) {
            C28143c6.f104314a.toJson(writer, customScalarAdapters, value.getIdentitySkipNowAction());
        }
        if (value.getIdentityVerifyOTPAction() != null) {
            C28232k7.f104670a.toJson(writer, customScalarAdapters, value.getIdentityVerifyOTPAction());
        }
        if (value.getIdentityResendOTPAction() != null) {
            C28219j5.f104628a.toJson(writer, customScalarAdapters, value.getIdentityResendOTPAction());
        }
        if (value.getIdentityResendEmailOTPAction() != null) {
            C28175f5.f104444a.toJson(writer, customScalarAdapters, value.getIdentityResendEmailOTPAction());
        }
        if (value.getIdentityResendSMSOTPAction() != null) {
            C28263n5.f104799a.toJson(writer, customScalarAdapters, value.getIdentityResendSMSOTPAction());
        }
    }
}
