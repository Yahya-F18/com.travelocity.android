package k43;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.p063eg.android.p064ui.components.input.UDSSelect;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGSelectViewModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u0006¨\u0006\u001b"}, m122960d2 = {"Lk43/c;", "", "Lcom/eg/android/ui/components/input/UDSSelect$b;", "option", "", "onSelect", "(Lcom/eg/android/ui/components/input/UDSSelect$b;)V", "", "getEgdsElementId", "()Ljava/lang/String;", "egdsElementId", "", "getLabel", "()Ljava/lang/CharSequence;", PillElement.JSON_PROPERTY_LABEL, "", "getHasError", "()Z", "hasError", "", "getOptions", "()Ljava/util/List;", UrlParamsAndKeys.optionsParam, "getInitialSelectedOption", "()Lcom/eg/android/ui/components/input/UDSSelect$b;", "setInitialSelectedOption", "initialSelectedOption", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k43.c */
/* loaded from: classes3.dex */
public interface InterfaceC38691c {
    String getEgdsElementId();

    boolean getHasError();

    UDSSelect.Option getInitialSelectedOption();

    @NotNull
    CharSequence getLabel();

    @NotNull
    List<UDSSelect.Option> getOptions();

    void onSelect(@NotNull UDSSelect.Option option);
}
