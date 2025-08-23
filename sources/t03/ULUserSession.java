package t03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o03.SessionAction;
import org.jetbrains.annotations.NotNull;

/* compiled from: ULUserSession.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lt03/w;", "", "", "Lo03/x8$b;", "sessionCookies", "Lt03/d;", "successType", "<init>", "(Ljava/util/List;Lt03/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lt03/d;", "()Lt03/d;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: t03.w, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class ULUserSession {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SessionAction.Session> sessionCookies;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EnumC71302d successType;

    public ULUserSession(@NotNull List<SessionAction.Session> sessionCookies, EnumC71302d enumC71302d) {
        Intrinsics.checkNotNullParameter(sessionCookies, "sessionCookies");
        this.sessionCookies = sessionCookies;
        this.successType = enumC71302d;
    }

    @NotNull
    /* renamed from: a */
    public final List<SessionAction.Session> m223036a() {
        return this.sessionCookies;
    }

    /* renamed from: b, reason: from getter */
    public final EnumC71302d getSuccessType() {
        return this.successType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ULUserSession)) {
            return false;
        }
        ULUserSession uLUserSession = (ULUserSession) other;
        return Intrinsics.m123810e(this.sessionCookies, uLUserSession.sessionCookies) && this.successType == uLUserSession.successType;
    }

    public int hashCode() {
        int iHashCode = this.sessionCookies.hashCode() * 31;
        EnumC71302d enumC71302d = this.successType;
        return iHashCode + (enumC71302d == null ? 0 : enumC71302d.hashCode());
    }

    @NotNull
    public String toString() {
        return "ULUserSession(sessionCookies=" + this.sessionCookies + ", successType=" + this.successType + ")";
    }

    public /* synthetic */ ULUserSession(List list, EnumC71302d enumC71302d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i14 & 2) != 0 ? null : enumC71302d);
    }
}
