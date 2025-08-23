package bg0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import yg0.EnumC85379a;
import yg0.InterfaceC85380b;

/* compiled from: ConsentProvider.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\ba\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0006H&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lbg0/a;", "", "Lyg0/a;", "getConsent", "()Lyg0/a;", OTVendorUtils.CONSENT_TYPE, "", "b", "(Lyg0/a;)V", "Lyg0/b;", "callback", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lyg0/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "()V", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: bg0.a */
/* loaded from: classes17.dex */
public interface InterfaceC6504a {
    /* renamed from: a */
    void mo28319a(@NotNull InterfaceC85380b callback);

    /* renamed from: b */
    void mo28320b(@NotNull EnumC85379a consent);

    /* renamed from: c */
    void mo28321c(@NotNull InterfaceC85380b callback);

    /* renamed from: d */
    void mo28322d();

    @NotNull
    EnumC85379a getConsent();
}
