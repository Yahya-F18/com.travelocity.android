package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import x03.EnumC81264a;
import x03.EnumC81297g2;

/* compiled from: BlockProperties.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b\u001b\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0017\u0010#R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010#¨\u0006&"}, m122960d2 = {"Lo03/g;", "Lma/m0;", "Lx03/a;", "alignment", "Lx03/g2;", "topSpace", "bottomSpace", "internalSpace", "", "hidden", "enabled", "<init>", "(Lx03/a;Lx03/g2;Lx03/g2;Lx03/g2;ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Lx03/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx03/a;", "e", "Lx03/g2;", PhoneLaunchActivity.TAG, "()Lx03/g2;", "b", "g", "h", "Z", "()Z", "i", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.g, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class BlockProperties implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EnumC81264a alignment;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EnumC81297g2 topSpace;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EnumC81297g2 bottomSpace;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EnumC81297g2 internalSpace;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean hidden;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    public BlockProperties(EnumC81264a enumC81264a, EnumC81297g2 enumC81297g2, EnumC81297g2 enumC81297g22, EnumC81297g2 enumC81297g23, boolean z14, boolean z15) {
        this.alignment = enumC81264a;
        this.topSpace = enumC81297g2;
        this.bottomSpace = enumC81297g22;
        this.internalSpace = enumC81297g23;
        this.hidden = z14;
        this.enabled = z15;
    }

    /* renamed from: a, reason: from getter */
    public final EnumC81264a getAlignment() {
        return this.alignment;
    }

    /* renamed from: b, reason: from getter */
    public final EnumC81297g2 getBottomSpace() {
        return this.bottomSpace;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getHidden() {
        return this.hidden;
    }

    /* renamed from: e, reason: from getter */
    public final EnumC81297g2 getInternalSpace() {
        return this.internalSpace;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlockProperties)) {
            return false;
        }
        BlockProperties blockProperties = (BlockProperties) other;
        return this.alignment == blockProperties.alignment && this.topSpace == blockProperties.topSpace && this.bottomSpace == blockProperties.bottomSpace && this.internalSpace == blockProperties.internalSpace && this.hidden == blockProperties.hidden && this.enabled == blockProperties.enabled;
    }

    /* renamed from: f, reason: from getter */
    public final EnumC81297g2 getTopSpace() {
        return this.topSpace;
    }

    public int hashCode() {
        EnumC81264a enumC81264a = this.alignment;
        int iHashCode = (enumC81264a == null ? 0 : enumC81264a.hashCode()) * 31;
        EnumC81297g2 enumC81297g2 = this.topSpace;
        int iHashCode2 = (iHashCode + (enumC81297g2 == null ? 0 : enumC81297g2.hashCode())) * 31;
        EnumC81297g2 enumC81297g22 = this.bottomSpace;
        int iHashCode3 = (iHashCode2 + (enumC81297g22 == null ? 0 : enumC81297g22.hashCode())) * 31;
        EnumC81297g2 enumC81297g23 = this.internalSpace;
        return ((((iHashCode3 + (enumC81297g23 != null ? enumC81297g23.hashCode() : 0)) * 31) + Boolean.hashCode(this.hidden)) * 31) + Boolean.hashCode(this.enabled);
    }

    @NotNull
    public String toString() {
        return "BlockProperties(alignment=" + this.alignment + ", topSpace=" + this.topSpace + ", bottomSpace=" + this.bottomSpace + ", internalSpace=" + this.internalSpace + ", hidden=" + this.hidden + ", enabled=" + this.enabled + ")";
    }
}
