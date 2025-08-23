package com.expedia.cars.analytics.clickstream;

import i11.EnumC33492e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zf1.EnumC87184c;

/* compiled from: CarsTrackingEvent.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\b\tR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005\u0082\u0001\u0002\n\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/cars/analytics/clickstream/CarsTrackingEvent;", "", "pageName", "", "getPageName", "()Ljava/lang/String;", "pageNameDetailed", "getPageNameDetailed", "GetDirectionSelected", "ViewInMapPresented", "Lcom/expedia/cars/analytics/clickstream/CarsTrackingEvent$GetDirectionSelected;", "Lcom/expedia/cars/analytics/clickstream/CarsTrackingEvent$ViewInMapPresented;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CarsTrackingEvent {
    @NotNull
    String getPageName();

    @NotNull
    String getPageNameDetailed();

    /* compiled from: CarsTrackingEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/cars/analytics/clickstream/CarsTrackingEvent$ViewInMapPresented;", "Lcom/expedia/cars/analytics/clickstream/CarsTrackingEvent;", "", "pageName", "pageNameDetailed", "Lzf1/c;", "viewInMapPageProductLine", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lzf1/c;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lzf1/c;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lzf1/c;)Lcom/expedia/cars/analytics/clickstream/CarsTrackingEvent$ViewInMapPresented;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPageName", "getPageNameDetailed", "Lzf1/c;", "getViewInMapPageProductLine", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ViewInMapPresented implements CarsTrackingEvent {
        public static final int $stable = 0;

        @NotNull
        private final String pageName;

        @NotNull
        private final String pageNameDetailed;

        @NotNull
        private final EnumC87184c viewInMapPageProductLine;

        public ViewInMapPresented(@NotNull String pageName, @NotNull String pageNameDetailed, @NotNull EnumC87184c viewInMapPageProductLine) {
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(pageNameDetailed, "pageNameDetailed");
            Intrinsics.checkNotNullParameter(viewInMapPageProductLine, "viewInMapPageProductLine");
            this.pageName = pageName;
            this.pageNameDetailed = pageNameDetailed;
            this.viewInMapPageProductLine = viewInMapPageProductLine;
        }

        public static /* synthetic */ ViewInMapPresented copy$default(ViewInMapPresented viewInMapPresented, String str, String str2, EnumC87184c enumC87184c, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = viewInMapPresented.pageName;
            }
            if ((i14 & 2) != 0) {
                str2 = viewInMapPresented.pageNameDetailed;
            }
            if ((i14 & 4) != 0) {
                enumC87184c = viewInMapPresented.viewInMapPageProductLine;
            }
            return viewInMapPresented.copy(str, str2, enumC87184c);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getPageNameDetailed() {
            return this.pageNameDetailed;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final EnumC87184c getViewInMapPageProductLine() {
            return this.viewInMapPageProductLine;
        }

        @NotNull
        public final ViewInMapPresented copy(@NotNull String pageName, @NotNull String pageNameDetailed, @NotNull EnumC87184c viewInMapPageProductLine) {
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(pageNameDetailed, "pageNameDetailed");
            Intrinsics.checkNotNullParameter(viewInMapPageProductLine, "viewInMapPageProductLine");
            return new ViewInMapPresented(pageName, pageNameDetailed, viewInMapPageProductLine);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewInMapPresented)) {
                return false;
            }
            ViewInMapPresented viewInMapPresented = (ViewInMapPresented) other;
            return Intrinsics.m123810e(this.pageName, viewInMapPresented.pageName) && Intrinsics.m123810e(this.pageNameDetailed, viewInMapPresented.pageNameDetailed) && this.viewInMapPageProductLine == viewInMapPresented.viewInMapPageProductLine;
        }

        @Override // com.expedia.cars.analytics.clickstream.CarsTrackingEvent
        @NotNull
        public String getPageName() {
            return this.pageName;
        }

        @Override // com.expedia.cars.analytics.clickstream.CarsTrackingEvent
        @NotNull
        public String getPageNameDetailed() {
            return this.pageNameDetailed;
        }

        @NotNull
        public final EnumC87184c getViewInMapPageProductLine() {
            return this.viewInMapPageProductLine;
        }

        public int hashCode() {
            return (((this.pageName.hashCode() * 31) + this.pageNameDetailed.hashCode()) * 31) + this.viewInMapPageProductLine.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewInMapPresented(pageName=" + this.pageName + ", pageNameDetailed=" + this.pageNameDetailed + ", viewInMapPageProductLine=" + this.viewInMapPageProductLine + ")";
        }

        public /* synthetic */ ViewInMapPresented(String str, String str2, EnumC87184c enumC87184c, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i14 & 4) != 0 ? EnumC87184c.f360904f : enumC87184c);
        }
    }

    /* compiled from: CarsTrackingEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, m122960d2 = {"Lcom/expedia/cars/analytics/clickstream/CarsTrackingEvent$GetDirectionSelected;", "Lcom/expedia/cars/analytics/clickstream/CarsTrackingEvent;", "", "pageName", "pageNameDetailed", "mapProvider", "Li11/e;", "getDirectionsSelectedPageProductLine", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Li11/e;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Li11/e;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Li11/e;)Lcom/expedia/cars/analytics/clickstream/CarsTrackingEvent$GetDirectionSelected;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPageName", "getPageNameDetailed", "getMapProvider", "Li11/e;", "getGetDirectionsSelectedPageProductLine", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class GetDirectionSelected implements CarsTrackingEvent {
        public static final int $stable = 0;

        @NotNull
        private final EnumC33492e getDirectionsSelectedPageProductLine;

        @NotNull
        private final String mapProvider;

        @NotNull
        private final String pageName;

        @NotNull
        private final String pageNameDetailed;

        public GetDirectionSelected(@NotNull String pageName, @NotNull String pageNameDetailed, @NotNull String mapProvider, @NotNull EnumC33492e getDirectionsSelectedPageProductLine) {
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(pageNameDetailed, "pageNameDetailed");
            Intrinsics.checkNotNullParameter(mapProvider, "mapProvider");
            Intrinsics.checkNotNullParameter(getDirectionsSelectedPageProductLine, "getDirectionsSelectedPageProductLine");
            this.pageName = pageName;
            this.pageNameDetailed = pageNameDetailed;
            this.mapProvider = mapProvider;
            this.getDirectionsSelectedPageProductLine = getDirectionsSelectedPageProductLine;
        }

        public static /* synthetic */ GetDirectionSelected copy$default(GetDirectionSelected getDirectionSelected, String str, String str2, String str3, EnumC33492e enumC33492e, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = getDirectionSelected.pageName;
            }
            if ((i14 & 2) != 0) {
                str2 = getDirectionSelected.pageNameDetailed;
            }
            if ((i14 & 4) != 0) {
                str3 = getDirectionSelected.mapProvider;
            }
            if ((i14 & 8) != 0) {
                enumC33492e = getDirectionSelected.getDirectionsSelectedPageProductLine;
            }
            return getDirectionSelected.copy(str, str2, str3, enumC33492e);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getPageNameDetailed() {
            return this.pageNameDetailed;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getMapProvider() {
            return this.mapProvider;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final EnumC33492e getGetDirectionsSelectedPageProductLine() {
            return this.getDirectionsSelectedPageProductLine;
        }

        @NotNull
        public final GetDirectionSelected copy(@NotNull String pageName, @NotNull String pageNameDetailed, @NotNull String mapProvider, @NotNull EnumC33492e getDirectionsSelectedPageProductLine) {
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(pageNameDetailed, "pageNameDetailed");
            Intrinsics.checkNotNullParameter(mapProvider, "mapProvider");
            Intrinsics.checkNotNullParameter(getDirectionsSelectedPageProductLine, "getDirectionsSelectedPageProductLine");
            return new GetDirectionSelected(pageName, pageNameDetailed, mapProvider, getDirectionsSelectedPageProductLine);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GetDirectionSelected)) {
                return false;
            }
            GetDirectionSelected getDirectionSelected = (GetDirectionSelected) other;
            return Intrinsics.m123810e(this.pageName, getDirectionSelected.pageName) && Intrinsics.m123810e(this.pageNameDetailed, getDirectionSelected.pageNameDetailed) && Intrinsics.m123810e(this.mapProvider, getDirectionSelected.mapProvider) && this.getDirectionsSelectedPageProductLine == getDirectionSelected.getDirectionsSelectedPageProductLine;
        }

        @NotNull
        public final EnumC33492e getGetDirectionsSelectedPageProductLine() {
            return this.getDirectionsSelectedPageProductLine;
        }

        @NotNull
        public final String getMapProvider() {
            return this.mapProvider;
        }

        @Override // com.expedia.cars.analytics.clickstream.CarsTrackingEvent
        @NotNull
        public String getPageName() {
            return this.pageName;
        }

        @Override // com.expedia.cars.analytics.clickstream.CarsTrackingEvent
        @NotNull
        public String getPageNameDetailed() {
            return this.pageNameDetailed;
        }

        public int hashCode() {
            return (((((this.pageName.hashCode() * 31) + this.pageNameDetailed.hashCode()) * 31) + this.mapProvider.hashCode()) * 31) + this.getDirectionsSelectedPageProductLine.hashCode();
        }

        @NotNull
        public String toString() {
            return "GetDirectionSelected(pageName=" + this.pageName + ", pageNameDetailed=" + this.pageNameDetailed + ", mapProvider=" + this.mapProvider + ", getDirectionsSelectedPageProductLine=" + this.getDirectionsSelectedPageProductLine + ")";
        }

        public /* synthetic */ GetDirectionSelected(String str, String str2, String str3, EnumC33492e enumC33492e, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i14 & 8) != 0 ? EnumC33492e.f126517f : enumC33492e);
        }
    }
}
