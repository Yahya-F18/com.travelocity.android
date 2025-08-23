package com.expedia.bookings.shared.data;

import android.content.Context;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ColorResource.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/shared/data/ColorResource;", "", "<init>", "()V", "colorInt", "", "context", "Landroid/content/Context;", "ResIdHolder", "ColorIntHolder", "Lcom/expedia/bookings/shared/data/ColorResource$ColorIntHolder;", "Lcom/expedia/bookings/shared/data/ColorResource$ResIdHolder;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class ColorResource {
    public static final int $stable = 0;

    /* compiled from: ColorResource.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/shared/data/ColorResource$ColorIntHolder;", "Lcom/expedia/bookings/shared/data/ColorResource;", "color", "", "<init>", "(I)V", "getColor", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ColorIntHolder extends ColorResource {
        public static final int $stable = 0;
        private final int color;

        public ColorIntHolder(int i14) {
            super(null);
            this.color = i14;
        }

        public static /* synthetic */ ColorIntHolder copy$default(ColorIntHolder colorIntHolder, int i14, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                i14 = colorIntHolder.color;
            }
            return colorIntHolder.copy(i14);
        }

        /* renamed from: component1, reason: from getter */
        public final int getColor() {
            return this.color;
        }

        @NotNull
        public final ColorIntHolder copy(int color) {
            return new ColorIntHolder(color);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ColorIntHolder) && this.color == ((ColorIntHolder) other).color;
        }

        public final int getColor() {
            return this.color;
        }

        public int hashCode() {
            return Integer.hashCode(this.color);
        }

        @NotNull
        public String toString() {
            return "ColorIntHolder(color=" + this.color + ")";
        }
    }

    /* compiled from: ColorResource.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/shared/data/ColorResource$ResIdHolder;", "Lcom/expedia/bookings/shared/data/ColorResource;", "resId", "", "<init>", "(I)V", "getResId", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ResIdHolder extends ColorResource {
        public static final int $stable = 0;
        private final int resId;

        public ResIdHolder(int i14) {
            super(null);
            this.resId = i14;
        }

        public static /* synthetic */ ResIdHolder copy$default(ResIdHolder resIdHolder, int i14, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                i14 = resIdHolder.resId;
            }
            return resIdHolder.copy(i14);
        }

        /* renamed from: component1, reason: from getter */
        public final int getResId() {
            return this.resId;
        }

        @NotNull
        public final ResIdHolder copy(int resId) {
            return new ResIdHolder(resId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ResIdHolder) && this.resId == ((ResIdHolder) other).resId;
        }

        public final int getResId() {
            return this.resId;
        }

        public int hashCode() {
            return Integer.hashCode(this.resId);
        }

        @NotNull
        public String toString() {
            return "ResIdHolder(resId=" + this.resId + ")";
        }
    }

    public /* synthetic */ ColorResource(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final int colorInt(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this instanceof ResIdHolder) {
            return context.getColor(((ResIdHolder) this).getResId());
        }
        if (this instanceof ColorIntHolder) {
            return ((ColorIntHolder) this).getColor();
        }
        throw new NoWhenBranchMatchedException();
    }

    private ColorResource() {
    }
}
