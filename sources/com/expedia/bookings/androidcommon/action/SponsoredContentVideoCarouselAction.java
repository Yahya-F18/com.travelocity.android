package com.expedia.bookings.androidcommon.action;

import js2.AbstractC37958f;
import js2.AbstractC37959g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SponsoredContentVideoCarouselAction.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/SponsoredContentVideoCarouselAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "Ljs2/g;", "interaction", "Ljs2/f;", "trackingAction", "<init>", "(Ljs2/g;Ljs2/f;)V", "component1", "()Ljs2/g;", "component2", "()Ljs2/f;", "copy", "(Ljs2/g;Ljs2/f;)Lcom/expedia/bookings/androidcommon/action/SponsoredContentVideoCarouselAction;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljs2/g;", "getInteraction", "Ljs2/f;", "getTrackingAction", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SponsoredContentVideoCarouselAction implements NavigateFromStorefrontAction {
    public static final int $stable = AbstractC37958f.f146011a | AbstractC37959g.f146015a;
    private final AbstractC37959g interaction;
    private final AbstractC37958f trackingAction;

    public SponsoredContentVideoCarouselAction(AbstractC37959g abstractC37959g, AbstractC37958f abstractC37958f) {
        this.interaction = abstractC37959g;
        this.trackingAction = abstractC37958f;
    }

    public static /* synthetic */ SponsoredContentVideoCarouselAction copy$default(SponsoredContentVideoCarouselAction sponsoredContentVideoCarouselAction, AbstractC37959g abstractC37959g, AbstractC37958f abstractC37958f, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC37959g = sponsoredContentVideoCarouselAction.interaction;
        }
        if ((i14 & 2) != 0) {
            abstractC37958f = sponsoredContentVideoCarouselAction.trackingAction;
        }
        return sponsoredContentVideoCarouselAction.copy(abstractC37959g, abstractC37958f);
    }

    /* renamed from: component1, reason: from getter */
    public final AbstractC37959g getInteraction() {
        return this.interaction;
    }

    /* renamed from: component2, reason: from getter */
    public final AbstractC37958f getTrackingAction() {
        return this.trackingAction;
    }

    @NotNull
    public final SponsoredContentVideoCarouselAction copy(AbstractC37959g interaction, AbstractC37958f trackingAction) {
        return new SponsoredContentVideoCarouselAction(interaction, trackingAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SponsoredContentVideoCarouselAction)) {
            return false;
        }
        SponsoredContentVideoCarouselAction sponsoredContentVideoCarouselAction = (SponsoredContentVideoCarouselAction) other;
        return Intrinsics.m123810e(this.interaction, sponsoredContentVideoCarouselAction.interaction) && Intrinsics.m123810e(this.trackingAction, sponsoredContentVideoCarouselAction.trackingAction);
    }

    public final AbstractC37959g getInteraction() {
        return this.interaction;
    }

    public final AbstractC37958f getTrackingAction() {
        return this.trackingAction;
    }

    public int hashCode() {
        AbstractC37959g abstractC37959g = this.interaction;
        int iHashCode = (abstractC37959g == null ? 0 : abstractC37959g.hashCode()) * 31;
        AbstractC37958f abstractC37958f = this.trackingAction;
        return iHashCode + (abstractC37958f != null ? abstractC37958f.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SponsoredContentVideoCarouselAction(interaction=" + this.interaction + ", trackingAction=" + this.trackingAction + ")";
    }
}
