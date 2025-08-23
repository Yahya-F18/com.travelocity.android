package com.expedia.android.maps.clustering.utils;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.clustering.algorithm.QuadItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PointQuadTree.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0002\b\u0001\u0018\u0000 !2\u00020\u0001:\u0001!B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000fJ \u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000fH\u0002J\b\u0010\u0018\u001a\u00020\u0013H\u0002J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u000fJ \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000fH\u0002J\u0006\u0010\u001b\u001a\u00020\u0013J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001d2\u0006\u0010\u001e\u001a\u00020\fJ\u001e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0 H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, m122960d2 = {"Lcom/expedia/android/maps/clustering/utils/PointQuadTree;", "", "minX", "", "maxX", "minY", "maxY", "depth", "", "<init>", "(DDDDI)V", "planeBound", "Lcom/expedia/android/maps/clustering/utils/PlaneBound;", "itemList", "", "Lcom/expedia/android/maps/clustering/algorithm/QuadItem;", "childrenList", "", "add", "", "item", "insert", "x", "y", "split", "remove", "", "clear", ClickstreamConstants.SEARCH_CATEGORY, "", "searchBounds", "results", "", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class PointQuadTree {
    public static final int BOTTOM_LEFT = 2;
    public static final int BOTTOM_RIGHT = 3;
    public static final int MAX_DEPTH = 40;
    public static final int MAX_ELEMENTS = 50;
    public static final int TOP_LEFT = 0;
    public static final int TOP_RIGHT = 1;
    private List<PointQuadTree> childrenList;
    private int depth;
    private Set<QuadItem> itemList;

    @NotNull
    private PlaneBound planeBound;
    public static final int $stable = 8;

    public PointQuadTree(double d14, double d15, double d16, double d17, int i14) {
        this.depth = i14;
        this.planeBound = new PlaneBound(d14, d15, d16, d17);
    }

    private final void insert(double x14, double y14, QuadItem item) {
        List<PointQuadTree> list = this.childrenList;
        if (list != null) {
            if (y14 < this.planeBound.getMidY()) {
                if (x14 < this.planeBound.getMidX()) {
                    list.get(0).insert(x14, y14, item);
                    return;
                } else {
                    list.get(1).insert(x14, y14, item);
                    return;
                }
            }
            if (x14 < this.planeBound.getMidX()) {
                list.get(2).insert(x14, y14, item);
                return;
            } else {
                list.get(3).insert(x14, y14, item);
                return;
            }
        }
        if (this.itemList == null) {
            this.itemList = new LinkedHashSet();
        }
        Set<QuadItem> set = this.itemList;
        Intrinsics.m123812g(set);
        set.add(item);
        Set<QuadItem> set2 = this.itemList;
        Intrinsics.m123812g(set2);
        if (set2.size() <= 50 || this.depth >= 40) {
            return;
        }
        split();
    }

    private final void split() {
        this.childrenList = C41063f.m123530q(new PointQuadTree(this.planeBound.getMinX(), this.planeBound.getMidX(), this.planeBound.getMinY(), this.planeBound.getMidY(), this.depth + 1), new PointQuadTree(this.planeBound.getMidX(), this.planeBound.getMaxX(), this.planeBound.getMinY(), this.planeBound.getMidY(), this.depth + 1), new PointQuadTree(this.planeBound.getMinX(), this.planeBound.getMidX(), this.planeBound.getMidY(), this.planeBound.getMaxY(), this.depth + 1), new PointQuadTree(this.planeBound.getMidX(), this.planeBound.getMaxX(), this.planeBound.getMidY(), this.planeBound.getMaxY(), this.depth + 1));
        Set<QuadItem> set = this.itemList;
        this.itemList = null;
        if (set != null) {
            for (QuadItem quadItem : set) {
                insert(quadItem.getPoint().getX(), quadItem.getPoint().getY(), quadItem);
            }
        }
    }

    public final void add(@NotNull QuadItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Point point = item.getPoint();
        if (this.planeBound.contains(point)) {
            insert(point.getX(), point.getY(), item);
        }
    }

    public final void clear() {
        this.childrenList = null;
        Set<QuadItem> set = this.itemList;
        if (set != null) {
            set.clear();
        }
    }

    public final boolean remove(@NotNull QuadItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Point point = item.getPoint();
        if (this.planeBound.contains(point)) {
            return remove(point.getX(), point.getY(), item);
        }
        return false;
    }

    @NotNull
    public final Collection<QuadItem> search(@NotNull PlaneBound searchBounds) {
        Intrinsics.checkNotNullParameter(searchBounds, "searchBounds");
        ArrayList arrayList = new ArrayList();
        search(searchBounds, arrayList);
        return arrayList;
    }

    public /* synthetic */ PointQuadTree(double d14, double d15, double d16, double d17, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(d14, d15, d16, d17, (i15 & 16) != 0 ? 0 : i14);
    }

    private final void search(PlaneBound searchBounds, Collection<QuadItem> results) {
        if (this.planeBound.intersects(searchBounds)) {
            List<PointQuadTree> list = this.childrenList;
            if (list != null) {
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        ((PointQuadTree) it.next()).search(searchBounds, results);
                    }
                    return;
                }
                return;
            }
            if (this.itemList != null && searchBounds.contains(this.planeBound)) {
                Set<QuadItem> set = this.itemList;
                Intrinsics.m123812g(set);
                results.addAll(set);
                return;
            }
            Set<QuadItem> set2 = this.itemList;
            if (set2 != null) {
                for (QuadItem quadItem : set2) {
                    if (searchBounds.contains(quadItem.getPoint())) {
                        results.add(quadItem);
                    }
                }
            }
        }
    }

    private final boolean remove(double x14, double y14, QuadItem item) {
        if (this.childrenList == null) {
            Set<QuadItem> set = this.itemList;
            if (set != null) {
                return set.remove(item);
            }
            return false;
        }
        if (y14 < this.planeBound.getMidY()) {
            if (x14 < this.planeBound.getMidX()) {
                List<PointQuadTree> list = this.childrenList;
                Intrinsics.m123812g(list);
                return list.get(0).remove(x14, y14, item);
            }
            List<PointQuadTree> list2 = this.childrenList;
            Intrinsics.m123812g(list2);
            return list2.get(1).remove(x14, y14, item);
        }
        if (x14 < this.planeBound.getMidX()) {
            List<PointQuadTree> list3 = this.childrenList;
            Intrinsics.m123812g(list3);
            return list3.get(2).remove(x14, y14, item);
        }
        List<PointQuadTree> list4 = this.childrenList;
        Intrinsics.m123812g(list4);
        return list4.get(3).remove(x14, y14, item);
    }
}
