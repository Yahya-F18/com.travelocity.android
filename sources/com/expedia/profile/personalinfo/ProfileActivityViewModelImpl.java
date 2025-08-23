package com.expedia.profile.personalinfo;

import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.androidcommon.snackbar.SnackbarEventProducer;
import com.expedia.bookings.androidcommon.snackbar.SnackbarSubject;
import com.expedia.profile.personalinfo.Event;
import com.expedia.profile.utils.PositionObserver;
import com.expedia.profile.utils.PositionProvider;
import com.expedia.profile.utils.ScreenLoaderFlowProvider;
import j23.AbstractC36062d;
import j23.C36070l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileActivityViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B]\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010 \u001a\u00020\u001a2\u0012\u0010\u001f\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001e\u0018\u00010\u001dH\u0016¢\u0006\u0004\b \u0010!R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010+R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010,R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010-R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010.R,\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001e\u0018\u00010\u001d0/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R \u00105\u001a\b\u0012\u0004\u0012\u0002040/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b6\u00103R \u00107\u001a\b\u0012\u0004\u0012\u00020\b0/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00101\u001a\u0004\b8\u00103R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0006098\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, m122960d2 = {"Lcom/expedia/profile/personalinfo/ProfileActivityViewModelImpl;", "Lcom/expedia/profile/personalinfo/ProfileActivityViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarEventProducer;", "Lj23/l;", "egcAdapter", "", "toolbarTitle", "", "recyclerViewSpacing", "Lcom/expedia/profile/personalinfo/EGCItemsFlowProvider;", "flowProvider", "Lcom/expedia/profile/personalinfo/EventSubscriber;", "eventSubscriber", "Lcom/expedia/profile/utils/ScreenLoaderFlowProvider;", "screenLoadFlowProvider", "Lcom/expedia/profile/personalinfo/EventHandler;", "eventHandler", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarSubject;", "snackbarSubject", "Lcom/expedia/profile/utils/PositionObserver;", "positionObserver", "Lcom/expedia/profile/utils/PositionProvider;", "positionProvider", "<init>", "(Lj23/l;Ljava/lang/String;ILcom/expedia/profile/personalinfo/EGCItemsFlowProvider;Lcom/expedia/profile/personalinfo/EventSubscriber;Lcom/expedia/profile/utils/ScreenLoaderFlowProvider;Lcom/expedia/profile/personalinfo/EventHandler;Lcom/expedia/bookings/androidcommon/snackbar/SnackbarSubject;Lcom/expedia/profile/utils/PositionObserver;Lcom/expedia/profile/utils/PositionProvider;)V", "", "getData", "()V", "", "Lj23/d;", "items", "setPosition", "(Ljava/util/List;)V", "Lj23/l;", "getEgcAdapter", "()Lj23/l;", "Ljava/lang/String;", "getToolbarTitle", "()Ljava/lang/String;", "I", "getRecyclerViewSpacing", "()I", "Lcom/expedia/profile/personalinfo/EventSubscriber;", "Lcom/expedia/profile/personalinfo/EventHandler;", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarSubject;", "Lcom/expedia/profile/utils/PositionProvider;", "Law3/i;", "egcItems", "Law3/i;", "getEgcItems", "()Law3/i;", "", "loadingFlow", "getLoadingFlow", "positionFlow", "getPositionFlow", "Law3/i0;", "getShowSnackbar", "()Law3/i0;", "showSnackbar", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileActivityViewModelImpl extends AbstractC4086d1 implements ProfileActivityViewModel, SnackbarEventProducer {
    public static final int $stable = 8;

    @NotNull
    private final C36070l egcAdapter;

    @NotNull
    private final InterfaceC5604i<List<AbstractC36062d<?>>> egcItems;

    @NotNull
    private final EventHandler eventHandler;

    @NotNull
    private final EventSubscriber eventSubscriber;

    @NotNull
    private final InterfaceC5604i<Boolean> loadingFlow;

    @NotNull
    private final InterfaceC5604i<Integer> positionFlow;

    @NotNull
    private final PositionProvider positionProvider;
    private final int recyclerViewSpacing;

    @NotNull
    private final SnackbarSubject snackbarSubject;

    @NotNull
    private final String toolbarTitle;

    public ProfileActivityViewModelImpl(@NotNull C36070l egcAdapter, @NotNull String toolbarTitle, int i14, @NotNull EGCItemsFlowProvider flowProvider, @NotNull EventSubscriber eventSubscriber, @NotNull ScreenLoaderFlowProvider screenLoadFlowProvider, @NotNull EventHandler eventHandler, @NotNull SnackbarSubject snackbarSubject, @NotNull PositionObserver positionObserver, @NotNull PositionProvider positionProvider) {
        Intrinsics.checkNotNullParameter(egcAdapter, "egcAdapter");
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(flowProvider, "flowProvider");
        Intrinsics.checkNotNullParameter(eventSubscriber, "eventSubscriber");
        Intrinsics.checkNotNullParameter(screenLoadFlowProvider, "screenLoadFlowProvider");
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        Intrinsics.checkNotNullParameter(snackbarSubject, "snackbarSubject");
        Intrinsics.checkNotNullParameter(positionObserver, "positionObserver");
        Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
        this.egcAdapter = egcAdapter;
        this.toolbarTitle = toolbarTitle;
        this.recyclerViewSpacing = i14;
        this.eventSubscriber = eventSubscriber;
        this.eventHandler = eventHandler;
        this.snackbarSubject = snackbarSubject;
        this.positionProvider = positionProvider;
        this.egcItems = flowProvider.getFlow();
        this.loadingFlow = screenLoadFlowProvider.getFlow();
        this.positionFlow = positionObserver.get();
    }

    @Override // com.expedia.profile.personalinfo.ProfileActivityViewModel
    public void getData() {
        this.eventSubscriber.subscribeToEvents();
        this.eventHandler.takeEvent(new Event.Native(LoadAction.INSTANCE));
    }

    @Override // com.expedia.profile.personalinfo.ProfileActivityViewModel
    @NotNull
    public C36070l getEgcAdapter() {
        return this.egcAdapter;
    }

    @Override // com.expedia.profile.personalinfo.ProfileActivityViewModel
    @NotNull
    public InterfaceC5604i<List<AbstractC36062d<?>>> getEgcItems() {
        return this.egcItems;
    }

    @Override // com.expedia.profile.personalinfo.ProfileActivityViewModel
    @NotNull
    public InterfaceC5604i<Boolean> getLoadingFlow() {
        return this.loadingFlow;
    }

    @Override // com.expedia.profile.personalinfo.ProfileActivityViewModel
    @NotNull
    public InterfaceC5604i<Integer> getPositionFlow() {
        return this.positionFlow;
    }

    @Override // com.expedia.profile.personalinfo.ProfileActivityViewModel
    public int getRecyclerViewSpacing() {
        return this.recyclerViewSpacing;
    }

    @Override // com.expedia.bookings.androidcommon.snackbar.SnackbarEventProducer
    @NotNull
    public InterfaceC5605i0<String> getShowSnackbar() {
        return this.snackbarSubject.getShowSnackbar();
    }

    @Override // com.expedia.profile.personalinfo.ProfileActivityViewModel
    @NotNull
    public String getToolbarTitle() {
        return this.toolbarTitle;
    }

    @Override // com.expedia.profile.personalinfo.ProfileActivityViewModel
    public void setPosition(List<? extends AbstractC36062d<?>> items) {
        int position;
        if (items == null || (position = this.positionProvider.getPosition(items)) == -1) {
            return;
        }
        this.eventHandler.takeEvent(new Event.Native(new PositionAction(position)));
    }
}
