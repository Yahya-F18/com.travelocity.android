package com.expedia.profile.utils;

import com.expedia.bookings.apollographql.fragment.Icon;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIIconTheme;
import com.expedia.bookings.data.sdui.SDUISpotlight;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IconCreator.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/profile/utils/IconCreator;", "", "<init>", "()V", "create", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "gqlIcon", "Lcom/expedia/bookings/apollographql/fragment/Icon;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class IconCreator {
    public static final int $stable = 0;

    @NotNull
    public final SDUIIcon create(@NotNull Icon gqlIcon) {
        Intrinsics.checkNotNullParameter(gqlIcon, "gqlIcon");
        return new SDUIIcon(gqlIcon.getId(), gqlIcon.getDescription(), (SDUIIconTheme) null, (String) null, (SDUISpotlight) null, 28, (DefaultConstructorMarker) null);
    }
}
