package com.expedia.profile.utils;

import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileNavigation.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/profile/utils/ProfilePop;", "Lcom/expedia/profile/utils/ProfileNavigation;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "action", "", "<init>", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;Ljava/lang/Integer;)V", "getElement", "()Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "getAction", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;Ljava/lang/Integer;)Lcom/expedia/profile/utils/ProfilePop;", "equals", "", "other", "", "hashCode", "toString", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class ProfilePop implements ProfileNavigation {
    public static final int $stable = 8;
    private final Integer action;

    @NotNull
    private final SDUIElement element;

    public ProfilePop(@NotNull SDUIElement element, Integer num) {
        Intrinsics.checkNotNullParameter(element, "element");
        this.element = element;
        this.action = num;
    }

    public static /* synthetic */ ProfilePop copy$default(ProfilePop profilePop, SDUIElement sDUIElement, Integer num, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIElement = profilePop.element;
        }
        if ((i14 & 2) != 0) {
            num = profilePop.action;
        }
        return profilePop.copy(sDUIElement, num);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUIElement getElement() {
        return this.element;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getAction() {
        return this.action;
    }

    @NotNull
    public final ProfilePop copy(@NotNull SDUIElement element, Integer action) {
        Intrinsics.checkNotNullParameter(element, "element");
        return new ProfilePop(element, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfilePop)) {
            return false;
        }
        ProfilePop profilePop = (ProfilePop) other;
        return Intrinsics.m123810e(this.element, profilePop.element) && Intrinsics.m123810e(this.action, profilePop.action);
    }

    @Override // com.expedia.profile.utils.ProfileNavigation
    public Integer getAction() {
        return this.action;
    }

    @Override // com.expedia.profile.utils.ProfileNavigation
    @NotNull
    public SDUIElement getElement() {
        return this.element;
    }

    public int hashCode() {
        int iHashCode = this.element.hashCode() * 31;
        Integer num = this.action;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "ProfilePop(element=" + this.element + ", action=" + this.action + ")";
    }

    public /* synthetic */ ProfilePop(SDUIElement sDUIElement, Integer num, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(sDUIElement, (i14 & 2) != 0 ? null : num);
    }
}
