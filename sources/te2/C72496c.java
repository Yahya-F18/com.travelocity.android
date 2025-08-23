package te2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xa3;
import org.jetbrains.annotations.NotNull;
import p654uv.LodgingShoppingActionTrigger;
import p654uv.LodgingShoppingButton;
import qr1.C62959d;
import qr1.C62963h;

/* compiled from: ShoppingButtonData.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Luv/c;", "Lte2/b;", "b", "(Luv/c;)Lte2/b;", "Luv/a;", "Lte2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luv/a;)Lte2/a;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: te2.c */
/* loaded from: classes19.dex */
public final class C72496c {
    /* renamed from: a */
    public static final ShoppingButtonAction m226614a(LodgingShoppingActionTrigger lodgingShoppingActionTrigger) {
        return new ShoppingButtonAction(lodgingShoppingActionTrigger.getAccessibility(), lodgingShoppingActionTrigger.getActionId(), lodgingShoppingActionTrigger.getTriggerType());
    }

    @NotNull
    /* renamed from: b */
    public static final ShoppingButtonData m226615b(@NotNull LodgingShoppingButton lodgingShoppingButton) {
        Icon icon;
        Intrinsics.checkNotNullParameter(lodgingShoppingButton, "<this>");
        String accessibility = lodgingShoppingButton.getAccessibility();
        String actionId = lodgingShoppingButton.getActionId();
        xa3 buttonType = lodgingShoppingButton.getButtonType();
        boolean disabled = lodgingShoppingButton.getDisabled();
        String primary = lodgingShoppingButton.getPrimary();
        LodgingShoppingButton.Icon icon2 = lodgingShoppingButton.getIcon();
        ArrayList arrayList = null;
        C62959d c62959dM195969j = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : C62963h.m195969j(icon, null, null, 3, null);
        List<LodgingShoppingButton.Action> listM239689c = lodgingShoppingButton.m239689c();
        if (listM239689c != null) {
            List<LodgingShoppingButton.Action> list = listM239689c;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m226614a(((LodgingShoppingButton.Action) it.next()).getLodgingShoppingActionTrigger()));
            }
        }
        return new ShoppingButtonData(accessibility, actionId, buttonType, disabled, primary, c62959dM195969j, arrayList);
    }
}
