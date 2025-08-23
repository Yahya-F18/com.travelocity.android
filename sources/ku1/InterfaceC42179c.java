package ku1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: InputFieldState.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u00032\u00020\u00042\u00020\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0001H&¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lku1/c;", "Result", "Value", "Lku1/a;", "Lku1/b;", "Lku1/d;", "newValue", "", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;)V", "getResult", "()Ljava/lang/Object;", "result", "", "getLabel", "()Ljava/lang/String;", PillElement.JSON_PROPERTY_LABEL, "", "g", "()Z", "required", "Ln0/i1;", "getErrorMessage", "()Ln0/i1;", "errorMessage", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku1.c */
/* loaded from: classes18.dex */
public interface InterfaceC42179c<Result, Value> extends InterfaceC42177a, InterfaceC42178b, InterfaceC42180d {
    /* renamed from: f */
    void mo114284f(Value newValue);

    /* renamed from: g */
    boolean mo114297g();

    @NotNull
    InterfaceC53449i1<String> getErrorMessage();

    @NotNull
    String getLabel();

    Result getResult();
}
