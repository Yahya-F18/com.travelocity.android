package n03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.Scopes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t03.EnumC71302d;
import t03.ULLoyaltyMembershipInfo;
import t03.ULProfile;

/* compiled from: NetworkingEvents.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\r\u0010\u0013\"\u0004\b\u0015\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ln03/d;", "Ln03/b;", "Lt03/d;", "successType", "", "loginScenarioType", "destinationUri", "Lt03/p;", Scopes.PROFILE, "Lt03/l;", "membershipInfo", "<init>", "(Lt03/d;Ljava/lang/String;Ljava/lang/String;Lt03/p;Lt03/l;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lt03/d;", "e", "()Lt03/d;", "b", "Ljava/lang/String;", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "setDestinationUri", "(Ljava/lang/String;)V", "d", "Lt03/p;", "()Lt03/p;", "Lt03/l;", "()Lt03/l;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: n03.d */
/* loaded from: classes3.dex */
public final class C53530d implements InterfaceC53528b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC71302d successType;

    /* renamed from: b, reason: from kotlin metadata */
    public final String loginScenarioType;

    /* renamed from: c, reason: from kotlin metadata */
    public String destinationUri;

    /* renamed from: d, reason: from kotlin metadata */
    public final ULProfile profile;

    /* renamed from: e, reason: from kotlin metadata */
    public final ULLoyaltyMembershipInfo membershipInfo;

    public C53530d(@NotNull EnumC71302d successType, String str, String str2, ULProfile uLProfile, ULLoyaltyMembershipInfo uLLoyaltyMembershipInfo) {
        Intrinsics.checkNotNullParameter(successType, "successType");
        this.successType = successType;
        this.loginScenarioType = str;
        this.destinationUri = str2;
        this.profile = uLProfile;
        this.membershipInfo = uLLoyaltyMembershipInfo;
    }

    /* renamed from: a, reason: from getter */
    public final String getDestinationUri() {
        return this.destinationUri;
    }

    /* renamed from: b, reason: from getter */
    public final String getLoginScenarioType() {
        return this.loginScenarioType;
    }

    /* renamed from: c, reason: from getter */
    public final ULLoyaltyMembershipInfo getMembershipInfo() {
        return this.membershipInfo;
    }

    /* renamed from: d, reason: from getter */
    public final ULProfile getProfile() {
        return this.profile;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EnumC71302d getSuccessType() {
        return this.successType;
    }

    public /* synthetic */ C53530d(EnumC71302d enumC71302d, String str, String str2, ULProfile uLProfile, ULLoyaltyMembershipInfo uLLoyaltyMembershipInfo, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC71302d, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : uLProfile, (i14 & 16) != 0 ? null : uLLoyaltyMembershipInfo);
    }
}
