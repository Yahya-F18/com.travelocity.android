package tm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.ey4;
import md0.u30;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileCommunicationPreferencesManageEmailAction.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Ltm/a4;", "Lma/m0;", "Lmd0/u30;", "type", "", "url", "Lmd0/ey4;", "commPrefsBrandExperienceType", "<init>", "(Lmd0/u30;Ljava/lang/String;Lmd0/ey4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/u30;", "b", "()Lmd0/u30;", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Lmd0/ey4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/ey4;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.a4, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileCommunicationPreferencesManageEmailAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final u30 type;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String url;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ey4 commPrefsBrandExperienceType;

    public UniversalProfileCommunicationPreferencesManageEmailAction(u30 u30Var, String str, ey4 ey4Var) {
        this.type = u30Var;
        this.url = str;
        this.commPrefsBrandExperienceType = ey4Var;
    }

    /* renamed from: a, reason: from getter */
    public final ey4 getCommPrefsBrandExperienceType() {
        return this.commPrefsBrandExperienceType;
    }

    /* renamed from: b, reason: from getter */
    public final u30 getType() {
        return this.type;
    }

    /* renamed from: c, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileCommunicationPreferencesManageEmailAction)) {
            return false;
        }
        UniversalProfileCommunicationPreferencesManageEmailAction universalProfileCommunicationPreferencesManageEmailAction = (UniversalProfileCommunicationPreferencesManageEmailAction) other;
        return this.type == universalProfileCommunicationPreferencesManageEmailAction.type && Intrinsics.m123810e(this.url, universalProfileCommunicationPreferencesManageEmailAction.url) && this.commPrefsBrandExperienceType == universalProfileCommunicationPreferencesManageEmailAction.commPrefsBrandExperienceType;
    }

    public int hashCode() {
        u30 u30Var = this.type;
        int iHashCode = (u30Var == null ? 0 : u30Var.hashCode()) * 31;
        String str = this.url;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ey4 ey4Var = this.commPrefsBrandExperienceType;
        return iHashCode2 + (ey4Var != null ? ey4Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UniversalProfileCommunicationPreferencesManageEmailAction(type=" + this.type + ", url=" + this.url + ", commPrefsBrandExperienceType=" + this.commPrefsBrandExperienceType + ")";
    }
}
