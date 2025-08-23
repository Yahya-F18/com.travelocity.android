package qs1;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConversationTopBarModel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqs1/s;", "", "", MJExtensionShareKt.SHARE_TRIP_ICON_ID, "Lqs1/t;", "type", "<init>", "(Ljava/lang/String;Lqs1/t;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqs1/t;", "()Lqs1/t;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qs1.s, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class GroupChatActionIconModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String iconId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC63011t type;

    public GroupChatActionIconModel(@NotNull String iconId, @NotNull InterfaceC63011t type) {
        Intrinsics.checkNotNullParameter(iconId, "iconId");
        Intrinsics.checkNotNullParameter(type, "type");
        this.iconId = iconId;
        this.type = type;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getIconId() {
        return this.iconId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final InterfaceC63011t getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupChatActionIconModel)) {
            return false;
        }
        GroupChatActionIconModel groupChatActionIconModel = (GroupChatActionIconModel) other;
        return Intrinsics.m123810e(this.iconId, groupChatActionIconModel.iconId) && Intrinsics.m123810e(this.type, groupChatActionIconModel.type);
    }

    public int hashCode() {
        return (this.iconId.hashCode() * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "GroupChatActionIconModel(iconId=" + this.iconId + ", type=" + this.type + ")";
    }
}
