package f12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC50719tl;
import org.jetbrains.annotations.NotNull;

/* compiled from: Button.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ.\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lf12/a;", "", "", PillElement.JSON_PROPERTY_LABEL, "", "isPresent", "Lmd0/tl;", "actionType", "<init>", "(Ljava/lang/String;ZLmd0/tl;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;ZLmd0/tl;)Lf12/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Z", "e", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/tl;", "()Lmd0/tl;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f12.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class Button {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isPresent;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC50719tl actionType;

    public Button(@NotNull String label, boolean z14, @NotNull EnumC50719tl actionType) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.label = label;
        this.isPresent = z14;
        this.actionType = actionType;
    }

    /* renamed from: b */
    public static /* synthetic */ Button m77918b(Button button, String str, boolean z14, EnumC50719tl enumC50719tl, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = button.label;
        }
        if ((i14 & 2) != 0) {
            z14 = button.isPresent;
        }
        if ((i14 & 4) != 0) {
            enumC50719tl = button.actionType;
        }
        return button.m77919a(str, z14, enumC50719tl);
    }

    @NotNull
    /* renamed from: a */
    public final Button m77919a(@NotNull String label, boolean isPresent, @NotNull EnumC50719tl actionType) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        return new Button(label, isPresent, actionType);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC50719tl getActionType() {
        return this.actionType;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsPresent() {
        return this.isPresent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Button)) {
            return false;
        }
        Button button = (Button) other;
        return Intrinsics.m123810e(this.label, button.label) && this.isPresent == button.isPresent && this.actionType == button.actionType;
    }

    public int hashCode() {
        return (((this.label.hashCode() * 31) + Boolean.hashCode(this.isPresent)) * 31) + this.actionType.hashCode();
    }

    @NotNull
    public String toString() {
        return "Button(label=" + this.label + ", isPresent=" + this.isPresent + ", actionType=" + this.actionType + ")";
    }

    public /* synthetic */ Button(String str, boolean z14, EnumC50719tl enumC50719tl, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? false : z14, enumC50719tl);
    }
}
