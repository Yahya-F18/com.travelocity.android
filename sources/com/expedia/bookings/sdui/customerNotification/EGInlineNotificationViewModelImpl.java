package com.expedia.bookings.sdui.customerNotification;

import android.view.View;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.navigation.TripsActionFactory;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v23.InterfaceViewOnClickListenerC77210c;

/* compiled from: EGInlineNotificationViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\tHÂ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\tHÂ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\tHÂ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\rHÂ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000fHÂ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010!J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010!J\u0012\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0082\u0001\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010*\u001a\u00020)HÖ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010-\u001a\u00020,HÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00102\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010/HÖ\u0003¢\u0006\u0004\b2\u00103R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010!R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u00104\u001a\u0004\b6\u0010!R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b7\u0010!R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b8\u0010!R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b:\u0010&R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010;R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010;R\u0016\u0010\f\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010;R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010<R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010=¨\u0006>"}, m122960d2 = {"Lcom/expedia/bookings/sdui/customerNotification/EGInlineNotificationViewModelImpl;", "Lv23/c;", "", "body", "bottomLink", "bottomSecondaryLink", "title", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "containerLinkAction", "primaryLinkAction", "secondaryLinkAction", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "tripsActionHandler", "Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;", "tripsActionFactory", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;)V", "component6", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "component7", "component8", "component9", "()Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "component10", "()Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;", "Landroid/view/View;", Defaults.ABLY_VERSION_PARAM, "", "onClick", "(Landroid/view/View;)V", "component1", "()Ljava/lang/CharSequence;", "component2", "component3", "component4", "component5", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "copy", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;)Lcom/expedia/bookings/sdui/customerNotification/EGInlineNotificationViewModelImpl;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/CharSequence;", "getBody", "getBottomLink", "getBottomSecondaryLink", "getTitle", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getIcon", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class EGInlineNotificationViewModelImpl implements InterfaceViewOnClickListenerC77210c {
    public static final int $stable = 8;

    @NotNull
    private final CharSequence body;
    private final CharSequence bottomLink;
    private final CharSequence bottomSecondaryLink;
    private final SDUITripsAction containerLinkAction;
    private final DrawableResource.ResIdHolder icon;
    private final SDUITripsAction primaryLinkAction;
    private final SDUITripsAction secondaryLinkAction;
    private final CharSequence title;

    @NotNull
    private final TripsActionFactory tripsActionFactory;

    @NotNull
    private final TripsActionHandler tripsActionHandler;

    public EGInlineNotificationViewModelImpl(@NotNull CharSequence body, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, DrawableResource.ResIdHolder resIdHolder, SDUITripsAction sDUITripsAction, SDUITripsAction sDUITripsAction2, SDUITripsAction sDUITripsAction3, @NotNull TripsActionHandler tripsActionHandler, @NotNull TripsActionFactory tripsActionFactory) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(tripsActionHandler, "tripsActionHandler");
        Intrinsics.checkNotNullParameter(tripsActionFactory, "tripsActionFactory");
        this.body = body;
        this.bottomLink = charSequence;
        this.bottomSecondaryLink = charSequence2;
        this.title = charSequence3;
        this.icon = resIdHolder;
        this.containerLinkAction = sDUITripsAction;
        this.primaryLinkAction = sDUITripsAction2;
        this.secondaryLinkAction = sDUITripsAction3;
        this.tripsActionHandler = tripsActionHandler;
        this.tripsActionFactory = tripsActionFactory;
    }

    /* renamed from: component10, reason: from getter */
    private final TripsActionFactory getTripsActionFactory() {
        return this.tripsActionFactory;
    }

    /* renamed from: component6, reason: from getter */
    private final SDUITripsAction getContainerLinkAction() {
        return this.containerLinkAction;
    }

    /* renamed from: component7, reason: from getter */
    private final SDUITripsAction getPrimaryLinkAction() {
        return this.primaryLinkAction;
    }

    /* renamed from: component8, reason: from getter */
    private final SDUITripsAction getSecondaryLinkAction() {
        return this.secondaryLinkAction;
    }

    /* renamed from: component9, reason: from getter */
    private final TripsActionHandler getTripsActionHandler() {
        return this.tripsActionHandler;
    }

    public static /* synthetic */ EGInlineNotificationViewModelImpl copy$default(EGInlineNotificationViewModelImpl eGInlineNotificationViewModelImpl, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, DrawableResource.ResIdHolder resIdHolder, SDUITripsAction sDUITripsAction, SDUITripsAction sDUITripsAction2, SDUITripsAction sDUITripsAction3, TripsActionHandler tripsActionHandler, TripsActionFactory tripsActionFactory, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            charSequence = eGInlineNotificationViewModelImpl.body;
        }
        if ((i14 & 2) != 0) {
            charSequence2 = eGInlineNotificationViewModelImpl.bottomLink;
        }
        if ((i14 & 4) != 0) {
            charSequence3 = eGInlineNotificationViewModelImpl.bottomSecondaryLink;
        }
        if ((i14 & 8) != 0) {
            charSequence4 = eGInlineNotificationViewModelImpl.title;
        }
        if ((i14 & 16) != 0) {
            resIdHolder = eGInlineNotificationViewModelImpl.icon;
        }
        if ((i14 & 32) != 0) {
            sDUITripsAction = eGInlineNotificationViewModelImpl.containerLinkAction;
        }
        if ((i14 & 64) != 0) {
            sDUITripsAction2 = eGInlineNotificationViewModelImpl.primaryLinkAction;
        }
        if ((i14 & 128) != 0) {
            sDUITripsAction3 = eGInlineNotificationViewModelImpl.secondaryLinkAction;
        }
        if ((i14 & 256) != 0) {
            tripsActionHandler = eGInlineNotificationViewModelImpl.tripsActionHandler;
        }
        if ((i14 & 512) != 0) {
            tripsActionFactory = eGInlineNotificationViewModelImpl.tripsActionFactory;
        }
        TripsActionHandler tripsActionHandler2 = tripsActionHandler;
        TripsActionFactory tripsActionFactory2 = tripsActionFactory;
        SDUITripsAction sDUITripsAction4 = sDUITripsAction2;
        SDUITripsAction sDUITripsAction5 = sDUITripsAction3;
        DrawableResource.ResIdHolder resIdHolder2 = resIdHolder;
        SDUITripsAction sDUITripsAction6 = sDUITripsAction;
        return eGInlineNotificationViewModelImpl.copy(charSequence, charSequence2, charSequence3, charSequence4, resIdHolder2, sDUITripsAction6, sDUITripsAction4, sDUITripsAction5, tripsActionHandler2, tripsActionFactory2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CharSequence getBody() {
        return this.body;
    }

    /* renamed from: component2, reason: from getter */
    public final CharSequence getBottomLink() {
        return this.bottomLink;
    }

    /* renamed from: component3, reason: from getter */
    public final CharSequence getBottomSecondaryLink() {
        return this.bottomSecondaryLink;
    }

    /* renamed from: component4, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    /* renamed from: component5, reason: from getter */
    public final DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    @NotNull
    public final EGInlineNotificationViewModelImpl copy(@NotNull CharSequence body, CharSequence bottomLink, CharSequence bottomSecondaryLink, CharSequence title, DrawableResource.ResIdHolder icon, SDUITripsAction containerLinkAction, SDUITripsAction primaryLinkAction, SDUITripsAction secondaryLinkAction, @NotNull TripsActionHandler tripsActionHandler, @NotNull TripsActionFactory tripsActionFactory) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(tripsActionHandler, "tripsActionHandler");
        Intrinsics.checkNotNullParameter(tripsActionFactory, "tripsActionFactory");
        return new EGInlineNotificationViewModelImpl(body, bottomLink, bottomSecondaryLink, title, icon, containerLinkAction, primaryLinkAction, secondaryLinkAction, tripsActionHandler, tripsActionFactory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGInlineNotificationViewModelImpl)) {
            return false;
        }
        EGInlineNotificationViewModelImpl eGInlineNotificationViewModelImpl = (EGInlineNotificationViewModelImpl) other;
        return Intrinsics.m123810e(this.body, eGInlineNotificationViewModelImpl.body) && Intrinsics.m123810e(this.bottomLink, eGInlineNotificationViewModelImpl.bottomLink) && Intrinsics.m123810e(this.bottomSecondaryLink, eGInlineNotificationViewModelImpl.bottomSecondaryLink) && Intrinsics.m123810e(this.title, eGInlineNotificationViewModelImpl.title) && Intrinsics.m123810e(this.icon, eGInlineNotificationViewModelImpl.icon) && Intrinsics.m123810e(this.containerLinkAction, eGInlineNotificationViewModelImpl.containerLinkAction) && Intrinsics.m123810e(this.primaryLinkAction, eGInlineNotificationViewModelImpl.primaryLinkAction) && Intrinsics.m123810e(this.secondaryLinkAction, eGInlineNotificationViewModelImpl.secondaryLinkAction) && Intrinsics.m123810e(this.tripsActionHandler, eGInlineNotificationViewModelImpl.tripsActionHandler) && Intrinsics.m123810e(this.tripsActionFactory, eGInlineNotificationViewModelImpl.tripsActionFactory);
    }

    @Override // v23.InterfaceViewOnClickListenerC77210c
    @NotNull
    public CharSequence getBody() {
        return this.body;
    }

    @Override // v23.InterfaceViewOnClickListenerC77210c
    public CharSequence getBottomLink() {
        return this.bottomLink;
    }

    @Override // v23.InterfaceViewOnClickListenerC77210c
    public CharSequence getBottomSecondaryLink() {
        return this.bottomSecondaryLink;
    }

    @Override // v23.InterfaceViewOnClickListenerC77210c
    public DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    @Override // v23.InterfaceViewOnClickListenerC77210c
    public CharSequence getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.body.hashCode() * 31;
        CharSequence charSequence = this.bottomLink;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.bottomSecondaryLink;
        int iHashCode3 = (iHashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        CharSequence charSequence3 = this.title;
        int iHashCode4 = (iHashCode3 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
        DrawableResource.ResIdHolder resIdHolder = this.icon;
        int iHashCode5 = (iHashCode4 + (resIdHolder == null ? 0 : resIdHolder.hashCode())) * 31;
        SDUITripsAction sDUITripsAction = this.containerLinkAction;
        int iHashCode6 = (iHashCode5 + (sDUITripsAction == null ? 0 : sDUITripsAction.hashCode())) * 31;
        SDUITripsAction sDUITripsAction2 = this.primaryLinkAction;
        int iHashCode7 = (iHashCode6 + (sDUITripsAction2 == null ? 0 : sDUITripsAction2.hashCode())) * 31;
        SDUITripsAction sDUITripsAction3 = this.secondaryLinkAction;
        return ((((iHashCode7 + (sDUITripsAction3 != null ? sDUITripsAction3.hashCode() : 0)) * 31) + this.tripsActionHandler.hashCode()) * 31) + this.tripsActionFactory.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        int id4 = v14.getId();
        SDUITripsAction sDUITripsAction = id4 == C9671R.id.banner_bottom_link ? this.primaryLinkAction : id4 == C9671R.id.banner_bottom_link_secondary ? this.secondaryLinkAction : this.containerLinkAction;
        if (sDUITripsAction != null) {
            this.tripsActionHandler.onClick(v14, this.tripsActionFactory.create(sDUITripsAction), sDUITripsAction.getAnalytics(), Boolean.valueOf(sDUITripsAction.getEnabledForOfflineView()));
        }
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.body;
        CharSequence charSequence2 = this.bottomLink;
        CharSequence charSequence3 = this.bottomSecondaryLink;
        CharSequence charSequence4 = this.title;
        return "EGInlineNotificationViewModelImpl(body=" + ((Object) charSequence) + ", bottomLink=" + ((Object) charSequence2) + ", bottomSecondaryLink=" + ((Object) charSequence3) + ", title=" + ((Object) charSequence4) + ", icon=" + this.icon + ", containerLinkAction=" + this.containerLinkAction + ", primaryLinkAction=" + this.primaryLinkAction + ", secondaryLinkAction=" + this.secondaryLinkAction + ", tripsActionHandler=" + this.tripsActionHandler + ", tripsActionFactory=" + this.tripsActionFactory + ")";
    }
}
