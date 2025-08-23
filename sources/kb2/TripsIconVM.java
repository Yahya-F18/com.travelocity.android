package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import eb2.AbstractC24458p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;

/* compiled from: TripsIconVM.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u000eR*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lkb2/w0;", "", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "Leb2/p;", "action", "", PillElement.JSON_PROPERTY_LABEL, "Lkotlin/Function0;", "", "onClick", "<init>", "(Lqr1/d;Leb2/p;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lqr1/d;", "b", "()Lqr1/d;", "Leb2/p;", "()Leb2/p;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "Lkotlin/jvm/functions/Function0;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "setOnClick", "(Lkotlin/jvm/functions/Function0;)V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.w0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsIconVM {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final C62959d icon;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final AbstractC24458p action;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String label;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public Function0<Unit> onClick;

    public TripsIconVM() {
        this(null, null, null, null, 15, null);
    }

    /* renamed from: a, reason: from getter */
    public final AbstractC24458p getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final C62959d getIcon() {
        return this.icon;
    }

    /* renamed from: c, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsIconVM)) {
            return false;
        }
        TripsIconVM tripsIconVM = (TripsIconVM) other;
        return Intrinsics.m123810e(this.icon, tripsIconVM.icon) && Intrinsics.m123810e(this.action, tripsIconVM.action) && Intrinsics.m123810e(this.label, tripsIconVM.label) && Intrinsics.m123810e(this.onClick, tripsIconVM.onClick);
    }

    public int hashCode() {
        C62959d c62959d = this.icon;
        int iHashCode = (c62959d == null ? 0 : c62959d.hashCode()) * 31;
        AbstractC24458p abstractC24458p = this.action;
        int iHashCode2 = (iHashCode + (abstractC24458p == null ? 0 : abstractC24458p.hashCode())) * 31;
        String str = this.label;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Function0<Unit> function0 = this.onClick;
        return iHashCode3 + (function0 != null ? function0.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsIconVM(icon=" + this.icon + ", action=" + this.action + ", label=" + this.label + ", onClick=" + this.onClick + ")";
    }

    public TripsIconVM(C62959d c62959d, AbstractC24458p abstractC24458p, String str, Function0<Unit> function0) {
        this.icon = c62959d;
        this.action = abstractC24458p;
        this.label = str;
        this.onClick = function0;
    }

    public /* synthetic */ TripsIconVM(C62959d c62959d, AbstractC24458p abstractC24458p, String str, Function0 function0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : c62959d, (i14 & 2) != 0 ? null : abstractC24458p, (i14 & 4) != 0 ? null : str, (i14 & 8) != 0 ? null : function0);
    }
}
