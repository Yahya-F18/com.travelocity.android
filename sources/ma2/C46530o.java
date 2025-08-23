package ma2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechDialog;
import p390ku.InsurtechPageLevelInfoFragment;
import p653uu.PostPurchaseInsurtechShoppingQuery;
import tz2.InterfaceC74590v;

/* compiled from: PostPurchaseHelper.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a5\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Luu/b$i;", "pageLevelInfo", "Lku/h1;", "insurtechDialog", "", "dialogName", "triggerDialogId", "b", "(Luu/b$i;Lku/h1;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)Lku/h1;", "Ltz2/v;", "tracking", "eventName", "payload", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma2.o */
/* loaded from: classes19.dex */
public final class C46530o {
    /* renamed from: a */
    public static final void m146554a(@NotNull InterfaceC74590v tracking, @NotNull String eventName, String str) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Event eventM146541a = C46525j.f186611a.m146541a(eventName);
        if (eventM146541a != null) {
            tracking.track(eventM146541a, str);
        }
    }

    /* renamed from: b */
    public static final InsurtechDialog m146555b(PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo, InsurtechDialog insurtechDialog, @NotNull String dialogName, @NotNull String triggerDialogId, InterfaceC3048a interfaceC3048a, int i14) {
        InsurtechPageLevelInfoFragment insurtechPageLevelInfoFragment;
        List<InsurtechPageLevelInfoFragment.Dialog> listM132489b;
        Intrinsics.checkNotNullParameter(dialogName, "dialogName");
        Intrinsics.checkNotNullParameter(triggerDialogId, "triggerDialogId");
        interfaceC3048a.mo12271u(238223467);
        if (C3049b.m12463J()) {
            C3049b.m12472S(238223467, i14, -1, "com.eg.shareduicomponents.insurtech.postPurchase.utlis.setPostPurchaseInsurtechDialog (PostPurchaseHelper.kt:14)");
        }
        if (pageLevelInfo != null && (insurtechPageLevelInfoFragment = pageLevelInfo.getInsurtechPageLevelInfoFragment()) != null && (listM132489b = insurtechPageLevelInfoFragment.m132489b()) != null) {
            for (InsurtechPageLevelInfoFragment.Dialog dialog : listM132489b) {
                if (Intrinsics.m123810e(dialog.get__typename(), "InsurtechDialog") && Intrinsics.m123810e(dialog.getInsurtechDialog().getDialog().get__typename(), dialogName) && Intrinsics.m123810e(dialog.getInsurtechDialog().getDialogId(), triggerDialogId)) {
                    insurtechDialog = dialog.getInsurtechDialog();
                }
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return insurtechDialog;
    }
}
