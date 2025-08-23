package t82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SocialData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\n\u0010 ¨\u0006!"}, m122960d2 = {"Lt82/j;", "", "Lt82/k;", "type", "", "error", "", "", "data", "", "isCancelled", "<init>", "(Lt82/k;Ljava/lang/Throwable;Ljava/util/Map;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lt82/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lt82/k;", "b", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "Ljava/util/Map;", "()Ljava/util/Map;", "d", "Z", "()Z", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t82.j, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SocialError {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC71894k type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Throwable error;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Map<String, String> data;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isCancelled;

    public SocialError(@NotNull EnumC71894k type, Throwable th4, Map<String, String> map, boolean z14) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.error = th4;
        this.data = map;
        this.isCancelled = z14;
    }

    /* renamed from: a */
    public final Map<String, String> m224403a() {
        return this.data;
    }

    /* renamed from: b, reason: from getter */
    public final Throwable getError() {
        return this.error;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC71894k getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialError)) {
            return false;
        }
        SocialError socialError = (SocialError) other;
        return this.type == socialError.type && Intrinsics.m123810e(this.error, socialError.error) && Intrinsics.m123810e(this.data, socialError.data) && this.isCancelled == socialError.isCancelled;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        Throwable th4 = this.error;
        int iHashCode2 = (iHashCode + (th4 == null ? 0 : th4.hashCode())) * 31;
        Map<String, String> map = this.data;
        return ((iHashCode2 + (map != null ? map.hashCode() : 0)) * 31) + Boolean.hashCode(this.isCancelled);
    }

    @NotNull
    public String toString() {
        return "SocialError(type=" + this.type + ", error=" + this.error + ", data=" + this.data + ", isCancelled=" + this.isCancelled + ")";
    }

    public /* synthetic */ SocialError(EnumC71894k enumC71894k, Throwable th4, Map map, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC71894k, (i14 & 2) != 0 ? null : th4, (i14 & 4) != 0 ? null : map, (i14 & 8) != 0 ? false : z14);
    }
}
