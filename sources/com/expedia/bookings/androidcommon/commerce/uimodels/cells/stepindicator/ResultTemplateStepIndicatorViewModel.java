package com.expedia.bookings.androidcommon.commerce.uimodels.cells.stepindicator;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n43.C53689h;
import n43.InterfaceC53684c;
import org.jetbrains.annotations.NotNull;
import p43.InterfaceViewOnClickListenerC59475d;
import p43.PriceLockUp;
import s43.InterfaceC67911a;

/* compiled from: ResultTemplateStepIndicatorViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0019\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/commerce/uimodels/cells/stepindicator/ResultTemplateStepIndicatorViewModel;", "Ls43/a;", "", "Lp43/d;", "stepIndicatorItemDataList", "", "firstItemStartPadding", "lastItemEndPadding", "Lp43/a;", "priceLockUp", "Ln43/c;", "stepIndicatorListener", "<init>", "(Ljava/util/List;IILp43/a;Ln43/c;)V", "Ljava/util/List;", "getStepIndicatorItemDataList", "()Ljava/util/List;", "I", "getFirstItemStartPadding", "()I", "getLastItemEndPadding", "Lp43/a;", "getPriceLockUp", "()Lp43/a;", "Ln43/h;", "stepIndicatorWidgetVM", "Ln43/h;", "getStepIndicatorWidgetVM", "()Ln43/h;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ResultTemplateStepIndicatorViewModel implements InterfaceC67911a {
    public static final int $stable = 8;
    private final int firstItemStartPadding;
    private final int lastItemEndPadding;
    private final PriceLockUp priceLockUp;

    @NotNull
    private final List<InterfaceViewOnClickListenerC59475d> stepIndicatorItemDataList;

    @NotNull
    private final C53689h stepIndicatorWidgetVM;

    /* JADX WARN: Multi-variable type inference failed */
    public ResultTemplateStepIndicatorViewModel(@NotNull List<? extends InterfaceViewOnClickListenerC59475d> stepIndicatorItemDataList, int i14, int i15, PriceLockUp priceLockUp, InterfaceC53684c interfaceC53684c) {
        Intrinsics.checkNotNullParameter(stepIndicatorItemDataList, "stepIndicatorItemDataList");
        this.stepIndicatorItemDataList = stepIndicatorItemDataList;
        this.firstItemStartPadding = i14;
        this.lastItemEndPadding = i15;
        this.priceLockUp = priceLockUp;
        this.stepIndicatorWidgetVM = new C53689h(getStepIndicatorItemDataList(), getFirstItemStartPadding(), getLastItemEndPadding(), interfaceC53684c, null, 16, null);
    }

    public int getFirstItemStartPadding() {
        return this.firstItemStartPadding;
    }

    public int getLastItemEndPadding() {
        return this.lastItemEndPadding;
    }

    @Override // s43.InterfaceC67911a
    public PriceLockUp getPriceLockUp() {
        return this.priceLockUp;
    }

    @NotNull
    public List<InterfaceViewOnClickListenerC59475d> getStepIndicatorItemDataList() {
        return this.stepIndicatorItemDataList;
    }

    @Override // s43.InterfaceC67911a
    @NotNull
    public C53689h getStepIndicatorWidgetVM() {
        return this.stepIndicatorWidgetVM;
    }

    public /* synthetic */ ResultTemplateStepIndicatorViewModel(List list, int i14, int i15, PriceLockUp priceLockUp, InterfaceC53684c interfaceC53684c, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i14, i15, priceLockUp, (i16 & 16) != 0 ? null : interfaceC53684c);
    }
}
