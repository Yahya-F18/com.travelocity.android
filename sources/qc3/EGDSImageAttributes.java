package qc3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qc3.AbstractC62205g;

/* compiled from: EGDSImageAttributes.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0019\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010'\u001a\u0004\b\u001d\u0010(R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001f\u0010)\u001a\u0004\b!\u0010\u0014¨\u0006*"}, m122960d2 = {"Lqc3/b;", "", "Lqc3/h;", "imageType", "Lqc3/g;", "size", "Lqc3/a;", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "Lqc3/f;", "imageCorner", "Lqc3/c;", "contentMode", "", "crossFadeDuration", "<init>", "(Lqc3/h;Lqc3/g;Lqc3/a;Lqc3/f;Lqc3/c;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lqc3/h;", "e", "()Lqc3/h;", "b", "Lqc3/g;", PhoneLaunchActivity.TAG, "()Lqc3/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lqc3/a;", "()Lqc3/a;", "d", "Lqc3/f;", "()Lqc3/f;", "Lqc3/c;", "()Lqc3/c;", "I", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: qc3.b, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSImageAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC62206h imageType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC62205g size;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC62199a aspectRatio;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSImageRoundCorner imageCorner;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC62201c contentMode;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int crossFadeDuration;

    public EGDSImageAttributes(@NotNull AbstractC62206h imageType, @NotNull AbstractC62205g size, @NotNull EnumC62199a aspectRatio, @NotNull EGDSImageRoundCorner imageCorner, @NotNull EnumC62201c contentMode, int i14) {
        Intrinsics.checkNotNullParameter(imageType, "imageType");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(aspectRatio, "aspectRatio");
        Intrinsics.checkNotNullParameter(imageCorner, "imageCorner");
        Intrinsics.checkNotNullParameter(contentMode, "contentMode");
        this.imageType = imageType;
        this.size = size;
        this.aspectRatio = aspectRatio;
        this.imageCorner = imageCorner;
        this.contentMode = contentMode;
        this.crossFadeDuration = i14;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC62199a getAspectRatio() {
        return this.aspectRatio;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC62201c getContentMode() {
        return this.contentMode;
    }

    /* renamed from: c, reason: from getter */
    public final int getCrossFadeDuration() {
        return this.crossFadeDuration;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EGDSImageRoundCorner getImageCorner() {
        return this.imageCorner;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final AbstractC62206h getImageType() {
        return this.imageType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSImageAttributes)) {
            return false;
        }
        EGDSImageAttributes eGDSImageAttributes = (EGDSImageAttributes) other;
        return Intrinsics.m123810e(this.imageType, eGDSImageAttributes.imageType) && Intrinsics.m123810e(this.size, eGDSImageAttributes.size) && this.aspectRatio == eGDSImageAttributes.aspectRatio && Intrinsics.m123810e(this.imageCorner, eGDSImageAttributes.imageCorner) && this.contentMode == eGDSImageAttributes.contentMode && this.crossFadeDuration == eGDSImageAttributes.crossFadeDuration;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final AbstractC62205g getSize() {
        return this.size;
    }

    public int hashCode() {
        return (((((((((this.imageType.hashCode() * 31) + this.size.hashCode()) * 31) + this.aspectRatio.hashCode()) * 31) + this.imageCorner.hashCode()) * 31) + this.contentMode.hashCode()) * 31) + Integer.hashCode(this.crossFadeDuration);
    }

    @NotNull
    public String toString() {
        return "EGDSImageAttributes(imageType=" + this.imageType + ", size=" + this.size + ", aspectRatio=" + this.aspectRatio + ", imageCorner=" + this.imageCorner + ", contentMode=" + this.contentMode + ", crossFadeDuration=" + this.crossFadeDuration + ")";
    }

    public /* synthetic */ EGDSImageAttributes(AbstractC62206h abstractC62206h, AbstractC62205g abstractC62205g, EnumC62199a enumC62199a, EGDSImageRoundCorner eGDSImageRoundCorner, EnumC62201c enumC62201c, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC62206h, (i15 & 2) != 0 ? new AbstractC62205g.FillMaximumSize(0.0f, 1, null) : abstractC62205g, (i15 & 4) != 0 ? EnumC62199a.f247575l : enumC62199a, (i15 & 8) != 0 ? new EGDSImageRoundCorner(null, null, 3, null) : eGDSImageRoundCorner, (i15 & 16) != 0 ? EnumC62201c.f247587e : enumC62201c, (i15 & 32) != 0 ? 150 : i14);
    }
}
