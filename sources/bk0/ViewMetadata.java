package bk0;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewMetadata.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0018\u0010\f¨\u0006\u001a"}, m122960d2 = {"Lbk0/d;", "", "Lbk0/b;", "viewInfo", "", "instanceId", "viewID", "Lbk0/a;", Constants.TRACKING_INFO, "<init>", "(Lbk0/b;Ljava/lang/String;Ljava/lang/String;Lbk0/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbk0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lbk0/b;", "b", "Ljava/lang/String;", "view-metadata_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bk0.d, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ViewMetadata {

    /* renamed from: d */
    public static final int f35027d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ViewInfo viewInfo;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String instanceId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String viewID;

    public ViewMetadata(@NotNull ViewInfo viewInfo, @NotNull String instanceId, @NotNull String viewID, C6670a c6670a) {
        Intrinsics.checkNotNullParameter(viewInfo, "viewInfo");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(viewID, "viewID");
        this.viewInfo = viewInfo;
        this.instanceId = instanceId;
        this.viewID = viewID;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getInstanceId() {
        return this.instanceId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getViewID() {
        return this.viewID;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ViewInfo getViewInfo() {
        return this.viewInfo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewMetadata)) {
            return false;
        }
        ViewMetadata viewMetadata = (ViewMetadata) other;
        return Intrinsics.m123810e(this.viewInfo, viewMetadata.viewInfo) && Intrinsics.m123810e(this.instanceId, viewMetadata.instanceId) && Intrinsics.m123810e(this.viewID, viewMetadata.viewID) && Intrinsics.m123810e(null, null);
    }

    public int hashCode() {
        return ((((this.viewInfo.hashCode() * 31) + this.instanceId.hashCode()) * 31) + this.viewID.hashCode()) * 31;
    }

    @NotNull
    public String toString() {
        return "ViewMetadata(viewInfo=" + this.viewInfo + ", instanceId=" + this.instanceId + ", viewID=" + this.viewID + ", trackingInfo=" + ((Object) null) + ")";
    }

    public /* synthetic */ ViewMetadata(ViewInfo viewInfo, String str, String str2, C6670a c6670a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewInfo, (i14 & 2) != 0 ? UUID.randomUUID().toString() : str, (i14 & 4) != 0 ? UUID.randomUUID().toString() : str2, (i14 & 8) != 0 ? null : c6670a);
    }
}
