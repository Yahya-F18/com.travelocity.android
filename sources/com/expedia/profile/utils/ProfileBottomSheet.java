package com.expedia.profile.utils;

import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileNavigation.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/profile/utils/ProfileBottomSheet;", "Lcom/expedia/profile/utils/ProfileNavigation;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "action", "", "<init>", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;I)V", "getElement", "()Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "getAction", "()Ljava/lang/Integer;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class ProfileBottomSheet implements ProfileNavigation {
    public static final int $stable = 8;
    private final int action;

    @NotNull
    private final SDUIElement element;

    public ProfileBottomSheet(@NotNull SDUIElement element, int i14) {
        Intrinsics.checkNotNullParameter(element, "element");
        this.element = element;
        this.action = i14;
    }

    public static /* synthetic */ ProfileBottomSheet copy$default(ProfileBottomSheet profileBottomSheet, SDUIElement sDUIElement, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            sDUIElement = profileBottomSheet.element;
        }
        if ((i15 & 2) != 0) {
            i14 = profileBottomSheet.action;
        }
        return profileBottomSheet.copy(sDUIElement, i14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUIElement getElement() {
        return this.element;
    }

    /* renamed from: component2, reason: from getter */
    public final int getAction() {
        return this.action;
    }

    @NotNull
    public final ProfileBottomSheet copy(@NotNull SDUIElement element, int action) {
        Intrinsics.checkNotNullParameter(element, "element");
        return new ProfileBottomSheet(element, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileBottomSheet)) {
            return false;
        }
        ProfileBottomSheet profileBottomSheet = (ProfileBottomSheet) other;
        return Intrinsics.m123810e(this.element, profileBottomSheet.element) && this.action == profileBottomSheet.action;
    }

    @Override // com.expedia.profile.utils.ProfileNavigation
    @NotNull
    public Integer getAction() {
        return Integer.valueOf(this.action);
    }

    @Override // com.expedia.profile.utils.ProfileNavigation
    @NotNull
    public SDUIElement getElement() {
        return this.element;
    }

    public int hashCode() {
        return (this.element.hashCode() * 31) + Integer.hashCode(this.action);
    }

    @NotNull
    public String toString() {
        return "ProfileBottomSheet(element=" + this.element + ", action=" + this.action + ")";
    }
}
