package o03;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: IdentityATOWidgetActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lo03/e1;", "Lma/a;", "Lo03/d1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lo03/d1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lo03/d1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.e1 */
/* loaded from: classes3.dex */
public final class C56544e1 implements InterfaceC46460a<IdentityATOWidgetAction> {

    /* renamed from: a */
    @NotNull
    public static final C56544e1 f224118a = new C56544e1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentityATOWidgetAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        IdentityCSRFAtoAction identityCSRFAtoActionFromJson;
        IdentityCaptchaSafetyNetAndroidWidgetAction identityCaptchaSafetyNetAndroidWidgetActionFromJson;
        IdentityCaptchaArkoseMobileAppWidgetAction identityCaptchaArkoseMobileAppWidgetActionFromJson;
        IdentityTrustWidgetAction identityTrustWidgetActionFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        IdentityDeviceCheckWidgetAction identityDeviceCheckWidgetActionFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityCsrfWidgetAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityCSRFAtoActionFromJson = C56703r1.f224649a.fromJson(reader, customScalarAdapters);
        } else {
            identityCSRFAtoActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityCaptchaSafetyNetAndroidWidgetAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityCaptchaSafetyNetAndroidWidgetActionFromJson = C56751v1.f224816a.fromJson(reader, customScalarAdapters);
        } else {
            identityCaptchaSafetyNetAndroidWidgetActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityCaptchaArkoseMobileAppWidgetAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityCaptchaArkoseMobileAppWidgetActionFromJson = C56727t1.f224748a.fromJson(reader, customScalarAdapters);
        } else {
            identityCaptchaArkoseMobileAppWidgetActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityTrustWidgetAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityTrustWidgetActionFromJson = C56511b7.f223979a.fromJson(reader, customScalarAdapters);
        } else {
            identityTrustWidgetActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityDeviceCheckWidgetAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityDeviceCheckWidgetActionFromJson = C56799z1.f224984a.fromJson(reader, customScalarAdapters);
        }
        return new IdentityATOWidgetAction(strFromJson, identityCSRFAtoActionFromJson, identityCaptchaSafetyNetAndroidWidgetActionFromJson, identityCaptchaArkoseMobileAppWidgetActionFromJson, identityTrustWidgetActionFromJson, identityDeviceCheckWidgetActionFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentityATOWidgetAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getIdentityCSRFAtoAction() != null) {
            C56703r1.f224649a.toJson(writer, customScalarAdapters, value.getIdentityCSRFAtoAction());
        }
        if (value.getIdentityCaptchaSafetyNetAndroidWidgetAction() != null) {
            C56751v1.f224816a.toJson(writer, customScalarAdapters, value.getIdentityCaptchaSafetyNetAndroidWidgetAction());
        }
        if (value.getIdentityCaptchaArkoseMobileAppWidgetAction() != null) {
            C56727t1.f224748a.toJson(writer, customScalarAdapters, value.getIdentityCaptchaArkoseMobileAppWidgetAction());
        }
        if (value.getIdentityTrustWidgetAction() != null) {
            C56511b7.f223979a.toJson(writer, customScalarAdapters, value.getIdentityTrustWidgetAction());
        }
        if (value.getIdentityDeviceCheckWidgetAction() != null) {
            C56799z1.f224984a.toJson(writer, customScalarAdapters, value.getIdentityDeviceCheckWidgetAction());
        }
    }
}
