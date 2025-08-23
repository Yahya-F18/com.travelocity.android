package bg0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yg0.EnumC85379a;
import yg0.InterfaceC85380b;

/* compiled from: NoOpConsentProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0003¨\u0006\u0011"}, m122960d2 = {"Lbg0/b;", "Lbg0/a;", "<init>", "()V", "Lyg0/a;", "getConsent", "()Lyg0/a;", OTVendorUtils.CONSENT_TYPE, "", "b", "(Lyg0/a;)V", "Lyg0/b;", "callback", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lyg0/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: bg0.b */
/* loaded from: classes17.dex */
public final class C6505b implements InterfaceC6504a {
    @Override // bg0.InterfaceC6504a
    /* renamed from: a */
    public void mo28319a(@NotNull InterfaceC85380b callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // bg0.InterfaceC6504a
    /* renamed from: b */
    public void mo28320b(@NotNull EnumC85379a consent) {
        Intrinsics.checkNotNullParameter(consent, "consent");
    }

    @Override // bg0.InterfaceC6504a
    /* renamed from: c */
    public void mo28321c(@NotNull InterfaceC85380b callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // bg0.InterfaceC6504a
    @NotNull
    public EnumC85379a getConsent() {
        return EnumC85379a.GRANTED;
    }

    @Override // bg0.InterfaceC6504a
    /* renamed from: d */
    public void mo28322d() {
    }
}
