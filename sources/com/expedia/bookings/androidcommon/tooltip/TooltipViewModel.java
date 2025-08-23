package com.expedia.bookings.androidcommon.tooltip;

import android.content.SharedPreferences;
import android.view.View;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDateTime;
import vt3.C78332b;

/* compiled from: TooltipViewModel.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u00002\u00020\u0001:\u0001;B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ-\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0011H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u000eH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH&¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0011H&¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\bH&¢\u0006\u0004\b'\u0010\nJ\u000f\u0010(\u001a\u00020\bH&¢\u0006\u0004\b(\u0010\nJ\u000f\u0010*\u001a\u00020)H&¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b0\u00101R0\u00105\u001a\u0010\u0012\f\u0012\n 4*\u0004\u0018\u00010303028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/tooltip/TooltipViewModel;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Landroid/content/SharedPreferences;", "sharedPreferences", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Landroid/content/SharedPreferences;)V", "", "getTooltipTitle", "()Ljava/lang/String;", "getTooltipBody", "Landroid/view/View;", "anchor", "", "x", "y", "", "animate", "", "showTooltipAtLocation", "(Landroid/view/View;IIZ)V", "addViewDisplayCountToPreferences", "()V", "addViewDisplayTimeToPreferences", "boolean", "saveActionDoneEvent", "(Z)V", "count", "updateTooltipDisplayCount", "(I)V", "Lorg/joda/time/LocalDateTime;", "time", "updateTooltipDisplayTime", "(Lorg/joda/time/LocalDateTime;)V", "getTooltipDisplayCountForUser", "()I", "showTooltip", "()Z", "getTooltipTopText", "getTooltipBottomText", "", "getTimeoutDuration", "()J", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "Lvt3/b;", "Lcom/expedia/bookings/androidcommon/tooltip/TooltipViewModel$Tooltip;", "kotlin.jvm.PlatformType", "tooltipObserver", "Lvt3/b;", "getTooltipObserver", "()Lvt3/b;", "setTooltipObserver", "(Lvt3/b;)V", "Tooltip", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class TooltipViewModel {
    public static final int $stable = 8;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private C78332b<Tooltip> tooltipObserver;

    /* compiled from: TooltipViewModel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/tooltip/TooltipViewModel$Tooltip;", "", "anchor", "Landroid/view/View;", "x", "", "y", "animate", "", "<init>", "(Landroid/view/View;IIZ)V", "getAnchor", "()Landroid/view/View;", "getX", "()I", "getY", "getAnimate", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Tooltip {
        public static final int $stable = 8;

        @NotNull
        private final View anchor;
        private final boolean animate;
        private final int x;
        private final int y;

        public Tooltip(@NotNull View anchor, int i14, int i15, boolean z14) {
            Intrinsics.checkNotNullParameter(anchor, "anchor");
            this.anchor = anchor;
            this.x = i14;
            this.y = i15;
            this.animate = z14;
        }

        public static /* synthetic */ Tooltip copy$default(Tooltip tooltip, View view, int i14, int i15, boolean z14, int i16, Object obj) {
            if ((i16 & 1) != 0) {
                view = tooltip.anchor;
            }
            if ((i16 & 2) != 0) {
                i14 = tooltip.x;
            }
            if ((i16 & 4) != 0) {
                i15 = tooltip.y;
            }
            if ((i16 & 8) != 0) {
                z14 = tooltip.animate;
            }
            return tooltip.copy(view, i14, i15, z14);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final View getAnchor() {
            return this.anchor;
        }

        /* renamed from: component2, reason: from getter */
        public final int getX() {
            return this.x;
        }

        /* renamed from: component3, reason: from getter */
        public final int getY() {
            return this.y;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getAnimate() {
            return this.animate;
        }

        @NotNull
        public final Tooltip copy(@NotNull View anchor, int x14, int y14, boolean animate) {
            Intrinsics.checkNotNullParameter(anchor, "anchor");
            return new Tooltip(anchor, x14, y14, animate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Tooltip)) {
                return false;
            }
            Tooltip tooltip = (Tooltip) other;
            return Intrinsics.m123810e(this.anchor, tooltip.anchor) && this.x == tooltip.x && this.y == tooltip.y && this.animate == tooltip.animate;
        }

        @NotNull
        public final View getAnchor() {
            return this.anchor;
        }

        public final boolean getAnimate() {
            return this.animate;
        }

        public final int getX() {
            return this.x;
        }

        public final int getY() {
            return this.y;
        }

        public int hashCode() {
            return (((((this.anchor.hashCode() * 31) + Integer.hashCode(this.x)) * 31) + Integer.hashCode(this.y)) * 31) + Boolean.hashCode(this.animate);
        }

        @NotNull
        public String toString() {
            return "Tooltip(anchor=" + this.anchor + ", x=" + this.x + ", y=" + this.y + ", animate=" + this.animate + ")";
        }
    }

    public TooltipViewModel(@NotNull StringSource stringSource, @NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.stringSource = stringSource;
        this.sharedPreferences = sharedPreferences;
        C78332b<Tooltip> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.tooltipObserver = c78332bM246056c;
    }

    public final void addViewDisplayCountToPreferences() {
        updateTooltipDisplayCount(getTooltipDisplayCountForUser() + 1);
    }

    public final void addViewDisplayTimeToPreferences() {
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue(localDateTimeNow, "now(...)");
        updateTooltipDisplayTime(localDateTimeNow);
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        return this.sharedPreferences;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    public abstract long getTimeoutDuration();

    @NotNull
    public final String getTooltipBody() {
        return getTooltipBottomText();
    }

    @NotNull
    public abstract String getTooltipBottomText();

    public abstract int getTooltipDisplayCountForUser();

    @NotNull
    public final C78332b<Tooltip> getTooltipObserver() {
        return this.tooltipObserver;
    }

    @NotNull
    public final String getTooltipTitle() {
        return getTooltipTopText();
    }

    @NotNull
    public abstract String getTooltipTopText();

    public abstract void saveActionDoneEvent(boolean z14);

    public final void setTooltipObserver(@NotNull C78332b<Tooltip> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.tooltipObserver = c78332b;
    }

    public abstract boolean showTooltip();

    public final void showTooltipAtLocation(@NotNull View anchor, int x14, int y14, boolean animate) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        if (showTooltip()) {
            this.tooltipObserver.onNext(new Tooltip(anchor, x14, y14, animate));
        }
    }

    public abstract void updateTooltipDisplayCount(int count);

    public abstract void updateTooltipDisplayTime(@NotNull LocalDateTime time);
}
