package tc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSLinkStyle.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bB'\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0017\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Ltc3/a;", "", "", "linkText", "Lkotlin/Function0;", "", "action", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "", "enabled", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "Z", "()Z", "setEnabled", "(Z)V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: tc3.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSInlineLinkModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> action;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean enabled;

    public EGDSInlineLinkModel(@NotNull String linkText, @NotNull Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(action, "action");
        this.linkText = linkText;
        this.action = action;
        this.enabled = true;
    }

    @NotNull
    /* renamed from: a */
    public final Function0<Unit> m224969a() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLinkText() {
        return this.linkText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSInlineLinkModel)) {
            return false;
        }
        EGDSInlineLinkModel eGDSInlineLinkModel = (EGDSInlineLinkModel) other;
        return Intrinsics.m123810e(this.linkText, eGDSInlineLinkModel.linkText) && Intrinsics.m123810e(this.action, eGDSInlineLinkModel.action);
    }

    public int hashCode() {
        return (this.linkText.hashCode() * 31) + this.action.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSInlineLinkModel(linkText=" + this.linkText + ", action=" + this.action + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EGDSInlineLinkModel(@NotNull String linkText, boolean z14, @NotNull Function0<Unit> action) {
        this(linkText, action);
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(action, "action");
        this.enabled = z14;
    }
}
