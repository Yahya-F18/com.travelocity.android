package p636u9;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShowkaseElementsMetadata.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001b\u0010\fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lu9/h;", "", "", "Lu9/b;", "componentList", "Lu9/a;", "colorList", "Lu9/e;", "typographyList", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "e", "d", PhoneLaunchActivity.TAG, "showkase_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: u9.h, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class ShowkaseElementsMetadata {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ShowkaseBrowserComponent> componentList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ShowkaseBrowserColor> colorList;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ShowkaseBrowserTypography> typographyList;

    public ShowkaseElementsMetadata() {
        this(null, null, null, 7, null);
    }

    @NotNull
    /* renamed from: a */
    public final List<ShowkaseBrowserComponent> m235370a() {
        return this.componentList;
    }

    @NotNull
    /* renamed from: b */
    public final List<ShowkaseBrowserColor> m235371b() {
        return this.colorList;
    }

    @NotNull
    /* renamed from: c */
    public final List<ShowkaseBrowserTypography> m235372c() {
        return this.typographyList;
    }

    @NotNull
    /* renamed from: d */
    public final List<ShowkaseBrowserColor> m235373d() {
        return this.colorList;
    }

    @NotNull
    /* renamed from: e */
    public final List<ShowkaseBrowserComponent> m235374e() {
        return this.componentList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowkaseElementsMetadata)) {
            return false;
        }
        ShowkaseElementsMetadata showkaseElementsMetadata = (ShowkaseElementsMetadata) other;
        return Intrinsics.m123810e(this.componentList, showkaseElementsMetadata.componentList) && Intrinsics.m123810e(this.colorList, showkaseElementsMetadata.colorList) && Intrinsics.m123810e(this.typographyList, showkaseElementsMetadata.typographyList);
    }

    @NotNull
    /* renamed from: f */
    public final List<ShowkaseBrowserTypography> m235375f() {
        return this.typographyList;
    }

    public int hashCode() {
        return (((this.componentList.hashCode() * 31) + this.colorList.hashCode()) * 31) + this.typographyList.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShowkaseElementsMetadata(componentList=" + this.componentList + ", colorList=" + this.colorList + ", typographyList=" + this.typographyList + ")";
    }

    public ShowkaseElementsMetadata(@NotNull List<ShowkaseBrowserComponent> componentList, @NotNull List<ShowkaseBrowserColor> colorList, @NotNull List<ShowkaseBrowserTypography> typographyList) {
        Intrinsics.checkNotNullParameter(componentList, "componentList");
        Intrinsics.checkNotNullParameter(colorList, "colorList");
        Intrinsics.checkNotNullParameter(typographyList, "typographyList");
        this.componentList = componentList;
        this.colorList = colorList;
        this.typographyList = typographyList;
    }

    public /* synthetic */ ShowkaseElementsMetadata(List list, List list2, List list3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C41063f.m123527n() : list, (i14 & 2) != 0 ? C41063f.m123527n() : list2, (i14 & 4) != 0 ? C41063f.m123527n() : list3);
    }
}
