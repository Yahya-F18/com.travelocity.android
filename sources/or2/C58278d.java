package or2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.oe3;
import or2.AbstractC58284j;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilterAction;
import p813zj.UiToolbar;

/* compiled from: SortAndFilterToolbarViewModel.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lor2/d;", "", "<init>", "()V", "Lor2/j;", "toolbar", "", "isClearButtonVisible", "b", "(Lor2/j;Z)Lor2/j;", "Lzj/fd;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzj/fd;Z)Lzj/fd;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: or2.d */
/* loaded from: classes2.dex */
public final class C58278d {

    /* renamed from: a */
    @NotNull
    public static final C58278d f231850a = new C58278d();

    /* renamed from: a */
    public final UiToolbar m182317a(UiToolbar toolbar, boolean isClearButtonVisible) {
        UiToolbar.Actions actions;
        UiToolbar.Actions actionsM275315b;
        UiToolbar.Actions actions2;
        List<UiToolbar.Secondary> listM275318d;
        ShoppingSortAndFilterAction shoppingSortAndFilterAction;
        ArrayList arrayList = new ArrayList();
        if (toolbar != null && (actions2 = toolbar.getActions()) != null && (listM275318d = actions2.m275318d()) != null) {
            for (UiToolbar.Secondary secondary : listM275318d) {
                UiToolbar.Action1 action = secondary.getAction();
                if (((action == null || (shoppingSortAndFilterAction = action.getShoppingSortAndFilterAction()) == null) ? null : shoppingSortAndFilterAction.getActionType()) == oe3.f197020g) {
                    arrayList.add(UiToolbar.Secondary.m275325b(secondary, null, !isClearButtonVisible, null, 5, null));
                } else {
                    arrayList.add(secondary);
                }
            }
        }
        if (toolbar == null || (actions = toolbar.getActions()) == null || (actionsM275315b = UiToolbar.Actions.m275315b(actions, null, arrayList, 1, null)) == null) {
            return null;
        }
        return UiToolbar.m275307b(toolbar, null, actionsM275315b, 1, null);
    }

    /* renamed from: b */
    public final AbstractC58284j m182318b(AbstractC58284j toolbar, boolean isClearButtonVisible) {
        if (!(toolbar instanceof AbstractC58284j.Default)) {
            return null;
        }
        AbstractC58284j.Default r24 = (AbstractC58284j.Default) toolbar;
        return r24.m182400a(m182317a(r24.getToolbar(), isClearButtonVisible));
    }
}
