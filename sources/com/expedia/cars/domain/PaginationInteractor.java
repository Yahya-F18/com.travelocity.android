package com.expedia.cars.domain;

import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5617o0;
import com.expedia.bookings.utils.InvokeStatus;
import com.expedia.cars.domain.PaginationInteractor.Parameters;
import com.expedia.cars.network.search.CarPagingSource;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p401l7.C43173k0;
import p401l7.C43175l0;
import xv3.C84060e1;
import xv3.C84107p0;
import zv3.EnumC88742a;

/* compiled from: Interactor.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u0001*\b\b\u0001\u0010\u0004*\u00020\u0003*\u0004\b\u0002\u0010\u00052\u00020\u0003:\u0001\"B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\f2\u0006\u0010\b\u001a\u00028\u0000H&¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R&\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\f0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R#\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00160\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR#\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u001b0\u00158\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u0014\u0010!\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, m122960d2 = {"Lcom/expedia/cars/domain/PaginationInteractor;", "Lcom/expedia/cars/domain/PaginationInteractor$Parameters;", "P", "", "T", "R", "<init>", "()V", Navigation.CAR_SEARCH_PARAMS, "", "invoke", "(Lcom/expedia/cars/domain/PaginationInteractor$Parameters;)V", "Lcom/expedia/cars/network/search/CarPagingSource;", "doWork", "(Lcom/expedia/cars/domain/PaginationInteractor$Parameters;)Lcom/expedia/cars/network/search/CarPagingSource;", "Law3/d0;", "paramState", "Law3/d0;", "Law3/i0;", "sharedPagingSourceFlow", "Law3/i0;", "Law3/i;", "Ll7/l0;", "pagingFlow", "Law3/i;", "getPagingFlow", "()Law3/i;", "Lcom/expedia/bookings/utils/InvokeStatus;", "responseFlow", "getResponseFlow", "Ll7/k0;", "getPagingConfig", "()Ll7/k0;", "pagingConfig", "Parameters", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public abstract class PaginationInteractor<P extends Parameters<T>, T, R> {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5604i<C43175l0<T>> pagingFlow;

    @NotNull
    private final InterfaceC5595d0<P> paramState;

    @NotNull
    private final InterfaceC5604i<InvokeStatus<R>> responseFlow;

    @NotNull
    private final InterfaceC5605i0<CarPagingSource<T, R>> sharedPagingSourceFlow;

    /* compiled from: Interactor.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\bf\u0018\u0000*\b\b\u0003\u0010\u0001*\u00020\u00022\u00020\u0002¨\u0006\u0003"}, m122960d2 = {"Lcom/expedia/cars/domain/PaginationInteractor$Parameters;", "T", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Parameters<T> {
    }

    public PaginationInteractor() {
        InterfaceC5595d0<P> interfaceC5595d0M25714a = C5609k0.m25714a(1, 1, EnumC88742a.f367005e);
        this.paramState = interfaceC5595d0M25714a;
        InterfaceC5605i0<CarPagingSource<T, R>> interfaceC5605i0M25677a0 = C5608k.m25677a0(C5608k.m25697k0(interfaceC5595d0M25714a, new PaginationInteractor$sharedPagingSourceFlow$1(this, null)), C84107p0.m264714a(C84060e1.m264495b()), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 0L, 0L, 3, null), 1);
        this.sharedPagingSourceFlow = interfaceC5605i0M25677a0;
        this.pagingFlow = C5608k.m25697k0(interfaceC5605i0M25677a0, new PaginationInteractor$special$$inlined$flatMapLatest$1(null, this));
        this.responseFlow = C5608k.m25688g(C5608k.m25697k0(interfaceC5605i0M25677a0, new PaginationInteractor$responseFlow$1(null)), new PaginationInteractor$responseFlow$2(null));
    }

    @NotNull
    public abstract CarPagingSource<T, R> doWork(@NotNull P params);

    @NotNull
    public abstract C43173k0 getPagingConfig();

    @NotNull
    public final InterfaceC5604i<C43175l0<T>> getPagingFlow() {
        return this.pagingFlow;
    }

    @NotNull
    public final InterfaceC5604i<InvokeStatus<R>> getResponseFlow() {
        return this.responseFlow;
    }

    public final void invoke(@NotNull P params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.paramState.mo25601h(params);
    }
}
