package com.expedia.profile.personalinfo;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.SDUIButtonType;
import com.expedia.bookings.data.sdui.element.SDUIButton;
import com.expedia.bookings.data.sdui.element.SDUIButtonAttributes;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileActions;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.profile.C17494R;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileErrorScreenBuilder.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/profile/personalinfo/ProfileErrorScreenBuilder;", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "build", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileErrorScreenBuilder {
    public static final int $stable = 8;

    @NotNull
    private final StringSource stringSource;

    public ProfileErrorScreenBuilder(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
    }

    @NotNull
    public final SDUIElement build() {
        return new SDUIProfileElement.CustomContainer(C41063f.m123530q(new SDUIProfileElement.SubHeading(this.stringSource.fetch(C17494R.string.client_error_heading)), new SDUIButton(SDUIButtonType.PRIMARY, (SDUIAction) new SDUIProfileActions.ReloadAction(null), this.stringSource.fetch(C17494R.string.client_error_try_again_button_text), (String) null, false, (SDUIButtonAttributes) null, 32, (DefaultConstructorMarker) null)));
    }
}
