package tj0;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: RumTrackable.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Ltj0/c0;", "Ltj0/a0;", "", Element.JSON_PROPERTY_KEY, "", "value", "", "addAttribute", "(Ljava/lang/String;Ljava/lang/Object;)V", "Ltj0/x;", "event", "trackEvent", "(Ltj0/x;)V", "parentSpanName", "", "getParentContextHeaders", "(Ljava/lang/String;)Ljava/util/Map;", "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tj0.c0 */
/* loaded from: classes17.dex */
public interface InterfaceC72640c0 extends InterfaceC72636a0 {
    void addAttribute(@NotNull String key, Object value);

    @NotNull
    Map<String, String> getParentContextHeaders(@NotNull String parentSpanName);

    void trackEvent(@NotNull InterfaceC72669x event);
}
