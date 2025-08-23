package k22;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import k22.AbstractC38623b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DownloadStatusObserver.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lk22/c;", "", "", "id", "Law3/e0;", "Lk22/b;", "downloadStatusFlow", "<init>", "(Ljava/lang/String;Law3/e0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getId", "b", "Law3/e0;", "()Law3/e0;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k22.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DownloadStatusObserver {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC5597e0<AbstractC38623b> downloadStatusFlow;

    /* JADX WARN: Multi-variable type inference failed */
    public DownloadStatusObserver() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC5597e0<AbstractC38623b> m115496a() {
        return this.downloadStatusFlow;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadStatusObserver)) {
            return false;
        }
        DownloadStatusObserver downloadStatusObserver = (DownloadStatusObserver) other;
        return Intrinsics.m123810e(this.id, downloadStatusObserver.id) && Intrinsics.m123810e(this.downloadStatusFlow, downloadStatusObserver.downloadStatusFlow);
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.downloadStatusFlow.hashCode();
    }

    @NotNull
    public String toString() {
        return "DownloadStatusObserver(id=" + this.id + ", downloadStatusFlow=" + this.downloadStatusFlow + ")";
    }

    public DownloadStatusObserver(@NotNull String id4, @NotNull InterfaceC5597e0<AbstractC38623b> downloadStatusFlow) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(downloadStatusFlow, "downloadStatusFlow");
        this.id = id4;
        this.downloadStatusFlow = downloadStatusFlow;
    }

    public /* synthetic */ DownloadStatusObserver(String str, InterfaceC5597e0 interfaceC5597e0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "-1" : str, (i14 & 2) != 0 ? C5629u0.m25784a(AbstractC38623b.f.f149384a) : interfaceC5597e0);
    }
}
