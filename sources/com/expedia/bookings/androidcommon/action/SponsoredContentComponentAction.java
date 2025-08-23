package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.androidcommon.sponsoredcontent.SponsoredContentType;
import js2.AbstractC37958f;
import js2.AbstractC37959g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SponsoredContentComponentAction.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u000f¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/SponsoredContentComponentAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "Ljs2/g;", "interaction", "Ljs2/f;", "trackingAction", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/SponsoredContentType;", "sponsoredContentType", "<init>", "(Ljs2/g;Ljs2/f;Lcom/expedia/bookings/androidcommon/sponsoredcontent/SponsoredContentType;)V", "component1", "()Ljs2/g;", "component2", "()Ljs2/f;", "component3", "()Lcom/expedia/bookings/androidcommon/sponsoredcontent/SponsoredContentType;", "copy", "(Ljs2/g;Ljs2/f;Lcom/expedia/bookings/androidcommon/sponsoredcontent/SponsoredContentType;)Lcom/expedia/bookings/androidcommon/action/SponsoredContentComponentAction;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljs2/g;", "getInteraction", "Ljs2/f;", "getTrackingAction", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/SponsoredContentType;", "getSponsoredContentType", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SponsoredContentComponentAction implements NavigateFromStorefrontAction {
    public static final int $stable = AbstractC37958f.f146011a | AbstractC37959g.f146015a;
    private final AbstractC37959g interaction;

    @NotNull
    private final SponsoredContentType sponsoredContentType;
    private final AbstractC37958f trackingAction;

    public SponsoredContentComponentAction(AbstractC37959g abstractC37959g, AbstractC37958f abstractC37958f, @NotNull SponsoredContentType sponsoredContentType) {
        Intrinsics.checkNotNullParameter(sponsoredContentType, "sponsoredContentType");
        this.interaction = abstractC37959g;
        this.trackingAction = abstractC37958f;
        this.sponsoredContentType = sponsoredContentType;
    }

    public static /* synthetic */ SponsoredContentComponentAction copy$default(SponsoredContentComponentAction sponsoredContentComponentAction, AbstractC37959g abstractC37959g, AbstractC37958f abstractC37958f, SponsoredContentType sponsoredContentType, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC37959g = sponsoredContentComponentAction.interaction;
        }
        if ((i14 & 2) != 0) {
            abstractC37958f = sponsoredContentComponentAction.trackingAction;
        }
        if ((i14 & 4) != 0) {
            sponsoredContentType = sponsoredContentComponentAction.sponsoredContentType;
        }
        return sponsoredContentComponentAction.copy(abstractC37959g, abstractC37958f, sponsoredContentType);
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
    /* renamed from: component3, reason: from getter */
    public final SponsoredContentType getSponsoredContentType() {
        return this.sponsoredContentType;
    }

    @NotNull
    public final SponsoredContentComponentAction copy(AbstractC37959g interaction, AbstractC37958f trackingAction, @NotNull SponsoredContentType sponsoredContentType) {
        Intrinsics.checkNotNullParameter(sponsoredContentType, "sponsoredContentType");
        return new SponsoredContentComponentAction(interaction, trackingAction, sponsoredContentType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SponsoredContentComponentAction)) {
            return false;
        }
        SponsoredContentComponentAction sponsoredContentComponentAction = (SponsoredContentComponentAction) other;
        return Intrinsics.m123810e(this.interaction, sponsoredContentComponentAction.interaction) && Intrinsics.m123810e(this.trackingAction, sponsoredContentComponentAction.trackingAction) && this.sponsoredContentType == sponsoredContentComponentAction.sponsoredContentType;
    }

    public final AbstractC37959g getInteraction() {
        return this.interaction;
    }

    @NotNull
    public final SponsoredContentType getSponsoredContentType() {
        return this.sponsoredContentType;
    }

    public final AbstractC37958f getTrackingAction() {
        return this.trackingAction;
    }

    public int hashCode() {
        AbstractC37959g abstractC37959g = this.interaction;
        int iHashCode = (abstractC37959g == null ? 0 : abstractC37959g.hashCode()) * 31;
        AbstractC37958f abstractC37958f = this.trackingAction;
        return ((iHashCode + (abstractC37958f != null ? abstractC37958f.hashCode() : 0)) * 31) + this.sponsoredContentType.hashCode();
    }

    @NotNull
    public String toString() {
        return "SponsoredContentComponentAction(interaction=" + this.interaction + ", trackingAction=" + this.trackingAction + ", sponsoredContentType=" + this.sponsoredContentType + ")";
    }

    public /* synthetic */ SponsoredContentComponentAction(AbstractC37959g abstractC37959g, AbstractC37958f abstractC37958f, SponsoredContentType sponsoredContentType, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC37959g, abstractC37958f, (i14 & 4) != 0 ? SponsoredContentType.PartnerGallery : sponsoredContentType);
    }
}
