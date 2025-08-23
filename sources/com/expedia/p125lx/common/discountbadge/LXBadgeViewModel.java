package com.expedia.p125lx.common.discountbadge;

import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.p125lx.common.discountbadge.LXBadgeViewModel;
import java.util.HashMap;
import ke.Mark;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import md0.EnumC48320i0;
import n23.InterfaceC53628a;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityBadge;
import vt3.C78332b;
import x23.BadgeInfo;
import x23.IconInfo;

/* compiled from: LXBadgeViewModel.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R7\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u0019j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b`\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/expedia/lx/common/discountbadge/LXBadgeViewModel;", "Ln23/a;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;)V", "Lmd0/i0;", "type", "", "style", "(Lmd0/i0;)I", "Lwk/v;", "badge", "", "setDiscountInfo", "(Lwk/v;)V", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "Lvt3/b;", "Lx23/a;", "badgeInfo", "Lvt3/b;", "getBadgeInfo", "()Lvt3/b;", "hideBadge", "getHideBadge", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "typeStyleMap$delegate", "Lkotlin/Lazy;", "getTypeStyleMap", "()Ljava/util/HashMap;", "typeStyleMap", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class LXBadgeViewModel implements InterfaceC53628a {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<BadgeInfo> badgeInfo;

    @NotNull
    private final C78332b<Unit> hideBadge;

    @NotNull
    private final NamedDrawableFinder namedDrawableFinder;

    /* renamed from: typeStyleMap$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy typeStyleMap;

    public LXBadgeViewModel(@NotNull NamedDrawableFinder namedDrawableFinder) {
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        this.namedDrawableFinder = namedDrawableFinder;
        C78332b<BadgeInfo> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.badgeInfo = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.hideBadge = c78332bM246056c2;
        this.typeStyleMap = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: c83.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXBadgeViewModel.typeStyleMap_delegate$lambda$0();
            }
        });
    }

    private final HashMap<EnumC48320i0, Integer> getTypeStyleMap() {
        return (HashMap) this.typeStyleMap.getValue();
    }

    private final int style(EnumC48320i0 type) {
        Integer orDefault = getTypeStyleMap().getOrDefault(type, 0);
        Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
        return orDefault.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap typeStyleMap_delegate$lambda$0() {
        return C41077t.m123592l(TuplesKt.m122991a(EnumC48320i0.f192634h, Integer.valueOf(C9671R.style.UDSBadge_Deal_AddOn)), TuplesKt.m122991a(EnumC48320i0.f192636j, Integer.valueOf(C9671R.style.UDSBadge_Deal_Member)), TuplesKt.m122991a(EnumC48320i0.f192635i, Integer.valueOf(C9671R.style.UDSBadge_Deal_Generic)), TuplesKt.m122991a(EnumC48320i0.f192633g, Integer.valueOf(C9671R.style.UDSBadge_Deal_Generic)), TuplesKt.m122991a(EnumC48320i0.f192637k, Integer.valueOf(C9671R.style.UDSBadge_Loyalty_LowTier)));
    }

    @Override // n23.InterfaceC53628a
    @NotNull
    public C78332b<BadgeInfo> getBadgeInfo() {
        return this.badgeInfo;
    }

    @Override // n23.InterfaceC53628a
    @NotNull
    public C78332b<Unit> getHideBadge() {
        return this.hideBadge;
    }

    public final void setDiscountInfo(@NotNull ActivityBadge badge) {
        String text;
        String str;
        Mark mark;
        Mark mark2;
        Intrinsics.checkNotNullParameter(badge, "badge");
        if (!getTypeStyleMap().containsKey(badge.getType()) || (text = badge.getText()) == null || StringsKt.m130339n0(text)) {
            return;
        }
        NamedDrawableFinder namedDrawableFinder = this.namedDrawableFinder;
        ActivityBadge.Icon icon = badge.getIcon();
        Integer iconDrawableIdFromName = namedDrawableFinder.getIconDrawableIdFromName(icon != null ? icon.getId() : null);
        NamedDrawableFinder namedDrawableFinder2 = this.namedDrawableFinder;
        ActivityBadge.Mark mark3 = badge.getMark();
        Integer markDrawableIdFromName = namedDrawableFinder2.getMarkDrawableIdFromName((mark3 == null || (mark2 = mark3.getMark()) == null) ? null : mark2.getToken());
        ActivityBadge.Mark mark4 = badge.getMark();
        if (mark4 == null || (mark = mark4.getMark()) == null || (description = mark.getDescription()) == null) {
            ActivityBadge.Icon icon2 = badge.getIcon();
            if (icon2 != null) {
                String description = icon2.getDescription();
                str = description;
            } else {
                str = null;
            }
        } else {
            str = description;
        }
        getBadgeInfo().onNext(new BadgeInfo(style(badge.getType()), markDrawableIdFromName, new IconInfo(iconDrawableIdFromName, null, 2, null), text, str));
    }
}
