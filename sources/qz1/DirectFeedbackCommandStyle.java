package qz1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.tg0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DirectFeedbackCommands.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lqz1/a;", "", "Lmd0/tg0;", ListElement.JSON_PROPERTY_ORIENTATION, "<init>", "(Lmd0/tg0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/tg0;", "()Lmd0/tg0;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qz1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DirectFeedbackCommandStyle {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final tg0 orientation;

    public DirectFeedbackCommandStyle(@NotNull tg0 orientation) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        this.orientation = orientation;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final tg0 getOrientation() {
        return this.orientation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DirectFeedbackCommandStyle) && this.orientation == ((DirectFeedbackCommandStyle) other).orientation;
    }

    public int hashCode() {
        return this.orientation.hashCode();
    }

    @NotNull
    public String toString() {
        return "DirectFeedbackCommandStyle(orientation=" + this.orientation + ")";
    }
}
