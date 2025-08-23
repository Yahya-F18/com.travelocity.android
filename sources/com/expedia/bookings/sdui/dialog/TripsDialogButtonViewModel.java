package com.expedia.bookings.sdui.dialog;

import android.view.View;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.trips.SDUITripsDialogButtonAction;
import com.expedia.bookings.sdui.extensions.TripsSDUIExtensionsKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import q23.EnumC61882d;
import q23.InterfaceViewOnClickListenerC61881c;

/* compiled from: TripsDialogButtonViewModel.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u000fHÂ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0011HÂ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0013HÂ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010#J\u0010\u0010-\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b-\u0010.J|\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013HÆ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b1\u0010+J\u0010\u00102\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b2\u0010.J\u001a\u00105\u001a\u00020\u00062\b\u00104\u001a\u0004\u0018\u000103HÖ\u0003¢\u0006\u0004\b5\u00106R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u00107\u001a\u0004\b8\u0010#R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u00109\u001a\u0004\b:\u0010%R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010;\u001a\u0004\b<\u0010'R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010=\u001a\u0004\b>\u0010)R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010?\u001a\u0004\b@\u0010+R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u00107\u001a\u0004\bA\u0010#R\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010B\u001a\u0004\bC\u0010.R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010DR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010ER\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010F¨\u0006G"}, m122960d2 = {"Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonViewModel;", "Lq23/c;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", "enabled", "Lq23/d;", OTUXParamsKeys.OT_UX_WIDTH, "", "badge", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "horizontalAlignment", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;", "action", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "logger", "Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonActionObserver;", "actionObserver", "<init>", "(Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;ZLq23/d;Ljava/lang/String;Ljava/lang/CharSequence;ILcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;Lcom/expedia/bookings/analytics/AnalyticsLogger;Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonActionObserver;)V", "component8", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;", "component9", "()Lcom/expedia/bookings/analytics/AnalyticsLogger;", "component10", "()Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonActionObserver;", "Landroid/view/View;", Defaults.ABLY_VERSION_PARAM, "", "onClick", "(Landroid/view/View;)V", "component1", "()Ljava/lang/CharSequence;", "component2", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "component3", "()Z", "component4", "()Lq23/d;", "component5", "()Ljava/lang/String;", "component6", "component7", "()I", "copy", "(Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;ZLq23/d;Ljava/lang/String;Ljava/lang/CharSequence;ILcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;Lcom/expedia/bookings/analytics/AnalyticsLogger;Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonActionObserver;)Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonViewModel;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/CharSequence;", "getText", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getImage", "Z", "getEnabled", "Lq23/d;", "getWidth", "Ljava/lang/String;", "getBadge", "getAccessibility", "I", "getHorizontalAlignment", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonActionObserver;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final /* data */ class TripsDialogButtonViewModel implements InterfaceViewOnClickListenerC61881c {
    public static final int $stable = 8;
    private final CharSequence accessibility;
    private final SDUITripsDialogButtonAction action;

    @NotNull
    private final TripsDialogButtonActionObserver actionObserver;
    private final String badge;
    private final boolean enabled;
    private final int horizontalAlignment;
    private final DrawableResource.ResIdHolder image;

    @NotNull
    private final AnalyticsLogger logger;

    @NotNull
    private final CharSequence text;

    @NotNull
    private final EnumC61882d width;

    public TripsDialogButtonViewModel(@NotNull CharSequence text, DrawableResource.ResIdHolder resIdHolder, boolean z14, @NotNull EnumC61882d width, String str, CharSequence charSequence, int i14, SDUITripsDialogButtonAction sDUITripsDialogButtonAction, @NotNull AnalyticsLogger logger, @NotNull TripsDialogButtonActionObserver actionObserver) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(actionObserver, "actionObserver");
        this.text = text;
        this.image = resIdHolder;
        this.enabled = z14;
        this.width = width;
        this.badge = str;
        this.accessibility = charSequence;
        this.horizontalAlignment = i14;
        this.action = sDUITripsDialogButtonAction;
        this.logger = logger;
        this.actionObserver = actionObserver;
    }

    /* renamed from: component10, reason: from getter */
    private final TripsDialogButtonActionObserver getActionObserver() {
        return this.actionObserver;
    }

    /* renamed from: component8, reason: from getter */
    private final SDUITripsDialogButtonAction getAction() {
        return this.action;
    }

    /* renamed from: component9, reason: from getter */
    private final AnalyticsLogger getLogger() {
        return this.logger;
    }

    public static /* synthetic */ TripsDialogButtonViewModel copy$default(TripsDialogButtonViewModel tripsDialogButtonViewModel, CharSequence charSequence, DrawableResource.ResIdHolder resIdHolder, boolean z14, EnumC61882d enumC61882d, String str, CharSequence charSequence2, int i14, SDUITripsDialogButtonAction sDUITripsDialogButtonAction, AnalyticsLogger analyticsLogger, TripsDialogButtonActionObserver tripsDialogButtonActionObserver, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            charSequence = tripsDialogButtonViewModel.text;
        }
        if ((i15 & 2) != 0) {
            resIdHolder = tripsDialogButtonViewModel.image;
        }
        if ((i15 & 4) != 0) {
            z14 = tripsDialogButtonViewModel.enabled;
        }
        if ((i15 & 8) != 0) {
            enumC61882d = tripsDialogButtonViewModel.width;
        }
        if ((i15 & 16) != 0) {
            str = tripsDialogButtonViewModel.badge;
        }
        if ((i15 & 32) != 0) {
            charSequence2 = tripsDialogButtonViewModel.accessibility;
        }
        if ((i15 & 64) != 0) {
            i14 = tripsDialogButtonViewModel.horizontalAlignment;
        }
        if ((i15 & 128) != 0) {
            sDUITripsDialogButtonAction = tripsDialogButtonViewModel.action;
        }
        if ((i15 & 256) != 0) {
            analyticsLogger = tripsDialogButtonViewModel.logger;
        }
        if ((i15 & 512) != 0) {
            tripsDialogButtonActionObserver = tripsDialogButtonViewModel.actionObserver;
        }
        AnalyticsLogger analyticsLogger2 = analyticsLogger;
        TripsDialogButtonActionObserver tripsDialogButtonActionObserver2 = tripsDialogButtonActionObserver;
        int i16 = i14;
        SDUITripsDialogButtonAction sDUITripsDialogButtonAction2 = sDUITripsDialogButtonAction;
        String str2 = str;
        CharSequence charSequence3 = charSequence2;
        return tripsDialogButtonViewModel.copy(charSequence, resIdHolder, z14, enumC61882d, str2, charSequence3, i16, sDUITripsDialogButtonAction2, analyticsLogger2, tripsDialogButtonActionObserver2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CharSequence getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final DrawableResource.ResIdHolder getImage() {
        return this.image;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final EnumC61882d getWidth() {
        return this.width;
    }

    /* renamed from: component5, reason: from getter */
    public final String getBadge() {
        return this.badge;
    }

    /* renamed from: component6, reason: from getter */
    public final CharSequence getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: component7, reason: from getter */
    public final int getHorizontalAlignment() {
        return this.horizontalAlignment;
    }

    @NotNull
    public final TripsDialogButtonViewModel copy(@NotNull CharSequence text, DrawableResource.ResIdHolder image, boolean enabled, @NotNull EnumC61882d width, String badge, CharSequence accessibility, int horizontalAlignment, SDUITripsDialogButtonAction action, @NotNull AnalyticsLogger logger, @NotNull TripsDialogButtonActionObserver actionObserver) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(actionObserver, "actionObserver");
        return new TripsDialogButtonViewModel(text, image, enabled, width, badge, accessibility, horizontalAlignment, action, logger, actionObserver);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsDialogButtonViewModel)) {
            return false;
        }
        TripsDialogButtonViewModel tripsDialogButtonViewModel = (TripsDialogButtonViewModel) other;
        return Intrinsics.m123810e(this.text, tripsDialogButtonViewModel.text) && Intrinsics.m123810e(this.image, tripsDialogButtonViewModel.image) && this.enabled == tripsDialogButtonViewModel.enabled && this.width == tripsDialogButtonViewModel.width && Intrinsics.m123810e(this.badge, tripsDialogButtonViewModel.badge) && Intrinsics.m123810e(this.accessibility, tripsDialogButtonViewModel.accessibility) && this.horizontalAlignment == tripsDialogButtonViewModel.horizontalAlignment && Intrinsics.m123810e(this.action, tripsDialogButtonViewModel.action) && Intrinsics.m123810e(this.logger, tripsDialogButtonViewModel.logger) && Intrinsics.m123810e(this.actionObserver, tripsDialogButtonViewModel.actionObserver);
    }

    @Override // q23.InterfaceViewOnClickListenerC61881c
    public CharSequence getAccessibility() {
        return this.accessibility;
    }

    public String getBadge() {
        return this.badge;
    }

    @Override // q23.InterfaceViewOnClickListenerC61881c
    public boolean getEnabled() {
        return this.enabled;
    }

    @Override // q23.InterfaceViewOnClickListenerC61881c
    public int getHorizontalAlignment() {
        return this.horizontalAlignment;
    }

    @Override // q23.InterfaceViewOnClickListenerC61881c
    public DrawableResource.ResIdHolder getImage() {
        return this.image;
    }

    @Override // q23.InterfaceViewOnClickListenerC61881c
    @NotNull
    public CharSequence getText() {
        return this.text;
    }

    @Override // q23.InterfaceViewOnClickListenerC61881c
    @NotNull
    public EnumC61882d getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        DrawableResource.ResIdHolder resIdHolder = this.image;
        int iHashCode2 = (((((iHashCode + (resIdHolder == null ? 0 : resIdHolder.hashCode())) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.width.hashCode()) * 31;
        String str = this.badge;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        CharSequence charSequence = this.accessibility;
        int iHashCode4 = (((iHashCode3 + (charSequence == null ? 0 : charSequence.hashCode())) * 31) + Integer.hashCode(this.horizontalAlignment)) * 31;
        SDUITripsDialogButtonAction sDUITripsDialogButtonAction = this.action;
        return ((((iHashCode4 + (sDUITripsDialogButtonAction != null ? sDUITripsDialogButtonAction.hashCode() : 0)) * 31) + this.logger.hashCode()) * 31) + this.actionObserver.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v14) {
        SDUIAnalytics analytics;
        Intrinsics.checkNotNullParameter(v14, "v");
        SDUITripsDialogButtonAction sDUITripsDialogButtonAction = this.action;
        if (sDUITripsDialogButtonAction != null && (analytics = sDUITripsDialogButtonAction.getAnalytics()) != null) {
            AnalyticsLogger.DefaultImpls.logEvent$default(this.logger, analytics, null, 2, null);
        }
        this.actionObserver.onAction(TripsSDUIExtensionsKt.toTripsDialogButtonAction(this.action));
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.text;
        DrawableResource.ResIdHolder resIdHolder = this.image;
        boolean z14 = this.enabled;
        EnumC61882d enumC61882d = this.width;
        String str = this.badge;
        CharSequence charSequence2 = this.accessibility;
        return "TripsDialogButtonViewModel(text=" + ((Object) charSequence) + ", image=" + resIdHolder + ", enabled=" + z14 + ", width=" + enumC61882d + ", badge=" + str + ", accessibility=" + ((Object) charSequence2) + ", horizontalAlignment=" + this.horizontalAlignment + ", action=" + this.action + ", logger=" + this.logger + ", actionObserver=" + this.actionObserver + ")";
    }

    public /* synthetic */ TripsDialogButtonViewModel(CharSequence charSequence, DrawableResource.ResIdHolder resIdHolder, boolean z14, EnumC61882d enumC61882d, String str, CharSequence charSequence2, int i14, SDUITripsDialogButtonAction sDUITripsDialogButtonAction, AnalyticsLogger analyticsLogger, TripsDialogButtonActionObserver tripsDialogButtonActionObserver, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, resIdHolder, z14, enumC61882d, (i15 & 16) != 0 ? null : str, (i15 & 32) != 0 ? null : charSequence2, (i15 & 64) != 0 ? 8388611 : i14, sDUITripsDialogButtonAction, analyticsLogger, tripsDialogButtonActionObserver);
    }
}
