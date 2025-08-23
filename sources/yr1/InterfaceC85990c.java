package yr1;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import ps1.AttachmentUploadRequest;
import ps1.AttachmentUploadResponse;

/* compiled from: UploadAttachmentService.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lyr1/c;", "", "Lps1/d;", "attachment", "Lps1/e;", "uploadAttachment", "(Lps1/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yr1.c */
/* loaded from: classes18.dex */
public interface InterfaceC85990c {
    Object uploadAttachment(@NotNull AttachmentUploadRequest attachmentUploadRequest, @NotNull Continuation<? super AttachmentUploadResponse> continuation);
}
