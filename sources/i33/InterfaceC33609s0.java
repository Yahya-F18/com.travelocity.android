package i33;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import sb3.EGDSTextInputViewModel;
import vt3.C78332b;

/* compiled from: TextInputViewModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Li33/s0;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "onTextChanged", "(Ljava/lang/CharSequence;)V", "onError", "()V", "Lsb3/q;", "getEgdsTextInputViewModel", "()Lsb3/q;", "egdsTextInputViewModel", "", "Li33/g0;", "getEgdsValidations", "()Ljava/util/List;", "egdsValidations", "Lvt3/b;", "", "getActionErrorListener", "()Lvt3/b;", "actionErrorListener", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i33.s0 */
/* loaded from: classes3.dex */
public interface InterfaceC33609s0 {
    C78332b<String> getActionErrorListener();

    @NotNull
    EGDSTextInputViewModel getEgdsTextInputViewModel();

    @NotNull
    List<AbstractC33585g0> getEgdsValidations();

    void onError();

    void onTextChanged(@NotNull CharSequence text);
}
