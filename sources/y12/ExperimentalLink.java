package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.vm0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InfoSectionConfig.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010\u000f¨\u0006$"}, m122960d2 = {"Ly12/p;", "", "Ly12/q;", "action", "", "disabled", "Ly12/a0;", IconElement.JSON_PROPERTY_ICON, "Lmd0/vm0;", "iconPosition", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ly12/q;Ljava/lang/Boolean;Ly12/a0;Lmd0/vm0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ly12/q;", "()Ly12/q;", "b", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ly12/a0;", "()Ly12/a0;", "d", "Lmd0/vm0;", "()Lmd0/vm0;", "e", "Ljava/lang/String;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.p, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ExperimentalLink {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ExperimentalLinkAction action;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Boolean disabled;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final vm0 iconPosition;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    public ExperimentalLink(@NotNull ExperimentalLinkAction action, Boolean bool, Icon c84613a0, vm0 vm0Var, @NotNull String text) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(text, "text");
        this.action = action;
        this.disabled = bool;
        this.icon = c84613a0;
        this.iconPosition = vm0Var;
        this.text = text;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ExperimentalLinkAction getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final Boolean getDisabled() {
        return this.disabled;
    }

    /* renamed from: c, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: d, reason: from getter */
    public final vm0 getIconPosition() {
        return this.iconPosition;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperimentalLink)) {
            return false;
        }
        ExperimentalLink experimentalLink = (ExperimentalLink) other;
        return Intrinsics.m123810e(this.action, experimentalLink.action) && Intrinsics.m123810e(this.disabled, experimentalLink.disabled) && Intrinsics.m123810e(this.icon, experimentalLink.icon) && this.iconPosition == experimentalLink.iconPosition && Intrinsics.m123810e(this.text, experimentalLink.text);
    }

    public int hashCode() {
        int iHashCode = this.action.hashCode() * 31;
        Boolean bool = this.disabled;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Icon c84613a0 = this.icon;
        int iHashCode3 = (iHashCode2 + (c84613a0 == null ? 0 : c84613a0.hashCode())) * 31;
        vm0 vm0Var = this.iconPosition;
        return ((iHashCode3 + (vm0Var != null ? vm0Var.hashCode() : 0)) * 31) + this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExperimentalLink(action=" + this.action + ", disabled=" + this.disabled + ", icon=" + this.icon + ", iconPosition=" + this.iconPosition + ", text=" + this.text + ")";
    }
}
