package com.expedia.packages.udp.interaction;

import bb2.InterfaceC6298b;
import bb2.InterfaceC6299c;
import kb2.TripsViewData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageInteraction.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/packages/udp/interaction/PackageInteraction;", "", "<init>", "()V", "SaveTripItemLoadingState", "SaveTripItemResponse", "Lcom/expedia/packages/udp/interaction/PackageInteraction$SaveTripItemLoadingState;", "Lcom/expedia/packages/udp/interaction/PackageInteraction$SaveTripItemResponse;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class PackageInteraction {
    public static final int $stable = 0;

    /* compiled from: PackageInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\u0004\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/packages/udp/interaction/PackageInteraction$SaveTripItemLoadingState;", "Lcom/expedia/packages/udp/interaction/PackageInteraction;", "Lbb2/b;", "", "isLoading", "<init>", "(Z)V", "Z", "()Z", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SaveTripItemLoadingState extends PackageInteraction implements InterfaceC6298b {
        public static final int $stable = 0;
        private final boolean isLoading;

        public SaveTripItemLoadingState(boolean z14) {
            super(null);
            this.isLoading = z14;
        }

        @Override // bb2.InterfaceC6298b
        /* renamed from: isLoading, reason: from getter */
        public boolean getIsLoading() {
            return this.isLoading;
        }
    }

    /* compiled from: PackageInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/packages/udp/interaction/PackageInteraction$SaveTripItemResponse;", "Lcom/expedia/packages/udp/interaction/PackageInteraction;", "Lbb2/c;", "Lkb2/k2;", "tripsViewData", "<init>", "(Lkb2/k2;)V", "Lkb2/k2;", "getTripsViewData", "()Lkb2/k2;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SaveTripItemResponse extends PackageInteraction implements InterfaceC6299c {
        public static final int $stable = TripsViewData.f151558e;

        @NotNull
        private final TripsViewData tripsViewData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SaveTripItemResponse(@NotNull TripsViewData tripsViewData) {
            super(null);
            Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
            this.tripsViewData = tripsViewData;
        }

        @Override // bb2.InterfaceC6299c
        @NotNull
        public TripsViewData getTripsViewData() {
            return this.tripsViewData;
        }
    }

    public /* synthetic */ PackageInteraction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PackageInteraction() {
    }
}
