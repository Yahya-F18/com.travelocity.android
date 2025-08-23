package lb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import db2.AbstractC21564u;
import kb2.TripsViewData;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsViewProvider.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B:\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012%\b\u0002\u0010\n\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R1\u0010\n\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00150\u001a8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Llb2/d;", "", "Ldb2/u;", "view", "Lkotlin/Function1;", "Lkb2/k2;", "Lkotlin/ParameterName;", "name", "tripsViewData", "", "onCloseAction", "<init>", "(Ldb2/u;Lkotlin/jvm/functions/Function1;)V", "updateView", "e", "(Ldb2/u;)V", "b", "()Ldb2/u;", "tripsView", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkb2/k2;)V", "", "value", "d", "(Z)V", "Lkotlin/jvm/functions/Function1;", "Ln0/i1;", "Ln0/i1;", "drawerView", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ln0/i1;", "isLoading", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lb2.d */
/* loaded from: classes19.dex */
public final class C43389d {

    /* renamed from: a, reason: from kotlin metadata */
    public final Function1<TripsViewData, Unit> onCloseAction;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<AbstractC21564u> drawerView;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isLoading;

    /* JADX WARN: Multi-variable type inference failed */
    public C43389d() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    public final void m136789a(@NotNull TripsViewData tripsView) {
        Intrinsics.checkNotNullParameter(tripsView, "tripsView");
        Function1<TripsViewData, Unit> function1 = this.onCloseAction;
        if (function1 != null) {
            function1.invoke(tripsView);
        }
    }

    /* renamed from: b */
    public final AbstractC21564u m136790b() {
        return this.drawerView.getValue();
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC53449i1<Boolean> m136791c() {
        return this.isLoading;
    }

    /* renamed from: d */
    public final void m136792d(boolean value) {
        this.isLoading.setValue(Boolean.valueOf(value));
    }

    /* renamed from: e */
    public final void m136793e(AbstractC21564u updateView) {
        this.drawerView.setValue(updateView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C43389d(AbstractC21564u abstractC21564u, Function1<? super TripsViewData, Unit> function1) {
        this.onCloseAction = function1;
        this.drawerView = C53513x2.m167685f(abstractC21564u, null, 2, null);
        this.isLoading = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    public /* synthetic */ C43389d(AbstractC21564u abstractC21564u, Function1 function1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : abstractC21564u, (i14 & 2) != 0 ? null : function1);
    }
}
