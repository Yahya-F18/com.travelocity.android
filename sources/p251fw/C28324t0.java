package p251fw;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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

/* compiled from: IdentityAccountTakeOverWidgetActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfw/t0;", "Lma/a;", "Lfw/s0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfw/s0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfw/s0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fw.t0 */
/* loaded from: classes15.dex */
public final class C28324t0 implements InterfaceC46460a<IdentityAccountTakeOverWidgetAction> {

    /* renamed from: a */
    @NotNull
    public static final C28324t0 f105059a = new C28324t0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f105061c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentityAccountTakeOverWidgetAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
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
            identityCSRFAtoActionFromJson = C28248m1.f104750a.fromJson(reader, customScalarAdapters);
        } else {
            identityCSRFAtoActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityCaptchaSafetyNetAndroidWidgetAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityCaptchaSafetyNetAndroidWidgetActionFromJson = C28380y1.f105306a.fromJson(reader, customScalarAdapters);
        } else {
            identityCaptchaSafetyNetAndroidWidgetActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityCaptchaArkoseMobileAppWidgetAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityCaptchaArkoseMobileAppWidgetActionFromJson = C28358w1.f105181a.fromJson(reader, customScalarAdapters);
        } else {
            identityCaptchaArkoseMobileAppWidgetActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityTrustWidgetAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityTrustWidgetActionFromJson = C28144c7.f104317a.fromJson(reader, customScalarAdapters);
        } else {
            identityTrustWidgetActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityDeviceCheckWidgetAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityDeviceCheckWidgetActionFromJson = C28359w2.f105184a.fromJson(reader, customScalarAdapters);
        }
        return new IdentityAccountTakeOverWidgetAction(strFromJson, identityCSRFAtoActionFromJson, identityCaptchaSafetyNetAndroidWidgetActionFromJson, identityCaptchaArkoseMobileAppWidgetActionFromJson, identityTrustWidgetActionFromJson, identityDeviceCheckWidgetActionFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentityAccountTakeOverWidgetAction value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getIdentityCSRFAtoAction() != null) {
            C28248m1.f104750a.toJson(writer, customScalarAdapters, value.getIdentityCSRFAtoAction());
        }
        if (value.getIdentityCaptchaSafetyNetAndroidWidgetAction() != null) {
            C28380y1.f105306a.toJson(writer, customScalarAdapters, value.getIdentityCaptchaSafetyNetAndroidWidgetAction());
        }
        if (value.getIdentityCaptchaArkoseMobileAppWidgetAction() != null) {
            C28358w1.f105181a.toJson(writer, customScalarAdapters, value.getIdentityCaptchaArkoseMobileAppWidgetAction());
        }
        if (value.getIdentityTrustWidgetAction() != null) {
            C28144c7.f104317a.toJson(writer, customScalarAdapters, value.getIdentityTrustWidgetAction());
        }
        if (value.getIdentityDeviceCheckWidgetAction() != null) {
            C28359w2.f105184a.toJson(writer, customScalarAdapters, value.getIdentityDeviceCheckWidgetAction());
        }
    }
}
