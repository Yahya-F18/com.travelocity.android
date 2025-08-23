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
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Llf3/i;", "", "Lkotlin/Function0;", "", "customContent", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "sponsored-content_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lf3.i, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class EGDSTeamOverlayMidSectionContentAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Function2<InterfaceC3048a, Integer, Unit> customContent;

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSTeamOverlayMidSectionContentAttributes() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m137692a() {
        return this.customContent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof EGDSTeamOverlayMidSectionContentAttributes) && Intrinsics.m123810e(this.customContent, ((EGDSTeamOverlayMidSectionContentAttributes) other).customContent);
    }

    public int hashCode() {
        Function2<InterfaceC3048a, Integer, Unit> function2 = this.customContent;
        if (function2 == null) {
            return 0;
        }
        return function2.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSTeamOverlayMidSectionContentAttributes(customContent=" + this.customContent + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSTeamOverlayMidSectionContentAttributes(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
        this.customContent = function2;
    }

    public /* synthetic */ EGDSTeamOverlayMidSectionContentAttributes(Function2 function2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : function2);
    }
}
