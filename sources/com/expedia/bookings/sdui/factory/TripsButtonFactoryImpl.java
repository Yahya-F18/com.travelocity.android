package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIButtonType;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.trips.SDUIButton;
import com.expedia.bookings.sdui.TripsEGButtonViewModel;
import com.expedia.bookings.sdui.extensions.TripsSDUIExtensionsKt;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import q23.EnumC61882d;
import q23.InterfaceViewOnClickListenerC61881c;

/* compiled from: TripsButtonFactory.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsButtonFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsButtonFactory;", "Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "clickListenerFactory", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "iconFactory", "<init>", "(Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "sduiButton", "Lj23/d;", "Lq23/c;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUIButton;)Lj23/d;", "Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsButtonFactoryImpl implements TripsButtonFactory {
    public static final int $stable = 8;

    @NotNull
    private final EGClickListenerFactory clickListenerFactory;

    @NotNull
    private final DrawableResIdHolderFactory iconFactory;

    /* compiled from: TripsButtonFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SDUIButtonType.values().length];
            try {
                iArr[SDUIButtonType.PRIMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SDUIButtonType.SECONDARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SDUIButtonType.TERTIARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SDUIButtonType.OVERLAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TripsButtonFactoryImpl(@NotNull EGClickListenerFactory clickListenerFactory, @NotNull DrawableResIdHolderFactory iconFactory) {
        Intrinsics.checkNotNullParameter(clickListenerFactory, "clickListenerFactory");
        Intrinsics.checkNotNullParameter(iconFactory, "iconFactory");
        this.clickListenerFactory = clickListenerFactory;
        this.iconFactory = iconFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsButtonFactory
    @NotNull
    public AbstractC36062d<InterfaceViewOnClickListenerC61881c> create(@NotNull SDUIButton sduiButton) {
        Intrinsics.checkNotNullParameter(sduiButton, "sduiButton");
        String primary = sduiButton.getButton().getPrimary();
        if (primary == null) {
            primary = "";
        }
        String str = primary;
        SDUIIcon icon = sduiButton.getButton().getIcon();
        DrawableResource.ResIdHolder resIdHolderCreate = icon != null ? this.iconFactory.create(icon) : null;
        boolean enabled = sduiButton.getButton().getEnabled();
        EnumC61882d eGButtonWidth = TripsSDUIExtensionsKt.toEGButtonWidth(sduiButton.getButton().getWidth());
        Double grow = sduiButton.getGrow();
        Float fValueOf = grow != null ? Float.valueOf((float) grow.doubleValue()) : null;
        TripsEGButtonViewModel tripsEGButtonViewModel = new TripsEGButtonViewModel(str, resIdHolderCreate, enabled, eGButtonWidth, null, sduiButton.getButton().getAccessibilityLabel(), 0, fValueOf, this.clickListenerFactory.create(sduiButton.getButton().getAction()), 80, null);
        int i14 = WhenMappings.$EnumSwitchMapping$0[sduiButton.getButtonType().ordinal()];
        if (i14 == 1) {
            return new AbstractC36062d.PrimaryButton(tripsEGButtonViewModel);
        }
        if (i14 == 2) {
            return new AbstractC36062d.SecondaryButton(tripsEGButtonViewModel);
        }
        if (i14 == 3) {
            return new AbstractC36062d.TertiaryButton(tripsEGButtonViewModel);
        }
        if (i14 == 4) {
            return new AbstractC36062d.OverlayButton(tripsEGButtonViewModel);
        }
        throw new NoWhenBranchMatchedException();
    }
}
