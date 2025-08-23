package kotlin;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesCreateCustomLinkRequestInput;
import md0.AffiliatesCreateLinkRequestInput;
import md0.AffiliatesDeviceContextInput;
import md0.ClientInfoInput;
import md0.ContextInput;
import md0.DebugContextInput;
import md0.EnumC49272mm;
import md0.EnumC49396n7;
import md0.ExposureInput;
import org.jetbrains.annotations.NotNull;
import tz2.C74577i;
import tz2.ContextInputConfiguration;

/* compiled from: AffiliatesObservableObjects.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00138\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\r8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u001a\u0010\u0011R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u00138\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016R\u0018\u0010 \u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010'R$\u0010,\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b*\u0010+R$\u0010/\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\t\"\u0004\b-\u0010.R$\u00102\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010\f\"\u0004\b0\u00101R$\u00107\u001a\u00020&2\u0006\u0010)\u001a\u00020&8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00068"}, m122960d2 = {"Ljj1/f4;", "", "<init>", "()V", "Lmd0/s7;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/s7;", "Lmd0/v9;", "b", "()Lmd0/v9;", "Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/u40;", "Law3/e0;", "Ljj1/h4;", "Law3/e0;", "g", "()Law3/e0;", "affiliatesStateCheckResulData", "Law3/s0;", "Law3/s0;", PhoneLaunchActivity.TAG, "()Law3/s0;", "affiliatesStateCheckResponseData", "", "d", "i", "updateAffiliateTokenOnSuccessfulAccountLink", "e", "j", "updatedAffiliateToken", "Lmd0/s7;", "_affiliatesClientContextInput", "Lmd0/v9;", "_affiliatesCreateLinkRequestInput", "h", "Lmd0/u40;", "_contextInput", "Lmd0/m9;", "Lmd0/m9;", "_affiliatesCreateVanityLinkRequestInput", "value", "k", "(Lmd0/s7;)V", "affiliatesClientContextInput", "setAffiliatesCreateLinkRequestInput", "(Lmd0/v9;)V", "affiliatesCreateLinkRequestInput", "m", "(Lmd0/u40;)V", "contextInput", "getAffiliatesCreateVanityLinkRequestInput", "()Lmd0/m9;", "l", "(Lmd0/m9;)V", "affiliatesCreateVanityLinkRequestInput", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jj1.f4 */
/* loaded from: classes18.dex */
public final class C36771f4 {

    /* renamed from: a */
    @NotNull
    public static final C36771f4 f141304a = new C36771f4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC5597e0<AffiliatesStateCheckResulDataResponse> affiliatesStateCheckResulData;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC5625s0<AffiliatesStateCheckResulDataResponse> affiliatesStateCheckResponseData;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC5597e0<String> updateAffiliateTokenOnSuccessfulAccountLink;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC5625s0<String> updatedAffiliateToken;

    /* renamed from: f, reason: from kotlin metadata */
    public static AffiliatesClientContextInput _affiliatesClientContextInput;

    /* renamed from: g, reason: from kotlin metadata */
    public static AffiliatesCreateLinkRequestInput _affiliatesCreateLinkRequestInput;

    /* renamed from: h, reason: from kotlin metadata */
    public static ContextInput _contextInput;

    /* renamed from: i, reason: from kotlin metadata */
    public static AffiliatesCreateCustomLinkRequestInput _affiliatesCreateVanityLinkRequestInput;

    /* renamed from: j */
    public static final int f141313j;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        InterfaceC5597e0<AffiliatesStateCheckResulDataResponse> interfaceC5597e0M25784a = C5629u0.m25784a(new AffiliatesStateCheckResulDataResponse(null, 1, 0 == true ? 1 : 0));
        affiliatesStateCheckResulData = interfaceC5597e0M25784a;
        affiliatesStateCheckResponseData = interfaceC5597e0M25784a;
        InterfaceC5597e0<String> interfaceC5597e0M25784a2 = C5629u0.m25784a("");
        updateAffiliateTokenOnSuccessfulAccountLink = interfaceC5597e0M25784a2;
        updatedAffiliateToken = interfaceC5597e0M25784a2;
        f141313j = 8;
    }

    /* renamed from: a */
    public final AffiliatesClientContextInput m110170a() {
        return new C36823j8(new AffiliatesClientContextInputConfig(null, null, null, null, null, 31, null)).m110312a();
    }

    /* renamed from: b */
    public final AffiliatesCreateLinkRequestInput m110171b() {
        return new C36846l8(new AffiliatesCreateLinkRequestInputConfig(null, null, 3, null)).m110333a();
    }

    /* renamed from: c */
    public final ContextInput m110172c() {
        return new C74577i(new ContextInputConfiguration("", "", "018d4b37-815b-4530-8181-9defb5d691d4", 1, EnumC49272mm.f195809g, 0, "", null, null, "en_us", "USD", new DebugContextInput(C41062e.m123518e(new ExposureInput(1, "999999992")), null, 2, null), null, 4480, null)).contextInput();
    }

    @NotNull
    /* renamed from: d */
    public final AffiliatesClientContextInput m110173d() {
        AffiliatesClientContextInput affiliatesClientContextInput = _affiliatesClientContextInput;
        if (affiliatesClientContextInput != null) {
            return affiliatesClientContextInput;
        }
        AffiliatesClientContextInput affiliatesClientContextInputM110170a = m110170a();
        _affiliatesClientContextInput = affiliatesClientContextInputM110170a;
        return affiliatesClientContextInputM110170a;
    }

    @NotNull
    /* renamed from: e */
    public final AffiliatesCreateLinkRequestInput m110174e() {
        AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput = _affiliatesCreateLinkRequestInput;
        if (affiliatesCreateLinkRequestInput != null) {
            return affiliatesCreateLinkRequestInput;
        }
        AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInputM110171b = m110171b();
        _affiliatesCreateLinkRequestInput = affiliatesCreateLinkRequestInputM110171b;
        return affiliatesCreateLinkRequestInputM110171b;
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC5625s0<AffiliatesStateCheckResulDataResponse> m110175f() {
        return affiliatesStateCheckResponseData;
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC5597e0<AffiliatesStateCheckResulDataResponse> m110176g() {
        return affiliatesStateCheckResulData;
    }

    @NotNull
    /* renamed from: h */
    public final ContextInput m110177h() {
        ContextInput contextInput = _contextInput;
        if (contextInput != null) {
            return contextInput;
        }
        ContextInput contextInputM110172c = m110172c();
        _contextInput = contextInputM110172c;
        return contextInputM110172c;
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC5597e0<String> m110178i() {
        return updateAffiliateTokenOnSuccessfulAccountLink;
    }

    @NotNull
    /* renamed from: j */
    public final InterfaceC5625s0<String> m110179j() {
        return updatedAffiliateToken;
    }

    /* renamed from: k */
    public final void m110180k(@NotNull AffiliatesClientContextInput value) {
        AbstractC46506w0<String> abstractC46506w0M146517a;
        AbstractC46506w0<ClientInfoInput> abstractC46506w0M158959c;
        ClientInfoInput clientInfoInputM146515a;
        Intrinsics.checkNotNullParameter(value, "value");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present presentM146518b = companion.m146518b(EnumC49396n7.f196220g);
        ContextInput contextInput = _contextInput;
        if (contextInput == null || (abstractC46506w0M158959c = contextInput.m158959c()) == null || (clientInfoInputM146515a = abstractC46506w0M158959c.m146515a()) == null || (abstractC46506w0M146517a = clientInfoInputM146515a.m163145b()) == null) {
            abstractC46506w0M146517a = companion.m146517a();
        }
        _affiliatesClientContextInput = AffiliatesClientContextInput.m157154b(value, companion.m146518b(new AffiliatesDeviceContextInput(abstractC46506w0M146517a, presentM146518b)), null, null, null, null, 30, null);
    }

    /* renamed from: l */
    public final void m110181l(@NotNull AffiliatesCreateCustomLinkRequestInput value) {
        Intrinsics.checkNotNullParameter(value, "value");
        _affiliatesCreateVanityLinkRequestInput = value;
    }

    /* renamed from: m */
    public final void m110182m(@NotNull ContextInput value) {
        Intrinsics.checkNotNullParameter(value, "value");
        _contextInput = value;
    }
}
