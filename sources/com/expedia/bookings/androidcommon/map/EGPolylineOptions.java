package com.expedia.bookings.androidcommon.map;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGPolylineOptions.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/map/EGPolylineOptions;", "", "color", "", OTUXParamsKeys.OT_UX_WIDTH, "", "cap", "capRefWidth", "<init>", "(IFIF)V", "getColor", "()I", "getWidth", "()F", "getCap", "getCapRefWidth", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class EGPolylineOptions {
    public static final int $stable = 0;
    private final int cap;
    private final float capRefWidth;
    private final int color;
    private final float width;

    public EGPolylineOptions(int i14, float f14, int i15, float f15) {
        this.color = i14;
        this.width = f14;
        this.cap = i15;
        this.capRefWidth = f15;
    }

    public static /* synthetic */ EGPolylineOptions copy$default(EGPolylineOptions eGPolylineOptions, int i14, float f14, int i15, float f15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = eGPolylineOptions.color;
        }
        if ((i16 & 2) != 0) {
            f14 = eGPolylineOptions.width;
        }
        if ((i16 & 4) != 0) {
            i15 = eGPolylineOptions.cap;
        }
        if ((i16 & 8) != 0) {
            f15 = eGPolylineOptions.capRefWidth;
        }
        return eGPolylineOptions.copy(i14, f14, i15, f15);
    }

    /* renamed from: component1, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    /* renamed from: component2, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    /* renamed from: component3, reason: from getter */
    public final int getCap() {
        return this.cap;
    }

    /* renamed from: component4, reason: from getter */
    public final float getCapRefWidth() {
        return this.capRefWidth;
    }

    @NotNull
    public final EGPolylineOptions copy(int color, float width, int cap, float capRefWidth) {
        return new EGPolylineOptions(color, width, cap, capRefWidth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGPolylineOptions)) {
            return false;
        }
        EGPolylineOptions eGPolylineOptions = (EGPolylineOptions) other;
        return this.color == eGPolylineOptions.color && Float.compare(this.width, eGPolylineOptions.width) == 0 && this.cap == eGPolylineOptions.cap && Float.compare(this.capRefWidth, eGPolylineOptions.capRefWidth) == 0;
    }

    public final int getCap() {
        return this.cap;
    }

    public final float getCapRefWidth() {
        return this.capRefWidth;
    }

    public final int getColor() {
        return this.color;
    }

    public final float getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.color) * 31) + Float.hashCode(this.width)) * 31) + Integer.hashCode(this.cap)) * 31) + Float.hashCode(this.capRefWidth);
    }

    @NotNull
    public String toString() {
        return "EGPolylineOptions(color=" + this.color + ", width=" + this.width + ", cap=" + this.cap + ", capRefWidth=" + this.capRefWidth + ")";
    }
}
