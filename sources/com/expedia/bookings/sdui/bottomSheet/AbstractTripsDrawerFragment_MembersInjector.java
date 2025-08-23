package com.expedia.bookings.sdui.bottomSheet;

import androidx.view.C4095g1;
import com.expedia.bookings.androidcommon.util.ScreenDimensionProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import mr3.InterfaceC53110b;
import x43.InterfaceC81566e;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class AbstractTripsDrawerFragment_MembersInjector implements InterfaceC53110b<AbstractTripsDrawerFragment> {
    private final InterfaceC83974a<InterfaceC81566e> egToolbarRendererProvider;
    private final InterfaceC83974a<ScreenDimensionProvider> screenDimensionProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public AbstractTripsDrawerFragment_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<InterfaceC81566e> interfaceC83974a2, InterfaceC83974a<ScreenDimensionProvider> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.egToolbarRendererProvider = interfaceC83974a2;
        this.screenDimensionProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
    }

    public static InterfaceC53110b<AbstractTripsDrawerFragment> create(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<InterfaceC81566e> interfaceC83974a2, InterfaceC83974a<ScreenDimensionProvider> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        return new AbstractTripsDrawerFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static void injectEgToolbarRenderer(AbstractTripsDrawerFragment abstractTripsDrawerFragment, InterfaceC81566e interfaceC81566e) {
        abstractTripsDrawerFragment.egToolbarRenderer = interfaceC81566e;
    }

    public static void injectScreenDimensionProvider(AbstractTripsDrawerFragment abstractTripsDrawerFragment, ScreenDimensionProvider screenDimensionProvider) {
        abstractTripsDrawerFragment.screenDimensionProvider = screenDimensionProvider;
    }

    public static void injectTnLEvaluator(AbstractTripsDrawerFragment abstractTripsDrawerFragment, TnLEvaluator tnLEvaluator) {
        abstractTripsDrawerFragment.tnLEvaluator = tnLEvaluator;
    }

    public static void injectViewModelFactory(AbstractTripsDrawerFragment abstractTripsDrawerFragment, C4095g1.c cVar) {
        abstractTripsDrawerFragment.viewModelFactory = cVar;
    }

    public void injectMembers(AbstractTripsDrawerFragment abstractTripsDrawerFragment) {
        injectViewModelFactory(abstractTripsDrawerFragment, this.viewModelFactoryProvider.get());
        injectEgToolbarRenderer(abstractTripsDrawerFragment, this.egToolbarRendererProvider.get());
        injectScreenDimensionProvider(abstractTripsDrawerFragment, this.screenDimensionProvider.get());
        injectTnLEvaluator(abstractTripsDrawerFragment, this.tnLEvaluatorProvider.get());
    }
}
