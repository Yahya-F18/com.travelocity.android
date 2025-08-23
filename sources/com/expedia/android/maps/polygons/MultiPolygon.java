package com.expedia.android.maps.polygons;

import androidx.compose.p019ui.graphics.Color;
import com.expedia.android.maps.BuildConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: Polygon.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001e\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b\"\u0010\u001dJf\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0014J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010+\u001a\u00020\f2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u0014R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b2\u0010\u0018R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b3\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00104\u001a\u0004\b5\u0010\u001dR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00106\u001a\u0004\b7\u0010 R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000e\u00106\u001a\u0004\b8\u0010 R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u00104\u001a\u0004\b9\u0010\u001d¨\u0006:"}, m122960d2 = {"Lcom/expedia/android/maps/polygons/MultiPolygon;", "", "", "id", "", "Lcom/expedia/android/maps/polygons/Polygon;", "polygons", "Landroidx/compose/ui/graphics/Color;", "fillColor", "strokeColor", "Ll2/h;", "strokeWidth", "", "clickable", "geodesic", "", "zIndex", "<init>", "(Ljava/lang/String;Ljava/util/List;JJFZZFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3-0d7_KjU", "()J", "component3", "component4-0d7_KjU", "component4", "component5-D9Ej5fM", "()F", "component5", "component6", "()Z", "component7", "component8", "copy-pc5RIQQ", "(Ljava/lang/String;Ljava/util/List;JJFZZF)Lcom/expedia/android/maps/polygons/MultiPolygon;", "copy", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Ljava/util/List;", "getPolygons", "J", "getFillColor-0d7_KjU", "getStrokeColor-0d7_KjU", "F", "getStrokeWidth-D9Ej5fM", "Z", "getClickable", "getGeodesic", "getZIndex", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MultiPolygon {
    public static final int $stable = 8;
    private final boolean clickable;
    private final long fillColor;
    private final boolean geodesic;

    @NotNull
    private final String id;

    @NotNull
    private final List<Polygon> polygons;
    private final long strokeColor;
    private final float strokeWidth;
    private final float zIndex;

    public /* synthetic */ MultiPolygon(String str, List list, long j14, long j15, float f14, boolean z14, boolean z15, float f15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, j14, j15, f14, z14, z15, f15);
    }

    /* renamed from: copy-pc5RIQQ$default, reason: not valid java name */
    public static /* synthetic */ MultiPolygon m279850copypc5RIQQ$default(MultiPolygon multiPolygon, String str, List list, long j14, long j15, float f14, boolean z14, boolean z15, float f15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = multiPolygon.id;
        }
        if ((i14 & 2) != 0) {
            list = multiPolygon.polygons;
        }
        if ((i14 & 4) != 0) {
            j14 = multiPolygon.fillColor;
        }
        if ((i14 & 8) != 0) {
            j15 = multiPolygon.strokeColor;
        }
        if ((i14 & 16) != 0) {
            f14 = multiPolygon.strokeWidth;
        }
        if ((i14 & 32) != 0) {
            z14 = multiPolygon.clickable;
        }
        if ((i14 & 64) != 0) {
            z15 = multiPolygon.geodesic;
        }
        if ((i14 & 128) != 0) {
            f15 = multiPolygon.zIndex;
        }
        long j16 = j15;
        long j17 = j14;
        return multiPolygon.m279854copypc5RIQQ(str, list, j17, j16, f14, z14, z15, f15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<Polygon> component2() {
        return this.polygons;
    }

    /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getFillColor() {
        return this.fillColor;
    }

    /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
    public final long getStrokeColor() {
        return this.strokeColor;
    }

    /* renamed from: component5-D9Ej5fM, reason: not valid java name and from getter */
    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getClickable() {
        return this.clickable;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getGeodesic() {
        return this.geodesic;
    }

    /* renamed from: component8, reason: from getter */
    public final float getZIndex() {
        return this.zIndex;
    }

    @NotNull
    /* renamed from: copy-pc5RIQQ, reason: not valid java name */
    public final MultiPolygon m279854copypc5RIQQ(@NotNull String id4, @NotNull List<Polygon> polygons, long fillColor, long strokeColor, float strokeWidth, boolean clickable, boolean geodesic, float zIndex) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(polygons, "polygons");
        return new MultiPolygon(id4, polygons, fillColor, strokeColor, strokeWidth, clickable, geodesic, zIndex, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiPolygon)) {
            return false;
        }
        MultiPolygon multiPolygon = (MultiPolygon) other;
        return Intrinsics.m123810e(this.id, multiPolygon.id) && Intrinsics.m123810e(this.polygons, multiPolygon.polygons) && Color.m13122p(this.fillColor, multiPolygon.fillColor) && Color.m13122p(this.strokeColor, multiPolygon.strokeColor) && C42759h.m134764r(this.strokeWidth, multiPolygon.strokeWidth) && this.clickable == multiPolygon.clickable && this.geodesic == multiPolygon.geodesic && Float.compare(this.zIndex, multiPolygon.zIndex) == 0;
    }

    public final boolean getClickable() {
        return this.clickable;
    }

    /* renamed from: getFillColor-0d7_KjU, reason: not valid java name */
    public final long m279855getFillColor0d7_KjU() {
        return this.fillColor;
    }

    public final boolean getGeodesic() {
        return this.geodesic;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<Polygon> getPolygons() {
        return this.polygons;
    }

    /* renamed from: getStrokeColor-0d7_KjU, reason: not valid java name */
    public final long m279856getStrokeColor0d7_KjU() {
        return this.strokeColor;
    }

    /* renamed from: getStrokeWidth-D9Ej5fM, reason: not valid java name */
    public final float m279857getStrokeWidthD9Ej5fM() {
        return this.strokeWidth;
    }

    public final float getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        return (((((((((((((this.id.hashCode() * 31) + this.polygons.hashCode()) * 31) + Color.m13128v(this.fillColor)) * 31) + Color.m13128v(this.strokeColor)) * 31) + C42759h.m134765t(this.strokeWidth)) * 31) + Boolean.hashCode(this.clickable)) * 31) + Boolean.hashCode(this.geodesic)) * 31) + Float.hashCode(this.zIndex);
    }

    @NotNull
    public String toString() {
        return "MultiPolygon(id=" + this.id + ", polygons=" + this.polygons + ", fillColor=" + Color.m13129w(this.fillColor) + ", strokeColor=" + Color.m13129w(this.strokeColor) + ", strokeWidth=" + C42759h.m134766u(this.strokeWidth) + ", clickable=" + this.clickable + ", geodesic=" + this.geodesic + ", zIndex=" + this.zIndex + ")";
    }

    private MultiPolygon(String id4, List<Polygon> polygons, long j14, long j15, float f14, boolean z14, boolean z15, float f15) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(polygons, "polygons");
        this.id = id4;
        this.polygons = polygons;
        this.fillColor = j14;
        this.strokeColor = j15;
        this.strokeWidth = f14;
        this.clickable = z14;
        this.geodesic = z15;
        this.zIndex = f15;
    }
}
