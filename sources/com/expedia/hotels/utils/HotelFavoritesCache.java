package com.expedia.hotels.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.expedia.bookings.utils.Constants;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.AbstractC78335e;
import vt3.C78332b;

/* compiled from: HotelFavoritesCache.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000f0\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR.\u0010\u001f\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006 \u001e*\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f0\u000f0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/hotels/utils/HotelFavoritesCache;", "Lcom/expedia/hotels/utils/IHotelFavoritesCache;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "hotelId", "", "saveFavoriteId", "(Ljava/lang/String;)V", "removeFavoriteId", "", "isFavoriteHotel", "(Ljava/lang/String;)Z", "", "favorites", "saveFavorites", "(Ljava/util/Set;)V", "clear", "()V", "Lvt3/e;", "getCacheChangedSubject", "()Lvt3/e;", "getFavorites", "()Ljava/util/Set;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lvt3/b;", "kotlin.jvm.PlatformType", "cacheChangedSubject", "Lvt3/b;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelFavoritesCache implements IHotelFavoritesCache {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Set<String>> cacheChangedSubject;

    @NotNull
    private final Context context;

    public HotelFavoritesCache(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        C78332b<Set<String>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.cacheChangedSubject = c78332bM246056c;
    }

    @Override // com.expedia.hotels.utils.IHotelFavoritesCache, com.expedia.bookings.androidcommon.Clearable
    public void clear() {
        SharedPreferences.Editor editorEdit = this.context.getSharedPreferences(Constants.FAVORITES_FILE_NAME, 0).edit();
        editorEdit.clear();
        editorEdit.apply();
        this.cacheChangedSubject.onNext(C41081x.m123629e());
    }

    @Override // com.expedia.hotels.utils.IHotelFavoritesCache
    @NotNull
    public AbstractC78335e<Set<String>> getCacheChangedSubject() {
        return this.cacheChangedSubject;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.expedia.hotels.utils.IHotelFavoritesCache
    @NotNull
    public Set<String> getFavorites() {
        Set<String> stringSet = this.context.getSharedPreferences(Constants.FAVORITES_FILE_NAME, 0).getStringSet(Constants.FAVORITE_HOTEL_IDS, new HashSet());
        return stringSet == null ? new HashSet() : stringSet;
    }

    @Override // com.expedia.hotels.utils.IHotelFavoritesCache
    public boolean isFavoriteHotel(@NotNull String hotelId) {
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        return getFavorites().contains(hotelId);
    }

    @Override // com.expedia.hotels.utils.IHotelFavoritesCache
    public void removeFavoriteId(@NotNull String hotelId) {
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        Set<String> setU1 = CollectionsKt.m123360u1(getFavorites());
        if (setU1.contains(hotelId)) {
            setU1.remove(hotelId);
            saveFavorites(setU1);
        }
    }

    @Override // com.expedia.hotels.utils.IHotelFavoritesCache
    public void saveFavoriteId(@NotNull String hotelId) {
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        Set<String> setU1 = CollectionsKt.m123360u1(getFavorites());
        if (setU1.contains(hotelId)) {
            return;
        }
        setU1.add(hotelId);
        saveFavorites(setU1);
    }

    @Override // com.expedia.hotels.utils.IHotelFavoritesCache
    public void saveFavorites(@NotNull Set<String> favorites) {
        Intrinsics.checkNotNullParameter(favorites, "favorites");
        SharedPreferences.Editor editorEdit = this.context.getSharedPreferences(Constants.FAVORITES_FILE_NAME, 0).edit();
        editorEdit.putStringSet(Constants.FAVORITE_HOTEL_IDS, favorites);
        editorEdit.apply();
        this.cacheChangedSubject.onNext(favorites);
    }
}
