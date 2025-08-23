package u23;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import wt2.InterfaceC80868c;

/* compiled from: EGContextualCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u0004\u0018\u00010\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lu23/d;", "", "Landroid/view/View;", "view", "Lwt2/c;", "navAction", "", "onClick", "(Landroid/view/View;Lwt2/c;)V", "", "getTripItemId", "()Ljava/lang/String;", "tripItemId", "getTripViewId", "tripViewId", "Lcom/expedia/bookings/data/DrawableResource$UrlHolder;", "getPlaceHolder", "()Lcom/expedia/bookings/data/DrawableResource$UrlHolder;", "placeHolder", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u23.d */
/* loaded from: classes3.dex */
public interface InterfaceC74728d {
    DrawableResource.UrlHolder getPlaceHolder();

    String getTripItemId();

    String getTripViewId();

    void onClick(@NotNull View view, @NotNull InterfaceC80868c navAction);
}
