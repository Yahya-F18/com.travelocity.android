package p268gk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.eg3;
import md0.fg3;
import org.jetbrains.annotations.NotNull;

/* compiled from: SmartFormHeading.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lgk/z;", "Lma/m0;", "Lmd0/eg3;", "size", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/fg3;", "tag", "<init>", "(Lmd0/eg3;Ljava/lang/String;Lmd0/fg3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/eg3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/eg3;", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Lmd0/fg3;", "b", "()Lmd0/fg3;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gk.z, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class SmartFormHeading implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final eg3 size;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final fg3 tag;

    public SmartFormHeading(@NotNull eg3 size, @NotNull String text, @NotNull fg3 tag) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.size = size;
        this.text = text;
        this.tag = tag;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final eg3 getSize() {
        return this.size;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final fg3 getTag() {
        return this.tag;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartFormHeading)) {
            return false;
        }
        SmartFormHeading smartFormHeading = (SmartFormHeading) other;
        return this.size == smartFormHeading.size && Intrinsics.m123810e(this.text, smartFormHeading.text) && this.tag == smartFormHeading.tag;
    }

    public int hashCode() {
        return (((this.size.hashCode() * 31) + this.text.hashCode()) * 31) + this.tag.hashCode();
    }

    @NotNull
    public String toString() {
        return "SmartFormHeading(size=" + this.size + ", text=" + this.text + ", tag=" + this.tag + ")";
    }
}
