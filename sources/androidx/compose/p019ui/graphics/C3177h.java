package androidx.compose.p019ui.graphics;

import android.graphics.Bitmap;
import androidx.compose.p019ui.graphics.C3159c1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p196e1.AbstractC23811c;

/* compiled from: AndroidImageBitmap.android.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a:\u0010\r\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0000ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u000f\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0016\u0010\u0012\u001a\u00020\u0011*\u00020\u0007H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0014\u001a\u00020\u0007*\u00020\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, m122960d2 = {"Landroid/graphics/Bitmap;", "Landroidx/compose/ui/graphics/b1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/graphics/Bitmap;)Landroidx/compose/ui/graphics/b1;", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Landroidx/compose/ui/graphics/c1;", "config", "", "hasAlpha", "Le1/c;", "colorSpace", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IIIZLe1/c;)Landroidx/compose/ui/graphics/b1;", "b", "(Landroidx/compose/ui/graphics/b1;)Landroid/graphics/Bitmap;", "Landroid/graphics/Bitmap$Config;", "d", "(I)Landroid/graphics/Bitmap$Config;", "e", "(Landroid/graphics/Bitmap$Config;)I", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.h */
/* loaded from: classes.dex */
public final class C3177h {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC3155b1 m13341a(int i14, int i15, int i16, boolean z14, @NotNull AbstractC23811c abstractC23811c) {
        m13344d(i16);
        return new AndroidImageBitmap(C3224u.m13592b(i14, i15, i16, z14, abstractC23811c));
    }

    @NotNull
    /* renamed from: b */
    public static final Bitmap m13342b(@NotNull InterfaceC3155b1 interfaceC3155b1) {
        if (interfaceC3155b1 instanceof AndroidImageBitmap) {
            return ((AndroidImageBitmap) interfaceC3155b1).getBitmap();
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC3155b1 m13343c(@NotNull Bitmap bitmap) {
        return new AndroidImageBitmap(bitmap);
    }

    @NotNull
    /* renamed from: d */
    public static final Bitmap.Config m13344d(int i14) {
        C3159c1.Companion companion = C3159c1.INSTANCE;
        return C3159c1.m13243i(i14, companion.m13248b()) ? Bitmap.Config.ARGB_8888 : C3159c1.m13243i(i14, companion.m13247a()) ? Bitmap.Config.ALPHA_8 : C3159c1.m13243i(i14, companion.m13251e()) ? Bitmap.Config.RGB_565 : C3159c1.m13243i(i14, companion.m13249c()) ? Bitmap.Config.RGBA_F16 : C3159c1.m13243i(i14, companion.m13250d()) ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    /* renamed from: e */
    public static final int m13345e(@NotNull Bitmap.Config config) {
        return config == Bitmap.Config.ALPHA_8 ? C3159c1.INSTANCE.m13247a() : config == Bitmap.Config.RGB_565 ? C3159c1.INSTANCE.m13251e() : config == Bitmap.Config.ARGB_4444 ? C3159c1.INSTANCE.m13248b() : config == Bitmap.Config.RGBA_F16 ? C3159c1.INSTANCE.m13249c() : config == Bitmap.Config.HARDWARE ? C3159c1.INSTANCE.m13250d() : C3159c1.INSTANCE.m13248b();
    }
}
