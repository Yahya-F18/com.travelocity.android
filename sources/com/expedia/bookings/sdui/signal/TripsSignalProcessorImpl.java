package com.expedia.bookings.sdui.signal;

import b53.InterfaceC6057n;
import com.expedia.bookings.androidcommon.egcomponents.TypographyViewModel;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import com.expedia.bookings.data.sdui.trips.SDUITripsBottomMenu;
import com.expedia.bookings.data.sdui.trips.SDUITripsMenuItem;
import com.expedia.bookings.data.sdui.trips.SDUITripsSignal;
import com.expedia.bookings.data.sdui.trips.SDUITripsToggleStatus;
import com.expedia.bookings.sdui.TripsImageSlimCardViewModel;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.EnumC7533b0;
import kotlin.EnumC7537d0;
import kotlin.InterfaceC7548m;
import kotlin.InterfaceC7561z;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Signal;
import kotlin.SignalEvent;
import kotlin.SignalPair;
import kotlin.SignalStringValue;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import o33.EGIconToggle;
import o33.EnumC56955b;
import o33.InterfaceViewOnClickListenerC56959f;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSignalProcessor.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\nJ\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ3\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\n¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/sdui/signal/TripsSignalProcessorImpl;", "Lcom/expedia/bookings/sdui/signal/TripsSignalProcessor;", "<init>", "()V", "Lc53/y;", "signalEvent", "", "Lj23/d;", "items", "processUpdateSignal", "(Lc53/y;Ljava/util/List;)Ljava/util/List;", "Lj23/d$l1;", "item", "processTypographyUpdateSignal", "(Lc53/y;Lj23/d$l1;)Lj23/d$l1;", "Lj23/d$l;", "processImageSlimCardUpdateSignal", "(Lc53/y;Lj23/d$l;)Lj23/d$l;", "Lo33/a;", "toggle", "processPriceAlertToggle", "(Lc53/y;Lo33/a;)Lo33/a;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem;", "menuItem", "processMenuItem", "(Lc53/y;Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem;", "processRemoveSignal", "", "Lc53/m;", "asSignalListener", "(Ljava/lang/Object;)Lc53/m;", "process", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsSignalProcessorImpl implements TripsSignalProcessor {
    public static final int $stable = 0;

    /* compiled from: TripsSignalProcessor.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC7537d0.values().length];
            try {
                iArr[EnumC7537d0.f38850d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7537d0.f38851e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final InterfaceC7548m asSignalListener(Object obj) {
        if (obj instanceof InterfaceC7548m) {
            return (InterfaceC7548m) obj;
        }
        return null;
    }

    private final AbstractC36062d.EGImageSlimCard processImageSlimCardUpdateSignal(SignalEvent signalEvent, AbstractC36062d.EGImageSlimCard item) {
        InterfaceViewOnClickListenerC56959f interfaceViewOnClickListenerC56959fMo107865b = item.mo107865b();
        if (!(interfaceViewOnClickListenerC56959fMo107865b instanceof TripsImageSlimCardViewModel)) {
            return item;
        }
        TripsImageSlimCardViewModel tripsImageSlimCardViewModel = (TripsImageSlimCardViewModel) interfaceViewOnClickListenerC56959fMo107865b;
        EGIconToggle priceAlertToggle = tripsImageSlimCardViewModel.getPriceAlertToggle();
        EGIconToggle eGIconToggleProcessPriceAlertToggle = priceAlertToggle != null ? processPriceAlertToggle(signalEvent, priceAlertToggle) : null;
        SDUITripsAction cardIconAction = tripsImageSlimCardViewModel.getCardIconAction();
        if (cardIconAction instanceof SDUITripsAction.OpenMenuAction) {
            SDUITripsAction.OpenMenuAction openMenuAction = (SDUITripsAction.OpenMenuAction) cardIconAction;
            SDUITripsBottomMenu bottomMenu = openMenuAction.getBottomMenu();
            List<SDUITripsMenuItem> items = bottomMenu.getItems();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(items, 10));
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                arrayList.add(processMenuItem(signalEvent, (SDUITripsMenuItem) it.next()));
            }
            cardIconAction = SDUITripsAction.OpenMenuAction.copy$default(openMenuAction, null, false, SDUITripsBottomMenu.copy$default(bottomMenu, arrayList, null, 2, null), 3, null);
        }
        return item.m107899c(TripsImageSlimCardViewModel.copy$default(tripsImageSlimCardViewModel, null, null, null, null, null, null, null, null, null, null, null, eGIconToggleProcessPriceAlertToggle, null, null, cardIconAction, null, null, null, null, null, null, 2078719, null));
    }

    private final SDUITripsMenuItem processMenuItem(SignalEvent signalEvent, SDUITripsMenuItem menuItem) {
        SDUITripsMenuItem.TripsMenuItemToggle tripsMenuItemToggleCopy$default;
        SDUITripsToggleStatus sDUITripsToggleStatusFromString;
        if (menuItem instanceof SDUITripsMenuItem.TripsMenuItemToggle) {
            Signal signal = signalEvent.getSignal();
            SDUITripsMenuItem.TripsMenuItemToggle tripsMenuItemToggle = (SDUITripsMenuItem.TripsMenuItemToggle) menuItem;
            SDUITripsSignal signal2 = tripsMenuItemToggle.getSignal();
            Object obj = null;
            if (Intrinsics.m123810e(signal, signal2 != null ? SignalExtKt.toSignal(signal2) : null)) {
                Iterator<T> it = signalEvent.m31542b().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((SignalPair) next).getKey() == EnumC7533b0.f38843f) {
                        obj = next;
                        break;
                    }
                }
                SignalPair signalPair = (SignalPair) obj;
                if (signalPair != null) {
                    InterfaceC7561z value = signalPair.getValue();
                    if (!(value instanceof SignalStringValue) || (sDUITripsToggleStatusFromString = SDUITripsToggleStatus.INSTANCE.fromString(((SignalStringValue) value).getText())) == null || (tripsMenuItemToggleCopy$default = SDUITripsMenuItem.TripsMenuItemToggle.copy$default(tripsMenuItemToggle, sDUITripsToggleStatusFromString, null, null, null, 14, null)) == null) {
                        tripsMenuItemToggleCopy$default = tripsMenuItemToggle;
                    }
                    if (tripsMenuItemToggleCopy$default != null) {
                        return tripsMenuItemToggleCopy$default;
                    }
                }
                return tripsMenuItemToggle;
            }
        }
        return menuItem;
    }

    private final EGIconToggle processPriceAlertToggle(SignalEvent signalEvent, EGIconToggle toggle) {
        Object next;
        EnumC56955b enumC56955bM177587a;
        if (Intrinsics.m123810e(signalEvent.getSignal(), toggle.getSignal())) {
            Iterator<T> it = signalEvent.m31542b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((SignalPair) next).getKey() == EnumC7533b0.f38843f) {
                    break;
                }
            }
            SignalPair signalPair = (SignalPair) next;
            if (signalPair != null) {
                InterfaceC7561z value = signalPair.getValue();
                if ((value instanceof SignalStringValue) && (enumC56955bM177587a = EnumC56955b.INSTANCE.m177587a(((SignalStringValue) value).getText())) != null) {
                    EGIconToggle eGIconToggleM177581b = EGIconToggle.m177581b(toggle, null, null, enumC56955bM177587a, null, null, 27, null);
                    return eGIconToggleM177581b == null ? toggle : eGIconToggleM177581b;
                }
            }
        }
        return toggle;
    }

    private final List<AbstractC36062d<?>> processRemoveSignal(SignalEvent signalEvent, List<? extends AbstractC36062d<?>> items) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            Signal signal = signalEvent.getSignal();
            InterfaceC7548m interfaceC7548mAsSignalListener = asSignalListener(((AbstractC36062d) obj).mo107865b());
            if (!Intrinsics.m123810e(signal, interfaceC7548mAsSignalListener != null ? interfaceC7548mAsSignalListener.getSignal() : null)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final AbstractC36062d.Typography processTypographyUpdateSignal(SignalEvent signalEvent, AbstractC36062d.Typography item) {
        Object next;
        Signal signal = signalEvent.getSignal();
        InterfaceC7548m interfaceC7548mAsSignalListener = asSignalListener(item.mo107865b());
        if (Intrinsics.m123810e(signal, interfaceC7548mAsSignalListener != null ? interfaceC7548mAsSignalListener.getSignal() : null)) {
            InterfaceC6057n interfaceC6057nMo107865b = item.mo107865b();
            if (interfaceC6057nMo107865b instanceof TypographyViewModel) {
                Iterator<T> it = signalEvent.m31542b().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (C41405k.m130398A(((SignalPair) next).getKey().name(), ((TypographyViewModel) interfaceC6057nMo107865b).getTag(), true)) {
                        break;
                    }
                }
                SignalPair signalPair = (SignalPair) next;
                InterfaceC7561z value = signalPair != null ? signalPair.getValue() : null;
                if (value != null) {
                    if (!(value instanceof SignalStringValue)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    AbstractC36062d.Typography typographyM107902c = item.m107902c(TypographyViewModel.copy$default((TypographyViewModel) interfaceC6057nMo107865b, null, ((SignalStringValue) value).getText(), null, null, null, null, null, null, 253, null));
                    if (typographyM107902c != null) {
                        return typographyM107902c;
                    }
                }
            }
        }
        return item;
    }

    private final List<AbstractC36062d<?>> processUpdateSignal(SignalEvent signalEvent, List<? extends AbstractC36062d<?>> items) {
        List<? extends AbstractC36062d<?>> list = items;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (Object objProcessImageSlimCardUpdateSignal : list) {
            if (objProcessImageSlimCardUpdateSignal instanceof AbstractC36062d.Typography) {
                objProcessImageSlimCardUpdateSignal = processTypographyUpdateSignal(signalEvent, (AbstractC36062d.Typography) objProcessImageSlimCardUpdateSignal);
            } else if (objProcessImageSlimCardUpdateSignal instanceof AbstractC36062d.EGImageSlimCard) {
                objProcessImageSlimCardUpdateSignal = processImageSlimCardUpdateSignal(signalEvent, (AbstractC36062d.EGImageSlimCard) objProcessImageSlimCardUpdateSignal);
            }
            arrayList.add(objProcessImageSlimCardUpdateSignal);
        }
        return arrayList;
    }

    @Override // com.expedia.bookings.sdui.signal.TripsSignalProcessor
    @NotNull
    public List<AbstractC36062d<?>> process(@NotNull SignalEvent signalEvent, @NotNull List<? extends AbstractC36062d<?>> items) {
        Intrinsics.checkNotNullParameter(signalEvent, "signalEvent");
        Intrinsics.checkNotNullParameter(items, "items");
        int i14 = WhenMappings.$EnumSwitchMapping$0[signalEvent.getSignal().getType().ordinal()];
        if (i14 == 1) {
            return processUpdateSignal(signalEvent, items);
        }
        if (i14 == 2) {
            return processRemoveSignal(signalEvent, items);
        }
        throw new NoWhenBranchMatchedException();
    }
}
