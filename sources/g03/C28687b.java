package g03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.Scopes;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import t03.EnumC71302d;
import t03.ULLoyaltyMembershipInfo;
import t03.ULProfile;

/* compiled from: AuthenticationMonitorEvents.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u0012\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u0005\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R$\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\"\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\r\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Lg03/b;", "Lg03/a;", "<init>", "()V", "Lt03/d;", "b", "Lt03/d;", "e", "()Lt03/d;", "j", "(Lt03/d;)V", "successType", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", "g", "(Ljava/lang/String;)V", "loginScenarioType", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "destinationUri", "Lt03/p;", "Lt03/p;", "()Lt03/p;", "i", "(Lt03/p;)V", Scopes.PROFILE, "Lt03/l;", "Lt03/l;", "()Lt03/l;", "h", "(Lt03/l;)V", "membershipInfo", "universal-login_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: g03.b */
/* loaded from: classes2.dex */
public final class C28687b implements InterfaceC28686a {

    /* renamed from: c, reason: from kotlin metadata */
    public static String loginScenarioType;

    /* renamed from: d, reason: from kotlin metadata */
    public static String destinationUri;

    /* renamed from: e, reason: from kotlin metadata */
    public static ULProfile profile;

    /* renamed from: f, reason: from kotlin metadata */
    public static ULLoyaltyMembershipInfo membershipInfo;

    /* renamed from: a */
    @NotNull
    public static final C28687b f106446a = new C28687b();

    /* renamed from: b, reason: from kotlin metadata */
    public static EnumC71302d successType = EnumC71302d.f285690e;

    /* renamed from: g */
    public static final int f106452g = 8;

    /* renamed from: a */
    public final String m85436a() {
        return destinationUri;
    }

    /* renamed from: b */
    public final String m85437b() {
        return loginScenarioType;
    }

    /* renamed from: c */
    public final ULLoyaltyMembershipInfo m85438c() {
        return membershipInfo;
    }

    /* renamed from: d */
    public final ULProfile m85439d() {
        return profile;
    }

    /* renamed from: e */
    public final EnumC71302d m85440e() {
        return successType;
    }

    /* renamed from: f */
    public final void m85441f(String str) {
        destinationUri = str;
    }

    /* renamed from: g */
    public final void m85442g(String str) {
        loginScenarioType = str;
    }

    /* renamed from: h */
    public final void m85443h(ULLoyaltyMembershipInfo c71310l) {
        membershipInfo = c71310l;
    }

    /* renamed from: i */
    public final void m85444i(ULProfile uLProfile) {
        profile = uLProfile;
    }

    /* renamed from: j */
    public final void m85445j(EnumC71302d enumC71302d) {
        successType = enumC71302d;
    }
}
