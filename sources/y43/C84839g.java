package y43;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.recyclerview.widget.C4702h;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import i33.C33582f;
import j23.AbstractC36062d;
import j23.InterfaceC36074p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGTripsTextInputViewCompatHolderFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ly43/g;", "Lj23/p;", "Ly43/f;", "<init>", "()V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/recyclerview/widget/h$f;", "Lj23/d;", "diffCallback", "b", "(Landroid/view/ViewGroup;Landroidx/recyclerview/widget/h$f;)Ly43/f;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y43.g */
/* loaded from: classes3.dex */
public final class C84839g implements InterfaceC36074p<C84838f> {

    /* renamed from: a */
    @NotNull
    public static final C84839g f349392a = new C84839g();

    @Override // j23.InterfaceC36074p
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C84838f mo624a(@NotNull ViewGroup parent, @NotNull C4702h.f<AbstractC36062d<?>> diffCallback) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new C84838f(composeView, C33582f.m99718c());
    }
}
