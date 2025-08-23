package com.expedia.bookings.features;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NamedFeatures.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/features/NamedFeature;", "Lcom/expedia/bookings/features/Feature;", "name", "", "id", "", "<init>", "(Ljava/lang/String;J)V", "getName", "()Ljava/lang/String;", "getId", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class NamedFeature implements Feature {
    private final long id;

    @NotNull
    private final String name;

    public NamedFeature(@NotNull String name, long j14) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.id = j14;
    }

    public static /* synthetic */ NamedFeature copy$default(NamedFeature namedFeature, String str, long j14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = namedFeature.name;
        }
        if ((i14 & 2) != 0) {
            j14 = namedFeature.id;
        }
        return namedFeature.copy(str, j14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    public final NamedFeature copy(@NotNull String name, long id4) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new NamedFeature(name, id4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NamedFeature)) {
            return false;
        }
        NamedFeature namedFeature = (NamedFeature) other;
        return Intrinsics.m123810e(this.name, namedFeature.name) && this.id == namedFeature.id;
    }

    @Override // com.expedia.bookings.features.Feature
    public long getId() {
        return this.id;
    }

    @Override // com.expedia.bookings.features.Feature
    @NotNull
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + Long.hashCode(this.id);
    }

    @NotNull
    public String toString() {
        return "NamedFeature(name=" + this.name + ", id=" + this.id + ")";
    }
}
