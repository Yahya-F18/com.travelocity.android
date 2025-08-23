package com.expedia.bookings.data;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimpleChildTraveler.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/data/SimpleChildTraveler;", "", "age", "", "<init>", "(I)V", "getAge", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SimpleChildTraveler {
    private final int age;

    public SimpleChildTraveler(int i14) {
        this.age = i14;
    }

    public static /* synthetic */ SimpleChildTraveler copy$default(SimpleChildTraveler simpleChildTraveler, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = simpleChildTraveler.age;
        }
        return simpleChildTraveler.copy(i14);
    }

    /* renamed from: component1, reason: from getter */
    public final int getAge() {
        return this.age;
    }

    @NotNull
    public final SimpleChildTraveler copy(int age) {
        return new SimpleChildTraveler(age);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SimpleChildTraveler) && this.age == ((SimpleChildTraveler) other).age;
    }

    public final int getAge() {
        return this.age;
    }

    public int hashCode() {
        return Integer.hashCode(this.age);
    }

    @NotNull
    public String toString() {
        return "SimpleChildTraveler(age=" + this.age + ")";
    }
}
