package com.expedia.bookings.androidcommon.globalnav;

import com.expedia.bookings.androidcommon.uilistitem.WarmStartNameItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import v62.EnumC77319b;
import v62.LoyaltyOneKeyCashConfig;

/* compiled from: LoyaltyOneKeyCashConfigFactory.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J7\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/globalnav/LoyaltyOneKeyCashConfigFactory;", "", "Lv62/b;", "enabledExternalFeature", "Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;", "warmStartNameItem", "Lkotlin/Function1;", "", "onAction", "Lv62/a;", "getLoyaltyOneKeyCashConfig", "(Lv62/b;Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;Lkotlin/jvm/functions/Function1;)Lv62/a;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface LoyaltyOneKeyCashConfigFactory {
    LoyaltyOneKeyCashConfig getLoyaltyOneKeyCashConfig(@NotNull EnumC77319b enabledExternalFeature, WarmStartNameItem warmStartNameItem, @NotNull Function1<Object, Unit> onAction);
}
