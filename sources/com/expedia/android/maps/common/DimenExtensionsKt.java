package com.expedia.android.maps.common;

import android.content.Context;
import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;

/* compiled from: DimenExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0004\u0010\t¨\u0006\n"}, m122960d2 = {"Ll2/h;", "Landroid/content/Context;", "context", "", "convertToPx-D5KLDUw", "(FLandroid/content/Context;)F", "convertToPx", "Ll2/d;", "density", "(FLl2/d;)F", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class DimenExtensionsKt {
    /* renamed from: convertToPx-D5KLDUw, reason: not valid java name */
    public static final float m279847convertToPxD5KLDUw(float f14, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return f14 * context.getResources().getDisplayMetrics().density;
    }

    /* renamed from: convertToPx-D5KLDUw, reason: not valid java name */
    public static final float m279848convertToPxD5KLDUw(float f14, @NotNull InterfaceC42755d density) {
        Intrinsics.checkNotNullParameter(density, "density");
        return density.mo6765w1(f14);
    }
}
