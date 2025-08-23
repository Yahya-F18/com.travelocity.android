package com.expedia.bookings.androidcommon.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.expediagroup.egds.tokens.C18515R;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p167d3.C21209a;

/* compiled from: MapPinFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/map/MapPinFactoryImpl;", "Lcom/expedia/bookings/androidcommon/map/MapPinFactory;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "create", "Lcom/google/android/gms/maps/model/BitmapDescriptor;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MapPinFactoryImpl implements MapPinFactory {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public MapPinFactoryImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.expedia.bookings.androidcommon.map.MapPinFactory
    @NotNull
    public BitmapDescriptor create() {
        Drawable drawable = C0149a.getDrawable(this.context, C18515R.drawable.icon__place);
        if (drawable == null) {
            BitmapDescriptor bitmapDescriptorDefaultMarker = BitmapDescriptorFactory.defaultMarker();
            Intrinsics.checkNotNullExpressionValue(bitmapDescriptorDefaultMarker, "defaultMarker(...)");
            return bitmapDescriptorDefaultMarker;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.context.getResources().getDimensionPixelSize(C18515R.dimen.spacing__12x), this.context.getResources().getDimensionPixelSize(C18515R.dimen.spacing__12x), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        C21209a.m62331n(drawable, this.context.getColor(C18515R.color.map__pin__default__background_color));
        drawable.draw(canvas);
        BitmapDescriptor bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(bitmapCreateBitmap);
        Intrinsics.checkNotNullExpressionValue(bitmapDescriptorFromBitmap, "fromBitmap(...)");
        return bitmapDescriptorFromBitmap;
    }
}
