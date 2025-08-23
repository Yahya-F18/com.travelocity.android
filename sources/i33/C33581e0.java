package i33;

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.recyclerview.widget.C4702h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.views.EGDSTextInputView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import j23.AbstractC36062d;
import j23.InterfaceC36074p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTextInputViewHolderFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Li33/e0;", "Lj23/p;", "Li33/c0;", "<init>", "()V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/recyclerview/widget/h$f;", "Lj23/d;", "diffCallback", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/ViewGroup;Landroidx/recyclerview/widget/h$f;)Li33/c0;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i33.e0 */
/* loaded from: classes3.dex */
public final class C33581e0 implements InterfaceC36074p<C33577c0> {

    /* renamed from: a */
    @NotNull
    public static final C33581e0 f126822a = new C33581e0();

    /* renamed from: d */
    public static final boolean m99714d(EGDSTextInputView eGDSTextInputView, TextView textView, int i14, KeyEvent keyEvent) {
        if (i14 != 6) {
            return false;
        }
        eGDSTextInputView.getEditText().clearFocus();
        Context context = eGDSTextInputView.getEditText().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Object systemService = context.getSystemService("input_method");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(eGDSTextInputView.getEditText().getWindowToken(), 0);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j23.InterfaceC36074p
    @NotNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C33577c0 mo624a(@NotNull ViewGroup parent, @NotNull C4702h.f<AbstractC36062d<?>> diffCallback) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final EGDSTextInputView eGDSTextInputView = new EGDSTextInputView(context, null, 2, 0 == true ? 1 : 0);
        eGDSTextInputView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        eGDSTextInputView.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: i33.d0
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i14, KeyEvent keyEvent) {
                return C33581e0.m99714d(eGDSTextInputView, textView, i14, keyEvent);
            }
        });
        return new C33577c0(eGDSTextInputView);
    }
}
