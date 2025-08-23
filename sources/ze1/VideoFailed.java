package ze1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: VideoFailed.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0001)B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006*"}, m122960d2 = {"Lze1/e;", "Lcom/eg/clickstream/schema_v5/Event;", "Lze1/c;", "event", "Lze1/a;", "additionalContext", "", "Lze1/b;", "errorList", "<init>", "(Lze1/c;Lze1/a;[Lze1/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lze1/c;", "getEvent", "()Lze1/c;", "setEvent", "(Lze1/c;)V", "e", "Lze1/a;", "getAdditionalContext", "()Lze1/a;", "setAdditionalContext", "(Lze1/a;)V", PhoneLaunchActivity.TAG, "[Lze1/b;", "getErrorList", "()[Lze1/b;", "setErrorList", "([Lze1/b;)V", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ze1.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class VideoFailed implements Event {

    /* renamed from: h */
    public static final int f360792h = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("additional_context")
    public AdditionalContext additionalContext;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("error_list")
    public ErrorListItem[] errorList;

    public VideoFailed(@NotNull Event event, AdditionalContext additionalContext, ErrorListItem[] errorListItemArr) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.event = event;
        this.additionalContext = additionalContext;
        this.errorList = errorListItemArr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoFailed)) {
            return false;
        }
        VideoFailed videoFailed = (VideoFailed) other;
        return Intrinsics.m123810e(this.event, videoFailed.event) && Intrinsics.m123810e(this.additionalContext, videoFailed.additionalContext) && Intrinsics.m123810e(this.errorList, videoFailed.errorList);
    }

    public int hashCode() {
        int iHashCode = this.event.hashCode() * 31;
        AdditionalContext additionalContext = this.additionalContext;
        int iHashCode2 = (iHashCode + (additionalContext == null ? 0 : additionalContext.hashCode())) * 31;
        ErrorListItem[] errorListItemArr = this.errorList;
        return iHashCode2 + (errorListItemArr != null ? Arrays.hashCode(errorListItemArr) : 0);
    }

    @NotNull
    public String toString() {
        return "VideoFailed(event=" + this.event + ", additionalContext=" + this.additionalContext + ", errorList=" + Arrays.toString(this.errorList) + ")";
    }
}
