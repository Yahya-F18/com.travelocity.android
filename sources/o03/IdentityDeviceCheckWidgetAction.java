package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import x03.EnumC81345q0;

/* compiled from: IdentityDeviceCheckWidgetAction.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lo03/y1;", "Lma/m0;", "", "__typename", "Lx03/q0;", "type", "", "inputKeys", "<init>", "(Ljava/lang/String;Lx03/q0;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lx03/q0;", "b", "()Lx03/q0;", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.y1, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class IdentityDeviceCheckWidgetAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC81345q0 type;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> inputKeys;

    public IdentityDeviceCheckWidgetAction(@NotNull String __typename, @NotNull EnumC81345q0 type, @NotNull List<String> inputKeys) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(inputKeys, "inputKeys");
        this.__typename = __typename;
        this.type = type;
        this.inputKeys = inputKeys;
    }

    @NotNull
    /* renamed from: a */
    public final List<String> m177117a() {
        return this.inputKeys;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC81345q0 getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityDeviceCheckWidgetAction)) {
            return false;
        }
        IdentityDeviceCheckWidgetAction identityDeviceCheckWidgetAction = (IdentityDeviceCheckWidgetAction) other;
        return Intrinsics.m123810e(this.__typename, identityDeviceCheckWidgetAction.__typename) && this.type == identityDeviceCheckWidgetAction.type && Intrinsics.m123810e(this.inputKeys, identityDeviceCheckWidgetAction.inputKeys);
    }

    public int hashCode() {
        return (((this.__typename.hashCode() * 31) + this.type.hashCode()) * 31) + this.inputKeys.hashCode();
    }

    @NotNull
    public String toString() {
        return "IdentityDeviceCheckWidgetAction(__typename=" + this.__typename + ", type=" + this.type + ", inputKeys=" + this.inputKeys + ")";
    }
}
