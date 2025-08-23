package com.expedia.bookings.androidcommon.globalnav;

import com.expedia.bookings.androidcommon.uilistitem.GlobalNavHeaderItem;
import com.expedia.bookings.androidcommon.uilistitem.LocationInfoItem;
import com.expedia.bookings.androidcommon.uilistitem.WarmStartNameItem;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: GlobalNavHeaderFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J3\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/globalnav/GlobalNavHeaderFactory;", "", "globalNavHeader", "Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderItem;", "tripCardShown", "", "warmStartNameItem", "Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;", "locationInfoItem", "Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;", "isFnFVersion", "(ZLcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;Ljava/lang/Boolean;)Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderItem;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface GlobalNavHeaderFactory {
    @NotNull
    GlobalNavHeaderItem globalNavHeader(boolean tripCardShown, WarmStartNameItem warmStartNameItem, LocationInfoItem locationInfoItem, Boolean isFnFVersion);
}
