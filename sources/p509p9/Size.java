package p509p9;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p509p9.AbstractC59710c;

/* compiled from: Size.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0007B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, m122960d2 = {"Lp9/i;", "", "Lp9/c;", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "<init>", "(Lp9/c;Lp9/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lp9/c;", "b", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lp9/c;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: p9.i, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class Size {

    /* renamed from: d */
    @JvmField
    @NotNull
    public static final Size f237228d;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC59710c width;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC59710c height;

    static {
        AbstractC59710c.b bVar = AbstractC59710c.b.f237215a;
        f237228d = new Size(bVar, bVar);
    }

    public Size(@NotNull AbstractC59710c abstractC59710c, @NotNull AbstractC59710c abstractC59710c2) {
        this.width = abstractC59710c;
        this.height = abstractC59710c2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC59710c getWidth() {
        return this.width;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC59710c getHeight() {
        return this.height;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC59710c m186680c() {
        return this.height;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC59710c m186681d() {
        return this.width;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Size)) {
            return false;
        }
        Size size = (Size) other;
        return Intrinsics.m123810e(this.width, size.width) && Intrinsics.m123810e(this.height, size.height);
    }

    public int hashCode() {
        return (this.width.hashCode() * 31) + this.height.hashCode();
    }

    @NotNull
    public String toString() {
        return "Size(width=" + this.width + ", height=" + this.height + ')';
    }
}
