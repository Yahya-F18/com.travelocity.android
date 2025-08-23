package ky2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import k22.AbstractC38623b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59869c;
import vx2.C78532p0;

/* compiled from: ChatBubble.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0012B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lky2/h0;", "", "", "iconID", "status", "Lpc3/c;", "theme", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lpc3/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lpc3/c;", "()Lpc3/c;", "d", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ky2.h0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class DownloadStatusInfo {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String iconID;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String status;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC59869c theme;

    /* compiled from: ChatBubble.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lky2/h0$a;", "", "<init>", "()V", "Lk22/b;", "downloadStatus", "Lky2/h0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lk22/b;)Lky2/h0;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.h0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final DownloadStatusInfo m133637a(@NotNull AbstractC38623b downloadStatus) {
            Intrinsics.checkNotNullParameter(downloadStatus, "downloadStatus");
            if (downloadStatus instanceof AbstractC38623b.Completed) {
                return new DownloadStatusInfo("check_circle", C78532p0.f321752a.m246579d(), EnumC59869c.f237995f);
            }
            if (downloadStatus instanceof AbstractC38623b.c) {
                return new DownloadStatusInfo(null, C78532p0.f321752a.m246578c(), EnumC59869c.f237997h);
            }
            if (downloadStatus instanceof AbstractC38623b.d) {
                return new DownloadStatusInfo("error", C78532p0.f321752a.m246577b(), EnumC59869c.f237996g);
            }
            if (downloadStatus instanceof AbstractC38623b.e) {
                return new DownloadStatusInfo("error", C78532p0.f321752a.m246577b(), EnumC59869c.f237996g);
            }
            if (downloadStatus instanceof AbstractC38623b.f) {
                return new DownloadStatusInfo("download", null, EnumC59869c.f237993d);
            }
            if (downloadStatus instanceof AbstractC38623b.DownloadState) {
                return new DownloadStatusInfo(null, C78532p0.f321752a.m246578c(), EnumC59869c.f237997h);
            }
            throw new NoWhenBranchMatchedException();
        }

        public Companion() {
        }
    }

    public DownloadStatusInfo(String str, String str2, @NotNull EnumC59869c theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.iconID = str;
        this.status = str2;
        this.theme = theme;
    }

    /* renamed from: a, reason: from getter */
    public final String getIconID() {
        return this.iconID;
    }

    /* renamed from: b, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC59869c getTheme() {
        return this.theme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadStatusInfo)) {
            return false;
        }
        DownloadStatusInfo downloadStatusInfo = (DownloadStatusInfo) other;
        return Intrinsics.m123810e(this.iconID, downloadStatusInfo.iconID) && Intrinsics.m123810e(this.status, downloadStatusInfo.status) && this.theme == downloadStatusInfo.theme;
    }

    public int hashCode() {
        String str = this.iconID;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.status;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.theme.hashCode();
    }

    @NotNull
    public String toString() {
        return "DownloadStatusInfo(iconID=" + this.iconID + ", status=" + this.status + ", theme=" + this.theme + ")";
    }
}
