package com.expedia.bookings.sdui.extensions;

import a53.InterfaceC0275d;
import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIIconTheme;
import com.expedia.bookings.data.sdui.SDUIImage;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionUISPrimeAnalytics;
import com.expedia.bookings.data.sdui.SDUILayoutTheme;
import com.expedia.bookings.data.sdui.SDUILineOfBusinessDomain;
import com.expedia.bookings.data.sdui.SDUITripsBadge;
import com.expedia.bookings.data.sdui.SDUITripsBadgeTheme;
import com.expedia.bookings.data.sdui.SDUITripsEGDSBadge;
import com.expedia.bookings.data.sdui.SDUITripsEGDSBadgeTheme;
import com.expedia.bookings.data.sdui.SDUIViewWidth;
import com.expedia.bookings.data.sdui.trips.SDUIButton;
import com.expedia.bookings.data.sdui.trips.SDUICancelActivityAction;
import com.expedia.bookings.data.sdui.trips.SDUICancelAssuranceAction;
import com.expedia.bookings.data.sdui.trips.SDUICancelCarAction;
import com.expedia.bookings.data.sdui.trips.SDUICancelInsuranceAction;
import com.expedia.bookings.data.sdui.trips.SDUIDeleteTripAction;
import com.expedia.bookings.data.sdui.trips.SDUIEnrichedSecondary;
import com.expedia.bookings.data.sdui.trips.SDUIOpenMoveTripItemDrawerAction;
import com.expedia.bookings.data.sdui.trips.SDUISlimCardSubText;
import com.expedia.bookings.data.sdui.trips.SDUITripsCancellationAction;
import com.expedia.bookings.data.sdui.trips.SDUITripsCardState;
import com.expedia.bookings.data.sdui.trips.SDUITripsDialogButtonAction;
import com.expedia.bookings.data.sdui.trips.SDUITripsToggleStatus;
import com.expedia.bookings.data.sdui.trips.SDUIUnsaveTripItemAction;
import com.expedia.bookings.sdui.TripsEnrichedTextViewModel;
import com.expedia.bookings.sdui.TripsInviteButtonViewModel;
import com.expedia.bookings.sdui.TripsTextViewModel;
import com.expedia.bookings.sdui.dialog.TripsCancelActivityAction;
import com.expedia.bookings.sdui.dialog.TripsCancelCarAction;
import com.expedia.bookings.sdui.dialog.TripsCancelInsuranceAction;
import com.expedia.bookings.sdui.dialog.TripsCancellationAction;
import com.expedia.bookings.sdui.dialog.TripsCloseDialogAction;
import com.expedia.bookings.sdui.dialog.TripsDeleteTripAction;
import com.expedia.bookings.sdui.dialog.TripsDialogButtonAction;
import com.expedia.bookings.sdui.dialog.TripsOpenMoveTripItemDrawerAction;
import com.expedia.bookings.sdui.dialog.UnsaveTripItemAction;
import com.expedia.bookings.sdui.factory.EGClickListenerFactory;
import com.expedia.bookings.sdui.factory.TripsEmblemFactoryKt;
import e53.EnumC24123c;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l33.EnumC42950a;
import md0.vr0;
import o33.EnumC56956c;
import org.jetbrains.annotations.NotNull;
import q23.EnumC61882d;
import vb3.AbstractC77610d;
import x23.BadgeInfo;
import x23.EGDSBadgeInfo;
import x23.IconInfo;
import za2.ClientSideImpressionAnalytics;
import za2.UisPrimeClientSideAnalytics;

/* compiled from: TripsSDUIExtensions.kt */
@Metadata(m122959d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\u0010\u001a\u00020\u000f*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0014\u001a\u00020\u0013*\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015\u001a!\u0010\u001c\u001a\u00020\u001b*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010#\u001a\u0004\u0018\u00010\"*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010'\u001a\u0004\u0018\u00010&*\u00020%¢\u0006\u0004\b'\u0010(\u001a\u0011\u0010+\u001a\u00020**\u00020)¢\u0006\u0004\b+\u0010,\u001a\u0011\u0010/\u001a\u00020.*\u00020-¢\u0006\u0004\b/\u00100\u001a\u0019\u00103\u001a\u000202*\u0002012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b3\u00104\u001a\u0011\u00107\u001a\u000206*\u000205¢\u0006\u0004\b7\u00108¨\u00069"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIImage;", "Lcom/expedia/bookings/data/DrawableResource;", "toDrawableResource", "(Lcom/expedia/bookings/data/sdui/SDUIImage;)Lcom/expedia/bookings/data/DrawableResource;", "Lcom/expedia/bookings/data/sdui/SDUIViewWidth;", "Lq23/d;", "toEGButtonWidth", "(Lcom/expedia/bookings/data/sdui/SDUIViewWidth;)Lq23/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;", "Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonAction;", "toTripsDialogButtonAction", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;)Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonAction;", "Lcom/expedia/bookings/data/sdui/SDUITripsBadge;", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "resourceFinder", "Lx23/a;", "toBadge", "(Lcom/expedia/bookings/data/sdui/SDUITripsBadge;Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;)Lx23/a;", "Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadge;", "Lx23/b;", "toEGDSBadgeInfo", "(Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadge;Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;)Lx23/b;", "Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "clickListenerFactory", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "iconFactory", "Lcom/expedia/bookings/sdui/TripsInviteButtonViewModel;", "toTripsInviteButtonViewModel", "(Lcom/expedia/bookings/data/sdui/trips/SDUIButton;Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;)Lcom/expedia/bookings/sdui/TripsInviteButtonViewModel;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsPriceAlertToggle;", "drawableResIdHolderFactory", "Lcom/expedia/bookings/sdui/signal/TripsSignalProvider;", "signalProvider", "Lo33/a;", "toEGIconToggle", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsPriceAlertToggle;Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;Lcom/expedia/bookings/sdui/signal/TripsSignalProvider;)Lo33/a;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "Lza2/c;", "map", "(Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)Lza2/c;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardState;", "Lo33/c;", "toEGImageSlimCardState", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardState;)Lo33/c;", "Lcom/expedia/bookings/data/sdui/SDUIIconTheme;", "Ll33/a;", "toEGIconTheme", "(Lcom/expedia/bookings/data/sdui/SDUIIconTheme;)Ll33/a;", "Lcom/expedia/bookings/data/sdui/trips/SDUIEnrichedSecondary;", "La53/d;", "toEGTripsGraphicTextViewModel", "(Lcom/expedia/bookings/data/sdui/trips/SDUIEnrichedSecondary;Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;)La53/d;", "Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;", "Le53/c;", "toEGLayoutTheme", "(Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;)Le53/c;", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsSDUIExtensionsKt {

    /* compiled from: TripsSDUIExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;

        static {
            int[] iArr = new int[SDUIViewWidth.values().length];
            try {
                iArr[SDUIViewWidth.MATCH_PARENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SDUIViewWidth.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SDUITripsToggleStatus.values().length];
            try {
                iArr2[SDUITripsToggleStatus.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[SDUITripsToggleStatus.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SDUITripsToggleStatus.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[SDUITripsCardState.values().length];
            try {
                iArr3[SDUITripsCardState.SELECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[SDUITripsCardState.UNSELECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[SDUIIconTheme.values().length];
            try {
                iArr4[SDUIIconTheme.POSITIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr4[SDUIIconTheme.NEGATIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr4[SDUIIconTheme.EMPHASIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr4[SDUIIconTheme.DEFAULT.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[SDUIIconTheme.INVERSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[SDUIIconTheme.UNKNOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[SDUILayoutTheme.values().length];
            try {
                iArr5[SDUILayoutTheme.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr5[SDUILayoutTheme.ADAPTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr5[SDUILayoutTheme.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$4 = iArr5;
        }
    }

    public static final ClientSideImpressionAnalytics map(@NotNull SDUIImpressionAnalytics sDUIImpressionAnalytics) {
        Intrinsics.checkNotNullParameter(sDUIImpressionAnalytics, "<this>");
        SDUIImpressionUISPrimeAnalytics uisPrimeAnalytics = sDUIImpressionAnalytics.getUisPrimeAnalytics();
        if (uisPrimeAnalytics == null) {
            return null;
        }
        vr0.Companion companion = vr0.INSTANCE;
        String value = uisPrimeAnalytics.getEventType().getValue();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String upperCase = value.toUpperCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return new ClientSideImpressionAnalytics(companion.m161354b(upperCase), new UisPrimeClientSideAnalytics(uisPrimeAnalytics.getLinkName(), uisPrimeAnalytics.getReferrerId(), C41063f.m123527n()));
    }

    @NotNull
    public static final BadgeInfo toBadge(@NotNull SDUITripsBadge sDUITripsBadge, @NotNull ResourceFinder resourceFinder) {
        IconInfo iconInfo;
        Intrinsics.checkNotNullParameter(sDUITripsBadge, "<this>");
        Intrinsics.checkNotNullParameter(resourceFinder, "resourceFinder");
        String text = sDUITripsBadge.getText();
        if (text == null) {
            text = "";
        }
        String str = text;
        String accessibility = sDUITripsBadge.getAccessibility();
        SDUITripsBadgeTheme theme = sDUITripsBadge.getTheme();
        int styleResId = theme != null ? TripsEmblemFactoryKt.toStyleResId(theme) : 0;
        SDUIIcon icon = sDUITripsBadge.getIcon();
        if (icon != null) {
            Integer drawableResId = resourceFinder.getDrawableResId("icon__" + icon.getId());
            SDUIIconTheme theme2 = icon.getTheme();
            iconInfo = new IconInfo(drawableResId, Integer.valueOf(theme2 != null ? TripsEmblemFactoryKt.toColorResId(theme2) : 0));
        } else {
            iconInfo = null;
        }
        return new BadgeInfo(styleResId, null, iconInfo, str, accessibility, 2, null);
    }

    @NotNull
    public static final DrawableResource toDrawableResource(@NotNull SDUIImage sDUIImage) {
        Intrinsics.checkNotNullParameter(sDUIImage, "<this>");
        return new DrawableResource.UrlHolder(sDUIImage.getUrl(), sDUIImage.getDescription(), false, 4, null);
    }

    @NotNull
    public static final EnumC61882d toEGButtonWidth(@NotNull SDUIViewWidth sDUIViewWidth) {
        Intrinsics.checkNotNullParameter(sDUIViewWidth, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[sDUIViewWidth.ordinal()];
        if (i14 == 1) {
            return EnumC61882d.f246060d;
        }
        if (i14 == 2) {
            return EnumC61882d.f246061e;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final EGDSBadgeInfo toEGDSBadgeInfo(@NotNull SDUITripsEGDSBadge sDUITripsEGDSBadge, @NotNull ResourceFinder resourceFinder) {
        Intrinsics.checkNotNullParameter(sDUITripsEGDSBadge, "<this>");
        Intrinsics.checkNotNullParameter(resourceFinder, "resourceFinder");
        String text = sDUITripsEGDSBadge.getText();
        if (text == null) {
            text = "";
        }
        String accessibility = sDUITripsEGDSBadge.getAccessibility();
        SDUITripsEGDSBadgeTheme theme = sDUITripsEGDSBadge.getTheme();
        IconInfo iconInfo = null;
        AbstractC77610d eGDSBadgeType = theme != null ? TripsEmblemFactoryKt.toEGDSBadgeType(theme, TripsEmblemFactoryKt.toEGDSBadgeSize(sDUITripsEGDSBadge.getSize())) : null;
        SDUIIcon icon = sDUITripsEGDSBadge.getIcon();
        if (icon != null) {
            Integer drawableResId = resourceFinder.getDrawableResId("icon__" + icon.getId());
            SDUIIconTheme theme2 = icon.getTheme();
            iconInfo = new IconInfo(drawableResId, Integer.valueOf(theme2 != null ? TripsEmblemFactoryKt.toColorResId(theme2) : 0));
        }
        return new EGDSBadgeInfo(text, eGDSBadgeType, iconInfo, accessibility);
    }

    @NotNull
    public static final EnumC42950a toEGIconTheme(@NotNull SDUIIconTheme sDUIIconTheme) {
        Intrinsics.checkNotNullParameter(sDUIIconTheme, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$3[sDUIIconTheme.ordinal()]) {
            case 1:
                return EnumC42950a.f171224g;
            case 2:
                return EnumC42950a.f171223f;
            case 3:
                return EnumC42950a.f171222e;
            case 4:
                return EnumC42950a.f171221d;
            case 5:
                return EnumC42950a.f171225h;
            case 6:
                return EnumC42950a.f171226i;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final o33.EGIconToggle toEGIconToggle(@org.jetbrains.annotations.NotNull com.expedia.bookings.data.sdui.trips.SDUITripsPriceAlertToggle r9, @org.jetbrains.annotations.NotNull com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory r10, @org.jetbrains.annotations.NotNull com.expedia.bookings.sdui.signal.TripsSignalProvider r11) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "drawableResIdHolderFactory"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "signalProvider"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.expedia.bookings.data.sdui.trips.SDUITripsToggleStatus r0 = r9.getInitialStatus()
            int[] r1 = com.expedia.bookings.sdui.extensions.TripsSDUIExtensionsKt.WhenMappings.$EnumSwitchMapping$1
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L32
            r1 = 2
            if (r0 == r1) goto L2e
            r1 = 3
            if (r0 != r1) goto L28
            r6 = r2
            goto L35
        L28:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        L2e:
            o33.b r0 = o33.EnumC56955b.f225613f
        L30:
            r6 = r0
            goto L35
        L32:
            o33.b r0 = o33.EnumC56955b.f225612e
            goto L30
        L35:
            if (r6 == 0) goto L7b
            com.expedia.bookings.data.sdui.trips.SDUITripsCardIcon r0 = r9.getEnabledIcon()
            if (r0 == 0) goto L49
            com.expedia.bookings.data.sdui.SDUIIcon r0 = r0.getIcon()
            if (r0 == 0) goto L49
            com.expedia.bookings.data.DrawableResource$ResIdHolder r0 = r10.create(r0)
            r4 = r0
            goto L4a
        L49:
            r4 = r2
        L4a:
            com.expedia.bookings.data.sdui.trips.SDUITripsCardIcon r0 = r9.getDisabledIcon()
            if (r0 == 0) goto L5c
            com.expedia.bookings.data.sdui.SDUIIcon r0 = r0.getIcon()
            if (r0 == 0) goto L5c
            com.expedia.bookings.data.DrawableResource$ResIdHolder r10 = r10.create(r0)
            r5 = r10
            goto L5d
        L5c:
            r5 = r2
        L5d:
            com.expedia.bookings.data.sdui.trips.SDUITripsSignal r10 = r9.getSignal()
            if (r10 == 0) goto L69
            c53.x r10 = r11.registerSignal(r10)
            r8 = r10
            goto L6a
        L69:
            r8 = r2
        L6a:
            com.expedia.bookings.data.sdui.SDUIImpressionAnalytics r9 = r9.getImpressionAnalytics()
            if (r9 == 0) goto L74
            za2.c r2 = map(r9)
        L74:
            r7 = r2
            o33.a r3 = new o33.a
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
        L7b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.extensions.TripsSDUIExtensionsKt.toEGIconToggle(com.expedia.bookings.data.sdui.trips.SDUITripsPriceAlertToggle, com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory, com.expedia.bookings.sdui.signal.TripsSignalProvider):o33.a");
    }

    @NotNull
    public static final EnumC56956c toEGImageSlimCardState(@NotNull SDUITripsCardState sDUITripsCardState) {
        Intrinsics.checkNotNullParameter(sDUITripsCardState, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$2[sDUITripsCardState.ordinal()];
        if (i14 == 1) {
            return EnumC56956c.f225616d;
        }
        if (i14 == 2) {
            return EnumC56956c.f225617e;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final EnumC24123c toEGLayoutTheme(@NotNull SDUILayoutTheme sDUILayoutTheme) {
        Intrinsics.checkNotNullParameter(sDUILayoutTheme, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$4[sDUILayoutTheme.ordinal()];
        if (i14 == 1) {
            return EnumC24123c.f85171d;
        }
        if (i14 == 2) {
            return EnumC24123c.f85172e;
        }
        if (i14 == 3) {
            return EnumC24123c.f85173f;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final InterfaceC0275d toEGTripsGraphicTextViewModel(@NotNull SDUIEnrichedSecondary sDUIEnrichedSecondary, @NotNull DrawableResIdHolderFactory iconFactory) {
        Intrinsics.checkNotNullParameter(sDUIEnrichedSecondary, "<this>");
        Intrinsics.checkNotNullParameter(iconFactory, "iconFactory");
        String accessibility = sDUIEnrichedSecondary.getAccessibility();
        List<SDUISlimCardSubText> tripsText = sDUIEnrichedSecondary.getTripsText();
        ArrayList arrayList = null;
        if (tripsText != null) {
            List<SDUISlimCardSubText> list = tripsText;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            for (SDUISlimCardSubText sDUISlimCardSubText : list) {
                String header = sDUISlimCardSubText.getHeader();
                SDUIIcon icon = sDUISlimCardSubText.getIcon();
                arrayList2.add(new TripsTextViewModel(header, icon != null ? iconFactory.create(icon) : null, null));
            }
            arrayList = arrayList2;
        }
        return new TripsEnrichedTextViewModel(accessibility, arrayList);
    }

    @NotNull
    public static final TripsDialogButtonAction toTripsDialogButtonAction(SDUITripsDialogButtonAction sDUITripsDialogButtonAction) {
        if (sDUITripsDialogButtonAction instanceof SDUICancelCarAction) {
            SDUICancelCarAction sDUICancelCarAction = (SDUICancelCarAction) sDUITripsDialogButtonAction;
            return new TripsCancelCarAction(sDUICancelCarAction.getItem(), sDUICancelCarAction.getOrderLineNumbers());
        }
        if (sDUITripsDialogButtonAction instanceof SDUICancelInsuranceAction) {
            SDUICancelInsuranceAction sDUICancelInsuranceAction = (SDUICancelInsuranceAction) sDUITripsDialogButtonAction;
            return new TripsCancelInsuranceAction(sDUICancelInsuranceAction.getItem(), sDUICancelInsuranceAction.getOrderLineNumber());
        }
        if (sDUITripsDialogButtonAction instanceof SDUICancelAssuranceAction) {
            SDUICancelAssuranceAction sDUICancelAssuranceAction = (SDUICancelAssuranceAction) sDUITripsDialogButtonAction;
            return new TripsCancelInsuranceAction(sDUICancelAssuranceAction.getItem(), sDUICancelAssuranceAction.getOrderLineNumber());
        }
        if (sDUITripsDialogButtonAction instanceof SDUICancelActivityAction) {
            SDUICancelActivityAction sDUICancelActivityAction = (SDUICancelActivityAction) sDUITripsDialogButtonAction;
            return new TripsCancelActivityAction(sDUICancelActivityAction.getItem(), sDUICancelActivityAction.getOrderLineNumbers(), sDUICancelActivityAction.getOrderNumber());
        }
        if (sDUITripsDialogButtonAction instanceof SDUIDeleteTripAction) {
            return new TripsDeleteTripAction(((SDUIDeleteTripAction) sDUITripsDialogButtonAction).getOverview());
        }
        if (sDUITripsDialogButtonAction instanceof SDUIOpenMoveTripItemDrawerAction) {
            return new TripsOpenMoveTripItemDrawerAction(((SDUIOpenMoveTripItemDrawerAction) sDUITripsDialogButtonAction).getItem());
        }
        if (!(sDUITripsDialogButtonAction instanceof SDUIUnsaveTripItemAction)) {
            if (!(sDUITripsDialogButtonAction instanceof SDUITripsCancellationAction)) {
                return TripsCloseDialogAction.INSTANCE;
            }
            SDUITripsCancellationAction sDUITripsCancellationAction = (SDUITripsCancellationAction) sDUITripsDialogButtonAction;
            return new TripsCancellationAction(sDUITripsCancellationAction.getCancellationType().name(), sDUITripsCancellationAction.getItem(), sDUITripsCancellationAction.getCancellationAttributes());
        }
        SDUIUnsaveTripItemAction sDUIUnsaveTripItemAction = (SDUIUnsaveTripItemAction) sDUITripsDialogButtonAction;
        SDUILineOfBusinessDomain lineOfBusiness = sDUIUnsaveTripItemAction.getLineOfBusiness();
        String tripItemId = sDUIUnsaveTripItemAction.getTripItemId();
        String str = tripItemId == null ? "" : tripItemId;
        String tripViewId = sDUIUnsaveTripItemAction.getTripViewId();
        return new UnsaveTripItemAction(lineOfBusiness, tripViewId != null ? tripViewId : "", str, sDUIUnsaveTripItemAction.getFilter(), sDUIUnsaveTripItemAction.getEmitSignals(), sDUIUnsaveTripItemAction.getTripEntity());
    }

    @NotNull
    public static final TripsInviteButtonViewModel toTripsInviteButtonViewModel(@NotNull SDUIButton sDUIButton, @NotNull EGClickListenerFactory clickListenerFactory, @NotNull DrawableResIdHolderFactory iconFactory) {
        Intrinsics.checkNotNullParameter(sDUIButton, "<this>");
        Intrinsics.checkNotNullParameter(clickListenerFactory, "clickListenerFactory");
        Intrinsics.checkNotNullParameter(iconFactory, "iconFactory");
        String strValueOf = String.valueOf(sDUIButton.getButton().getPrimary());
        SDUIIcon icon = sDUIButton.getButton().getIcon();
        return new TripsInviteButtonViewModel(strValueOf, icon != null ? iconFactory.create(icon) : null, sDUIButton.getButton().getEnabled(), toEGButtonWidth(sDUIButton.getButton().getWidth()), null, sDUIButton.getButton().getAccessibilityLabel(), 17, clickListenerFactory.create(sDUIButton.getButton().getAction()));
    }
}
