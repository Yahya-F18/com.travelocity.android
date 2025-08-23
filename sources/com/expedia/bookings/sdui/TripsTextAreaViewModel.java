package com.expedia.bookings.sdui;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import i33.AbstractC33585g0;
import i33.EGDSMaxLengthInputValidation;
import i33.InterfaceC33605q0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sb3.EGDSTextAreaValidation;
import sb3.EGDSTextAreaViewModel;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: TripsTextAreaViewModel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u0004\u0018\u00010\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsTextAreaViewModel;", "Li33/q0;", "", "egdsElementId", "Lcom/expedia/bookings/sdui/TripsFormInputHolder;", "inputHolder", "Lsb3/o;", "egdsTextAreaViewModel", "", "Li33/g0;", "egdsValidations", "Lvt3/b;", "actionErrorListener", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/sdui/TripsFormInputHolder;Lsb3/o;Ljava/util/List;Lvt3/b;)V", "validation", "Lsb3/n;", "getValidation", "(Ljava/util/List;)Lsb3/n;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "onTextChanged", "(Ljava/lang/CharSequence;)V", "onError", "()V", "Ljava/lang/String;", "Lcom/expedia/bookings/sdui/TripsFormInputHolder;", "Lsb3/o;", "getEgdsTextAreaViewModel", "()Lsb3/o;", "Ljava/util/List;", "getEgdsValidations", "()Ljava/util/List;", "Lvt3/b;", "getActionErrorListener", "()Lvt3/b;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsTextAreaViewModel implements InterfaceC33605q0 {
    public static final int $stable = 8;
    private final C78332b<String> actionErrorListener;

    @NotNull
    private final String egdsElementId;

    @NotNull
    private final EGDSTextAreaViewModel egdsTextAreaViewModel;

    @NotNull
    private final List<AbstractC33585g0> egdsValidations;

    @NotNull
    private final TripsFormInputHolder inputHolder;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsTextAreaViewModel(@NotNull String egdsElementId, @NotNull TripsFormInputHolder inputHolder, @NotNull EGDSTextAreaViewModel egdsTextAreaViewModel, @NotNull List<? extends AbstractC33585g0> egdsValidations, C78332b<String> c78332b) {
        Intrinsics.checkNotNullParameter(egdsElementId, "egdsElementId");
        Intrinsics.checkNotNullParameter(inputHolder, "inputHolder");
        Intrinsics.checkNotNullParameter(egdsTextAreaViewModel, "egdsTextAreaViewModel");
        Intrinsics.checkNotNullParameter(egdsValidations, "egdsValidations");
        this.egdsElementId = egdsElementId;
        this.inputHolder = inputHolder;
        this.egdsTextAreaViewModel = egdsTextAreaViewModel;
        this.egdsValidations = egdsValidations;
        this.actionErrorListener = c78332b;
        getEgdsTextAreaViewModel().m213981v(getValidation(getEgdsValidations()));
        C78332b<String> actionErrorListener = getActionErrorListener();
        if (actionErrorListener != null) {
            actionErrorListener.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.sdui.TripsTextAreaViewModel.1
                @Override // zs3.InterfaceC88517g
                public final void accept(String str) {
                    TripsTextAreaViewModel.this.onError();
                }
            });
        }
    }

    private final EGDSTextAreaValidation getValidation(List<? extends AbstractC33585g0> validation) {
        for (AbstractC33585g0 abstractC33585g0 : validation) {
            if (abstractC33585g0 instanceof EGDSMaxLengthInputValidation) {
                EGDSMaxLengthInputValidation eGDSMaxLengthInputValidation = (EGDSMaxLengthInputValidation) abstractC33585g0;
                return new EGDSTextAreaValidation(null, Integer.valueOf(eGDSMaxLengthInputValidation.getMaxLength()), null, eGDSMaxLengthInputValidation.getErrorMessage(), null, 21, null);
            }
        }
        return null;
    }

    public C78332b<String> getActionErrorListener() {
        return this.actionErrorListener;
    }

    @Override // i33.InterfaceC33605q0
    @NotNull
    public EGDSTextAreaViewModel getEgdsTextAreaViewModel() {
        return this.egdsTextAreaViewModel;
    }

    @NotNull
    public List<AbstractC33585g0> getEgdsValidations() {
        return this.egdsValidations;
    }

    public void onError() {
        TripsFormInputValue input = this.inputHolder.getInput(this.egdsElementId);
        if (input != null) {
            this.inputHolder.addInput(this.egdsElementId, new TripsFormInputValue(input.getValue(), true, input.getValidations(), getActionErrorListener()));
        }
    }

    @Override // i33.InterfaceC33605q0
    public void onTextChanged(@NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.inputHolder.addInput(this.egdsElementId, new TripsFormInputValue(text.toString(), false, getEgdsValidations(), getActionErrorListener()));
    }
}
