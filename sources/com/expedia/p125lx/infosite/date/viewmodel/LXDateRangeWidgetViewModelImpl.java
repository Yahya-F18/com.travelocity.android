package com.expedia.p125lx.infosite.date.viewmodel;

import com.expedia.p125lx.infosite.date.viewmodel.LXDateRangeWidgetViewModel;
import com.expedia.p125lx.tracking.LXInfositeTrackingSource;
import java.util.Iterator;
import java.util.List;
import ke.Date;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import sk.AndroidActivityDetailsActivityInfoQuery;
import vt3.C78332b;
import xs3.C83961b;
import zs3.InterfaceC88517g;

/* compiled from: LXDateRangeWidgetViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R1\u0010\u0015\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006 \u0014*\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00130\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R(\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\b0\b0\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R(\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\f0\f0\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R(\u0010\u001d\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\f0\f0\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018R(\u0010 \u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u001f0\u001f0\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018R\u001a\u0010#\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lcom/expedia/lx/infosite/date/viewmodel/LXDateRangeWidgetViewModelImpl;", "Lcom/expedia/lx/infosite/date/viewmodel/LXDateRangeWidgetViewModel;", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "lxInfositeTracking", "<init>", "(Lcom/expedia/lx/tracking/LXInfositeTrackingSource;)V", "Lsk/i$c;", "availability", "", "setUpDateButton", "(Lsk/i$c;)V", "Lke/z;", "Lorg/joda/time/LocalDate;", "toLocalDate", "(Lke/z;)Lorg/joda/time/LocalDate;", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "getLxInfositeTracking", "()Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "Lvt3/b;", "", "kotlin.jvm.PlatformType", "availabilityStream", "Lvt3/b;", "getAvailabilityStream", "()Lvt3/b;", "selectFirstAvailableDateStream", "getSelectFirstAvailableDateStream", "buildOffersStream", "getBuildOffersStream", "updateDateRangeStream", "getUpdateDateRangeStream", "Lcom/expedia/lx/infosite/date/viewmodel/LXDateButtonViewModel;", "dateButtonViewModelStream", "getDateButtonViewModelStream", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXDateRangeWidgetViewModelImpl implements LXDateRangeWidgetViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<List<AndroidActivityDetailsActivityInfoQuery.Availability>> availabilityStream;

    @NotNull
    private final C78332b<LocalDate> buildOffersStream;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<LXDateButtonViewModel> dateButtonViewModelStream;

    @NotNull
    private final LXInfositeTrackingSource lxInfositeTracking;

    @NotNull
    private final C78332b<Unit> selectFirstAvailableDateStream;

    @NotNull
    private final C78332b<LocalDate> updateDateRangeStream;

    public LXDateRangeWidgetViewModelImpl(@NotNull LXInfositeTrackingSource lxInfositeTracking) {
        Intrinsics.checkNotNullParameter(lxInfositeTracking, "lxInfositeTracking");
        this.lxInfositeTracking = lxInfositeTracking;
        C78332b<List<AndroidActivityDetailsActivityInfoQuery.Availability>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.availabilityStream = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.selectFirstAvailableDateStream = c78332bM246056c2;
        C78332b<LocalDate> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.buildOffersStream = c78332bM246056c3;
        C78332b<LocalDate> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.updateDateRangeStream = c78332bM246056c4;
        C78332b<LXDateButtonViewModel> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.dateButtonViewModelStream = c78332bM246056c5;
        this.compositeDisposable = new C83961b();
        getCompositeDisposable().mo25118a(c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.date.viewmodel.LXDateRangeWidgetViewModelImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(List<AndroidActivityDetailsActivityInfoQuery.Availability> list) {
                Intrinsics.m123812g(list);
                LXDateRangeWidgetViewModelImpl lXDateRangeWidgetViewModelImpl = LXDateRangeWidgetViewModelImpl.this;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    lXDateRangeWidgetViewModelImpl.setUpDateButton((AndroidActivityDetailsActivityInfoQuery.Availability) it.next());
                }
                LXDateRangeWidgetViewModelImpl.this.getSelectFirstAvailableDateStream().onNext(Unit.f159932a);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpDateButton(AndroidActivityDetailsActivityInfoQuery.Availability availability) {
        LXDateButtonViewModel lXDateButtonViewModel = new LXDateButtonViewModel();
        getDateButtonViewModelStream().onNext(lXDateButtonViewModel);
        lXDateButtonViewModel.getDateInfoStream().onNext(new Pair<>(toLocalDate(availability.getDate().getDate()), Boolean.valueOf(availability.getIsAvailable())));
        lXDateButtonViewModel.getSelectedDateStream().subscribe(getUpdateDateRangeStream());
    }

    private final LocalDate toLocalDate(Date date) {
        return new LocalDate(date.getYear(), date.getMonth(), date.getDay());
    }

    @Override // com.expedia.p125lx.infosite.date.viewmodel.LXDateRangeWidgetViewModel
    public void cleanUp() {
        LXDateRangeWidgetViewModel.DefaultImpls.cleanUp(this);
    }

    @NotNull
    public final C78332b<List<AndroidActivityDetailsActivityInfoQuery.Availability>> getAvailabilityStream() {
        return this.availabilityStream;
    }

    @Override // com.expedia.p125lx.infosite.date.viewmodel.LXDateRangeWidgetViewModel
    @NotNull
    public C78332b<LocalDate> getBuildOffersStream() {
        return this.buildOffersStream;
    }

    @Override // com.expedia.p125lx.infosite.date.viewmodel.LXDateRangeWidgetViewModel
    @NotNull
    public C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.p125lx.infosite.date.viewmodel.LXDateRangeWidgetViewModel
    @NotNull
    public C78332b<LXDateButtonViewModel> getDateButtonViewModelStream() {
        return this.dateButtonViewModelStream;
    }

    @Override // com.expedia.p125lx.infosite.date.viewmodel.LXDateRangeWidgetViewModel
    @NotNull
    public LXInfositeTrackingSource getLxInfositeTracking() {
        return this.lxInfositeTracking;
    }

    @Override // com.expedia.p125lx.infosite.date.viewmodel.LXDateRangeWidgetViewModel
    @NotNull
    public C78332b<Unit> getSelectFirstAvailableDateStream() {
        return this.selectFirstAvailableDateStream;
    }

    @Override // com.expedia.p125lx.infosite.date.viewmodel.LXDateRangeWidgetViewModel
    @NotNull
    public Unit getTrackDateChange() {
        return LXDateRangeWidgetViewModel.DefaultImpls.getTrackDateChange(this);
    }

    @Override // com.expedia.p125lx.infosite.date.viewmodel.LXDateRangeWidgetViewModel
    @NotNull
    public C78332b<LocalDate> getUpdateDateRangeStream() {
        return this.updateDateRangeStream;
    }
}
