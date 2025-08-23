package com.expedia.bookings.androidcommon.trips;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.AbstractComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.theme.AppThemeKt;
import it2.C35550b0;
import kb2.TripsSaveItemVM;
import kb2.TripsViewData;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42769r;
import p658v0.C76975c;

/* compiled from: TripsFavouriteIcon.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R/\u0010\u001e\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00168F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R=\u00101\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\u000f0-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R=\u00107\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000f0-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00102\u001a\u0004\b8\u00104\"\u0004\b9\u00106R$\u0010;\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006I²\u0006\u000e\u0010H\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/trips/TripsFavouriteIcon;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/compose/ui/layout/w;", "coordinates", "", "checkIfFullyVisible", "(Landroidx/compose/ui/layout/w;)Z", "", "Content", "(Landroidx/compose/runtime/a;I)V", "Lkb2/k2;", "tripsViewData", "handleViewData", "(Lkb2/k2;)V", "Lkb2/s1;", "<set-?>", "saveItem$delegate", "Ln0/i1;", "getSaveItem", "()Lkb2/s1;", "setSaveItem", "(Lkb2/s1;)V", "saveItem", "Landroid/view/View;", "parentView", "Landroid/view/View;", "getParentView", "()Landroid/view/View;", "setParentView", "(Landroid/view/View;)V", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "getTripsViewDataHandler", "()Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "setTripsViewDataHandler", "(Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "show", "showLoader", "Lkotlin/jvm/functions/Function1;", "getShowLoader", "()Lkotlin/jvm/functions/Function1;", "setShowLoader", "(Lkotlin/jvm/functions/Function1;)V", "showSnackBar", "getShowSnackBar", "setShowSnackBar", "", "pageName", "Ljava/lang/String;", "getPageName", "()Ljava/lang/String;", "setPageName", "(Ljava/lang/String;)V", "", "location", "[I", "getLocation", "()[I", "setLocation", "([I)V", "isFullyVisible", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsFavouriteIcon extends AbstractComposeView {
    public static final int $stable = 8;

    @NotNull
    private int[] location;
    private String pageName;
    private View parentView;

    /* renamed from: saveItem$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 saveItem;

    @NotNull
    private Function1<? super Boolean, Unit> showLoader;

    @NotNull
    private Function1<? super TripsViewData, Unit> showSnackBar;
    private TripsViewDataHandler tripsViewDataHandler;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TripsFavouriteIcon(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Content$lambda$6$lambda$3(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Content$lambda$6$lambda$4(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkIfFullyVisible(InterfaceC3348w coordinates) {
        float f14 = getContext().getResources().getDisplayMetrics().heightPixels;
        return (C21061g.m61897n(C3350x.m14162g(coordinates)) + ((float) C42769r.m134845f(coordinates.mo14052b()))) + (0.2f * f14) <= f14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showLoader$lambda$0(boolean z14) {
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSnackBar$lambda$1(TripsViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @Override // androidx.compose.p019ui.platform.AbstractComposeView
    public void Content(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1695241132);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1695241132, i14, -1, "com.expedia.bookings.androidcommon.trips.TripsFavouriteIcon.Content (TripsFavouriteIcon.kt:44)");
        }
        TripsSaveItemVM saveItem = getSaveItem();
        if (saveItem != null) {
            interfaceC3048a.mo12271u(-736246745);
            boolean zMo12268t = interfaceC3048a.mo12268t(saveItem);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            AppThemeKt.AppTheme(C76975c.m241308e(-1606886457, true, new TripsFavouriteIcon$Content$1$1(saveItem, this, (InterfaceC53449i1) objMo12199O), interfaceC3048a, 54), interfaceC3048a, 6);
            String str = this.pageName;
            interfaceC3048a.mo12271u(-887834663);
            if (str != null) {
                C35550b0.m106124A(str, saveItem, interfaceC3048a, TripsSaveItemVM.f151658p << 3);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @NotNull
    public final int[] getLocation() {
        return this.location;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final View getParentView() {
        return this.parentView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TripsSaveItemVM getSaveItem() {
        return (TripsSaveItemVM) this.saveItem.getValue();
    }

    @NotNull
    public final Function1<Boolean, Unit> getShowLoader() {
        return this.showLoader;
    }

    @NotNull
    public final Function1<TripsViewData, Unit> getShowSnackBar() {
        return this.showSnackBar;
    }

    public final TripsViewDataHandler getTripsViewDataHandler() {
        return this.tripsViewDataHandler;
    }

    public final void handleViewData(@NotNull TripsViewData tripsViewData) {
        Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
        this.showLoader.invoke(Boolean.FALSE);
        View view = this.parentView;
        if (view != null) {
            TripsViewDataHandler tripsViewDataHandler = this.tripsViewDataHandler;
            Unit unit = null;
            if (tripsViewDataHandler != null) {
                tripsViewDataHandler.handle(view, null, tripsViewData);
                unit = Unit.f159932a;
            }
            if (unit != null) {
                return;
            }
        }
        this.showSnackBar.invoke(tripsViewData);
    }

    public final void setLocation(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.location = iArr;
    }

    public final void setPageName(String str) {
        this.pageName = str;
    }

    public final void setParentView(View view) {
        this.parentView = view;
    }

    public final void setSaveItem(TripsSaveItemVM tripsSaveItemVM) {
        this.saveItem.setValue(tripsSaveItemVM);
    }

    public final void setShowLoader(@NotNull Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.showLoader = function1;
    }

    public final void setShowSnackBar(@NotNull Function1<? super TripsViewData, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.showSnackBar = function1;
    }

    public final void setTripsViewDataHandler(TripsViewDataHandler tripsViewDataHandler) {
        this.tripsViewDataHandler = tripsViewDataHandler;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TripsFavouriteIcon(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TripsFavouriteIcon(Context context, AttributeSet attributeSet, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i15 & 2) != 0 ? null : attributeSet, (i15 & 4) != 0 ? 0 : i14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TripsFavouriteIcon(@NotNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        Intrinsics.checkNotNullParameter(context, "context");
        this.saveItem = C53513x2.m167685f(null, null, 2, null);
        this.showLoader = new Function1() { // from class: com.expedia.bookings.androidcommon.trips.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsFavouriteIcon.showLoader$lambda$0(((Boolean) obj).booleanValue());
            }
        };
        this.showSnackBar = new Function1() { // from class: com.expedia.bookings.androidcommon.trips.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsFavouriteIcon.showSnackBar$lambda$1((TripsViewData) obj);
            }
        };
        this.location = new int[2];
    }
}
