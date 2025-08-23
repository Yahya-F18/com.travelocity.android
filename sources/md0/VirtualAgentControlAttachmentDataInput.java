package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VirtualAgentControlAttachmentDataInput.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lmd0/w05;", "", "", "mediaType", C20312i.a.f69502e, "name", "size", "uniqueAttachmentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.w05, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class VirtualAgentControlAttachmentDataInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mediaType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mediaUrl;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String size;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uniqueAttachmentId;

    public VirtualAgentControlAttachmentDataInput(@NotNull String mediaType, @NotNull String mediaUrl, @NotNull String name, @NotNull String size, @NotNull String uniqueAttachmentId) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(mediaUrl, "mediaUrl");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(uniqueAttachmentId, "uniqueAttachmentId");
        this.mediaType = mediaType;
        this.mediaUrl = mediaUrl;
        this.name = name;
        this.size = size;
        this.uniqueAttachmentId = uniqueAttachmentId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getMediaType() {
        return this.mediaType;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getSize() {
        return this.size;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getUniqueAttachmentId() {
        return this.uniqueAttachmentId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualAgentControlAttachmentDataInput)) {
            return false;
        }
        VirtualAgentControlAttachmentDataInput virtualAgentControlAttachmentDataInput = (VirtualAgentControlAttachmentDataInput) other;
        return Intrinsics.m123810e(this.mediaType, virtualAgentControlAttachmentDataInput.mediaType) && Intrinsics.m123810e(this.mediaUrl, virtualAgentControlAttachmentDataInput.mediaUrl) && Intrinsics.m123810e(this.name, virtualAgentControlAttachmentDataInput.name) && Intrinsics.m123810e(this.size, virtualAgentControlAttachmentDataInput.size) && Intrinsics.m123810e(this.uniqueAttachmentId, virtualAgentControlAttachmentDataInput.uniqueAttachmentId);
    }

    public int hashCode() {
        return (((((((this.mediaType.hashCode() * 31) + this.mediaUrl.hashCode()) * 31) + this.name.hashCode()) * 31) + this.size.hashCode()) * 31) + this.uniqueAttachmentId.hashCode();
    }

    @NotNull
    public String toString() {
        return "VirtualAgentControlAttachmentDataInput(mediaType=" + this.mediaType + ", mediaUrl=" + this.mediaUrl + ", name=" + this.name + ", size=" + this.size + ", uniqueAttachmentId=" + this.uniqueAttachmentId + ")";
    }
}
