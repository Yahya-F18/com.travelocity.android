package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AttachmentLocalizationFragment.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001f\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001d\u001a\u0004\b \u0010\u0013R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001d\u001a\u0004\b&\u0010\u0013R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b\u001e\u0010\u0013R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001d\u001a\u0004\b\"\u0010\u0013R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001d\u001a\u0004\b$\u0010\u0013R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u001d\u001a\u0004\b(\u0010\u0013R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001d\u001a\u0004\b)\u0010\u0013¨\u0006-"}, m122960d2 = {"Lre/p;", "Lma/m0;", "", "outboundAttachmentAccessibilityLabelTemplate", "downloadProcessing", "downloadSuccess", "downloadError", "uploadProcessing", "uploadSuccess", "uploadError", "uploadFileSizeError", "uploadChooseAction", "uploadFileCountError", "uploadFileCountErrorDismiss", "uploadOptionsFiles", "uploadOptionsPhotos", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "h", "l", "i", "m", "j", "k", "n", "o", "p", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.p, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class AttachmentLocalizationFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String outboundAttachmentAccessibilityLabelTemplate;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String downloadProcessing;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String downloadSuccess;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String downloadError;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uploadProcessing;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uploadSuccess;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uploadError;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uploadFileSizeError;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uploadChooseAction;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uploadFileCountError;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uploadFileCountErrorDismiss;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uploadOptionsFiles;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uploadOptionsPhotos;

    public AttachmentLocalizationFragment(@NotNull String outboundAttachmentAccessibilityLabelTemplate, @NotNull String downloadProcessing, @NotNull String downloadSuccess, @NotNull String downloadError, @NotNull String uploadProcessing, @NotNull String uploadSuccess, @NotNull String uploadError, @NotNull String uploadFileSizeError, @NotNull String uploadChooseAction, @NotNull String uploadFileCountError, @NotNull String uploadFileCountErrorDismiss, @NotNull String uploadOptionsFiles, @NotNull String uploadOptionsPhotos) {
        Intrinsics.checkNotNullParameter(outboundAttachmentAccessibilityLabelTemplate, "outboundAttachmentAccessibilityLabelTemplate");
        Intrinsics.checkNotNullParameter(downloadProcessing, "downloadProcessing");
        Intrinsics.checkNotNullParameter(downloadSuccess, "downloadSuccess");
        Intrinsics.checkNotNullParameter(downloadError, "downloadError");
        Intrinsics.checkNotNullParameter(uploadProcessing, "uploadProcessing");
        Intrinsics.checkNotNullParameter(uploadSuccess, "uploadSuccess");
        Intrinsics.checkNotNullParameter(uploadError, "uploadError");
        Intrinsics.checkNotNullParameter(uploadFileSizeError, "uploadFileSizeError");
        Intrinsics.checkNotNullParameter(uploadChooseAction, "uploadChooseAction");
        Intrinsics.checkNotNullParameter(uploadFileCountError, "uploadFileCountError");
        Intrinsics.checkNotNullParameter(uploadFileCountErrorDismiss, "uploadFileCountErrorDismiss");
        Intrinsics.checkNotNullParameter(uploadOptionsFiles, "uploadOptionsFiles");
        Intrinsics.checkNotNullParameter(uploadOptionsPhotos, "uploadOptionsPhotos");
        this.outboundAttachmentAccessibilityLabelTemplate = outboundAttachmentAccessibilityLabelTemplate;
        this.downloadProcessing = downloadProcessing;
        this.downloadSuccess = downloadSuccess;
        this.downloadError = downloadError;
        this.uploadProcessing = uploadProcessing;
        this.uploadSuccess = uploadSuccess;
        this.uploadError = uploadError;
        this.uploadFileSizeError = uploadFileSizeError;
        this.uploadChooseAction = uploadChooseAction;
        this.uploadFileCountError = uploadFileCountError;
        this.uploadFileCountErrorDismiss = uploadFileCountErrorDismiss;
        this.uploadOptionsFiles = uploadOptionsFiles;
        this.uploadOptionsPhotos = uploadOptionsPhotos;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDownloadError() {
        return this.downloadError;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDownloadProcessing() {
        return this.downloadProcessing;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getDownloadSuccess() {
        return this.downloadSuccess;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getOutboundAttachmentAccessibilityLabelTemplate() {
        return this.outboundAttachmentAccessibilityLabelTemplate;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getUploadChooseAction() {
        return this.uploadChooseAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttachmentLocalizationFragment)) {
            return false;
        }
        AttachmentLocalizationFragment attachmentLocalizationFragment = (AttachmentLocalizationFragment) other;
        return Intrinsics.m123810e(this.outboundAttachmentAccessibilityLabelTemplate, attachmentLocalizationFragment.outboundAttachmentAccessibilityLabelTemplate) && Intrinsics.m123810e(this.downloadProcessing, attachmentLocalizationFragment.downloadProcessing) && Intrinsics.m123810e(this.downloadSuccess, attachmentLocalizationFragment.downloadSuccess) && Intrinsics.m123810e(this.downloadError, attachmentLocalizationFragment.downloadError) && Intrinsics.m123810e(this.uploadProcessing, attachmentLocalizationFragment.uploadProcessing) && Intrinsics.m123810e(this.uploadSuccess, attachmentLocalizationFragment.uploadSuccess) && Intrinsics.m123810e(this.uploadError, attachmentLocalizationFragment.uploadError) && Intrinsics.m123810e(this.uploadFileSizeError, attachmentLocalizationFragment.uploadFileSizeError) && Intrinsics.m123810e(this.uploadChooseAction, attachmentLocalizationFragment.uploadChooseAction) && Intrinsics.m123810e(this.uploadFileCountError, attachmentLocalizationFragment.uploadFileCountError) && Intrinsics.m123810e(this.uploadFileCountErrorDismiss, attachmentLocalizationFragment.uploadFileCountErrorDismiss) && Intrinsics.m123810e(this.uploadOptionsFiles, attachmentLocalizationFragment.uploadOptionsFiles) && Intrinsics.m123810e(this.uploadOptionsPhotos, attachmentLocalizationFragment.uploadOptionsPhotos);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getUploadError() {
        return this.uploadError;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getUploadFileCountError() {
        return this.uploadFileCountError;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getUploadFileCountErrorDismiss() {
        return this.uploadFileCountErrorDismiss;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.outboundAttachmentAccessibilityLabelTemplate.hashCode() * 31) + this.downloadProcessing.hashCode()) * 31) + this.downloadSuccess.hashCode()) * 31) + this.downloadError.hashCode()) * 31) + this.uploadProcessing.hashCode()) * 31) + this.uploadSuccess.hashCode()) * 31) + this.uploadError.hashCode()) * 31) + this.uploadFileSizeError.hashCode()) * 31) + this.uploadChooseAction.hashCode()) * 31) + this.uploadFileCountError.hashCode()) * 31) + this.uploadFileCountErrorDismiss.hashCode()) * 31) + this.uploadOptionsFiles.hashCode()) * 31) + this.uploadOptionsPhotos.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getUploadFileSizeError() {
        return this.uploadFileSizeError;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getUploadOptionsFiles() {
        return this.uploadOptionsFiles;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getUploadOptionsPhotos() {
        return this.uploadOptionsPhotos;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getUploadProcessing() {
        return this.uploadProcessing;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final String getUploadSuccess() {
        return this.uploadSuccess;
    }

    @NotNull
    public String toString() {
        return "AttachmentLocalizationFragment(outboundAttachmentAccessibilityLabelTemplate=" + this.outboundAttachmentAccessibilityLabelTemplate + ", downloadProcessing=" + this.downloadProcessing + ", downloadSuccess=" + this.downloadSuccess + ", downloadError=" + this.downloadError + ", uploadProcessing=" + this.uploadProcessing + ", uploadSuccess=" + this.uploadSuccess + ", uploadError=" + this.uploadError + ", uploadFileSizeError=" + this.uploadFileSizeError + ", uploadChooseAction=" + this.uploadChooseAction + ", uploadFileCountError=" + this.uploadFileCountError + ", uploadFileCountErrorDismiss=" + this.uploadFileCountErrorDismiss + ", uploadOptionsFiles=" + this.uploadOptionsFiles + ", uploadOptionsPhotos=" + this.uploadOptionsPhotos + ")";
    }
}
