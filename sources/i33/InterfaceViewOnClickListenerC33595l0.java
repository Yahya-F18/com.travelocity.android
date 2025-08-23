package i33;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.InterfaceC7551p;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGFormFieldViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\nR\u0014\u0010\u001a\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Li33/l0;", "Landroid/view/View$OnClickListener;", "Lc53/p;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "onTextChanged", "(Ljava/lang/CharSequence;)V", "", "getId", "()Ljava/lang/String;", "id", "getLabel", "()Ljava/lang/CharSequence;", PillElement.JSON_PROPERTY_LABEL, "getValue", "value", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getLeftIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "leftIcon", "getRightIcon", "rightIcon", "getErrorMessage", "errorMessage", "", "isError", "()Z", "isEditable", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i33.l0 */
/* loaded from: classes3.dex */
public interface InterfaceViewOnClickListenerC33595l0 extends View.OnClickListener, InterfaceC7551p {
    String getErrorMessage();

    String getId();

    @NotNull
    CharSequence getLabel();

    DrawableResource.ResIdHolder getLeftIcon();

    DrawableResource.ResIdHolder getRightIcon();

    CharSequence getValue();

    boolean isEditable();

    boolean isError();

    void onTextChanged(@NotNull CharSequence text);
}
