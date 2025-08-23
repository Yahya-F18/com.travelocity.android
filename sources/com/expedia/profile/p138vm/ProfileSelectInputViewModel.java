package com.expedia.profile.p138vm;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.profile.utils.InputHolder;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.p063eg.android.p064ui.components.input.UDSSelect;
import java.util.List;
import k43.InterfaceC38691c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileSelectInputViewModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010\u0013R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010$¨\u0006%"}, m122960d2 = {"Lcom/expedia/profile/vm/ProfileSelectInputViewModel;", "Lk43/c;", "", "egdsElementId", "", PillElement.JSON_PROPERTY_LABEL, "", "hasError", "", "Lcom/eg/android/ui/components/input/UDSSelect$b;", UrlParamsAndKeys.optionsParam, "initialSelectedOption", "Lcom/expedia/profile/utils/InputHolder;", "inputHolder", "<init>", "(Ljava/lang/String;Ljava/lang/CharSequence;ZLjava/util/List;Lcom/eg/android/ui/components/input/UDSSelect$b;Lcom/expedia/profile/utils/InputHolder;)V", "option", "", "onSelect", "(Lcom/eg/android/ui/components/input/UDSSelect$b;)V", "Ljava/lang/String;", "getEgdsElementId", "()Ljava/lang/String;", "Ljava/lang/CharSequence;", "getLabel", "()Ljava/lang/CharSequence;", "Z", "getHasError", "()Z", "Ljava/util/List;", "getOptions", "()Ljava/util/List;", "Lcom/eg/android/ui/components/input/UDSSelect$b;", "getInitialSelectedOption", "()Lcom/eg/android/ui/components/input/UDSSelect$b;", "setInitialSelectedOption", "Lcom/expedia/profile/utils/InputHolder;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileSelectInputViewModel implements InterfaceC38691c {
    public static final int $stable = 8;
    private final String egdsElementId;
    private final boolean hasError;
    private UDSSelect.Option initialSelectedOption;

    @NotNull
    private final InputHolder inputHolder;

    @NotNull
    private final CharSequence label;

    @NotNull
    private final List<UDSSelect.Option> options;

    public ProfileSelectInputViewModel(String str, @NotNull CharSequence label, boolean z14, @NotNull List<UDSSelect.Option> options, UDSSelect.Option option, @NotNull InputHolder inputHolder) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(inputHolder, "inputHolder");
        this.egdsElementId = str;
        this.label = label;
        this.hasError = z14;
        this.options = options;
        this.initialSelectedOption = option;
        this.inputHolder = inputHolder;
    }

    @Override // k43.InterfaceC38691c
    public String getEgdsElementId() {
        return this.egdsElementId;
    }

    @Override // k43.InterfaceC38691c
    public boolean getHasError() {
        return this.hasError;
    }

    @Override // k43.InterfaceC38691c
    public UDSSelect.Option getInitialSelectedOption() {
        return this.initialSelectedOption;
    }

    @Override // k43.InterfaceC38691c
    @NotNull
    public CharSequence getLabel() {
        return this.label;
    }

    @Override // k43.InterfaceC38691c
    @NotNull
    public List<UDSSelect.Option> getOptions() {
        return this.options;
    }

    @Override // k43.InterfaceC38691c
    public void onSelect(@NotNull UDSSelect.Option option) {
        Intrinsics.checkNotNullParameter(option, "option");
        String egdsElementId = getEgdsElementId();
        if (egdsElementId != null) {
            this.inputHolder.addInput(egdsElementId, option.getId());
        }
        setInitialSelectedOption(option);
    }

    public void setInitialSelectedOption(UDSSelect.Option option) {
        this.initialSelectedOption = option;
    }
}
