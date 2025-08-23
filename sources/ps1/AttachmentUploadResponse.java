package ps1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: AttachmentUploadResponse.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJb\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010$\u001a\u0004\b&\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010)\u001a\u0004\b'\u0010*R\u001a\u0010\n\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b#\u0010\u0015R\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0097\u0004¢\u0006\f\n\u0004\b&\u0010,\u001a\u0004\b%\u0010-R\u001a\u0010\r\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010,\u001a\u0004\b/\u0010-R$\u0010\u0010\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00048\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0012\u0010$\u001a\u0004\b.\u0010\u0015R\u0014\u00102\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010$¨\u00063"}, m122960d2 = {"Lps1/e;", "Lps1/a;", "Ljava/util/UUID;", "attachmentId", "", "attachmentUrl", "downloadUrl", "thumbnailUrl", "Lps1/c;", "status", "fileName", "", "fileSize", "dateUpdated", "<init>", "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lps1/c;Ljava/lang/String;JJ)V", "mediaType", "", "i", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "e", "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lps1/c;Ljava/lang/String;JJ)Lps1/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/UUID;", "()Ljava/util/UUID;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "d", "getThumbnailUrl", "Lps1/c;", "()Lps1/c;", PhoneLaunchActivity.TAG, "J", "()J", "h", "getDateUpdated$communication_center_productionRelease", "value", "j", "urlStrings", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ps1.e, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AttachmentUploadResponse extends AbstractC60917a {

    /* renamed from: a, reason: from kotlin metadata */
    @InterfaceC55851c("attachmentUuid")
    @NotNull
    public final UUID attachmentId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String attachmentUrl;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String downloadUrl;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String thumbnailUrl;

    /* renamed from: e, reason: from kotlin metadata */
    public final EnumC60919c status;

    /* renamed from: f, reason: from kotlin metadata */
    @InterfaceC55851c("name")
    @NotNull
    public final String fileName;

    /* renamed from: g, reason: from kotlin metadata */
    @InterfaceC55851c("sizeInBytes")
    public final long fileSize;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final long dateUpdated;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public transient String mediaType;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String urlStrings;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AttachmentUploadResponse(@NotNull UUID attachmentId, @NotNull String attachmentUrl, @NotNull String downloadUrl, @NotNull String thumbnailUrl, EnumC60919c enumC60919c, @NotNull String fileName, long j14, long j15) {
        super(null);
        Intrinsics.checkNotNullParameter(attachmentId, "attachmentId");
        Intrinsics.checkNotNullParameter(attachmentUrl, "attachmentUrl");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.attachmentId = attachmentId;
        this.attachmentUrl = attachmentUrl;
        this.downloadUrl = downloadUrl;
        this.thumbnailUrl = thumbnailUrl;
        this.status = enumC60919c;
        this.fileName = fileName;
        this.fileSize = j14;
        this.dateUpdated = j15;
        this.mediaType = "";
        this.urlStrings = "attachmentUrl='" + attachmentUrl + "', downloadUrl='" + downloadUrl + "', thumbnailUrl='" + thumbnailUrl + "'";
    }

    /* renamed from: f */
    public static /* synthetic */ AttachmentUploadResponse m190307f(AttachmentUploadResponse attachmentUploadResponse, UUID uuid, String str, String str2, String str3, EnumC60919c enumC60919c, String str4, long j14, long j15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            uuid = attachmentUploadResponse.attachmentId;
        }
        if ((i14 & 2) != 0) {
            str = attachmentUploadResponse.attachmentUrl;
        }
        if ((i14 & 4) != 0) {
            str2 = attachmentUploadResponse.downloadUrl;
        }
        if ((i14 & 8) != 0) {
            str3 = attachmentUploadResponse.thumbnailUrl;
        }
        if ((i14 & 16) != 0) {
            enumC60919c = attachmentUploadResponse.status;
        }
        if ((i14 & 32) != 0) {
            str4 = attachmentUploadResponse.fileName;
        }
        if ((i14 & 64) != 0) {
            j14 = attachmentUploadResponse.fileSize;
        }
        if ((i14 & 128) != 0) {
            j15 = attachmentUploadResponse.dateUpdated;
        }
        long j16 = j15;
        long j17 = j14;
        EnumC60919c enumC60919c2 = enumC60919c;
        String str5 = str4;
        return attachmentUploadResponse.m190308e(uuid, str, str2, str3, enumC60919c2, str5, j17, j16);
    }

    @Override // ps1.AbstractC60917a
    @NotNull
    /* renamed from: a, reason: from getter */
    public UUID getAttachmentId() {
        return this.attachmentId;
    }

    @Override // ps1.AbstractC60917a
    @NotNull
    /* renamed from: b, reason: from getter */
    public String getFileName() {
        return this.fileName;
    }

    @Override // ps1.AbstractC60917a
    /* renamed from: c, reason: from getter */
    public long getFileSize() {
        return this.fileSize;
    }

    @Override // ps1.AbstractC60917a
    /* renamed from: d, reason: from getter */
    public EnumC60919c getStatus() {
        return this.status;
    }

    @NotNull
    /* renamed from: e */
    public final AttachmentUploadResponse m190308e(@NotNull UUID attachmentId, @NotNull String attachmentUrl, @NotNull String downloadUrl, @NotNull String thumbnailUrl, EnumC60919c status, @NotNull String fileName, long fileSize, long dateUpdated) {
        Intrinsics.checkNotNullParameter(attachmentId, "attachmentId");
        Intrinsics.checkNotNullParameter(attachmentUrl, "attachmentUrl");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new AttachmentUploadResponse(attachmentId, attachmentUrl, downloadUrl, thumbnailUrl, status, fileName, fileSize, dateUpdated);
    }

    @Override // ps1.AbstractC60917a
    public boolean equals(Object other) {
        return super.equals(other);
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getMediaType() {
        return this.mediaType;
    }

    @Override // ps1.AbstractC60917a
    public int hashCode() {
        return super.hashCode();
    }

    /* renamed from: i */
    public final void m190311i(@NotNull String mediaType) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        this.mediaType = mediaType;
    }

    @Override // ps1.AbstractC60917a
    @NotNull
    public String toString() {
        return "AttachmentUploadResponse(" + super.toString() + ", " + this.urlStrings + ", dateUpdated=" + this.dateUpdated + ")";
    }
}
