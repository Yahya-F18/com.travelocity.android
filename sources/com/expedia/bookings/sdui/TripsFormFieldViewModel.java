package com.expedia.bookings.sdui;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import i33.AbstractC33585g0;
import i33.InterfaceC33609s0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.EGDSTextInputViewModel;
import vt3.C78332b;

/* compiled from: TripsFormFieldViewModel.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsFormFieldViewModel;", "Li33/s0;", "", "egdsElementId", "Lcom/expedia/bookings/sdui/TripsFormInputHolder;", "inputHolder", "Lsb3/q;", "egdsTextInputViewModel", "", "Li33/g0;", "egdsValidations", "Lvt3/b;", "actionErrorListener", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/sdui/TripsFormInputHolder;Lsb3/q;Ljava/util/List;Lvt3/b;)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "onTextChanged", "(Ljava/lang/CharSequence;)V", "onError", "()V", "Ljava/lang/String;", "Lcom/expedia/bookings/sdui/TripsFormInputHolder;", "Lsb3/q;", "getEgdsTextInputViewModel", "()Lsb3/q;", "Ljava/util/List;", "getEgdsValidations", "()Ljava/util/List;", "Lvt3/b;", "getActionErrorListener", "()Lvt3/b;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsFormFieldViewModel implements InterfaceC33609s0 {
    public static final int $stable = 8;
    private final C78332b<String> actionErrorListener;

    @NotNull
    private final String egdsElementId;

    @NotNull
    private final EGDSTextInputViewModel egdsTextInputViewModel;

    @NotNull
    private final List<AbstractC33585g0> egdsValidations;

    @NotNull
    private final TripsFormInputHolder inputHolder;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsFormFieldViewModel(@NotNull String egdsElementId, @NotNull TripsFormInputHolder inputHolder, @NotNull EGDSTextInputViewModel egdsTextInputViewModel, @NotNull List<? extends AbstractC33585g0> egdsValidations, C78332b<String> c78332b) {
        Intrinsics.checkNotNullParameter(egdsElementId, "egdsElementId");
        Intrinsics.checkNotNullParameter(inputHolder, "inputHolder");
        Intrinsics.checkNotNullParameter(egdsTextInputViewModel, "egdsTextInputViewModel");
        Intrinsics.checkNotNullParameter(egdsValidations, "egdsValidations");
        this.egdsElementId = egdsElementId;
        this.inputHolder = inputHolder;
        this.egdsTextInputViewModel = egdsTextInputViewModel;
        this.egdsValidations = egdsValidations;
        this.actionErrorListener = c78332b;
    }

    @Override // i33.InterfaceC33609s0
    public C78332b<String> getActionErrorListener() {
        return this.actionErrorListener;
    }

    @Override // i33.InterfaceC33609s0
    @NotNull
    public EGDSTextInputViewModel getEgdsTextInputViewModel() {
        return this.egdsTextInputViewModel;
    }

    @Override // i33.InterfaceC33609s0
    @NotNull
    public List<AbstractC33585g0> getEgdsValidations() {
        return this.egdsValidations;
    }

    @Override // i33.InterfaceC33609s0
    public void onError() {
        TripsFormInputValue input = this.inputHolder.getInput(this.egdsElementId);
        if (input != null) {
            this.inputHolder.addInput(this.egdsElementId, new TripsFormInputValue(input.getValue(), true, input.getValidations(), getActionErrorListener()));
        }
    }

    @Override // i33.InterfaceC33609s0
    public void onTextChanged(@NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.inputHolder.addInput(this.egdsElementId, new TripsFormInputValue(text.toString(), false, getEgdsValidations(), getActionErrorListener()));
    }
}
