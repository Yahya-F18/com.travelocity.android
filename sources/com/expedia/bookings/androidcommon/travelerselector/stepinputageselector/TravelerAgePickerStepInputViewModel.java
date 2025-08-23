package com.expedia.bookings.androidcommon.travelerselector.stepinputageselector;

import com.expedia.bookings.androidcommon.travelerselector.ageselector.AgeGridViewAdapter;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.StepData;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.StepInputConfig;
import com.expedia.bookings.androidcommon.travelerselector.eventListeners.TravelerAgeChangedListener;
import com.expedia.bookings.androidcommon.travelerselector.eventListeners.TravelerCountChangeListener;
import kotlin.Metadata;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: TravelerAgePickerStepInputViewModel.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010!\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00150#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020(0#8\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010'R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020+0#8\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010'R\u0016\u0010.\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R$\u00100\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u00066"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/stepinputageselector/TravelerAgePickerStepInputViewModel;", "", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/StepInputConfig;", "stepInputConfig", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerCountChangeListener;", "travelerCountChangeListener", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerAgeChangedListener;", "travelerAgeChangedListener", "<init>", "(Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/StepInputConfig;Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerCountChangeListener;Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerAgeChangedListener;)V", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/StepData;", "sd", "", "setStepData", "(Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/StepData;)V", "decrementClicked", "()V", "incrementClicked", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/StepInputConfig;", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerCountChangeListener;", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerAgeChangedListener;", "", "maxStepValue", "I", "getMaxStepValue", "()I", "minStepValue", "getMinStepValue", "", "stepInputLabel", "Ljava/lang/String;", "getStepInputLabel", "()Ljava/lang/String;", "stepInputCaption", "getStepInputCaption", "Lvt3/b;", "travelerCountObservable", "Lvt3/b;", "getTravelerCountObservable", "()Lvt3/b;", "Lcom/expedia/bookings/androidcommon/travelerselector/ageselector/AgeGridViewAdapter;", "adapterObservable", "getAdapterObservable", "", "showAgePickerRecyclerViewObservable", "getShowAgePickerRecyclerViewObservable", "stepData", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/StepData;", "ageGridViewAdapter", "Lcom/expedia/bookings/androidcommon/travelerselector/ageselector/AgeGridViewAdapter;", "getAgeGridViewAdapter", "()Lcom/expedia/bookings/androidcommon/travelerselector/ageselector/AgeGridViewAdapter;", "setAgeGridViewAdapter", "(Lcom/expedia/bookings/androidcommon/travelerselector/ageselector/AgeGridViewAdapter;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TravelerAgePickerStepInputViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<AgeGridViewAdapter> adapterObservable;
    private AgeGridViewAdapter ageGridViewAdapter;
    private final int maxStepValue;
    private final int minStepValue;

    @NotNull
    private final C78332b<Boolean> showAgePickerRecyclerViewObservable;
    private StepData stepData;
    private final String stepInputCaption;

    @NotNull
    private final StepInputConfig stepInputConfig;

    @NotNull
    private final String stepInputLabel;

    @NotNull
    private final TravelerAgeChangedListener travelerAgeChangedListener;

    @NotNull
    private final TravelerCountChangeListener travelerCountChangeListener;

    @NotNull
    private final C78332b<Integer> travelerCountObservable;

    public TravelerAgePickerStepInputViewModel(@NotNull StepInputConfig stepInputConfig, @NotNull TravelerCountChangeListener travelerCountChangeListener, @NotNull TravelerAgeChangedListener travelerAgeChangedListener) {
        Intrinsics.checkNotNullParameter(stepInputConfig, "stepInputConfig");
        Intrinsics.checkNotNullParameter(travelerCountChangeListener, "travelerCountChangeListener");
        Intrinsics.checkNotNullParameter(travelerAgeChangedListener, "travelerAgeChangedListener");
        this.stepInputConfig = stepInputConfig;
        this.travelerCountChangeListener = travelerCountChangeListener;
        this.travelerAgeChangedListener = travelerAgeChangedListener;
        this.maxStepValue = stepInputConfig.getMaxVal();
        this.minStepValue = stepInputConfig.getMinVal();
        this.stepInputLabel = stepInputConfig.getLabel();
        this.stepInputCaption = stepInputConfig.getCaption();
        C78332b<Integer> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.travelerCountObservable = c78332bM246056c;
        C78332b<AgeGridViewAdapter> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.adapterObservable = c78332bM246056c2;
        C78332b<Boolean> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.showAgePickerRecyclerViewObservable = c78332bM246056c3;
    }

    public final void decrementClicked() {
        StepData stepData = this.stepData;
        StepData stepData2 = null;
        if (stepData == null) {
            Intrinsics.m123828w("stepData");
            stepData = null;
        }
        if (stepData.getTravelerCount() > this.stepInputConfig.getMinVal()) {
            StepData stepData3 = this.stepData;
            if (stepData3 == null) {
                Intrinsics.m123828w("stepData");
                stepData3 = null;
            }
            stepData3.setTravelerCount(stepData3.getTravelerCount() - 1);
            if (this.stepInputConfig.isAgeAssisted()) {
                StepData stepData4 = this.stepData;
                if (stepData4 == null) {
                    Intrinsics.m123828w("stepData");
                    stepData4 = null;
                }
                C41068k.m123554O(stepData4.getTravelerAges());
                AgeGridViewAdapter ageGridViewAdapter = this.ageGridViewAdapter;
                if (ageGridViewAdapter != null) {
                    StepData stepData5 = this.stepData;
                    if (stepData5 == null) {
                        Intrinsics.m123828w("stepData");
                        stepData5 = null;
                    }
                    ageGridViewAdapter.notifyItemRemoved(stepData5.getTravelerCount());
                }
                StepData stepData6 = this.stepData;
                if (stepData6 == null) {
                    Intrinsics.m123828w("stepData");
                    stepData6 = null;
                }
                if (stepData6.getTravelerCount() == 0) {
                    this.showAgePickerRecyclerViewObservable.onNext(Boolean.FALSE);
                }
            }
            TravelerCountChangeListener travelerCountChangeListener = this.travelerCountChangeListener;
            StepInputConfig stepInputConfig = this.stepInputConfig;
            StepData stepData7 = this.stepData;
            if (stepData7 == null) {
                Intrinsics.m123828w("stepData");
            } else {
                stepData2 = stepData7;
            }
            travelerCountChangeListener.onTravelerCountChanged(stepInputConfig, stepData2, false);
        }
    }

    @NotNull
    public final C78332b<AgeGridViewAdapter> getAdapterObservable() {
        return this.adapterObservable;
    }

    public final AgeGridViewAdapter getAgeGridViewAdapter() {
        return this.ageGridViewAdapter;
    }

    public final int getMaxStepValue() {
        return this.maxStepValue;
    }

    public final int getMinStepValue() {
        return this.minStepValue;
    }

    @NotNull
    public final C78332b<Boolean> getShowAgePickerRecyclerViewObservable() {
        return this.showAgePickerRecyclerViewObservable;
    }

    public final String getStepInputCaption() {
        return this.stepInputCaption;
    }

    @NotNull
    public final String getStepInputLabel() {
        return this.stepInputLabel;
    }

    @NotNull
    public final C78332b<Integer> getTravelerCountObservable() {
        return this.travelerCountObservable;
    }

    public final void incrementClicked() {
        StepData stepData = this.stepData;
        StepData stepData2 = null;
        if (stepData == null) {
            Intrinsics.m123828w("stepData");
            stepData = null;
        }
        if (stepData.getTravelerCount() < this.stepInputConfig.getMaxVal()) {
            StepData stepData3 = this.stepData;
            if (stepData3 == null) {
                Intrinsics.m123828w("stepData");
                stepData3 = null;
            }
            stepData3.setTravelerCount(stepData3.getTravelerCount() + 1);
            if (this.stepInputConfig.isAgeAssisted()) {
                StepData stepData4 = this.stepData;
                if (stepData4 == null) {
                    Intrinsics.m123828w("stepData");
                    stepData4 = null;
                }
                stepData4.getTravelerAges().add(-1);
                AgeGridViewAdapter ageGridViewAdapter = this.ageGridViewAdapter;
                if (ageGridViewAdapter != null) {
                    StepData stepData5 = this.stepData;
                    if (stepData5 == null) {
                        Intrinsics.m123828w("stepData");
                        stepData5 = null;
                    }
                    ageGridViewAdapter.notifyItemInserted(stepData5.getTravelerCount() - 1);
                }
                this.showAgePickerRecyclerViewObservable.onNext(Boolean.TRUE);
            }
            TravelerCountChangeListener travelerCountChangeListener = this.travelerCountChangeListener;
            StepInputConfig stepInputConfig = this.stepInputConfig;
            StepData stepData6 = this.stepData;
            if (stepData6 == null) {
                Intrinsics.m123828w("stepData");
            } else {
                stepData2 = stepData6;
            }
            travelerCountChangeListener.onTravelerCountChanged(stepInputConfig, stepData2, true);
        }
    }

    public final void setAgeGridViewAdapter(AgeGridViewAdapter ageGridViewAdapter) {
        this.ageGridViewAdapter = ageGridViewAdapter;
    }

    public final void setStepData(@NotNull StepData sd4) {
        Intrinsics.checkNotNullParameter(sd4, "sd");
        if (sd4.getTravelerCount() < this.stepInputConfig.getMinVal()) {
            sd4.setTravelerCount(this.stepInputConfig.getMinVal());
        }
        if (sd4.getTravelerCount() > this.stepInputConfig.getMaxVal()) {
            sd4.setTravelerCount(this.stepInputConfig.getMaxVal());
        }
        this.travelerCountObservable.onNext(Integer.valueOf(sd4.getTravelerCount()));
        if (this.stepInputConfig.isAgeAssisted() && this.stepInputConfig.getAgeInputConfig() != null) {
            AgeGridViewAdapter ageGridViewAdapter = new AgeGridViewAdapter(this.stepInputConfig.getAgeInputConfig(), sd4.getTravelerAges(), this.travelerAgeChangedListener);
            this.ageGridViewAdapter = ageGridViewAdapter;
            C78332b<AgeGridViewAdapter> c78332b = this.adapterObservable;
            Intrinsics.m123812g(ageGridViewAdapter);
            c78332b.onNext(ageGridViewAdapter);
            if (sd4.getTravelerCount() > 0) {
                this.showAgePickerRecyclerViewObservable.onNext(Boolean.TRUE);
            }
        }
        this.stepData = sd4;
    }
}
