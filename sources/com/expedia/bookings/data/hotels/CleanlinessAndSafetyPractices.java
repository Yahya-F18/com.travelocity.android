package com.expedia.bookings.data.hotels;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CleanlinessAndSafetyPractices.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/CleanlinessAndSafetyPractices;", "Ljava/io/Serializable;", "title", "", "cleanlinessSections", "", "Lcom/expedia/bookings/data/hotels/CleanlinessSection;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getCleanlinessSections", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CleanlinessAndSafetyPractices implements Serializable {

    @NotNull
    private final List<CleanlinessSection> cleanlinessSections;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public CleanlinessAndSafetyPractices(String str, @NotNull List<? extends CleanlinessSection> cleanlinessSections) {
        Intrinsics.checkNotNullParameter(cleanlinessSections, "cleanlinessSections");
        this.title = str;
        this.cleanlinessSections = cleanlinessSections;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CleanlinessAndSafetyPractices copy$default(CleanlinessAndSafetyPractices cleanlinessAndSafetyPractices, String str, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = cleanlinessAndSafetyPractices.title;
        }
        if ((i14 & 2) != 0) {
            list = cleanlinessAndSafetyPractices.cleanlinessSections;
        }
        return cleanlinessAndSafetyPractices.copy(str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<CleanlinessSection> component2() {
        return this.cleanlinessSections;
    }

    @NotNull
    public final CleanlinessAndSafetyPractices copy(String title, @NotNull List<? extends CleanlinessSection> cleanlinessSections) {
        Intrinsics.checkNotNullParameter(cleanlinessSections, "cleanlinessSections");
        return new CleanlinessAndSafetyPractices(title, cleanlinessSections);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CleanlinessAndSafetyPractices)) {
            return false;
        }
        CleanlinessAndSafetyPractices cleanlinessAndSafetyPractices = (CleanlinessAndSafetyPractices) other;
        return Intrinsics.m123810e(this.title, cleanlinessAndSafetyPractices.title) && Intrinsics.m123810e(this.cleanlinessSections, cleanlinessAndSafetyPractices.cleanlinessSections);
    }

    @NotNull
    public final List<CleanlinessSection> getCleanlinessSections() {
        return this.cleanlinessSections;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.cleanlinessSections.hashCode();
    }

    @NotNull
    public String toString() {
        return "CleanlinessAndSafetyPractices(title=" + this.title + ", cleanlinessSections=" + this.cleanlinessSections + ")";
    }
}
