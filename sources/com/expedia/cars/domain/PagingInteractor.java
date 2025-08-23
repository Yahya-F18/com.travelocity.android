package com.expedia.cars.domain;

import com.expedia.bookings.utils.SubjectInteractor;
import com.expedia.cars.domain.PagingInteractor.Parameters;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p401l7.C43173k0;
import p401l7.C43175l0;

/* compiled from: Interactor.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0005:\u0001\tB\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/cars/domain/PagingInteractor;", "Lcom/expedia/cars/domain/PagingInteractor$Parameters;", "P", "", "T", "Lcom/expedia/bookings/utils/SubjectInteractor;", "Ll7/l0;", "<init>", "()V", "Parameters", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class PagingInteractor<P extends Parameters<T>, T> extends SubjectInteractor<P, C43175l0<T>> {
    public static final int $stable = 0;

    /* compiled from: Interactor.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001R\u0014\u0010\u0006\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/cars/domain/PagingInteractor$Parameters;", "", "T", "Ll7/k0;", "getPagingConfig", "()Ll7/k0;", "pagingConfig", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Parameters<T> {
        @NotNull
        C43173k0 getPagingConfig();
    }
}
