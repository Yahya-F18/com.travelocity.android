package androidx.compose.p019ui.platform;

import android.view.View;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlatformTextInputSession.android.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/platform/f2;", "", "Landroidx/compose/ui/platform/c2;", ReqResponseLog.KEY_REQUEST, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/platform/c2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.f2 */
/* loaded from: classes.dex */
public interface InterfaceC3464f2 {
    /* renamed from: a */
    Object mo15039a(@NotNull InterfaceC3449c2 interfaceC3449c2, @NotNull Continuation<?> continuation);

    @NotNull
    View getView();
}
