package lf3;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamOverlayContentAttributes.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Llf3/g;", "", "Lkotlin/Function0;", "", "customFooterContent", "", "useScrim", "Llf3/j;", "playerControlsAttributes", "<init>", "(Lkotlin/jvm/functions/Function2;ZLlf3/j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "Llf3/j;", "()Llf3/j;", "sponsored-content_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lf3.g, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class EGDSTeamOverlayFooterContentAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Function2<InterfaceC3048a, Integer, Unit> customFooterContent;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean useScrim;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EGDSTeamPlayerControlsAttributes playerControlsAttributes;

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSTeamOverlayFooterContentAttributes(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, boolean z14, EGDSTeamPlayerControlsAttributes eGDSTeamPlayerControlsAttributes) {
        this.customFooterContent = function2;
        this.useScrim = z14;
        this.playerControlsAttributes = eGDSTeamPlayerControlsAttributes;
    }

    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m137689a() {
        return this.customFooterContent;
    }

    /* renamed from: b, reason: from getter */
    public final EGDSTeamPlayerControlsAttributes getPlayerControlsAttributes() {
        return this.playerControlsAttributes;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getUseScrim() {
        return this.useScrim;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamOverlayFooterContentAttributes)) {
            return false;
        }
        EGDSTeamOverlayFooterContentAttributes eGDSTeamOverlayFooterContentAttributes = (EGDSTeamOverlayFooterContentAttributes) other;
        return Intrinsics.m123810e(this.customFooterContent, eGDSTeamOverlayFooterContentAttributes.customFooterContent) && this.useScrim == eGDSTeamOverlayFooterContentAttributes.useScrim && Intrinsics.m123810e(this.playerControlsAttributes, eGDSTeamOverlayFooterContentAttributes.playerControlsAttributes);
    }

    public int hashCode() {
        Function2<InterfaceC3048a, Integer, Unit> function2 = this.customFooterContent;
        int iHashCode = (((function2 == null ? 0 : function2.hashCode()) * 31) + Boolean.hashCode(this.useScrim)) * 31;
        EGDSTeamPlayerControlsAttributes eGDSTeamPlayerControlsAttributes = this.playerControlsAttributes;
        return iHashCode + (eGDSTeamPlayerControlsAttributes != null ? eGDSTeamPlayerControlsAttributes.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSTeamOverlayFooterContentAttributes(customFooterContent=" + this.customFooterContent + ", useScrim=" + this.useScrim + ", playerControlsAttributes=" + this.playerControlsAttributes + ")";
    }

    public /* synthetic */ EGDSTeamOverlayFooterContentAttributes(Function2 function2, boolean z14, EGDSTeamPlayerControlsAttributes eGDSTeamPlayerControlsAttributes, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : function2, z14, (i14 & 4) != 0 ? null : eGDSTeamPlayerControlsAttributes);
    }
}
