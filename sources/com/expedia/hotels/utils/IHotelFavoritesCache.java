package com.expedia.hotels.utils;

import com.expedia.bookings.androidcommon.Clearable;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import vt3.AbstractC78335e;

/* compiled from: IHotelFavoritesCache.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000b0\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/hotels/utils/IHotelFavoritesCache;", "Lcom/expedia/bookings/androidcommon/Clearable;", "", "hotelId", "", "saveFavoriteId", "(Ljava/lang/String;)V", "removeFavoriteId", "", "isFavoriteHotel", "(Ljava/lang/String;)Z", "", "favorites", "saveFavorites", "(Ljava/util/Set;)V", "clear", "()V", "Lvt3/e;", "getCacheChangedSubject", "()Lvt3/e;", "getFavorites", "()Ljava/util/Set;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface IHotelFavoritesCache extends Clearable {
    @Override // com.expedia.bookings.androidcommon.Clearable
    void clear();

    @NotNull
    AbstractC78335e<Set<String>> getCacheChangedSubject();

    @NotNull
    Set<String> getFavorites();

    boolean isFavoriteHotel(@NotNull String hotelId);

    void removeFavoriteId(@NotNull String hotelId);

    void saveFavoriteId(@NotNull String hotelId);

    void saveFavorites(@NotNull Set<String> favorites);
}
