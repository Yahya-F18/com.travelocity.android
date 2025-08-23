package x43;

import androidx.compose.p019ui.platform.ComposeView;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGToolbarRenderer.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJI\u0010\u0010\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000f\u001a\u00020\nH&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lx43/e;", "", "Lx43/k;", "viewModel", "Lcom/expedia/android/design/component/UDSToolbar;", "toolbar", "", "b", "(Lx43/k;Lcom/expedia/android/design/component/UDSToolbar;)V", "Ln0/d3;", "", "showToolbarTitleState", "Landroidx/compose/ui/platform/ComposeView;", "composableToolbarContainer", "showTransparentToolbar", "isDynamicPaddingEnabled", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx43/k;Ln0/d3;Landroidx/compose/ui/platform/ComposeView;Ln0/d3;Z)V", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x43.e */
/* loaded from: classes3.dex */
public interface InterfaceC81566e {

    /* compiled from: EGToolbarRenderer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x43.e$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m258260a(InterfaceC81566e interfaceC81566e, InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k, InterfaceC53426d3 interfaceC53426d3, ComposeView composeView, InterfaceC53426d3 interfaceC53426d32, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bind");
            }
            if ((i14 & 8) != 0) {
                interfaceC53426d32 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            }
            InterfaceC53426d3 interfaceC53426d33 = interfaceC53426d32;
            if ((i14 & 16) != 0) {
                z14 = false;
            }
            interfaceC81566e.mo258258a(interfaceViewOnClickListenerC81572k, interfaceC53426d3, composeView, interfaceC53426d33, z14);
        }
    }

    /* renamed from: a */
    void mo258258a(InterfaceViewOnClickListenerC81572k viewModel, @NotNull InterfaceC53426d3<Boolean> showToolbarTitleState, @NotNull ComposeView composableToolbarContainer, @NotNull InterfaceC53426d3<Boolean> showTransparentToolbar, boolean isDynamicPaddingEnabled);

    /* renamed from: b */
    void mo258259b(InterfaceViewOnClickListenerC81572k viewModel, UDSToolbar toolbar);
}
