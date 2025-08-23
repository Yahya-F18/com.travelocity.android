package com.expedia.bookings.home;

import com.expedia.bookings.androidcommon.template.block.BlockInfoFactory;
import com.expedia.bookings.androidcommon.template.block.BlockSource;
import com.expedia.bookings.data.template.BlockType;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.template.TemplateRepo;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HomeScreenViewModelImpl_Factory implements InterfaceC86007c<HomeScreenViewModelImpl> {
    private final InterfaceC83974a<BlockInfoFactory> blockInfoFactoryProvider;
    private final InterfaceC83974a<Map<BlockType, BlockSource<?>>> mapProvider;
    private final InterfaceC83974a<TemplateRepo> templateRepoProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public HomeScreenViewModelImpl_Factory(InterfaceC83974a<TemplateRepo> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<Map<BlockType, BlockSource<?>>> interfaceC83974a3, InterfaceC83974a<BlockInfoFactory> interfaceC83974a4, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a5) {
        this.templateRepoProvider = interfaceC83974a;
        this.userStateProvider = interfaceC83974a2;
        this.mapProvider = interfaceC83974a3;
        this.blockInfoFactoryProvider = interfaceC83974a4;
        this.userLoginStateChangeListenerProvider = interfaceC83974a5;
    }

    public static HomeScreenViewModelImpl_Factory create(InterfaceC83974a<TemplateRepo> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<Map<BlockType, BlockSource<?>>> interfaceC83974a3, InterfaceC83974a<BlockInfoFactory> interfaceC83974a4, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a5) {
        return new HomeScreenViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static HomeScreenViewModelImpl newInstance(TemplateRepo templateRepo, UserState userState, Map<BlockType, BlockSource<?>> map, BlockInfoFactory blockInfoFactory, UserLoginStateChangeListener userLoginStateChangeListener) {
        return new HomeScreenViewModelImpl(templateRepo, userState, map, blockInfoFactory, userLoginStateChangeListener);
    }

    @Override // xt3.InterfaceC83974a
    public HomeScreenViewModelImpl get() {
        return newInstance(this.templateRepoProvider.get(), this.userStateProvider.get(), this.mapProvider.get(), this.blockInfoFactoryProvider.get(), this.userLoginStateChangeListenerProvider.get());
    }
}
