package cd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyListingData.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lcd2/h3;", "", "", "actionId", TextNodeElement.JSON_PROPERTY_TEXT, "trailingIconId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getTrailingIconId", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.h3, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class StandardActionData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String actionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String trailingIconId;

    public StandardActionData(@NotNull String actionId, @NotNull String text, @NotNull String trailingIconId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(trailingIconId, "trailingIconId");
        this.actionId = actionId;
        this.text = text;
        this.trailingIconId = trailingIconId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getActionId() {
        return this.actionId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandardActionData)) {
            return false;
        }
        StandardActionData standardActionData = (StandardActionData) other;
        return Intrinsics.m123810e(this.actionId, standardActionData.actionId) && Intrinsics.m123810e(this.text, standardActionData.text) && Intrinsics.m123810e(this.trailingIconId, standardActionData.trailingIconId);
    }

    public int hashCode() {
        return (((this.actionId.hashCode() * 31) + this.text.hashCode()) * 31) + this.trailingIconId.hashCode();
    }

    @NotNull
    public String toString() {
        return "StandardActionData(actionId=" + this.actionId + ", text=" + this.text + ", trailingIconId=" + this.trailingIconId + ")";
    }
}
