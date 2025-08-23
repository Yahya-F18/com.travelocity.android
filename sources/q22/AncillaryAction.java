package q22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AncillaryCardData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lq22/a;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "accessibilityMessage", "Lq22/b;", "ancillaryActionType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lq22/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lq22/b;", "()Lq22/b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q22.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AncillaryAction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String accessibilityMessage;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC61864b ancillaryActionType;

    public AncillaryAction(String str, String str2, @NotNull EnumC61864b ancillaryActionType) {
        Intrinsics.checkNotNullParameter(ancillaryActionType, "ancillaryActionType");
        this.text = str;
        this.accessibilityMessage = str2;
        this.ancillaryActionType = ancillaryActionType;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibilityMessage() {
        return this.accessibilityMessage;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC61864b getAncillaryActionType() {
        return this.ancillaryActionType;
    }

    /* renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AncillaryAction)) {
            return false;
        }
        AncillaryAction ancillaryAction = (AncillaryAction) other;
        return Intrinsics.m123810e(this.text, ancillaryAction.text) && Intrinsics.m123810e(this.accessibilityMessage, ancillaryAction.accessibilityMessage) && this.ancillaryActionType == ancillaryAction.ancillaryActionType;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accessibilityMessage;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.ancillaryActionType.hashCode();
    }

    @NotNull
    public String toString() {
        return "AncillaryAction(text=" + this.text + ", accessibilityMessage=" + this.accessibilityMessage + ", ancillaryActionType=" + this.ancillaryActionType + ")";
    }
}
