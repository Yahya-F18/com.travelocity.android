package com.expedia.android.maps.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Bounds.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0001&B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0006\u0010\u0018\u001a\u00020\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006'"}, m122960d2 = {"Lcom/expedia/android/maps/api/BoundsExhaustive;", "Landroid/os/Parcelable;", "topRight", "Lcom/expedia/android/maps/api/EGLatLng;", "bottomRight", "bottomLeft", "topLeft", "bounds", "Lcom/expedia/android/maps/api/Bounds;", "<init>", "(Lcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/Bounds;)V", "getTopRight", "()Lcom/expedia/android/maps/api/EGLatLng;", "getBottomRight", "getBottomLeft", "getTopLeft", "getBounds", "()Lcom/expedia/android/maps/api/Bounds;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BoundsExhaustive implements Parcelable {
    public static final int $stable = 0;

    @NotNull
    private final EGLatLng bottomLeft;

    @NotNull
    private final EGLatLng bottomRight;

    @NotNull
    private final Bounds bounds;

    @NotNull
    private final EGLatLng topLeft;

    @NotNull
    private final EGLatLng topRight;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<BoundsExhaustive> CREATOR = new Creator();

    /* compiled from: Bounds.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/android/maps/api/BoundsExhaustive$Companion;", "", "<init>", "()V", "world", "Lcom/expedia/android/maps/api/BoundsExhaustive;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final BoundsExhaustive world() {
            EGLatLng eGLatLng = new EGLatLng(-90.0d, -180.0d);
            return new BoundsExhaustive(new EGLatLng(90.0d, 180.0d), new EGLatLng(-90.0d, 180.0d), eGLatLng, new EGLatLng(90.0d, -180.0d), Bounds.INSTANCE.world());
        }

        private Companion() {
        }
    }

    /* compiled from: Bounds.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<BoundsExhaustive> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BoundsExhaustive createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Parcelable.Creator<EGLatLng> creator = EGLatLng.CREATOR;
            return new BoundsExhaustive(creator.createFromParcel(parcel), creator.createFromParcel(parcel), creator.createFromParcel(parcel), creator.createFromParcel(parcel), Bounds.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BoundsExhaustive[] newArray(int i14) {
            return new BoundsExhaustive[i14];
        }
    }

    public BoundsExhaustive(@NotNull EGLatLng topRight, @NotNull EGLatLng bottomRight, @NotNull EGLatLng bottomLeft, @NotNull EGLatLng topLeft, @NotNull Bounds bounds) {
        Intrinsics.checkNotNullParameter(topRight, "topRight");
        Intrinsics.checkNotNullParameter(bottomRight, "bottomRight");
        Intrinsics.checkNotNullParameter(bottomLeft, "bottomLeft");
        Intrinsics.checkNotNullParameter(topLeft, "topLeft");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        this.topRight = topRight;
        this.bottomRight = bottomRight;
        this.bottomLeft = bottomLeft;
        this.topLeft = topLeft;
        this.bounds = bounds;
    }

    public static /* synthetic */ BoundsExhaustive copy$default(BoundsExhaustive boundsExhaustive, EGLatLng eGLatLng, EGLatLng eGLatLng2, EGLatLng eGLatLng3, EGLatLng eGLatLng4, Bounds bounds, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            eGLatLng = boundsExhaustive.topRight;
        }
        if ((i14 & 2) != 0) {
            eGLatLng2 = boundsExhaustive.bottomRight;
        }
        if ((i14 & 4) != 0) {
            eGLatLng3 = boundsExhaustive.bottomLeft;
        }
        if ((i14 & 8) != 0) {
            eGLatLng4 = boundsExhaustive.topLeft;
        }
        if ((i14 & 16) != 0) {
            bounds = boundsExhaustive.bounds;
        }
        Bounds bounds2 = bounds;
        EGLatLng eGLatLng5 = eGLatLng3;
        return boundsExhaustive.copy(eGLatLng, eGLatLng2, eGLatLng5, eGLatLng4, bounds2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final EGLatLng getTopRight() {
        return this.topRight;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final EGLatLng getBottomRight() {
        return this.bottomRight;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final EGLatLng getBottomLeft() {
        return this.bottomLeft;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final EGLatLng getTopLeft() {
        return this.topLeft;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final Bounds getBounds() {
        return this.bounds;
    }

    @NotNull
    public final BoundsExhaustive copy(@NotNull EGLatLng topRight, @NotNull EGLatLng bottomRight, @NotNull EGLatLng bottomLeft, @NotNull EGLatLng topLeft, @NotNull Bounds bounds) {
        Intrinsics.checkNotNullParameter(topRight, "topRight");
        Intrinsics.checkNotNullParameter(bottomRight, "bottomRight");
        Intrinsics.checkNotNullParameter(bottomLeft, "bottomLeft");
        Intrinsics.checkNotNullParameter(topLeft, "topLeft");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        return new BoundsExhaustive(topRight, bottomRight, bottomLeft, topLeft, bounds);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoundsExhaustive)) {
            return false;
        }
        BoundsExhaustive boundsExhaustive = (BoundsExhaustive) other;
        return Intrinsics.m123810e(this.topRight, boundsExhaustive.topRight) && Intrinsics.m123810e(this.bottomRight, boundsExhaustive.bottomRight) && Intrinsics.m123810e(this.bottomLeft, boundsExhaustive.bottomLeft) && Intrinsics.m123810e(this.topLeft, boundsExhaustive.topLeft) && Intrinsics.m123810e(this.bounds, boundsExhaustive.bounds);
    }

    @NotNull
    public final EGLatLng getBottomLeft() {
        return this.bottomLeft;
    }

    @NotNull
    public final EGLatLng getBottomRight() {
        return this.bottomRight;
    }

    @NotNull
    public final Bounds getBounds() {
        return this.bounds;
    }

    @NotNull
    public final EGLatLng getTopLeft() {
        return this.topLeft;
    }

    @NotNull
    public final EGLatLng getTopRight() {
        return this.topRight;
    }

    public int hashCode() {
        return (((((((this.topRight.hashCode() * 31) + this.bottomRight.hashCode()) * 31) + this.bottomLeft.hashCode()) * 31) + this.topLeft.hashCode()) * 31) + this.bounds.hashCode();
    }

    @NotNull
    public String toString() {
        return "BoundsExhaustive(topRight=" + this.topRight + ", bottomRight=" + this.bottomRight + ", bottomLeft=" + this.bottomLeft + ", topLeft=" + this.topLeft + ", bounds=" + this.bounds + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.topRight.writeToParcel(dest, flags);
        this.bottomRight.writeToParcel(dest, flags);
        this.bottomLeft.writeToParcel(dest, flags);
        this.topLeft.writeToParcel(dest, flags);
        this.bounds.writeToParcel(dest, flags);
    }
}
