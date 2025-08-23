package bs3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InstallReferrerResult.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010\u0017R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u0018\u0010\u001b\"\u0004\b \u0010\u001dR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lbs3/a;", "", "", "appStore", "", "latestInstallTimestamp", "latestRawReferrer", "latestClickTimestamp", "", "isClickThrough", "<init>", "(Ljava/lang/String;JLjava/lang/String;JZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "setAppStore", "(Ljava/lang/String;)V", "b", "J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()J", "setLatestInstallTimestamp", "(J)V", "d", "setLatestRawReferrer", "setLatestClickTimestamp", "e", "Z", "()Z", "setClickThrough", "(Z)V", "Branch-SDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: bs3.a, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class InstallReferrerResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public String appStore;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public long latestInstallTimestamp;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public String latestRawReferrer;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public long latestClickTimestamp;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public boolean isClickThrough;

    public InstallReferrerResult(String str, long j14, String str2, long j15, boolean z14) {
        this.appStore = str;
        this.latestInstallTimestamp = j14;
        this.latestRawReferrer = str2;
        this.latestClickTimestamp = j15;
        this.isClickThrough = z14;
    }

    /* renamed from: a, reason: from getter */
    public final String getAppStore() {
        return this.appStore;
    }

    /* renamed from: b, reason: from getter */
    public final long getLatestClickTimestamp() {
        return this.latestClickTimestamp;
    }

    /* renamed from: c, reason: from getter */
    public final long getLatestInstallTimestamp() {
        return this.latestInstallTimestamp;
    }

    /* renamed from: d, reason: from getter */
    public final String getLatestRawReferrer() {
        return this.latestRawReferrer;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsClickThrough() {
        return this.isClickThrough;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstallReferrerResult)) {
            return false;
        }
        InstallReferrerResult installReferrerResult = (InstallReferrerResult) other;
        return Intrinsics.m123810e(this.appStore, installReferrerResult.appStore) && this.latestInstallTimestamp == installReferrerResult.latestInstallTimestamp && Intrinsics.m123810e(this.latestRawReferrer, installReferrerResult.latestRawReferrer) && this.latestClickTimestamp == installReferrerResult.latestClickTimestamp && this.isClickThrough == installReferrerResult.isClickThrough;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        String str = this.appStore;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.latestInstallTimestamp)) * 31;
        String str2 = this.latestRawReferrer;
        int iHashCode2 = (((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Long.hashCode(this.latestClickTimestamp)) * 31;
        boolean z14 = this.isClickThrough;
        int i14 = z14;
        if (z14 != 0) {
            i14 = 1;
        }
        return iHashCode2 + i14;
    }

    @NotNull
    public String toString() {
        return "InstallReferrerResult(appStore=" + this.appStore + ", latestInstallTimestamp=" + this.latestInstallTimestamp + ", latestRawReferrer=" + this.latestRawReferrer + ", latestClickTimestamp=" + this.latestClickTimestamp + ", isClickThrough=" + this.isClickThrough + ')';
    }

    public /* synthetic */ InstallReferrerResult(String str, long j14, String str2, long j15, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j14, str2, j15, (i14 & 16) != 0 ? true : z14);
    }
}
