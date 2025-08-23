package com.expedia.bookings.data.hotels;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class Neighborhood {
    public transient List<Hotel> hotels = new ArrayList();

    /* renamed from: id */
    public String f48292id;
    public String name;
    public transient int score;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Neighborhood neighborhood = (Neighborhood) obj;
            String str = this.name;
            if (str == null ? neighborhood.name != null : !str.equals(neighborhood.name)) {
                return false;
            }
            String str2 = this.f48292id;
            if (str2 != null) {
                return str2.equals(neighborhood.f48292id);
            }
            if (neighborhood.f48292id == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f48292id;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
