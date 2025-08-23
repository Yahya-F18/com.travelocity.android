package yh1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXGalleryDataModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lyh1/i;", "", "Lyh1/j;", "dialog", "Lyh1/a;", "trigger", "<init>", "(Lyh1/j;Lyh1/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyh1/j;", "()Lyh1/j;", "b", "Lyh1/a;", "()Lyh1/a;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yh1.i, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ThumbnailDialog {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ThumbnailMediaGallery dialog;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ButtonDialogTrigger trigger;

    public ThumbnailDialog(@NotNull ThumbnailMediaGallery dialog, @NotNull ButtonDialogTrigger trigger) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.dialog = dialog;
        this.trigger = trigger;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ThumbnailMediaGallery getDialog() {
        return this.dialog;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ButtonDialogTrigger getTrigger() {
        return this.trigger;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThumbnailDialog)) {
            return false;
        }
        ThumbnailDialog thumbnailDialog = (ThumbnailDialog) other;
        return Intrinsics.m123810e(this.dialog, thumbnailDialog.dialog) && Intrinsics.m123810e(this.trigger, thumbnailDialog.trigger);
    }

    public int hashCode() {
        return (this.dialog.hashCode() * 31) + this.trigger.hashCode();
    }

    @NotNull
    public String toString() {
        return "ThumbnailDialog(dialog=" + this.dialog + ", trigger=" + this.trigger + ")";
    }
}
