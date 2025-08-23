package androidx.compose.p019ui.platform;

import android.view.View;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p050c1.C7328a;
import p050c1.C7335h;

/* compiled from: AndroidComposeView.android.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/platform/a0;", "", "<init>", "()V", "Landroid/view/View;", "view", "Lc1/h;", "transferData", "Lc1/a;", "dragShadowBuilder", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;Lc1/h;Lc1/a;)Z", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.a0 */
/* loaded from: classes.dex */
public final class C3437a0 {

    /* renamed from: a */
    @NotNull
    public static final C3437a0 f19436a = new C3437a0();

    /* renamed from: a */
    public final boolean m14886a(@NotNull View view, @NotNull C7335h transferData, @NotNull C7328a dragShadowBuilder) {
        return view.startDragAndDrop(transferData.getClipData(), dragShadowBuilder, transferData.getCom.expediagroup.ui.platform.mojo.protocol.model.ModuleRequest.JSON_PROPERTY_LOCAL_STATE java.lang.String(), transferData.getFlags());
    }
}
