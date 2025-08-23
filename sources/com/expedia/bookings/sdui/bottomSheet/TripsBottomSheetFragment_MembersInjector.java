package com.expedia.bookings.sdui.bottomSheet;

import androidx.view.C4095g1;
import com.expedia.bookings.androidcommon.utils.AccessibilityState;
import com.expedia.bookings.androidcommon.utils.HardwareKeyboardState;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class TripsBottomSheetFragment_MembersInjector implements InterfaceC53110b<TripsBottomSheetFragment> {
    private final InterfaceC83974a<AccessibilityState> accessibilityStateProvider;
    private final InterfaceC83974a<HardwareKeyboardState> hardwareKeyboardStateProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelProvider;

    public TripsBottomSheetFragment_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<AccessibilityState> interfaceC83974a3, InterfaceC83974a<HardwareKeyboardState> interfaceC83974a4) {
        this.viewModelProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.accessibilityStateProvider = interfaceC83974a3;
        this.hardwareKeyboardStateProvider = interfaceC83974a4;
    }

    public static InterfaceC53110b<TripsBottomSheetFragment> create(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<AccessibilityState> interfaceC83974a3, InterfaceC83974a<HardwareKeyboardState> interfaceC83974a4) {
        return new TripsBottomSheetFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static void injectAccessibilityState(TripsBottomSheetFragment tripsBottomSheetFragment, AccessibilityState accessibilityState) {
        tripsBottomSheetFragment.accessibilityState = accessibilityState;
    }

    public static void injectHardwareKeyboardState(TripsBottomSheetFragment tripsBottomSheetFragment, HardwareKeyboardState hardwareKeyboardState) {
        tripsBottomSheetFragment.hardwareKeyboardState = hardwareKeyboardState;
    }

    public static void injectStringSource(TripsBottomSheetFragment tripsBottomSheetFragment, StringSource stringSource) {
        tripsBottomSheetFragment.stringSource = stringSource;
    }

    public static void injectViewModelProvider(TripsBottomSheetFragment tripsBottomSheetFragment, C4095g1.c cVar) {
        tripsBottomSheetFragment.viewModelProvider = cVar;
    }

    public void injectMembers(TripsBottomSheetFragment tripsBottomSheetFragment) {
        injectViewModelProvider(tripsBottomSheetFragment, this.viewModelProvider.get());
        injectStringSource(tripsBottomSheetFragment, this.stringSourceProvider.get());
        injectAccessibilityState(tripsBottomSheetFragment, this.accessibilityStateProvider.get());
        injectHardwareKeyboardState(tripsBottomSheetFragment, this.hardwareKeyboardStateProvider.get());
    }
}
