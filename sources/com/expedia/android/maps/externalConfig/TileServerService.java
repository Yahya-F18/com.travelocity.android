package com.expedia.android.maps.externalConfig;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.EGTileProto;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.QueryMap;

/* compiled from: TileServer.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JL\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u00072\u0014\b\u0001\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000bH§@¢\u0006\u0002\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/android/maps/externalConfig/TileServerService;", "", "getTile", "Lcom/expedia/android/maps/EGTileProto$EGTile;", "tileset", "", "z", "", "x", "y", "query", "", "(Ljava/lang/String;IIILjava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TileServerService {
    @GET("{tileset}/{z}/{x}/{y}/egmaps.pbf")
    Object getTile(@Path("tileset") @NotNull String str, @Path("z") int i14, @Path("x") int i15, @Path("y") int i16, @QueryMap @NotNull Map<String, String> map, @NotNull Continuation<? super EGTileProto.EGTile> continuation);
}
