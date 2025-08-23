package i13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneTapCredentials.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Li13/e;", "", "", "idToken", "username", "password", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Li13/d;", "d", "Li13/d;", "getAuthType", "()Li13/d;", "authType", "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: i13.e, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class OneTapCredentials {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String idToken;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String username;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String password;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC33500d authType;

    public OneTapCredentials() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public String getIdToken() {
        return this.idToken;
    }

    /* renamed from: b, reason: from getter */
    public String getPassword() {
        return this.password;
    }

    /* renamed from: c, reason: from getter */
    public String getUsername() {
        return this.username;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneTapCredentials)) {
            return false;
        }
        OneTapCredentials oneTapCredentials = (OneTapCredentials) other;
        return Intrinsics.m123810e(this.idToken, oneTapCredentials.idToken) && Intrinsics.m123810e(this.username, oneTapCredentials.username) && Intrinsics.m123810e(this.password, oneTapCredentials.password);
    }

    public int hashCode() {
        String str = this.idToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.username;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.password;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OneTapCredentials(idToken=" + this.idToken + ", username=" + this.username + ", password=" + this.password + ")";
    }

    public OneTapCredentials(String str, String str2, String str3) {
        this.idToken = str;
        this.username = str2;
        this.password = str3;
        this.authType = getIdToken() != null ? C33499c.f126538a : C33509m.f126561a;
    }

    public /* synthetic */ OneTapCredentials(String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3);
    }
}
