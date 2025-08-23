package ro2;

import c10.FlightSearchFormFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j10.EgdsSearchFormDatePickerField;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSSearchFormLocationsFieldFragment;
import l10.EGDSSecondaryButtonSwapperFragment;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;

/* compiled from: LegState.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001dR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00188\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b\u001f\u0010\u001d¨\u0006$"}, m122960d2 = {"Lro2/j;", "", "Lc10/a$g;", "leg", "<init>", "(Lc10/a$g;)V", "Ll10/g1;", "e", "()Ll10/g1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc10/a$g;)Lro2/j;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lc10/a$g;", PhoneLaunchActivity.TAG, "()Lc10/a$g;", "Ln0/i1;", "Ln10/a;", "b", "Ln0/i1;", "g", "()Ln0/i1;", "originFragment", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "destinationFragment", "Lj10/f0;", "dateFragment", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ro2.j, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class LegState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightSearchFormFragment.Leg leg;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EgdsSearchFormLocationField> originFragment;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EgdsSearchFormLocationField> destinationFragment;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EgdsSearchFormDatePickerField> dateFragment;

    public LegState(@NotNull FlightSearchFormFragment.Leg leg) {
        Intrinsics.checkNotNullParameter(leg, "leg");
        this.leg = leg;
        this.originFragment = C53513x2.m167685f(leg.getLocations().getEGDSSearchFormLocationsFieldFragment().getOrigin().getEgdsSearchFormLocationField(), null, 2, null);
        this.destinationFragment = C53513x2.m167685f(leg.getLocations().getEGDSSearchFormLocationsFieldFragment().getDestination().getEgdsSearchFormLocationField(), null, 2, null);
        this.dateFragment = C53513x2.m167685f(leg.getDate().getEgdsSearchFormDatePickerField(), null, 2, null);
    }

    /* renamed from: b */
    public static /* synthetic */ LegState m206402b(LegState legState, FlightSearchFormFragment.Leg leg, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            leg = legState.leg;
        }
        return legState.m206403a(leg);
    }

    @NotNull
    /* renamed from: a */
    public final LegState m206403a(@NotNull FlightSearchFormFragment.Leg leg) {
        Intrinsics.checkNotNullParameter(leg, "leg");
        return new LegState(leg);
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC53449i1<EgdsSearchFormDatePickerField> m206404c() {
        return this.dateFragment;
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC53449i1<EgdsSearchFormLocationField> m206405d() {
        return this.destinationFragment;
    }

    /* renamed from: e */
    public final EGDSSecondaryButtonSwapperFragment m206406e() {
        EGDSSearchFormLocationsFieldFragment.HorizontalSwapper horizontalSwapper = this.leg.getLocations().getEGDSSearchFormLocationsFieldFragment().getHorizontalSwapper();
        if (horizontalSwapper != null) {
            return horizontalSwapper.getEGDSSecondaryButtonSwapperFragment();
        }
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LegState) && Intrinsics.m123810e(this.leg, ((LegState) other).leg);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final FlightSearchFormFragment.Leg getLeg() {
        return this.leg;
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC53449i1<EgdsSearchFormLocationField> m206408g() {
        return this.originFragment;
    }

    public int hashCode() {
        return this.leg.hashCode();
    }

    @NotNull
    public String toString() {
        return "LegState(leg=" + this.leg + ")";
    }
}
