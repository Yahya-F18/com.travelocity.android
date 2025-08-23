package p163d;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C90393j1;
import androidx.view.C90394k1;
import androidx.view.C90395a;
import androidx.view.ComponentActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComponentActivity.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000b¨\u0006\r"}, m122960d2 = {"Landroidx/activity/ComponentActivity;", "Landroidx/compose/runtime/c;", LocalState.JSON_PROPERTY_PARENT, "Lkotlin/Function0;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/activity/ComponentActivity;Landroidx/compose/runtime/c;Lkotlin/jvm/functions/Function2;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/activity/ComponentActivity;)V", "Landroid/view/ViewGroup$LayoutParams;", "Landroid/view/ViewGroup$LayoutParams;", "DefaultActivityContentLayoutParams", "activity-compose_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d.e */
/* loaded from: classes.dex */
public final class C21021e {

    /* renamed from: a */
    @NotNull
    public static final ViewGroup.LayoutParams f72520a = new ViewGroup.LayoutParams(-2, -2);

    /* renamed from: a */
    public static final void m61611a(@NotNull ComponentActivity componentActivity, AbstractC3050c abstractC3050c, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
        View childAt = ((ViewGroup) componentActivity.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        ComposeView composeView = childAt instanceof ComposeView ? (ComposeView) childAt : null;
        if (composeView != null) {
            composeView.setParentCompositionContext(abstractC3050c);
            composeView.setContent(function2);
            return;
        }
        ComposeView composeView2 = new ComposeView(componentActivity, null, 0, 6, null);
        composeView2.setParentCompositionContext(abstractC3050c);
        composeView2.setContent(function2);
        m61613c(componentActivity);
        componentActivity.setContentView(composeView2, f72520a);
    }

    /* renamed from: b */
    public static /* synthetic */ void m61612b(ComponentActivity componentActivity, AbstractC3050c abstractC3050c, Function2 function2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC3050c = null;
        }
        m61611a(componentActivity, abstractC3050c, function2);
    }

    /* renamed from: c */
    public static final void m61613c(ComponentActivity componentActivity) {
        View decorView = componentActivity.getWindow().getDecorView();
        if (C90393j1.m18707a(decorView) == null) {
            C90393j1.m18708b(decorView, componentActivity);
        }
        if (C90394k1.m18712a(decorView) == null) {
            C90394k1.m18713b(decorView, componentActivity);
        }
        if (C90395a.m22833a(decorView) == null) {
            C90395a.m22834b(decorView, componentActivity);
        }
    }
}
