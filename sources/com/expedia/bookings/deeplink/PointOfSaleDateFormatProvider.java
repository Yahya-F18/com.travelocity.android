package com.expedia.bookings.deeplink;

import android.content.res.AssetManager;
import com.expedia.bookings.androidcommon.utils.IoUtils;
import com.expedia.bookings.data.utils.AssetProvider;
import com.expedia.bookings.featureconfig.ProductFlavorFeatureConfiguration;
import com.expedia.bookings.platformfeatures.pos.PointOfSaleConfigHelper;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PointOfSaleDateFormatProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/PointOfSaleDateFormatProvider;", "Lcom/expedia/bookings/deeplink/PointOfSaleDateFormatSource;", "assets", "Landroid/content/res/AssetManager;", "<init>", "(Landroid/content/res/AssetManager;)V", "getDateFormatForPOS", "", "host", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PointOfSaleDateFormatProvider implements PointOfSaleDateFormatSource {
    public static final int $stable = 8;

    @NotNull
    private final AssetManager assets;

    public PointOfSaleDateFormatProvider(@NotNull AssetManager assets) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        this.assets = assets;
    }

    @Override // com.expedia.bookings.deeplink.PointOfSaleDateFormatSource
    @NotNull
    public String getDateFormatForPOS(@NotNull String host) throws IOException {
        Intrinsics.checkNotNullParameter(host, "host");
        AssetProvider assetProvider = new AssetProvider(this.assets);
        String pOSConfigurationPath = ProductFlavorFeatureConfiguration.getInstance().getPOSConfigurationPath();
        Intrinsics.checkNotNullExpressionValue(pOSConfigurationPath, "getPOSConfigurationPath(...)");
        InputStream inputStreamOpenPointOfSaleConfiguration = new PointOfSaleConfigHelper(assetProvider, pOSConfigurationPath).openPointOfSaleConfiguration();
        try {
            JSONObject jSONObject = new JSONObject(IoUtils.convertStreamToString(inputStreamOpenPointOfSaleConfiguration));
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.m123812g(itKeys);
            while (itKeys.hasNext()) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(itKeys.next());
                String str = host;
                if (Intrinsics.m123810e(jSONObject2.getString("url"), C41405k.m130407J(str, "www.", "", false, 4, null))) {
                    String string = jSONObject2.getString("deepLinkDateFormat");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    inputStreamOpenPointOfSaleConfiguration.close();
                    return string;
                }
                host = str;
            }
            inputStreamOpenPointOfSaleConfiguration.close();
            return "MM/dd/yyyy";
        } catch (JSONException unused) {
            inputStreamOpenPointOfSaleConfiguration.close();
            return "MM/dd/yyyy";
        } catch (Throwable th4) {
            inputStreamOpenPointOfSaleConfiguration.close();
            throw th4;
        }
    }
}
