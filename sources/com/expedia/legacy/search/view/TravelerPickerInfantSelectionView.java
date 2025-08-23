package com.expedia.legacy.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.expedia.bookings.androidcommon.extensions.RadioGroupExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.RxKt;
import com.expedia.flights.C14424R;
import com.expedia.legacy.search.p123vm.TravelerInfantSelectionManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import zs3.InterfaceC88517g;

/* compiled from: TravelerPickerInfantSelectionView.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/legacy/search/view/TravelerPickerInfantSelectionView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "infantPreferenceRadioGroup", "Landroid/widget/RadioGroup;", "getInfantPreferenceRadioGroup", "()Landroid/widget/RadioGroup;", "infantPreferenceRadioGroup$delegate", "Lkotlin/properties/ReadOnlyProperty;", "infantInLap", "Landroid/widget/RadioButton;", "getInfantInLap", "()Landroid/widget/RadioButton;", "infantInLap$delegate", "infantInSeat", "getInfantInSeat", "infantInSeat$delegate", "manager", "Lcom/expedia/legacy/search/vm/TravelerInfantSelectionManager;", "getManager", "()Lcom/expedia/legacy/search/vm/TravelerInfantSelectionManager;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TravelerPickerInfantSelectionView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(TravelerPickerInfantSelectionView.class, "infantPreferenceRadioGroup", "getInfantPreferenceRadioGroup()Landroid/widget/RadioGroup;", 0)), Reflection.m123848l(new PropertyReference1Impl(TravelerPickerInfantSelectionView.class, "infantInLap", "getInfantInLap()Landroid/widget/RadioButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(TravelerPickerInfantSelectionView.class, "infantInSeat", "getInfantInSeat()Landroid/widget/RadioButton;", 0))};
    public static final int $stable = 8;

    /* renamed from: infantInLap$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infantInLap;

    /* renamed from: infantInSeat$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infantInSeat;

    /* renamed from: infantPreferenceRadioGroup$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infantPreferenceRadioGroup;

    @NotNull
    private final TravelerInfantSelectionManager manager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TravelerPickerInfantSelectionView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.infantPreferenceRadioGroup = KotterKnifeKt.bindView(this, C14424R.id.flight_traveler_radio_group);
        this.infantInLap = KotterKnifeKt.bindView(this, C14424R.id.inLap);
        this.infantInSeat = KotterKnifeKt.bindView(this, C14424R.id.inSeat);
        TravelerInfantSelectionManager travelerInfantSelectionManager = new TravelerInfantSelectionManager();
        this.manager = travelerInfantSelectionManager;
        LayoutInflater.from(context).inflate(C14424R.layout.widget_traveler_infant_selection, this);
        RadioGroupExtensionsKt.subscribeOnCheckChanged(getInfantPreferenceRadioGroup(), RxKt.endlessObserver(new Function1() { // from class: com.expedia.legacy.search.view.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TravelerPickerInfantSelectionView._init_$lambda$0(this.f53127d, ((Integer) obj).intValue());
            }
        }));
        travelerInfantSelectionManager.getInfantInSeatObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.TravelerPickerInfantSelectionView.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                if (bool.booleanValue()) {
                    TravelerPickerInfantSelectionView.this.getInfantInSeat().setChecked(true);
                } else {
                    TravelerPickerInfantSelectionView.this.getInfantInLap().setChecked(true);
                }
            }
        });
        getInfantPreferenceRadioGroup().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.expedia.legacy.search.view.TravelerPickerInfantSelectionView.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                TravelerPickerInfantSelectionView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                if (TravelerPickerInfantSelectionView.this.getInfantInLap().getWidth() <= 0 || TravelerPickerInfantSelectionView.this.getInfantInSeat().getWidth() <= 0) {
                    return;
                }
                if (TravelerPickerInfantSelectionView.this.getInfantInLap().getWidth() > TravelerPickerInfantSelectionView.this.getInfantInSeat().getWidth()) {
                    ViewGroup.LayoutParams layoutParams = TravelerPickerInfantSelectionView.this.getInfantInSeat().getLayoutParams();
                    layoutParams.width = TravelerPickerInfantSelectionView.this.getInfantInLap().getWidth();
                    TravelerPickerInfantSelectionView.this.getInfantInSeat().setLayoutParams(layoutParams);
                } else {
                    ViewGroup.LayoutParams layoutParams2 = TravelerPickerInfantSelectionView.this.getInfantInLap().getLayoutParams();
                    layoutParams2.width = TravelerPickerInfantSelectionView.this.getInfantInSeat().getWidth();
                    TravelerPickerInfantSelectionView.this.getInfantInLap().setLayoutParams(layoutParams2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(TravelerPickerInfantSelectionView travelerPickerInfantSelectionView, int i14) {
        if (i14 == travelerPickerInfantSelectionView.getInfantInLap().getId()) {
            travelerPickerInfantSelectionView.manager.isInfantInLapObservable().onNext(Boolean.TRUE);
        } else if (i14 == travelerPickerInfantSelectionView.getInfantInSeat().getId()) {
            travelerPickerInfantSelectionView.manager.isInfantInLapObservable().onNext(Boolean.FALSE);
        }
        return Unit.f159932a;
    }

    private final RadioGroup getInfantPreferenceRadioGroup() {
        return (RadioGroup) this.infantPreferenceRadioGroup.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final RadioButton getInfantInLap() {
        return (RadioButton) this.infantInLap.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final RadioButton getInfantInSeat() {
        return (RadioButton) this.infantInSeat.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final TravelerInfantSelectionManager getManager() {
        return this.manager;
    }
}
