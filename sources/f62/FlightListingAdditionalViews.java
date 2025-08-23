package f62;

import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e62.AbstractC24249c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightListingsView.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u001b\b\u0002\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0007\u0012\u001b\b\u0002\u0010\t\u001a\u0015\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R%\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R*\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR*\u0010\t\u001a\u0015\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lf62/c;", "", "Lkotlin/Function1;", "Le62/c$a;", "", "customErrorView", "Landroidx/compose/foundation/lazy/x;", "Lkotlin/ExtensionFunctionType;", "leadingItems", "trailingItems", "<init>", "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "b", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f62.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightListingAdditionalViews {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Function3<AbstractC24249c.a, InterfaceC3048a, Integer, Unit> customErrorView;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Function1<InterfaceC2252x, Unit> leadingItems;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Function1<InterfaceC2252x, Unit> trailingItems;

    public FlightListingAdditionalViews() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a */
    public final Function3<AbstractC24249c.a, InterfaceC3048a, Integer, Unit> m78651a() {
        return this.customErrorView;
    }

    /* renamed from: b */
    public final Function1<InterfaceC2252x, Unit> m78652b() {
        return this.leadingItems;
    }

    /* renamed from: c */
    public final Function1<InterfaceC2252x, Unit> m78653c() {
        return this.trailingItems;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightListingAdditionalViews)) {
            return false;
        }
        FlightListingAdditionalViews flightListingAdditionalViews = (FlightListingAdditionalViews) other;
        return Intrinsics.m123810e(this.customErrorView, flightListingAdditionalViews.customErrorView) && Intrinsics.m123810e(this.leadingItems, flightListingAdditionalViews.leadingItems) && Intrinsics.m123810e(this.trailingItems, flightListingAdditionalViews.trailingItems);
    }

    public int hashCode() {
        Function3<AbstractC24249c.a, InterfaceC3048a, Integer, Unit> function3 = this.customErrorView;
        int iHashCode = (function3 == null ? 0 : function3.hashCode()) * 31;
        Function1<InterfaceC2252x, Unit> function1 = this.leadingItems;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<InterfaceC2252x, Unit> function12 = this.trailingItems;
        return iHashCode2 + (function12 != null ? function12.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightListingAdditionalViews(customErrorView=" + this.customErrorView + ", leadingItems=" + this.leadingItems + ", trailingItems=" + this.trailingItems + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlightListingAdditionalViews(Function3<? super AbstractC24249c.a, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function1<? super InterfaceC2252x, Unit> function1, Function1<? super InterfaceC2252x, Unit> function12) {
        this.customErrorView = function3;
        this.leadingItems = function1;
        this.trailingItems = function12;
    }

    public /* synthetic */ FlightListingAdditionalViews(Function3 function3, Function1 function1, Function1 function12, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : function3, (i14 & 2) != 0 ? null : function1, (i14 & 4) != 0 ? null : function12);
    }
}
